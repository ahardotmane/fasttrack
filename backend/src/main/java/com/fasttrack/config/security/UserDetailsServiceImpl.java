package com.fasttrack.config.security;

import com.fasttrack.entities.auth.Privilege;
import com.fasttrack.entities.auth.User;
import com.fasttrack.repositories.UserRepository;
import com.fasttrack.utils.CollectionsUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Primary
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if (user == null)
            throw new UsernameNotFoundException("User doesnt exist");
        Set<GrantedAuthority> grantedAuthorities = new HashSet<>();
        if(!CollectionsUtil.isEmpty(user.getRoles())){
            List<Privilege> privileges = user.getRoles().stream().flatMap(e->e.getPrivileges().stream()).toList();
            for (Privilege privilege : privileges) {
                grantedAuthorities.add(new SimpleGrantedAuthority(privilege.getCode()));
            }
        }
        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
                user.getActive(),
                true, true, true, grantedAuthorities);
    }

}