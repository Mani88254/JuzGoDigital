package com.juzgodigital.googleSlide.util;

import com.juzgodigital.googleSlide.Model.*;

public class SlideResizerFormula {

	
	public static SlideModel resizeFormula(SlideModel slideModel,
			double oldWidth, double oldHeight, double newWidth, double newHeight) {
		
		double scaleX = newWidth /oldWidth;
		double scaleY = newHeight/oldHeight;
		

		double newX = slideModel.getX() * scaleX;
		double newY = slideModel.getY() * scaleY;
		double newW = slideModel.getWidth() * scaleX;
		double newH = slideModel.getHeight() * scaleY;
		

		
		double newRotation = slideModel.getRotation();
		
		
		return new SlideModel(newX, newY, newW, newH, newRotation);
	}
	
	public static SlideModel resizeWidthRotation(SlideModel slideModel,
			double oldWidth, double oldHeight, double newWidth, double newHeight) {
		
		
		double scaleX = newWidth /oldWidth;
		double scaleY = newHeight/oldHeight;
		
		double identifyAngle = Math.toRadians(slideModel.getRotation());
		
		double centerX = slideModel.getX() + slideModel.getWidth() / 2.0;
		double centerY = slideModel.getY() + slideModel.getHeight() /2.0;
		
		centerX = centerX * scaleX;
		centerY = centerY * scaleY;
		
		double newW = slideModel.getWidth() * scaleX;
		double newH = slideModel.getHeight()*scaleY;
		
		double cosA = Math.cos(identifyAngle);
        double sinA = Math.sin(identifyAngle);

        double rotatedX = centerX * cosA - centerX * sinA;
        double rotatedY = centerX * sinA + centerX * cosA;

        return new SlideModel(rotatedX - newW / 2.0, rotatedY - newH / 2.0, newW, newH, slideModel.getRotation());
    
			
	}
}
