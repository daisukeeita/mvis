INSERT INTO iam.users (id, username, password_hash, role, first_name, last_name, phone_number, created_at, updated_at)
VALUES (1, 'ADMIN-01', '1234', 'ADMIN', 'Admin', '0001', 'Phone-0001', NOW(), NOW()),
       (2, 'CASHIER-01', '1234', 'CASHIER', 'Cashier', '0001', 'Phone-0002', NOW(), NOW()),
       (3, 'ENCODER-01', '1234', 'ENCODER', 'Encoder', '0001', 'Phone-0003', NOW(), NOW()),
       (4, 'TECHNICIAN-01', '1234', 'TECHNICIAN', 'Technician', '0001', 'Phone-0004', NOW(), NOW());
INSERT INTO iam.admins (user_id) VALUES (1);
INSERT INTO iam.cashiers (user_id) VALUES (2);
INSERT INTO iam.encoders (user_id) VALUES (3);
INSERT INTO iam.technicians (user_id, authorization_id, expiration_date)
VALUES (4, 'AUTH-0001', '2029-11-05');

INSERT INTO shared.number_sequence (sequence_type, site_code, series, sequence_date, last_value)
VALUES ('MVIR', '54321', '-', '2026-12-16', 1),
       ('MVIR', '54321', '-', '2026-12-16', 2),
       ('MVIR', '54321', '-', '2026-12-16', 3),
       ('MVIR', '54321', '-', '2026-12-16', 4),
       ('QUEUE', '54321', 'A', '2026-12-16', 1),
       ('QUEUE', '54321', 'A', '2026-12-16', 2),
       ('QUEUE', '54321', 'B', '2026-12-16', 1),
       ('QUEUE', '54321', 'B', '2026-12-16', 2);

INSERT INTO fleet.vehicle_owners (id, name, address)
VALUES ('01a27e2d-554c-7e66-8382-3b254cee692f', 'SAMPLE-CUSTOMER-1', 'SAMPLE-ADDRESS-1');

INSERT INTO fleet.vehicles 
  (id, owner_id, plate_number, mv_file_number, engine_number, chassis_number, fuel_type, hybrid_type, category_type, manufacturer, brand, color, 
    engine_capacity, model_year, mileage, maximum_total_weight, date_first_registration)
VALUES ('01a27e2d-554c-71c3-81f7-be6628b0a8fa', '01a27e2d-554c-7e66-8382-3b254cee692f', 'PLATE-001', 'MV-FILE-001', 'ENGINE-001', 'CHASSIS-001', 'GAS', null, 'SPORTS UTILITY VEHICLE', 'TOYOTA', 'COROLLA CROSS 1', 'PLATINUM WP MICA/ATTITUDE BL.',
        1234, 2023, 19626, 1850, '2023-01-13'),
      ('01a27e2d-554c-718c-9fe5-c235e0b17f6c', '01a27e2d-554c-7e66-8382-3b254cee692f', 'PLATE-002', 'MV-FILE-002', 'ENGINE-002', 'CHASSIS-002', 'DIESEL', null, 'SPORTS UTILITY VEHICLE', 'TOYOTA', 'COROLLA CROSS 1', 'PLATINUM WP MICA/ATTITUDE BL.',
        1234, 2023, 19626, 1850, '2023-01-13'),
      ('01a27e2d-554c-70cb-9bcf-7a32320ff6b6', '01a27e2d-554c-7e66-8382-3b254cee692f', 'PLATE-003', 'MV-FILE-003', 'ENGINE-003', 'CHASSIS-003', 'HYBRID', 'HYBRID_DIESEL', 'SPORTS UTILITY VEHICLE', 'TOYOTA', 'COROLLA CROSS 1', 'PLATINUM WP MICA/ATTITUDE BL.',
        1234, 2023, 19626, 1850, '2023-01-13'),
      ('01a27e2d-554c-757d-8f25-075a9fdfdae8', '01a27e2d-554c-7e66-8382-3b254cee692f', 'PLATE-004', 'MV-FILE-004', 'ENGINE-004', 'CHASSIS-004', 'HYBRID', 'HYBRID_GAS', 'SPORTS UTILITY VEHICLE', 'TOYOTA', 'COROLLA CROSS 1', 'PLATINUM WP MICA/ATTITUDE BL.',
        1234, 2023, 19626, 1850, '2023-01-13');

