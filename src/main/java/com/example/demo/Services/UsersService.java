package com.example.demo.Services;

import com.example.demo.Models.Userss;
import com.example.demo.Repository.UsersRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

@Service // можно указать как @Component
public class UsersService {
    private final UsersRepository usersRepository;

    public UsersService(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
    }

    public List<Userss> getUserss(){
        return usersRepository.findAll();
    }

    public Userss createU(Userss userss) {
        Optional<Userss> optionaluserss = usersRepository.findByEmail(userss.getEmail());
        if (optionaluserss.isPresent()){
            throw new IllegalStateException("User с таким email адресом уже существует!");
        }
        userss.setAge(Period.between(userss.getBirthday(), LocalDate.now()).getYears());
        return usersRepository.save(userss);
    }

    public void deleteU(Long id){
        Optional<Userss> optionaluserss = usersRepository.findById(id);
        if (optionaluserss.isEmpty()){
            throw new IllegalStateException("Такого пользователя с таким ID не существует!");
        }
        usersRepository.deleteById(id);
    }

    public void editUser(Long id, String name, String email){
        Optional<Userss> optionalUserss = usersRepository.findById(id);
        if (optionalUserss.isEmpty()){
            throw new IllegalStateException("Такого пользователя с таким ID не существует!");
        }
//        usersRepository.editUserData(id, name, email);
        Userss userss = optionalUserss.get();



        if(email != null && !email.equals(userss.getEmail())){
            Optional<Userss> optionaluserss = usersRepository.findByEmail(email);
            if (optionaluserss.isPresent()){
                throw new IllegalStateException("User с таким email адресом уже существует!");
            }
            userss.setEmail(email);
        }

        if (name != null && !name.equals(userss.getName())){
            userss.setName(name);
        }

        usersRepository.save(userss);
    }
}
