package com.example.sweet;
import java.io.IOException;
import java.lang.String;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import util.LoggingUtil;


@SpringBootApplication
//		(scanBasePackages={
//		"com.example.sweet", "com/example/sweet/controller", "com/example/sweet/repository", "com/example/sweet/service"})
public class SweetsApplication  {




//	private static final Logger log = LoggerFactory.getLogger(SweetsApplication.class);
	public static void main(String[] args) throws IOException {

		LoggingUtil.initLogManager();
		SpringApplication.run(SweetsApplication.class, args);

		System.out.println();
	}

}
