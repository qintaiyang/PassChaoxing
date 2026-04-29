package p880qc;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: qc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39273a extends Drawable implements InterfaceC39274b {

    /* renamed from: a */
    public Bitmap f142762a;

    /* renamed from: b */
    public Paint f142763b;

    public C39273a(Bitmap bitmap) {
        this.f142762a = bitmap;
        Paint paint = new Paint();
        this.f142763b = paint;
        paint.setDither(true);
        this.f142763b.setFilterBitmap(true);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: a */
    public void m159842a(boolean z11) {
        this.f142763b.setAntiAlias(z11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawBitmap(this.f142762a, 0.0f, 0.0f, this.f142763b);
    }

    @Override // p880qc.InterfaceC39274b
    public Bitmap getBitmap() {
        return this.f142762a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f142762a.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f142762a.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f142762a.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f142762a.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f142763b.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f142763b.setColorFilter(colorFilter);
    }

    public C39273a(Resources resources, InputStream inputStream) {
        this(NBSBitmapFactoryInstrumentation.decodeStream(inputStream));
    }
}
