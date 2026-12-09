package dao;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
	private static SessionFactory sessionFactory = null;
	
	public static synchronized SessionFactory getSessionFactory() {
		if (sessionFactory == null)
		{
			try {
				sessionFactory = new Configuration()
						.configure()
						.buildSessionFactory();
			} catch (Exception e)
			{
				throw new IllegalStateException("No se pudo crear la SessionFactory.", e);
			}
		}
		return (sessionFactory);
	}
	
	public static synchronized void cerrarSessionFactory() {
		if (sessionFactory != null)
		{
			sessionFactory.close();
			sessionFactory = null;
		}
	}
}
