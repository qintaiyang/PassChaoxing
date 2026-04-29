package com.chaoxing.videoplayer.danmu;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoDanmakuView extends DanmakuView {

    /* renamed from: A */
    public RectF f95233A;

    /* renamed from: y */
    public float f95234y;

    /* renamed from: z */
    public float f95235z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.danmu.VideoDanmakuView$a */
    public class C24973a extends InterfaceC37403m.c<AbstractC37394d> {

        /* renamed from: e */
        public final /* synthetic */ float f95236e;

        /* renamed from: f */
        public final /* synthetic */ float f95237f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC37403m f95238g;

        public C24973a(final float val$x, final float val$y, final InterfaceC37403m val$hitDanmakus) {
            this.f95236e = val$x;
            this.f95237f = val$y;
            this.f95238g = val$hitDanmakus;
        }

        @Override // l70.InterfaceC37403m.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int mo63776a(AbstractC37394d danmaku) {
            if (danmaku == null) {
                return 0;
            }
            VideoDanmakuView.this.f95233A.set(danmaku.mo153635g(), danmaku.mo153641m(), danmaku.mo153637i(), danmaku.mo153632d());
            if (!VideoDanmakuView.this.f95233A.intersect(this.f95236e - VideoDanmakuView.this.f95234y, this.f95237f - VideoDanmakuView.this.f95235z, this.f95236e + VideoDanmakuView.this.f95234y, this.f95237f + VideoDanmakuView.this.f95235z)) {
                return 0;
            }
            this.f95238g.mo153671b(danmaku);
            return 0;
        }
    }

    public VideoDanmakuView(Context context) {
        super(context);
        this.f95233A = new RectF();
        m102390C();
    }

    /* renamed from: P */
    private InterfaceC37403m m102396P(final float x11, final float y11) {
        C37691c c37691c = new C37691c();
        this.f95233A.setEmpty();
        InterfaceC37403m currentVisibleDanmakus = getCurrentVisibleDanmakus();
        if (currentVisibleDanmakus != null && !currentVisibleDanmakus.isEmpty()) {
            currentVisibleDanmakus.mo153675f(new C24973a(x11, y11, c37691c));
        }
        return c37691c;
    }

    /* renamed from: C */
    private void m102390C() {
        this.f95234y = getXOff();
        this.f95235z = getYOff();
    }

    /* renamed from: N */
    private boolean m102394N(InterfaceC37403m danmakus, boolean isLongClick) {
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
    private boolean m102395O() {
        InterfaceC37709f.a onDanmakuClickListener = getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return onDanmakuClickListener.mo63944a(this);
        }
        return false;
    }

    @Override // master.flame.danmaku.p765ui.widget.DanmakuView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zM102394N;
        if (event.getAction() == 0) {
            InterfaceC37403m interfaceC37403mM102396P = m102396P(event.getX(), event.getY());
            if (interfaceC37403mM102396P != null && !interfaceC37403mM102396P.isEmpty()) {
                zM102394N = m102394N(interfaceC37403mM102396P, false);
            } else {
                zM102394N = false;
            }
            if (!zM102394N) {
                m102395O();
            }
        }
        return false;
    }

    public VideoDanmakuView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f95233A = new RectF();
        m102390C();
    }

    public VideoDanmakuView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f95233A = new RectF();
        m102390C();
    }
}
