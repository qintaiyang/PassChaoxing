package com.chaoxing.mobile.study.home.mainpage2.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.study.home.mainpage.view.ScalePagerTitleView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageTabLayout extends LinearLayout {

    /* renamed from: j */
    public static final String f83358j = "title_";

    /* renamed from: a */
    public MagicIndicator f83359a;

    /* renamed from: b */
    public ViewPager f83360b;

    /* renamed from: c */
    public CommonNavigator f83361c;

    /* renamed from: d */
    public boolean f83362d;

    /* renamed from: e */
    public TextPaint f83363e;

    /* renamed from: f */
    public int f83364f;

    /* renamed from: g */
    public boolean f83365g;

    /* renamed from: h */
    public ViewPager.OnPageChangeListener f83366h;

    /* renamed from: i */
    public AbstractC33877a f83367i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.MainPageTabLayout$a */
    public class C22577a implements ViewPager.OnPageChangeListener {
        public C22577a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
            MainPageTabLayout.this.f83359a.m156236a(state);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            MainPageTabLayout.this.f83359a.m156237b(position, positionOffset, positionOffsetPixels);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            MainPageTabLayout.this.f83359a.m156238c(position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.MainPageTabLayout$b */
    public class C22578b extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.MainPageTabLayout$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f83370a;

            public a(final int val$index) {
                this.f83370a = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                MainPageTabLayout.this.f83360b.setCurrentItem(this.f83370a, false);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C22578b() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            if (MainPageTabLayout.this.f83360b == null || MainPageTabLayout.this.f83360b.getAdapter() == null) {
                return 0;
            }
            return MainPageTabLayout.this.f83360b.getAdapter().getCount();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#0099ff")));
            linePagerIndicator.setMode(2);
            linePagerIndicator.setRoundRadius(C6514d.m23592a(context, 2.0f));
            linePagerIndicator.setLineHeight(C6514d.m23592a(context, 3.0f));
            linePagerIndicator.setLineWidth(C6514d.m23592a(context, 16.0f));
            return linePagerIndicator;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            CharSequence pageTitle = (MainPageTabLayout.this.f83360b == null || MainPageTabLayout.this.f83360b.getAdapter() == null) ? "" : MainPageTabLayout.this.f83360b.getAdapter().getPageTitle(index);
            ScalePagerTitleView scalePagerTitleView = new ScalePagerTitleView(context);
            scalePagerTitleView.setTag(MainPageTabLayout.f83358j + index);
            scalePagerTitleView.setText(pageTitle);
            scalePagerTitleView.setGravity(17);
            scalePagerTitleView.setTextSize(1, 17.0f);
            scalePagerTitleView.setNormalColor(Color.parseColor("#999999"));
            scalePagerTitleView.setSelectedColor(Color.parseColor("#333333"));
            scalePagerTitleView.setOnClickListener(new a(index));
            int iM23592a = (int) C6514d.m23592a(MainPageTabLayout.this.getContext(), MainPageTabLayout.this.f83362d ? 0.0f : 15.0f);
            scalePagerTitleView.setPadding(iM23592a, 0, iM23592a, 0);
            return scalePagerTitleView;
        }
    }

    public MainPageTabLayout(Context context) {
        this(context, null);
    }

    public MainPageTabLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public View m90292d(int index) {
        return findViewWithTag(f83358j + index);
    }

    /* renamed from: e */
    public final void m90293e() {
        this.f83359a = new MagicIndicator(getContext());
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        this.f83361c = commonNavigator;
        commonNavigator.setAdapter(this.f83367i);
        this.f83361c.setAdjustMode(this.f83362d);
        this.f83361c.setIndicatorOnTop(true);
        this.f83359a.setNavigator(this.f83361c);
        addView(this.f83359a, new ViewGroup.LayoutParams(-1, -1));
    }

    /* renamed from: f */
    public void m90294f() {
        if (this.f83365g) {
            ViewPager viewPager = this.f83360b;
            if (viewPager != null && viewPager.getAdapter() != null) {
                PagerAdapter adapter = this.f83360b.getAdapter();
                int count = adapter.getCount();
                if (count == 1) {
                    this.f83362d = false;
                } else if (count == 2 || count == 3) {
                    this.f83362d = true;
                } else if (this.f83364f > 0) {
                    float f11 = 0.0f;
                    for (int i11 = 0; i11 < count; i11++) {
                        CharSequence pageTitle = adapter.getPageTitle(i11);
                        float fMeasureText = this.f83363e.measureText(pageTitle != null ? pageTitle.toString() : "  ");
                        if (fMeasureText > f11) {
                            f11 = fMeasureText;
                        }
                    }
                    this.f83362d = (((float) this.f83364f) * 1.0f) / ((float) count) > f11;
                }
            }
        } else {
            this.f83362d = false;
        }
        this.f83361c.setAdjustMode(this.f83362d);
        this.f83367i.m136930e();
    }

    public void setAutoLayout(boolean autoLayout) {
        this.f83365g = autoLayout;
    }

    public void setCurrentItem(int index) {
        this.f83359a.m156238c(index);
    }

    public void setupWithViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f83360b;
        if (viewPager2 != null) {
            viewPager2.removeOnPageChangeListener(this.f83366h);
        }
        this.f83360b = viewPager;
        viewPager.addOnPageChangeListener(this.f83366h);
        this.f83367i.m136930e();
    }

    public MainPageTabLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83362d = true;
        this.f83363e = new TextPaint();
        this.f83365g = true;
        this.f83366h = new C22577a();
        this.f83367i = new C22578b();
        setOrientation(1);
        this.f83363e.setTextSize(C6514d.m23592a(getContext(), 17.0f));
        m90293e();
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        int measuredWidth = getMeasuredWidth();
        if (this.f83364f != measuredWidth) {
            this.f83364f = measuredWidth;
            m90294f();
        }
    }
}
