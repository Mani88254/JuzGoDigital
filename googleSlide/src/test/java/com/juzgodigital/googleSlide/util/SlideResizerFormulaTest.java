package com.juzgodigital.googleSlide.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.juzgodigital.googleSlide.Model.SlideModel;

public class SlideResizerFormulaTest {
	
	@ParameterizedTest(name = "Resize (no rotation): {5}x{6} → {7}x{8}")
    @CsvSource({
        // x, y, w, h, rot, oldW, oldH, newW, newH
        // Aspect ratio conversions
        "100,50,400,200,0, 16,9, 4,3",
        "200,100,800,400,0, 16,9, 16,10",
        "50,30,200,100,0, 13.33,7.5, 10,7.5",
        "70,40,300,150,0, 1920,1080, 1440,1080",
        "120,60,300,150,0, 1280,720, 1024,768",
        "100,50,200,100,0, 16,9, 9,16",
        "50,50,100,100,0, 16,9, 1,1",
        "10,5,20,10,0, 2,2, 200,100",
        "20,45,12,34,0,12.33,2.3,4,3",

        // Extra aspect ratios
        "300,150,600,300,0, 4,3, 16,9",
        "400,200,800,400,0, 16,9, 21,9",
        "500,250,1000,500,0, 3,2, 5,4",
        "600,300,1200,600,0, 5,4, 4,3",

        // Unit-based changes- inches/ cm →/points
        "50,20,150,100,0, 10,7.5, 25.4,19.05",  
        "60,30,200,120,0, 25.4,19.05, 720,540",
        "40,25,160,80,0, 720,540, 10,7.5",      

        // Pixels increasing/decreasing
        "100,50,400,200,0, 1366,768, 1920,1080",
        "200,100,800,400,0, 1920,1080, 1366,768",

        // Very small → very large
        "15,10,30,20,0, 1,1, 500,500",
        "5,5,10,10,0, 0.5,0.5, 1000,1000"
    })
    public void testResizeFormula(double x, double y, double w, double h, double rotation,
                                  double oldW, double oldH, double newW, double newH) {

         SlideModel obj = new SlideModel(x, y, w, h, rotation);

        SlideModel resized = SlideResizerFormula.resizeFormula(obj, oldW, oldH, newW, newH);

        assertNotNull(resized);
        assertTrue(resized.getWidth() > 0);
        assertTrue(resized.getHeight() > 0);
        assertEquals(rotation, resized.getRotation(), 0.01);
    }


    //=================Resized with rotation=====================
    @ParameterizedTest(name = "Resize with rotation {4}°: {5}x{6} → {7}x{8}")
    @CsvSource({
        // x, y, w, h, rot, oldW, oldH, newW, newH
        "200,100,300,150,30, 16,9, 4,3",
        "250,125,350,175,45, 1920,1080, 1440,1080",
        "300,150,400,200,60, 1280,720, 1024,768",
        "100,50,150,100,90, 16,9, 9,16",
        "50,25,120,60,120, 4,3, 16,9",
        "60,30,200,100,135, 10,7.5, 25.4,19.05",
        "75,40,250,125,180, 1366,768, 1920,1080",
        "80,50,300,150,270, 1,1, 500,500",
        "120,60,400,200,300, 21,9, 16,9",
        "150,75,500,250,315, 9,16, 16,9"
    })
    public void testResizeFormulaWithRotation(double x, double y, double w, double h, double rotation,
                                              double oldW, double oldH, double newW, double newH) {

        SlideModel obj = new SlideModel(x, y, w, h, rotation);

        SlideModel resized = SlideResizerFormula.resizeWidthRotation(obj, oldW, oldH, newW, newH);

        assertNotNull(resized);
        assertTrue(resized.getWidth() > 0);
        assertTrue(resized.getHeight() > 0);
        assertEquals(rotation, resized.getRotation(), 0.01); 
    }
}
	


