package com.configServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;
@EnableConfigServer
@SpringBootApplication
public class SpringCloudConfigApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringCloudConfigApplication.class, args);
	}

}
//localhost:8888/limits-server/default

//object
//{6}
//name
//:
//"limits-service"
//profiles
//[1]
//0
//:
//"default"
//label
//:
//null
//version
//:
//"18d6ea243d704f899aa9735fde63e78a0188594e"
//state
//:
//null
//propertySources
//[1]
//0
//{2}
//name
//:
//"file:///Users/meheliray/git-localconfig-repo/limits-service.properties"
//source
//{2}
//limits-service.min
//:
//"10"
//limits-service.max
//:
//"100"