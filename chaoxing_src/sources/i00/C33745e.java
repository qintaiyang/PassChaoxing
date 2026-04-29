package i00;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import c00.InterfaceC3049b;
import d00.C32346c;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i00.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33745e extends C33741a {

    /* renamed from: c */
    public Paint f129102c;

    /* renamed from: a */
    public void m136690a(@NonNull Canvas canvas, @NonNull InterfaceC3049b interfaceC3049b, int i11, int i12, int i13) {
        if (interfaceC3049b instanceof C32346c) {
            C32346c c32346c = (C32346c) interfaceC3049b;
            int iM134890t = this.f129100b.m134890t();
            float fM134883m = this.f129100b.m134883m();
            int iM134889s = this.f129100b.m134889s();
            int iM134887q = this.f129100b.m134887q();
            int iM134888r = this.f129100b.m134888r();
            int iM134876f = this.f129100b.m134876f();
            if (this.f129100b.m134843A()) {
                if (i11 == iM134888r) {
                    iM134890t = c32346c.m131799a();
                    fM134883m = c32346c.m131809e();
                    iM134889s = c32346c.m131811g();
                } else if (i11 == iM134887q) {
                    iM134890t = c32346c.m131800b();
                    fM134883m = c32346c.m131810f();
                    iM134889s = c32346c.m131812h();
                }
            } else if (i11 == iM134887q) {
                iM134890t = c32346c.m131799a();
                fM134883m = c32346c.m131809e();
                iM134889s = c32346c.m131811g();
            } else if (i11 == iM134876f) {
                iM134890t = c32346c.m131800b();
                fM134883m = c32346c.m131810f();
                iM134889s = c32346c.m131812h();
            }
            this.f129102c.setColor(iM134890t);
            this.f129102c.setStrokeWidth(this.f129100b.m134889s());
            float f11 = i12;
            float f12 = i13;
            canvas.drawCircle(f11, f12, this.f129100b.m134883m(), this.f129102c);
            this.f129102c.setStrokeWidth(iM134889s);
            canvas.drawCircle(f11, f12, fM134883m, this.f129102c);
        }
    }

    public C33745e(@NonNull Paint paint, @NonNull C33204a c33204a) {
        super(paint, c33204a);
        Paint paint2 = new Paint();
        this.f129102c = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f129102c.setAntiAlias(true);
    }
}
