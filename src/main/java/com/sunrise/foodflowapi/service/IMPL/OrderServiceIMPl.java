package com.sunrise.foodflowapi.service.IMPL;

import com.sunrise.foodflowapi.dto.OrderRequest;
import com.sunrise.foodflowapi.dto.OrderResponse;
import com.sunrise.foodflowapi.dto.PageResponse;
import com.sunrise.foodflowapi.entity.*;
import com.sunrise.foodflowapi.enums.OrderStatus;
import com.sunrise.foodflowapi.exception.NotFoundException;
import com.sunrise.foodflowapi.exception.OrderCancellationException;
import com.sunrise.foodflowapi.exception.ResourceNotFoundException;
import com.sunrise.foodflowapi.mapping.OrderItemMapper;
import com.sunrise.foodflowapi.mapping.OrderMapper;
import com.sunrise.foodflowapi.repository.OrderItemRepository;
import com.sunrise.foodflowapi.repository.OrderRepository;
import com.sunrise.foodflowapi.repository.RestaurantRepository;
import com.sunrise.foodflowapi.repository.UserRepository;
import com.sunrise.foodflowapi.service.CartService;
import com.sunrise.foodflowapi.service.DeliveryService;
import com.sunrise.foodflowapi.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor

public class OrderServiceIMPl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final RestaurantRepository restaurantRepository;
    private final DistanceService distanceService;
    private final UserRepository userRepository;
    private final DeliveryService deliveryService;
    private final OrderItemRepository orderItemRepository;
    private final OrderItemMapper orderItemMapper;
    private final CartService cartService;
    private final Double defaultDeliveryFee = 0.75;
    public static final Set<String> SORTABLE = Set.of("totalAmount", "deliveryFee");
    public static final int MAX_SIZE = 50;


    @Transactional
    @Override
    public OrderResponse createdOrder(OrderRequest request){

        Restaurant restaurant = restaurantRepository.findById(request.restaurantId())
                        .orElseThrow(() -> new ResourceNotFoundException("Restaurant ", request.restaurantId()));

        Long userId = request.appUser().getUserId();
        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));

        Address address = user.getAddresses()
                .stream()
                .filter(addressId -> addressId.getAddressId().equals(request.addressId()))
                .findFirst().orElseThrow(() -> new ResourceNotFoundException("Address ", request.addressId()));

        Double cusLatitude = address.getLatitude();
        Double cusLongitude = address.getLongitude();
        Double resLatitude = restaurant.getLatitude();
        Double resLongitude = restaurant.getLongitude();

        // Calculate total distance
        double totalDistance =  distanceService.calculateDistance(cusLatitude, cusLongitude, resLatitude, resLongitude);

        double deliveryFeees = 1;
        if (totalDistance <= 3){
            deliveryFeees = defaultDeliveryFee;
        } else if (totalDistance > 3 && totalDistance < 15){
            double deliveryFeeAround3And15 = 0.33;
            deliveryFeees = deliveryFeees * deliveryFeeAround3And15;
        }
        else {
            deliveryFeees = deliveryFeees * 0.3;
        }

        Order order = orderMapper.ToEntity(request);
        order.setRestaurant(restaurant);
        order.setOrderStatus(OrderStatus.PENDING);
        order.setUser(user);
        order.setAddress(address);
        order.setDeliveryFee(deliveryFeees);
        orderRepository.save(order);

        Cart cart = cartService.getCurrentUserCart();

        Order order1 = new Order();
        orderRepository.save(order1);

        for (CartItem cartItem : cart.getCartItems()){

            OrderItems orderItems = new OrderItems();

            orderItems.setOrder(order1);

            orderItems.setMenuItem(cartItem.getMenuItems());
            orderItems.setQuantity(cartItem.getQuantity());

            orderItems.setOrderItemName(cartItem.getMenuItems().getItemName());
            orderItems.setSubTotal(cartItem.getMenuItems().getPrice());
            orderItems.setUnitPrice(cartItem.getUnitPrice());

            orderItemRepository.save(orderItems);
        }

        return orderMapper.toResponse(order);
    }

    @Override
    public PageResponse<OrderResponse> getAllOrderHistory(int page, int size, String sort) {

        String sortField = SORTABLE.contains(sort) ? sort : "orderId";
        int maxSize = Math.min(size, MAX_SIZE);

        Pageable pageable = PageRequest.of(page, maxSize, Sort.by(sortField));

        Page<Order> orderPage = orderRepository.findAll(pageable);

        List<OrderResponse> content = orderPage.getContent()
                .stream().map(orderMapper::toResponse).toList();

        return new PageResponse<>(
                content,
                orderPage.getNumber(),
                orderPage.getSize(),
                orderPage.getTotalElements(),
                orderPage.getTotalPages());
    }

    @Override
    public OrderResponse getOrderHistoryById(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", orderId));

        return orderMapper.toResponse(order);
    }

    @Override
    @Transactional
    public OrderResponse cancelOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", orderId));

        if (order.getOrderStatus() != OrderStatus.PENDING){

            throw new OrderCancellationException("Only pending user can cancel!");
        }

        order.setOrderStatus(OrderStatus.CANCELED);

        Order savedOrder = orderRepository.save(order);

        return orderMapper.toResponse(savedOrder) ;
    }

    @Override
    public List<OrderResponse> getAllOrderByRestaurantId(Long restaurantId) {

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant ", restaurantId));

        return restaurant.getOrders().stream().map(orderMapper::toResponse).toList();
    }

    @Override
    public OrderResponse confirmOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", orderId));

        if (order.getOrderStatus() != OrderStatus.PENDING){

            throw new IllegalStateException("Only pending order can be confirm.");
        }

        order.setOrderStatus(OrderStatus.CONFIRMED);
        Order savedOrder = orderRepository.save(order);

        deliveryService.createdDelivery(savedOrder.getOrderId());

        return orderMapper.toResponse(savedOrder);
    }
}
