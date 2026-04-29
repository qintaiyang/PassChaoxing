package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.attendance.statistics.LateEarlyListActivity;
import com.chaoxing.mobile.office.attendance.statistics.SpecificDailyStatisticsActivity;
import com.chaoxing.mobile.office.bean.ASLateEarlyParams;
import com.chaoxing.mobile.office.bean.StatisticsParams;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeaveOverTimeLayout extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f74131a;

    /* renamed from: b */
    public TextView f74132b;

    /* renamed from: c */
    public TextView f74133c;

    /* renamed from: d */
    public TextView f74134d;

    /* renamed from: e */
    public TextView f74135e;

    /* renamed from: f */
    public LinearLayout f74136f;

    /* renamed from: g */
    public LinearLayout f74137g;

    /* renamed from: h */
    public LinearLayout f74138h;

    /* renamed from: i */
    public LinearLayout f74139i;

    /* renamed from: j */
    public LinearLayout f74140j;

    /* renamed from: k */
    public Date f74141k;

    /* renamed from: l */
    public int f74142l;

    public LeaveOverTimeLayout(Context context) {
        this(context, null);
    }

    public LeaveOverTimeLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final StatisticsParams m79729a(String title, int type) {
        StatisticsParams statisticsParams = new StatisticsParams();
        statisticsParams.setTitle(title);
        statisticsParams.setType(type);
        statisticsParams.setTime(this.f74141k.getTime());
        statisticsParams.setOrgId(this.f74142l);
        return statisticsParams;
    }

    /* renamed from: b */
    public final ASLateEarlyParams m79730b(boolean lateEntry) {
        ASLateEarlyParams aSLateEarlyParams = new ASLateEarlyParams();
        aSLateEarlyParams.setLateEntry(lateEntry);
        aSLateEarlyParams.setDailyEntry(true);
        aSLateEarlyParams.setOrgId(this.f74142l);
        aSLateEarlyParams.setTime(this.f74141k.getTime());
        return aSLateEarlyParams;
    }

    /* renamed from: c */
    public final void m79731c(boolean lateEntry) {
        Intent intent = new Intent(getContext(), (Class<?>) LateEarlyListActivity.class);
        intent.putExtra("params", m79730b(lateEntry));
        getContext().startActivity(intent);
    }

    /* renamed from: e */
    public LeaveOverTimeLayout m79733e(int number) {
        this.f74134d.setText(String.valueOf(number));
        return this;
    }

    /* renamed from: f */
    public LeaveOverTimeLayout m79734f(int number) {
        this.f74135e.setText(String.valueOf(number));
        return this;
    }

    /* renamed from: g */
    public LeaveOverTimeLayout m79735g(int number) {
        this.f74131a.setText(String.valueOf(number));
        return this;
    }

    public long getDateTime() {
        return this.f74141k.getTime();
    }

    /* renamed from: h */
    public LeaveOverTimeLayout m79736h(int number) {
        this.f74133c.setText(String.valueOf(number));
        return this;
    }

    /* renamed from: i */
    public final void m79737i(StatisticsParams params) {
        Intent intent = new Intent(getContext(), (Class<?>) SpecificDailyStatisticsActivity.class);
        intent.putExtra("params", params);
        getContext().startActivity(intent);
    }

    public void setCurrentDate(Date date) {
        this.f74141k = date;
    }

    public void setDepartmentID(int departmentID) {
        this.f74142l = departmentID;
    }

    public void setOutNumber(int number) {
        this.f74132b.setText(String.valueOf(number));
    }

    public LeaveOverTimeLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74141k = new Date();
        m79732d();
    }

    /* renamed from: d */
    public final void m79732d() {
        View.inflate(getContext(), C8207R.layout.view_leave_overtime, this);
        this.f74131a = (TextView) findViewById(C8207R.id.leaveNumberTv);
        this.f74133c = (TextView) findViewById(C8207R.id.overTimeNumberTv);
        setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (getContext().getResources().getDisplayMetrics().density * 44.0f)));
        this.f74132b = (TextView) findViewById(C8207R.id.goOutNumberTv);
        this.f74134d = (TextView) findViewById(C8207R.id.lateNumberTv);
        this.f74135e = (TextView) findViewById(C8207R.id.leaveEarlyNumberTv);
        this.f74137g = (LinearLayout) findViewById(C8207R.id.outLayout);
        this.f74136f = (LinearLayout) findViewById(C8207R.id.leaveLayout);
        this.f74138h = (LinearLayout) findViewById(C8207R.id.overTimeLayout);
        this.f74139i = (LinearLayout) findViewById(C8207R.id.lateLayout);
        this.f74140j = (LinearLayout) findViewById(C8207R.id.leaveEarlyLayout);
        this.f74138h.setOnClickListener(this);
        this.f74137g.setOnClickListener(this);
        this.f74136f.setOnClickListener(this);
        this.f74139i.setOnClickListener(this);
        this.f74140j.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f74136f) {
            m79737i(m79729a(getContext().getResources().getString(C8207R.string.wf_leave_statistics), 1));
        } else if (v11 == this.f74137g) {
            m79737i(m79729a(getContext().getResources().getString(C8207R.string.wf_out_statistics), 2));
        } else if (v11 == this.f74138h) {
            m79737i(m79729a(getContext().getResources().getString(C8207R.string.wf_overtime_statistics), 3));
        } else if (v11 == this.f74139i) {
            m79731c(true);
        } else if (v11 == this.f74140j) {
            m79731c(false);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
