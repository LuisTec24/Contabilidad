import java.util.Comparator;

public class OrdenaT implements Comparator<MetodosM> {
	
	public int compare(MetodosM o1, MetodosM o2) {
		if (o1.getID()>o2.getID()) {
	    	 return 0;
	     }else if (o1.getID()<o2.getID()){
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
