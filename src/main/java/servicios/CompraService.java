package servicios;

import org.hibernate.Session;
import org.hibernate.Transaction;

import dao.HibernateUtil;
import modelo.Carrito;
import modelo.Pedido;
import modelo.Usuario;

public class CompraService {
	
	public static Pedido realizarCompra(Usuario u, Carrito c) throws StockInsuficienteException
	{
		Session sesion = HibernateUtil.getSessionFactory().openSession();
		Transaction t = sesion.beginTransaction();
		
		try {
			
		} catch (StockInsuficienteException e)
		{
			
		} catch (Exception e)
		{
			
		} finally {
			sesion.close();
		}
	}
}
