package com.chaoxing.mobile.study.home.mainpage2.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageIndicator extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public MagicIndicator f83339a;

    /* renamed from: b */
    public TextView f83340b;

    /* renamed from: c */
    public ImageView f83341c;

    /* renamed from: d */
    public ViewPager f83342d;

    /* renamed from: e */
    public View f83343e;

    /* renamed from: f */
    public InterfaceC22574c f83344f;

    /* renamed from: g */
    public ViewPager.OnPageChangeListener f83345g;

    /* renamed from: h */
    public AbstractC33877a f83346h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator$a */
    public class C22572a implements ViewPager.OnPageChangeListener {
        public C22572a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
            MainPageIndicator.this.f83339a.m156236a(state);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            MainPageIndicator.this.f83339a.m156237b(position, positionOffset, positionOffsetPixels);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            MainPageIndicator.this.f83339a.m156238c(position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator$b */
    public class C22573b extends AbstractC33877a {
        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            return null;
        }

        public C22573b() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            if (MainPageIndicator.this.f83342d == null || MainPageIndicator.this.f83342d.getAdapter() == null) {
                return 0;
            }
            return MainPageIndicator.this.f83342d.getAdapter().getCount();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, final int index) {
            CharSequence pageTitle = (MainPageIndicator.this.f83342d == null || MainPageIndicator.this.f83342d.getAdapter() == null) ? "" : MainPageIndicator.this.f83342d.getAdapter().getPageTitle(index);
            MainChannelTitleView mainChannelTitleView = new MainChannelTitleView(context);
            mainChannelTitleView.setTag(pageTitle);
            mainChannelTitleView.setNormalColor(Color.parseColor("#999999"));
            mainChannelTitleView.setSelectedColor(Color.parseColor("#FFFFFF"));
            mainChannelTitleView.setTitle(pageTitle != null ? pageTitle.toString() : "");
            mainChannelTitleView.setTitleBackground(C8207R.drawable.selector_main_pager_title_bg);
            mainChannelTitleView.setOnClickListener(new View.OnClickListener() { // from class: zn.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Resources.NotFoundException {
                    MainPageIndicator.C22573b.m90283i(this.f152449a, index, view);
                }
            });
            return mainChannelTitleView;
        }

        /* renamed from: i */
        public static /* synthetic */ void m90283i(C22573b c22573b, int i11, View view) throws Resources.NotFoundException {
            c22573b.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (MainPageIndicator.this.f83342d != null) {
                MainPageIndicator.this.f83342d.setCurrentItem(i11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator$c */
    public interface InterfaceC22574c {
        /* renamed from: E */
        void mo89100E(View view);
    }

    public MainPageIndicator(@NonNull Context context) {
        this(context, null);
    }

    public MainPageIndicator(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public void m90278c(boolean withAnim) {
        setVisibility(8);
    }

    /* renamed from: d */
    public final void m90279d() {
        this.f83340b.setOnClickListener(this);
    }

    /* renamed from: f */
    public void m90281f() {
        this.f83346h.m136930e();
    }

    /* renamed from: g */
    public void m90282g(boolean withAnim) {
        if (withAnim) {
            startAnimation(AnimationUtils.loadAnimation(getContext(), C8207R.anim.anim_indicator_in));
        }
        setVisibility(0);
    }

    public void setCurrentItem(int index) {
        this.f83339a.m156238c(index);
    }

    public void setOnIndicatorCallback(InterfaceC22574c onIndicatorCallback) {
        this.f83344f = onIndicatorCallback;
    }

    public void setShowBottomDivider(boolean isShowBottomDivider) {
        this.f83343e.setVisibility(isShowBottomDivider ? 0 : 8);
    }

    public void setShowMoreButton(boolean isShowMoreButton) {
        this.f83340b.setVisibility(isShowMoreButton ? 0 : 8);
        this.f83341c.setVisibility(isShowMoreButton ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = this.f83339a.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = isShowMoreButton ? (int) C6514d.m23592a(getContext(), 36.0f) : 0;
        }
    }

    public void setupWithViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f83342d;
        if (viewPager2 != null) {
            viewPager2.removeOnPageChangeListener(this.f83345g);
        }
        this.f83342d = viewPager;
        viewPager.addOnPageChangeListener(this.f83345g);
    }

    public MainPageIndicator(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83345g = new C22572a();
        this.f83346h = new C22573b();
        m90280e();
        m90279d();
    }

    /* renamed from: e */
    public final void m90280e() {
        View.inflate(getContext(), C8207R.layout.view_main_page_indicator, this);
        this.f83339a = (MagicIndicator) findViewById(C8207R.id.indicator_channel);
        this.f83340b = (TextView) findViewById(C8207R.id.tv_more);
        this.f83341c = (ImageView) findViewById(C8207R.id.iv_divider);
        this.f83343e = findViewById(C8207R.id.view_divider);
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(this.f83346h);
        commonNavigator.setAdjustMode(false);
        commonNavigator.setIndicatorOnTop(false);
        this.f83339a.setNavigator(commonNavigator);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC22574c interfaceC22574c;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.tv_more && (interfaceC22574c = this.f83344f) != null) {
            interfaceC22574c.mo89100E(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
