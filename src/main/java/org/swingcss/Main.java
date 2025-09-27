package org.swingcss;

import static org.swingcss.utils.FontTools.loadFontsFromDirectory;

import java.net.URISyntaxException;
import org.swingcss.examples.FlexSwingLibExamples;
import org.swingcss.examples.windows.FlexDirectionExample;


public final class Main {


  public static void main(String[] args) throws URISyntaxException {
	loadFontsFromDirectory("/fonts/JetBrainsMono-2.304/fonts/ttf");
	loadFontsFromDirectory("/fonts/New_Amsterdam");
//	FlexSwingLibExamples flexSwingLibExamples = new FlexSwingLibExamples();
	  FlexDirectionExample example = new FlexDirectionExample();
  }


}