package com.postService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Post")
public class PostController {
	@GetMapping(value="/{postId}")
	public Posts getPosts(@PathVariable("postId")String postId) {
		Posts postOne=new Posts(postId,"post desc for"+ postId);
		return postOne;
	}

}
