package in.coadingage.blooms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("in.coadingage.blooms.repository")
@EntityScan("in.coadingage.blooms.models")
public class BloomsApplication {

	public static void main(String[] args) {
		SpringApplication.run(BloomsApplication.class, args);
	}

}
