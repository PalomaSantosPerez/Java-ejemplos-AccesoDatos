package main.java.tema1.tema1_4;

import java.io.IOException;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.XML;


public class XmlAJson {

	    public static String XML_PRUEBA = "<coche><id>1</id><modelo>Ibiza</modelo><marca>seat</marca></coche>";
	    
	    
	    public static void main (String args[]) throws IOException {
		
		try {
			//Creamos el objeto que nos ayudara a convertir el XML en JSON
            JSONObject json = XML.toJSONObject(XML_PRUEBA);
            //Identamos el json, le damos formato
            String jsonFormatado = json.toString();
            System.out.println(jsonFormatado);
        } catch (JSONException je) {
            System.out.println(je.toString());
        }
	}
	    
	    public void ejemplo2() {
	    	
	        
	        
	    }
}
