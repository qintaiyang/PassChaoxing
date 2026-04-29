package com.chaoxing.bookshelf.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.BaseAdapter;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RecentViewGroup extends ViewGroup {

    /* renamed from: e */
    public static final int f20732e = 40;

    /* renamed from: a */
    public int f20733a;

    /* renamed from: b */
    public int f20734b;

    /* renamed from: c */
    public BaseAdapter f20735c;

    /* renamed from: d */
    public C6671c f20736d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.view.RecentViewGroup$a */
    public class ViewOnClickListenerC6669a implements View.OnClickListener {
        public ViewOnClickListenerC6669a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RecentViewGroup.this.m24341g(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.view.RecentViewGroup$b */
    public class AnimationAnimationListenerC6670b implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f20738a;

        public AnimationAnimationListenerC6670b(final View val$view) {
            this.f20738a = val$view;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            View view = this.f20738a;
            ((View.OnClickListener) view).onClick(view);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.view.RecentViewGroup$c */
    public class C6671c extends DataSetObserver {
        public C6671c() {
        }

        public /* synthetic */ C6671c(RecentViewGroup recentViewGroup, ViewOnClickListenerC6669a viewOnClickListenerC6669a) {
            this();
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            RecentViewGroup.this.m24337c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            RecentViewGroup.this.m24337c();
        }
    }

    public RecentViewGroup(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        m24338d(attrs);
    }

    /* renamed from: d */
    public final void m24338d(AttributeSet attrs) {
        if (attrs == null) {
            this.f20733a = 40;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, C25727R.styleable.RecentViewGroup);
        this.f20733a = (int) typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.RecentViewGroup_overlappedWidth, 40.0f);
        this.f20734b = (int) typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.RecentViewGroup_moveDistance, 40.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public BaseAdapter getAdapter() {
        return this.f20735c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int i11 = r11 - l11;
        int paddingBottom = getPaddingBottom();
        int childCount = getChildCount();
        int childTotalWidth = r11 - ((i11 - (getChildTotalWidth() - (this.f20733a * (childCount - 1)))) >> 1);
        int i12 = b11 - paddingBottom;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            int measuredWidth = childTotalWidth - childAt.getMeasuredWidth();
            childAt.layout(measuredWidth, i12 - childAt.getMeasuredHeight(), childTotalWidth, i12);
            childTotalWidth = measuredWidth + this.f20733a;
        }
    }

    public void setAdapter(BaseAdapter adapter) {
        C6671c c6671c;
        BaseAdapter baseAdapter = this.f20735c;
        if (baseAdapter != null && (c6671c = this.f20736d) != null) {
            baseAdapter.unregisterDataSetObserver(c6671c);
        }
        this.f20735c = adapter;
        C6671c c6671c2 = new C6671c(this, null);
        this.f20736d = c6671c2;
        this.f20735c.registerDataSetObserver(c6671c2);
        this.f20735c.notifyDataSetChanged();
        requestLayout();
    }

    public RecentViewGroup(Context context, AttributeSet attrs) {
        super(context, attrs);
        m24338d(attrs);
    }

    private int getChildTotalWidth() {
        int childCount = getChildCount();
        int measuredWidth = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            measuredWidth += getChildAt(i11).getMeasuredWidth();
        }
        return measuredWidth;
    }

    /* renamed from: c */
    public final void m24337c() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            getChildAt(i11).clearAnimation();
        }
        removeAllViews();
        int count = this.f20735c.getCount();
        for (int i12 = 0; i12 < count; i12++) {
            View view = this.f20735c.getView(i12, null, this);
            if (view instanceof View.OnClickListener) {
                view.setOnClickListener(new ViewOnClickListenerC6669a());
            }
            view.clearAnimation();
            addView(view, 0);
        }
        requestLayout();
    }

    /* renamed from: e */
    public final int m24339e(int pHeightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(pHeightMeasureSpec);
        int size = View.MeasureSpec.getSize(pHeightMeasureSpec);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            return 0;
        }
        return size;
    }

    /* renamed from: f */
    public final int m24340f(int pWidthMeasureSpec) {
        int mode = View.MeasureSpec.getMode(pWidthMeasureSpec);
        int size = View.MeasureSpec.getSize(pWidthMeasureSpec);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            return 0;
        }
        return size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final void m24341g(View v11) {
        TranslateAnimation translateAnimation;
        View childAt;
        if (v11.equals(getChildAt(getChildCount() - 1))) {
            ((View.OnClickListener) v11).onClick(v11);
            return;
        }
        AnimationSet animationSet = new AnimationSet(false);
        if (v11.equals(getChildAt(0)) && getChildCount() > 1) {
            childAt = getChildAt(1);
            translateAnimation = new TranslateAnimation(0.0f, -this.f20734b, 0.0f, 0.0f);
        } else {
            translateAnimation = new TranslateAnimation(0.0f, this.f20734b, 0.0f, 0.0f);
            childAt = v11;
        }
        translateAnimation.setDuration(400L);
        translateAnimation.setFillAfter(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.setFillAfter(true);
        animationSet.setAnimationListener(new AnimationAnimationListenerC6670b(v11));
        childAt.startAnimation(animationSet);
    }

    @Override // android.view.ViewGroup
    public void measureChildren(int widthMeasureSpec, int heightMeasureSpec) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams != null) {
                int i12 = layoutParams.height;
                if (i12 > 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                } else {
                    iMakeMeasureSpec2 = heightMeasureSpec;
                }
                int i13 = layoutParams.width;
                if (i13 > 0) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
                } else {
                    iMakeMeasureSpec = widthMeasureSpec;
                }
            } else {
                iMakeMeasureSpec = widthMeasureSpec;
                iMakeMeasureSpec2 = heightMeasureSpec;
            }
            if (childAt.getVisibility() != 8) {
                childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iM24340f = m24340f(widthMeasureSpec);
        int iM24339e = m24339e(heightMeasureSpec);
        measureChildren(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(iM24340f, iM24339e);
    }

    public RecentViewGroup(Context context) {
        super(context);
        m24338d(null);
    }
}
