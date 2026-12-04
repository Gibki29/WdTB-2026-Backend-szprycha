-- Dane tylko dla testu P2 (data.sql zostaje bez zmian).
-- Drugie zgłoszenie Agnieszki Kamińskiej (customer_id = 4) też w statusie READY:
-- bez distinct Agnieszka pojawiłaby się w wyniku dwa razy.
insert into repair_order (customer_id, problem_description, status, received_at, estimated_cost, bike_brand, bike_model) values
    (4, 'Regulacja przerzutki po serwisie amortyzatora', 'READY', '2026-10-28 14:20:00', 40.00, 'Kross', 'Hexagon 3.0');
