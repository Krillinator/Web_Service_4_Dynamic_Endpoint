package com.krillinator.lektion_4.controller;

import com.krillinator.lektion_4.model.CustomUser;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController // Contains: @ResponseBody & @Controller
// @Controller     // Is a specialized @Component for classpath Scanning & Mappings
// @Component      // Enables Naming of Stereotype Annotations (service, repository, restcontroller), activation of Classpath Scanning
// @ResponseBody   // Sends a result (JSON/HTML)
@RequestMapping(value = "/v1/user")
public class UserController {

    // Debugging User List (Database users)
    List<CustomUser> userList = new ArrayList<>(
            List.of(
                    new CustomUser("Benny", "123", true),
                    new CustomUser("Frida", "abc", true),
                    new CustomUser("Anton", "987", true),
                    new CustomUser("Arvid", "oik", true),
                    new CustomUser("Arvid", "awd", false)
            )
    );

    @GetMapping("/")
    public List<CustomUser> userList() {

        return userList;
    }

    // RequestParam vs PathVariable
    // RequestParam: When the value is optional
    //  Example: localhost:8080/products/shirts?color=blue
    // PathVariable: When the value is required to proceed
    //  Example localhost:8080/auth/userId/24190/processPayment

    // RequestParam does NOT require the symbol: '{}' (See PathVariable for reference)
    // localhost:8080/v1/user/find?username=Benny
    @GetMapping("/find")
    public List<CustomUser> findUser(
            @RequestParam(value = "username", defaultValue = "Benny")
            String username
    ) {

        List<CustomUser> foundUserList = userList.stream()
                .filter(i -> Objects.equals(i.username(), username))
                .toList();

        return foundUserList;
    }

    /* Type conversion exists automatically - https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller/ann-methods/requestparam.html
    // localhost:8080/v1/user/id/209
    @GetMapping("/id/{id}")
    public CustomUser findUser(@RequestParam("id") int id) {

        return null;
    }
    */













    @DeleteMapping("/{username}")
    public CustomUser deleteUser(@PathVariable("username") String username ) {

        CustomUser customUserToBeDeleted;

        for (int i = 0; i < userList().size(); i++) {
            if (Objects.equals(userList.get(i).username(), username)) {
                customUserToBeDeleted = userList.get(i);
                userList().remove(customUserToBeDeleted);

                return customUserToBeDeleted;
            }
        }

        // If empty - check never is being made
        // userList.stream().filter(customUser -> Objects.equals(customUser.username(), username));


        return null;
    }

}
