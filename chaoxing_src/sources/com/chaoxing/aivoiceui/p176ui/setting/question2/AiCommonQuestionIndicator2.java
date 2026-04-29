package com.chaoxing.aivoiceui.p176ui.setting.question2;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager2.widget.ViewPager2;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestionTab;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import i80.a;
import i80.c;
import i80.d;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCommonQuestionIndicator2 extends LinearLayout {

    /* renamed from: a */
    public MagicIndicator f17022a;

    /* renamed from: b */
    public ViewPager2 f17023b;

    /* renamed from: c */
    public final List<AiCommonQuestionTab> f17024c;

    /* renamed from: d */
    public final ViewPager2.OnPageChangeCallback f17025d;

    /* renamed from: e */
    public final a f17026e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.question2.AiCommonQuestionIndicator2$a */
    public class C5601a extends ViewPager2.OnPageChangeCallback {
        public C5601a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i9) {
            AiCommonQuestionIndicator2.this.f17022a.a(i9);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i9, float f10, int i10) {
            AiCommonQuestionIndicator2.this.f17022a.b(i9, f10, i10);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i9) {
            AiCommonQuestionIndicator2.this.f17022a.c(i9);
            if (AiCommonQuestionIndicator2.this.f17023b == null || AiCommonQuestionIndicator2.this.f17023b.isUserInputEnabled()) {
                return;
            }
            AiCommonQuestionIndicator2.this.f17022a.b(i9, 0.0f, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.question2.AiCommonQuestionIndicator2$b */
    public class C5602b extends i80.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.aivoiceui.ui.setting.question2.AiCommonQuestionIndicator2$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f17029a;

            public a(int i9) {
                this.f17029a = i9;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                AiCommonQuestionIndicator2.this.f17023b.setCurrentItem(this.f17029a, false);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C5602b() {
        }

        /* renamed from: a */
        public int m18727a() {
            return AiCommonQuestionIndicator2.this.f17024c.size();
        }

        /* renamed from: b */
        public c m18728b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(new Integer[]{Integer.valueOf(Color.parseColor("#0099ff"))});
            linePagerIndicator.setMode(2);
            linePagerIndicator.setRoundRadius(C5133d.m15540a(context, 2.0f));
            linePagerIndicator.setLineHeight(C5133d.m15540a(context, 3.0f));
            linePagerIndicator.setLineWidth(C5133d.m15540a(context, 16.0f));
            return linePagerIndicator;
        }

        /* renamed from: c */
        public d m18729c(Context context, int i9) {
            String channel = ((AiCommonQuestionTab) AiCommonQuestionIndicator2.this.f17024c.get(i9)).getChannel();
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setTag("title_" + i9);
            simplePagerTitleView.setText(channel);
            simplePagerTitleView.setGravity(17);
            simplePagerTitleView.setTextSize(2, 15.0f);
            simplePagerTitleView.setNormalColor(Color.parseColor("#8A9099"));
            simplePagerTitleView.setSelectedColor(Color.parseColor("#1B1F26"));
            simplePagerTitleView.setOnClickListener(new a(i9));
            int iM15540a = (int) C5133d.m15540a(context, 16.0f);
            simplePagerTitleView.setPadding(iM15540a, 0, iM15540a, 0);
            return simplePagerTitleView;
        }
    }

    public AiCommonQuestionIndicator2(@NonNull Context context) {
        this(context, null);
    }

    public AiCommonQuestionIndicator2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public final void m18726d() {
        this.f17022a = new MagicIndicator(getContext());
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(this.f17026e);
        commonNavigator.setAdjustMode(false);
        commonNavigator.setIndicatorOnTop(true);
        this.f17022a.setNavigator(commonNavigator);
        addView((View) this.f17022a, new ViewGroup.LayoutParams(-1, -1));
    }

    public void setCurrentItem(int i9) {
        this.f17022a.c(i9);
    }

    public void setData(List<AiCommonQuestionTab> list) {
        this.f17024c.clear();
        if (list != null) {
            this.f17024c.addAll(list);
        }
        this.f17026e.e();
    }

    public void setupWithViewPager(ViewPager2 viewPager2) {
        ViewPager2 viewPager22 = this.f17023b;
        if (viewPager22 != null) {
            viewPager22.unregisterOnPageChangeCallback(this.f17025d);
        }
        this.f17023b = viewPager2;
        viewPager2.registerOnPageChangeCallback(this.f17025d);
    }

    public AiCommonQuestionIndicator2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f17024c = new ArrayList();
        this.f17025d = new C5601a();
        this.f17026e = new C5602b();
        setOrientation(1);
        m18726d();
    }
}
