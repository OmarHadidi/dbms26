package com.mycompany.code.data_seeding;

import java.time.LocalDate;

import com.mycompany.code.food.BOX;
import com.mycompany.code.food.BOX_ITEM;
import com.mycompany.code.food.BOX_OPERATION;
import com.mycompany.code.food.INVENTORY;
import com.mycompany.code.food.ITEM;
import com.mycompany.code.food.ORGANIZATION;
import com.mycompany.code.food.ORGANIZATION_OPERATION;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class Food {
    private EntityManagerFactory emf;

    public Food(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public ITEM insertItem(EntityManagerFactory emf,  Long cost, String name, String category) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // create an object from ITEM class
            ITEM item = new ITEM( cost, name, category);

            // save changes
            em.persist(item);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Item inserted successfully: " + name);
            return item;

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            
        } finally {
            // close the connection
            em.close();
        }
        return null;
    }

    public INVENTORY insertInventory(EntityManagerFactory emf,  long quantity,
                                       LocalDate expiryDate, LocalDate manufactoryDate, Long itemId) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // find the related ITEM
            ITEM item = em.find(ITEM.class, itemId);

            // create an object from INVENTORY class
            INVENTORY inv = new INVENTORY( quantity, expiryDate, manufactoryDate);
            inv.setItem(item);

            // save changes
            em.persist(inv);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Inventory inserted successfully: ID " + inv.getId());

            return inv;

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            
        } finally {
            // close the c
            // return null;onnection
            em.close();
        }
        return null;
    }

    public BOX insertBox(EntityManagerFactory emf, String description, Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // create an object from BOX class
            BOX box = new BOX(description);

            // save changes
            em.persist(box);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Box inserted successfully: " + description);
            return box;

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            
        } finally {
            // close the connection
            em.close();
        }
        return null;
    }

    public ORGANIZATION insertOrganization(EntityManagerFactory emf,  String region,
                                          String nationality, String name) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // create an object from ORGANIZATION class
            ORGANIZATION org = new ORGANIZATION( region, nationality, name);

            // save changes
            em.persist(org);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Organization inserted successfully: " + name);
            return org;

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            
        } finally {
            // close the connection
            em.close();
        }
        return null;
    }

    public ORGANIZATION_OPERATION insertOrganizationOperation(EntityManagerFactory emf,
                                                          String handedAt, Long orgId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            ORGANIZATION org = em.find(ORGANIZATION.class, orgId);
            if (org == null) {
                throw new IllegalArgumentException("No organization with id " + orgId);
            }
            ORGANIZATION_OPERATION op = new ORGANIZATION_OPERATION(handedAt);
            op.setOrganization(org);
            em.persist(op);

            em.getTransaction().commit();
            return op;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Operation: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public BOX_ITEM addItemToBox(EntityManagerFactory emf,  Long quantity, Long boxId, Long itemId) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // find related BOX and ITEM
            BOX box = em.find(BOX.class, boxId);
            ITEM item = em.find(ITEM.class, itemId);

            // create an object from BOX_ITEM class
            BOX_ITEM boxItem = new BOX_ITEM();
            // boxItem.setId(id);
            boxItem.setQuantity(quantity);
            boxItem.setBox(box);
            boxItem.setItem(item);

            // save changes
            em.persist(boxItem);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Box Item inserted successfully: ID " + boxItem.getId());
            return boxItem;

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            
        } finally {
            // close the connection
            em.close();
        }
        return null;
    }

    public BOX_OPERATION insertBoxOperation(EntityManagerFactory emf,  Long amount,
                                          Long boxId, Long operationId) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // find related BOX and ORGANIZATION_OPERATION
            BOX box = em.find(BOX.class, boxId);
            ORGANIZATION_OPERATION operation = em.find(ORGANIZATION_OPERATION.class, operationId);

            // create an object from BOX_OPERATION class
            BOX_OPERATION boxOp = new BOX_OPERATION();
            // boxOp.setId(id);
            boxOp.setAmount(amount);
            boxOp.setBox(box);
            boxOp.setOperation(operation);

            // save changes
            em.persist(boxOp);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Box Operation inserted successfully: ID " + boxOp.getId());
            return boxOp;

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            
        } finally {
            // close the connection
            em.close();
        }
        return null;
    }
}
