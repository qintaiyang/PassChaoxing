package m70;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.lang.ref.SoftReference;
import l70.AbstractC37394d;
import master.flame.danmaku.danmaku.model.android.C37716c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m70.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37695g extends C37716c {
    @Override // master.flame.danmaku.danmaku.model.android.C37716c, master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: e */
    public void mo102398e(AbstractC37394d abstractC37394d, TextPaint textPaint, boolean z11) {
        CharSequence charSequence = abstractC37394d.f137998c;
        if (!(charSequence instanceof Spanned) || charSequence == null) {
            super.mo102398e(abstractC37394d, textPaint, z11);
            return;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, (int) Math.ceil(Layout.getDesiredWidth(abstractC37394d.f137998c, textPaint)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        abstractC37394d.f138011p = staticLayout.getWidth();
        abstractC37394d.f138012q = staticLayout.getHeight();
        abstractC37394d.f138000e = new SoftReference(staticLayout);
    }

    @Override // master.flame.danmaku.danmaku.model.android.C37716c
    /* renamed from: j */
    public void mo102401j(AbstractC37394d abstractC37394d, String str, Canvas canvas, float f11, float f12, Paint paint) {
        if (abstractC37394d.f138000e == null) {
            super.mo102401j(abstractC37394d, str, canvas, f11, f12, paint);
        }
    }

    @Override // master.flame.danmaku.danmaku.model.android.C37716c
    /* renamed from: k */
    public void mo154833k(AbstractC37394d abstractC37394d, String str, Canvas canvas, float f11, float f12, TextPaint textPaint, boolean z11) {
        StaticLayout staticLayout;
        Object obj = abstractC37394d.f138000e;
        if (obj == null) {
            super.mo154833k(abstractC37394d, str, canvas, f11, f12, textPaint, z11);
            return;
        }
        StaticLayout staticLayout2 = (StaticLayout) ((SoftReference) obj).get();
        int i11 = abstractC37394d.f137993J;
        boolean z12 = false;
        boolean z13 = (i11 & 1) != 0;
        boolean z14 = (i11 & 2) != 0;
        if (z14 || staticLayout2 == null) {
            if (z14) {
                abstractC37394d.f137993J = i11 & (-3);
            }
            CharSequence charSequence = abstractC37394d.f137998c;
            if (charSequence == null) {
                return;
            }
            if (z13) {
                staticLayout = new StaticLayout(charSequence, textPaint, (int) Math.ceil(Layout.getDesiredWidth(abstractC37394d.f137998c, textPaint)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
                abstractC37394d.f138011p = staticLayout.getWidth();
                abstractC37394d.f138012q = staticLayout.getHeight();
                abstractC37394d.f137993J &= -2;
            } else {
                staticLayout = new StaticLayout(charSequence, textPaint, (int) abstractC37394d.f138011p, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            staticLayout2 = staticLayout;
            abstractC37394d.f138000e = new SoftReference(staticLayout2);
        }
        if (f11 != 0.0f && f12 != 0.0f) {
            canvas.save();
            canvas.translate(f11, f12 + textPaint.ascent());
            z12 = true;
        }
        staticLayout2.draw(canvas);
        if (z12) {
            canvas.restore();
        }
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: a */
    public void mo154831a(AbstractC37394d abstractC37394d) {
        super.mo154831a(abstractC37394d);
        Object obj = abstractC37394d.f138000e;
        if (obj instanceof SoftReference) {
            ((SoftReference) obj).clear();
        }
    }

    @Override // master.flame.danmaku.danmaku.model.android.C37716c, master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: b */
    public void mo154832b() {
        super.mo154832b();
        System.gc();
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: g */
    public void mo102399g(AbstractC37394d abstractC37394d) {
        mo154831a(abstractC37394d);
        super.mo102399g(abstractC37394d);
    }
}
