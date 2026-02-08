package com.YtSecurity.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class Ycontroller {

	@GetMapping("/home")
	public String home() {
		return "home"; // html page
	}

	@GetMapping("/admin/home")
	public String handleAdmin() {
		return "admin_home"; // html page
	}

	@GetMapping("/user/home")
	public String handleUser() {
		return "user_home"; // html page
	}

}
