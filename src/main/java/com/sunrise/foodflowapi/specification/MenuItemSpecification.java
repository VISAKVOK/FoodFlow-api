package com.sunrise.foodflowapi.specification;

import com.sunrise.foodflowapi.entity.MenuItems;
import org.springframework.data.jpa.domain.Specification;

import java.awt.*;

public class MenuItemSpecification {

    public static Specification<MenuItems> hasName (String itemName){

        return (((root, query, cb) -> cb.equal(root.get("itemName"), itemName)));
    }

    public static Specification<MenuItems> hasPrice (Double price){

        return (((root, query, cb) -> cb.equal(root.get("price"), price)));
    }

}
