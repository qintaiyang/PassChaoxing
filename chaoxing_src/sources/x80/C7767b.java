package x80;

import android.graphics.Paint;
import android.graphics.Rect;
import w80.C7710e;
import w80.InterfaceC7711f;
import y80.AbstractC7838d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7767b {

    /* renamed from: a */
    public final char[] f23898a;

    /* renamed from: b */
    public final C7710e f23899b;

    /* renamed from: c */
    public final AbstractC7838d f23900c;

    /* renamed from: b */
    public AbstractC7838d m25500b() {
        return this.f23900c;
    }

    public C7767b(String str, C7710e c7710e, C7766a c7766a) {
        this.f23898a = str.toCharArray();
        this.f23899b = c7710e;
        Paint paint = new Paint(1);
        paint.setTypeface(c7710e.m25254k());
        paint.setTextSize(c7710e.m25252h());
        paint.getTextBounds(str, 0, str.length(), new Rect());
        this.f23900c = new AbstractC7838d.a(r4.left, r4.top, r4.width(), r4.height());
    }

    /* renamed from: a */
    public void m25499a(InterfaceC7711f interfaceC7711f, int i9, int i10) {
        boolean z9;
        C7710e c7710eMo25219j = interfaceC7711f.mo25219j();
        C7710e c7710e = this.f23899b;
        if (c7710e != c7710eMo25219j) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            interfaceC7711f.mo25232w(c7710e);
        }
        char[] cArr = this.f23898a;
        interfaceC7711f.mo25220k(cArr, 0, cArr.length, i9, i10);
        if (z9) {
            interfaceC7711f.mo25232w(c7710eMo25219j);
        }
    }
}
