package in.sp.BaseClass;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("in/sp/resources/applicationContext.xml");
		Student student = context.getBean("student", Student.class);
		student.display();
	}
}
