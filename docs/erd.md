# ERD (Textual)

Entities:
- User(id, username, password, roles)
- Customer(id, name, email, mobile)
- Product(id, name, description, price, stock)
- Order(id, customer_id, status, created_at)
- OrderItem(id, order_id, product_id, quantity, unit_price)
- Invoice(id, order_id, invoice_number, total_amount, created_at)

Relationships:
- Customer 1—* Order
- Order 1—* OrderItem, OrderItem *—1 Product
- Order 1—1 Invoice
