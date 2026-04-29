package com.chaoxing.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Adapter;
import android.widget.AdapterView;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AbsAdapterView<T extends Adapter> extends AdapterView<T> {

    /* renamed from: m */
    public static final int f21032m = 185;

    /* renamed from: n */
    public static final int f21033n = 45;

    /* renamed from: o */
    public static final int f21034o = 0;

    /* renamed from: p */
    public static final int f21035p = 1;

    /* renamed from: q */
    public static final int f21036q = 2;

    /* renamed from: r */
    public static final int f21037r = 4;

    /* renamed from: s */
    public static final int f21038s = 8;

    /* renamed from: a */
    public T f21039a;

    /* renamed from: b */
    public DataSetObserver f21040b;

    /* renamed from: c */
    public int f21041c;

    /* renamed from: d */
    public int f21042d;

    /* renamed from: e */
    public int f21043e;

    /* renamed from: f */
    public int f21044f;

    /* renamed from: g */
    public int f21045g;

    /* renamed from: h */
    public int f21046h;

    /* renamed from: i */
    public Interpolator f21047i;

    /* renamed from: j */
    public int f21048j;

    /* renamed from: k */
    public int f21049k;

    /* renamed from: l */
    public int f21050l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Direct {
        UP,
        DOWN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.AbsAdapterView$a */
    public class C6785a extends AnimationAnimationListenerC6819a {

        /* renamed from: a */
        public final /* synthetic */ AtomicInteger f21052a;

        /* renamed from: b */
        public final /* synthetic */ View f21053b;

        /* renamed from: c */
        public final /* synthetic */ int f21054c;

        /* renamed from: d */
        public final /* synthetic */ int f21055d;

        /* renamed from: e */
        public final /* synthetic */ int f21056e;

        /* renamed from: f */
        public final /* synthetic */ int f21057f;

        public C6785a(final AtomicInteger val$_c, final View val$_v, final int val$_l, final int val$_t, final int val$_r, final int val$_b) {
            this.f21052a = val$_c;
            this.f21053b = val$_v;
            this.f21054c = val$_l;
            this.f21055d = val$_t;
            this.f21056e = val$_r;
            this.f21057f = val$_b;
        }

        @Override // com.chaoxing.core.widget.AnimationAnimationListenerC6819a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f21052a.addAndGet(-1);
            this.f21053b.clearAnimation();
            this.f21053b.layout(this.f21054c, this.f21055d, this.f21056e, this.f21057f);
            AbsAdapterView.this.m24781b(this.f21052a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.AbsAdapterView$b */
    public class C6786b {

        /* renamed from: a */
        public View f21059a;

        /* renamed from: b */
        public Animation f21060b;

        public C6786b() {
        }

        /* renamed from: a */
        public void m24787a() {
            this.f21059a.startAnimation(this.f21060b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.AbsAdapterView$c */
    public class C6787c extends DataSetObserver {
        public C6787c() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbsAdapterView absAdapterView = AbsAdapterView.this;
            if ((absAdapterView.f21048j & 8) != 0) {
                absAdapterView.requestLayout();
                AbsAdapterView.this.invalidate();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbsAdapterView.this.f21048j |= 8;
        }
    }

    public AbsAdapterView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.AbsAdapterView, defStyle, 0);
        this.f21041c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.AbsAdapterView_horizontalSpacing, 0);
        this.f21043e = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.AbsAdapterView_columnWidth, 0);
        this.f21044f = typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.AbsAdapterView_numColumns, 0);
        if (this.f21043e == 0) {
            this.f21048j |= 1;
        }
        m24786g(context, typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.AbsAdapterView_translateAnimationInterpolator, R.anim.linear_interpolator));
        this.f21049k = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.AbsAdapterView_android_minWidth, 0);
        this.f21050l = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.AbsAdapterView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup
    public void addView(View child, int index) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams == null && (layoutParams = generateDefaultLayoutParams()) == null) {
            throw new IllegalArgumentException("generateDefaultLayoutParams() cannot return null");
        }
        addView(child, index, layoutParams);
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.ViewManager
    public void removeView(View child) {
        m24785f(new View[]{child});
    }

    /* renamed from: a */
    public final Animation m24780a(AtomicInteger c11, int offsetIndex, long start, View v11, int l11, int t11, int r11, int b11, int offsetx, int offsety) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, offsetx, 0.0f, offsety);
        translateAnimation.setStartTime(start);
        translateAnimation.setStartOffset(offsetIndex * 45);
        translateAnimation.setDuration(185L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setInterpolator(this.f21047i);
        translateAnimation.setAnimationListener(new C6785a(c11, v11, l11, t11, r11, b11));
        return translateAnimation;
    }

    /* renamed from: c */
    public void m24782c(int availableWidthSpace) {
        if ((this.f21048j & 1) != 0) {
            this.f21043e = availableWidthSpace;
        }
        if (this.f21044f == 0) {
            int i11 = this.f21041c;
            this.f21044f = (availableWidthSpace + i11) / (this.f21043e + i11);
        } else {
            this.f21043e = (availableWidthSpace - this.f21041c) / 2;
        }
        int i12 = this.f21044f;
        if (i12 < 1) {
            throw new IllegalArgumentException("ColumnWidth is too large.");
        }
        this.f21042d = ((availableWidthSpace - (this.f21043e * i12)) - ((i12 - 1) * this.f21041c)) / i12;
    }

    /* renamed from: f */
    public void m24785f(View[] views) {
        AtomicInteger atomicInteger;
        View view;
        Rect rect;
        int i11;
        int i12;
        View view2;
        int i13;
        int i14;
        Rect rect2;
        int i15;
        int i16;
        Rect rect3;
        AbsAdapterView<T> absAdapterView = this;
        int childCount = absAdapterView.getChildCount();
        Direct direct = Direct.UP;
        View childAt = absAdapterView.getChildAt(0);
        Rect rect4 = new Rect();
        Direct direct2 = (childAt.getLocalVisibleRect(rect4) || !absAdapterView.getChildAt(childCount + (-1)).getLocalVisibleRect(rect4)) ? direct : Direct.DOWN;
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        absAdapterView.f21048j |= 2;
        ArrayList arrayList = new ArrayList();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        int numChildrenToAnim = absAdapterView.getNumChildrenToAnim();
        if (direct2 == direct) {
            View view3 = views[0];
            Rect rect5 = new Rect();
            Rect rect6 = new Rect();
            view3.getHitRect(rect5);
            int positionForView = absAdapterView.getPositionForView(view3);
            if (positionForView != -1) {
                int i17 = positionForView;
                int i18 = 0;
                while (i17 < childCount) {
                    AtomicInteger atomicInteger3 = atomicInteger2;
                    View childAt2 = absAdapterView.getChildAt(i17);
                    if (view3 != childAt2) {
                        childAt2.getHitRect(rect6);
                        C6786b c6786b = absAdapterView.new C6786b();
                        int size = arrayList.size();
                        int i19 = numChildrenToAnim;
                        int i21 = rect5.left;
                        i14 = i17;
                        int i22 = rect5.top;
                        i15 = positionForView;
                        view2 = view3;
                        atomicInteger = atomicInteger3;
                        int i23 = childCount;
                        rect3 = rect5;
                        i16 = i23;
                        rect2 = rect6;
                        i13 = i19;
                        absAdapterView = this;
                        c6786b.f21060b = absAdapterView.m24780a(atomicInteger, size, jCurrentThreadTimeMillis, childAt2, i21, i22, rect5.right, rect5.bottom, i21 - rect6.left, i22 - rect6.top);
                        c6786b.f21059a = childAt2;
                        arrayList.add(c6786b);
                        if (arrayList.size() >= i13) {
                            break;
                        } else {
                            absAdapterView.getChildAt(arrayList.size() + i15).getHitRect(rect3);
                        }
                    } else {
                        view2 = view3;
                        i13 = numChildrenToAnim;
                        i14 = i17;
                        rect2 = rect6;
                        i15 = positionForView;
                        atomicInteger = atomicInteger3;
                        i16 = childCount;
                        rect3 = rect5;
                        int i24 = i18 + 1;
                        if (i24 >= views.length) {
                            i18 = i24;
                        } else {
                            i18 = i24;
                            view2 = views[i24];
                        }
                    }
                    i17 = i14 + 1;
                    atomicInteger2 = atomicInteger;
                    rect5 = rect3;
                    numChildrenToAnim = i13;
                    childCount = i16;
                    rect6 = rect2;
                    positionForView = i15;
                    view3 = view2;
                }
                atomicInteger = atomicInteger2;
            } else {
                atomicInteger = atomicInteger2;
            }
        } else {
            atomicInteger = atomicInteger2;
            if (direct2 == Direct.DOWN) {
                int length = views.length - 1;
                View view4 = views[length];
                Rect rect7 = new Rect();
                Rect rect8 = new Rect();
                view4.getHitRect(rect7);
                int positionForView2 = absAdapterView.getPositionForView(view4);
                if (positionForView2 != -1) {
                    int i25 = length;
                    View view5 = view4;
                    int i26 = positionForView2;
                    while (i26 >= 0) {
                        int i27 = i26;
                        View childAt3 = absAdapterView.getChildAt(i27);
                        if (view5 != childAt3) {
                            childAt3.getHitRect(rect8);
                            C6786b c6786b2 = absAdapterView.new C6786b();
                            View view6 = view5;
                            int size2 = arrayList.size();
                            int i28 = rect7.left;
                            int i29 = rect7.top;
                            i12 = positionForView2;
                            view = view6;
                            i11 = i27;
                            rect = rect8;
                            absAdapterView = this;
                            c6786b2.f21060b = absAdapterView.m24780a(atomicInteger, size2, jCurrentThreadTimeMillis, childAt3, i28, i29, rect7.right, rect7.bottom, i28 - rect8.left, i29 - rect8.top);
                            c6786b2.f21059a = childAt3;
                            arrayList.add(c6786b2);
                            if (arrayList.size() >= numChildrenToAnim) {
                                break;
                            } else {
                                absAdapterView.getChildAt(i12 - arrayList.size()).getHitRect(rect7);
                            }
                        } else {
                            view = view5;
                            rect = rect8;
                            i11 = i27;
                            i12 = positionForView2;
                            i25--;
                            if (i25 >= 0) {
                                view5 = views[i25];
                            }
                            i26 = i11 - 1;
                            rect8 = rect;
                            positionForView2 = i12;
                        }
                        view5 = view;
                        i26 = i11 - 1;
                        rect8 = rect;
                        positionForView2 = i12;
                    }
                }
            }
        }
        atomicInteger.set(arrayList.size());
        absAdapterView.m24781b(atomicInteger);
        for (View view7 : views) {
            view7.invalidate();
            absAdapterView.removeViewInLayout(view7);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C6786b) it.next()).m24787a();
        }
    }

    @Override // android.widget.AdapterView
    public T getAdapter() {
        return this.f21039a;
    }

    public int getItemCount() {
        T t11 = this.f21039a;
        if (t11 != null) {
            return t11.getCount();
        }
        return 0;
    }

    public int getNumChildrenToAnim() {
        return this.f21044f * 8;
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return this.f21050l;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return this.f21049k;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(T adapter) {
        DataSetObserver dataSetObserver;
        T t11 = this.f21039a;
        if (t11 != null && (dataSetObserver = this.f21040b) != null) {
            t11.unregisterDataSetObserver(dataSetObserver);
        }
        C6787c c6787c = new C6787c();
        this.f21040b = c6787c;
        adapter.registerDataSetObserver(c6787c);
        this.f21039a = adapter;
    }

    @Override // android.widget.AdapterView
    public void setSelection(int position) {
        throw new UnsupportedOperationException();
    }

    public void setTranslateAnimationInterpolator(Interpolator interpolator) {
        this.f21047i = interpolator;
    }

    /* renamed from: b */
    public void m24781b(AtomicInteger k11) {
        if (k11.get() == 0) {
            this.f21048j &= -3;
            requestLayout();
            invalidate();
        }
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup
    public boolean canAnimate() {
        if (getLayoutAnimation() != null && getItemCount() > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public void m24786g(Context context, int interpolatorId) {
        setTranslateAnimationInterpolator(AnimationUtils.loadInterpolator(context, interpolatorId));
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        if (!changed && (this.f21048j & 8) == 0 && !isLayoutRequested()) {
            return;
        }
        int i11 = this.f21048j;
        if ((i11 & 2) != 0) {
            this.f21048j = i11 | 4;
            return;
        }
        if (getVisibility() == 0) {
            mo24783d();
        }
        this.f21048j &= -9;
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.f21046h = View.MeasureSpec.getSize(widthMeasureSpec);
        this.f21045g = View.MeasureSpec.getSize(heightMeasureSpec);
        int verticalScrollbarWidth = ((this.f21046h - getVerticalScrollbarWidth()) - getPaddingLeft()) - getPaddingRight();
        if (verticalScrollbarWidth > 0) {
            m24782c(verticalScrollbarWidth);
            if (getVisibility() == 0) {
                mo24784e(widthMeasureSpec, heightMeasureSpec);
            }
            int childCount = getChildCount();
            int itemCount = getItemCount();
            if (itemCount < childCount) {
                removeViewsInLayout(itemCount, childCount - itemCount);
            }
        }
        this.f21046h = Math.max(this.f21046h, getSuggestedMinimumWidth());
        int iMax = Math.max(this.f21045g, getSuggestedMinimumHeight());
        this.f21045g = iMax;
        setMeasuredDimension(this.f21046h, iMax);
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup
    public void removeAllViews() {
        removeAllViewsInLayout();
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
        addView(child, -1, params);
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup
    public void addView(View child) {
        addView(child, -1);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = width;
        layoutParamsGenerateDefaultLayoutParams.height = height;
        addView(child, -1, layoutParamsGenerateDefaultLayoutParams);
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        addViewInLayout(child, index, params, false);
        requestLayout();
        invalidate();
    }

    public AbsAdapterView(Context context, AttributeSet attrs) {
        super(context, attrs, 0);
    }

    public AbsAdapterView(Context context) {
        super(context);
    }

    /* renamed from: d */
    public void mo24783d() {
    }

    /* renamed from: e */
    public void mo24784e(int widthMeasureSpec, int heightMeasureSpec) {
    }
}
