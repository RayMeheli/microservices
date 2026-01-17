package com.notificationService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Notification")
public class NotificationController {
	@GetMapping(value="/{notificationId}")
	public Notifications getPosts(@PathVariable("notificationId")String notificationId) {
		Notifications postOne=new Notifications(notificationId,"post desc for"+ notificationId);
		return postOne;
	}

}
