import java.awt.Toolkit;

import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.DocumentFilter.FilterBypass;

public class Filter extends DocumentFilter{
	private int max;
	public Filter(int max) {
		this.max = max;
	}
	 public void replace(FilterBypass fb, int offs, int length, String str, javax.swing.text.AttributeSet a)
	            throws BadLocationException {

	        if ((fb.getDocument().getLength() + str.length()
	                - length) <= max)
	            super.replace(fb, offs, length, str, a);
	        else
	            Toolkit.getDefaultToolkit().beep();
	    }
}
