/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dogosobregon.persistencia;

import com.mycompany.dogosobregon.dominio.PedidoDetalle;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author martinbl
 */
public class PedidoDetalleDAO implements IPedidoDetalleDAO {
    @Override
    public void guardar(PedidoDetalle detalle, EntityManager em) {
        em.persist(detalle);
    }

    @Override
    public void actualizar(PedidoDetalle detalle, EntityManager em) {
        em.merge(detalle);
    }

    @Override
    public PedidoDetalle buscarPorId(Long id, EntityManager em) {
        return em.find(PedidoDetalle.class, id);
    }

    @Override
    public void eliminar(Long id, EntityManager em) {
        PedidoDetalle detalle = em.find(PedidoDetalle.class, id);
        if (detalle != null) {
            em.remove(detalle);
        }
    }

    @Override
    public List<PedidoDetalle> buscarTodos(EntityManager em) {
        try{
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery cq = cb.createQuery(PedidoDetalle.class);
            Root<PedidoDetalle> root = cq.from(PedidoDetalle.class);
            
            cq.select(root);
            TypedQuery<PedidoDetalle> query = em.createQuery(cq);
            query.setMaxResults(100);
            
            List<PedidoDetalle> lista = query.getResultList();
            return lista;
        }
        catch(PersistenceException e){
            System.out.println("Error consultando detalles: "+ e.getMessage());
            return Collections.emptyList();
        }
        catch(Exception e){
            System.out.println("Error inesperado");
            return Collections.emptyList();
        }
    }
}
