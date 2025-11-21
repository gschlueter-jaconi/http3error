package io.jaconi.http3error;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ClientRunner implements CommandLineRunner {

    @Override
    public void run(String... args) {
		var client = WebClient.create();
		client.get().uri("https://google.com").retrieve()
				.bodyToMono(String.class)
				.subscribe(System.out::println);

    }
}