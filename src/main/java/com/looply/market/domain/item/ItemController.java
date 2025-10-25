package com.looply.market.domain.item;

import com.looply.market.domain.item.dto.ItemCreateRequestDto;
import com.looply.market.domain.item.dto.ItemResponseDto;
import com.looply.market.domain.item.dto.ItemUpdateRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ItemController {

    @Autowired
    private ItemService itemService;

    // 전체 상품 조회
    @GetMapping("/items")
    public List<ItemResponseDto> findProdcuts(){
        return itemService.findItems();
    }

    // 개별 상품 조회
    @GetMapping("/items/{id}")
    public ItemResponseDto findProdcut(@PathVariable("id") int id){
        return itemService.findItem(id);
    }

    // 상품 입력
    // @RequestParam (value="name") : url parameter
    @PostMapping("/items")
    public void saveItem(@RequestBody ItemCreateRequestDto itemCreateRequestDto){
        itemService.saveItem(itemCreateRequestDto);
    }

    // 상품 수정
    @PutMapping("/items")
    public void updateItem(@RequestBody ItemUpdateRequestDto itemUpdateRequestDto){
        itemService.updateItem(itemUpdateRequestDto);
    }

    // 상품 삭제
    @DeleteMapping("/items")
    public void deleteItem(@RequestBody ItemUpdateRequestDto itemUpdateRequestDto){
        itemService.deleteItem(itemUpdateRequestDto);
    }
}
