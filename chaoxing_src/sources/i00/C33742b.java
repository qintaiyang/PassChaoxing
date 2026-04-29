package i00;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.p434rd.animation.type.AnimationType;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i00.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33742b extends C33741a {

    /* renamed from: c */
    public Paint f129101c;

    /* renamed from: a */
    public void m136687a(@NonNull Canvas canvas, int i11, boolean z11, int i12, int i13) {
        Paint paint;
        float fM134883m = this.f129100b.m134883m();
        int iM134889s = this.f129100b.m134889s();
        float fM134885o = this.f129100b.m134885o();
        int iM134886p = this.f129100b.m134886p();
        int iM134890t = this.f129100b.m134890t();
        int iM134887q = this.f129100b.m134887q();
        AnimationType animationTypeM134871b = this.f129100b.m134871b();
        if ((animationTypeM134871b == AnimationType.SCALE && !z11) || (animationTypeM134871b == AnimationType.SCALE_DOWN && z11)) {
            fM134883m *= fM134885o;
        }
        if (i11 != iM134887q) {
            iM134886p = iM134890t;
        }
        if (animationTypeM134871b != AnimationType.FILL || i11 == iM134887q) {
            paint = this.f129099a;
        } else {
            paint = this.f129101c;
            paint.setStrokeWidth(iM134889s);
        }
        paint.setColor(iM134886p);
        canvas.drawCircle(i12, i13, fM134883m, paint);
    }

    public C33742b(@NonNull Paint paint, @NonNull C33204a c33204a) {
        super(paint, c33204a);
        Paint paint2 = new Paint();
        this.f129101c = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f129101c.setAntiAlias(true);
        this.f129101c.setStrokeWidth(c33204a.m134889s());
    }
}
