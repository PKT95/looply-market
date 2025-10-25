package com.looply.market.oauth.dto;

//import com.example.oauth.domain.user.entity.Role;
import com.looply.market.domain.auth.user.User;
import com.looply.market.oauth.provider.GoogleUserInfo;
import com.looply.market.oauth.provider.OAuth2Provider;
import com.looply.market.oauth.provider.OAuth2UserInfo;
import lombok.Builder;
import lombok.Getter;

import java.util.Map;

@Getter
@Builder
public class OAuth2Attributes {

    private Map<String, Object> attributes;
    private String nameAttributeKey;
    private String providerId;
    private String provider;
    private String email;
    private String name;
    private String imageUrl;

    public static OAuth2Attributes of(String registrationId,
                                      String userNameAttributeName,
                                      Map<String, Object> attributes) {

        OAuth2Provider oAuth2Provider = OAuth2Provider.fromRegistrationId(registrationId);

        switch (oAuth2Provider) {
            case GOOGLE:
                return ofGoogle(userNameAttributeName, attributes);
            // case KAKAO:
            //     return ofKakao(userNameAttributeName, attributes);
            // case NAVER:
            //     return ofNaver(userNameAttributeName, attributes);
            default:
                throw new IllegalArgumentException("Unsupported provider: " + registrationId);
        }
    }

    private static OAuth2Attributes ofGoogle(String userNameAttributeName,
                                             Map<String, Object> attributes) {
        OAuth2UserInfo userInfo = new GoogleUserInfo(attributes);

        return OAuth2Attributes.builder()
                .providerId(userInfo.getProviderId())
                .provider(userInfo.getProvider())
                .email(userInfo.getEmail())
                .name(userInfo.getName())
                .imageUrl(userInfo.getImageUrl())
                .attributes(attributes)
                .nameAttributeKey(userNameAttributeName)
                .build();
    }

    /*public User toEntity() {
        return User.builder()
                .email(email)
                .name(name)
                .imageUrl(imageUrl)
                .provider(provider)
                .providerId(providerId)
//                .role(Role.USER)
                .build();
    }*/
}