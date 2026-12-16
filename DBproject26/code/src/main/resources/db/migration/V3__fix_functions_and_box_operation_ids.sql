-- box_operation had no id generator, so inserts failed
CREATE SEQUENCE box_operation_seq START WITH 1 INCREMENT BY 1;

-- donation ids are numbered per donor (PK is donor_id + id), there is no donation_seq
CREATE OR REPLACE FUNCTION create_donation(donor_id IN NUMERIC, donation_time IN TIMESTAMP, amount IN NUMERIC, payment_method IN VARCHAR)
RETURNS NUMERIC
LANGUAGE plpgsql
AS $$
DECLARE new_id NUMERIC;
BEGIN
  SELECT COALESCE(MAX(d.id), 0) + 1 INTO new_id
  FROM donation d
  WHERE d.donor_id = create_donation.donor_id;

  INSERT INTO donation(id, donor_id, donation_time, amount, payment_method)
  VALUES(new_id, donor_id, donation_time, amount, payment_method);

  RETURN new_id;
END
$$;

-- the insert used item_category and item_cost, which are not parameter names
CREATE OR REPLACE FUNCTION add_item(item_name IN VARCHAR, category IN VARCHAR, cost IN NUMERIC)
RETURNS NUMERIC
LANGUAGE plpgsql
AS $$
DECLARE id NUMERIC;
BEGIN
  id := nextval('item_seq');

  INSERT INTO item(id, name, category, cost)
  VALUES(id, item_name, category, cost);

  RETURN id;
END
$$;
