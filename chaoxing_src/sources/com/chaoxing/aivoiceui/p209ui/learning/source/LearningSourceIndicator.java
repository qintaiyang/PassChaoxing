package com.chaoxing.aivoiceui.p209ui.learning.source;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager2.widget.ViewPager2;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainPageTabLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSourceIndicator extends LinearLayout {

    /* renamed from: a */
    public MagicIndicator f18641a;

    /* renamed from: b */
    public ViewPager2 f18642b;

    /* renamed from: c */
    public final List<LearningSourceCategory> f18643c;

    /* renamed from: d */
    public final ViewPager2.OnPageChangeCallback f18644d;

    /* renamed from: e */
    public final AbstractC33877a f18645e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.LearningSourceIndicator$a */
    public class C6119a extends ViewPager2.OnPageChangeCallback {
        public C6119a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i11) {
            LearningSourceIndicator.this.f18641a.m156236a(i11);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i11, float f11, int i12) {
            LearningSourceIndicator.this.f18641a.m156237b(i11, f11, i12);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i11) {
            LearningSourceIndicator.this.f18641a.m156238c(i11);
            if (LearningSourceIndicator.this.f18642b == null || LearningSourceIndicator.this.f18642b.isUserInputEnabled()) {
                return;
            }
            LearningSourceIndicator.this.f18641a.m156237b(i11, 0.0f, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.LearningSourceIndicator$b */
    public class C6120b extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.LearningSourceIndicator$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f18648a;

            public a(int i11) {
                this.f18648a = i11;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                LearningSourceIndicator.this.f18642b.setCurrentItem(this.f18648a, false);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C6120b() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return LearningSourceIndicator.this.f18643c.size();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#0099ff")));
            linePagerIndicator.setMode(2);
            linePagerIndicator.setRoundRadius(C5659d.m18810a(context, 2.0f));
            linePagerIndicator.setLineHeight(C5659d.m18810a(context, 3.0f));
            linePagerIndicator.setLineWidth(C5659d.m18810a(context, 16.0f));
            return linePagerIndicator;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int i11) {
            String title = ((LearningSourceCategory) LearningSourceIndicator.this.f18643c.get(i11)).getTitle();
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setTag(MainPageTabLayout.f83358j + i11);
            simplePagerTitleView.setText(title);
            simplePagerTitleView.setGravity(17);
            simplePagerTitleView.setTextSize(2, 15.0f);
            simplePagerTitleView.setNormalColor(Color.parseColor("#8A9099"));
            simplePagerTitleView.setSelectedColor(Color.parseColor("#1B1F26"));
            simplePagerTitleView.setOnClickListener(new a(i11));
            int iM18810a = (int) C5659d.m18810a(context, 16.0f);
            simplePagerTitleView.setPadding(iM18810a, 0, iM18810a, 0);
            return simplePagerTitleView;
        }
    }

    public LearningSourceIndicator(@NonNull Context context) {
        this(context, null);
    }

    public LearningSourceIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public final void m21811d() {
        this.f18641a = new MagicIndicator(getContext());
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(this.f18645e);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setIndicatorOnTop(true);
        this.f18641a.setNavigator(commonNavigator);
        addView(this.f18641a, new ViewGroup.LayoutParams(-1, -1));
    }

    public void setCurrentItem(int i11) {
        this.f18641a.m156238c(i11);
    }

    public void setData(List<LearningSourceCategory> list) {
        this.f18643c.clear();
        if (list != null) {
            this.f18643c.addAll(list);
        }
        this.f18645e.m136930e();
    }

    public void setupWithViewPager(ViewPager2 viewPager2) {
        ViewPager2 viewPager22 = this.f18642b;
        if (viewPager22 != null) {
            viewPager22.unregisterOnPageChangeCallback(this.f18644d);
        }
        this.f18642b = viewPager2;
        viewPager2.registerOnPageChangeCallback(this.f18644d);
    }

    public LearningSourceIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18643c = new ArrayList();
        this.f18644d = new C6119a();
        this.f18645e = new C6120b();
        setOrientation(1);
        m21811d();
    }
}
