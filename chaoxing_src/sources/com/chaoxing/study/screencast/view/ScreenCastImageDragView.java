package com.chaoxing.study.screencast.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.libraryscreencast.C8175R;
import ie.C33961g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ScreenCastImageDragView extends LinearLayout {

    /* renamed from: r */
    public static final String f94300r = "DragView";

    /* renamed from: a */
    public ImageView f94301a;

    /* renamed from: b */
    public ImageView f94302b;

    /* renamed from: c */
    public ImageView f94303c;

    /* renamed from: d */
    public ImageView f94304d;

    /* renamed from: e */
    public ImageView f94305e;

    /* renamed from: f */
    public ImageView f94306f;

    /* renamed from: g */
    public int f94307g;

    /* renamed from: h */
    public int f94308h;

    /* renamed from: i */
    public int f94309i;

    /* renamed from: j */
    public GestureDetector f94310j;

    /* renamed from: k */
    public int f94311k;

    /* renamed from: l */
    public int f94312l;

    /* renamed from: m */
    public GestureDetector.SimpleOnGestureListener f94313m;

    /* renamed from: n */
    public boolean f94314n;

    /* renamed from: o */
    public boolean f94315o;

    /* renamed from: p */
    public boolean f94316p;

    /* renamed from: q */
    public InterfaceC24798b f94317q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastImageDragView$a */
    public class C24797a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f94318a;

        /* renamed from: b */
        public int f94319b;

        /* renamed from: c */
        public int f94320c;

        /* renamed from: d */
        public int f94321d;

        /* renamed from: e */
        public int f94322e;

        /* renamed from: f */
        public int f94323f;

        /* renamed from: g */
        public int f94324g;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            int[] iArr = new int[2];
            ScreenCastImageDragView.this.getLocationOnScreen(iArr);
            this.f94323f = iArr[0];
            this.f94324g = iArr[1];
            this.f94318a = (int) motionEvent.getRawX();
            this.f94319b = (int) motionEvent.getRawY();
            if (m101416c()) {
                m101421h(1);
            } else if (m101418e()) {
                m101421h(2);
            } else if (m101419f()) {
                m101421h(3);
            } else if (m101420g()) {
                m101421h(4);
            } else if (m101417d()) {
                m101421h(5);
            } else if (m101415b()) {
                m101421h(6);
            }
            this.f94320c = ScreenCastImageDragView.this.f94311k;
            this.f94321d = ScreenCastImageDragView.this.f94312l;
            return true;
        }

        public C24797a() {
        }

        /* renamed from: b */
        public final boolean m101415b() {
            Rect rect = new Rect();
            ScreenCastImageDragView.this.f94306f.getGlobalVisibleRect(rect);
            return rect.contains(this.f94318a, this.f94319b);
        }

        /* renamed from: c */
        public final boolean m101416c() {
            Rect rect = new Rect();
            ScreenCastImageDragView.this.f94301a.getGlobalVisibleRect(rect);
            return rect.contains(this.f94318a, this.f94319b);
        }

        /* renamed from: d */
        public final boolean m101417d() {
            Rect rect = new Rect();
            ScreenCastImageDragView.this.f94305e.getGlobalVisibleRect(rect);
            return rect.contains(this.f94318a, this.f94319b);
        }

        /* renamed from: e */
        public final boolean m101418e() {
            Rect rect = new Rect();
            ScreenCastImageDragView.this.f94302b.getGlobalVisibleRect(rect);
            return rect.contains(this.f94318a, this.f94319b);
        }

        /* renamed from: f */
        public final boolean m101419f() {
            Rect rect = new Rect();
            ScreenCastImageDragView.this.f94303c.getGlobalVisibleRect(rect);
            return rect.contains(this.f94318a, this.f94319b);
        }

        /* renamed from: g */
        public final boolean m101420g() {
            Rect rect = new Rect();
            ScreenCastImageDragView.this.f94304d.getGlobalVisibleRect(rect);
            return rect.contains(this.f94318a, this.f94319b);
        }

        /* renamed from: h */
        public final void m101421h(int i11) {
            ScreenCastImageDragView.this.f94301a.setBackgroundResource(i11 == 1 ? C8175R.drawable.study_screencast_laser_painter_press : C8175R.drawable.study_screencast_laser_painter_normal);
            if (ScreenCastImageDragView.this.f94315o) {
                ScreenCastImageDragView.this.f94302b.setBackgroundResource(i11 == 2 ? C8175R.drawable.study_screencast_spotlight_press_corner : C8175R.drawable.study_screencast_spotlight_normal_corner);
                ScreenCastImageDragView.this.f94304d.setVisibility(8);
                ScreenCastImageDragView.this.f94303c.setVisibility(8);
                ScreenCastImageDragView.this.f94305e.setVisibility(8);
                return;
            }
            if (ScreenCastImageDragView.this.f94316p) {
                ScreenCastImageDragView.this.f94305e.setBackgroundResource(i11 == 5 ? C8175R.drawable.study_screencast_controller_rotate_press_corner : C8175R.drawable.study_screencast_controller_rotate_normal_corner);
                ScreenCastImageDragView.this.f94304d.setVisibility(0);
                ScreenCastImageDragView.this.f94303c.setVisibility(0);
                ScreenCastImageDragView.this.f94305e.setVisibility(0);
                ScreenCastImageDragView.this.f94306f.setVisibility(8);
                return;
            }
            ScreenCastImageDragView.this.f94302b.setBackgroundResource(i11 == 2 ? C8175R.drawable.study_screencast_spotlight_press : C8175R.drawable.study_screencast_spotlight_normal);
            ScreenCastImageDragView.this.f94303c.setBackgroundResource(i11 == 3 ? C8175R.drawable.study_screencast_controller_zoomlarge_press : C8175R.drawable.study_screencast_controller_zoomlarge_normal);
            ScreenCastImageDragView.this.f94304d.setBackgroundResource(i11 == 4 ? C8175R.drawable.study_screencast_controller_zoomsmall_press : C8175R.drawable.study_screencast_controller_zoomsmall_normal);
            ScreenCastImageDragView.this.f94305e.setBackgroundResource(i11 == 5 ? C8175R.drawable.study_screencast_controller_rotate_press : C8175R.drawable.study_screencast_controller_rotate_normal);
            ScreenCastImageDragView.this.f94306f.setBackgroundResource(i11 == 6 ? C8175R.drawable.study_screencast_controller_compare_press : C8175R.drawable.study_screencast_controller_compare_normal);
            ScreenCastImageDragView.this.f94304d.setVisibility(0);
            ScreenCastImageDragView.this.f94303c.setVisibility(0);
            ScreenCastImageDragView.this.f94305e.setVisibility(0);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            ScreenCastImageDragView.this.f94314n = true;
            motionEvent.getX();
            motionEvent.getY();
            int iM101414a = m101414a();
            if (ScreenCastImageDragView.this.f94317q != null) {
                ScreenCastImageDragView.this.f94317q.mo101393b(iM101414a);
            }
            super.onLongPress(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            ScreenCastImageDragView.this.f94314n = false;
            if (ScreenCastImageDragView.this.getContext() instanceof Activity) {
                if (!C8162a.m31302b((Activity) ScreenCastImageDragView.this.getContext())) {
                    this.f94322e = 0;
                } else if (this.f94322e == 0) {
                    this.f94322e = C8162a.m31303c((Activity) ScreenCastImageDragView.this.getContext());
                }
            }
            float rawX = motionEvent2.getRawX() - motionEvent.getRawX();
            float rawY = motionEvent2.getRawY() - motionEvent.getRawY();
            ScreenCastImageDragView.this.f94311k = (int) (this.f94320c + rawX);
            ScreenCastImageDragView.this.f94312l = (int) (this.f94321d + rawY);
            if (ScreenCastImageDragView.this.f94311k < 0 && ScreenCastImageDragView.this.f94311k + ScreenCastImageDragView.this.getLeft() <= 0) {
                ScreenCastImageDragView screenCastImageDragView = ScreenCastImageDragView.this;
                screenCastImageDragView.f94311k = -screenCastImageDragView.getLeft();
            }
            if (ScreenCastImageDragView.this.f94311k > 0 && (ScreenCastImageDragView.this.f94308h - ScreenCastImageDragView.this.getRight()) - ScreenCastImageDragView.this.f94311k <= 0) {
                ScreenCastImageDragView screenCastImageDragView2 = ScreenCastImageDragView.this;
                screenCastImageDragView2.f94311k = screenCastImageDragView2.f94308h - ScreenCastImageDragView.this.getRight();
            }
            if (ScreenCastImageDragView.this.f94312l < 0 && ScreenCastImageDragView.this.f94312l + (ScreenCastImageDragView.this.getTop() - ScreenCastImageDragView.this.f94309i) < 0) {
                ScreenCastImageDragView screenCastImageDragView3 = ScreenCastImageDragView.this;
                screenCastImageDragView3.f94312l = (-screenCastImageDragView3.getTop()) + ScreenCastImageDragView.this.f94309i;
            }
            if (ScreenCastImageDragView.this.f94312l > 0 && (((ScreenCastImageDragView.this.f94307g - ScreenCastImageDragView.this.f94309i) - ScreenCastImageDragView.this.getBottom()) - ScreenCastImageDragView.this.f94312l) - this.f94322e < 0) {
                Log.d("DragView", "onScroll:   keyBorad" + this.f94322e);
                Log.d("DragView", "onScroll:   screenHeight" + ScreenCastImageDragView.this.f94307g);
                Log.d("DragView", "onScroll:   statusBarHeight" + ScreenCastImageDragView.this.f94309i);
                Log.d("DragView", "onScroll:   getBottom" + ScreenCastImageDragView.this.getBottom());
                Log.d("DragView", "onScroll:   mLastDistanceY" + ScreenCastImageDragView.this.f94312l);
                ScreenCastImageDragView screenCastImageDragView4 = ScreenCastImageDragView.this;
                screenCastImageDragView4.f94312l = ((screenCastImageDragView4.f94307g - ScreenCastImageDragView.this.f94309i) - ScreenCastImageDragView.this.getBottom()) - this.f94322e;
            }
            ScreenCastImageDragView.this.setTranslationX(r0.f94311k);
            Log.d("DragView", "onScroll:   mLastDistanceY" + ScreenCastImageDragView.this.f94312l);
            ScreenCastImageDragView screenCastImageDragView5 = ScreenCastImageDragView.this;
            screenCastImageDragView5.setTranslationY((float) (screenCastImageDragView5.f94312l - C33961g.m137148f(ScreenCastImageDragView.this.getContext())));
            return super.onScroll(motionEvent, motionEvent2, f11, f12);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            ScreenCastImageDragView.this.f94314n = false;
            motionEvent.getX();
            motionEvent.getY();
            int iM101414a = m101414a();
            if (ScreenCastImageDragView.this.f94317q != null) {
                ScreenCastImageDragView.this.f94317q.mo101392a(iM101414a);
            }
            return super.onSingleTapUp(motionEvent);
        }

        /* renamed from: a */
        public final int m101414a() {
            if (m101416c()) {
                return 1;
            }
            if (m101418e()) {
                return 2;
            }
            if (m101419f()) {
                return 3;
            }
            if (m101420g()) {
                return 4;
            }
            if (m101417d()) {
                return 5;
            }
            if (m101415b()) {
                return 6;
            }
            return 0;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
            super.onShowPress(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return super.onSingleTapConfirmed(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastImageDragView$b */
    public interface InterfaceC24798b {
        /* renamed from: a */
        void mo101392a(int i11);

        /* renamed from: b */
        void mo101393b(int i11);

        void onRelease();
    }

    public ScreenCastImageDragView(Context context) {
        this(context, null);
    }

    public ScreenCastImageDragView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InterfaceC24798b getOnTouchListener() {
        return this.f94317q;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f94310j.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f94301a.setBackgroundResource(C8175R.drawable.study_screencast_laser_painter_normal);
            if (this.f94315o) {
                this.f94302b.setBackgroundResource(C8175R.drawable.study_screencast_spotlight_normal_corner);
                this.f94304d.setVisibility(8);
                this.f94303c.setVisibility(8);
                this.f94305e.setVisibility(8);
            } else if (this.f94316p) {
                this.f94305e.setBackgroundResource(C8175R.drawable.study_screencast_controller_rotate_normal_corner);
                this.f94304d.setVisibility(0);
                this.f94303c.setVisibility(0);
                this.f94305e.setVisibility(0);
                this.f94306f.setVisibility(8);
            } else {
                this.f94302b.setBackgroundResource(C8175R.drawable.study_screencast_spotlight_normal);
                this.f94303c.setBackgroundResource(C8175R.drawable.study_screencast_controller_zoomlarge_normal);
                this.f94304d.setBackgroundResource(C8175R.drawable.study_screencast_controller_zoomsmall_normal);
                this.f94305e.setBackgroundResource(C8175R.drawable.study_screencast_controller_rotate_normal);
                this.f94306f.setBackgroundResource(C8175R.drawable.study_screencast_controller_compare_normal);
                this.f94304d.setVisibility(0);
                this.f94303c.setVisibility(0);
                this.f94305e.setVisibility(0);
            }
            InterfaceC24798b interfaceC24798b = this.f94317q;
            if (interfaceC24798b != null) {
                interfaceC24798b.onRelease();
                Log.d("DragView", "onScroll  release");
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: s */
    public void m101412s() {
        this.f94304d.setVisibility(8);
        this.f94303c.setVisibility(8);
        this.f94305e.setVisibility(8);
        this.f94306f.setVisibility(8);
        this.f94302b.setBackgroundResource(C8175R.drawable.study_screencast_spotlight_normal_corner);
    }

    public void setCompare(boolean z11) {
        this.f94315o = z11;
    }

    public void setOnTouchListener(InterfaceC24798b interfaceC24798b) {
        this.f94317q = interfaceC24798b;
    }

    public void setPreview(boolean z11) {
        this.f94316p = z11;
    }

    /* renamed from: t */
    public void m101413t() {
        this.f94306f.setVisibility(8);
        this.f94304d.setVisibility(0);
        this.f94303c.setVisibility(0);
        this.f94305e.setVisibility(0);
        this.f94302b.setBackgroundResource(C8175R.drawable.study_screencast_spotlight_normal);
        this.f94305e.setBackgroundResource(C8175R.drawable.study_screencast_controller_rotate_normal_corner);
    }

    public ScreenCastImageDragView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f94313m = new C24797a();
        this.f94314n = false;
        this.f94315o = false;
        this.f94316p = false;
        m101411r();
    }

    /* renamed from: r */
    public final void m101411r() {
        this.f94308h = C6515e.m23597b(C6515e.m23600e(getContext())).getWidth();
        this.f94307g = C6515e.m23597b(C6515e.m23600e(getContext())).getHeight();
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            this.f94309i = getResources().getDimensionPixelSize(identifier);
        }
        this.f94310j = new GestureDetector(getContext(), this.f94313m);
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8175R.layout.study_screencast_screen_image_control_drag_view, (ViewGroup) this, true);
        this.f94301a = (ImageView) viewInflate.findViewById(C8175R.id.iv_screen_laser_painter);
        this.f94302b = (ImageView) viewInflate.findViewById(C8175R.id.iv_screen_spoltlight);
        this.f94303c = (ImageView) viewInflate.findViewById(C8175R.id.iv_screen_zoom_large);
        this.f94304d = (ImageView) viewInflate.findViewById(C8175R.id.iv_screen_zoom_small);
        this.f94305e = (ImageView) viewInflate.findViewById(C8175R.id.iv_screen_rotate);
        this.f94306f = (ImageView) viewInflate.findViewById(C8175R.id.iv_screen_compare);
        setClickable(true);
    }
}
