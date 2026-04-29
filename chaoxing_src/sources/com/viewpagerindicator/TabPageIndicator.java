package com.viewpagerindicator;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TabPageIndicator extends HorizontalScrollView implements PageIndicator {

    /* renamed from: i */
    public static final CharSequence f121238i = "";

    /* renamed from: a */
    public Runnable f121239a;

    /* renamed from: b */
    public final View.OnClickListener f121240b;

    /* renamed from: c */
    public final C31611b f121241c;

    /* renamed from: d */
    public ViewPager f121242d;

    /* renamed from: e */
    public ViewPager.OnPageChangeListener f121243e;

    /* renamed from: f */
    public int f121244f;

    /* renamed from: g */
    public int f121245g;

    /* renamed from: h */
    public InterfaceC31602c f121246h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.viewpagerindicator.TabPageIndicator$a */
    public class ViewOnClickListenerC31600a implements View.OnClickListener {
        public ViewOnClickListenerC31600a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(view);
            int currentItem = TabPageIndicator.this.f121242d.getCurrentItem();
            int iM127641f = ((C31603d) view).m127641f();
            TabPageIndicator.this.f121242d.setCurrentItem(iM127641f);
            if (currentItem == iM127641f && TabPageIndicator.this.f121246h != null) {
                TabPageIndicator.this.f121246h.m127639a(iM127641f);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.viewpagerindicator.TabPageIndicator$b */
    public class RunnableC31601b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$tabView;

        public RunnableC31601b(final View val$tabView) {
            this.val$tabView = val$tabView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TabPageIndicator.this.smoothScrollTo(this.val$tabView.getLeft() - ((TabPageIndicator.this.getWidth() - this.val$tabView.getWidth()) / 2), 0);
            TabPageIndicator.this.f121239a = null;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.viewpagerindicator.TabPageIndicator$c */
    public interface InterfaceC31602c {
        /* renamed from: a */
        void m127639a(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.viewpagerindicator.TabPageIndicator$d */
    public class C31603d extends AppCompatTextView {

        /* renamed from: a */
        public int f121248a;

        public C31603d(Context context) {
            super(context, null, C25727R.attr.vpiTabPageIndicatorStyle);
        }

        /* renamed from: f */
        public int m127641f() {
            return this.f121248a;
        }

        @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            if (TabPageIndicator.this.f121244f > 0 && getMeasuredWidth() > TabPageIndicator.this.f121244f) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(TabPageIndicator.this.f121244f, 1073741824), heightMeasureSpec);
            }
        }
    }

    public TabPageIndicator(Context context) {
        this(context, null);
    }

    public TabPageIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f121240b = new ViewOnClickListenerC31600a();
        setHorizontalScrollBarEnabled(false);
        C31611b c31611b = new C31611b(context, C25727R.attr.vpiTabPageIndicatorStyle);
        this.f121241c = c31611b;
        addView(c31611b, new ViewGroup.LayoutParams(-2, -1));
    }

    /* renamed from: e */
    private void m127637e(int index, CharSequence text, int iconResId) {
        C31603d c31603d = new C31603d(getContext());
        c31603d.f121248a = index;
        c31603d.setFocusable(true);
        c31603d.setOnClickListener(this.f121240b);
        c31603d.setText(text);
        if (iconResId != 0) {
            c31603d.setCompoundDrawablesWithIntrinsicBounds(iconResId, 0, 0, 0);
        }
        this.f121241c.addView(c31603d, new LinearLayout.LayoutParams(0, -1, 1.0f));
    }

    /* renamed from: f */
    private void m127638f(final int position) {
        View childAt = this.f121241c.getChildAt(position);
        Runnable runnable = this.f121239a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        RunnableC31601b runnableC31601b = new RunnableC31601b(childAt);
        this.f121239a = runnableC31601b;
        post(runnableC31601b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.viewpagerindicator.PageIndicator
    public void notifyDataSetChanged() throws Resources.NotFoundException {
        this.f121241c.removeAllViews();
        PagerAdapter adapter = this.f121242d.getAdapter();
        InterfaceC31610a interfaceC31610a = adapter instanceof InterfaceC31610a ? (InterfaceC31610a) adapter : null;
        int count = adapter.getCount();
        for (int i11 = 0; i11 < count; i11++) {
            CharSequence pageTitle = adapter.getPageTitle(i11);
            if (pageTitle == null) {
                pageTitle = f121238i;
            }
            m127637e(i11, pageTitle, interfaceC31610a != null ? interfaceC31610a.m127657a(i11) : 0);
        }
        if (this.f121245g > count) {
            this.f121245g = count - 1;
        }
        setCurrentItem(this.f121245g);
        requestLayout();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int arg0) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121243e;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(arg0);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int arg0, float arg1, int arg2) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121243e;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(arg0, arg1, arg2);
        }
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        ViewPager viewPager = this.f121242d;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        this.f121245g = item;
        viewPager.setCurrentItem(item);
        int childCount = this.f121241c.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.f121241c.getChildAt(i11);
            boolean z11 = i11 == item;
            childAt.setSelected(z11);
            if (z11) {
                m127638f(item);
            }
            i11++;
        }
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        this.f121243e = listener;
    }

    public void setOnTabReselectedListener(InterfaceC31602c listener) {
        this.f121246h = listener;
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setViewPager(ViewPager view) throws Resources.NotFoundException {
        ViewPager viewPager = this.f121242d;
        if (viewPager == view) {
            return;
        }
        if (viewPager != null) {
            viewPager.setOnPageChangeListener(null);
        }
        if (view.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f121242d = view;
        view.setOnPageChangeListener(this);
        notifyDataSetChanged();
    }

    @Override // com.viewpagerindicator.PageIndicator
    /* renamed from: P1 */
    public void mo127619P1(ViewPager view, int initialPosition) throws Resources.NotFoundException {
        setViewPager(view);
        setCurrentItem(initialPosition);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f121239a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f121239a;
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
        int childCount = this.f121241c.getChildCount();
        if (childCount > 1 && (mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            if (childCount > 2) {
                this.f121244f = (int) (View.MeasureSpec.getSize(widthMeasureSpec) * 0.4f);
            } else {
                this.f121244f = View.MeasureSpec.getSize(widthMeasureSpec) / 2;
            }
        } else {
            this.f121244f = -1;
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z11 && measuredWidth != measuredWidth2) {
            setCurrentItem(this.f121245g);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int arg0) throws Resources.NotFoundException {
        setCurrentItem(arg0);
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121243e;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(arg0);
        }
    }
}
