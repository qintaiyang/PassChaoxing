package x80;

import android.graphics.Paint;
import android.graphics.Rect;
import w80.C41159e;
import w80.InterfaceC41160f;
import y80.AbstractC41615d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41329b {

    /* renamed from: a */
    public final char[] f150146a;

    /* renamed from: b */
    public final C41159e f150147b;

    /* renamed from: c */
    public final AbstractC41615d f150148c;

    /* renamed from: b */
    public AbstractC41615d m167262b() {
        return this.f150148c;
    }

    public C41329b(String str, C41159e c41159e, C41328a c41328a) {
        this.f150146a = str.toCharArray();
        this.f150147b = c41159e;
        Paint paint = new Paint(1);
        paint.setTypeface(c41159e.m166552k());
        paint.setTextSize(c41159e.m166550h());
        paint.getTextBounds(str, 0, str.length(), new Rect());
        this.f150148c = new AbstractC41615d.a(r4.left, r4.top, r4.width(), r4.height());
    }

    /* renamed from: a */
    public void m167261a(InterfaceC41160f interfaceC41160f, int i11, int i12) {
        boolean z11;
        C41159e c41159eMo166517j = interfaceC41160f.mo166517j();
        C41159e c41159e = this.f150147b;
        if (c41159e != c41159eMo166517j) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            interfaceC41160f.mo166530w(c41159e);
        }
        char[] cArr = this.f150146a;
        interfaceC41160f.mo166518k(cArr, 0, cArr.length, i11, i12);
        if (z11) {
            interfaceC41160f.mo166530w(c41159eMo166517j);
        }
    }
}
