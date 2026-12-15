
import entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class Main {

    public static void main(String[] args) {

        // Open SessionFactory and a new Session
        try (SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
             Session session = sessionFactory.openSession()) {

            // Begin Transaction
            Transaction transaction = session.beginTransaction();

            try {

                // Create User object
                User user = new User("Jeffy");



                // Insert the User
                session.persist(user);
                User user1 = new User("Fasil");
                session.persist(user1);

                // Commit Transaction
                transaction.commit();

                User user2 = session.get(User.class,1);

                System.out.println(user2.getStudentId());
                System.out.println("User inserted successfully!");
                System.out.println("Generated ID: " + user.getId());

            } catch (Exception exception) {

                if (transaction != null && transaction.isActive()) {
                    transaction.rollback();
                }
                exception.printStackTrace();
            }
        }
    }
}
