package com.looply.market.domain.item.dto;

import com.looply.market.domain.item.Item;

public class ItemResponseDto {

    private int id;
    private String name;
    private int price;
    private String description;

    public ItemResponseDto(int id, String name, int price, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    // Entity → DTO 변환 메서드
    public static ItemResponseDto fromEntity(Item item) {
        return new ItemResponseDto(
                item.getId(),
                item.getName(),
                item.getPrice(),
                item.getDescription()
        );
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }
}
