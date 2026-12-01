
package ma.enset.server;

import jakarta.xml.ws.Endpoint;
import ma.enset.ws.BanqueService;

public class ServerJaxWS {

    public static void main(String[] args) {

        String url = "http://0.0.0.0:8082/BanqueWS";

        Endpoint.publish(url, new BanqueService());

        System.out.println("Web service déployé sur " + url);
        System.out.println("WSDL : http://localhost:8082/BanqueWS?wsdl");
    }
}
