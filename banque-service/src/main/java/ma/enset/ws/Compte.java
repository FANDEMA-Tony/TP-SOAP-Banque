package ma.enset.ws;

import java.util.Date;

/**
 * Compte bancaire. JAXB convertit automatiquement cet objet en XML
 * (c'est ce qui apparaît dans la réponse SOAP).
 */
public class Compte {
    private int code;
    private double solde;
    private Date dateCreation;

    // Constructeur sans paramètre : obligatoire pour JAXB
    public Compte() {
    }

    public Compte(int code, double solde, Date dateCreation) {
        this.code = code;
        this.solde = solde;
        this.dateCreation = dateCreation;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }
}
