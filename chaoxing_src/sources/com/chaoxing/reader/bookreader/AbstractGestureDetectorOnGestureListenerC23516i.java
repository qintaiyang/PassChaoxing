package com.chaoxing.reader.bookreader;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.Scroller;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.reader.view.BookView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractGestureDetectorOnGestureListenerC23516i implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {

    /* renamed from: A */
    public InterfaceC23515h f87469A;

    /* renamed from: C */
    public long f87471C;

    /* renamed from: D */
    public boolean f87472D;

    /* renamed from: E */
    public d f87473E;

    /* renamed from: b */
    public BookView f87475b;

    /* renamed from: c */
    public Context f87476c;

    /* renamed from: d */
    public int f87477d;

    /* renamed from: e */
    public int f87478e;

    /* renamed from: f */
    public float f87479f;

    /* renamed from: j */
    public Scroller f87483j;

    /* renamed from: l */
    public C23509b f87485l;

    /* renamed from: n */
    public boolean f87487n;

    /* renamed from: p */
    public GestureDetector f87489p;

    /* renamed from: x */
    public InterfaceC23517j f87497x;

    /* renamed from: y */
    public C23512e f87498y;

    /* renamed from: z */
    public float f87499z;

    /* renamed from: a */
    public final String f87474a = getClass().getSimpleName();

    /* renamed from: g */
    public C23508a f87480g = null;

    /* renamed from: h */
    public C23508a f87481h = null;

    /* renamed from: i */
    public C23508a f87482i = null;

    /* renamed from: k */
    public boolean f87484k = false;

    /* renamed from: m */
    public int f87486m = 0;

    /* renamed from: o */
    public Handler f87488o = new Handler();

    /* renamed from: q */
    public boolean f87490q = false;

    /* renamed from: r */
    public boolean f87491r = false;

    /* renamed from: s */
    public int f87492s = -7829368;

    /* renamed from: t */
    public int f87493t = -1;

    /* renamed from: u */
    public float f87494u = 30.0f;

    /* renamed from: v */
    public boolean f87495v = false;

    /* renamed from: w */
    public int f87496w = 0;

    /* renamed from: B */
    public boolean f87470B = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.bookreader.i$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Context context = AbstractGestureDetectorOnGestureListenerC23516i.this.f87476c;
            if (context != null && (context instanceof Activity) && ((Activity) context).isFinishing()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            AbstractGestureDetectorOnGestureListenerC23516i abstractGestureDetectorOnGestureListenerC23516i = AbstractGestureDetectorOnGestureListenerC23516i.this;
            if (abstractGestureDetectorOnGestureListenerC23516i.f87480g != null) {
                abstractGestureDetectorOnGestureListenerC23516i.f87475b.postInvalidate();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.bookreader.i$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractGestureDetectorOnGestureListenerC23516i.this.m94785g();
            AbstractGestureDetectorOnGestureListenerC23516i abstractGestureDetectorOnGestureListenerC23516i = AbstractGestureDetectorOnGestureListenerC23516i.this;
            abstractGestureDetectorOnGestureListenerC23516i.f87497x.m94808h(abstractGestureDetectorOnGestureListenerC23516i.f87480g);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.bookreader.i$c */
    public class c implements Runnable {
        C23508a bpi;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(C23508a bpi) {
            this.bpi = bpi;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.bpi.m94587b();
            } catch (OutOfMemoryError e11) {
                e11.printStackTrace();
            }
            AbstractGestureDetectorOnGestureListenerC23516i.this.f87475b.postInvalidate();
            this.bpi = null;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.bookreader.i$d */
    public interface d {
        /* renamed from: a */
        void m94800a(MotionEvent event);
    }

    /* renamed from: f */
    public abstract void mo94764f();

    /* renamed from: g */
    public void m94785g() {
        this.f87484k = false;
        this.f87497x.m94811k();
    }

    /* renamed from: m */
    public abstract void mo94766m(Canvas canvas);

    /* renamed from: o */
    public void mo94791o() {
        this.f87487n = false;
        System.gc();
    }

    /* renamed from: p */
    public void m94792p() {
        mo94776q(true);
    }

    /* renamed from: A */
    public void mo94745A(float alpha) {
        this.f87499z = alpha;
    }

    /* renamed from: B */
    public void mo94777B(int w11, int h11) {
        this.f87477d = w11;
        this.f87478e = h11;
        this.f87479f = (float) Math.hypot(w11, h11);
    }

    /* renamed from: C */
    public void m94778C() {
        if (this.f87484k) {
            return;
        }
        this.f87484k = true;
        this.f87497x.m94811k();
    }

    /* renamed from: D */
    public void m94779D() {
        if (this.f87496w != -1) {
            this.f87497x.m94803c(this.f87476c.getString(C25727R.string.already_first_page));
            this.f87496w = -1;
        }
    }

    /* renamed from: E */
    public void m94780E() {
        if (this.f87496w != 1) {
            this.f87497x.m94803c(this.f87476c.getString(C25727R.string.already_last_page));
            this.f87496w = 1;
        }
    }

    /* renamed from: a */
    public void mo94781a() {
        if (this.f87483j.isFinished()) {
            this.f87470B = false;
            return;
        }
        this.f87483j.abortAnimation();
        mo94764f();
        mo94791o();
        mo94763d();
        this.f87470B = true;
    }

    /* renamed from: c */
    public boolean m94783c() {
        if (this.f87480g == null) {
            return false;
        }
        int i11 = this.f87486m;
        if (i11 == 1 && this.f87482i == null) {
            return false;
        }
        if (i11 == -1 && this.f87481h == null) {
            return false;
        }
        if (i11 == 0) {
            this.f87490q = this.f87485l.m94619D();
            this.f87491r = this.f87485l.m94620E();
        }
        return true;
    }

    /* renamed from: d */
    public void mo94763d() {
        int i11 = this.f87486m;
        if (i11 == 1 || i11 == -1) {
            this.f87485l.m94625J(i11);
            this.f87490q = this.f87485l.m94619D();
            this.f87491r = this.f87485l.m94620E();
            this.f87497x.m94809i(this.f87485l.m94645x());
        }
        this.f87486m = 0;
    }

    /* renamed from: e */
    public void m94784e() {
        if (this.f87483j.computeScrollOffset()) {
            this.f87487n = true;
            mo94764f();
            this.f87475b.postInvalidate();
        } else if (this.f87487n) {
            mo94791o();
            mo94763d();
        }
    }

    /* renamed from: h */
    public boolean mo94765h(MotionEvent event) {
        return this.f87489p.onTouchEvent(event);
    }

    /* renamed from: k */
    public C23508a m94788k(C23508a bpi, boolean createBitmapInThread) {
        if (bpi != null) {
            bpi.f87320a = this.f87471C;
            if (bpi.f87323d == null) {
                if (createBitmapInThread) {
                    new Thread(new c(bpi)).start();
                    return bpi;
                }
                bpi.m94587b();
            }
        }
        return bpi;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e11) {
        InterfaceC23517j interfaceC23517j = this.f87497x;
        if (interfaceC23517j != null) {
            interfaceC23517j.onLongPress(e11);
        }
    }

    public boolean onSingleTapConfirmed(MotionEvent e11) {
        if (!this.f87497x.m94802b().m94702B()) {
            return false;
        }
        if (this.f87470B) {
            this.f87470B = false;
            return true;
        }
        C6335d.m22919d().mo22907e(this.f87474a, "onSingleTapConfirmed");
        return this.f87497x.onSingleTapUp(e11);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        if (this.f87497x.m94802b().m94702B()) {
            return false;
        }
        if (!this.f87470B) {
            return this.f87497x.onSingleTapUp(e11);
        }
        this.f87470B = false;
        return true;
    }

    /* renamed from: s */
    public void mo94767s(int mBgColor) {
        this.f87492s = mBgColor;
    }

    /* renamed from: t */
    public void mo94794t(int mBlankPageColor) {
        this.f87493t = mBlankPageColor;
    }

    /* renamed from: u */
    public void m94795u(C23509b bookPageLoader) {
        this.f87485l = bookPageLoader;
        bookPageLoader.m94636U(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public void mo94768v(BookView mBookView) {
        this.f87475b = mBookView;
        Context context = mBookView.getContext();
        this.f87476c = context;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.f87497x = interfaceC23517j;
        this.f87498y = interfaceC23517j.m94802b();
        this.f87483j = new Scroller(this.f87476c);
        GestureDetector gestureDetector = new GestureDetector(this.f87476c, this);
        this.f87489p = gestureDetector;
        gestureDetector.setOnDoubleTapListener(this);
        this.f87489p.setIsLongpressEnabled(true);
    }

    /* renamed from: w */
    public void m94796w(boolean mCanScale) {
        this.f87495v = mCanScale;
    }

    /* renamed from: x */
    public void m94797x(float mMargin) {
        this.f87494u = mMargin;
    }

    /* renamed from: y */
    public void m94798y(InterfaceC23515h mNoteListener) {
        this.f87469A = mNoteListener;
    }

    /* renamed from: z */
    public void m94799z(d onPageTouchListener) {
        this.f87473E = onPageTouchListener;
    }

    /* renamed from: b */
    public void m94782b(MotionEvent e11) {
        float x11 = e11.getX();
        int i11 = this.f87477d;
        if (x11 < i11 / 3 || x11 > (i11 * 2) / 3) {
            if (x11 < i11 / 3) {
                this.f87486m = -1;
                return;
            }
            if (x11 > (i11 * 2) / 3) {
                this.f87486m = 1;
            } else if (e11.getY() < this.f87478e / 3) {
                this.f87486m = -1;
            } else if (e11.getY() > (this.f87478e * 2) / 3) {
                this.f87486m = 1;
            }
        }
    }

    /* renamed from: i */
    public void m94786i(Canvas canvas) {
        if (!m94783c()) {
            m94778C();
        }
        if (this.f87480g == null) {
            m94792p();
        }
        mo94766m(canvas);
    }

    /* renamed from: j */
    public void m94787j(boolean changed, int l11, int t11, int r11, int b11) {
        if (!m94783c()) {
            m94778C();
        }
        if (this.f87480g == null) {
            m94792p();
        }
    }

    /* renamed from: l */
    public void m94789l(boolean redraw) {
        C6335d.m22919d().mo22905d("PageMode", "loadFinish-mPageDirection:" + this.f87486m + ",isLoading:" + this.f87484k);
        if (!this.f87484k && !redraw) {
            return;
        }
        mo94776q(false);
        this.f87488o.post(new a());
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e11) {
        C6335d.m22919d().mo22907e(this.f87474a, "onDoubleTap");
        return this.f87497x.m94806f(e11);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e11) {
        C6335d.m22919d().mo22907e(this.f87474a, "onDoubleTapEvent");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent event) {
        mo94781a();
        this.f87490q = this.f87485l.m94619D();
        this.f87491r = this.f87485l.m94620E();
        this.f87496w = 0;
        d dVar = this.f87473E;
        if (dVar != null) {
            dVar.m94800a(event);
            return true;
        }
        return true;
    }

    /* renamed from: q */
    public void mo94776q(boolean isRunInMainThread) {
        this.f87471C = System.currentTimeMillis();
        this.f87480g = this.f87485l.m94644w();
        this.f87481h = this.f87485l.m94616A();
        this.f87482i = this.f87485l.m94646y();
        if (this.f87480g != null) {
            this.f87488o.post(new b());
        } else {
            this.f87485l.m94626K(true);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e11) {
    }

    /* renamed from: n */
    public void mo94790n() {
    }

    /* renamed from: r */
    public void mo94793r() {
    }
}
