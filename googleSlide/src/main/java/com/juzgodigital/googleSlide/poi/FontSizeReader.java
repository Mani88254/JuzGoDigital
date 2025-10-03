package com.juzgodigital.googleSlide.poi;

import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import org.apache.poi.xslf.usermodel.XSLFSlideLayout;
import org.apache.poi.xslf.usermodel.XSLFTextParagraph;
import org.apache.poi.xslf.usermodel.XSLFTextRun;
import org.apache.poi.xslf.usermodel.XSLFTextShape;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;

import java.io.FileInputStream;   

public class FontSizeReader {

    //=================Task 2 ====================== FontSize reader =============
    public static void main(String[] args) throws Exception {
        String filePath = "src/Pptx/Springboot.pptx";
        XMLSlideShow ppt = new XMLSlideShow(new FileInputStream(filePath));

        int slideIndex = 1;
        for (XSLFSlide slide : ppt.getSlides()) {
            System.out.println("Slide " + slideIndex++ + "====");

            for (XSLFShape shape : slide.getShapes()) {
                if (shape instanceof XSLFTextShape) {
                    XSLFTextShape textShape = (XSLFTextShape) shape;

                    for (XSLFTextParagraph para : textShape.getTextParagraphs()) {
                        for (XSLFTextRun run : para.getTextRuns()) {
                            Double fontSize = getResolvedFontSize(run, para, slide);
                            System.out.println("Text: \"" + run.getRawText() + "\" | Font Size: " + fontSize + "pt");
                           }
                    }
                }
                }
           }
        }

    private static Double getResolvedFontSize(XSLFTextRun run, XSLFTextParagraph para, XSLFSlide slide) {
        CTTextCharacterProperties rPr = run.getRPr(false);
        if (rPr != null && rPr.isSetSz()) {
            return rPr.getSz() / 100.0;
        }

        CTTextParagraphProperties pPr = para.getXmlObject().getPPr();
        if (pPr != null && pPr.isSetDefRPr() && pPr.getDefRPr().isSetSz()) {
            return pPr.getDefRPr().getSz() / 100.0;
        }

        if (para.getParentShape() instanceof XSLFTextShape) {
            XSLFTextShape shape = para.getParentShape();
            if (shape.getTextParagraphs().size() > 0) {
                CTTextCharacterProperties defRPr = shape.getTextParagraphs().get(0).getXmlObject().getPPr().getDefRPr();
                if (defRPr != null && defRPr.isSetSz()) {
                    return defRPr.getSz() / 100.0;
                }
               }
            }

        XSLFSlideLayout layout = slide.getSlideLayout();
        if (layout != null) {
            System.out.println("layot was null !!! ");
        }

        return 18.0;
       }
	
}

