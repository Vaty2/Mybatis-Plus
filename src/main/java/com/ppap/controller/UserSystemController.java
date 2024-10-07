package com.ppap.controller;

import com.ppap.domain.Shtbusersystem;
import com.ppap.domain.dto.LoginUserDto;
import com.ppap.domain.respone.Result;
import com.ppap.service.ShtbusersystemService;
import com.ppap.service.impl.AuthServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("userSystem")
public class UserSystemController {
    @Resource
    private ShtbusersystemService shtbusersystemService;
    @Autowired
    private AuthServiceImpl authServiceImpl;

    @GetMapping("getAllUser")
    public List<Shtbusersystem> getAllUserSystem() {
        return shtbusersystemService.list();
    }

    @GetMapping("/getByuser/{usercode}")
    public Result userList( @PathVariable("usercode") String userCode){
        return Result.success(shtbusersystemService.findAllByUserCode(userCode));
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        shtbusersystemService.removeById(id);
        return "Done";
    }

    @PostMapping("addUser")
    public Result addUser(@RequestBody Shtbusersystem shtbUserSystem){
        shtbusersystemService.save(shtbUserSystem);
        return Result.success("Done");
    }

    @PostMapping("updateUser/{id}")
    public String updateUserSystem(@PathVariable Long id, @RequestBody Shtbusersystem shtbusersystem){
        shtbusersystem.setId(id);
        boolean update = shtbusersystemService.updateById(shtbusersystem);
        return update ? "User updated successfully" : "User update failed";
    }

    @PostMapping("checkusers")
    public Result checkUsers(@RequestBody Shtbusersystem shtbUserSystem){
        shtbusersystemService.checkuserexist(shtbUserSystem);
        return Result.success("Done");
    }

}
