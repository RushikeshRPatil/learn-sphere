package com.learnSphere.controller;

import java.util.ArrayList;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.learnSphere.entity.Course;
import com.learnSphere.entity.Users;
import com.learnSphere.services.TrainerService;
import com.learnSphere.services.UserService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;

@Controller
public class OrderCreation {
	
	@Autowired
	UserService us;
	
	@Autowired
	TrainerService tService;
	
	@PostMapping("/createOrder")
	@ResponseBody
	public String createOrder(@RequestParam("amount") double amount,
							@RequestParam("email") String email,
							@RequestParam("courseId") int courseId) {
		try {
			RazorpayClient razorpay=new RazorpayClient("rzp_test_27QQUV8scKebIl", "2y9ILIVkVSpOrc1y6IXXggk3");
			
			JSONObject orderRequest = new JSONObject();
			  orderRequest.put("amount", Math.round(amount * 100)); // amount in the smallest currency unit
			  orderRequest.put("currency", "INR");
			  orderRequest.put("receipt", "order_rcptid_11");

			Order order = razorpay.orders.create(orderRequest);
			  
			  
			attachCourse(email, courseId);
			return order.toString();
			  
		
		} catch (RazorpayException e) {
			JSONObject errorResponse = new JSONObject();
			errorResponse.put("error", "Unable to create order");
			return errorResponse.toString();
		}
	}
	
	@PostMapping("/verify")
	@ResponseBody
	public boolean verifyPayment(@RequestParam("orderId") String orderId,
			@RequestParam("paymentId") String paymentId,
			@RequestParam("signature") String signature) {
		JSONObject options = new JSONObject();
		options.put("razorpay_order_id", orderId);
		options.put("razorpay_payment_id", paymentId);
		options.put("razorpay_signature", signature);
		try {
			return Utils.verifyPaymentSignature(options, "2y9ILIVkVSpOrc1y6IXXggk3");
		} catch (RazorpayException e) {
			return false;
		}
	}
	
	public void attachCourse(String email, int courseId) {
		
		
		Course course=tService.getCourse(courseId);
		Users user=us.getUser(email);
		
		if (user.getCourses() == null) {
			user.setCourses(new ArrayList<>());
		}
		if (course.getUserList() == null) {
			course.setUserList(new ArrayList<>());
		}
		if (!user.getCourses().contains(course)) {
			user.getCourses().add(course);
		}
		if (!course.getUserList().contains(user)) {
			course.getUserList().add(user);
		}
	
		us.updateUser(user);
		tService.saveCourse(course);
	}
}
