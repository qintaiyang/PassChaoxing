package master.flame.danmaku.p765ui.widget;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import m70.C37691c;
import master.flame.danmaku.controller.InterfaceC37709f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: master.flame.danmaku.ui.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37722a {

    /* renamed from: a */
    public final GestureDetector f139147a;

    /* renamed from: b */
    public InterfaceC37709f f139148b;

    /* renamed from: c */
    public RectF f139149c;

    /* renamed from: d */
    public float f139150d;

    /* renamed from: e */
    public float f139151e;

    /* renamed from: f */
    public final GestureDetector.OnGestureListener f139152f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.ui.widget.a$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (C37722a.this.f139148b == null || C37722a.this.f139148b.getOnDanmakuClickListener() == null) {
                return false;
            }
            C37722a c37722a = C37722a.this;
            c37722a.f139150d = c37722a.f139148b.getXOff();
            C37722a c37722a2 = C37722a.this;
            c37722a2.f139151e = c37722a2.f139148b.getYOff();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (C37722a.this.f139148b.getOnDanmakuClickListener() == null) {
                return;
            }
            C37722a c37722a = C37722a.this;
            c37722a.f139150d = c37722a.f139148b.getXOff();
            C37722a c37722a2 = C37722a.this;
            c37722a2.f139151e = c37722a2.f139148b.getYOff();
            InterfaceC37403m interfaceC37403mM155192n = C37722a.this.m155192n(motionEvent.getX(), motionEvent.getY());
            if (interfaceC37403mM155192n == null || interfaceC37403mM155192n.isEmpty()) {
                return;
            }
            C37722a.this.m155190l(interfaceC37403mM155192n, true);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            InterfaceC37403m interfaceC37403mM155192n = C37722a.this.m155192n(motionEvent.getX(), motionEvent.getY());
            boolean zM155190l = false;
            if (interfaceC37403mM155192n != null && !interfaceC37403mM155192n.isEmpty()) {
                zM155190l = C37722a.this.m155190l(interfaceC37403mM155192n, false);
            }
            return !zM155190l ? C37722a.this.m155191m() : zM155190l;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.ui.widget.a$b */
    public class b extends InterfaceC37403m.c<AbstractC37394d> {

        /* renamed from: e */
        public final /* synthetic */ float f139154e;

        /* renamed from: f */
        public final /* synthetic */ float f139155f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC37403m f139156g;

        public b(float f11, float f12, InterfaceC37403m interfaceC37403m) {
            this.f139154e = f11;
            this.f139155f = f12;
            this.f139156g = interfaceC37403m;
        }

        @Override // l70.InterfaceC37403m.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int mo63776a(AbstractC37394d abstractC37394d) {
            if (abstractC37394d == null) {
                return 0;
            }
            C37722a.this.f139149c.set(abstractC37394d.mo153635g(), abstractC37394d.mo153641m(), abstractC37394d.mo153637i(), abstractC37394d.mo153632d());
            if (!C37722a.this.f139149c.intersect(this.f139154e - C37722a.this.f139150d, this.f139155f - C37722a.this.f139151e, this.f139154e + C37722a.this.f139150d, this.f139155f + C37722a.this.f139151e)) {
                return 0;
            }
            this.f139156g.mo153671b(abstractC37394d);
            return 0;
        }
    }

    /* renamed from: j */
    public static synchronized C37722a m155188j(InterfaceC37709f interfaceC37709f) {
        return new C37722a(interfaceC37709f);
    }

    /* renamed from: k */
    public boolean m155189k(MotionEvent motionEvent) {
        return this.f139147a.onTouchEvent(motionEvent);
    }

    /* renamed from: l */
    public final boolean m155190l(InterfaceC37403m interfaceC37403m, boolean z11) {
        InterfaceC37709f.a onDanmakuClickListener = this.f139148b.getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return z11 ? onDanmakuClickListener.mo63946c(interfaceC37403m) : onDanmakuClickListener.mo63945b(interfaceC37403m);
        }
        return false;
    }

    /* renamed from: m */
    public final boolean m155191m() {
        InterfaceC37709f.a onDanmakuClickListener = this.f139148b.getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return onDanmakuClickListener.mo63944a(this.f139148b);
        }
        return false;
    }

    /* renamed from: n */
    public final InterfaceC37403m m155192n(float f11, float f12) {
        C37691c c37691c = new C37691c();
        this.f139149c.setEmpty();
        InterfaceC37403m currentVisibleDanmakus = this.f139148b.getCurrentVisibleDanmakus();
        if (currentVisibleDanmakus != null && !currentVisibleDanmakus.isEmpty()) {
            currentVisibleDanmakus.mo153675f(new b(f11, f12, c37691c));
        }
        return c37691c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C37722a(InterfaceC37709f interfaceC37709f) {
        a aVar = new a();
        this.f139152f = aVar;
        this.f139148b = interfaceC37709f;
        this.f139149c = new RectF();
        this.f139147a = new GestureDetector(((View) interfaceC37709f).getContext(), aVar);
    }
}
