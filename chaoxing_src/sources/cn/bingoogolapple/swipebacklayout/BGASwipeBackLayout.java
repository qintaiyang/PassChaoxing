package cn.bingoogolapple.swipebacklayout;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.core.content.ContextCompat;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BGASwipeBackLayout extends ViewGroup {

    /* renamed from: C */
    public static final String f3944C = "SlidingPaneLayout";

    /* renamed from: D */
    public static final int f3945D = 32;

    /* renamed from: E */
    public static final int f3946E = -858993460;

    /* renamed from: F */
    public static final int f3947F = 400;

    /* renamed from: G */
    public static final InterfaceC3210g f3948G = new C3213j();

    /* renamed from: A */
    public boolean f3949A;

    /* renamed from: B */
    public boolean f3950B;

    /* renamed from: a */
    public int f3951a;

    /* renamed from: b */
    public int f3952b;

    /* renamed from: c */
    public Drawable f3953c;

    /* renamed from: d */
    public Drawable f3954d;

    /* renamed from: e */
    public final int f3955e;

    /* renamed from: f */
    public boolean f3956f;

    /* renamed from: g */
    public View f3957g;

    /* renamed from: h */
    public float f3958h;

    /* renamed from: i */
    public float f3959i;

    /* renamed from: j */
    public int f3960j;

    /* renamed from: k */
    public boolean f3961k;

    /* renamed from: l */
    public int f3962l;

    /* renamed from: m */
    public float f3963m;

    /* renamed from: n */
    public float f3964n;

    /* renamed from: o */
    public InterfaceC3208e f3965o;

    /* renamed from: p */
    public final ViewDragHelper f3966p;

    /* renamed from: q */
    public boolean f3967q;

    /* renamed from: r */
    public boolean f3968r;

    /* renamed from: s */
    public final Rect f3969s;

    /* renamed from: t */
    public final ArrayList<RunnableC3205b> f3970t;

    /* renamed from: u */
    public boolean f3971u;

    /* renamed from: v */
    public boolean f3972v;

    /* renamed from: w */
    public C3218d f3973w;

    /* renamed from: x */
    public View f3974x;

    /* renamed from: y */
    public Activity f3975y;

    /* renamed from: z */
    public float f3976z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new C3203a());
        boolean isOpen;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$SavedState$a */
        public static class C3203a implements ParcelableCompatCreatorCallbacks<SavedState> {
            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.isOpen = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.isOpen ? 1 : 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$a */
    public class C3204a extends AccessibilityDelegateCompat {

        /* renamed from: a */
        public final Rect f3977a = new Rect();

        public C3204a() {
        }

        public final void copyNodeInfoNoChildren(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2) {
            Rect rect = this.f3977a;
            accessibilityNodeInfoCompat2.getBoundsInParent(rect);
            accessibilityNodeInfoCompat.setBoundsInParent(rect);
            accessibilityNodeInfoCompat2.getBoundsInScreen(rect);
            accessibilityNodeInfoCompat.setBoundsInScreen(rect);
            accessibilityNodeInfoCompat.setVisibleToUser(accessibilityNodeInfoCompat2.isVisibleToUser());
            accessibilityNodeInfoCompat.setPackageName(accessibilityNodeInfoCompat2.getPackageName());
            accessibilityNodeInfoCompat.setClassName(accessibilityNodeInfoCompat2.getClassName());
            accessibilityNodeInfoCompat.setContentDescription(accessibilityNodeInfoCompat2.getContentDescription());
            accessibilityNodeInfoCompat.setEnabled(accessibilityNodeInfoCompat2.isEnabled());
            accessibilityNodeInfoCompat.setClickable(accessibilityNodeInfoCompat2.isClickable());
            accessibilityNodeInfoCompat.setFocusable(accessibilityNodeInfoCompat2.isFocusable());
            accessibilityNodeInfoCompat.setFocused(accessibilityNodeInfoCompat2.isFocused());
            accessibilityNodeInfoCompat.setAccessibilityFocused(accessibilityNodeInfoCompat2.isAccessibilityFocused());
            accessibilityNodeInfoCompat.setSelected(accessibilityNodeInfoCompat2.isSelected());
            accessibilityNodeInfoCompat.setLongClickable(accessibilityNodeInfoCompat2.isLongClickable());
            accessibilityNodeInfoCompat.addAction(accessibilityNodeInfoCompat2.getActions());
            accessibilityNodeInfoCompat.setMovementGranularities(accessibilityNodeInfoCompat2.getMovementGranularities());
        }

        public boolean filter(View view) {
            return BGASwipeBackLayout.this.m5574p(view);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(BGASwipeBackLayout.class.getName());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain(accessibilityNodeInfoCompat);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompatObtain);
            copyNodeInfoNoChildren(accessibilityNodeInfoCompat, accessibilityNodeInfoCompatObtain);
            accessibilityNodeInfoCompatObtain.recycle();
            accessibilityNodeInfoCompat.setClassName(BGASwipeBackLayout.class.getName());
            accessibilityNodeInfoCompat.setSource(view);
            Object parentForAccessibility = ViewCompat.getParentForAccessibility(view);
            if (parentForAccessibility instanceof View) {
                accessibilityNodeInfoCompat.setParent((View) parentForAccessibility);
            }
            int childCount = BGASwipeBackLayout.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = BGASwipeBackLayout.this.getChildAt(i11);
                if (!filter(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.setImportantForAccessibility(childAt, 1);
                    accessibilityNodeInfoCompat.addChild(childAt);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!filter(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$b */
    public class RunnableC3205b implements Runnable {
        final View mChildView;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC3205b(View view) {
            this.mChildView = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.mChildView.getParent() == this) {
                ViewCompat.setLayerType(this.mChildView, 0, null);
                BGASwipeBackLayout.this.m5573o(this.mChildView);
            }
            BGASwipeBackLayout.this.f3970t.remove(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$c */
    public class C3206c extends ViewDragHelper.Callback {
        public C3206c() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i11, int i12) {
            C3207d c3207d = (C3207d) BGASwipeBackLayout.this.f3957g.getLayoutParams();
            if (BGASwipeBackLayout.this.m5575q()) {
                int width = BGASwipeBackLayout.this.getWidth() - ((BGASwipeBackLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) c3207d).rightMargin) + BGASwipeBackLayout.this.f3957g.getWidth());
                return Math.max(Math.min(i11, width), width - BGASwipeBackLayout.this.f3960j);
            }
            int paddingLeft = BGASwipeBackLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3207d).leftMargin;
            return Math.min(Math.max(i11, paddingLeft), BGASwipeBackLayout.this.f3960j + paddingLeft);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return BGASwipeBackLayout.this.f3960j;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onEdgeDragStarted(int i11, int i12) {
            if (BGASwipeBackLayout.this.m5579u()) {
                BGASwipeBackLayout bGASwipeBackLayout = BGASwipeBackLayout.this;
                bGASwipeBackLayout.f3966p.captureChildView(bGASwipeBackLayout.f3957g, i12);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewCaptured(View view, int i11) {
            if (BGASwipeBackLayout.this.m5579u()) {
                BGASwipeBackLayout.this.f3973w.m5631a();
            }
            BGASwipeBackLayout.this.m5584z();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i11) {
            if (BGASwipeBackLayout.this.f3966p.getViewDragState() != 0) {
                BGASwipeBackLayout.this.f3950B = true;
                return;
            }
            BGASwipeBackLayout bGASwipeBackLayout = BGASwipeBackLayout.this;
            if (bGASwipeBackLayout.f3958h == 0.0f) {
                bGASwipeBackLayout.m5563D(bGASwipeBackLayout.f3957g);
                BGASwipeBackLayout bGASwipeBackLayout2 = BGASwipeBackLayout.this;
                bGASwipeBackLayout2.m5570l(bGASwipeBackLayout2.f3957g);
                BGASwipeBackLayout.this.f3967q = false;
            } else {
                bGASwipeBackLayout.m5571m(bGASwipeBackLayout.f3957g);
                BGASwipeBackLayout.this.f3967q = true;
            }
            BGASwipeBackLayout.this.f3950B = false;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i11, int i12, int i13, int i14) {
            BGASwipeBackLayout.this.m5580v(i11);
            BGASwipeBackLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i11) {
            BGASwipeBackLayout bGASwipeBackLayout = BGASwipeBackLayout.this;
            return !bGASwipeBackLayout.f3961k && !bGASwipeBackLayout.f3972v && BGASwipeBackLayout.this.m5579u() && ((C3207d) view.getLayoutParams()).f3982b;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i11, int i12) {
            return view.getTop();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onViewReleased(View view, float f11, float f12) {
            int paddingLeft;
            C3207d c3207d = (C3207d) view.getLayoutParams();
            if (BGASwipeBackLayout.this.m5575q()) {
                int paddingRight = BGASwipeBackLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) c3207d).rightMargin;
                if (f11 >= 0.0f) {
                    if (f11 == 0.0f) {
                        BGASwipeBackLayout bGASwipeBackLayout = BGASwipeBackLayout.this;
                        if (bGASwipeBackLayout.f3958h > bGASwipeBackLayout.f3976z) {
                        }
                    }
                    paddingLeft = (BGASwipeBackLayout.this.getWidth() - paddingRight) - BGASwipeBackLayout.this.f3957g.getWidth();
                } else {
                    paddingRight += BGASwipeBackLayout.this.f3960j;
                    paddingLeft = (BGASwipeBackLayout.this.getWidth() - paddingRight) - BGASwipeBackLayout.this.f3957g.getWidth();
                }
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) c3207d).leftMargin + BGASwipeBackLayout.this.getPaddingLeft();
                if (f11 <= 0.0f) {
                    if (f11 == 0.0f) {
                        BGASwipeBackLayout bGASwipeBackLayout2 = BGASwipeBackLayout.this;
                        if (bGASwipeBackLayout2.f3958h > bGASwipeBackLayout2.f3976z) {
                        }
                    }
                } else {
                    paddingLeft += BGASwipeBackLayout.this.f3960j;
                }
            }
            BGASwipeBackLayout.this.f3966p.settleCapturedViewAt(paddingLeft, view.getTop());
            BGASwipeBackLayout.this.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$e */
    public interface InterfaceC3208e {
        void onPanelClosed(View view);

        void onPanelOpened(View view);

        void onPanelSlide(View view, float f11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$g */
    public interface InterfaceC3210g {
        /* renamed from: a */
        void mo5587a(BGASwipeBackLayout bGASwipeBackLayout, View view);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$i */
    public static class C3212i extends C3211h {

        /* renamed from: a */
        public Method f3985a;

        /* renamed from: b */
        public Field f3986b;

        public C3212i() throws NoSuchFieldException, SecurityException {
            try {
                this.f3985a = View.class.getDeclaredMethod("getDisplayList", null);
            } catch (NoSuchMethodException e11) {
                Log.e(BGASwipeBackLayout.f3944C, "Couldn't fetch getDisplayList method; dimming won't work right.", e11);
            }
            try {
                Field declaredField = View.class.getDeclaredField("mRecreateDisplayList");
                this.f3986b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e12) {
                Log.e(BGASwipeBackLayout.f3944C, "Couldn't fetch mRecreateDisplayList field; dimming will be slow.", e12);
            }
        }

        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.C3211h, cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC3210g
        /* renamed from: a */
        public void mo5587a(BGASwipeBackLayout bGASwipeBackLayout, View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Field field;
            if (this.f3985a == null || (field = this.f3986b) == null) {
                view.invalidate();
                return;
            }
            try {
                field.setBoolean(view, true);
                this.f3985a.invoke(view, null);
            } catch (Exception e11) {
                Log.e(BGASwipeBackLayout.f3944C, "Error refreshing display list state", e11);
            }
            super.mo5587a(bGASwipeBackLayout, view);
        }
    }

    public BGASwipeBackLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3207d((ViewGroup.MarginLayoutParams) layoutParams) : new C3207d(layoutParams);
    }

    /* renamed from: p */
    public boolean m5574p(View view) {
        if (view == null) {
            return false;
        }
        return this.f3956f && ((C3207d) view.getLayoutParams()).f3983c && this.f3958h > 0.0f;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$d */
    public static class C3207d extends ViewGroup.MarginLayoutParams {

        /* renamed from: e */
        public static final int[] f3980e = {android.R.attr.layout_weight};

        /* renamed from: a */
        public float f3981a;

        /* renamed from: b */
        public boolean f3982b;

        /* renamed from: c */
        public boolean f3983c;

        /* renamed from: d */
        public Paint f3984d;

        public C3207d() {
            super(-1, -1);
            this.f3981a = 0.0f;
        }

        public C3207d(int i11, int i12) {
            super(i11, i12);
            this.f3981a = 0.0f;
        }

        public C3207d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3981a = 0.0f;
        }

        public C3207d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3981a = 0.0f;
        }

        public C3207d(C3207d c3207d) {
            super((ViewGroup.MarginLayoutParams) c3207d);
            this.f3981a = 0.0f;
            this.f3981a = c3207d.f3981a;
        }

        public C3207d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3981a = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3980e);
            this.f3981a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$h */
    public static class C3211h implements InterfaceC3210g {
        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC3210g
        /* renamed from: a */
        public void mo5587a(BGASwipeBackLayout bGASwipeBackLayout, View view) {
            ViewCompat.postInvalidateOnAnimation(bGASwipeBackLayout, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$j */
    public static class C3213j extends C3211h {
        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.C3211h, cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC3210g
        /* renamed from: a */
        public void mo5587a(BGASwipeBackLayout bGASwipeBackLayout, View view) {
            ViewCompat.setLayerPaint(view, ((C3207d) view.getLayoutParams()).f3984d);
        }
    }

    public BGASwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: C */
    public boolean m5562C(float f11, int i11) {
        int paddingLeft;
        if (!this.f3956f) {
            return false;
        }
        boolean zM5575q = m5575q();
        C3207d c3207d = (C3207d) this.f3957g.getLayoutParams();
        if (zM5575q) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) c3207d).rightMargin) + (f11 * this.f3960j)) + this.f3957g.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3207d).leftMargin + (f11 * this.f3960j));
        }
        ViewDragHelper viewDragHelper = this.f3966p;
        View view = this.f3957g;
        if (!viewDragHelper.smoothSlideViewTo(view, paddingLeft, view.getTop())) {
            return false;
        }
        m5584z();
        ViewCompat.postInvalidateOnAnimation(this);
        return true;
    }

    /* renamed from: D */
    public void m5563D(View view) {
        int left;
        int right;
        int top2;
        int bottom;
        View childAt;
        boolean z11;
        View view2 = view;
        boolean zM5575q = m5575q();
        int width = zM5575q ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = zM5575q ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !m5554E(view2)) {
            left = 0;
            right = 0;
            top2 = 0;
            bottom = 0;
        } else {
            left = view2.getLeft();
            right = view2.getRight();
            top2 = view2.getTop();
            bottom = view2.getBottom();
        }
        int childCount = getChildCount();
        int i11 = 0;
        while (i11 < childCount && (childAt = getChildAt(i11)) != view2) {
            if (childAt.getVisibility() == 8) {
                z11 = zM5575q;
            } else {
                z11 = zM5575q;
                childAt.setVisibility((Math.max(zM5575q ? paddingLeft : width, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top2 || Math.min(zM5575q ? width : paddingLeft, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4);
            }
            i11++;
            view2 = view;
            zM5575q = z11;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C3207d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f3966p.continueSettling(true)) {
            if (this.f3956f) {
                ViewCompat.postInvalidateOnAnimation(this);
            } else {
                this.f3966p.abort();
            }
        }
    }

    /* renamed from: f */
    public void m5564f(Activity activity) {
        this.f3975y = activity;
        setSliderFadeColor(0);
        C3218d c3218d = new C3218d(activity);
        this.f3973w = c3218d;
        addView(c3218d, 0, new C3207d(-1, -1));
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View childAt = viewGroup.getChildAt(0);
        this.f3974x = childAt;
        viewGroup.removeView(childAt);
        viewGroup.addView(this);
        addView(this.f3974x, 1, new C3207d(-1, -1));
    }

    /* renamed from: g */
    public boolean m5565g(View view, boolean z11, int i11, int i12, int i13) {
        int i14;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i15 = i12 + scrollX;
                if (i15 >= childAt.getLeft() && i15 < childAt.getRight() && (i14 = i13 + scrollY) >= childAt.getTop() && i14 < childAt.getBottom() && m5565g(childAt, true, i11, i15 - childAt.getLeft(), i14 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (!z11) {
            return false;
        }
        if (!m5575q()) {
            i11 = -i11;
        }
        return ViewCompat.canScrollHorizontally(view, i11);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C3207d();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C3207d(getContext(), attributeSet);
    }

    @ColorInt
    public int getCoveredFadeColor() {
        return this.f3952b;
    }

    public int getParallaxDistance() {
        return this.f3962l;
    }

    @ColorInt
    public int getSliderFadeColor() {
        return this.f3951a;
    }

    @Deprecated
    /* renamed from: h */
    public boolean m5566h() {
        return this.f3956f;
    }

    /* renamed from: i */
    public boolean m5567i() {
        return m5568j(this.f3957g, 0);
    }

    /* renamed from: j */
    public final boolean m5568j(View view, int i11) {
        if (!this.f3968r && !m5562C(0.0f, i11)) {
            return false;
        }
        this.f3967q = false;
        return true;
    }

    /* renamed from: l */
    public void m5570l(View view) {
        this.f3973w.m5634d();
        InterfaceC3208e interfaceC3208e = this.f3965o;
        if (interfaceC3208e != null) {
            interfaceC3208e.onPanelClosed(view);
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: m */
    public void m5571m(View view) {
        InterfaceC3208e interfaceC3208e = this.f3965o;
        if (interfaceC3208e != null) {
            interfaceC3208e.onPanelOpened(view);
        }
        sendAccessibilityEvent(32);
        this.f3973w.m5643m(true);
    }

    /* renamed from: n */
    public void m5572n(View view) {
        this.f3973w.m5641k(1.0f - this.f3958h);
        this.f3973w.m5636f(this.f3958h);
        InterfaceC3208e interfaceC3208e = this.f3965o;
        if (interfaceC3208e != null) {
            interfaceC3208e.onPanelSlide(view, this.f3958h);
        }
    }

    /* renamed from: o */
    public void m5573o(View view) {
        f3948G.mo5587a(this, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        boolean zM5575q = m5575q();
        if (zM5575q) {
            this.f3966p.setEdgeTrackingEnabled(2);
        } else {
            this.f3966p.setEdgeTrackingEnabled(1);
        }
        int i19 = i13 - i11;
        int paddingRight = zM5575q ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = zM5575q ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f3968r) {
            this.f3958h = (this.f3956f && this.f3967q) ? 1.0f : 0.0f;
        }
        int i21 = paddingRight;
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt = getChildAt(i22);
            if (childAt.getVisibility() != 8) {
                C3207d c3207d = (C3207d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (c3207d.f3982b) {
                    int i23 = i19 - paddingLeft;
                    int iMin = (Math.min(paddingRight, i23 - this.f3955e) - i21) - (((ViewGroup.MarginLayoutParams) c3207d).leftMargin + ((ViewGroup.MarginLayoutParams) c3207d).rightMargin);
                    this.f3960j = iMin;
                    int i24 = zM5575q ? ((ViewGroup.MarginLayoutParams) c3207d).rightMargin : ((ViewGroup.MarginLayoutParams) c3207d).leftMargin;
                    c3207d.f3983c = ((i21 + i24) + iMin) + (measuredWidth / 2) > i23;
                    int i25 = (int) (iMin * this.f3958h);
                    i21 += i24 + i25;
                    this.f3958h = i25 / iMin;
                } else if (!this.f3956f || (i15 = this.f3962l) == 0) {
                    i21 = paddingRight;
                } else {
                    i16 = (int) ((1.0f - this.f3958h) * i15);
                    i21 = paddingRight;
                    if (zM5575q) {
                        i17 = i21 - i16;
                        i18 = i17 + measuredWidth;
                    } else {
                        i18 = (i19 - i21) + i16;
                        i17 = i18 - measuredWidth;
                    }
                    childAt.layout(i17, paddingTop, i18, childAt.getMeasuredHeight() + paddingTop);
                    paddingRight += childAt.getWidth();
                }
                i16 = 0;
                if (zM5575q) {
                }
                childAt.layout(i17, paddingTop, i18, childAt.getMeasuredHeight() + paddingTop);
                paddingRight += childAt.getWidth();
            }
        }
        if (this.f3968r) {
            if (this.f3956f) {
                if (this.f3962l != 0) {
                    m5583y(this.f3958h);
                }
                if (((C3207d) this.f3957g.getLayoutParams()).f3983c) {
                    m5569k(this.f3957g, this.f3958h, this.f3951a);
                }
            } else {
                for (int i26 = 0; i26 < childCount; i26++) {
                    m5569k(getChildAt(i26), 0.0f, this.f3951a);
                }
            }
            m5563D(this.f3957g);
        }
        this.f3968r = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0153 A[EDGE_INSN: B:139:0x0153->B:77:0x0153 BREAK  A[LOOP:0: B:40:0x00b6->B:76:0x0148], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i11, int i12) {
        int paddingTop;
        int iMin;
        int paddingLeft;
        int childCount;
        int i13;
        boolean z11;
        int i14;
        int i15;
        int i16;
        int i17;
        int iMakeMeasureSpec;
        int i18;
        int iMakeMeasureSpec2;
        int i19;
        int iMakeMeasureSpec3;
        int i21;
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int iM5648d = C3220f.m5648d(this.f3975y);
        int iM5647c = C3220f.m5647c(this.f3975y);
        if (mode != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                iM5648d = 300;
            }
        } else if (mode2 == 0) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Height must not be UNSPECIFIED");
            }
            if (mode2 == 0) {
                mode2 = Integer.MIN_VALUE;
                iM5647c = 300;
            }
        }
        boolean z12 = false;
        if (mode2 == Integer.MIN_VALUE) {
            paddingTop = (iM5647c - getPaddingTop()) - getPaddingBottom();
        } else {
            if (mode2 == 1073741824) {
                paddingTop = (iM5647c - getPaddingTop()) - getPaddingBottom();
                iMin = paddingTop;
                if (!this.f3949A && C3220f.m5650f(this.f3975y)) {
                    paddingTop -= C3220f.m5646b(this.f3975y);
                }
                if (this.f3949A && !C3220f.m5650f(this.f3975y)) {
                    iM5648d += C3220f.m5646b(this.f3975y);
                }
                paddingLeft = (iM5648d - getPaddingLeft()) - getPaddingRight();
                childCount = getChildCount();
                if (childCount > 2) {
                    Log.e(f3944C, "onMeasure: More than two child views are not supported.");
                }
                this.f3957g = null;
                int i22 = paddingLeft;
                i13 = 0;
                z11 = false;
                float f11 = 0.0f;
                while (true) {
                    i14 = 8;
                    if (i13 < childCount) {
                        break;
                    }
                    View childAt = getChildAt(i13);
                    C3207d c3207d = (C3207d) childAt.getLayoutParams();
                    if (childAt.getVisibility() == 8) {
                        c3207d.f3983c = z12;
                    } else {
                        float f12 = c3207d.f3981a;
                        if (f12 > 0.0f) {
                            f11 += f12;
                            if (((ViewGroup.MarginLayoutParams) c3207d).width == 0) {
                            }
                            i13++;
                            paddingLeft = i21;
                            z12 = false;
                        }
                        int i23 = ((ViewGroup.MarginLayoutParams) c3207d).leftMargin + ((ViewGroup.MarginLayoutParams) c3207d).rightMargin;
                        int i24 = ((ViewGroup.MarginLayoutParams) c3207d).width;
                        if (i24 == -2) {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i23, Integer.MIN_VALUE);
                            i19 = Integer.MIN_VALUE;
                        } else {
                            i19 = Integer.MIN_VALUE;
                            iMakeMeasureSpec3 = i24 == -1 ? View.MeasureSpec.makeMeasureSpec(paddingLeft - i23, 1073741824) : View.MeasureSpec.makeMeasureSpec(i24, 1073741824);
                        }
                        int i25 = ((ViewGroup.MarginLayoutParams) c3207d).height;
                        i21 = paddingLeft;
                        childAt.measure(iMakeMeasureSpec3, i25 == -2 ? View.MeasureSpec.makeMeasureSpec(paddingTop, i19) : i25 == -1 ? View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824) : View.MeasureSpec.makeMeasureSpec(i25, 1073741824));
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        if (mode2 == i19 && measuredHeight > iMin) {
                            iMin = Math.min(measuredHeight, paddingTop);
                        }
                        i22 -= measuredWidth;
                        boolean z13 = i22 < 0;
                        c3207d.f3982b = z13;
                        z11 |= z13;
                        if (z13) {
                            this.f3957g = childAt;
                        }
                        i13++;
                        paddingLeft = i21;
                        z12 = false;
                    }
                    i21 = paddingLeft;
                    i13++;
                    paddingLeft = i21;
                    z12 = false;
                }
                i15 = paddingLeft;
                if (!z11 || f11 > 0.0f) {
                    int i26 = i15 - this.f3955e;
                    i16 = 0;
                    while (i16 < childCount) {
                        View childAt2 = getChildAt(i16);
                        if (childAt2.getVisibility() != i14) {
                            C3207d c3207d2 = (C3207d) childAt2.getLayoutParams();
                            if (childAt2.getVisibility() != i14) {
                                boolean z14 = ((ViewGroup.MarginLayoutParams) c3207d2).width == 0 && c3207d2.f3981a > 0.0f;
                                int measuredWidth2 = z14 ? 0 : childAt2.getMeasuredWidth();
                                if (!z11 || childAt2 == this.f3957g) {
                                    if (c3207d2.f3981a > 0.0f) {
                                        if (((ViewGroup.MarginLayoutParams) c3207d2).width == 0) {
                                            int i27 = ((ViewGroup.MarginLayoutParams) c3207d2).height;
                                            if (i27 == -2) {
                                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                                i17 = 1073741824;
                                            } else if (i27 == -1) {
                                                i17 = 1073741824;
                                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                            } else {
                                                i17 = 1073741824;
                                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i27, 1073741824);
                                            }
                                        } else {
                                            i17 = 1073741824;
                                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                                        }
                                        if (z11) {
                                            int i28 = i15 - (((ViewGroup.MarginLayoutParams) c3207d2).leftMargin + ((ViewGroup.MarginLayoutParams) c3207d2).rightMargin);
                                            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i28, i17);
                                            if (measuredWidth2 != i28) {
                                                childAt2.measure(iMakeMeasureSpec4, iMakeMeasureSpec);
                                            }
                                        } else {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2 + ((int) ((c3207d2.f3981a * Math.max(0, i22)) / f11)), 1073741824), iMakeMeasureSpec);
                                        }
                                    }
                                } else if (((ViewGroup.MarginLayoutParams) c3207d2).width < 0 && (measuredWidth2 > i26 || c3207d2.f3981a > 0.0f)) {
                                    if (z14) {
                                        int i29 = ((ViewGroup.MarginLayoutParams) c3207d2).height;
                                        if (i29 == -2) {
                                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                            i18 = 1073741824;
                                        } else if (i29 == -1) {
                                            i18 = 1073741824;
                                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                        } else {
                                            i18 = 1073741824;
                                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i29, 1073741824);
                                        }
                                    } else {
                                        i18 = 1073741824;
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                                    }
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i26, i18), iMakeMeasureSpec2);
                                }
                            }
                        }
                        i16++;
                        i14 = 8;
                    }
                }
                setMeasuredDimension(iM5648d, iMin + getPaddingTop() + getPaddingBottom());
                this.f3956f = z11;
                if (this.f3966p.getViewDragState() != 0 || z11) {
                }
                this.f3966p.abort();
                return;
            }
            paddingTop = -1;
        }
        iMin = 0;
        if (!this.f3949A) {
            paddingTop -= C3220f.m5646b(this.f3975y);
        }
        if (this.f3949A) {
            iM5648d += C3220f.m5646b(this.f3975y);
        }
        paddingLeft = (iM5648d - getPaddingLeft()) - getPaddingRight();
        childCount = getChildCount();
        if (childCount > 2) {
        }
        this.f3957g = null;
        int i222 = paddingLeft;
        i13 = 0;
        z11 = false;
        float f112 = 0.0f;
        while (true) {
            i14 = 8;
            if (i13 < childCount) {
            }
            i13++;
            paddingLeft = i21;
            z12 = false;
        }
        i15 = paddingLeft;
        if (!z11) {
            int i262 = i15 - this.f3955e;
            i16 = 0;
            while (i16 < childCount) {
            }
        }
        setMeasuredDimension(iM5648d, iMin + getPaddingTop() + getPaddingBottom());
        this.f3956f = z11;
        if (this.f3966p.getViewDragState() != 0) {
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.isOpen) {
            m5581w();
        } else {
            m5567i();
        }
        this.f3967q = savedState.isOpen;
    }

    /* renamed from: r */
    public boolean m5576r() {
        return !this.f3956f || this.f3958h == 1.0f;
    }

    /* renamed from: s */
    public boolean m5577s() {
        return this.f3956f;
    }

    public void setCoveredFadeColor(@ColorInt int i11) {
        this.f3952b = i11;
    }

    public void setIsNavigationBarOverlap(boolean z11) {
        this.f3949A = z11;
    }

    public void setIsNeedShowShadow(boolean z11) {
        this.f3973w.m5638h(z11);
    }

    public void setIsOnlyTrackingLeftEdge(boolean z11) {
        this.f3972v = z11;
    }

    public void setIsShadowAlphaGradient(boolean z11) {
        this.f3973w.m5639i(z11);
    }

    public void setIsWeChatStyle(boolean z11) {
        this.f3973w.m5640j(z11);
    }

    public void setPanelSlideListener(InterfaceC3208e interfaceC3208e) {
        this.f3965o = interfaceC3208e;
    }

    public void setParallaxDistance(int i11) {
        this.f3962l = i11;
        requestLayout();
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.f3953c = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.f3954d = drawable;
    }

    public void setShadowResId(@DrawableRes int i11) {
        this.f3973w.m5642l(i11);
    }

    public void setSliderFadeColor(@ColorInt int i11) {
        this.f3951a = i11;
    }

    public void setSwipeBackEnable(boolean z11) {
        this.f3971u = z11;
    }

    public void setSwipeBackThreshold(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        this.f3976z = f11;
    }

    /* renamed from: t */
    public boolean m5578t() {
        return this.f3950B;
    }

    /* renamed from: u */
    public final boolean m5579u() {
        return this.f3971u && C3217c.m5626a().m5630e();
    }

    /* renamed from: v */
    public void m5580v(int i11) {
        if (this.f3957g == null) {
            this.f3958h = 0.0f;
            return;
        }
        boolean zM5575q = m5575q();
        C3207d c3207d = (C3207d) this.f3957g.getLayoutParams();
        float width = ((zM5575q ? (getWidth() - i11) - this.f3957g.getWidth() : i11) - ((zM5575q ? getPaddingRight() : getPaddingLeft()) + (zM5575q ? ((ViewGroup.MarginLayoutParams) c3207d).rightMargin : ((ViewGroup.MarginLayoutParams) c3207d).leftMargin))) / this.f3960j;
        this.f3958h = width;
        if (this.f3962l != 0) {
            m5583y(width);
        }
        if (c3207d.f3983c) {
            m5569k(this.f3957g, this.f3958h, this.f3951a);
        }
        ViewCompat.setTranslationX(this.f3973w, (-r0.getMeasuredWidth()) + i11);
        m5572n(this.f3957g);
    }

    /* renamed from: w */
    public boolean m5581w() {
        return m5582x(this.f3957g, 0);
    }

    /* renamed from: x */
    public final boolean m5582x(View view, int i11) {
        if (!this.f3968r && !m5562C(1.0f, i11)) {
            return false;
        }
        this.f3967q = true;
        return true;
    }

    public BGASwipeBackLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f3951a = f3946E;
        this.f3968r = true;
        this.f3969s = new Rect();
        this.f3970t = new ArrayList<>();
        this.f3971u = true;
        this.f3972v = true;
        this.f3976z = 0.3f;
        this.f3949A = false;
        float f11 = context.getResources().getDisplayMetrics().density;
        this.f3955e = 0;
        ViewConfiguration.get(context);
        setWillNotDraw(false);
        ViewCompat.setAccessibilityDelegate(this, new C3204a());
        ViewCompat.setImportantForAccessibility(this, 1);
        ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(this, 0.5f, new C3206c());
        this.f3966p = viewDragHelperCreate;
        viewDragHelperCreate.setMinVelocity(f11 * 400.0f);
    }

    /* renamed from: E */
    public static boolean m5554E(View view) {
        if (view.isOpaque()) {
            return true;
        }
        return false;
    }

    @Deprecated
    /* renamed from: A */
    public void m5560A() {
        m5567i();
    }

    @Deprecated
    /* renamed from: B */
    public void m5561B() {
        m5581w();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        View childAt;
        int i11;
        int right;
        super.draw(canvas);
        if (m5575q()) {
            drawable = this.f3954d;
        } else {
            drawable = this.f3953c;
        }
        if (getChildCount() > 1) {
            childAt = getChildAt(1);
        } else {
            childAt = null;
        }
        if (childAt != null && drawable != null) {
            int top2 = childAt.getTop();
            int bottom = childAt.getBottom();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (m5575q()) {
                right = childAt.getRight();
                i11 = intrinsicWidth + right;
            } else {
                int left = childAt.getLeft();
                int i12 = left - intrinsicWidth;
                i11 = left;
                right = i12;
            }
            drawable.setBounds(right, top2, i11, bottom);
            drawable.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j11) {
        C3207d c3207d = (C3207d) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.f3956f && !c3207d.f3982b && this.f3957g != null) {
            canvas.getClipBounds(this.f3969s);
            if (m5575q()) {
                Rect rect = this.f3969s;
                rect.left = Math.max(rect.left, this.f3957g.getRight());
            } else {
                Rect rect2 = this.f3969s;
                rect2.right = Math.min(rect2.right, this.f3957g.getLeft());
            }
            canvas.clipRect(this.f3969s);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j11);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    /* renamed from: k */
    public final void m5569k(View view, float f11, int i11) {
        C3207d c3207d = (C3207d) view.getLayoutParams();
        if (f11 > 0.0f && i11 != 0) {
            int i12 = (((int) ((((-16777216) & i11) >>> 24) * f11)) << 24) | (i11 & 16777215);
            if (c3207d.f3984d == null) {
                c3207d.f3984d = new Paint();
            }
            c3207d.f3984d.setColorFilter(new PorterDuffColorFilter(i12, PorterDuff.Mode.SRC_OVER));
            if (ViewCompat.getLayerType(view) != 2) {
                ViewCompat.setLayerType(view, 2, c3207d.f3984d);
            }
            m5573o(view);
            return;
        }
        if (ViewCompat.getLayerType(view) != 0) {
            Paint paint = c3207d.f3984d;
            if (paint != null) {
                paint.setColorFilter(null);
            }
            RunnableC3205b runnableC3205b = new RunnableC3205b(view);
            this.f3970t.add(runnableC3205b);
            ViewCompat.postOnAnimation(this, runnableC3205b);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3968r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3968r = true;
        int size = this.f3970t.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f3970t.get(i11).run();
        }
        this.f3970t.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z11;
        View childAt;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (!this.f3956f && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f3967q = !this.f3966p.isViewUnder(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!m5579u()) {
            this.f3966p.cancel();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (this.f3956f && (!this.f3961k || actionMasked == 0)) {
            if (actionMasked != 3 && actionMasked != 1) {
                if (actionMasked != 0) {
                    if (actionMasked == 2) {
                        float x11 = motionEvent.getX();
                        float y11 = motionEvent.getY();
                        float fAbs = Math.abs(x11 - this.f3963m);
                        float fAbs2 = Math.abs(y11 - this.f3964n);
                        if (fAbs > this.f3966p.getTouchSlop() && fAbs2 > fAbs) {
                            this.f3966p.cancel();
                            this.f3961k = true;
                            return false;
                        }
                    }
                } else {
                    this.f3961k = false;
                    float x12 = motionEvent.getX();
                    float y12 = motionEvent.getY();
                    this.f3963m = x12;
                    this.f3964n = y12;
                    if (this.f3966p.isViewUnder(this.f3957g, (int) x12, (int) y12) && m5574p(this.f3957g)) {
                        z11 = true;
                    }
                    if (!this.f3966p.shouldInterceptTouchEvent(motionEvent) || z11) {
                        return true;
                    }
                    return false;
                }
                z11 = false;
                if (!this.f3966p.shouldInterceptTouchEvent(motionEvent)) {
                }
                return true;
            }
            this.f3966p.cancel();
            return false;
        }
        this.f3966p.cancel();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        boolean zM5576r;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m5577s()) {
            zM5576r = m5576r();
        } else {
            zM5576r = this.f3967q;
        }
        savedState.isOpen = zM5576r;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 != i13) {
            this.f3968r = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m5579u()) {
            return super.onTouchEvent(motionEvent);
        }
        if (!this.f3956f) {
            return super.onTouchEvent(motionEvent);
        }
        this.f3966p.processTouchEvent(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1 && m5574p(this.f3957g)) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                float f11 = x11 - this.f3963m;
                float f12 = y11 - this.f3964n;
                int touchSlop = this.f3966p.getTouchSlop();
                if ((f11 * f11) + (f12 * f12) < touchSlop * touchSlop && this.f3966p.isViewUnder(this.f3957g, (int) x11, (int) y11)) {
                    m5568j(this.f3957g, 0);
                }
            }
            return true;
        }
        float x12 = motionEvent.getX();
        float y12 = motionEvent.getY();
        this.f3963m = x12;
        this.f3964n = y12;
        return true;
    }

    /* renamed from: q */
    public boolean m5575q() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        boolean z11;
        super.requestChildFocus(view, view2);
        if (!isInTouchMode() && !this.f3956f) {
            if (view == this.f3957g) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f3967q = z11;
        }
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int i11) {
        setShadowDrawable(getResources().getDrawable(i11));
    }

    public void setShadowResourceLeft(int i11) {
        setShadowDrawableLeft(ContextCompat.getDrawable(getContext(), i11));
    }

    public void setShadowResourceRight(int i11) {
        setShadowDrawableRight(ContextCompat.getDrawable(getContext(), i11));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5583y(float f11) {
        boolean z11;
        float f12;
        int i11;
        boolean zM5575q = m5575q();
        C3207d c3207d = (C3207d) this.f3957g.getLayoutParams();
        if (c3207d.f3983c) {
            if (zM5575q) {
                i11 = ((ViewGroup.MarginLayoutParams) c3207d).rightMargin;
            } else {
                i11 = ((ViewGroup.MarginLayoutParams) c3207d).leftMargin;
            }
            if (i11 <= 0) {
                z11 = true;
            }
        } else {
            z11 = false;
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt != this.f3957g) {
                float f13 = 1.0f - this.f3959i;
                int i13 = this.f3962l;
                this.f3959i = f11;
                int i14 = ((int) (f13 * i13)) - ((int) ((1.0f - f11) * i13));
                if (zM5575q) {
                    i14 = -i14;
                }
                childAt.offsetLeftAndRight(i14);
                if (z11) {
                    float f14 = this.f3959i;
                    if (zM5575q) {
                        f12 = f14 - 1.0f;
                    } else {
                        f12 = 1.0f - f14;
                    }
                    m5569k(childAt, f12, this.f3952b);
                }
            }
        }
    }

    /* renamed from: z */
    public void m5584z() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout$f */
    public static class C3209f implements InterfaceC3208e {
        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC3208e
        public void onPanelClosed(View view) {
        }

        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC3208e
        public void onPanelOpened(View view) {
        }

        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC3208e
        public void onPanelSlide(View view, float f11) {
        }
    }
}
