package bryte.web.app.IOBank.controller;

import bryte.web.app.IOBank.dto.UserDto;
import bryte.web.app.IOBank.entity.User;
import bryte.web.app.IOBank.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody UserDto userDto) {
        return ResponseEntity.ok(userService.registerUser(userDto));
    }

    @PostMapping("/auth")
    public ResponseEntity<?> authenticateUser(@RequestBody UserDto userDto) {
        var authObject = userService.authenticateUser(userDto);
        return ResponseEntity.ok().header(HttpHeaders.AUTHORIZATION, (String) authObject.get("token")).body(authObject.get("user"));
    }
}