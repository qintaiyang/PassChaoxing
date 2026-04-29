package com.chaoxing.mobile.attention.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TabPageIndicator extends HorizontalScrollView implements PageIndicator {

    /* renamed from: i */
    public static final CharSequence f27803i = "";

    /* renamed from: a */
    public Runnable f27804a;

    /* renamed from: b */
    public final View.OnClickListener f27805b;

    /* renamed from: c */
    public final C8503b f27806c;

    /* renamed from: d */
    public ViewPager f27807d;

    /* renamed from: e */
    public ViewPager.OnPageChangeListener f27808e;

    /* renamed from: f */
    public int f27809f;

    /* renamed from: g */
    public int f27810g;

    /* renamed from: h */
    public InterfaceC8500c f27811h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.widget.TabPageIndicator$a */
    public class ViewOnClickListenerC8498a implements View.OnClickListener {
        public ViewOnClickListenerC8498a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(view);
            int currentItem = TabPageIndicator.this.f27807d.getCurrentItem();
            int iM32208f = ((C8501d) view).m32208f();
            TabPageIndicator.this.f27807d.setCurrentItem(iM32208f);
            if (currentItem == iM32208f && TabPageIndicator.this.f27811h != null) {
                TabPageIndicator.this.f27811h.m32206a(iM32208f);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.widget.TabPageIndicator$b */
    public class RunnableC8499b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$tabView;

        public RunnableC8499b(final View val$tabView) {
            this.val$tabView = val$tabView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TabPageIndicator.this.smoothScrollTo(this.val$tabView.getLeft() - ((TabPageIndicator.this.getWidth() - this.val$tabView.getWidth()) / 2), 0);
            TabPageIndicator.this.f27804a = null;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.widget.TabPageIndicator$c */
    public interface InterfaceC8500c {
        /* renamed from: a */
        void m32206a(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.widget.TabPageIndicator$d */
    public class C8501d extends AppCompatTextView {

        /* renamed from: a */
        public int f27813a;

        public C8501d(Context context) {
            super(context, null, C25727R.attr.vpiTabPageIndicatorStyle);
        }

        /* renamed from: f */
        public int m32208f() {
            return this.f27813a;
        }

        @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            if (TabPageIndicator.this.f27809f > 0 && getMeasuredWidth() > TabPageIndicator.this.f27809f) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(TabPageIndicator.this.f27809f, 1073741824), heightMeasureSpec);
            }
        }
    }

    public TabPageIndicator(Context context) {
        this(context, null);
    }

    public TabPageIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f27805b = new ViewOnClickListenerC8498a();
        setHorizontalScrollBarEnabled(false);
        C8503b c8503b = new C8503b(context, C25727R.attr.vpiTabPageIndicatorStyle);
        this.f27806c = c8503b;
        addView(c8503b, new ViewGroup.LayoutParams(-2, -1));
    }

    /* renamed from: e */
    public final void m32204e(int index, CharSequence text, int iconResId) {
        C8501d c8501d = new C8501d(getContext());
        c8501d.f27813a = index;
        c8501d.setFocusable(true);
        c8501d.setOnClickListener(this.f27805b);
        c8501d.setText(text);
        if (iconResId != 0) {
            c8501d.setCompoundDrawablesWithIntrinsicBounds(iconResId, 0, 0, 0);
        }
        this.f27806c.addView(c8501d, new LinearLayout.LayoutParams(0, -1, 1.0f));
    }

    /* renamed from: f */
    public final void m32205f(final int position) {
        View childAt = this.f27806c.getChildAt(position);
        Runnable runnable = this.f27804a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        RunnableC8499b runnableC8499b = new RunnableC8499b(childAt);
        this.f27804a = runnableC8499b;
        post(runnableC8499b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.mobile.attention.widget.PageIndicator
    public void notifyDataSetChanged() throws Resources.NotFoundException {
        this.f27806c.removeAllViews();
        PagerAdapter adapter = this.f27807d.getAdapter();
        InterfaceC8502a interfaceC8502a = adapter instanceof InterfaceC8502a ? (InterfaceC8502a) adapter : null;
        int count = adapter.getCount();
        for (int i11 = 0; i11 < count; i11++) {
            CharSequence pageTitle = adapter.getPageTitle(i11);
            if (pageTitle == null) {
                pageTitle = f27803i;
            }
            m32204e(i11, pageTitle, interfaceC8502a != null ? interfaceC8502a.m32209a(i11) : 0);
        }
        if (this.f27810g > count) {
            this.f27810g = count - 1;
        }
        setCurrentItem(this.f27810g);
        requestLayout();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int arg0) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f27808e;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(arg0);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int arg0, float arg1, int arg2) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f27808e;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(arg0, arg1, arg2);
        }
    }

    @Override // com.chaoxing.mobile.attention.widget.PageIndicator
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        ViewPager viewPager = this.f27807d;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        this.f27810g = item;
        viewPager.setCurrentItem(item);
        int childCount = this.f27806c.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.f27806c.getChildAt(i11);
            boolean z11 = i11 == item;
            childAt.setSelected(z11);
            if (z11) {
                m32205f(item);
            }
            i11++;
        }
    }

    @Override // com.chaoxing.mobile.attention.widget.PageIndicator
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        this.f27808e = listener;
    }

    public void setOnTabReselectedListener(InterfaceC8500c listener) {
        this.f27811h = listener;
    }

    @Override // com.chaoxing.mobile.attention.widget.PageIndicator
    public void setViewPager(ViewPager view) throws Resources.NotFoundException {
        if (this.f27807d == view) {
            return;
        }
        if (view.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f27807d = view;
        view.setOnPageChangeListener(this);
        notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.attention.widget.PageIndicator
    /* renamed from: P1 */
    public void mo32199P1(ViewPager view, int initialPosition) throws Resources.NotFoundException {
        setViewPager(view);
        setCurrentItem(initialPosition);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f27804a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f27804a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) throws Resources.NotFoundException {
        boolean z11;
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        if (mode == 1073741824) {
            z11 = true;
        } else {
            z11 = false;
        }
        setFillViewport(z11);
        int childCount = this.f27806c.getChildCount();
        if (childCount > 1 && (mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            if (childCount > 2) {
                this.f27809f = (int) (View.MeasureSpec.getSize(widthMeasureSpec) * 0.4f);
            } else {
                this.f27809f = View.MeasureSpec.getSize(widthMeasureSpec) / 2;
            }
        } else {
            this.f27809f = -1;
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z11 && measuredWidth != measuredWidth2) {
            setCurrentItem(this.f27810g);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int arg0) throws Resources.NotFoundException {
        setCurrentItem(arg0);
        ViewPager.OnPageChangeListener onPageChangeListener = this.f27808e;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(arg0);
        }
    }
}
