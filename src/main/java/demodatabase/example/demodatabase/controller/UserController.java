package demodatabase.example.demodatabase.controller;

import demodatabase.example.demodatabase.dto.request.UserCreationRequest;
import demodatabase.example.demodatabase.entity.User;
import demodatabase.example.demodatabase.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/users")
    public User createUser(@RequestBody UserCreationRequest request) {
        return userService.createUser(request);
    }
}
