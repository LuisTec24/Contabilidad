import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lista {
	
public static List<MetodosM> ejemploLista = new ArrayList<MetodosM>();
	
	public String[][] obtieneMariz() {
		Collections.sort(ejemploLista, new OrdAsientos());
		//Collections.sort(ejemploLista);
   	 String informacion[][] = new String[(int)ejemploLista.size()][5];
   	 
   	 
	 for (int i = 0; i <= ejemploLista.size()-1; i++) {
		
		   if (ejemploLista.get(i).getCA()==1) {
			   informacion[i][2] = ejemploLista.get(i).getNombre();
			   informacion[i][4] = ejemploLista.get(i).getPrecio()+"";
			   informacion[i][0] = ejemploLista.get(i).getAS()+"";
		   }
		   else {
			   informacion[i][1] = ejemploLista.get(i).getNombre();
			   informacion[i][3] = ejemploLista.get(i).getPrecio()+"";
			   informacion[i][0] = ejemploLista.get(i).getAS()+"";
		   }
	         System.out.println("CA: " + ejemploLista.get(i).getCA() + " Nombre: "
	                 + ejemploLista.get(i).getNombre() + " " +"Precio:" + ejemploLista.get(i).getPrecio()+
	                 "AS:" +ejemploLista.get(i).getAS()+"ID:"+ejemploLista.get(i).getID());
	                 
	     }
	   return informacion;
    }  	
}
