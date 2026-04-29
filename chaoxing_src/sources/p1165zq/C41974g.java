package p1165zq;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import p1165zq.C41973f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zq.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41974g {

    /* renamed from: a */
    public final GestureDetector f152523a;

    /* renamed from: b */
    public final C41973f f152524b;

    /* renamed from: c */
    public final a f152525c;

    /* renamed from: d */
    public boolean f152526d = true;

    /* renamed from: e */
    public boolean f152527e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zq.g$a */
    public interface a extends GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, C41973f.b {
        /* renamed from: B7 */
        void mo96566B7(MotionEvent var1);

        /* renamed from: d5 */
        void mo96567d5(MotionEvent var1);

        /* renamed from: s7 */
        void mo170008s7(MotionEvent var1);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zq.g$c */
    public class c implements a {

        /* renamed from: a */
        public a f152528a;

        /* renamed from: b */
        public boolean f152529b = false;

        /* renamed from: c */
        public boolean f152530c = false;

        /* renamed from: d */
        public MotionEvent f152531d;

        @Override // p1165zq.C41973f.b
        /* renamed from: b */
        public boolean mo169998b(C41973f detector) {
            this.f152529b = true;
            if (this.f152530c) {
                this.f152530c = false;
                mo96567d5(this.f152531d);
            }
            return this.f152528a.mo169998b(detector);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            this.f152529b = false;
            this.f152530c = false;
            return this.f152528a.onDown(e11);
        }

        public c(a listener) {
            this.f152528a = listener;
        }

        @Override // p1165zq.C41974g.a
        /* renamed from: B7 */
        public void mo96566B7(MotionEvent e11) {
            this.f152528a.mo96566B7(e11);
        }

        @Override // p1165zq.C41973f.b
        /* renamed from: a */
        public void mo169997a(C41973f detector) {
            this.f152528a.mo169997a(detector);
        }

        @Override // p1165zq.C41973f.b
        /* renamed from: c */
        public boolean mo169999c(C41973f detector) {
            return this.f152528a.mo169999c(detector);
        }

        @Override // p1165zq.C41974g.a
        /* renamed from: d5 */
        public void mo96567d5(MotionEvent e11) {
            this.f152528a.mo96567d5(e11);
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            return this.f152528a.onDoubleTap(e11);
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent e11) {
            return this.f152528a.onDoubleTapEvent(e11);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            return this.f152528a.onFling(e12, e22, velocityX, velocityY);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            this.f152528a.onLongPress(e11);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            if (!C41974g.this.f152526d && this.f152529b) {
                this.f152530c = false;
                return false;
            }
            if (!this.f152530c) {
                this.f152530c = true;
                mo96566B7(e12);
            }
            this.f152531d = MotionEvent.obtain(e22);
            return this.f152528a.onScroll(e12, e22, distanceX, distanceY);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent e11) {
            this.f152528a.onShowPress(e11);
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            return this.f152528a.onSingleTapConfirmed(e11);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            return this.f152528a.onSingleTapUp(e11);
        }

        @Override // p1165zq.C41974g.a
        /* renamed from: s7 */
        public void mo170008s7(MotionEvent e11) {
            this.f152528a.mo170008s7(e11);
            if (this.f152530c) {
                this.f152530c = false;
                this.f152531d = null;
                mo96567d5(e11);
            }
        }
    }

    /* renamed from: b */
    public boolean m170001b() {
        return this.f152523a.isLongpressEnabled();
    }

    /* renamed from: c */
    public boolean m170002c() {
        return this.f152526d;
    }

    /* renamed from: e */
    public void m170004e(boolean isLongpressEnabled) {
        this.f152523a.setIsLongpressEnabled(isLongpressEnabled);
    }

    /* renamed from: f */
    public void m170005f(boolean scrollAfterScaled) {
        this.f152526d = scrollAfterScaled;
    }

    /* renamed from: g */
    public void m170006g(int minSpan) {
        this.f152524b.m169993v(minSpan);
    }

    /* renamed from: h */
    public void m170007h(int spanSLop) {
        this.f152524b.m169995x(spanSLop);
    }

    public C41974g(Context context, a listener) {
        c cVar = new c(listener);
        this.f152525c = cVar;
        GestureDetector gestureDetector = new GestureDetector(context, cVar);
        this.f152523a = gestureDetector;
        gestureDetector.setOnDoubleTapListener(cVar);
        C41973f c41973f = new C41973f(context, cVar);
        this.f152524b = c41973f;
        c41973f.m169994w(false);
    }

    /* renamed from: d */
    public boolean m170003d(MotionEvent event) {
        int actionMasked = event.getActionMasked();
        if (actionMasked == 5) {
            this.f152527e = true;
        } else if (actionMasked == 6 || actionMasked == 1 || actionMasked == 3) {
            this.f152527e = false;
        }
        if (this.f152527e) {
            return true;
        }
        if (event.getAction() == 1 || event.getAction() == 3 || event.getAction() == 4) {
            this.f152525c.mo170008s7(event);
        }
        boolean zM169992u = this.f152524b.m169992u(event);
        if (!this.f152524b.m169989r()) {
            return this.f152523a.onTouchEvent(event) | zM169992u;
        }
        return zM169992u;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zq.g$b */
    public static abstract class b implements a {
        @Override // p1165zq.C41973f.b
        /* renamed from: b */
        public boolean mo169998b(C41973f detector) {
            return false;
        }

        @Override // p1165zq.C41973f.b
        /* renamed from: c */
        public boolean mo169999c(C41973f detector) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent e11) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            return false;
        }

        @Override // p1165zq.C41974g.a
        /* renamed from: B7 */
        public void mo96566B7(MotionEvent e11) {
        }

        @Override // p1165zq.C41973f.b
        /* renamed from: a */
        public void mo169997a(C41973f detector) {
        }

        @Override // p1165zq.C41974g.a
        /* renamed from: d5 */
        public void mo96567d5(MotionEvent e11) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent e11) {
        }

        @Override // p1165zq.C41974g.a
        /* renamed from: s7 */
        public void mo170008s7(MotionEvent e11) {
        }
    }
}
