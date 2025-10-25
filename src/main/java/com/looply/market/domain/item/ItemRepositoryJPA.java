package com.looply.market.domain.item;

import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ItemRepositoryJPA {

    @Autowired
    EntityManager entityManager;
//    DataSource dataSource;

    // dataSource로 터널 뚫어보기
    /*public void makeConnection(){
        DataSourceUtils.getConnection(dataSource);
    }*/

//    private Map<Integer, Product> db = new HashMap<>();
//    int id = 1;

    public List<Item> findProducts(){
//        return new ArrayList<>(db.values());

//        TypedQuery<Product> query = entityManager.createQuery("SELECT p FROM Product p", Product.class);
//        List<Product> products = query.getResultList();
        return entityManager.createQuery("SELECT p FROM Product p", Item.class).getResultList();
    }

    public Item findProduct(int id){
//       return db.get(id);
        return entityManager.find(Item.class, id);
    }

    public void saveProduct(Item item) {
//        db.put(id++, product);
        entityManager.persist(item);
    }

    public void updateProduct(Item item){
//        db.put(id, product);
        entityManager.merge(item); // Json에 id가 포함되어 있어서 따로 지정할 필요가 없다.
    }

    public void deleteProduct(Item item){
//        db.put(id, product);
        entityManager.remove(item); // Json에 id가 포함되어 있어서 따로 지정할 필요가 없다.
    }
}
