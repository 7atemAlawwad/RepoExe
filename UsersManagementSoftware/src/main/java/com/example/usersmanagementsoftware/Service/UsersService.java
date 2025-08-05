package com.example.usersmanagementsoftware.Service;

import com.example.usersmanagementsoftware.Api.ApiException;
import com.example.usersmanagementsoftware.Model.Users;
import com.example.usersmanagementsoftware.Repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsersService {

    private final UsersRepository usersRepository;

    public List<Users> findAll(){
        return usersRepository.findAll();
    }

    public void addUser(Users users){
        usersRepository.save(users);
    }

    public void updateUser(Users users,Integer id){
        Users user = usersRepository.findUsersById(id);
        if(user == null){
            throw new ApiException("User not found");
        }
        user.setAge(users.getAge());
        user.setEmail(users.getEmail());
        user.setPassword(users.getPassword());
        user.setUsername(users.getUsername());
        user.setName(users.getName());
        user.setRole(users.getRole());
        usersRepository.save(user);
    }

    public void deleteUser(Integer id){
        Users user = usersRepository.findUsersById(id);
        if(user == null){
            throw new ApiException("User not found");
        }
        usersRepository.delete(user);
    }

    public void checkUsernameAndPassword(String username,String password){
        Users user = usersRepository.checkUsernameAndPassword(username,password);
        if(user == null){
            throw new ApiException("User not found");
        }

    }


    public Users getByEmail(String email) {
        Users u = usersRepository.findByEmail(email);
        if (u == null) throw new ApiException("User not found");
        return u;
    }

    public List<Users> getAllByRole(String role) {
        return usersRepository.findAllByRoleIgnoreCase(role);
    }

    public List<Users> getAllByAgeGte(Integer minAge) {
        return usersRepository.findAllByAgeGreaterThanEqual(minAge);
    }


}
