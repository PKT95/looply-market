package com.looply.market.domain.item.dto;

import com.looply.market.domain.item.Item;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class ItemCreateRequestDto {

    private int id;

    @NotBlank(message = "상품명은 필수입니다.")
    private String name;

    @NotBlank(message = "가격은 필수입니다.")
    @PositiveOrZero
    private int price;

    private String description;

    // Entity → DTO 변환 메서드
    public Item toEntity() {
        return new Item(
                this.getId(),
                this.getName(),
                this.getPrice(),
                this.getDescription()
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
