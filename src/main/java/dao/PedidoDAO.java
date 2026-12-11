package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import modelo.Pedido;

public class PedidoDAO {
	
	public static void guardar(Pedido p)
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			Transaction t = sesion.beginTransaction();
			try {
				sesion.persist(p);
				t.commit();
			} catch (Exception e)
			{
				t.rollback();
				throw(e);
			}
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al guardar el pedido con número: "+p.getNumero(), e);
		}
	}
	
	public static Pedido buscarPorId(int id)
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			return (sesion.get(Pedido.class, id));
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al buscar el pedido con id: "+id, e);
		}
	}
	
	public static List<Pedido> buscarPorUsuario(int idUsuario)
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			return (sesion.createQuery(
					"SELECT DISTINCT p FROM Pedido p " +
					"JOIN FETCH p.usuario " +
					"LEFT JOIN FETCH p.lineas l " +
					"LEFT JOIN FETCH l.vinilo " +
					"WHERE p.usuario.id = :idUsuario " +
					"ORDER BY p.fecha DESC", Pedido.class)
					.setParameter("idUsuario", idUsuario)
					.getResultList());
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al buscar por usuario con id: "+idUsuario, e);
		}
	}
}
