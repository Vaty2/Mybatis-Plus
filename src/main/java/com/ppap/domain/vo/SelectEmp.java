package com.ppap.domain.vo;

import com.ppap.domain.Shtbstaff;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SelectEmp {
    private String staffCode;
    private String laTanName;

    public SelectEmp(Shtbstaff s){
        this.staffCode = s.getStaffCode();
        this.laTanName = s.getLatanName();
    }
}
