package com.baidu.mapapi.map;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SwipeDismissTouchListener implements View.OnTouchListener {

    /* renamed from: a */
    private int f13091a;

    /* renamed from: b */
    private int f13092b;

    /* renamed from: c */
    private int f13093c;

    /* renamed from: d */
    private long f13094d;

    /* renamed from: e */
    private View f13095e;

    /* renamed from: f */
    private DismissCallbacks f13096f;

    /* renamed from: g */
    private int f13097g = 1;

    /* renamed from: h */
    private float f13098h;

    /* renamed from: i */
    private float f13099i;

    /* renamed from: j */
    private boolean f13100j;

    /* renamed from: k */
    private int f13101k;

    /* renamed from: l */
    private Object f13102l;

    /* renamed from: m */
    private VelocityTracker f13103m;

    /* renamed from: n */
    private float f13104n;

    /* renamed from: o */
    private boolean f13105o;

    /* renamed from: p */
    private boolean f13106p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DismissCallbacks {
        boolean canDismiss(Object obj);

        void onDismiss(View view, Object obj);

        void onNotify();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.SwipeDismissTouchListener$a */
    public class C4864a extends AnimatorListenerAdapter {
        public C4864a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SwipeDismissTouchListener.this.m14478a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.SwipeDismissTouchListener$b */
    public class C4865b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ViewGroup.LayoutParams f13108a;

        /* renamed from: b */
        final /* synthetic */ int f13109b;

        public C4865b(ViewGroup.LayoutParams layoutParams, int i11) {
            this.f13108a = layoutParams;
            this.f13109b = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SwipeDismissTouchListener.this.f13096f.onDismiss(SwipeDismissTouchListener.this.f13095e, SwipeDismissTouchListener.this.f13102l);
            SwipeDismissTouchListener.this.f13095e.setTranslationX(0.0f);
            this.f13108a.height = this.f13109b;
            SwipeDismissTouchListener.this.f13095e.setLayoutParams(this.f13108a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.SwipeDismissTouchListener$c */
    public class C4866c implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ ViewGroup.LayoutParams f13111a;

        public C4866c(ViewGroup.LayoutParams layoutParams) {
            this.f13111a = layoutParams;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f13111a.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            SwipeDismissTouchListener.this.f13095e.setLayoutParams(this.f13111a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(11)
    /* renamed from: a */
    public void m14478a() {
        ViewGroup.LayoutParams layoutParams = this.f13095e.getLayoutParams();
        int height = this.f13095e.getHeight();
        ValueAnimator duration = ValueAnimator.ofInt(height, 1).setDuration(this.f13094d);
        duration.addListener(new C4865b(layoutParams, height));
        duration.addUpdateListener(new C4866c(layoutParams));
        duration.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x015a A[PHI: r3
  0x015a: PHI (r3v3 boolean) = (r3v2 boolean), (r3v0 boolean) binds: [B:72:0x0158, B:49:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015c A[PHI: r3
  0x015c: PHI (r3v5 boolean) = (r3v2 boolean), (r3v0 boolean) binds: [B:72:0x0158, B:49:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View.OnTouchListener
    @TargetApi(12)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z11;
        motionEvent.offsetLocation(this.f13104n, 0.0f);
        if (this.f13097g < 2) {
            this.f13097g = this.f13095e.getWidth();
        }
        int actionMasked = motionEvent.getActionMasked();
        boolean z12 = true;
        if (actionMasked == 0) {
            this.f13098h = motionEvent.getRawX();
            this.f13099i = motionEvent.getRawY();
            if (this.f13096f.canDismiss(this.f13102l)) {
                this.f13105o = false;
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.f13103m = velocityTrackerObtain;
                velocityTrackerObtain.addMovement(motionEvent);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                VelocityTracker velocityTracker = this.f13103m;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                    float rawX = motionEvent.getRawX() - this.f13098h;
                    float rawY = motionEvent.getRawY() - this.f13099i;
                    if (Math.abs(rawX) > this.f13091a && Math.abs(rawY) < Math.abs(rawX) / 2.0f) {
                        this.f13100j = true;
                        this.f13101k = rawX > 0.0f ? this.f13091a : -this.f13091a;
                        this.f13095e.getParent().requestDisallowInterceptTouchEvent(true);
                        if (!this.f13105o) {
                            this.f13105o = true;
                            this.f13096f.onNotify();
                        }
                        if (Math.abs(rawX) <= this.f13097g / 3) {
                            this.f13106p = false;
                        } else if (!this.f13106p) {
                            this.f13106p = true;
                            this.f13096f.onNotify();
                        }
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                        this.f13095e.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (this.f13100j) {
                        this.f13104n = rawX;
                        this.f13095e.setTranslationX(rawX - this.f13101k);
                        return true;
                    }
                }
            } else if (actionMasked == 3 && this.f13103m != null) {
                this.f13095e.animate().translationX(0.0f).setDuration(this.f13094d).setListener(null);
                this.f13103m.recycle();
                this.f13103m = null;
                this.f13104n = 0.0f;
                this.f13098h = 0.0f;
                this.f13099i = 0.0f;
                this.f13100j = false;
            }
        } else if (this.f13103m != null) {
            float rawX2 = motionEvent.getRawX() - this.f13098h;
            this.f13103m.addMovement(motionEvent);
            this.f13103m.computeCurrentVelocity(1000);
            float xVelocity = this.f13103m.getXVelocity();
            float fAbs = Math.abs(xVelocity);
            float fAbs2 = Math.abs(this.f13103m.getYVelocity());
            if (Math.abs(rawX2) <= this.f13097g / 3 || !this.f13100j) {
                if (this.f13092b > fAbs || fAbs > this.f13093c || fAbs2 >= fAbs || fAbs2 >= fAbs || !this.f13100j) {
                    z11 = false;
                    z12 = false;
                } else {
                    z12 = ((xVelocity > 0.0f ? 1 : (xVelocity == 0.0f ? 0 : -1)) < 0) == ((rawX2 > 0.0f ? 1 : (rawX2 == 0.0f ? 0 : -1)) < 0);
                    z11 = this.f13103m.getXVelocity() > 0.0f;
                }
            } else if (rawX2 > 0.0f) {
            }
            if (z12) {
                this.f13095e.animate().translationX(z11 ? this.f13097g : -this.f13097g).setDuration(this.f13094d).setListener(new C4864a());
            } else if (this.f13100j) {
                this.f13095e.animate().translationX(0.0f).setDuration(this.f13094d).setListener(null);
            }
            this.f13103m.recycle();
            this.f13103m = null;
            this.f13104n = 0.0f;
            this.f13098h = 0.0f;
            this.f13099i = 0.0f;
            this.f13100j = false;
        }
        return false;
    }

    public SwipeDismissTouchListener(View view, Object obj, DismissCallbacks dismissCallbacks) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.f13091a = viewConfiguration.getScaledTouchSlop();
        this.f13092b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f13093c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f13094d = view.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.f13095e = view;
        view.getContext();
        this.f13102l = obj;
        this.f13096f = dismissCallbacks;
    }
}
