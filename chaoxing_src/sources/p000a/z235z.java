package p000a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.TypedValue;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class z235z {
    /* renamed from: a */
    public static Drawable m2a(Resources resources, TypedValue typedValue, InputStream inputStream, String str, BitmapFactory.Options options) {
        byte[] bArr = null;
        if (inputStream == null) {
            return null;
        }
        Rect rect = new Rect();
        if (options == null) {
            options = new BitmapFactory.Options();
        }
        Bitmap bitmapM0a = m0a(resources, typedValue, inputStream, rect, options);
        if (bitmapM0a == null) {
            return null;
        }
        byte[] ninePatchChunk = bitmapM0a.getNinePatchChunk();
        if (ninePatchChunk == null || !NinePatch.isNinePatchChunk(ninePatchChunk)) {
            rect = null;
        } else {
            bArr = ninePatchChunk;
        }
        return m1a(resources, bitmapM0a, bArr, rect, str);
    }

    /* renamed from: a */
    public static Bitmap m0a(Resources resources, TypedValue typedValue, InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        if (options == null) {
            options = new BitmapFactory.Options();
        }
        if (options.inDensity == 0 && typedValue != null) {
            int i11 = typedValue.density;
            if (i11 == 0) {
                options.inDensity = 160;
            } else if (i11 != 65535) {
                options.inDensity = i11;
            }
        }
        if (options.inTargetDensity == 0 && resources != null) {
            options.inTargetDensity = resources.getDisplayMetrics().densityDpi;
        }
        return NBSBitmapFactoryInstrumentation.decodeStream(inputStream, rect, options);
    }

    /* renamed from: a */
    private static Drawable m1a(Resources resources, Bitmap bitmap, byte[] bArr, Rect rect, String str) {
        if (bArr != null) {
            return new NinePatchDrawable(resources, bitmap, bArr, rect, str);
        }
        return new BitmapDrawable(resources, bitmap);
    }
}
