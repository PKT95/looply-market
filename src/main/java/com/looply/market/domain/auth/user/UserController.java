package com.looply.market.domain.auth.user;

import com.looply.market.domain.auth.user.dto.UserModifyRequestDto;
import com.looply.market.domain.auth.user.dto.UserRegisterRequestDto;
import com.looply.market.domain.auth.user.dto.UserResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/users")
    public List<UserResponseDto> findUsers(){
        return userService.findUsers();
    }

    @GetMapping("/users/{id}")
    public UserResponseDto findUser(@PathVariable("id") int id){
        return userService.findUser(id);
    }

    @PostMapping("/users")
    public void registerUser(@RequestBody UserRegisterRequestDto userRegisterRequestDto){
        userService.registerUser(userRegisterRequestDto);
    }

    @PutMapping("/users/{id}")
    public void modifyUserInfo(@PathVariable("id") int id, @RequestBody UserModifyRequestDto userModifyRequestDto){
        userService.modifyUserInfo(id, userModifyRequestDto);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUserInfo(@PathVariable("id") int id){
        userService.deleteUserInfo(id);
    }
}
