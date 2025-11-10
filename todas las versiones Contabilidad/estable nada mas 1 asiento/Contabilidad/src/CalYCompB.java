import java.util.Set;

public class CalYCompB {
public static final Set<String> Activos = Set.of(
			"Efectivo","Inversiones Temporales","Mercancías, Inventarios o almacén","Clientes","Documentos Por Cobrar","Deudores Diversos","Anticipo a Proveedores","Terrenos","Edificios","Mobiliario Y Equipo","Equipo de Computo","Equipo de Entrega","Depositos de Garantia","Inversiones Permanentes",
			"Gastos de Investigacion y Desarrollo","Gastos en Etapas Preoperativas","Gastos de Mercadotecnia","Gastos De Organizacion","Gastos De Instalacion","Papeleria Y Utilies","Propaganda Y Publicidad","Primas de Seguros","Rentas Pagadas Por Anticipado","Intereses Pagados Por Anticipado"
		);
public static final Set<String> Pasivos = Set.of(
			"Provedores","Documentos Por Pagar","Acredores Diversos","Anticipo de Clientes","Gastos Pendientes de Pago","Impuestos Pendientes de Pago","Hipotecas por Pagar, Acredores Hipotecarios","Documentos Por Pagar a Largo Plazo","Cuentas por Pagar a Largo Plazo","Rentas Cobradas Por Anticipado","Intereses Cobrados por Anticipado"
		);
	
	public double NAs[] = new double[100];
	public static double[] GuardaPrecio= new double[100];
	public static double[] AbonoCargo= new double[100];
	public static double[] id= new double[100];
	public static String[] nombres = new String[100];
	
	//public static double[] GuardaPrecio= new double[100];
//	public static double[] AbonoCargo= new double[100];
	//public static double[] id= new double[100];
// public static String[] nombres = new String[100];

	public int i=0,y=0;
	public static double Precios;
	private double NumdeAst;
	public double[] GNAs(double NumCA,double NTotAs) {
		
		this.NumdeAst=NTotAs;
		NAs[h] = NumCA;
		System.out.print("arreglo el dato num"+NAs[h]);
		h=h+1;
		 return NAs;	
	}
	double Ns[][] = new double[(int) NumdeAst][100];
	//double Ns[][] = new double[(int) NumdeAst][100];
	
public int CerooUno(String dato1)//determina si es pasivo o activo y pasa el nombre
	{
		int cer = 9;	

		if (Activos.contains(dato1)) {
			cer=1;
			///System.out.print("el dato es cierto y es "+ dato1);
		}
		if (Pasivos.contains(dato1)) {	
			 cer=0;
			// System.out.print("el dato es falso y es "+ dato1);
		}
		
	return cer;
	}
public int AumDis(double AcPas,String dato2)//determina si es abono o cargo y lo pasa
{
	int AumDis = 9;
	if (AcPas==1 && dato2.equalsIgnoreCase("+")) {
		 AumDis=1;//cargo
		}
	if (AcPas==1 && dato2.equalsIgnoreCase("-")) {
		 AumDis=0;//abono
		}
	
	if (AcPas==0 && dato2.equalsIgnoreCase("+")) {
		 AumDis=0;//abono
		}
	if (AcPas==0 && dato2.equalsIgnoreCase("-")) {
		 AumDis=1;//cargo
		}
	// System.out.println("No "+ i+"abono o Cargo ==" +AumDis);
	// System.out.println("No "+ i+"abono o Cargo == " +AbonoCargo[i]);
	 return AumDis;	 
}
int h=0;
int f=0;
int g=0;
public String[][] obtieneMariz(double numv) {
	
	String informacion[][] = new String[(int)numv][4];
	double  auxiliar,auxiliar2;
    String auxiliar3;
      
for(int i=0;i<numv;i++)
	{
		if (AbonoCargo[i]==1) {
			 informacion[i][0] = nombres[i];
			 //String dos =String.valueOf(GuardaPrecio[i]);
			informacion[i][2] = GuardaPrecio[i]+"";
			 }
		else {
		 informacion[i][1] = nombres[i];
		 System.out.print("abono"+GuardaPrecio[i]);
		 //String dos1 =String.valueOf(GuardaPrecio[i]);
		informacion[i][3] = GuardaPrecio[i]+"";
		//informacion[i][3] = dos1;
	}
		
	}
	 return informacion;
	 //informacion[x][4] = miLista.get(x).getTelefonoPersona() + "";
}
public int Id(String nombre) {
	int id=0;
	switch(nombre)
	{	   
	   case"Efectivo" :
		   id=1;      
	      break; 	   
	 case "Inversiones Temporales":
		 id=2;
	      break;
	 case "Mercancías":
		 id=3;
	      break;
	 case "Mercancías, Inventarios o almacén":
		 id=4;
	      break;
	 case "Clientes":
		 id=5;
	      break;
	 case "Documentos Por Cobrar":
		 id=6;
	      break;
	 case "Deudores Diversos":
		 id=7;
	      break;
	 case  "Anticipo a Proveedores":
		 id=8;
	      break;
	 case "Terrenos":
		 id=9;
		 break;
	 case "Edificios":
		 id=10;
		 break;
	 case "Mobiliario Y Equipo":
		 id=11;
		 break;
	 case      "Equipo de Computo": 
		 id=12;
		 break;
	 case "Equipo de Entrega":
	 id=13;
	 break;
	 
	 case "Depositos de Garantia": 
	 id=14;
	 break;
	 
	 case "Inversiones Permanentes":
	 id=15;
	 break;
	 
	 case "Gastos de Investigacion y Desarrollo": 
	 id=16;
	 break;
	 
	 case "Gastos en Etapas Preoperativas":
	 id=17;
	 break;
	 
	 case "Gastos de Mercadotecnia": 
	 id=18;
	 break;
	 
	 case "Gastos De Organizacion": 
		 id=19;
		 break;
	 case "Gastos De Instalacion": 
		 id=20;
		 break;
	 case "Papeleria Y Utilies": 
		 id=21;
		 break;
	 case "Propaganda Y Publicidad": 
		 id=22;
		 break;
	 case "Primas de Seguros": 
		 id=23;
		 break;
	 case "Rentas Pagadas Por Anticipado": 
		 id=24;
		 break;
	 case "Intereses Pagados Por Anticipado": 
		 id=25;
		 break;
	
	}
	return id; 
}
public String GuardaArBidi(int F,int G) {
	
	f=F;
	g=G;
	
	for (;f<NAs[f];f++) {
		for (;g<NAs[f];g++){	
		Ns[f][g] =Precios;
		
		return ""+f+g;
		}	
	}
	h=0;
	f=0;
	g=0;
	return null;
	
}
}

	
