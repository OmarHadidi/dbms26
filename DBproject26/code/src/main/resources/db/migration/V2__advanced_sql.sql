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




-- 1. Donor Donation Summary
-- Shows the total donations made by each donor.

CREATE VIEW v_donor_donation_summary AS
SELECT
    d.id AS donor_id,
    d.name AS donor_name,
    COUNT(dn.id) AS donation_count,
    COALESCE(SUM(dn.amount), 0) AS total_donated,
    MAX(dn.donation_time) AS last_donation_time
FROM donor d
LEFT JOIN donation dn
    ON dn.donor_id = d.id
GROUP BY
    d.id,
    d.name;


-- 2. Item Inventory Summary
-- Shows the available quantity and stock value of each item.

CREATE VIEW v_item_inventory_summary AS
SELECT
    i.id AS item_id,
    i.name AS item_name,
    i.category,
    i.cost AS unit_cost,
    COALESCE(SUM(inv.quantity), 0) AS total_quantity,
    COUNT(inv.id) AS inventory_batches,
    MIN(inv.expiry_date) AS earliest_expiry_date,
    COALESCE(SUM(inv.quantity), 0) * COALESCE(i.cost, 0)
        AS estimated_stock_value
FROM item i
LEFT JOIN inventory inv
    ON inv.item_id = i.id
GROUP BY
    i.id,
    i.name,
    i.category,
    i.cost;


-- 3. Expenditure Category Summary
-- Provides statistics for each expenditure category.

CREATE MATERIALIZED VIEW mv_expenditure_category_summary AS
SELECT
    c.id AS category_id,
    c.name AS category_name,
    COUNT(e.id) AS expenditure_count,
    COALESCE(SUM(e.amount), 0) AS total_spent,
    COALESCE(ROUND(AVG(e.amount)::numeric, 2), 0)
        AS average_expenditure,
    COALESCE(MAX(e.amount), 0) AS largest_expenditure
FROM expenditure_category c
LEFT JOIN expenditure e
    ON e.category_id = c.id
GROUP BY
    c.id,
    c.name;


-- 4. Branch Activity Summary
-- Shows departments, workers, payroll and volunteers for each branch.

CREATE MATERIALIZED VIEW mv_branch_activity_summary AS
SELECT
    b.id AS branch_id,
    b.city,
    b.country,
    COALESCE(dep.department_count, 0) AS department_count,
    COALESCE(wrk.worker_count, 0) AS worker_count,
    COALESCE(wrk.total_payroll, 0) AS total_payroll,
    COALESCE(vol.volunteer_count, 0) AS volunteer_count
FROM branch b

-- Count departments in each branch
LEFT JOIN (
    SELECT
        branch_id,
        COUNT(*) AS department_count
    FROM department
    GROUP BY branch_id
) dep
    ON dep.branch_id = b.id

-- Calculate the number of workers and total payroll
LEFT JOIN (
    SELECT
        d.branch_id,
        COUNT(w.id) AS worker_count,
        SUM(w.salary) AS total_payroll
    FROM department d
    JOIN worker w
        ON w.department_id = d.id
    GROUP BY d.branch_id
) wrk
    ON wrk.branch_id = b.id

-- Count unique volunteers assigned to each branch
LEFT JOIN (
    SELECT
        branch_id,
        COUNT(DISTINCT volunteer_id) AS volunteer_count
    FROM volunteers_at
    GROUP BY branch_id
) vol
    ON vol.branch_id = b.id;
