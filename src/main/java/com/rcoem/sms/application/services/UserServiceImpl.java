package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.StudentDetails;
import com.rcoem.sms.application.dto.UserDetails;
import com.rcoem.sms.application.mapper.UserMapper;
import com.rcoem.sms.domain.entities.UserInfo;
import com.rcoem.sms.domain.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserMapper userMapper;

    @Autowired
    StudentService studentService;

    @Override
    public UserDetails registerUser(UserDetails userDetails) {

        try {
            // Validate required fields (prevents null errors)
            if (userDetails.getEmail() == null || userDetails.getPassword() == null || userDetails.getType() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing required fields");
            }

            // Generate clean unique user ID
            String uid = "USER-" + UUID.randomUUID().toString().substring(0, 8);
            userDetails.setId(uid);

            // Save main user
            UserInfo saved = userRepository.save(userMapper.toEntity(userDetails));
            UserDetails response = userMapper.toDto(saved);

            // Create student entry if type == "student"
            if ("student".equalsIgnoreCase(userDetails.getType())) {

                StudentDetails sd = StudentDetails.builder()
                        .id(uid)
                        .name(userDetails.getName())
                        .email(userDetails.getEmail())
                        .gender(userDetails.getGender())
                        .points(0)
                        .department("N/A")
                        .course("N/A")
                        .rollNo("N/A")
                        .build();

                studentService.createStudent(sd);
            }

            return response;

        } catch (Exception ex) {
            ex.printStackTrace();
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Registration failed: " + ex.getMessage()
            );
        }
    }

    @Override
    public UserDetails signInUser(String email, String password) {

        UserInfo user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (!user.getPassword().equals(password)) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid credentials"
            );
        }

        return userMapper.toDto(user);
    }

    @Override
    public UserDetails getUserDetails(UserDetails userDetails) {
        return null;
    }

    @Override
    public void updateUserType(UserDetails userDetails) {

    }
}
