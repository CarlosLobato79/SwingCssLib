package org.flexswing;

import static org.flexswing.utils.FontTools.loadFontsFromDirectory;

import java.net.URISyntaxException;
import org.flexswing.examples.FlexSwingLibExamples;


public final class Main {


  public static void main(String[] args) throws URISyntaxException {
	loadFontsFromDirectory("/fonts/JetBrainsMono-2.304/fonts/ttf");
	loadFontsFromDirectory("/fonts/New_Amsterdam");
	FlexSwingLibExamples flexSwingLibExamples = new FlexSwingLibExamples();

  }


}