package com.consul.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
//URI versioning
@RestController
public class VersioningPersonController {
	@GetMapping("/v1/person")
	public PersonV1 getFirstVersionOfPerson() {
		return new PersonV1("Meheli");
	}
	@GetMapping("/v2/person")
	public PersonV2 getSecondVersionOfPerson() {
		return new PersonV2(new Name("Meheli", "Ray"));
	}
	@GetMapping(path="/person",params="version=1")
	public PersonV1 getFirstVersionOfPersonRequestParameter() {
		return new PersonV1("Meheli Ray");
	}
	@GetMapping(path="/person",params="version=2")
	public PersonV2 getFirstVersionOfPersonV2RequestParameter() {
		return new PersonV2(new Name("Meheli", "Ray"));
	}
	//X-API-VERSION =1
	@GetMapping(path="/person/header", headers="X-API-VERSION =1")
	public PersonV1 getFirstVersionOfPersonV1RequestHeader() {
		return new PersonV1("Meheli");
	}
	//X-API-VERSION =2
	@GetMapping(path="/person/header", headers="X-API-VERSION =2")
	public PersonV2 getFirstVersionOfPersonV2RequestHeader() {
		return new PersonV2(new Name("Meheli", "Ray"));
	}
	//media type versioning
	//	@GetMapping(path = "/person/accept", produces = "application/vnd.company.app-v1+json")
	public PersonV1 getFirstVersionOfPersonV1AcceptHeader() {
		return new PersonV1("Meheli");
	}
	//	@GetMapping(path = "/person/accept", produces = "application/vnd.company.app-v1+json")
	public PersonV2 getFirstVersionOfPersonV2AcceptHeader() {
		return new PersonV2(new Name("Meheli", "Ray"));
	}
}
