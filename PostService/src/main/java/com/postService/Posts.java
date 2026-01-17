package com.postService;

public class Posts {
	private String postId;
	private String description;

	public Posts(String postId, String description) {
		// TODO Auto-generated constructor stub
		this.postId=postId;
		this.description=description;
	}

	public String getPostId() {
		return postId;
	}

	public void setPostId(String postId) {
		this.postId = postId;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
