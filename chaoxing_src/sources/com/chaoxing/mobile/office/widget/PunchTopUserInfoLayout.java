package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttWifiCard;
import com.chaoxing.mobile.office.UserPunchRecordActivity;
import com.chaoxing.mobile.office.apiresponse.AttendanceRulesBean;
import com.chaoxing.mobile.office.utils.C20152z1;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.widget.roundedimageview.RoundedImageView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchTopUserInfoLayout extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public RoundedImageView f74315a;

    /* renamed from: b */
    public TextView f74316b;

    /* renamed from: c */
    public LinearLayout f74317c;

    /* renamed from: d */
    public TextView f74318d;

    /* renamed from: e */
    public TextView f74319e;

    /* renamed from: f */
    public int f74320f;

    /* renamed from: g */
    public String f74321g;

    /* renamed from: h */
    public AttendanceRulesBean f74322h;

    /* renamed from: i */
    public TextView f74323i;

    public PunchTopUserInfoLayout(Context context) {
        this(context, null);
    }

    public PunchTopUserInfoLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public final void m79931d() {
        AttendanceRulesBean attendanceRulesBean = this.f74322h;
        if (attendanceRulesBean == null || C22766f.m91330a(attendanceRulesBean.getAttendScheduleGroup())) {
            this.f74317c.setVisibility(8);
        } else {
            this.f74317c.setVisibility(0);
            this.f74318d.setText(this.f74322h.getAttendScheduleGroup().get(0).getGroupName());
        }
    }

    /* renamed from: e */
    public PunchTopUserInfoLayout m79932e(int dp2) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f74315a.getLayoutParams();
        float f11 = dp2;
        layoutParams.height = (int) (getContext().getResources().getDisplayMetrics().density * f11);
        layoutParams.width = (int) (f11 * getContext().getResources().getDisplayMetrics().density);
        this.f74315a.setLayoutParams(layoutParams);
        return this;
    }

    /* renamed from: f */
    public PunchTopUserInfoLayout m79933f() {
        this.f74319e.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchTopUserInfoLayout.m79928a(this.f74539a, view);
            }
        });
        return this;
    }

    /* renamed from: g */
    public PunchTopUserInfoLayout m79934g(String text) {
        this.f74319e.setText(text);
        return this;
    }

    public TextView getRightTextView() {
        return this.f74319e;
    }

    /* renamed from: h */
    public PunchTopUserInfoLayout m79935h(int color) {
        this.f74319e.setTextColor(color);
        return this;
    }

    /* renamed from: i */
    public PunchTopUserInfoLayout m79936i(int dp2) {
        this.f74319e.setTextSize(dp2);
        return this;
    }

    /* renamed from: j */
    public PunchTopUserInfoLayout m79937j() {
        this.f74319e.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        return this;
    }

    /* renamed from: k */
    public PunchTopUserInfoLayout m79938k(String uid) {
        this.f74321g = uid;
        return this;
    }

    /* renamed from: m */
    public PunchTopUserInfoLayout m79940m(String name) {
        this.f74316b.setText(name);
        return this;
    }

    /* renamed from: n */
    public PunchTopUserInfoLayout m79941n(int type) {
        this.f74320f = type;
        return this;
    }

    /* renamed from: o */
    public PunchTopUserInfoLayout m79942o(AttWifiCard wiFiCard) {
        if (wiFiCard != null) {
            this.f74321g = wiFiCard.getUid();
        }
        return this;
    }

    public void setAttendanceRulesBean(AttendanceRulesBean attendanceRulesBean) {
        this.f74322h = attendanceRulesBean;
        m79931d();
    }

    public PunchTopUserInfoLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m79929b();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79928a(PunchTopUserInfoLayout punchTopUserInfoLayout, View view) {
        punchTopUserInfoLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (punchTopUserInfoLayout.f74320f != 1) {
            punchTopUserInfoLayout.getContext().startActivity(new Intent(punchTopUserInfoLayout.getContext(), (Class<?>) UserPunchRecordActivity.class));
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public final void m79929b() {
        View.inflate(getContext(), C8207R.layout.view_punch_top_userinfo, this);
        this.f74315a = (RoundedImageView) findViewById(C8207R.id.userHeaderIcon);
        this.f74316b = (TextView) findViewById(C8207R.id.userNameTv);
        this.f74318d = (TextView) findViewById(C8207R.id.attendanceNameTv);
        this.f74317c = (LinearLayout) findViewById(C8207R.id.attInfoLayout);
        this.f74323i = (TextView) findViewById(C8207R.id.labelTv);
        this.f74319e = (TextView) findViewById(C8207R.id.textTv);
        this.f74315a.setOnClickListener(this);
        this.f74316b.setOnClickListener(this);
        this.f74318d.setOnClickListener(this);
        this.f74323i.setOnClickListener(this);
    }

    /* renamed from: c */
    public void m79930c(Context context, String puid) {
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(context, null, puid);
        }
    }

    /* renamed from: l */
    public PunchTopUserInfoLayout m79939l(String iconUrl) {
        C26119y.m106942q(getContext(), ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b(), this.f74315a, C25727R.drawable.icon_user_head_portrait);
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        String puid;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 != this.f74315a && v11 != this.f74316b) {
            if (v11 == this.f74318d || v11 == this.f74323i) {
                C20152z1.m79534c().m79537d(getContext(), this.f74322h);
            }
        } else {
            Context context = getContext();
            if (!C26117w.m106865q(this.f74321g)) {
                puid = this.f74321g;
            } else {
                puid = AccountManager.m97946E().m97969F().getPuid();
            }
            m79930c(context, puid);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }
}
