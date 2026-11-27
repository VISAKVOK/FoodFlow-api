DELETE FROM menu_category_tbl
WHERE category_id IN (1);

ALTER TABLE user_tbl DROP CONSTRAINT user_tbl_pkey;
ALTER TABLE promotion_tbl DROP CONSTRAINT fk_promotion;

ALTER TABLE app_user_tbl DROP COLUMN role;

DROP TABLE delivery_partners_tbl CASCADE;

DELETE FROM order_tbl
WHERE order_id in (1,2,4);

ALTER TABLE cart_item_tbl ADD COLUMN menu_item_id int;
ALTER TABLE app_user_tbl ADD COLUMN role VARCHAR(50);

ALTER TABLE user_tbl RENAME To app_user_tbl;

SELECT * FROM menu_item_add_ons_tbl;

SELECT item_id, item_name FROM menu_item_tbl;

DELETE FROM menu_item_tbl WHERE item_id = 6;
DELETE FROM menu_item_add_ons_tbl WHERE menu_item_add_ons_id = 4;




ALTER TABLE order_item_tbl
    DROP CONSTRAINT fk933a9gitw9muntq7738gfgrxs;