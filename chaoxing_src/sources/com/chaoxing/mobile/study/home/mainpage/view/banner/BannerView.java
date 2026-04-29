package com.chaoxing.mobile.study.home.mainpage.view.banner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.study.home.mainpage.view.banner.BannerAdapter;
import com.chaoxing.mobile.study.home.mainpage.view.banner.transformer.AlphaPageTransformer;
import com.chaoxing.mobile.study.home.mainpage.view.banner.transformer.ScaleInPageTransformer;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BannerView extends RelativeLayout implements BannerAdapter.InterfaceC22319b {

    /* renamed from: v */
    public static final String f82300v = "SUPER_STATE";

    /* renamed from: w */
    public static final String f82301w = "CURRENT_POSITION";

    /* renamed from: a */
    public ViewPager2 f82302a;

    /* renamed from: b */
    public BannerAdapter f82303b;

    /* renamed from: c */
    public BannerIndicators f82304c;

    /* renamed from: d */
    public BannerOverlayView f82305d;

    /* renamed from: e */
    public float f82306e;

    /* renamed from: f */
    public long f82307f;

    /* renamed from: g */
    public boolean f82308g;

    /* renamed from: h */
    public boolean f82309h;

    /* renamed from: i */
    public boolean f82310i;

    /* renamed from: j */
    public int f82311j;

    /* renamed from: k */
    public int f82312k;

    /* renamed from: l */
    public int f82313l;

    /* renamed from: m */
    public float f82314m;

    /* renamed from: n */
    public float f82315n;

    /* renamed from: o */
    public boolean f82316o;

    /* renamed from: p */
    public Paint f82317p;

    /* renamed from: q */
    public int f82318q;

    /* renamed from: r */
    public List<String> f82319r;

    /* renamed from: s */
    public InterfaceC22324d f82320s;

    /* renamed from: t */
    public final ViewPager2.OnPageChangeCallback f82321t;

    /* renamed from: u */
    public final Runnable f82322u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView$a */
    public class C22321a extends ViewPager2.OnPageChangeCallback {
        public C22321a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int state) {
            boolean z11 = state == 0;
            if (z11 != BannerView.this.f82316o) {
                BannerView.this.f82316o = z11;
                BannerView.this.invalidate();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView$b */
    public class C22322b extends ViewPager2.OnPageChangeCallback {
        public C22322b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int state) {
            if (state == 0) {
                int currentItem = BannerView.this.f82302a.getCurrentItem();
                if (BannerView.this.f82308g && BannerView.this.f82310i) {
                    if (currentItem == 0 || currentItem == 9999) {
                        BannerView.this.f82302a.setCurrentItem(C22327a.m88929a(BannerView.this.f82303b.m88886p()) + BannerView.this.f82313l, false);
                    }
                }
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int position) {
            int iM88886p = BannerView.this.f82303b.m88886p();
            BannerView.this.f82313l = C22327a.m88930b(position, iM88886p);
            BannerView.this.f82304c.setSelectIndicator(BannerView.this.f82313l);
            if (BannerView.this.f82320s != null) {
                BannerView.this.f82320s.mo88927b(BannerView.this.f82313l);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView$c */
    public class RunnableC22323c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC22323c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (BannerView.this.f82308g && BannerView.this.f82310i && BannerView.this.f82309h && BannerView.this.isAttachedToWindow()) {
                    BannerView.this.f82302a.setCurrentItem(BannerView.this.f82302a.getCurrentItem() + 1, true);
                    BannerView bannerView = BannerView.this;
                    bannerView.postDelayed(this, bannerView.f82307f);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView$d */
    public interface InterfaceC22324d {
        /* renamed from: a */
        void mo53920a(int position);

        /* renamed from: b */
        void mo88927b(int position);
    }

    public BannerView(Context context) {
        this(context, null);
    }

    /* renamed from: A */
    public void m88909A(List<String> imageList) {
        m88910B(imageList, -1);
    }

    /* renamed from: C */
    public void m88911C(List<String> imageList) {
        setVisibility(0);
        m88913E();
        int size = imageList == null ? 0 : imageList.size();
        this.f82310i = size > 1;
        this.f82304c.setIndicatorCount(size);
        this.f82303b.m88889s(imageList);
        if (this.f82308g && this.f82310i) {
            this.f82302a.setCurrentItem(C22327a.m88929a(this.f82303b.m88886p()), false);
        } else {
            this.f82302a.setCurrentItem(0);
        }
        this.f82302a.unregisterOnPageChangeCallback(this.f82321t);
        this.f82302a.registerOnPageChangeCallback(this.f82321t);
        m88912D();
    }

    /* renamed from: s */
    public final void m88919s(int endX, int disX, int disY) {
        if (disX <= disY) {
            if (disY > disX) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else {
            if (this.f82308g) {
                getParent().requestDisallowInterceptTouchEvent(true);
                return;
            }
            int i11 = this.f82313l;
            if (i11 != 0 || endX - this.f82311j <= 0) {
                getParent().requestDisallowInterceptTouchEvent(i11 != this.f82303b.m88886p() - 1 || endX - this.f82311j >= 0);
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
    }

    /* renamed from: z */
    public void m88926z(float scale, float radius, int sideWidth) {
        this.f82318q = 1;
        this.f82314m = scale;
        this.f82315n = radius;
        this.f82305d.setVisibility(8);
        this.f82302a.setOffscreenPageLimit(2);
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        compositePageTransformer.addTransformer(new ScaleInPageTransformer(scale, radius));
        compositePageTransformer.addTransformer(new AlphaPageTransformer(0.6f));
        this.f82302a.setPageTransformer(compositePageTransformer);
        RecyclerView recyclerView = (RecyclerView) this.f82302a.getChildAt(0);
        recyclerView.setPadding(sideWidth, this.f82302a.getPaddingTop(), sideWidth, this.f82302a.getPaddingBottom());
        recyclerView.setClipToPadding(false);
        this.f82316o = true;
    }

    public BannerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: B */
    public void m88910B(List<String> imageList, int position) {
        this.f82319r = imageList;
        setVisibility(0);
        m88913E();
        int size = imageList == null ? 0 : imageList.size();
        this.f82310i = size > 1;
        if (this.f82304c.m88895c()) {
            this.f82304c.setIndicatorCount(size);
        }
        if (this.f82318q == 1 && this.f82303b.m88886p() > 0) {
            BannerAdapter bannerAdapterM88914n = m88914n();
            this.f82303b = bannerAdapterM88914n;
            this.f82302a.setAdapter(bannerAdapterM88914n);
        }
        this.f82303b.m88889s(imageList);
        if (this.f82308g && this.f82310i) {
            int iMax = Math.max(position, 0) + C22327a.m88929a(this.f82303b.m88886p());
            this.f82313l = iMax;
            this.f82302a.setCurrentItem(iMax, false);
        } else {
            int iMax2 = Math.max(position, 0);
            this.f82313l = iMax2;
            this.f82302a.setCurrentItem(iMax2);
        }
        this.f82302a.unregisterOnPageChangeCallback(this.f82321t);
        this.f82302a.registerOnPageChangeCallback(this.f82321t);
        m88912D();
    }

    /* renamed from: D */
    public void m88912D() {
        if (this.f82308g && this.f82310i && !this.f82309h) {
            postDelayed(this.f82322u, this.f82307f);
            this.f82309h = true;
        }
    }

    /* renamed from: E */
    public void m88913E() {
        if (this.f82308g && this.f82309h) {
            removeCallbacks(this.f82322u);
        }
        this.f82309h = false;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.view.banner.BannerAdapter.InterfaceC22319b
    /* renamed from: a */
    public void mo88892a(int position) {
        InterfaceC22324d interfaceC22324d = this.f82320s;
        if (interfaceC22324d != null) {
            interfaceC22324d.mo53920a(position);
        }
    }

    /* renamed from: n */
    public final BannerAdapter m88914n() {
        BannerAdapter bannerAdapter = new BannerAdapter();
        bannerAdapter.m88890t(new C22331e());
        bannerAdapter.m88891u(this);
        bannerAdapter.m88888r(this.f82308g);
        return bannerAdapter;
    }

    /* renamed from: o */
    public void m88915o() {
        setVisibility(8);
        m88913E();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (!this.f82302a.isUserInputEnabled() || this.f82303b.m88886p() <= 1) {
            return super.onInterceptTouchEvent(ev2);
        }
        int action = ev2.getAction();
        if (action == 0) {
            this.f82311j = (int) ev2.getX();
            this.f82312k = (int) ev2.getY();
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (action == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (action == 2) {
            int x11 = (int) ev2.getX();
            int y11 = (int) ev2.getY();
            int iAbs = Math.abs(x11 - this.f82311j);
            int iAbs2 = Math.abs(y11 - this.f82312k);
            if (this.f82302a.getOrientation() == 0) {
                m88919s(x11, iAbs, iAbs2);
            }
        } else if (action == 3) {
        }
        return super.onInterceptTouchEvent(ev2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        Bundle bundle = (Bundle) state;
        super.onRestoreInstanceState(bundle.getParcelable(f82300v));
        int i11 = bundle.getInt(f82301w);
        this.f82313l = i11;
        m88922v(i11, false);
    }

    /* renamed from: p */
    public final void m88916p() {
        ViewPager2 viewPager2 = new ViewPager2(getContext());
        this.f82302a = viewPager2;
        viewPager2.setOrientation(0);
        BannerAdapter bannerAdapter = new BannerAdapter();
        this.f82303b = bannerAdapter;
        bannerAdapter.m88890t(new C22331e());
        this.f82303b.m88891u(this);
        this.f82302a.setAdapter(this.f82303b);
        this.f82302a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.f82302a);
        C22329c.m88932a(this.f82302a, 500);
        BannerOverlayView bannerOverlayView = new BannerOverlayView(getContext());
        this.f82305d = bannerOverlayView;
        addView(bannerOverlayView, new RelativeLayout.LayoutParams(-1, -1));
        this.f82305d.setVisibility(8);
        this.f82302a.registerOnPageChangeCallback(new C22321a());
    }

    /* renamed from: q */
    public final void m88917q() {
        BannerIndicators bannerIndicators = new BannerIndicators(getContext());
        this.f82304c = bannerIndicators;
        addView(bannerIndicators, new RelativeLayout.LayoutParams(-2, -2));
        m88923w(8, 6);
    }

    /* renamed from: r */
    public final void m88918r() {
        Paint paint = new Paint();
        this.f82317p = paint;
        paint.setColor(-1);
        this.f82317p.setAntiAlias(true);
        this.f82317p.setStyle(Paint.Style.FILL);
    }

    public void setAspectRatio(float aspectRatio) {
        this.f82306e = aspectRatio;
    }

    public void setAutoPlay(boolean autoPlay) {
        this.f82308g = autoPlay;
        this.f82303b.m88888r(autoPlay);
    }

    public void setCallback(InterfaceC22324d callback) {
        this.f82320s = callback;
    }

    public void setCornerRadius(int radius) {
        if (radius <= 0) {
            this.f82305d.setVisibility(8);
        } else {
            this.f82305d.setRadius(radius);
            this.f82305d.setVisibility(0);
        }
    }

    public void setImageLoader(InterfaceC22328b imageLoader) {
        if (imageLoader != null) {
            this.f82303b.m88890t(imageLoader);
        }
    }

    public void setIndicatorHeight(float height) {
        this.f82304c.setIndicatorHeight(height);
    }

    public void setIndicatorMargin(float margin) {
        this.f82304c.setIndicatorMargin(margin);
    }

    public void setIndicatorNormalColor(String color) {
        this.f82304c.setNormalColor(color);
    }

    public void setIndicatorSelectedColor(String color) {
        this.f82304c.setSelectedColor(color);
    }

    public void setIndicatorSelectedWidth(float width) {
        this.f82304c.setIndicatorSelectedWidth(width);
    }

    public void setIndicatorShow(boolean isShow) {
        this.f82304c.setVisibility(isShow ? 0 : 8);
    }

    public void setIndicatorWidth(float width) {
        this.f82304c.setIndicatorWidth(width);
    }

    public void setIntervalTime(long intervalTime) {
        this.f82307f = intervalTime;
    }

    /* renamed from: v */
    public final void m88922v(int item, boolean smoothScroll) {
        if (!this.f82308g || !this.f82310i) {
            this.f82302a.setCurrentItem(item, smoothScroll);
            return;
        }
        m88913E();
        int currentItem = this.f82302a.getCurrentItem();
        this.f82302a.setCurrentItem(currentItem + (item - C22327a.m88930b(currentItem, this.f82303b.getItemCount())), smoothScroll);
        m88912D();
    }

    /* renamed from: w */
    public void m88923w(int right, int bottom) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.rightMargin = (int) C6514d.m23592a(getContext(), right);
        layoutParams.bottomMargin = (int) C6514d.m23592a(getContext(), bottom);
        this.f82304c.setLayoutParams(layoutParams);
    }

    /* renamed from: x */
    public void m88924x(int position, int left, int right, int bottom) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(position);
        layoutParams.rightMargin = (int) C6514d.m23592a(getContext(), right);
        layoutParams.bottomMargin = (int) C6514d.m23592a(getContext(), bottom);
        layoutParams.leftMargin = (int) C6514d.m23592a(getContext(), left);
        this.f82304c.setLayoutParams(layoutParams);
    }

    /* renamed from: y */
    public void m88925y(int right, int bottom) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.rightMargin = right;
        layoutParams.bottomMargin = (int) C6514d.m23592a(getContext(), bottom);
        this.f82304c.setLayoutParams(layoutParams);
    }

    public BannerView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f82306e = 3.409091f;
        this.f82307f = 3000L;
        this.f82318q = 0;
        this.f82321t = new C22322b();
        this.f82322u = new RunnableC22323c();
        m88916p();
        m88917q();
        m88918r();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f11 = this.f82315n;
        if (f11 > 0.0f && this.f82316o) {
            C22330d.m88933a(canvas, this.f82314m, f11, this.f82317p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        int action = ev2.getAction();
        if (action != 0) {
            if (action == 1 || action == 3 || action == 4) {
                m88912D();
            }
        } else {
            m88913E();
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m88912D();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m88913E();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(widthMeasureSpec) / this.f82306e), 1073741824));
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable(f82300v, parcelableOnSaveInstanceState);
        bundle.putInt(f82301w, this.f82313l);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        List<String> list = this.f82319r;
        if (list != null && w11 != oldw && oldw > 0) {
            m88910B(list, this.f82313l);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == 0) {
            m88912D();
        } else {
            m88913E();
        }
    }

    /* renamed from: t */
    public void m88920t(Parcelable state) {
        onRestoreInstanceState(state);
    }

    /* renamed from: u */
    public Parcelable m88921u() {
        return onSaveInstanceState();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView$e */
    public static class C22325e implements InterfaceC22324d {
        @Override // com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView.InterfaceC22324d
        /* renamed from: a */
        public void mo53920a(int position) {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView.InterfaceC22324d
        /* renamed from: b */
        public void mo88927b(int position) {
        }
    }
}
