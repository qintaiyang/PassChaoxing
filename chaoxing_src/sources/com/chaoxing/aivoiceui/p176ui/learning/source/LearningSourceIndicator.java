package com.chaoxing.aivoiceui.p176ui.learning.source;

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
public class LearningSourceIndicator extends LinearLayout {

    /* renamed from: a */
    public MagicIndicator f16914a;

    /* renamed from: b */
    public ViewPager2 f16915b;

    /* renamed from: c */
    public final List<LearningSourceCategory> f16916c;

    /* renamed from: d */
    public final ViewPager2.OnPageChangeCallback f16917d;

    /* renamed from: e */
    public final a f16918e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.LearningSourceIndicator$a */
    public class C5593a extends ViewPager2.OnPageChangeCallback {
        public C5593a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i9) {
            LearningSourceIndicator.this.f16914a.a(i9);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i9, float f10, int i10) {
            LearningSourceIndicator.this.f16914a.b(i9, f10, i10);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i9) {
            LearningSourceIndicator.this.f16914a.c(i9);
            if (LearningSourceIndicator.this.f16915b == null || LearningSourceIndicator.this.f16915b.isUserInputEnabled()) {
                return;
            }
            LearningSourceIndicator.this.f16914a.b(i9, 0.0f, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.LearningSourceIndicator$b */
    public class C5594b extends i80.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.LearningSourceIndicator$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f16921a;

            public a(int i9) {
                this.f16921a = i9;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                LearningSourceIndicator.this.f16915b.setCurrentItem(this.f16921a, false);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C5594b() {
        }

        /* renamed from: a */
        public int m18566a() {
            return LearningSourceIndicator.this.f16916c.size();
        }

        /* renamed from: b */
        public c m18567b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(new Integer[]{Integer.valueOf(Color.parseColor("#0099ff"))});
            linePagerIndicator.setMode(2);
            linePagerIndicator.setRoundRadius(C5133d.m15540a(context, 2.0f));
            linePagerIndicator.setLineHeight(C5133d.m15540a(context, 3.0f));
            linePagerIndicator.setLineWidth(C5133d.m15540a(context, 16.0f));
            return linePagerIndicator;
        }

        /* renamed from: c */
        public d m18568c(Context context, int i9) {
            String title = ((LearningSourceCategory) LearningSourceIndicator.this.f16916c.get(i9)).getTitle();
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setTag("title_" + i9);
            simplePagerTitleView.setText(title);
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

    public LearningSourceIndicator(@NonNull Context context) {
        this(context, null);
    }

    public LearningSourceIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public final void m18565d() {
        this.f16914a = new MagicIndicator(getContext());
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(this.f16918e);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setIndicatorOnTop(true);
        this.f16914a.setNavigator(commonNavigator);
        addView((View) this.f16914a, new ViewGroup.LayoutParams(-1, -1));
    }

    public void setCurrentItem(int i9) {
        this.f16914a.c(i9);
    }

    public void setData(List<LearningSourceCategory> list) {
        this.f16916c.clear();
        if (list != null) {
            this.f16916c.addAll(list);
        }
        this.f16918e.e();
    }

    public void setupWithViewPager(ViewPager2 viewPager2) {
        ViewPager2 viewPager22 = this.f16915b;
        if (viewPager22 != null) {
            viewPager22.unregisterOnPageChangeCallback(this.f16917d);
        }
        this.f16915b = viewPager2;
        viewPager2.registerOnPageChangeCallback(this.f16917d);
    }

    public LearningSourceIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16916c = new ArrayList();
        this.f16917d = new C5593a();
        this.f16918e = new C5594b();
        setOrientation(1);
        m18565d();
    }
}
