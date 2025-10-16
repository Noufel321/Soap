package stub;

import java.util.List;

public class Client {
    public static void main(String[] args) {
        ProductWebService stub = new ProductWS().getProductWebServicePort();
        List<Product> liste=stub.productList();
        liste.forEach(elm->{System.out.println(elm.getName()
                +"---"+elm.getPrice()
                +"---"+elm.getCode());});
    }

}
