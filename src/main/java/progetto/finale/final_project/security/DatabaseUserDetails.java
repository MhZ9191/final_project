package progetto.finale.final_project.security;

import java.util.HashSet;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import progetto.finale.final_project.entities.User;

public class DatabaseUserDetails implements UserDetails {
    
    private final Long id;
    private final String username;
    private final String password;
    private final Set<GrantedAuthority> authorities;

    public DatabaseUserDetails(User user){
        this.id=user.getId();
        this.username=user.getUsername();
        this.password=user.getPassword();

        authorities = new HashSet<GrantedAuthority>();

        // for(Role role : user.getRoles()){
        //     authorities.add(new SimpleGrantedAuthority(role.getName()));
        // }
        authorities.add(new SimpleGrantedAuthority(user.getRole().getRole()));
    }

    @Override
    public boolean isAccountNonExpired(){
        return true;
    }

    @Override
    public boolean isAccountNonLocked(){
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired(){
        return true;
    }

    @Override
    public boolean isEnabled(){
        return true;
    }

    public Long getId(){
        return this.id;
    }

    @Override
    public String getUsername(){
        return this.username;
    }

    @Override
    public String getPassword(){
        return this.password;
    }

    @Override
    public Set<GrantedAuthority> getAuthorities(){
        return this.authorities;
    }
}
