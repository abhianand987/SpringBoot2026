@Component
// @Component signifies the compiler hey all the objects of this class will be managed by Spring FW
public class PaymentService {

    void pay(){

        System.out.println("Paying....");
    }
}

@Configuration
//Hey I am going to define the configuration of this project and for that I am going to create
//lots of beans inside me
public class AppConfig {

    @Bean
    //To define bean you need to define a constructor method
    PaymentService paymentService(){

        // add more logic

        return new PaymentService();
        //here I am defining(developer) how the bean should be created but how this bean
        //would be created & managed is none of my resposnibilty --> it is of Spring FW

        //Bean method will override the @Component  and this will take priorty over
        // Component

    }
}

@SpringBootApplication
public class ModuleOneIntroApplication implements CommandLineRunner {


	@Autowired
	//This annotatation tells Spring FW hey you're supposed to inject the object you have have it

	PaymentService paymentServiceObj2;

	//Field Injection
	@Autowired
	NotificationService notificationServiceObj2;

	public ModuleOneIntroApplication(NotificationService notificationServiceObj){
		notificationServiceObj2 = notificationServiceObj;
	}

	public static void main(String[] args) {

		SpringApplication.run(ModuleOneIntroApplication.class, args);

//		PaymentService paymentServiceObj = new PaymentService();
//		paymentServiceObj.pay();

		// here we are creating objects manually but we dont want to do this man
		// Beans means obj are created & managed by Spring




		//Bean is something which will be injected here via DI framework.
		//So beans and DI goes hand in hand

	}

	@Override
	public void run(String... args) throws Exception {

    //		paymentServiceObj2.pay();
		//So here even without creating objects ourselves by new keyword we are able to run it
		//because the obj is getting created & mananged by Spring IoC container(Spring FW) that is injecting objects
		//on our behalf and we dont have to manage the lifecycle of that obj

 




	}
}
