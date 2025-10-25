package com.looply.market.domain.item;

import com.looply.market.domain.item.dto.ItemCreateRequestDto;
import com.looply.market.domain.item.dto.ItemResponseDto;
import com.looply.market.domain.item.dto.ItemUpdateRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ItemService {

//    private ItemRepositoryJPA itemRepositoryJPA;

    @Autowired
    ItemRepository itemRepository;

    @Transactional(readOnly = true)
    public List<ItemResponseDto> findItems(){
        return itemRepository.findAll()
                             .stream()
                             .map(ItemResponseDto::fromEntity) // Entity → DTO 변환
                             .toList();
    }

    @Transactional(readOnly = true)
    public ItemResponseDto findItem(int id){
        return itemRepository.findById(id)
                .map(ItemResponseDto::fromEntity) // Entity → DTO 변환
                .orElseThrow(() -> new RuntimeException("상품을 찾을 수 없습니다. id=" + id));
    }

    @Transactional
    public void saveItem(ItemCreateRequestDto itemCreateRequestDto){
        itemRepository.save(itemCreateRequestDto.toEntity());
    }

    @Transactional
    public void updateItem(ItemUpdateRequestDto itemUpdateRequestDto){
        itemRepository.findById(itemUpdateRequestDto.getId()).orElseThrow();
        itemRepository.save(itemUpdateRequestDto.toEntity()); // update 실행
    }

    @Transactional
    public void deleteItem(ItemUpdateRequestDto itemUpdateRequestDto){
        itemRepository.delete(itemUpdateRequestDto.toEntity());
    }
}
