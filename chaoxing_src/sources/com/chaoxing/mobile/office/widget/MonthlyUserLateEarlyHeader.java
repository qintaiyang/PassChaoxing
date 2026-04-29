package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.InterfaceC8509b;
import com.chaoxing.mobile.office.bean.ASLateEarlyParams;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.widget.roundedimageview.RoundedImageView;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyUserLateEarlyHeader extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f74225a;

    /* renamed from: b */
    public TextView f74226b;

    /* renamed from: c */
    public TextView f74227c;

    /* renamed from: d */
    public TextView f74228d;

    /* renamed from: e */
    public RoundedImageView f74229e;

    /* renamed from: f */
    public ASErrorLayout f74230f;

    /* renamed from: g */
    public C5576h f74231g;

    /* renamed from: h */
    public ASLateEarlyParams f74232h;

    public MonthlyUserLateEarlyHeader(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public MonthlyUserLateEarlyHeader m79789e(int hour, int min) {
        String string = (hour <= 0 || min <= 0) ? hour > 0 ? getContext().getResources().getString(C8207R.string.only_hour, Integer.valueOf(hour)) : min > 0 ? getContext().getResources().getString(C8207R.string.only_min, Integer.valueOf(min)) : "" : getContext().getResources().getString(C8207R.string.hour_min, Integer.valueOf(hour), Integer.valueOf(min));
        String string2 = this.f74232h.isLateEntry() ? getContext().getResources().getString(C8207R.string.late_duration, string) : getContext().getResources().getString(C8207R.string.early_duration, string);
        SpannableString spannableString = new SpannableString(string2);
        spannableString.setSpan(new ForegroundColorSpan(getContext().getResources().getColor(C23932R.color.chaoxingBlue)), (string2.length() - string.length()) - 1, string2.length(), 17);
        this.f74228d.setText(spannableString);
        return this;
    }

    public MonthlyUserLateEarlyHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public MonthlyUserLateEarlyHeader m79787c(int number) {
        String string = this.f74232h.isLateEntry() ? getResources().getString(C8207R.string.late_count, Integer.valueOf(number)) : getResources().getString(C8207R.string.early_count, Integer.valueOf(number));
        int iIndexOf = string.indexOf(String.valueOf(number));
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(getContext().getResources().getColor(C23932R.color.chaoxingBlue)), iIndexOf, string.length() - 2, 17);
        this.f74227c.setText(spannableString);
        return this;
    }

    /* renamed from: d */
    public MonthlyUserLateEarlyHeader m79788d(String date) {
        this.f74225a.setText(date);
        return this;
    }

    /* renamed from: f */
    public MonthlyUserLateEarlyHeader m79790f(String uid) {
        ComponentCallbacks2C5403c.m17355F(this).mo17582U(this.f74231g).load(InterfaceC8509b.f27855n + uid + "_50").m17547m1(this.f74229e);
        return this;
    }

    /* renamed from: g */
    public MonthlyUserLateEarlyHeader m79791g(ASLateEarlyParams params) {
        this.f74232h = params;
        m79788d(C20143w1.m79478A(params.getTime())).m79790f(params.getUid()).m79792h(params.getuName()).m79787c(params.getCount()).m79789e(params.getHour(), params.getMin());
        return this;
    }

    /* renamed from: h */
    public MonthlyUserLateEarlyHeader m79792h(String name) {
        this.f74226b.setText(name);
        return this;
    }

    /* renamed from: i */
    public MonthlyUserLateEarlyHeader m79793i(boolean wrap, boolean show, boolean error) {
        if (!show) {
            this.f74230f.setVisibility(8);
        } else if (error) {
            this.f74230f.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_data_error).setVisibility(0);
        } else {
            this.f74230f.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_no_data).setVisibility(0);
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = wrap ? -2 : -1;
        setLayoutParams(layoutParams);
        return this;
    }

    public MonthlyUserLateEarlyHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m79785a();
    }

    /* renamed from: a */
    public final void m79785a() {
        View.inflate(getContext(), C8207R.layout.view_user_late_early_monthly_header, this);
        setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        this.f74225a = (TextView) findViewById(C8207R.id.dateTv);
        this.f74226b = (TextView) findViewById(C8207R.id.userNameTv);
        this.f74229e = (RoundedImageView) findViewById(C8207R.id.userHeaderIcon);
        this.f74230f = (ASErrorLayout) findViewById(C8207R.id.errorLayout);
        this.f74227c = (TextView) findViewById(C8207R.id.countTv);
        this.f74228d = (TextView) findViewById(C8207R.id.durationTv);
        C5576h c5576h = new C5576h();
        this.f74231g = c5576h;
        c5576h.mo18337y(C25727R.drawable.icon_user_head_portrait).mo18336x0(C25727R.drawable.icon_user_head_portrait);
        this.f74226b.setOnClickListener(this);
        this.f74229e.setOnClickListener(this);
    }

    /* renamed from: b */
    public final void m79786b(Context context, String puid) {
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(context, null, puid);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        ASLateEarlyParams aSLateEarlyParams;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if ((v11 == this.f74226b || v11 == this.f74229e) && (aSLateEarlyParams = this.f74232h) != null && !C26117w.m106867s(aSLateEarlyParams.getUid())) {
            m79786b(getContext(), this.f74232h.getUid());
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
