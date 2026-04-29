package com.chaoxing.mobile.study.home.mainpage2.widget.nested;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import ao.InterfaceC2783a;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NestedParentRecyclerView extends MainSwipeRecyclerView implements NestedScrollingParent2 {

    /* renamed from: K */
    public InterfaceC2783a f83414K;

    /* renamed from: L */
    public boolean f83415L;

    /* renamed from: M */
    public int f83416M;

    /* renamed from: N */
    public OverScroller f83417N;

    /* renamed from: O */
    public NestedScrollingChildHelper f83418O;

    /* renamed from: P */
    public InterfaceC22585a f83419P;

    /* renamed from: Q */
    public boolean f83420Q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.nested.NestedParentRecyclerView$a */
    public interface InterfaceC22585a {
        /* renamed from: a */
        void m90327a(NestedChildRecyclerView child, int dx2, int dy2);
    }

    public NestedParentRecyclerView(Context context) {
        this(context, null);
    }

    /* renamed from: N */
    public final boolean m90326N(float rawY, NestedChildRecyclerView nestedChildRecyclerView) {
        Object obj;
        if (nestedChildRecyclerView != null && (obj = this.f83414K) != null && (obj instanceof View) && ViewCompat.isAttachedToWindow((View) obj)) {
            nestedChildRecyclerView.getLocationOnScreen(new int[2]);
            if (rawY > r1[1] || this.f83414K.mo2855a() == this.f83416M) {
                return true;
            }
        }
        return false;
    }

    public NestedParentRecyclerView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private float getCurrVelocityY() {
        OverScroller overScroller = this.f83417N;
        if (overScroller != null) {
            return overScroller.getCurrVelocity();
        }
        return 0.0f;
    }

    private void init() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        NestedScrollingChildHelper nestedScrollingChildHelper = new NestedScrollingChildHelper(this);
        this.f83418O = nestedScrollingChildHelper;
        nestedScrollingChildHelper.setNestedScrollingEnabled(true);
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("mViewFlinger");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Field declaredField2 = obj.getClass().getDeclaredField("mScroller");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 instanceof OverScroller) {
                this.f83417N = (OverScroller) obj2;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public NestedChildRecyclerView getCurNestedChildRecyclerView() {
        InterfaceC2783a interfaceC2783a = this.f83414K;
        if (interfaceC2783a != null) {
            return interfaceC2783a.getCurNestedChildRecyclerView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View target, float velocityX, float velocityY, boolean consumed) {
        return this.f83418O.dispatchNestedFling(velocityX, velocityY, consumed);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View target, float velocityX, float velocityY) {
        return this.f83418O.dispatchNestedPreFling(velocityX, velocityY);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    @Override // androidx.core.view.NestedScrollingParent2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNestedPreScroll(@NonNull View target, int dx2, int dy2, @NonNull int[] consumed, int type) {
        int i11;
        int i12;
        int[] iArr;
        int iMo2855a;
        if (!(target instanceof NestedChildRecyclerView) || this.f83414K == null) {
            this.f83418O.dispatchNestedPreScroll(dx2, dy2, consumed, null, type);
            return;
        }
        if (dy2 >= 0) {
            i11 = dx2;
            i12 = dy2;
            iArr = consumed;
            if (this.f83418O.dispatchNestedPreScroll(dx2, dy2, consumed, null, type)) {
                return;
            }
        } else {
            i11 = dx2;
            i12 = dy2;
            iArr = consumed;
        }
        NestedChildRecyclerView nestedChildRecyclerView = (NestedChildRecyclerView) target;
        int iComputeVerticalScrollOffset = nestedChildRecyclerView.computeVerticalScrollOffset();
        if (this.f83414K.mo2855a() > this.f83416M) {
            iMo2855a = (iComputeVerticalScrollOffset <= 0 || i12 >= 0) ? this.f83414K.mo2855a() - i12 < this.f83416M ? this.f83414K.mo2855a() - this.f83416M : i12 : 0;
        } else if (this.f83414K.mo2855a() == this.f83416M) {
            if ((-i12) >= iComputeVerticalScrollOffset) {
                iMo2855a = iComputeVerticalScrollOffset + i12;
            }
        }
        if (iMo2855a != 0) {
            iArr[1] = iMo2855a;
            scrollBy(0, iMo2855a);
        }
        InterfaceC22585a interfaceC22585a = this.f83419P;
        if (interfaceC22585a != null) {
            interfaceC22585a.m90327a(nestedChildRecyclerView, i11, i12);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(@NonNull View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        this.f83418O.dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, new int[2], type);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(@NonNull View child, @NonNull View target, int axes, int type) {
        this.f83418O.startNestedScroll(axes, type);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(@NonNull View child, @NonNull View target, int axes, int type) {
        return (axes & 2) != 0 && (target instanceof NestedChildRecyclerView);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(@NonNull View target, int type) {
        this.f83418O.stopNestedScroll();
    }

    public void setChildContainer(InterfaceC2783a childContainer) {
        this.f83414K = childContainer;
    }

    public void setOnChildScrollListener(InterfaceC22585a onChildScrollListener) {
        this.f83419P = onChildScrollListener;
    }

    public NestedParentRecyclerView(Context context, @Nullable AttributeSet attrs, int defStyle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, attrs, defStyle);
        this.f83416M = 0;
        init();
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e11) {
        if (e11.getAction() == 0) {
            NestedChildRecyclerView curNestedChildRecyclerView = getCurNestedChildRecyclerView();
            this.f83415L = m90326N(e11.getRawY(), curNestedChildRecyclerView);
            stopScroll();
            if (curNestedChildRecyclerView != null) {
                curNestedChildRecyclerView.stopScroll();
            }
        }
        if (this.f83415L) {
            return false;
        }
        return super.onInterceptTouchEvent(e11);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2, androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int state) {
        super.onScrollStateChanged(state);
        if (state != 0) {
            if (state != 1) {
                if (state == 2) {
                    this.f83420Q = true;
                    return;
                }
                return;
            }
            this.f83420Q = false;
            return;
        }
        InterfaceC2783a interfaceC2783a = this.f83414K;
        if (interfaceC2783a != null && interfaceC2783a.getCurNestedChildRecyclerView() != null) {
            float currVelocityY = getCurrVelocityY();
            if (this.f83420Q && currVelocityY > 0.0f && this.f83414K.mo2855a() == 0) {
                this.f83414K.getCurNestedChildRecyclerView().fling(0, (int) currVelocityY);
            }
        }
    }
}
