package com.chaoxing.mobile.live;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import m70.C37691c;
import master.flame.danmaku.controller.InterfaceC37709f;
import master.flame.danmaku.p765ui.widget.DanmakuView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveDanmakuView extends DanmakuView {

    /* renamed from: A */
    public RectF f58744A;

    /* renamed from: y */
    public float f58745y;

    /* renamed from: z */
    public float f58746z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveDanmakuView$a */
    public class C16462a extends InterfaceC37403m.c<AbstractC37394d> {

        /* renamed from: e */
        public final /* synthetic */ float f58747e;

        /* renamed from: f */
        public final /* synthetic */ float f58748f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC37403m f58749g;

        public C16462a(final float val$x, final float val$y, final InterfaceC37403m val$hitDanmakus) {
            this.f58747e = val$x;
            this.f58748f = val$y;
            this.f58749g = val$hitDanmakus;
        }

        @Override // l70.InterfaceC37403m.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int mo63776a(AbstractC37394d danmaku) {
            if (danmaku == null) {
                return 0;
            }
            LiveDanmakuView.this.f58744A.set(danmaku.mo153635g(), danmaku.mo153641m(), danmaku.mo153637i(), danmaku.mo153632d());
            if (!LiveDanmakuView.this.f58744A.intersect(this.f58747e - LiveDanmakuView.this.f58745y, this.f58748f - LiveDanmakuView.this.f58746z, this.f58747e + LiveDanmakuView.this.f58745y, this.f58748f + LiveDanmakuView.this.f58746z)) {
                return 0;
            }
            this.f58749g.mo153671b(danmaku);
            return 0;
        }
    }

    public LiveDanmakuView(Context context) {
        super(context);
        this.f58744A = new RectF();
        m63769C();
    }

    /* renamed from: P */
    public final InterfaceC37403m m63775P(final float x11, final float y11) {
        C37691c c37691c = new C37691c();
        this.f58744A.setEmpty();
        InterfaceC37403m currentVisibleDanmakus = getCurrentVisibleDanmakus();
        if (currentVisibleDanmakus != null && !currentVisibleDanmakus.isEmpty()) {
            currentVisibleDanmakus.mo153675f(new C16462a(x11, y11, c37691c));
        }
        return c37691c;
    }

    /* renamed from: C */
    private void m63769C() {
        this.f58745y = getXOff();
        this.f58746z = getYOff();
    }

    /* renamed from: N */
    public final boolean m63773N(InterfaceC37403m danmakus, boolean isLongClick) {
        InterfaceC37709f.a onDanmakuClickListener = getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            if (isLongClick) {
                return onDanmakuClickListener.mo63946c(danmakus);
            }
            return onDanmakuClickListener.mo63945b(danmakus);
        }
        return false;
    }

    /* renamed from: O */
    public final boolean m63774O() {
        InterfaceC37709f.a onDanmakuClickListener = getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return onDanmakuClickListener.mo63944a(this);
        }
        return false;
    }

    @Override // master.flame.danmaku.p765ui.widget.DanmakuView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zM63773N;
        if (event.getAction() == 0) {
            InterfaceC37403m interfaceC37403mM63775P = m63775P(event.getX(), event.getY());
            if (interfaceC37403mM63775P != null && !interfaceC37403mM63775P.isEmpty()) {
                zM63773N = m63773N(interfaceC37403mM63775P, false);
            } else {
                zM63773N = false;
            }
            if (!zM63773N) {
                m63774O();
            }
        }
        return false;
    }

    public LiveDanmakuView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f58744A = new RectF();
        m63769C();
    }

    public LiveDanmakuView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f58744A = new RectF();
        m63769C();
    }
}
