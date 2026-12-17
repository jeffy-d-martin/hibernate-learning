
import entity.Address;
import entity.User;
import enums.Stage;
import enums.Status;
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
                Address homeAddress = new Address("Chennai", "Tamil Nadu");
                Address officeAddress = new Address("Hyderabad", "Telangana");
                User user = new User("Jeffy", Status.shiping, Stage.OLD, homeAddress);
                user.setOfficeAddress(officeAddress);



                // Insert the User
                session.persist(user);
                User user1 = new User("Fasil", Status.shiping, Stage.YOUNG);
                user1.setHomeAddress(new Address("Bengaluru", "Karnataka"));
                user1.setOfficeAddress(new Address("Pune", "Maharashtra"));
                session.persist(user1);

                // Commit Transaction
                transaction.commit();

                User user2 = session.get(User.class,1);

                System.out.println(user2.getStudentId());
                System.out.println("Home: " + user2.getHomeAddress());
                System.out.println("Office: " + user2.getOfficeAddress());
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
