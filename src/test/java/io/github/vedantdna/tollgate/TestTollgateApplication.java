package io.github.vedantdna.tollgate;

import org.springframework.boot.SpringApplication;

public class TestTollgateApplication {

	public static void main(String[] args) {
		SpringApplication.from(TollgateApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
