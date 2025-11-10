import java.util.Set;
public class CalYCompB {
	//Servicios
public static final Set<String> Activos = Set.of(
			"Efectivo","Inversiones Temporales","Mercancías, Inventarios o almacén","Clientes","Documentos Por Cobrar","Deudores Diversos","Anticipo a Proveedores","Terrenos","Edificios","Mobiliario Y Equipo","Equipo de Computo","Equipo de Entrega","Depositos de Garantia","Inversiones Permanentes",
			"Gastos Admon","Gastos Venta","Gastos de Investigacion y Desarrollo","Gastos en Etapas Preoperativas","Gastos de Mercadotecnia","Gastos De Organizacion","Gastos De Instalacion","Papeleria Y Utilies","Propaganda Y Publicidad","Primas de Seguros","Rentas Pagadas Por Anticipado","Intereses Pagados Por Anticipado","Iva Acreditable");
public static final Set<String> Pasivos = Set.of(
			"Provedores","Documentos Por Pagar","Acredores Diversos","Anticipo de Clientes","Gastos Pendientes de Pago","Impuestos Pendientes de Pago","Hipotecas por Pagar", "Acredores Hipotecarios","Documentos Por Pagar a Largo Plazo","Cuentas por Pagar a Largo Plazo",
			"Rentas Cobradas Por Anticipado","Intereses Cobrados por Anticipado","Ingresos X Servicios","Capital Social","Iva x Pagar"
			);
//Comercial

/*
"Compras",
"Dev s/v",
"Des s/v",

"Dev s/c",
"Des s/c",
"Ventas",
*/
/*
"Gastos de compra", 
"Inventario inicial",
"Inventario final", 
"Gastos de operaciones", 
"Otros gastos", 

"Otros productos",
"Productos financieros",

*/

//Comercial
public static final Set<String> Activos1 = Set.of(
		"Efectivo","Inversiones Temporales","Mercancías, Inventarios o almacén","Clientes","Documentos Por Cobrar","Deudores Diversos","Anticipo a Proveedores","Terrenos","Edificios","Mobiliario Y Equipo","Equipo de Computo","Equipo de Entrega","Depositos de Garantia","Inversiones Permanentes",
		"Gastos Admon","Gastos Venta","Gastos de Investigacion y Desarrollo","Gastos en Etapas Preoperativas","Gastos de Mercadotecnia","Gastos De Organizacion","Gastos De Instalacion","Papeleria Y Utilies","Propaganda Y Publicidad","Primas de Seguros","Rentas Pagadas Por Anticipado","Intereses Pagados Por Anticipado","Iva Acreditable","Compras",
		"Dev s/v","Des s/v","Gastos Financieros","Gastos de compra", 
		"Inventario inicial",
		"Inventario final", 
		"Gastos de operaciones", 
		"Otros gastos"
		);
public static final Set<String> Pasivos1 = Set.of(
		"Efectivo","Inversiones Temporales","Mercancías, Inventarios o almacén","Clientes","Documentos Por Cobrar","Deudores Diversos","Anticipo a Proveedores","Terrenos","Edificios","Mobiliario Y Equipo","Equipo de Computo","Equipo de Entrega","Depositos de Garantia","Inversiones Permanentes",
		"Gastos Admon","Gastos Venta","Gastos de Investigacion y Desarrollo","Gastos en Etapas Preoperativas","Gastos de Mercadotecnia","Gastos De Organizacion","Gastos De Instalacion","Papeleria Y Utilies","Propaganda Y Publicidad","Primas de Seguros","Rentas Pagadas Por Anticipado","Intereses Pagados Por Anticipado","Iva Acreditable","Dev s/c",
		"Des s/c","Ventas","Otros productos","Isr","Ptu",
		"Productos financieros"
		);

public int CerooUno(String dato1)//determina si es pasivo o activo y pasa el nombre
	{
		int cer = 9;
		if (Panel1.UD==1) {//de servicios
			
			if (Activos.contains(dato1)) {
				cer=1;
				///System.out.print("el dato es cierto y es "+ dato1);
			}
			if (Pasivos.contains(dato1)) {	
				 cer=0;
				// System.out.print("el dato es falso y es "+ dato1);
			}	
		}else {
			System.out.print("Entra a Comercial");
			if (Activos1.contains(dato1)) {
				cer=1;
				///System.out.print("el dato es cierto y es "+ dato1);
			}
			if (Pasivos1.contains(dato1)) {	
				 cer=0;
				// System.out.print("el dato es falso y es "+ dato1);
			}			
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
	
	 return AumDis;	 
}

public int Id(String nombre)   //determina su id 
{
	int id=0;
	if (Panel1.UD==1) {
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
		      
		 case  "Iva Acreditable":
			 id=9;
		      break;      
		      
		 case "Terrenos":
			 id=10;
			 break;
		 case "Edificios":
			 id=11;
			 break;
		 case "Mobiliario Y Equipo":
			 id=12;
			 break;
		 case      "Equipo de Computo": 
			 id=13;
			 break;
		 case "Equipo de Entrega":
		 id=14;
		 	break;
		 
		 case "Depositos de Garantia": 
		 id=15;
		 	break;
		 
		 case "Inversiones Permanentes":
		 id=16;
		 	break;
		 
		 case "Gastos de Investigacion y Desarrollo": 
		 id=17;
		 	break;
		 
		 case "Gastos en Etapas Preoperativas":
		 id=18;
		 	break;
		 
		 case "Gastos de Mercadotecnia": 
		 id=19;
		 	break;
		 case "Gastos De Organizacion": 
			 id=20;
			 break;
		 case "Gastos De Instalacion": 
			 id=21;
			 break;
		 case "Papeleria Y Utilies": 
			 id=22;
			 break;
		 case "Propaganda Y Publicidad": 
			 id=23;
			 break;
		 case "Primas de Seguros": 
			 id=24;
			 break;
		 case "Rentas Pagadas Por Anticipado": 
			 id=25;
			 break;
		 case "Intereses Pagados Por Anticipado": 
			 id=26;
			 break; 
	case "Provedores": 
		 id=27;
		 break;	
		 
	case "Documentos Por Pagar": 
		id=28;
		break;
		
	case "Acredores Diversos": 
		id=29;
		break;

	case "Anticipo de Clientes": 
		id=30;
		break;

	case "Gastos Pendientes de Pago": 
		id=31;
		break;

	case "Impuestos Pendientes de Pago": 
		id=32;
		break;

	case "Iva x Pagar": 
		id=33;
		break;

	case "Hipotecas por Pagar": 
		id=34;
		break;

	case "Acredores Hipotecarios": 
		id=35;
		break;

	case "Documentos Por Pagar a Largo Plazo": 
		id=36;
		break;

	case "Cuentas por Pagar a Largo Plazo": 
		id=37;
		break;

	case "Rentas Cobradas Por Anticipado": 
		id=38;
		break;

	case "Intereses Cobrados por Anticipado": 
		id=39;
		break;

	case "Ingresos X Servicios": 
		id=40;
		break;
	case "Gastos Admon": 
		id=41;
		break;
	case "Gastos Venta": 
		id=42;
		break;	
	case "Capital Social": 
		id=43;
		break;	
		}
		
	}else {//si no es servicios
		/*
		"Compras",
		"Dev s/v",
		"Des s/v",
		
		"Dev s/c",
	    "Des s/c",
	    "Ventas",
		*/
		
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
		      
		 case  "Iva Acreditable":
			 id=9;
		      break;        
		 case "Terrenos":
			 id=10;
			 break;
		 case "Edificios":
			 id=11;
			 break;
		 case "Mobiliario Y Equipo":
			 id=12;
			 break;
		 case      "Equipo de Computo": 
			 id=13;
			 break;
		 case "Equipo de Entrega":
		 id=14;
		 	break;
		 
		 case "Depositos de Garantia": 
		 id=15;
		 	break;
		 
		 case "Inversiones Permanentes":
		 id=16;
		 	break;
		 
		 case "Gastos de Investigacion y Desarrollo": 
		 id=17;
		 	break;
		 case "Gastos en Etapas Preoperativas":
		 id=18;
		 	break;
		 case "Gastos de Mercadotecnia": 
		 id=19;
		 	break;
		 case "Gastos De Organizacion": 
			 id=20;
			 break;
		 case "Gastos De Instalacion": 
			 id=21;
			 break;
		 case "Papeleria Y Utilies": 
			 id=22;
			 break;
		 case "Propaganda Y Publicidad": 
			 id=23;
			 break;
		 case "Primas de Seguros": 
			 id=24;
			 break;
		 case "Rentas Pagadas Por Anticipado": 
			 id=25;
			 break;
		 case "Intereses Pagados Por Anticipado": 
			 id=26;
			 break; 
	case "Provedores": 
		 id=27;
		 break;	
		 
	case "Documentos Por Pagar": 
		id=28;
		break;
		
	case "Acredores Diversos": 
		id=29;
		break;

	case "Anticipo de Clientes": 
		id=30;
		break;

	case "Gastos Pendientes de Pago": 
		id=31;
		break;

	case "Impuestos Pendientes de Pago": 
		id=32;
		break;

	case "Iva x Pagar": 
		id=33;
		break;

	case "Hipotecas por Pagar": 
		id=34;
		break;

	case "Acredores Hipotecarios": 
		id=35;
		break;

	case "Documentos Por Pagar a Largo Plazo": 
		id=36;
		break;

	case "Cuentas por Pagar a Largo Plazo": 
		id=37;
		break;

	case "Rentas Cobradas Por Anticipado": 
		id=38;
		break;

	case "Intereses Cobrados por Anticipado": 
		id=39;
		break;
	case "Ingresos X Servicios": 
		id=40;
		break;		
	case "Gastos Admon": 
		id=41;
		break;
	case "Gastos Venta": 
		id=42;
		break;	
	case "Compras":  
		id=43;
		break;
	case "Dev s/v":  
		id=44;
		break;
	case "Des s/v":  
		id=45;
		break;
		
	case "Dev s/c":  
		id=46;
		break;
	case "Des s/c":  
		id=47;
		break;
	case "Ventas":  
		id=48;
		break;
	case "Gastos Financieros":  
		id=49;
		break;
	case "Gastos de compra":  
		id=50;
		break;
	case "Inventario inicial":  
		id=51;
		break;
	case "Inventario final":  
		id=52;
		break;	
	case "Otros gastos":  
		id=53;
		break;	
	case "Otros productos":  
		id=54;
		break;
	case "Productos financieros":  
		id=55;
		break;
		
	case "Isr":  
		id=56;
		break;
	case "Ptu":  
		id=57;
		break;
		
	case "Capital Social": 
		id=58;
		break;	
		
		}		
		
	}
		return id;
		
		/*
		"Gastos de compra", 
		"Inventario inicial",
		"Inventario final", 
		"Gastos de operaciones", 
		"Otros gastos", 

		"Otros productos",
		"Productos financieros",

		*/
		
}

}