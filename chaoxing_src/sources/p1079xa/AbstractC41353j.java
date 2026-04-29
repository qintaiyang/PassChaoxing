package p1079xa;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC41353j {
    /* renamed from: e */
    public static int m167448e(int s11) {
        return (int) Math.pow(2.0d, Math.ceil(Math.log(s11) / Math.log(2.0d)));
    }

    /* renamed from: c */
    public static Bitmap m167446c(View v11, int width, int height, int texWidth, int texHeight) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(texWidth, texHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            v11.measure(width | 1073741824, 1073741824 | height);
            v11.layout(0, 0, width, height);
            v11.draw(canvas);
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Bitmap m167444a(View v11) {
        int measuredWidth = v11.getMeasuredWidth();
        int measuredHeight = v11.getMeasuredHeight();
        return m167446c(v11, measuredWidth, measuredHeight, measuredWidth, measuredHeight);
    }

    /* renamed from: b */
    public static Bitmap m167445b(View v11, int width, int height) {
        return m167446c(v11, width, height, width, height);
    }

    /* renamed from: d */
    public static Bitmap m167447d(View v11) {
        boolean zIsDrawingCacheEnabled = v11.isDrawingCacheEnabled();
        if (!zIsDrawingCacheEnabled) {
            v11.setDrawingCacheEnabled(true);
        }
        try {
            return Bitmap.createBitmap(v11.getDrawingCache());
        } finally {
            if (!zIsDrawingCacheEnabled) {
                v11.setDrawingCacheEnabled(false);
            }
        }
    }
}
