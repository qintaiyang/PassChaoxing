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
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.libraryscreencast.C8175R;
import ie.C33961g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ScreenCastDragView extends LinearLayout {

    /* renamed from: n */
    public static final String f94269n = "DragView";

    /* renamed from: a */
    public ImageView f94270a;

    /* renamed from: b */
    public ImageView f94271b;

    /* renamed from: c */
    public ImageView f94272c;

    /* renamed from: d */
    public ImageView f94273d;

    /* renamed from: e */
    public int f94274e;

    /* renamed from: f */
    public int f94275f;

    /* renamed from: g */
    public int f94276g;

    /* renamed from: h */
    public GestureDetector f94277h;

    /* renamed from: i */
    public int f94278i;

    /* renamed from: j */
    public int f94279j;

    /* renamed from: k */
    public GestureDetector.SimpleOnGestureListener f94280k;

    /* renamed from: l */
    public boolean f94281l;

    /* renamed from: m */
    public InterfaceC24794b f94282m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastDragView$a */
    public class C24793a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f94283a;

        /* renamed from: b */
        public int f94284b;

        /* renamed from: c */
        public int f94285c;

        /* renamed from: d */
        public int f94286d;

        /* renamed from: e */
        public int f94287e;

        /* renamed from: f */
        public int f94288f;

        /* renamed from: g */
        public int f94289g;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            int[] iArr = new int[2];
            ScreenCastDragView.this.getLocationOnScreen(iArr);
            this.f94288f = iArr[0];
            this.f94289g = iArr[1];
            this.f94283a = (int) motionEvent.getRawX();
            this.f94284b = (int) motionEvent.getRawY();
            if (m101378c()) {
                m101381f(1);
            } else if (m101379d()) {
                m101381f(2);
            } else if (m101380e()) {
                m101381f(3);
            } else if (m101377b()) {
                m101381f(4);
            }
            this.f94285c = ScreenCastDragView.this.f94278i;
            this.f94286d = ScreenCastDragView.this.f94279j;
            return true;
        }

        public C24793a() {
        }

        /* renamed from: b */
        public final boolean m101377b() {
            Rect rect = new Rect();
            ScreenCastDragView.this.f94273d.getGlobalVisibleRect(rect);
            return rect.contains(this.f94283a, this.f94284b);
        }

        /* renamed from: c */
        public final boolean m101378c() {
            Rect rect = new Rect();
            ScreenCastDragView.this.f94270a.getGlobalVisibleRect(rect);
            return rect.contains(this.f94283a, this.f94284b);
        }

        /* renamed from: d */
        public final boolean m101379d() {
            Rect rect = new Rect();
            ScreenCastDragView.this.f94271b.getGlobalVisibleRect(rect);
            return rect.contains(this.f94283a, this.f94284b);
        }

        /* renamed from: e */
        public final boolean m101380e() {
            Rect rect = new Rect();
            ScreenCastDragView.this.f94272c.getGlobalVisibleRect(rect);
            return rect.contains(this.f94283a, this.f94284b);
        }

        /* renamed from: f */
        public final void m101381f(int i11) {
            ScreenCastDragView.this.f94270a.setBackgroundResource(i11 == 1 ? C8175R.drawable.study_screencast_laser_painter_press : C8175R.drawable.study_screencast_laser_painter_normal);
            ScreenCastDragView.this.f94271b.setBackgroundResource(i11 == 2 ? C8175R.drawable.study_screencast_spotlight_press : C8175R.drawable.study_screencast_spotlight_normal);
            ScreenCastDragView.this.f94272c.setBackgroundResource(i11 == 3 ? C8175R.drawable.study_screencast_controller_up_press : C8175R.drawable.study_screencast_controller_up_normal);
            ScreenCastDragView.this.f94273d.setBackgroundResource(i11 == 4 ? C8175R.drawable.study_screencast_controller_down_press : C8175R.drawable.study_screencast_controller_down_normal);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            ScreenCastDragView.this.f94281l = true;
            motionEvent.getX();
            motionEvent.getY();
            int iM101376a = m101376a();
            if (ScreenCastDragView.this.f94282m != null) {
                ScreenCastDragView.this.f94282m.mo101360b(iM101376a);
            }
            super.onLongPress(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            ScreenCastDragView.this.f94281l = false;
            if (ScreenCastDragView.this.getContext() instanceof Activity) {
                if (!C8162a.m31302b((Activity) ScreenCastDragView.this.getContext())) {
                    this.f94287e = 0;
                } else if (this.f94287e == 0) {
                    this.f94287e = C8162a.m31303c((Activity) ScreenCastDragView.this.getContext());
                }
            }
            float rawX = motionEvent2.getRawX() - motionEvent.getRawX();
            float rawY = motionEvent2.getRawY() - motionEvent.getRawY();
            ScreenCastDragView.this.f94278i = (int) (this.f94285c + rawX);
            ScreenCastDragView.this.f94279j = (int) (this.f94286d + rawY);
            if (ScreenCastDragView.this.f94278i < 0 && ScreenCastDragView.this.f94278i + ScreenCastDragView.this.getLeft() <= 0) {
                ScreenCastDragView screenCastDragView = ScreenCastDragView.this;
                screenCastDragView.f94278i = -screenCastDragView.getLeft();
            }
            if (ScreenCastDragView.this.f94278i > 0 && (ScreenCastDragView.this.f94275f - ScreenCastDragView.this.getRight()) - ScreenCastDragView.this.f94278i <= 0) {
                ScreenCastDragView screenCastDragView2 = ScreenCastDragView.this;
                screenCastDragView2.f94278i = screenCastDragView2.f94275f - ScreenCastDragView.this.getRight();
            }
            if (ScreenCastDragView.this.f94279j < 0 && ScreenCastDragView.this.f94279j + (ScreenCastDragView.this.getTop() - ScreenCastDragView.this.f94276g) < 0) {
                ScreenCastDragView screenCastDragView3 = ScreenCastDragView.this;
                screenCastDragView3.f94279j = (-screenCastDragView3.getTop()) + ScreenCastDragView.this.f94276g;
            }
            if (ScreenCastDragView.this.f94279j > 0 && (((ScreenCastDragView.this.f94274e - ScreenCastDragView.this.f94276g) - ScreenCastDragView.this.getBottom()) - ScreenCastDragView.this.f94279j) - this.f94287e < 0) {
                Log.d("DragView", "onScroll:   keyBorad" + this.f94287e);
                Log.d("DragView", "onScroll:   screenHeight" + ScreenCastDragView.this.f94274e);
                Log.d("DragView", "onScroll:   statusBarHeight" + ScreenCastDragView.this.f94276g);
                Log.d("DragView", "onScroll:   getBottom" + ScreenCastDragView.this.getBottom());
                Log.d("DragView", "onScroll:   mLastDistanceY" + ScreenCastDragView.this.f94279j);
                ScreenCastDragView screenCastDragView4 = ScreenCastDragView.this;
                screenCastDragView4.f94279j = ((screenCastDragView4.f94274e - ScreenCastDragView.this.f94276g) - ScreenCastDragView.this.getBottom()) - this.f94287e;
            }
            ScreenCastDragView.this.setTranslationX(r0.f94278i);
            Log.d("DragView", "onScroll:   mLastDistanceY" + ScreenCastDragView.this.f94279j);
            ScreenCastDragView screenCastDragView5 = ScreenCastDragView.this;
            screenCastDragView5.setTranslationY((float) (screenCastDragView5.f94279j - C33961g.m137148f(ScreenCastDragView.this.getContext())));
            return super.onScroll(motionEvent, motionEvent2, f11, f12);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            ScreenCastDragView.this.f94281l = false;
            motionEvent.getX();
            motionEvent.getY();
            int iM101376a = m101376a();
            if (ScreenCastDragView.this.f94282m != null) {
                ScreenCastDragView.this.f94282m.mo101359a(iM101376a);
            }
            return super.onSingleTapUp(motionEvent);
        }

        /* renamed from: a */
        public final int m101376a() {
            if (m101378c()) {
                return 1;
            }
            if (m101379d()) {
                return 2;
            }
            if (m101380e()) {
                return 3;
            }
            if (m101377b()) {
                return 4;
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
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastDragView$b */
    public interface InterfaceC24794b {
        /* renamed from: a */
        void mo101359a(int i11);

        /* renamed from: b */
        void mo101360b(int i11);

        void onRelease();
    }

    public ScreenCastDragView(Context context) {
        this(context, null);
    }

    public ScreenCastDragView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InterfaceC24794b getOnTouchListener() {
        return this.f94282m;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f94277h.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f94270a.setBackgroundResource(C8175R.drawable.study_screencast_laser_painter_normal);
            this.f94271b.setBackgroundResource(C8175R.drawable.study_screencast_spotlight_normal);
            this.f94273d.setBackgroundResource(C8175R.drawable.study_screencast_controller_down_normal);
            this.f94272c.setBackgroundResource(C8175R.drawable.study_screencast_controller_up_normal);
            InterfaceC24794b interfaceC24794b = this.f94282m;
            if (interfaceC24794b != null) {
                interfaceC24794b.onRelease();
                Log.d("DragView", "onScroll  release");
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTouchListener(InterfaceC24794b interfaceC24794b) {
        this.f94282m = interfaceC24794b;
    }

    public ScreenCastDragView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f94280k = new C24793a();
        this.f94281l = false;
        m101375n();
    }

    /* renamed from: n */
    public final void m101375n() {
        this.f94275f = C33961g.m137146d(getContext());
        this.f94274e = C33961g.m137144b(getContext());
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            this.f94276g = getResources().getDimensionPixelSize(identifier);
        }
        this.f94277h = new GestureDetector(getContext(), this.f94280k);
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8175R.layout.study_screencast_screen_control_drag_view, (ViewGroup) this, true);
        this.f94270a = (ImageView) viewInflate.findViewById(C8175R.id.iv_screen_laser_painter);
        this.f94271b = (ImageView) viewInflate.findViewById(C8175R.id.iv_screen_spoltlight);
        this.f94272c = (ImageView) viewInflate.findViewById(C8175R.id.iv_screen_up);
        this.f94273d = (ImageView) viewInflate.findViewById(C8175R.id.iv_screen_down);
        setClickable(true);
    }
}
