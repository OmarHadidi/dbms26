CREATE INDEX pk_box_id ON box(id);
CREATE INDEX pk_box_item_id ON box_item(id);
CREATE INDEX pk_box_operation_id ON box_operation(id);
CREATE INDEX pk_branch_id ON branch(id);
CREATE INDEX pk_department_id ON department(id);
CREATE INDEX pk_donation_id ON donation(id);
CREATE INDEX pk_donor_id ON donor(id);
CREATE INDEX pk_expenditure_id ON expenditure(id);
CREATE INDEX pk_expenditure_category_id ON expenditure_category(id);
CREATE INDEX pk_inventory_id ON inventory(id);
CREATE INDEX pk_item_id ON item(id);
CREATE INDEX pk_organization_id ON organization(id);
CREATE INDEX pk_organization_operation_id ON organization_operation(id);
CREATE INDEX pk_poor_family_id ON poor_family(id);
CREATE INDEX pk_poor_region_id ON poor_region(id);
CREATE INDEX pk_volunteer_id ON volunteer(id);
CREATE INDEX pk_volunteers_at_volunteer_id ON volunteers_at(volunteer_id);
CREATE INDEX pk_volunteers_at_branch_id ON volunteers_at(branch_id);
CREATE INDEX pk_worker_id ON worker(id);
CREATE INDEX pk_worker_phone_worker_id ON worker_phone(worker_id);

CREATE INDEX idx_department_branch_id ON department(branch_id);
CREATE INDEX idx_donation_donor_id ON donation(donor_id);
CREATE INDEX idx_donation_time ON donation(donation_time);
CREATE INDEX idx_box_item_item_id ON box_item(item_id);
CREATE INDEX idx_box_operation_operation_id ON box_operation(operation_id);
CREATE INDEX idx_box_operation_box_id ON box_operation(box_id);
CREATE INDEX idx_donor_name ON donor(name);
CREATE INDEX idx_expenditure_category_id ON expenditure(category_id);
CREATE INDEX idx_inventory_item_id ON inventory(item_id);
CREATE INDEX idx_item_category_id ON item(category);
CREATE INDEX idx_organization_operation_org_id ON organization_operation(organization_id);
CREATE INDEX idx_poor_family_region_id ON poor_family(region_id);
CREATE INDEX idx_poor_region_poorlevel ON poor_region(poorlevel);
CREATE INDEX idx_worker_department_id ON worker(department_id);
CREATE INDEX idx_worker_supervisor_id ON worker(supervisor_id);


CREATE OR REPLACE FUNCTION create_donation(donor_id IN NUMERIC, donation_time IN TIMESTAMP, amount IN NUMERIC, payment_method IN VARCHAR)
RETURNS NUMERIC
LANGUAGE plpgsql
AS $$
DECLARE id NUMERIC;
BEGIN
  id := nextval('donation_seq');

  INSERT INTO donation(id, donor_id, donation_time, amount, payment_method)
  VALUES(id, donor_id, donation_time, amount, payment_method);

  RETURN id;
END
$$;

CREATE OR REPLACE FUNCTION add_item(item_name IN VARCHAR, category IN VARCHAR, cost IN NUMERIC)
RETURNS NUMERIC
LANGUAGE plpgsql
AS $$
DECLARE id NUMERIC;
BEGIN
  id := nextval('item_seq');
  INSERT INTO item(id, name, category, cost)
  VALUES(id, item_name, item_category, item_cost);
  
  RETURN id;
END
$$;

CREATE OR REPLACE PROCEDURE add_item_to_box(box_id IN NUMERIC, item_id IN NUMERIC, quantity IN NUMERIC)
LANGUAGE plpgsql
AS $$
DECLARE id NUMERIC;
BEGIN
  id := nextval('box_item_seq');

  INSERT INTO box_item(id, box_id, item_id, quantity)
  VALUES(id, box_id, item_id, quantity);
END
$$;

CREATE OR REPLACE PROCEDURE add_item_to_inventory(item_id IN NUMERIC, quantity IN NUMERIC, manufacture_date date, expiry_date date)
LANGUAGE plpgsql
AS $$
DECLARE id NUMERIC;
BEGIN
  id := nextval('inventory_seq');

  INSERT INTO inventory(id, item_id, quantity, manufactory_date, expiry_date)
  VALUES(id, item_id, quantity, manufacture_date, expiry_date);
END
$$;
