package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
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
public class TodayAttendanceStatisticsLayout extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public LinearLayout f74334a;

    /* renamed from: b */
    public LinearLayout f74335b;

    /* renamed from: c */
    public LinearLayout f74336c;

    /* renamed from: d */
    public LinearLayout f74337d;

    /* renamed from: e */
    public LinearLayout f74338e;

    /* renamed from: f */
    public LinearLayout f74339f;

    /* renamed from: g */
    public ProgressBar f74340g;

    /* renamed from: h */
    public ProgressBar f74341h;

    /* renamed from: i */
    public ProgressBar f74342i;

    /* renamed from: j */
    public ProgressBar f74343j;

    /* renamed from: k */
    public ProgressBar f74344k;

    /* renamed from: l */
    public ProgressBar f74345l;

    /* renamed from: m */
    public TextView f74346m;

    /* renamed from: n */
    public TextView f74347n;

    /* renamed from: o */
    public TextView f74348o;

    /* renamed from: p */
    public TextView f74349p;

    /* renamed from: q */
    public TextView f74350q;

    /* renamed from: r */
    public TextView f74351r;

    /* renamed from: s */
    public Date f74352s;

    /* renamed from: t */
    public int f74353t;

    /* renamed from: u */
    public int f74354u;

    public TodayAttendanceStatisticsLayout(Context context) {
        this(context, null);
    }

    public TodayAttendanceStatisticsLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final boolean m79963a(View v11) {
        return v11 == this.f74335b;
    }

    /* renamed from: b */
    public final boolean m79964b(View v11) {
        return v11 == this.f74338e;
    }

    /* renamed from: c */
    public final boolean m79965c(View v11) {
        return v11 == this.f74337d;
    }

    /* renamed from: d */
    public final boolean m79966d(View v11) {
        return v11 == this.f74336c;
    }

    /* renamed from: e */
    public final boolean m79967e(View v11) {
        return v11 == this.f74339f;
    }

    /* renamed from: f */
    public final boolean m79968f(View v11) {
        return v11 == this.f74334a;
    }

    /* renamed from: g */
    public final StatisticsParams m79969g(String title, int type) {
        StatisticsParams statisticsParams = new StatisticsParams();
        statisticsParams.setTitle(title);
        statisticsParams.setType(type);
        statisticsParams.setUserCount(this.f74354u);
        statisticsParams.setTime(this.f74352s.getTime());
        statisticsParams.setOrgId(this.f74353t);
        return statisticsParams;
    }

    /* renamed from: h */
    public final ASLateEarlyParams m79970h(boolean lateEntry) {
        ASLateEarlyParams aSLateEarlyParams = new ASLateEarlyParams();
        aSLateEarlyParams.setLateEntry(lateEntry);
        aSLateEarlyParams.setDailyEntry(true);
        aSLateEarlyParams.setOrgId(this.f74353t);
        aSLateEarlyParams.setTime(this.f74352s.getTime());
        return aSLateEarlyParams;
    }

    /* renamed from: i */
    public final void m79971i(boolean lateEntry) {
        Intent intent = new Intent(getContext(), (Class<?>) LateEarlyListActivity.class);
        intent.putExtra("params", m79970h(lateEntry));
        getContext().startActivity(intent);
    }

    /* renamed from: k */
    public void m79973k(int overTimeCount, int lateCount, int earlyCount, int absentCount, int outCount, int leaveCount, int totalUserCount) {
        this.f74340g.setMax(totalUserCount);
        this.f74341h.setMax(totalUserCount);
        this.f74342i.setMax(totalUserCount);
        this.f74345l.setMax(totalUserCount);
        this.f74343j.setMax(totalUserCount);
        this.f74344k.setMax(totalUserCount);
        this.f74340g.setProgress(overTimeCount);
        this.f74341h.setProgress(lateCount);
        this.f74342i.setProgress(earlyCount);
        this.f74345l.setProgress(absentCount);
        this.f74343j.setProgress(outCount);
        this.f74344k.setProgress(leaveCount);
        this.f74354u = absentCount;
        this.f74346m.setText(m79974l(String.format(getContext().getResources().getString(C8207R.string.ds_punch_count), Integer.valueOf(overTimeCount), Integer.valueOf(totalUserCount))));
        this.f74347n.setText(m79974l(String.format(getContext().getResources().getString(C8207R.string.ds_punch_count), Integer.valueOf(lateCount), Integer.valueOf(totalUserCount))));
        this.f74348o.setText(m79974l(String.format(getContext().getResources().getString(C8207R.string.ds_punch_count), Integer.valueOf(earlyCount), Integer.valueOf(totalUserCount))));
        this.f74351r.setText(m79974l(String.format(getContext().getResources().getString(C8207R.string.ds_punch_count), Integer.valueOf(absentCount), Integer.valueOf(totalUserCount))));
        this.f74349p.setText(m79974l(String.format(getContext().getResources().getString(C8207R.string.ds_punch_count), Integer.valueOf(outCount), Integer.valueOf(totalUserCount))));
        this.f74350q.setText(m79974l(String.format(getContext().getResources().getString(C8207R.string.ds_punch_count), Integer.valueOf(leaveCount), Integer.valueOf(totalUserCount))));
    }

    /* renamed from: l */
    public final SpannableString m79974l(String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(C8207R.color.chaoxing_blue)), 0, str.lastIndexOf("/"), 17);
        return spannableString;
    }

    /* renamed from: m */
    public final void m79975m(StatisticsParams params) {
        Intent intent = new Intent(getContext(), (Class<?>) SpecificDailyStatisticsActivity.class);
        intent.putExtra("params", params);
        getContext().startActivity(intent);
    }

    public void setCurrentDate(Date mCurrentDate) {
        this.f74352s = mCurrentDate;
    }

    public void setGroupId(int groupId) {
        this.f74353t = groupId;
    }

    public TodayAttendanceStatisticsLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74352s = new Date();
        m79972j();
    }

    /* renamed from: j */
    public final void m79972j() {
        View.inflate(getContext(), C8207R.layout.item_today_attendance_statistics_layout_new, this);
        setGravity(16);
        setOrientation(1);
        this.f74334a = (LinearLayout) findViewById(C8207R.id.overTimeLayout);
        this.f74335b = (LinearLayout) findViewById(C8207R.id.absentLayout);
        this.f74336c = (LinearLayout) findViewById(C8207R.id.lateLayout);
        this.f74337d = (LinearLayout) findViewById(C8207R.id.goOutLayout);
        this.f74338e = (LinearLayout) findViewById(C8207R.id.earlyLayout);
        this.f74339f = (LinearLayout) findViewById(C8207R.id.leaveLayout);
        this.f74340g = (ProgressBar) findViewById(C8207R.id.overTimePB);
        this.f74346m = (TextView) findViewById(C8207R.id.overTimeCountTv);
        this.f74341h = (ProgressBar) findViewById(C8207R.id.latePB);
        this.f74347n = (TextView) findViewById(C8207R.id.lateCountTv);
        this.f74342i = (ProgressBar) findViewById(C8207R.id.leaveEarlyPB);
        this.f74348o = (TextView) findViewById(C8207R.id.leaveEarlyCountTv);
        this.f74345l = (ProgressBar) findViewById(C8207R.id.absentPB);
        this.f74351r = (TextView) findViewById(C8207R.id.absentCountTv);
        this.f74343j = (ProgressBar) findViewById(C8207R.id.outPB);
        this.f74349p = (TextView) findViewById(C8207R.id.outCountTv);
        this.f74344k = (ProgressBar) findViewById(C8207R.id.leavePB);
        this.f74350q = (TextView) findViewById(C8207R.id.leaveCountTv);
        this.f74334a.setOnClickListener(this);
        this.f74339f.setOnClickListener(this);
        this.f74336c.setOnClickListener(this);
        this.f74337d.setOnClickListener(this);
        this.f74335b.setOnClickListener(this);
        this.f74338e.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (m79968f(v11)) {
            m79975m(m79969g(getContext().getResources().getString(C8207R.string.wf_overtime_statistics), 3));
        } else if (m79963a(v11)) {
            m79975m(m79969g(getContext().getResources().getString(C8207R.string.wf_absent_statistics), 7));
        } else if (m79966d(v11)) {
            m79971i(true);
        } else if (m79967e(v11)) {
            m79975m(m79969g(getContext().getResources().getString(C8207R.string.wf_leave_statistics), 1));
        } else if (m79964b(v11)) {
            m79971i(false);
        } else if (m79965c(v11)) {
            m79975m(m79969g(getContext().getResources().getString(C8207R.string.wf_out_statistics), 2));
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
