package com.chaoxing.mobile.study.home.micro;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainPageTabLayout;
import com.chaoxing.mobile.study.home.micro.MicroAppCenterIndicator;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroAppCenterIndicator extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public MagicIndicator f83430a;

    /* renamed from: b */
    public CommonNavigator f83431b;

    /* renamed from: c */
    public ImageView f83432c;

    /* renamed from: d */
    public InterfaceC22590b f83433d;

    /* renamed from: e */
    public final List<InviteCode> f83434e;

    /* renamed from: f */
    public final AbstractC33877a f83435f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.micro.MicroAppCenterIndicator$a */
    public class C22589a extends AbstractC33877a {
        public C22589a() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return MicroAppCenterIndicator.this.f83434e.size();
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
            final InviteCode inviteCode = (InviteCode) MicroAppCenterIndicator.this.f83434e.get(index);
            String displayname = inviteCode.getDisplayname();
            MicroAppCenterTitleView microAppCenterTitleView = new MicroAppCenterTitleView(context);
            microAppCenterTitleView.setTag(MainPageTabLayout.f83358j + index);
            microAppCenterTitleView.setTitle(displayname);
            microAppCenterTitleView.setNormalColor(Color.parseColor("#999999"));
            microAppCenterTitleView.setSelectedColor(Color.parseColor("#333333"));
            microAppCenterTitleView.setOnClickListener(new View.OnClickListener() { // from class: bo.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MicroAppCenterIndicator.C22589a.m90342i(this.f3232a, inviteCode, view);
                }
            });
            return microAppCenterTitleView;
        }

        /* renamed from: i */
        public static /* synthetic */ void m90342i(C22589a c22589a, InviteCode inviteCode, View view) {
            c22589a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (MicroAppCenterIndicator.this.f83433d != null) {
                MicroAppCenterIndicator.this.f83433d.mo90338a(inviteCode);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.MicroAppCenterIndicator$b */
    public interface InterfaceC22590b {
        /* renamed from: E */
        void mo90337E(View view);

        /* renamed from: a */
        void mo90338a(InviteCode inviteCode);
    }

    public MicroAppCenterIndicator(@NonNull Context context) {
        this(context, null);
    }

    public MicroAppCenterIndicator(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setCurrentItem(int index) {
        this.f83430a.m156238c(index);
    }

    public void setData(List<InviteCode> codeList) {
        this.f83434e.clear();
        if (codeList != null) {
            this.f83434e.addAll(codeList);
        }
        this.f83435f.m136930e();
    }

    public void setOnIndicatorCallback(InterfaceC22590b onIndicatorCallback) {
        this.f83433d = onIndicatorCallback;
    }

    public MicroAppCenterIndicator(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83434e = new ArrayList();
        this.f83435f = new C22589a();
        m90341c();
    }

    /* renamed from: c */
    public final void m90341c() {
        View.inflate(getContext(), C8207R.layout.view_micro_app_center_indicator, this);
        this.f83430a = (MagicIndicator) findViewById(C8207R.id.indicator_channel);
        this.f83432c = (ImageView) findViewById(C8207R.id.iv_more);
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        this.f83431b = commonNavigator;
        commonNavigator.setAdapter(this.f83435f);
        this.f83431b.setAdjustMode(false);
        this.f83431b.setIndicatorOnTop(true);
        this.f83430a.setNavigator(this.f83431b);
        this.f83432c.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC22590b interfaceC22590b;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f83432c && (interfaceC22590b = this.f83433d) != null) {
            interfaceC22590b.mo90337E(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
