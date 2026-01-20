import org.hibernate.Session;

public class HibernateDemoMain {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSession();

        try {
            UserClassHiber user = new UserClassHiber(2L, "Utkarsh TIWARI");

            session.beginTransaction();
            session.persist(user);
            session.getTransaction().commit();

            System.out.println("User saved: " + user.getId());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
            HibernateUtil.shutdown(); // close factory
        }
    }
}
