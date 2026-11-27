---
theme: default
title: FoodFlow | Food Delivery Platform
class: text-center
transition: slide-left
mdc: true
---

# 🍔 FoodFlow 🛵

<div class="pt-4">
  <div class="text-orange-400 text-xl font-semibold tracking-widest uppercase">
    Next-Generation Food Delivery Platform
  </div>
  <div class="text-slate-400 text-sm mt-3">
    A RESTful Backend System Built with Java 25 & Spring Boot
  </div>
</div>

<div class="pt-12 max-w-md mx-auto text-left">
  <div class="bg-slate-800/70 border border-slate-700 rounded-xl p-6">
    <div class="text-orange-400 text-xs uppercase tracking-widest font-bold pb-4">
      Project Presentation
    </div>
    <div class="grid grid-cols-2 gap-y-4 text-sm">
      <div class="text-slate-400">Institution</div>
      <div class="font-semibold">Sunrise Institute</div>
      <div class="text-slate-400">Instructor</div>
      <div class="font-semibold">Chetra Seng</div>
      <div class="text-slate-400">Presenter</div>
      <div class="font-semibold">Vok Visak</div>
    </div>
  </div>
</div>

<div class="absolute bottom-8 left-0 right-0 text-slate-500 text-xs tracking-widest">
  FOODFLOW • SMARTER FOOD DELIVERY
</div>

<style>
.slidev-layout {
  background: #0b1120;
  color: #f8fafc;
  font-family: 'Segoe UI', 'Helvetica Neue', sans-serif;
}
h1 {
  color: #f97316;
  font-weight: 850;
  letter-spacing: -1.5px;
}
h2 {
  color: #f8fafc;
  font-weight: 800;
}
h3 {
  color: #fdba74;
}
strong {
  color: #fb923c;
}
.card {
  background: #172033;
  border: 1px solid #263449;
  border-left: 4px solid #f97316;
  border-radius: 12px;
  padding: 18px;
  margin-bottom: 12px;
}
.card-role {
  background: #172033;
  border: 1px solid #334155;
  border-top: 4px solid #f97316;
  border-radius: 14px;
  padding: 22px 14px;
}
.label {
  color: #fb923c;
  font-size: 11px;
  font-weight: 800;
  letter-spacing: 2px;
  text-transform: uppercase;
}
.muted {
  color: #94a3b8;
}
.step {
  background: #1e293b;
  border: 1px solid #475569;
  color: #fdba74;
  border-radius: 10px;
  padding: 14px 12px;
  font-size: 13px;
  font-weight: 700;
  text-align: center;
}
</style>

---

# 🚨 The Problem

### Why do we need FoodFlow?

| 🏪 **Small Restaurants** | 🍔 **Customers** |
|:---|:---|
| Manual ordering can be slow, difficult to organize, and inefficient. | Need a convenient way to browse menus, place orders, and track orders. |

| 🛵 **Delivery Drivers** | 📋 **Restaurant Owners** |
|:---|:---|
| Need clear delivery information and simple status updates. | Need efficient tools to manage menus and incoming orders. |

<br>

<div class="mt-3 rounded-lg border border-orange-500/30 bg-orange-500/10 p-3">

**🟠 THE MAIN CHALLENGE**

Connecting customers, restaurants, and delivery drivers through one organized platform.

</div>

---

# 💡 Our Solution: FoodFlow

<div class="label">One platform. Three primary roles.</div>

<p class="text-slate-400 text-sm pt-2">
  FoodFlow provides a centralized backend system that connects the food ordering and delivery process.
</p>

<div class="grid grid-cols-3 gap-5 pt-7 text-center">

<div class="card-role" style="border-top-color:#3b82f6">
  <div class="text-5xl mb-4">🧑</div>
  <div class="text-blue-400 font-bold text-lg">Customer</div>
  <div class="text-xs text-slate-400 mt-3 leading-relaxed">
    Browse restaurants, explore menus, place orders, and track order statuses.
  </div>
</div>

<div class="card-role" style="border-top-color:#f97316">
  <div class="text-5xl mb-4">🍜</div>
  <div class="text-orange-400 font-bold text-lg">Restaurant</div>
  <div class="text-xs text-slate-400 mt-3 leading-relaxed">
    Manage restaurant information, menus, availability, and incoming orders.
  </div>
</div>

<div class="card-role" style="border-top-color:#10b981">
  <div class="text-5xl mb-4">🛵</div>
  <div class="text-emerald-400 font-bold text-lg">Driver</div>
  <div class="text-xs text-slate-400 mt-3 leading-relaxed">
    Receive delivery assignments, collect orders, and update delivery progress.
  </div>
</div>

</div>

<div class="text-center pt-7 text-sm text-slate-400">
  <span class="text-orange-400 font-bold">FOODFLOW</span> connects the entire ordering and delivery journey.
</div>

---

# ⚙️ How FoodFlow Works

<div class="label">Order processing workflow</div>

<div class="grid grid-cols-4 gap-3 pt-8 text-center">

