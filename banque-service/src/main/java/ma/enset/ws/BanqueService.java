
package ma.enset.ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;

@WebService(serviceName = "BanqueWS")
public class BanqueService {

    private static final double TAUX_EURO_DH = 11.4;

    @WebMethod(operationName = "conversionEuroToDH")
    public double conversion(@WebParam(name = "montant") double mt) {
        return Math.round(mt * TAUX_EURO_DH * 100.0) / 100.0;
    }

    @WebMethod
    public Compte getCompte(@WebParam(name = "code") int code) {
        return new Compte(
                code,
                1000 + Math.random() * 10000,
                new Date()
        );
    }

    @WebMethod
    public List<Compte> getComptes() {
        return List.of(
                new Compte(1, 1000 + Math.random() * 10000, new Date()),
                new Compte(2, 1000 + Math.random() * 10000, new Date()),
                new Compte(3, 1000 + Math.random() * 10000, new Date())
        );
    }
}
