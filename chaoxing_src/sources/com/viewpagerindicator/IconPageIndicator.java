package com.viewpagerindicator;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class IconPageIndicator extends HorizontalScrollView implements PageIndicator {

    /* renamed from: a */
    public final C31611b f121220a;

    /* renamed from: b */
    public ViewPager f121221b;

    /* renamed from: c */
    public ViewPager.OnPageChangeListener f121222c;

    /* renamed from: d */
    public Runnable f121223d;

    /* renamed from: e */
    public int f121224e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.viewpagerindicator.IconPageIndicator$a */
    public class RunnableC31597a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$iconView;

        public RunnableC31597a(final View val$iconView) {
            this.val$iconView = val$iconView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            IconPageIndicator.this.smoothScrollTo(this.val$iconView.getLeft() - ((IconPageIndicator.this.getWidth() - this.val$iconView.getWidth()) / 2), 0);
            IconPageIndicator.this.f121223d = null;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public IconPageIndicator(Context context) {
        this(context, null);
    }

    public IconPageIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
        setHorizontalScrollBarEnabled(false);
        C31611b c31611b = new C31611b(context, C25727R.attr.vpiIconPageIndicatorStyle);
        this.f121220a = c31611b;
        addView(c31611b, new FrameLayout.LayoutParams(-2, -1, 17));
    }

    /* renamed from: b */
    public final void m127627b(final int position) {
        View childAt = this.f121220a.getChildAt(position);
        Runnable runnable = this.f121223d;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        RunnableC31597a runnableC31597a = new RunnableC31597a(childAt);
        this.f121223d = runnableC31597a;
        post(runnableC31597a);
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void notifyDataSetChanged() throws Resources.NotFoundException {
        this.f121220a.removeAllViews();
        InterfaceC31610a interfaceC31610a = (InterfaceC31610a) this.f121221b.getAdapter();
        int count = interfaceC31610a.getCount();
        for (int i11 = 0; i11 < count; i11++) {
            ImageView imageView = new ImageView(getContext(), null, C25727R.attr.vpiIconPageIndicatorStyle);
            imageView.setImageResource(interfaceC31610a.m127657a(i11));
            this.f121220a.addView(imageView);
        }
        if (this.f121224e > count) {
            this.f121224e = count - 1;
        }
        setCurrentItem(this.f121224e);
        requestLayout();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int arg0) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121222c;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(arg0);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int arg0, float arg1, int arg2) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121222c;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(arg0, arg1, arg2);
        }
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        ViewPager viewPager = this.f121221b;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        this.f121224e = item;
        viewPager.setCurrentItem(item);
        int childCount = this.f121220a.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.f121220a.getChildAt(i11);
            boolean z11 = i11 == item;
            childAt.setSelected(z11);
            if (z11) {
                m127627b(item);
            }
            i11++;
        }
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        this.f121222c = listener;
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setViewPager(ViewPager view) throws Resources.NotFoundException {
        ViewPager viewPager = this.f121221b;
        if (viewPager == view) {
            return;
        }
        if (viewPager != null) {
            viewPager.setOnPageChangeListener(null);
        }
        if (view.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f121221b = view;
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
        Runnable runnable = this.f121223d;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f121223d;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int arg0) throws Resources.NotFoundException {
        setCurrentItem(arg0);
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121222c;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(arg0);
        }
    }
}