<div>
  <div class="text-4xl mb-4">🛒</div>
  <div class="step">01 · Place Order</div>
  <div class="text-xs text-slate-400 mt-3">
    Customer selects food and submits an order.
  </div>
</div>

<div>
  <div class="text-4xl mb-4">🍽️</div>
  <div class="step">02 · Accept Order</div>
  <div class="text-xs text-slate-400 mt-3">
    Restaurant reviews and accepts the order.
  </div>
</div>

<div>
  <div class="text-4xl mb-4">🛵</div>
  <div class="step">03 · Delivery</div>
  <div class="text-xs text-slate-400 mt-3">
    Driver receives the delivery assignment.
  </div>
</div>

<div>
  <div class="text-4xl mb-4">📦</div>
  <div class="step" style="border-color:#10b981;color:#34d399">
    04 · Completed
  </div>
  <div class="text-xs text-slate-400 mt-3">
    Customer receives the food.
  </div>
</div>

</div>

<div class="grid grid-cols-2 gap-5 pt-10">

<div class="card">
  <div class="label">Order Status Lifecycle</div>
  <div class="flex flex-wrap items-center gap-2 pt-4 text-xs font-mono">
    <span class="bg-blue-500/15 text-blue-400 rounded px-2 py-2">PENDING</span>
    <span class="text-slate-500">→</span>
    <span class="bg-orange-500/15 text-orange-400 rounded px-2 py-2">ACCEPTED</span>
    <span class="text-slate-500">→</span>
    <span class="bg-purple-500/15 text-purple-400 rounded px-2 py-2">DELIVERING</span>
    <span class="text-slate-500">→</span>
    <span class="bg-emerald-500/15 text-emerald-400 rounded px-2 py-2">DONE</span>
  </div>
  <p class="text-xs text-slate-500 pt-3">
    Each status represents a stage in the order lifecycle.
  </p>
</div>

<div class="card">
  <div class="label">Core System Capabilities</div>
  <ul class="text-sm text-slate-300 pt-3 space-y-2">
    <li>✓ RESTful API communication</li>
    <li>✓ Database persistence with PostgreSQL</li>
    <li>✓ Order and delivery management</li>
    <li>✓ Authentication and authorization</li>
  </ul>
</div>

</div>

---

# 🛠️ Technology Stack

<div class="label">Backend development environment</div>

<div class="grid grid-cols-2 gap-4 pt-6">

<div class="card">
  <div class="text-2xl mb-2">☕</div>
  Java 25
  <div class="text-xs text-slate-400 mt-1">Core programming language</div>
</div>

<div class="card">
  <div class="text-2xl mb-2">🌱</div>
  Spring Boot
  <div class="text-xs text-slate-400 mt-1">Backend application framework</div>
</div>

<div class="card">
  <div class="text-2xl mb-2">🌐</div>
  Spring Web
  <div class="text-xs text-slate-400 mt-1">REST API development</div>
</div>

<div class="card">
  <div class="text-2xl mb-2">🗄️</div>
  Spring Data JPA
  <div class="text-xs text-slate-400 mt-1">Database access and ORM</div>
</div>

<div class="card">
  <div class="text-2xl mb-2">🔐</div>
  Spring Security
  <div class="text-xs text-slate-400 mt-1">Authentication and authorization</div>
</div>

<div class="card">
  <div class="text-2xl mb-2">🐘</div>
  PostgreSQL
  <div class="text-xs text-slate-400 mt-1">Relational database management</div>
</div>

<div class="card">
  <div class="text-2xl mb-2">📦</div>
  Maven
  <div class="text-xs text-slate-400 mt-1">Dependency and build management</div>
</div>

<div class="card">
  <div class="text-2xl mb-2">💻</div>
  IntelliJ IDEA
  <div class="text-xs text-slate-400 mt-1">Development environment</div>
</div>

</div>

---

# 🧩 Main System Modules

<div class="label">Backend architecture overview</div>

<div class="grid grid-cols-2 gap-5 pt-7">

<div class="card">
  <div class="flex items-center gap-3">
    <div class="text-3xl">🔐</div>
    <div>
      <div class="text-orange-400 font-bold">01. User & Authentication</div>
      <div class="text-xs text-slate-400">Identity and access management</div>
    </div>
  </div>
  <p class="text-sm text-slate-300 pt-3">
    Handles user registration, login, authentication, and role-based authorization.
  </p>
</div>

<div class="card">
  <div class="flex items-center gap-3">
    <div class="text-3xl">🍽️</div>
    <div>
      <div class="text-orange-400 font-bold">02. Restaurant & Menu</div>
      <div class="text-xs text-slate-400">Restaurant operations</div>
    </div>
  </div>
  <p class="text-sm text-slate-300 pt-3">
    Manages restaurant information, opening hours, menus, and food availability.
  </p>
</div>

<div class="card">
  <div class="flex items-center gap-3">
    <div class="text-3xl">🛒</div>
    <div>
      <div class="text-orange-400 font-bold">03. Order Management</div>
      <div class="text-xs text-slate-400">Ordering and processing</div>
    </div>
  </div>
  <p class="text-sm text-slate-300 pt-3">
    Manages shopping carts, order creation, order items, and status transitions.
  </p>
