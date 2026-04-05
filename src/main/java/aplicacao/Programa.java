package aplicacao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import dominio.Pessoa;
public class Programa {

	public static void main(String[] args) {
		
		Pessoa p1 = new Pessoa(null, "Nathan", "nathan@nathan");
		Pessoa p2 = new Pessoa(null, "Luany", "nathan@nathan");
		Pessoa p3 = new Pessoa(null, "hec", "nathan@nathan");
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
	//	em.persist(p1);
		em.persist(p2);  //INSTANCIANDO OS DADOS NAS TABELAS DO BANDO DE DADOS
	//	em.persist(p3);
		em.getTransaction().commit();
		
		Pessoa p = em.find(Pessoa.class, 2); // FAZENDO CONSULTA NO BANCO DE DADOS POR MEIO DO id
		System.out.println(p);
		
		//REMOVENDO UM DADO DO BANCO DE DADOS POR MEIO DO ID, SEMPRE DEVEMOS DECLARAR AS TRANSACTIONS
		/*em.getTransaction().begin();
		em.remove(p);                
		em.getTransaction().commit();*/
		
		
		System.out.println("Pronto!");		
		
		em.close();
		emf.close();
		
	}

}
