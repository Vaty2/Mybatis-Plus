package com.ppap.domain;

import cn.hutool.core.util.ObjectUtil;
import com.ppap.constants.UserStaus;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Data
public class MyUserDetail implements UserDetails {

    private Long Id;
    private String token;
    private Shtbusersystem shtbusersystem;
    private Long loginTime;

    private List<Shtbitempermission> permissions;
    private List<Shtbgroupdetail> shtbgroupdetails;

    /**
     * @return
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (ObjectUtil.isEmpty(permissions)) {
            List<String> functionCode = permissions
                    .stream()
                    .map(Shtbitempermission::getFunctioncode)
                    .toList();
            if (ObjectUtil.isEmpty(functionCode)) {
                return functionCode.stream().map(SimpleGrantedAuthority::new).toList();
            }
        }
        return null;
    }

    /**
     * @return
     */
    @Override
    public String getPassword() {
        return "";
    }

    /**
     * @return
     */
    @Override
    public String getUsername() {
        return "";
    }

    /**
     * @return
     */
    @Override
    public boolean isAccountNonExpired() {
        return shtbusersystem.getStatus() != UserStaus.EXPIRED;
    }

    /**
     * @return
     */
    @Override
    public boolean isAccountNonLocked() {
        return shtbusersystem.getStatus() != UserStaus.LOCKED;
    }

    /**
     * @return
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return shtbusersystem.getStatus() != UserStaus.CRE_EXPIRED;
    }

    /**
     * @return
     */
    @Override
    public boolean isEnabled() {
        return shtbusersystem.getStatus() != UserStaus.ENABLE;
    }



}