</div>

<div class="card">
  <div class="flex items-center gap-3">
    <div class="text-3xl">🛵</div>
    <div>
      <div class="text-orange-400 font-bold">04. Delivery Management</div>
      <div class="text-xs text-slate-400">Driver and delivery operations</div>
    </div>
  </div>
  <p class="text-sm text-slate-300 pt-3">
    Manages driver assignments and delivery status updates.
  </p>
</div>

</div>

<div class="mt-5 rounded-xl border border-slate-700 bg-slate-800/50 p-4 text-center">
  <div class="text-xs text-slate-400 uppercase tracking-widest">System Architecture</div>
  <div class="text-sm font-semibold text-orange-400 pt-2">
    Controller → Service → Repository → PostgreSQL
  </div>
</div>

---

# 🎬 Live Project Demonstration

<div class="label">Let's see FoodFlow in action</div>

<div class="grid grid-cols-2 gap-5 pt-7">

<div class="card">
  <div class="text-3xl mb-3">👤</div>
  Step 1 Customer
  <p class="text-sm text-slate-400 pt-2">
    Register or log in, browse restaurants, and create an order.
  </p>
</div>

<div class="card">
  <div class="text-3xl mb-3">🍜</div>
  Step 2 Restaurant
  <p class="text-sm text-slate-400 pt-2">
    View incoming orders and accept or process them.
  </p>
</div>

<div class="card">
  <div class="text-3xl mb-3">🛵</div>
  Step 3 Driver
  <p class="text-sm text-slate-400 pt-2">
    Receive an assignment and update the delivery status.
  </p>
</div>

<div class="card">
  <div class="text-3xl mb-3">📦</div>
  Step 4 Order Completion
  <p class="text-sm text-slate-400 pt-2">
    Verify the final order status from the customer's side.
  </p>
</div>

</div>

<div class="mt-6 mb-6 rounded-xl border border-orange-500/40 bg-orange-500/10 p-5 text-center">
  <div class="text-orange-400 text-xs font-bold tracking-widest uppercase">
    Live API Testing
  </div>
  <div class="text-2xl font-bold pt-2">🚀 Postman</div>
  <div class="text-sm text-slate-400 pt-2">
    Demonstrating API requests, responses, and database operations.
  </div>
</div>

---

# 🚀 Future Improvements

<div class="label">What's next for FoodFlow?</div>

<div class="grid grid-cols-3 gap-4 pt-6">

<div class="card">
  <div class="text-3xl mb-3">📍</div>
  Real time Tracking
  <p class="text-xs text-slate-400 mt-2">
    Track driver locations and delivery progress on an interactive map.
  </p>
</div>

<div class="card">
  <div class="text-3xl mb-3">💳</div>
  Online Payments
  <p class="text-xs text-slate-400 mt-2">
    Integrate ABA Bank, KHQR, and card payment services.
  </p>
</div>

<div class="card">
  <div class="text-3xl mb-3">📱</div>
  Mobile Application
  <p class="text-xs text-slate-400 mt-2">
    Develop Android and iOS applications for customers and drivers.
  </p>
</div>

<div class="card">
  <div class="text-3xl mb-3">⭐</div>
  Rating & Reviews
  <p class="text-xs text-slate-400 mt-2">
    Allow customers to review restaurants and delivery experiences.
  </p>
</div>

<div class="card">
  <div class="text-3xl mb-3">🤖</div>
  Smart Driver Matching
  <p class="text-xs text-slate-400 mt-2">
    Automatically assign suitable nearby drivers to delivery orders.
  </p>
</div>

<div class="card">
  <div class="text-3xl mb-3">🔔</div>
  Notifications
  <p class="text-xs text-slate-400 mt-2">
    Send order updates through push notifications, SMS, and email.
  </p>
</div>

</div>

---

# 🙏 Thank You!

<div class="pt-3">
  <div class="text-orange-400 text-2xl font-bold">
    FOODFLOW
  </div>
  <div class="text-slate-400 text-sm pt-2">
    Making food ordering simpler, smarter, and more connected.
  </div>
</div>

<div class="mt-10 max-w-lg mx-auto rounded-xl border border-slate-700 bg-slate-800/60 p-6">
  <div class="text-2xl font-bold">Questions & Answers</div>
  <div class="text-slate-400 text-sm pt-2">
    We'd be happy to answer your questions.
  </div>
  <div class="border-t border-slate-700 mt-5 pt-5 text-left text-sm space-y-3">
    <div>
      <span class="text-orange-400">🐙 GitHub: </span>
      <span class="text-slate-300">git@github.com:sunrise-institute-courses/FoodFlow-api.git</span>
    </div>
    <div>
      <span class="text-orange-400">📧 Email: </span>
      <span class="text-slate-300">visakvok@gmail.com</span>
    </div>
  </div>
</div>

<div class="absolute bottom-5 left-0 right-0 text-slate-600 text-xs tracking-widest">
  SUNRISE INSTITUTE • FOODFLOW PROJECT
</div>