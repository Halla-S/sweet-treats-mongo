INSERT INTO courier (name, charge, fridge, start_time,end_time,max_distance,cost,tipping) VALUES ('Bobby', 1.75, true, '09:00', '13:00', 5,0,0);
INSERT INTO courier (name, charge, fridge, start_time,end_time,max_distance,cost,tipping) VALUES ('Martin', 1.5, false, '09:00', '17:00', 3,0,0);
INSERT INTO courier (name, charge, fridge, start_time,end_time,max_distance,cost,tipping) VALUES ('Geoff', 2.0, true, '10:00', '16:00', 4,0,0);
INSERT INTO customer (order_time, distance, fridge_required) VALUES ('10:00',9, true);
INSERT INTO customer (order_time, distance, fridge_required) VALUES ('16:00', 2, false);
INSERT INTO customer (order_time, distance, fridge_required) VALUES ('11:00', 3, true);
INSERT INTO customer (order_time, distance, fridge_required) VALUES ('11:00', 3, false);
INSERT INTO customer (order_time, distance, fridge_required) VALUES ('09:30', 5, true);