
import util.HibernateUtil;
import org.hibernate.SessionFactory;

public class Main {

    public static void main(String[] args) {

        try (SessionFactory sessionFactory =
                     HibernateUtil.getSessionFactory()) {

            System.out.println("Hibernate initialized successfully!");

        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}