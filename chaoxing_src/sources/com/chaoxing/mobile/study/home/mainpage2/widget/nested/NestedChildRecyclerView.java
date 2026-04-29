package com.chaoxing.mobile.study.home.mainpage2.widget.nested;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import ao.InterfaceC2783a;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.umeng.analytics.pro.C30777bt;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NestedChildRecyclerView extends MainSwipeRecyclerView {

    /* renamed from: S */
    public static final int f83402S = 0;

    /* renamed from: T */
    public static final int f83403T = 1;

    /* renamed from: U */
    public static final int f83404U = 2;

    /* renamed from: K */
    public NestedParentRecyclerView f83405K;

    /* renamed from: L */
    public int f83406L;

    /* renamed from: M */
    public float f83407M;

    /* renamed from: N */
    public float f83408N;

    /* renamed from: O */
    public int f83409O;

    /* renamed from: P */
    public OverScroller f83410P;

    /* renamed from: Q */
    public boolean f83411Q;

    /* renamed from: R */
    public boolean f83412R;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.nested.NestedChildRecyclerView$a */
    public class C22584a extends RecyclerView.OnFlingListener {
        public C22584a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
        public boolean onFling(int velocityX, int velocityY) {
            NestedChildRecyclerView.this.f83412R = velocityY < 0;
            return false;
        }
    }

    public NestedChildRecyclerView(Context context) {
        this(context, null);
    }

    public NestedChildRecyclerView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private float getCurrVelocityY() {
        OverScroller overScroller = this.f83410P;
        if (overScroller != null) {
            return overScroller.getCurrVelocity();
        }
        return 0.0f;
    }

    public NestedChildRecyclerView(Context context, @Nullable AttributeSet attrs, int defStyle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, attrs, defStyle);
        this.f83409O = 0;
        init();
    }

    private void init() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.f83406L = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setOnFlingListener(new C22584a());
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("mViewFlinger");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Field declaredField2 = obj.getClass().getDeclaredField("mScroller");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 instanceof OverScroller) {
                this.f83410P = (OverScroller) obj2;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O */
    public final void m90324O() {
        InterfaceC2783a interfaceC2783a = null;
        for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof InterfaceC2783a) {
                interfaceC2783a = (InterfaceC2783a) parent;
            } else if (parent instanceof NestedParentRecyclerView) {
                NestedParentRecyclerView nestedParentRecyclerView = (NestedParentRecyclerView) parent;
                this.f83405K = nestedParentRecyclerView;
                nestedParentRecyclerView.setChildContainer(interfaceC2783a);
                return;
            }
        }
    }

    /* renamed from: P */
    public final String m90325P(float dx2, float dy2) {
        if (Math.abs(dx2) > Math.abs(dy2)) {
            if (dx2 > 0.0f) {
                return "r";
            }
            return NotifyType.LIGHTS;
        }
        if (dy2 > 0.0f) {
            return "d";
        }
        return C30777bt.f117964aN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        float rawX = ev2.getRawX();
        float rawY = ev2.getRawY();
        int action = ev2.getAction();
        if (action != 0) {
            if (action == 2) {
                float f11 = rawX - this.f83407M;
                float f12 = rawY - this.f83408N;
                String strM90325P = m90325P(f11, f12);
                if ("d".equals(strM90325P)) {
                    if (canScrollVertically(-1) || f12 < 24.0f) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                } else if (C30777bt.f117964aN.equals(strM90325P)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            }
        } else {
            this.f83407M = rawX;
            this.f83408N = rawY;
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m90324O();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e11) {
        int action = e11.getAction();
        if (action != 0) {
            if (action == 2) {
                float fAbs = Math.abs(e11.getRawX() - this.f83407M);
                float fAbs2 = Math.abs(e11.getRawY() - this.f83408N);
                if (fAbs > fAbs2 && fAbs > this.f83406L) {
                    return true;
                }
                if (fAbs == 0.0f && fAbs2 == 0.0f) {
                    return super.onInterceptTouchEvent(e11);
                }
                if (fAbs2 >= fAbs && fAbs2 > 8.0f) {
                    return true;
                }
            }
        } else {
            this.f83409O = 0;
            this.f83407M = e11.getRawX();
            this.f83408N = e11.getRawY();
            stopScroll();
        }
        return super.onInterceptTouchEvent(e11);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2, androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int state) {
        super.onScrollStateChanged(state);
        if (state != 0) {
            if (state != 1) {
                if (state != 2) {
                    return;
                }
                this.f83411Q = true;
                return;
            } else {
                this.f83411Q = false;
                this.f83412R = false;
                return;
            }
        }
        if (this.f83405K != null) {
            float currVelocityY = getCurrVelocityY();
            if (this.f83411Q && this.f83412R && currVelocityY > 0.0f && !canScrollVertically(-1)) {
                this.f83405K.fling(0, (int) (-currVelocityY));
            }
        }
        this.f83412R = false;
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent e11) {
        int action = e11.getAction();
        if (action != 0) {
            if (action == 2) {
                float fAbs = Math.abs(e11.getRawX() - this.f83407M);
                float fAbs2 = Math.abs(e11.getRawY() - this.f83408N);
                if (fAbs > fAbs2 && fAbs > this.f83406L) {
                    this.f83409O = 2;
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else if (fAbs2 > fAbs && fAbs2 > this.f83406L) {
                    this.f83409O = 1;
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            }
        } else {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(e11);
    }
}
