INSERT INTO customer (id, name, email, phone, created_at)
VALUES
    (1, '홍길동', 'hong@example.com', '010-1111-1111', '2026-01-10 10:00:00'),
    (2, '김철수', 'kim@example.com', '010-2222-2222', '2026-02-15 11:30:00'),
    (3, '이영희', 'lee@example.com', '010-3333-3333', '2026-03-20 09:15:00'),
    (4, '박민수', 'park@example.com', '010-4444-4444', '2026-04-05 14:20:00'),
    (5, '최지우', 'choi@example.com', '010-5555-5555', '2026-05-12 16:45:00');


INSERT INTO orders
(customer_id, order_number, total_price, status)
VALUES
    (1, 'ORD001', 15000.00, 'PENDING'),
    (1, 'ORD002', 25000.00, 'PAID'),
    (2, 'ORD003', 30000.00, 'SHIPPED'),
    (2, 'ORD004', 12000.00, 'COMPLETED'),
    (3, 'ORD005', 45000.00, 'PAID'),
    (4, 'ORD006', 18000.00, 'PENDING'),
    (4, 'ORD007', 55000.00, 'COMPLETED'),
    (5, 'ORD008', 22000.00, 'SHIPPED');
