package io.github.rafaafonso.achievements;

import org.springframework.boot.SpringApplication;

public class TestAchievementsApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(AchievementsApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
