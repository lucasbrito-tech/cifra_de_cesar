package application;

public class CaesarCipher {
	
    public String cipher(String message, int offset) {
    	StringBuilder result = new StringBuilder();
    	for (char character : message.toCharArray()) {
    	    if (character != ' ') {
    	    	boolean uppercase = false;
    	    	if(Character.isUpperCase(character)) {
    	    		uppercase = true;
    	    		character = Character.toLowerCase(character);
    	    	}
    	        int originalAlphabetPosition = character - 'a';
    	        int newAlphabetPosition = (originalAlphabetPosition + offset) % 26;
    	        char newCharacter = (char) ('a' + newAlphabetPosition);
    	        if(uppercase == true) {
    	        	newCharacter = Character.toUpperCase(newCharacter);
    	        	uppercase = false;
    	        }
    	        result.append(newCharacter);
    	    } else {
    	        result.append(character);
    	    }
    	}
    	return result.toString();
    }
    
    public String decipher(String message, int offset) {
    	return cipher(message, 26 - (offset % 26));
    }
    
}
