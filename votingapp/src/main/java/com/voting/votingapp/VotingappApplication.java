package com.voting.votingapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication

public class VotingappApplication {

	public static void main(String[] args) {

		SpringApplication.run(VotingappApplication.class, args);
	}

}
