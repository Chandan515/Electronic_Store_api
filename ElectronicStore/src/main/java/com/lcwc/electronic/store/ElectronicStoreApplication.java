package com.lcwc.electronic.store;

//import com.lcwd.electronic.store.entities.Role;
//import com.lcwd.electronic.store.entities.User;
//import com.lcwd.electronic.store.repositories.RoleRespository;
//import com.lcwd.electronic.store.repositories.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import java.util.Arrays;


@SpringBootApplication
public class ElectronicStoreApplication {

	public static void main(String[] args) {

		SpringApplication.run(ElectronicStoreApplication.class, args);
		System.out.println("Project Started");
	}

}

//	@Autowired
//	private RoleRespository roleRespository;
//
//	@Autowired
//	private UserRepository userRepository;
//
//	@Autowired
//	private PasswordEncoder passwordEncoder;
//
//
//	@Override
//	public void run(String... args) throws Exception {
//		Role roleAdmin = roleRespository.findByName("ROLE_ADMIN").orElse(null);
//		if (roleAdmin==null) {
//
//
//			Role role1 = new Role();
//
//			role1.setRoleId(UUID.randomUUID().toString());
//			role1.setName("ROLE_ADMIN");
//			roleRespository.save(role1);
//		}
//
//		Role roleNormal1 = roleRespository.findByName("ROLE_normal").orElse(null);
//		if (roleNormal1==null) {
//			Role role2 = new Role();
//			role2.setRoleId(UUID.randomUUID().toString());
//			role2.setName("ROLE_NORMAL");
//			roleRespository.save(role2);
//		}
//


//		//ek admin user banaunga
//		User user = userRepository.findByEmail("chandan@gmail.com").orElse(null);
//		if (user==null){
//			user=new User();
//			user.setName("chandan");
//			user.setEmail("chandan@gmail.com");
//			user.setPassword(passwordEncoder.encode("chandan"));
//			user.setRoles(Arrays.asList(roleAdmin));
//			user.setUserId(UUID.randomUUID().toString());
//
//			userRepository.save(user);
//
//
//		}


//}
