import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lista {
	public 	int j=0;
	double dato1=0;
	double dato2=0;
	 int jy=0;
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
	public int Num() {
		
		  for (int i = 0; i <= ejemploLista.size()-1; i++) {
		  		 
	    	  if (i>0) {
	    		   if (ejemploLista.get(i).getID()!=ejemploLista.get(i-1).getID()) {
	    			   j=j+2;
	    		   }
	    		   else {   
	    		   }
	    	  }else {
	    		  j=j+2;
	    	  }}
		return j;
	}
	public String[][] TT() {
		
		Collections.sort(ejemploLista, new OrdenaT());
		
		//------------------------------nombre En cuentas T---------------------------------------------------		
    String informacion2[][] = new String[10][j];
   	j=0;
   	 for (int i = 0; i <= ejemploLista.size()-1; i++) { 
  if (i>0) {
	    if (ejemploLista.get(i).getID()!=ejemploLista.get(i-1).getID()) {
		   j=j+2;
		   informacion2[0][j] = ejemploLista.get(i).getNombre();
		   
		   }
	}
  else { //si no es mayor a 0
	  informacion2[0][0] = ejemploLista.get(i).getNombre()+"";
  }
  
  
  System.out.println("CA: " + ejemploLista.get(i).getCA() + " Nombre: "
  + ejemploLista.get(i).getNombre() + " " +"Precio:" + ejemploLista.get(i).getPrecio()+
   "AS:" +ejemploLista.get(i).getAS()+"ID:"+ejemploLista.get(i).getID());
	           }
   	 
   	//--------------------------------Organiza Datos------------------------------------------------  
   	 
   	 //1 es cargo 
   	 //0 es abono
   	 
   	 	int X=1;//inicializo
   	 	int Y=0;//inicializo
	 
	  for (int i = 0; i <= ejemploLista.size()-1; i++) {
		   
		   //si es mayor a 0 entra
		 if (i>0) {
			 
			 //si la cuentas son iguales entonces entra
		      if (ejemploLista.get(i).getID()==ejemploLista.get(i-1).getID() ) {
		    	  
		    	  // y si son iguales CA entra
		    		if  ( ejemploLista.get(i).getCA()== ejemploLista.get(i-1).getCA()) {
		    			X=X+1;
			    		   informacion2[X][Y] = ejemploLista.get(i).getPrecio()+""; 			
		    			}
		      
		    		  // pero si son distintas cargo o abono
		    		if 	  (ejemploLista.get(i).getCA()!=ejemploLista.get(i-1).getCA()) {
		    			  X=1;
		    			  Y=Y+1;
		    			  informacion2[X][Y] = ejemploLista.get(i).getPrecio()+"";	     
		    		      }
			    }		      
		      
		      //si son distintas las cuentas
		      if (ejemploLista.get(i).getID()!=ejemploLista.get(i-1).getID()) {

		    	  //si son distintas las cuentas de cargo abono
			    	  if  (ejemploLista.get(i-1).getCA()!=ejemploLista.get(i).getCA()) {
			    		               //Abono =0            y                   //cargo
				    		  if (ejemploLista.get(i-1).getCA()==0 && ejemploLista.get(i).getCA()==1 ) {
				    			  Y=Y+1; X=1;
						    		 informacion2[X][Y] = ejemploLista.get(i).getPrecio()+"";      
				    		  		}
				    		  		//Cargo            y                        //Abono
				    		  if(ejemploLista.get(i-1).getCA()==1 && ejemploLista.get(i).getCA()==0 ) {
				    			  Y=Y+3; X=1;
						    		 informacion2[X][Y] = ejemploLista.get(i).getPrecio()+"";	     
				    		  		}  
				    }//termina si son distintas el CA Ab
			    	  
			    	 if (ejemploLista.get(i).getCA()== ejemploLista.get(i-1).getCA()) {
		    			  Y=Y+2; X=1;
				    		 informacion2[X][Y] = ejemploLista.get(i).getPrecio()+"";  
		    		  
			    	 }//si son iguales CA
		     }//termina si son distintas las id 
		    	   	  		  
	}  
 else {// SI NO ES MAYOR A 0
	    	  
	 		 	if (ejemploLista.get(i).getCA()==1)//SI ES CARGO  
	 		 		{
	 		 				informacion2[1][Y] = ejemploLista.get(i).getPrecio()+"";
	 		   				}
		 		 	
	 		   	if (ejemploLista.get(i).getCA()==0) 
	 		   		{
	 		   				Y=Y+1;
	 		   				informacion2[1][Y] = ejemploLista.get(i).getPrecio()+"";
	 		   				}
			 		   	
		 		   	}//termina el else si no es mayor a 0
		 	}//termina el ciclo for
	   
return informacion2;
 } //termina el metodo
	
public void NumNomb() { //esto es para el conteo de los datos para usarlos en la balanza y en estados
	
	 for (int i = 0; i <ejemploLista.size(); i++) { 
if (i>0) {
    if (ejemploLista.get(i).getID()!=ejemploLista.get(i-1).getID()) {
    	T.nombre.add(ejemploLista.get(i).getNombre());
	   }
    else {}     //si es distinto no hace nada
}
else { //si no es mayor a 0
	T.nombre.add(ejemploLista.get(i).getNombre());		
	}
	 	}
	 		}
	
	
}