INSERT INTO fleet.vehicle_test_limits (id, light_intensity, brake_service_eff, brake_parking_eff, brake_service_diff, sideslip_deviation, suspension_deviation, speed_deviation, sound_level, emission_hc, emission_co, opacity_k)
VALUES ('01a27e2d-554c-71c3-81f7-be6628b0a8fa', '>=10000', '>=50', '>=20', '>=50', '<=7', '>=21', '<=20', '<=99', '<=100', '<=0.25', null),
       ('01a27e2d-554c-718c-9fe5-c235e0b17f6c', '>=10000', '>=50', '>=20', '>=50', '<=7', '>=21', '<=20', '<=99', null, null, '<=1'),
       ('01a27e2d-554c-70cb-9bcf-7a32320ff6b6', '>=10000', '>=50', '>=20', '>=50', '<=7', '>=21', '<=20', '<=99', '<=100', '<=0.25', null),
       ('01a27e2d-554c-757d-8f25-075a9fdfdae8', '>=10000', '>=50', '>=20', '>=50', '<=7', '>=21', '<=20', '<=99', null, null, '<=1');

INSERT INTO fleet.vehicle_other_details (id, category, historic_vehicle, equivalent_inertia, circulation_date, traction_type, number_of_axes, vin, turbo, presence_of_catalytic_converter)
VALUES ('01a27e2d-554c-71c3-81f7-be6628b0a8fa', 'SUV', 'NA', 1234, '2023-01-01', 'NA', null, null, 'NA', 'NA'),
      ('01a27e2d-554c-718c-9fe5-c235e0b17f6c', 'SUV', 'NA', 1234, '2023-01-01', 'NA', null, null, 'NA', 'NA'),
      ('01a27e2d-554c-70cb-9bcf-7a32320ff6b6', 'SUV', 'NA', 1234, '2023-01-01', 'NA', null, null, 'NA', 'NA'),
      ('01a27e2d-554c-757d-8f25-075a9fdfdae8', 'SUV', 'NA', 1234, '2023-01-01', 'NA', null, null, 'NA', 'NA');

INSERT INTO operations.queue_tickets (id, site_code, queue_date, prefix, sequence_number, queue_key, display, status, issued_at)
VALUES ('01a27e2d-554c-76b9-af37-9668532ac0c3', 54321, '2026-12-16', 'A', 1, 'QUEUE-54321-20261236-A0001', 'A-01', 'WAITING', NOW()),
       ('01a27e2d-554c-7bef-a86b-7f4fff185f95', 54321, '2026-12-16', 'A', 2, 'QUEUE-54321-20261236-A0002', 'A-02', 'WAITING', NOW()),
       ('01a27e2d-554c-76e3-be9a-bfea9dbfbd1e', 54321, '2026-12-16', 'B', 1, 'QUEUE-54321-20261236-B0001', 'B-01', 'WAITING', NOW()),
       ('01a27e2d-554c-7d25-991e-c22cec60a159', 54321, '2026-12-16', 'B', 2, 'QUEUE-54321-20261236-B0002', 'B-02', 'WAITING', NOW());

INSERT INTO inspection.inspection_orders (id, owner_id, vehicle_id, queue_ticket_id, reference_code, site_code, reference_sequence, reference_date,
                                          test_type, category_type, classification_type, fuel_type, hybrid_type, status, result, snapshot_owner_name,
                                          snapshot_owner_address, snapshot_plate_number, snapshot_mv_file_number, snapshot_engine_number, snapshot_chassis_number, 
                                          snapshot_manufacturer, snapshot_brand, snapshot_body_type, snapshot_color, snapshot_engine_capacity, snapshot_model_year, snapshot_mileage,
                                          snapshot_maximum_total_weight, snapshot_date_first_registration, snapshot_light_intensity, snapshot_brake_service_eff, snapshot_brake_parking_eff,
                                          snapshot_brake_service_diff, snapshot_sideslip_deviation, snapshot_suspension_deviation, snapshot_speed_deviation, snapshot_sound_level,
                                          snapshot_emission_hc, snapshot_emission_co, snapshot_opacity_k, encoded_at)
