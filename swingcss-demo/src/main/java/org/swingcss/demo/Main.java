package org.swingcss.demo;

import static org.swingcss.utils.FontTools.loadFontsFromDirectory;

import java.net.URISyntaxException;
import org.swingcss.demo.examples.FlexSwingLibExamples;
import org.swingcss.demo.examples.windows.FlexboxShowcase;


public final class Main {


  public static void main(String[] args) throws URISyntaxException {
	loadFontsFromDirectory("/fonts/JetBrainsMono-2.304/fonts/ttf");
	loadFontsFromDirectory("/fonts/New_Amsterdam");
//	FlexSwingLibExamples flexSwingLibExamples = new FlexSwingLibExamples();
	  FlexboxShowcase example = new FlexboxShowcase();
	  example.setVisible(true);
  }


}
