package com.tiles.controller;


import java.util.Random;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tiles.dao.UserDAO;
import com.tiles.model.User;

@Controller
public class TilesController {
	@RequestMapping("/")
	public String mainpage() {
		return "redirect:/index";
	}
	
	@RequestMapping("/index")
	public String homepage() {
		return "base.layout";
	}
	
	@RequestMapping("/register")
	public String registerPage(Model M) {
		M.addAttribute("user", new User());
		return "register";
	}
	
	@Autowired
    private UserDAO userDao;
	
    @PostMapping("/submit")
    public String saveUser(@ModelAttribute("user") User user) throws Exception
    {

    	userDao.save(user);
        return "redirect:/register";
    }


	
	@RequestMapping("/about")
	public String aboutPage() {
		return "about";
	}
	
	// admin login code
	
	@RequestMapping("/adminlogin")
	public String adminPage() {
		return "adminlogin";
	}
	
	@PostMapping("/adminCheck")
    public String adminCheck(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        if ("Admin".equals(username)
                && "admin123".equals(password)) {

           // return "adminHomepage";
           return "redirect:/adminHomepage";
        }

        model.addAttribute("msg", "Invalid Username or Password");

        return "adminlogin";
    }
	
	  @RequestMapping("/adminHomepage")
	    public String showAdminHomePage() {
	
	        return "adminHomepage";
	    }
	  
	   
	    @Autowired
	    private UserDAO userDAO;

	    @RequestMapping("/userDetails")
	    public String userDetails(Model model) {

	        model.addAttribute(
	                "users",
	                userDAO.getAllUsers());

	        return "userDetails";
	    }
	    
	    @GetMapping("/userImage/{id}")
	    public ResponseEntity<byte[]> userImage(@PathVariable int id) {

	        User user = userDAO.getUserById(id);
	        System.out.println("Image Size = " + user.getImageData().length);

//	        return ResponseEntity.ok()
//	                .header(HttpHeaders.CONTENT_TYPE, "image/jpeg")
//	                .body(user.getImageData());
	        return ResponseEntity
	                .ok()
	                .contentType(MediaType.IMAGE_JPEG)
	                .body(user.getImageData());
	    }


	  
	    @RequestMapping("/logout")
	    public String logout() {

	        return "redirect:/adminlogin";
	    }
	    
	    //Client login code started here 

	
	@RequestMapping("/clientlogin")
	public String clientPage() {
		return "clientlogin";
	}
	
    @Autowired
    private JavaMailSender mailSender;

    @PostMapping("/sendOtp")
    public String sendOtp(
            @RequestParam String email,
            HttpSession session,
            Model model) {

        try {

            String otp =
                String.valueOf(100000 + new Random().nextInt(900000));

            session.setAttribute("email", email);
            session.setAttribute("otp", otp);
            System.out.println(" OTP : "+otp);
            SimpleMailMessage message = new SimpleMailMessage();

            message.setTo(email);
            message.setSubject("OTP Verification");
            message.setText("Your OTP is: " + otp);

            mailSender.send(message);

            return "otpPage";

        } catch (Exception e) {

            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());

            return "clientlogin";
        }
    }
    
    @PostMapping("/verifyOtp")
    public String verifyOtp(
            @RequestParam String otp,
            HttpSession session,
            Model model) {

        String sessionOtp =
                (String) session.getAttribute("otp");
        
        if (otp.equals(sessionOtp)) {
        	  String email =
                      (String) session.getAttribute("email");

              session.setAttribute("clientEmail", email);
            return "clientHome";
        }

        model.addAttribute(
                "msg",
                "Invalid OTP");

        return "otpPage";
    }
    
    @RequestMapping("/clientHome")
    public String showClientHomePage() {

        return "clientHome";
    }

    @RequestMapping("/viewDetails")
    public String viewDetails(
            HttpSession session,
            Model model) {

        String email =
            (String) session.getAttribute("clientEmail");

        System.out.println("Session Email = " + email);

        User user = userDAO.findByEmail(email);

        model.addAttribute("user", user);

        return "viewDetails";
    }
    
    @RequestMapping("/updateMobile")
    public String updateMobilePage() {

        return "updateMobile";
    }
    
    @PostMapping("/updateNewMobile")
    public String updateMobile(
            @RequestParam String mobile,
            HttpSession session,
            Model model) {

        if (!mobile.matches("\\d{10}")) {

            model.addAttribute(
                    "errorMsg",
                    "Enter a valid 10-digit mobile number");

            return "updateMobile";
        }

        String email =
                (String) session.getAttribute("clientEmail");

        int result =
                userDAO.updateMobile(email, mobile);

        if (result > 0) {

            model.addAttribute(
                    "successMsg",
                    "Mobile Number Updated Successfully");

            User user =
                    userDAO.findByEmail(email);

            model.addAttribute("user", user);

            return "viewDetails";
        }

        model.addAttribute(
                "errorMsg",
                "Update Failed");

        return "updateMobile";
    }


    @RequestMapping("/logoutclient")
    public String logoutclient() {

        return "redirect:/clientlogin";
    }



}
