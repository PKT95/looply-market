package com.looply.market.domain.item;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "items")
public class Item {

    @Id
    private int id;
    private String name;
    private int price;
    private String description;

    // Hibernate는 내부적으로 엔티티를 리플렉션(reflection)을 통해 인스턴스화하기 때문에, 파라미터 없는 기본 생성자가 꼭 필요하다.
    // JPA 스펙에서도 명시되어 있는 요구사항
    public Item() {
    }

    public Item(int id, String name, int price, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
