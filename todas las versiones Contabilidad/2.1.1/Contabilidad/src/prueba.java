

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Scanner;

public class prueba {

public static class empresa implements Comparable<empresa> {
 
	 private int CA;
     private String Nombre;
     private double Precio ;
    // private int Edad;
     //private String Empresa;
     private empresa(int _CA, String _Nombre, double _Precio// int _Edad, String _Empresa
    		 ) {
         setCA(_CA);
         setName(_Nombre);
         setPrecio(_Precio);
         //setAge(_Edad);  setBusiness(_Empresa);
     }
     public int getCA() {
         return CA;
     }
     public String getNombre() {
         return Nombre;
     }

     public double getPrecio() {
         return Precio;
     }
     public void setCA(int _CA) {
         CA = _CA;
     }

     public void setName(String _Nombre) {
         Nombre = _Nombre;
     }

     public void setPrecio(double _Precio) {
         Precio = _Precio;
     }

     public int compareTo(empresa e) {
     if (e.getCA()>CA) {
    	 return -1;
     }else if (e.getCA()>CA){
    	 return 0;
     }else {
    	 return 1;
     }}
     
     
     
 }
	public static void main(String[] args) {
		Scanner en =new Scanner(System.in);
		String nom;
		int CA;
		double Pr;
		List<empresa> ejemploLista = new ArrayList<empresa>();
		for (int i=0;i<4;i++) {
	
			System.out.println("cargo o Abono");
			CA=en.nextInt();
			System.out.println("ingresa el numbre");
			nom=en.next();
			System.out.println("ingresa el Precio");
			Pr=en.nextDouble();
			//System.out.println("para que asiento es");
			//an=en.nextInt();
	empresa e = new empresa(CA,nom,Pr//,Pe,"a"
			);
	ejemploLista.add(e);
		}
			
		Collections.sort(ejemploLista);
	
	 System.out.println("-----------------------------------");
     for (int i = 0; i <= ejemploLista.size()-1; i++) {
         System.out.println("CA: " + ejemploLista.get(i).CA + " Nombre: "
                 + ejemploLista.get(i).Nombre + " " + ejemploLista.get(i).Precio
                 + " Precio: " + ejemploLista.get(i).Precio);
     }
     
     //ejemploLista.remove(3);
	
	}
}
