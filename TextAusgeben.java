package task01;

import java.util.Iterator;

import de.tha.prog2.tools.TextProvider;

public class TextAusgeben {


public static void main(String[] args) {
	TextProvider textprovider = new TextProvider();
	Iterator<String> it =textprovider.iterator();
	while (it.hasNext()) {
		String string = (String) it.next();
		System.out.println(string);
		
	}
		
	}
	
	
	
}


