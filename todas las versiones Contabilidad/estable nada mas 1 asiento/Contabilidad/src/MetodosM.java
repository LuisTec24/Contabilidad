public class MetodosM implements Comparable<MetodosM>{
		 private int CA;
		 private String Nombre;
	     private  double Precio ;
	     
	     public MetodosM(int _CA, String _Nombre, double _Precio) {
	       setCA(_CA);
	       setName(_Nombre);
	       setPrecio(_Precio);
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
	     public int compareTo(MetodosM e) {
	     if (e.getCA()>CA) {
	    	 return -1;
	     }else if (e.getCA()>CA){
	    	 return 0;
	     }else {
	    	 return 1;
	     }}	     
}