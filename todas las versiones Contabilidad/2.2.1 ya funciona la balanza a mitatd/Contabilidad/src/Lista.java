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
		
		//nombre
		
    String informacion2[][] = new String[10][j];
   	j=0;
   	 for (int i = 0; i <= ejemploLista.size()-1; i++) { 
  if (i>0) {
	   if (ejemploLista.get(i).getID()!=ejemploLista.get(i-1).getID()) {
		   j=j+2;
		   informacion2[0][j] = ejemploLista.get(i).getNombre();
		   }
	}
  else {
	  informacion2[0][0] = ejemploLista.get(i).getNombre()+"";
  }
  
  
  
  System.out.println("CA: " + ejemploLista.get(i).getCA() + " Nombre: "
          + ejemploLista.get(i).getNombre() + " " +"Precio:" + ejemploLista.get(i).getPrecio()+
          "AS:" +ejemploLista.get(i).getAS()+"ID:"+ejemploLista.get(i).getID());
	           }
   	 
   	 int X=1;
	 int Y=0;
	 					//datos
	   
	   for (int i = 0; i <= ejemploLista.size()-1; i++) {
		 if (i>0) {
		      if (ejemploLista.get(i).getID()==ejemploLista.get(i-1).getID() 
		    	  && ejemploLista.get(i).getCA()== ejemploLista.get(i-1).getCA()) {
		    	  	X=X+1;
		    		informacion2[X][Y] = ejemploLista.get(i).getPrecio()+"";
		    		
		   }
		      if (ejemploLista.get(i).getID()==ejemploLista.get(i-1).getID() 
			    	  && ejemploLista.get(i).getCA()!= ejemploLista.get(i-1).getCA()) {
		    	  X=1;
		    	  Y=Y+1;
		  		  informacion2[X][Y] = ejemploLista.get(i).getPrecio()+"";
	    		  //X=X+1;	     
			   }
		      
		      if (ejemploLista.get(i).getID()!=ejemploLista.get(i-1).getID()) {
		    	  X=1;
		    	  
			    	  if  (ejemploLista.get(i).getCA()!= ejemploLista.get(i-1).getCA()) {
			    		  
			    		  if (ejemploLista.get(i).getCA()==1 && ejemploLista.get(i-1).getCA()==0) {
			    			  Y=Y+2; X=1;
					    		 informacion2[X][Y] = ejemploLista.get(i).getPrecio()+"";      
			    		  }
			    		  if(ejemploLista.get(i).getCA()==0 && ejemploLista.get(i-1).getCA()==1) {
			    			  Y=Y+3; X=1;
					    		 informacion2[X][Y] = ejemploLista.get(i).getPrecio()+"";	     
			    		  }
			    	  }
			    	  
		    		  if (ejemploLista.get(i).getCA()== ejemploLista.get(i-1).getCA()) {
		    			  Y=Y+2; X=1;
				    		 informacion2[X][Y] = ejemploLista.get(i).getPrecio()+"";  
		    		  }}}
		 
		 else {
		 		 if (ejemploLista.get(i).getCA()==1) {
		 		   	informacion2[1][0] = ejemploLista.get(i).getPrecio()+"";
		 		   			}
		 		   	if (ejemploLista.get(i).getCA()==0) {
		 		   	informacion2[1][1] = ejemploLista.get(i).getPrecio()+"";
		 		   	 }}}
	   return informacion2;
	   }  	
	
	public String[][] BalanzaComp() {
		Lista Lista=new Lista();//objeto instancia
		 String DatTab[][] = new String[10][j];
		 int i=0;
		 	while (i<j) {
			 if(i>0) {
			 double id1,id2,CA,Pre;
			 id2=ejemploLista.get(i).getID();
			 id1=ejemploLista.get(i-1).getID();
			 CA=ejemploLista.get(i-1).getCA();
			 Pre=ejemploLista.get(i-1).getPrecio();
			 Lista.Orden(id1,id2,CA,Pre,i);
			 i=i+1;
			 if (id1!=id2) {
			DatTab[1][jy]=""+dato1;
			DatTab[2][jy]=""+dato2;
				 jy=jy+1;
				 dato1=0;
				 dato2=0;
			 }
			 
		 }
			 
			 else {
			 i++;
		 }}
		 	 return DatTab;	}
	
	
	private double Orden(double id1,double id2,double CA,double Pre,int i) {
		 if (id1==id2) {
			 	if (CA==0){//si es abono
				 	SumaO(Pre);	
			 	}else {//si no es
			 		SumaP(Pre);	
			 	} 	
		 }if (id1!=id2){
			
			dato1=SumaO(dato1);
			dato2=SumaP(dato2);
			dato1=0-dato1;
			dato2=0-dato2;
			
			}	 
	return 2;
	}
	
	double R=0;
	double ratio=0;
	public double SumaO(double Pre) {
		 ratio=Pre+ratio;
		return ratio;
	}
	public double SumaP(double Pre) {
		R=Pre+R;
		return R;
	}
	
	
}