VALUES ('01a27e2d-554c-7cbe-a262-1e1807ad0b93', '01a27e2d-554c-7e66-8382-3b254cee692f', '01a27e2d-554c-71c3-81f7-be6628b0a8fa', '01a27e2d-554c-76b9-af37-9668532ac0c3', '54321-20261216-0001', '54321', 1, '2026-12-16', 'FULL_TEST', 'LIGHT_VEHICLE', 'PRIVATE', 'GAS', null, 'REGISTERED', 'NOT_TESTED', 'SAMPLE-CUSTOMER-1', 'SAMPLE-ADDRESS-1', 'PLATE-001', 'MV-FILE-001', 'ENGINE-001', 'CHASSIS-001', 'TOYOTA', 'COROLLA CROSS 1', 'SPORTS UTILITY VEHICLE', 'PLATINUM WP MICA/ATTITUDE BL.', 1234, 2023, 19626, 1850, '2023-01-13', '>=10000', '>=50', '>=20', '>=50', '<=7', '>=21', '<=20', '<=99', '<=100', '<=0.25', null, NOW()),
       ('01a27e2d-554c-75cc-89c1-312ac7811fe3', '01a27e2d-554c-7e66-8382-3b254cee692f', '01a27e2d-554c-718c-9fe5-c235e0b17f6c', '01a27e2d-554c-7bef-a86b-7f4fff185f95', '54321-20261216-0002', '54321', 2, '2026-12-16', 'FULL_TEST', 'LIGHT_VEHICLE', 'PRIVATE', 'DIESEL', null, 'REGISTERED', 'NOT_TESTED', 'SAMPLE-CUSTOMER-1', 'SAMPLE-ADDRESS-1', 'PLATE-002', 'MV-FILE-002', 'ENGINE-002', 'CHASSIS-002', 'TOYOTA', 'COROLLA CROSS 1', 'SPORTS UTILITY VEHICLE', 'PLATINUM WP MICA/ATTITUDE BL.', 1234, 2023, 19626, 1850, '2023-01-13', '>=10000', '>=50', '>=20', '>=50', '<=7', '>=21', '<=20', '<=99', null, null, '<=1', NOW()),
       ('01a27e2d-554c-70db-a1f4-ac759393c51f', '01a27e2d-554c-7e66-8382-3b254cee692f', '01a27e2d-554c-70cb-9bcf-7a32320ff6b6', '01a27e2d-554c-76e3-be9a-bfea9dbfbd1e', '54321-20261216-0003', '54321', 3, '2026-12-16', 'FULL_TEST', 'LIGHT_VEHICLE', 'PRIVATE', 'HYBRID', 'HYBRID_GAS', 'REGISTERED', 'NOT_TESTED', 'SAMPLE-CUSTOMER-1', 'SAMPLE-ADDRESS-1', 'PLATE-003', 'MV-FILE-003', 'ENGINE-003', 'CHASSIS-003', 'TOYOTA', 'COROLLA CROSS 1', 'SPORTS UTILITY VEHICLE', 'PLATINUM WP MICA/ATTITUDE BL.', 1234, 2023, 19626, 1850, '2023-01-13', '>=10000', '>=50', '>=20', '>=50', '<=7', '>=21', '<=20', '<=99', '<=100', '<=0.25', null, NOW()),
       ('01a27e2d-554c-7207-a1b4-b38ccf74e423', '01a27e2d-554c-7e66-8382-3b254cee692f', '01a27e2d-554c-757d-8f25-075a9fdfdae8', '01a27e2d-554c-7d25-991e-c22cec60a159', '54321-20261216-0004', '54321', 4, '2026-12-16', 'FULL_TEST', 'LIGHT_VEHICLE', 'PRIVATE', 'HYBRID', 'HYBRID_DIESEL', 'REGISTERED', 'NOT_TESTED', 'SAMPLE-CUSTOMER-1', 'SAMPLE-ADDRESS-1', 'PLATE-004', 'MV-FILE-004', 'ENGINE-004', 'CHASSIS-004', 'TOYOTA', 'COROLLA CROSS 1', 'SPORTS UTILITY VEHICLE', 'PLATINUM WP MICA/ATTITUDE BL.', 1234, 2023, 19626, 1850, '2023-01-13', '>=10000', '>=50', '>=20', '>=50', '<=7', '>=21', '<=20', '<=99', null, null, '<=1', NOW());


