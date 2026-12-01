package ma.enset.client;

import proxy.BanqueService;
import proxy.BanqueWS;
import proxy.Compte;

import java.util.List;

/**
 * Client SOAP Java. Les classes du package "proxy" sont générées à partir du WSDL
 * (BanqueWS = le service, BanqueService = le proxy/stub, Compte = le type du compte).
 * Le client appelle simplement des méthodes Java : le proxy se charge d'envoyer
 * les requêtes SOAP et de lire les réponses.
 */
public class ClientJava {
    public static void main(String[] args) {
        // Le proxy (stub) côté client
        BanqueService stub = new BanqueWS().getBanqueServicePort();

        // 1) Conversion euro -> dirham
        double montantDH = stub.conversionEuroToDH(43);
        System.out.println("43 EUR = " + montantDH + " DH");

        // 2) Consultation d'un compte
        Compte compte = stub.getCompte(1);
        System.out.println("--- Compte ---");
        System.out.println("Code          : " + compte.getCode());
        System.out.println("Solde         : " + compte.getSolde());
        System.out.println("Date création : " + compte.getDateCreation());

        // 3) Liste des comptes
        List<Compte> comptes = stub.getComptes();
        System.out.println("--- Liste des comptes ---");
        for (Compte c : comptes) {
            System.out.println(c.getCode() + " | " + c.getSolde() + " | " + c.getDateCreation());
            System.out.println("-----------------------------");
        }
    }
}
