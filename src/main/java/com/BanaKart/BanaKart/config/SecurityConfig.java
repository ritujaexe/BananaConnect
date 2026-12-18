package com.BanaKart.BanaKart.config;
import org.springframework.context.annotation.*; import org.springframework.security.config.annotation.web.builders.HttpSecurity; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.security.web.SecurityFilterChain;
@Configuration public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean SecurityFilterChain filterChain(HttpSecurity http)throws Exception{return http.csrf(c->c.disable()).authorizeHttpRequests(a->a.requestMatchers("/","/index.html","/register.html","/css/**","/js/**","/api/auth/**","/about.html","/uploads/**").permitAll().requestMatchers("/api/farmer/**").hasRole("FARMER").requestMatchers("/api/dealer/**").hasRole("DEALER").requestMatchers("/api/driver/**").hasRole("DRIVER").anyRequest().authenticated()).formLogin(f->f.disable()).logout(l->l.logoutUrl("/api/auth/logout").logoutSuccessHandler((r,s,a)->s.setStatus(200))).build();}
}
