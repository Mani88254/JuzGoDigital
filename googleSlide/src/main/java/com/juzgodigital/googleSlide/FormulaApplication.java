package com.juzgodigital.googleSlide;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.juzgodigital.googleSlide.Model.SlideModel;
import com.juzgodigital.googleSlide.util.SlideResizerFormula;

@SpringBootApplication
public class FormulaApplication {

	public static void main(String[] args) {
		
		SlideModel textBox = new SlideModel(100, 50, 400, 200, 0);
		SlideModel resizedTextBox = SlideResizerFormula.resizeFormula(textBox,
                1920, 1080,   
                1280, 720     
        );

        System.out.println("Old: " + textBox);
        System.out.println("New: " + resizedTextBox);

        SlideModel image = new 		SlideModel(200, 100, 300, 150, 45);
		SlideModel resizedImage = SlideResizerFormula.resizeWidthRotation(image,
                16, 9, 
                4, 3      
        );

        System.out.println("Old: " + image);
        System.out.println("New (rotated): " + resizedImage);
        
		SpringApplication.run(FormulaApplication.class, args);
		
		
	}

}
