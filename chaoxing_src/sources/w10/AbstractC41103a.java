package w10;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w10.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC41103a extends Drawable {

    /* renamed from: a */
    public Paint f149245a;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: a */
    public void m166189a(int i11) {
        this.f149245a.setColor(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f149245a.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f149245a.setColorFilter(colorFilter);
    }

    public AbstractC41103a() {
        Paint paint = new Paint();
        this.f149245a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f149245a.setAntiAlias(true);
        this.f149245a.setColor(-5592406);
    }
}
