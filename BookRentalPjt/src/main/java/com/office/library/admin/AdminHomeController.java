package com.office.library.admin;

import org.springframework.context.annotation.Conditional;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin") //클래스가 갖고있는 메서드의 공통적인 것을 다 받는다.
public class AdminHomeController {

	@RequestMapping({"", "/"})
	public String home() {
		System.out.println("[AdminHomeController] home()");
		
		String nextPage = "admin/home";
		
		return nextPage;
		
		
	}
	
}
