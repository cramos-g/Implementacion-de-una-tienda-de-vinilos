package servicios;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.LockMode;
import org.hibernate.Session;
import org.hibernate.Transaction;

import dao.HibernateUtil;
import modelo.Carrito;
import modelo.ItemCarrito;
import modelo.LineaPedido;
import modelo.Pedido;
import modelo.Usuario;
import modelo.Vinilo;

public class CompraService {
	
	public static Pedido realizarCompra(Usuario u, Carrito c) throws StockInsuficienteException
	{
		if (c.estaVacio())
			throw new IllegalStateException("El carrito está vacío.");
		
		Session sesion = HibernateUtil.getSessionFactory().openSession();
		Transaction t = sesion.beginTransaction();
		
		try {
			List<ItemCarrito> items = c.getItems();
			List<Vinilo> reales = new ArrayList<>();
			BigDecimal total = BigDecimal.ZERO;
			
			for (ItemCarrito item: items)
			{
				int id = item.getVinilo().getId();
				Vinilo v = sesion.get(Vinilo.class, id, LockMode.PESSIMISTIC_WRITE);
				
				if (v == null)
					throw new IllegalStateException("El vinilo con id "+id+" ya no existe.");
				if (v.getStock() < item.getCantidad())
					throw new StockInsuficienteException("No hay stock suficiente de "+v.getNombre()+ ". Disponible: "+v.getStock()+".");
				reales.add(v);
				total = total.add(v.getPrecio().multiply(BigDecimal.valueOf(item.getCantidad())));
			}
			
			String numeroPedido = "PED-" + System.currentTimeMillis();
			Pedido p = new Pedido(numeroPedido, LocalDateTime.now(), total, u);
			
			for (int i = 0; i < items.size(); i++)
			{
				ItemCarrito item = items.get(i);
				Vinilo v = reales.get(i);
				p.addLinea(new LineaPedido(item.getCantidad(), v.getPrecio(), p, v));
				v.setStock(v.getStock() - item.getCantidad());
			}
			
			sesion.persist(p);
			t.commit();
			return (p);
		} catch (StockInsuficienteException e)
		{
			t.rollback();
			throw e;
		} catch (Exception e)
		{
			t.rollback();
			throw new IllegalStateException("Error al realizar la compra.", e);
		} finally {
			sesion.close();
		}
	}
}
