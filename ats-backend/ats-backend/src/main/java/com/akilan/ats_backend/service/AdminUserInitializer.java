//package com.akilan.ats_backend.service;
//
//import com.akilan.ats_backend.Entity.Role;
//import com.akilan.ats_backend.Entity.Users;
//import com.akilan.ats_backend.Repo.UsersRepository;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//@Component
//public class AdminUserInitializer  {
//
//    @Bean
//    public CommandLineRunner createAdminUser(UsersRepository userDetailsJpaRepository,
//                                             PasswordEncoder passwordEncoder){
//        return args -> {
//            if(userDetailsJpaRepository.findByUsername("akilan").isEmpty()){
//                Users admin = new Users();
//                admin.setUsername("akilan");
//                admin.setEmail("akilanb02@gmail.com");
//                admin.setPassword(passwordEncoder.encode("admin1234"));
//                admin.setRole(Role.ROLE_ADMIN);
//
//                userDetailsJpaRepository.save(admin);
//                System.out.println("Default admin created");
//            }
//
//            if(userDetailsJpaRepository.findByUsername("user").isEmpty()){
//                Users admin = new Users();
//                admin.setUsername("user");
//                admin.setEmail("akilanb@gmail.com");
//                admin.setPassword(passwordEncoder.encode("user123"));
//                admin.setRole(Role.ROLE_USER);
//
//                userDetailsJpaRepository.save(admin);
//                System.out.println("Default user created");
//            }
//        };
//    }
//}
//
