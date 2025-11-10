import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lista {
	
public static List<MetodosM> ejemploLista = new ArrayList<MetodosM>();
	
	public String[][] obtieneMariz() {
		Collections.sort(ejemploLista);
   	 String informacion[][] = new String[(int)ejemploLista.size()][4];
   	 System.out.print(ejemploLista.size());
	 for (int i = 0; i <= ejemploLista.size()-1; i++) {
		   System.out.println("entra ");
		   System.out.println("aqui muere?"+ejemploLista.get(i).getNombre());
		   if (ejemploLista.get(i).getCA()==1) {
			   System.out.println("aqui muere?");
			   informacion[i][1] = ejemploLista.get(i).getNombre();
			   informacion[i][3] = ejemploLista.get(i).getPrecio()+"";
		   }
		   else {
			   informacion[i][0] = ejemploLista.get(i).getNombre();
			   informacion[i][2] = ejemploLista.get(i).getPrecio()+"";
		   }
	         System.out.println("CA: " + ejemploLista.get(i).getCA() + " Nombre: "
	                 + ejemploLista.get(i).getNombre() + " " +"Precio:" + ejemploLista.get(i).getPrecio());
	                 
	     }
	   return informacion;
    }  	
}
