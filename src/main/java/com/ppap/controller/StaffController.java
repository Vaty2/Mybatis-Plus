package com.ppap.controller;

import com.ppap.domain.Shtbstaff;
import com.ppap.domain.respone.Result;
import com.ppap.service.ShtbstaffService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/staffs")
@Slf4j
public class StaffController {
    @Resource
    private ShtbstaffService shtbstaffService;

    @GetMapping("/get_staff")
    public List<Shtbstaff> getAll() {
        return shtbstaffService.list();
    }

    @PostMapping("add_staff")
    public Result addstaff(@RequestBody Shtbstaff shtbstaff){
        log.info("shtbstaff==>{}",shtbstaff);
        shtbstaffService.save(shtbstaff);
        return Result.success("Done");
    }

    @GetMapping("getSelectEpm")
    public Result getSelectEpm(){
        return Result.success(shtbstaffService.selectEmpList());
    }

    @GetMapping("getAllStaff")
    public Result getAllStaff(){
        return Result.success(shtbstaffService.list());
    }

    @PostMapping("staffDel/{Id}")
    public Result deleteStaff(@PathVariable int Id){
        shtbstaffService.removeById(Id);
        return Result.success("Done");
    }

    @PostMapping("AddNew_Staff")
    public String addNewStaff(@RequestBody Shtbstaff shtbstaff){
        return shtbstaffService.checkEmpExist(shtbstaff);
    }

    @PostMapping("updateUser/{id}")
    public String updateUserSystem(@PathVariable Long id, @RequestBody Shtbstaff shtbstaff){
        shtbstaff.setId(id);
        boolean update = shtbstaffService.updateById(shtbstaff);
        return update ? "User updated successfully" : "User update failed";
    }

}
