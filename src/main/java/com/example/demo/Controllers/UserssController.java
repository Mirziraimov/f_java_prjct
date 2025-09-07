package com.example.demo.Controllers;

import com.example.demo.Models.Userss;
import com.example.demo.Services.UsersService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/userss")
public class UserssController {

    private final UsersService usersService;

    public UserssController(UsersService usersService){
        this.usersService = usersService;
    }

    @GetMapping
    public List<Userss> getFindAll(){
        return usersService.getUserss();
    }

    @PostMapping
    public Userss createUsr(@RequestBody Userss userss){
        return usersService.createU(userss);
    }

    @DeleteMapping(path = "{id}")
    public void deleteUsr(@PathVariable(name = "id") Long id){
        usersService.deleteU(id);
    }

    @PutMapping(path = "{id}")
    public void editUsr(@PathVariable Long id, @RequestParam(required = false) String name,@RequestParam(required = false) String email){
        usersService.editUser(id, name, email);
    }
}
