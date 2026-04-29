package y10;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import w10.AbstractC41103a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y10.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41511a extends AbstractC41103a {

    /* renamed from: b */
    public int f150834b = 0;

    /* renamed from: c */
    public int f150835c = 0;

    /* renamed from: d */
    public final Path f150836d = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (this.f150834b != iWidth || this.f150835c != iHeight) {
            this.f150836d.reset();
            float f11 = (iWidth * 30) / 225;
            float f12 = f11 * 0.70710677f;
            float f13 = f11 / 0.70710677f;
            float f14 = iWidth;
            float f15 = f14 / 2.0f;
            float f16 = iHeight;
            this.f150836d.moveTo(f15, f16);
            float f17 = f16 / 2.0f;
            this.f150836d.lineTo(0.0f, f17);
            float f18 = f17 - f12;
            this.f150836d.lineTo(f12, f18);
            float f19 = f11 / 2.0f;
            float f21 = f15 - f19;
            float f22 = (f16 - f13) - f19;
            this.f150836d.lineTo(f21, f22);
            this.f150836d.lineTo(f21, 0.0f);
            float f23 = f15 + f19;
            this.f150836d.lineTo(f23, 0.0f);
            this.f150836d.lineTo(f23, f22);
            this.f150836d.lineTo(f14 - f12, f18);
            this.f150836d.lineTo(f14, f17);
            this.f150836d.close();
            this.f150834b = iWidth;
            this.f150835c = iHeight;
        }
        canvas.drawPath(this.f150836d, this.f149245a);
    }
}
