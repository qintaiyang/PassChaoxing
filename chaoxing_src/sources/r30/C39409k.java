package r30;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.eightbitlab.blurview.C25724R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: r30.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C39409k {

    /* renamed from: a */
    public static Paint f143145a;

    /* renamed from: c */
    public static void m160206c(Context context) {
        if (f143145a == null) {
            Bitmap bitmapM160205b = m160205b(context);
            Paint paint = new Paint();
            f143145a = paint;
            paint.setAntiAlias(true);
            f143145a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            Paint paint2 = f143145a;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint2.setShader(new BitmapShader(bitmapM160205b, tileMode, tileMode));
        }
    }

    /* renamed from: a */
    public static void m160204a(Canvas canvas, Context context, int i11, int i12) {
        m160206c(context);
        canvas.drawRect(0.0f, 0.0f, i11, i12, f143145a);
    }

    @NonNull
    /* renamed from: b */
    public static Bitmap m160205b(Context context) {
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C25724R.drawable.blue_noise);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAlpha(38);
        canvas.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }
}
