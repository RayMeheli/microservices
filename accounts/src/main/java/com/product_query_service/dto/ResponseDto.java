package com.product_query_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
		name = "Response",
		description = "Schema to hold successful response information"
		)
public class ResponseDto {

	@Schema(
			description = "Status code in the response"
			)
	private String statusCode;

	@Schema(
			description = "Status message in the response"
			)
	private String statusMsg;



	public ResponseDto(String status200, String message200) {
		// TODO Auto-generated constructor stub
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getStatusMsg() {
		return statusMsg;
	}

	public void setStatusMsg(String statusMsg) {
		this.statusMsg = statusMsg;
	}



}
