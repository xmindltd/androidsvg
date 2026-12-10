package com.caverock.androidsvg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import org.junit.Test;
import org.junit.runner.RunWith;
import android.support.test.runner.AndroidJUnit4;
import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class ZeroWidthStrokeTest {
    private Bitmap render(String content) throws SVGParseException {
        Bitmap bitmap = Bitmap.createBitmap(40, 40, Bitmap.Config.ARGB_8888);
        SVG.getFromString("<svg xmlns='http://www.w3.org/2000/svg' width='40' height='40'>" + content + "</svg>")
            .renderToCanvas(new Canvas(bitmap));
        return bitmap;
    }
    private int painted(Bitmap bitmap) {
        int count = 0;
        for (int y=0; y<40; y++) for (int x=0; x<40; x++) if ((bitmap.getPixel(x,y) >>> 24) != 0) count++;
        return count;
    }
    @Test public void zeroWidthPathDoesNotPaint() throws Exception {
        assertEquals(0, painted(render("<path d='M5 5H35V35H5Z' fill='none' stroke='red' stroke-width='0'/>")));
    }
    @Test public void nonScalingZeroWidthDoesNotPaint() throws Exception {
        assertEquals(0, painted(render("<path d='M5 5H35V35H5Z' fill='none' stroke='red' stroke-width='0' vector-effect='non-scaling-stroke'/>")));
    }
    @Test public void positiveStrokeStillPaints() throws Exception {
        assertTrue(painted(render("<rect x='5' y='5' width='30' height='30' fill='none' stroke='red' stroke-width='2'/>")) > 0);
    }
    @Test public void fillSurvivesZeroStroke() throws Exception {
        assertEquals(0xff008000, render("<rect x='5' y='5' width='30' height='30' fill='green' stroke='red' stroke-width='0'/>").getPixel(20,20));
    }
    @Test public void childCanOverrideInheritedZeroWidth() throws Exception {
        assertTrue(painted(render("<g fill='none' stroke='red' stroke-width='0'><rect x='5' y='5' width='30' height='30' stroke-width='2'/></g>")) > 0);
    }
    @Test public void zeroWidthTextDoesNotPaint() throws Exception {
        assertEquals(0, painted(render("<text x='2' y='25' fill='none' stroke='red' stroke-width='0'>Hi</text>")));
    }
}
