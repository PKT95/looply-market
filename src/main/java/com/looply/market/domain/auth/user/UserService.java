package com.looply.market.domain.auth.user;

import com.looply.market.domain.auth.user.dto.UserModifyRequestDto;
import com.looply.market.domain.auth.user.dto.UserRegisterRequestDto;
import com.looply.market.domain.auth.user.dto.UserResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto>  findUsers(){
        return userRepository.findAll()
                .stream()
                .map(UserResponseDto::fromEntity) // Entity → DTO 변환
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponseDto findUser(int id){
        return userRepository.findById(id)
                .map(UserResponseDto::fromEntity) // Entity → DTO 변환
                .orElseThrow(() -> new RuntimeException("계정을 찾을 수 없습니다. id=" + id));
    }

    public void registerUser(UserRegisterRequestDto userRegisterRequestDto){
        String encodedPassword = passwordEncoder.encode(userRegisterRequestDto.getPassword());
        userRegisterRequestDto.setPassword(encodedPassword);
        userRepository.save(User.fromRegister(userRegisterRequestDto));
    }

    public void modifyUserInfo(int id, UserModifyRequestDto userModifyRequestDto){
        User user = userRepository.findById(id).orElseThrow();
        user.fromModify(userModifyRequestDto);
        userRepository.save(user);
    }

    public void deleteUserInfo(int id){
        User user = userRepository.findById(id).orElseThrow();
        user.fromSoftDelete();
        userRepository.save(user);
    }
}
