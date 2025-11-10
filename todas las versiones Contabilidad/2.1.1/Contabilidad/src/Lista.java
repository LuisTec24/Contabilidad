import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lista {
	
public static List<MetodosM> ejemploLista = new ArrayList<MetodosM>();

	public String[][] TA() {
		
		Collections.sort(ejemploLista, new OrdAsientos());
		
   	 String informacion[][] = new String[(int)ejemploLista.size()][5];
	 for (int i = 0; i <= ejemploLista.size()-1; i++) {
		
		   if (ejemploLista.get(i).getCA()==1) {
			   informacion[i][1] = ejemploLista.get(i).getNombre();
			   informacion[i][3] = ejemploLista.get(i).getPrecio()+"";
			   informacion[i][0] = ejemploLista.get(i).getAS()+"";
		   }
		   else {
			   informacion[i][2] = ejemploLista.get(i).getNombre();
			   informacion[i][4] = ejemploLista.get(i).getPrecio()+"";
			   informacion[i][0] = ejemploLista.get(i).getAS()+"";
		   }
	         System.out.println("CA: " + ejemploLista.get(i).getCA() + " Nombre: "
	                 + ejemploLista.get(i).getNombre() + " " +"Precio:" + ejemploLista.get(i).getPrecio()+
	                 "AS:" +ejemploLista.get(i).getAS()+"ID:"+ejemploLista.get(i).getID());
	                 
	     }
	   return informacion;
    }
	
	public String[][] TT() {
		Collections.sort(ejemploLista);
   	 String informacion2[][] = new String[(int)ejemploLista.size()][5];
   	int ia=1;
   	 for (int i = 0; i <= ejemploLista.size()-1; i++) {
   		 
  if (i>0) {
	   if (ejemploLista.get(i).getID()!=ejemploLista.get(i-1).getID()) {
		   informacion2[i][1] = ejemploLista.get(i).getNombre();
		 // informacion2[i][1] = ejemploLista.get(i).getPrecio()+"";
	   }
	   else {
		//   ia=ia+1;
	//	   informacion2[i][1] = ejemploLista.get(i).getNombre();
		  // informacion2[i][3] = ejemploLista.get(i).getPrecio()+"";   
	   }
  }else {
	  informacion2[i][1] = ejemploLista.get(i).getNombre()+"";  
  }
	         System.out.println("CA: " + ejemploLista.get(i).getCA() + " Nombre: "
	                 + ejemploLista.get(i).getNombre() + " " +"Precio:" + ejemploLista.get(i).getPrecio()+
	                 "AS:" +ejemploLista.get(i).getAS()+"ID:"+ejemploLista.get(i).getID());
	                 
	     }
	   return informacion2;
    }  	
	
}
