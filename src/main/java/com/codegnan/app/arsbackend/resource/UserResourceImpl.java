package com.codegnan.app.arsbackend.resource;

import org.springframework.stereotype.Component;

import com.codegnan.app.arsbackend.entity.User;
import com.codegnan.app.arsbackend.service.UserService;

import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Component
@Path("/user") //ENDPOINT URL
public class UserResourceImpl implements UserResource{
	
	private UserService userService;
	
	private UserResourceImpl(UserService userService) {
		this.userService = userService ;
	}
	
	@POST
	@Path("/signup")
	public String signUp(@FormParam("fname") String fullName,@FormParam("email")String email,@FormParam("pass")String password,@FormParam("role")String role) {
		
		String responseText = "failure";
		
		User user = new User();
		user.setFullName(fullName);
		user.setEmail(email);
		user.setPassword(password);
		user.setRole(role);
		
		boolean isSignUpSuccessfull = userService.signUp(user);
		if(isSignUpSuccessfull) {
			responseText = "success";
		}
		
		return responseText;
	}
}