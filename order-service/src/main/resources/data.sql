INSERT INTO orders_table(order_date,total_amount,order_status) VALUES('2026-12-10 10:30:00',2500.00,'PLACED');
INSERT INTO orders_table(order_date,total_amount,order_status) VALUES('2026-12-11 14:15:00',5200.00,'SHIPPED');
INSERT INTO orders_table(order_date,total_amount,order_status) VALUES('2026-12-12 09:45:00',1800.00,'DELIVERED');

INSERT INTO order_item(quantity,unit_price,sub_total,order_id) VALUES(2,500.00,1000.00,1);
INSERT INTO order_item(quantity,unit_price,sub_total,order_id) VALUES(3,500.00,1500.00,1);

INSERT INTO order_item(quantity,unit_price,sub_total,order_id) VALUES(2,2000.00,4000.00,2);
INSERT INTO order_item(quantity,unit_price,sub_total,order_id) VALUES(1,1200.00,1200.00,2);

INSERT INTO order_item(quantity,unit_price,sub_total,order_id) VALUES(4,300.00,1200.00,3);
INSERT INTO order_item(quantity,unit_price,sub_total,order_id) VALUES(2,300.00,600.00,3);