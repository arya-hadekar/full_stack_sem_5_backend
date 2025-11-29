package com.rcoem.sms.application.mapper;

import com.rcoem.sms.application.dto.UserDetails;
import com.rcoem.sms.domain.entities.UserInfo;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDetails toDto(UserInfo userInfo) {
        if (userInfo == null) return null;

        return UserDetails.builder()
                .id(userInfo.getId())
                .name(userInfo.getName())
                .email(userInfo.getEmail())
                .password(userInfo.getPassword())
                .type(userInfo.getType())
                .gender(userInfo.getGender())
                .mobileNumber(userInfo.getMobileNumber())
                .dateOfBirth(userInfo.getDateOfBirth())
                .build();
    }

    public UserInfo toEntity(UserDetails userDetails) {
        if (userDetails == null) return null;

        return UserInfo.builder()
                .id(userDetails.getId())
                .name(userDetails.getName())
                .email(userDetails.getEmail())
                .password(userDetails.getPassword())
                .type(userDetails.getType())
                .gender(userDetails.getGender())
                .mobileNumber(userDetails.getMobileNumber())
                .dateOfBirth(userDetails.getDateOfBirth())
                .build();
    }
}
