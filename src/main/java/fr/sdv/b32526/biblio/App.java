package fr.sdv.b32526.biblio;

import fr.sdv.b32526.biblio.bo.Livre;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class App {

    public static void main(String[] args) {
        try(EntityManagerFactory emf = Persistence.createEntityManagerFactory("tp-biblio-proposition");
            EntityManager em = emf.createEntityManager();) {
            em.getTransaction().begin();
            //1)
            Livre livre = em.find(Livre.class, 1);
            if (null != livre) {
                System.out.println(livre);
            }

            //2)
            Livre livreACreer = new Livre("Je suis une ombre", "KG");
            em.persist(livreACreer);

            //3)
            Livre livreAModifier = em.find(Livre.class, 5);
            if (null != livreAModifier) {
                livreAModifier.setTitre("Bonnes recettes !!!");
            }
            //4)
            TypedQuery<Livre> query = em.createQuery("FROM Livre WHERE titre = 'Germinal'", Livre.class);
            Livre livreGerminal = query.getResultList().get(0);

            System.out.println(livreGerminal);


            em.getTransaction().commit();
        }
    }
}
