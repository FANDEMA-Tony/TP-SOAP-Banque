# Activité pratique : Web service bancaire SOAP (JAX-WS)

Master 1 Big Data & Cloud Computing, cours de M. Youssfi.

## Contenu

| Dossier | Rôle |
|---|---|
| `banque-service/` | Le web service (`BanqueService`, `Compte`) et le serveur JAX-WS (`ServerJaxWS`) |
| `banque-client/` | Le client SOAP Java qui utilise un proxy généré à partir du WSDL |

Prérequis : **JDK 21** et **Maven** (ou IntelliJ, qui inclut Maven).

## Les 5 étapes du TP

### 1. Créer le web service
`banque-service/src/main/java/ma/enset/ws/BanqueService.java` expose trois opérations :

| Opération | Entrée | Sortie |
|---|---|---|
| `conversionEuroToDH` | `montant` (double) | montant en dirhams (taux 1 € = 11,4 DH) |
| `getCompte` | `code` (int) | un `Compte` (code, solde, date de création) |
| `getComptes` | aucune | liste de 3 comptes |

Le web service est une classe Java annotée avec `@WebService`, `@WebMethod` et `@WebParam` (JAX-WS). JAXB convertit automatiquement les objets Java en XML.

### 2. Déployer avec un serveur JAX-WS
Lancer la classe `ma.enset.server.ServerJaxWS` (clic droit, *Run*) ou, depuis `banque-service/` :
```
mvn compile exec:java -Dexec.mainClass=ma.enset.server.ServerJaxWS
```
Le message `Web service déployé sur http://0.0.0.0:8082/BanqueWS` s'affiche. Le serveur doit rester lancé pour les étapes suivantes. Au premier lancement sous Windows, autoriser Java dans le pare-feu.

### 3. Consulter et analyser le WSDL dans le navigateur
Ouvrir : **http://localhost:8082/BanqueWS?wsdl**

À repérer dans le document XML :
- `<types>` : référence au **schéma XML** (XSD) généré par JAX-WS (adresse `...?xsd=1`), qui décrit les types `Compte` (`code` : int, `solde` : double, `dateCreation` : dateTime) et les messages d'entrée et de sortie.
- `<message>` : les messages d'entrée et de sortie de chaque opération.
- `<portType>` (nommé `BanqueService`) : l'interface avec les 3 opérations `conversionEuroToDH`, `getCompte`, `getComptes`.
- `<binding>` : le protocole (SOAP sur HTTP).
- `<service>` (nommé `BanqueWS`) : le nom du service et l'adresse (`soap:address`).

Le WSDL est le **contrat d'échange** : il suffit pour consommer le service, quel que soit le langage du client.

### 4. Tester avec SoapUI (ou Oxygen)
1. SoapUI : *File > New SOAP Project*, nom `test-banque`, *Initial WSDL* = `http://localhost:8082/BanqueWS?wsdl`, OK.
2. SoapUI liste les 3 opérations. Double-clic sur `Request 1` de `conversionEuroToDH`.
3. Remplacer le `?` du champ `montant` par `43`, puis cliquer sur la flèche verte (*Submit*).
4. La réponse SOAP contient `<return>490.2</return>` (43 × 11,4).
5. Tester de même `getCompte` (code = 1) et `getComptes`.

Requête SOAP type (l'espace de noms `ws` correspond à la valeur `targetNamespace` du WSDL) :
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ws="http://ws.enset.ma/">
   <soapenv:Header/>
   <soapenv:Body>
      <ws:conversionEuroToDH>
         <montant>43</montant>
      </ws:conversionEuroToDH>
   </soapenv:Body>
</soapenv:Envelope>
```

### 5. Client SOAP Java
Le client utilise un **proxy** (stub) généré à partir du WSDL : le programme appelle des méthodes Java, le proxy envoie les requêtes SOAP à sa place.

1. **Le serveur de l'étape 2 doit être démarré.**
2. Dans `banque-client/`, générer le proxy et compiler :
   ```
   mvn compile
   ```
   Le plugin `jaxws-maven-plugin` télécharge le WSDL et crée le package `proxy` (`BanqueWS`, `BanqueService`, `Compte`, ...) dans `target/generated-sources/wsimport`.
   Dans IntelliJ : *Help > Find Action > Generate Java code from WSDL* donne le même résultat.
3. Lancer `ma.enset.client.ClientJava` :
   ```
   mvn exec:java -Dexec.mainClass=ma.enset.client.ClientJava
   ```
Sortie attendue (les soldes sont aléatoires) :
```
43 EUR = 490.2 DH
--- Compte ---
Code          : 1
Solde         : 5432.1...
Date création : 2026-...
--- Liste des comptes ---
1 | ... | ...
```

## Test à deux machines
Sur la machine serveur, laisser l'adresse `0.0.0.0`, autoriser le port **8082** dans le pare-feu, relever son adresse IP (`ipconfig`). Sur l'autre machine, remplacer `localhost` par cette IP : dans le navigateur (`http://IP:8082/BanqueWS?wsdl`), dans SoapUI, et pour le client Java avec `mvn compile -Dwsdl.url=http://IP:8082/BanqueWS?wsdl`.

## Schéma de fonctionnement
```
Client Java -> Proxy (stub) --requête SOAP/HTTP--> JAX-WS (skeleton) -> BanqueService
Client Java <- Proxy (stub) <--réponse SOAP/XML--- JAX-WS (skeleton) <- (résultat)
```
JAXB convertit les objets Java en XML (et inversement) des deux côtés.
