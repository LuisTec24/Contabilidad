import java.util.Comparator;

public class OrdAsientos implements Comparator<MetodosM>
{
	@Override/*
	public int compare(MetodosM o1, MetodosM o2) {
		if (o1.getAS()>o2.getAS()) {
	    	 return +1;
	     }else if (o1.getAS()<o2.getAS()){
	    	return -1;
	     }else if (o1.getCA()<o2.getCA()) {
	    	 return -1; 
	     }else if (o1.getCA()<o2.getCA()) {
	    	 return +1;
	     }
		return 0;
	     }*/
	
	public int compare(MetodosM o1, MetodosM o2) {
		if (o1.getAS()>o2.getAS()) {
	    	 return 0;
	     }else if (o1.getAS()<o2.getAS()){
	    	return -1;
	     }else {
	    	  if (o1.getCA()>o2.getCA()) {
		    	 return -1;
		     }else if (o1.getCA()<o2.getCA()) {
		    	 return 0;
		     }else
		    	 return 0	;
	     }
		}	
	
	
}
