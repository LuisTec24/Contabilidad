public class MetodosM implements Comparable<MetodosM>{
		private  int ID;
		private  int AS;
		 private int CA;
		 private String Nombre;
	     private  double Precio;
	     
	     
	     public MetodosM(int _CA, String _Nombre, double _Precio,int _ID,int _AS) {
	       setCA(_CA);
	       setName(_Nombre);
	       setPrecio(_Precio);
	       setID(_ID);
	       setAS(_AS);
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
	     public int getID() {
	         return ID;
	     }
	     public int getAS() {
	         return AS;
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
	     public void setID(int _ID) {
	         ID = _ID;
	     }
	     public void setAS(int _AS) {
	         AS = _AS;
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