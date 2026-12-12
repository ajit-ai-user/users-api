package com.example.usersapi;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController {

    @GetMapping("/users")
    public List<User> getUsers() {
        return Arrays.asList(
            new User(1L, "Alice Johnson",  "alice@example.com",  "Admin"),
            new User(2L, "Bob Smith",      "bob@example.com",    "Developer"),
            new User(3L, "Carol Williams", "carol@example.com",  "Designer"),
            new User(4L, "David Brown",    "david@example.com",  "Developer"),
            new User(5L, "Eve Davis",      "eve@example.com",    "Manager")
        );
    }
}