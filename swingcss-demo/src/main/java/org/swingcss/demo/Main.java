package org.swingcss.demo;

import static org.swingcss.utils.FontTools.loadFontsFromDirectory;

import java.net.URISyntaxException;
import org.swingcss.demo.examples.FlexSwingLibExamples;
import org.swingcss.demo.examples.windows.FlexboxShowcase;
import org.swingcss.demo.examples.windows.CssControlsShowcase;
import org.swingcss.demo.examples.windows.SwingCssShowcase;


public final class Main {


  public static void main(String[] args) throws URISyntaxException {
	loadFontsFromDirectory("/fonts/JetBrainsMono-2.304/fonts/ttf");
	loadFontsFromDirectory("/fonts/New_Amsterdam");
//	FlexSwingLibExamples flexSwingLibExamples = new FlexSwingLibExamples();
	  if (args.length > 0 && "--controls".equals(args[0])) {
	    new CssControlsShowcase().setVisible(true);
	    return;
	  }
	  if (args.length > 0 && "--components".equals(args[0])) {
	    new SwingCssShowcase().setVisible(true);
	    return;
	  }
	  FlexboxShowcase example = new FlexboxShowcase();
	  example.setVisible(true);
  }


}
