package master.flame.danmaku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import l70.AbstractC37394d;
import l70.InterfaceC37405o;
import m70.C37693e;
import master.flame.danmaku.danmaku.model.android.C37714a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: master.flame.danmaku.danmaku.model.android.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37715b {

    /* renamed from: a */
    public a f139057a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.danmaku.model.android.b$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract void m155123a(AbstractC37394d abstractC37394d, boolean z11);

        /* renamed from: b */
        public abstract void m155124b(AbstractC37394d abstractC37394d);
    }

    /* renamed from: b */
    public abstract void mo154832b();

    /* renamed from: d */
    public abstract void mo155120d(AbstractC37394d abstractC37394d, Canvas canvas, float f11, float f12, boolean z11, C37714a.a aVar);

    /* renamed from: e */
    public abstract void mo102398e(AbstractC37394d abstractC37394d, TextPaint textPaint, boolean z11);

    /* renamed from: f */
    public void m155121f(AbstractC37394d abstractC37394d, boolean z11) {
        a aVar = this.f139057a;
        if (aVar != null) {
            aVar.m155123a(abstractC37394d, z11);
        }
    }

    /* renamed from: g */
    public void mo102399g(AbstractC37394d abstractC37394d) {
        a aVar = this.f139057a;
        if (aVar != null) {
            aVar.m155124b(abstractC37394d);
        }
    }

    /* renamed from: h */
    public void m155122h(a aVar) {
        this.f139057a = aVar;
    }

    /* renamed from: c */
    public boolean m155119c(AbstractC37394d abstractC37394d, Canvas canvas, float f11, float f12, Paint paint, TextPaint textPaint) {
        C37693e c37693e;
        InterfaceC37405o<?> interfaceC37405oM153633e = abstractC37394d.m153633e();
        if (interfaceC37405oM153633e != null && (c37693e = (C37693e) interfaceC37405oM153633e.get()) != null) {
            return c37693e.m154818b(canvas, f11, f12, paint);
        }
        return false;
    }

    /* renamed from: a */
    public void mo154831a(AbstractC37394d abstractC37394d) {
    }
}
