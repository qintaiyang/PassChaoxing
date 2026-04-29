package master.flame.danmaku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import l70.AbstractC37394d;
import master.flame.danmaku.danmaku.model.android.AbstractC37717d.a;
import master.flame.danmaku.danmaku.model.android.C37714a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: master.flame.danmaku.danmaku.model.android.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37717d<VH extends a> extends AbstractC37715b {

    /* renamed from: e */
    public static final int f139059e = -1;

    /* renamed from: f */
    public static final int f139060f = -2;

    /* renamed from: g */
    public static final int f139061g = -3;

    /* renamed from: h */
    public static final int f139062h = -3;

    /* renamed from: d */
    public SparseArray<List<VH>> f139065d = new SparseArray<>();

    /* renamed from: b */
    public final int f139063b = -1;

    /* renamed from: c */
    public final int f139064c = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.danmaku.model.android.d$a */
    public static abstract class a {

        /* renamed from: a */
        public final View f139066a;

        /* renamed from: a */
        public void m155129a(Canvas canvas, C37714a.a aVar) {
            this.f139066a.draw(canvas);
        }

        /* renamed from: b */
        public int m155130b() {
            return this.f139066a.getMeasuredHeight();
        }

        /* renamed from: c */
        public int m155131c() {
            return this.f139066a.getMeasuredWidth();
        }

        /* renamed from: d */
        public void m155132d(int i11, int i12, int i13, int i14) {
            this.f139066a.layout(i11, i12, i13, i14);
        }

        /* renamed from: e */
        public void m155133e(int i11, int i12) {
            this.f139066a.measure(i11, i12);
        }

        public a(View view) {
            if (view != null) {
                this.f139066a = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }
    }

    /* renamed from: i */
    public int m155126i(int i11, AbstractC37394d abstractC37394d) {
        return 0;
    }

    /* renamed from: j */
    public abstract void m155127j(int i11, VH vh2, AbstractC37394d abstractC37394d, C37714a.a aVar, TextPaint textPaint);

    /* renamed from: k */
    public abstract VH m155128k(int i11);

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: d */
    public void mo155120d(AbstractC37394d abstractC37394d, Canvas canvas, float f11, float f12, boolean z11, C37714a.a aVar) {
        VH vh2;
        int iM155126i = m155126i(abstractC37394d.f138014s, abstractC37394d);
        List<VH> list = this.f139065d.get(iM155126i);
        boolean z12 = true;
        if (list != null) {
            vh2 = list.get(z11 ? 1 : 2);
        } else {
            vh2 = null;
        }
        if (vh2 == null) {
            return;
        }
        aVar.m155106j(z11);
        TextPaint textPaintM155108l = aVar.m155108l(abstractC37394d, z11);
        aVar.m155103g(abstractC37394d, textPaintM155108l, false);
        m155127j(iM155126i, vh2, abstractC37394d, aVar, textPaintM155108l);
        vh2.m155133e(View.MeasureSpec.makeMeasureSpec(Math.round(abstractC37394d.f138011p), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(abstractC37394d.f138012q), 1073741824));
        if (z11) {
            z12 = false;
        } else {
            canvas.save();
            canvas.translate(f11, f12);
        }
        if (abstractC37394d.f138006k != 0) {
            Paint paintM155110n = aVar.m155110n(abstractC37394d);
            float f13 = (f12 + abstractC37394d.f138012q) - aVar.f139038h;
            canvas.drawLine(f11, f13, f11 + abstractC37394d.f138011p, f13, paintM155110n);
        }
        if (abstractC37394d.f138008m != 0) {
            canvas.drawRect(f11, f12, f11 + abstractC37394d.f138011p, f12 + abstractC37394d.f138012q, aVar.m155107k(abstractC37394d));
        }
        vh2.m155132d(0, 0, (int) abstractC37394d.f138011p, (int) abstractC37394d.f138012q);
        vh2.m155129a(canvas, aVar);
        if (z12) {
            canvas.restore();
        }
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: e */
    public void mo102398e(AbstractC37394d abstractC37394d, TextPaint textPaint, boolean z11) {
        int iM155126i = m155126i(abstractC37394d.f138014s, abstractC37394d);
        List arrayList = this.f139065d.get(iM155126i);
        if (arrayList == null) {
            arrayList = new ArrayList();
            arrayList.add(m155128k(iM155126i));
            arrayList.add(m155128k(iM155126i));
            arrayList.add(m155128k(iM155126i));
            this.f139065d.put(iM155126i, arrayList);
        }
        a aVar = (a) arrayList.get(0);
        m155127j(iM155126i, aVar, abstractC37394d, null, textPaint);
        aVar.m155133e(View.MeasureSpec.makeMeasureSpec(this.f139063b, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f139064c, Integer.MIN_VALUE));
        aVar.m155132d(0, 0, aVar.m155131c(), aVar.m155130b());
        abstractC37394d.f138011p = aVar.m155131c();
        abstractC37394d.f138012q = aVar.m155130b();
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: g */
    public void mo102399g(AbstractC37394d abstractC37394d) {
        super.mo102399g(abstractC37394d);
        abstractC37394d.f138001f = null;
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: b */
    public void mo154832b() {
    }
}
