import org.springframework.context.annotation.Bean;

public class AppConfig {
	@Bean("User1")
	public User getUser1() {
		return new User(1,"Prathamesh","Pass@1234");
	}
	@Bean("User2")
	public User getUser2() {
		return new User(2,"Ritesh","not@12345");
	}
}
