package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.bean.CountDateBean;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.widget.AttendanceGroupSelectLayout;
import com.chaoxing.mobile.util.C22766f;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MSHeaderView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public LinearLayout f74159a;

    /* renamed from: b */
    public LinearLayout f74160b;

    /* renamed from: c */
    public MonthlyStatisticsHistogramView f74161c;

    /* renamed from: d */
    public MSHorizontalScrollView f74162d;

    /* renamed from: e */
    public AttendanceGroupSelectLayout f74163e;

    /* renamed from: f */
    public TextView f74164f;

    /* renamed from: g */
    public TextView f74165g;

    /* renamed from: h */
    public TextView f74166h;

    /* renamed from: i */
    public int f74167i;

    /* renamed from: j */
    public int f74168j;

    /* renamed from: k */
    public InterfaceC20171a f74169k;

    /* renamed from: l */
    public final ArrayList<HashMap<String, Object>> f74170l;

    /* renamed from: m */
    public long f74171m;

    /* renamed from: n */
    public int f74172n;

    /* renamed from: o */
    public ImageView f74173o;

    /* renamed from: p */
    public boolean f74174p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.MSHeaderView$a */
    public interface InterfaceC20171a {
        /* renamed from: a */
        void mo79759a(long date);
    }

    public MSHeaderView(Context context) {
        this(context, null);
    }

    public MSHeaderView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m79748a(boolean next) {
        if (next) {
            int i11 = this.f74167i;
            if (i11 + 1 <= 12) {
                this.f74167i = i11 + 1;
                return;
            } else {
                this.f74167i = 1;
                this.f74168j++;
                return;
            }
        }
        int i12 = this.f74167i;
        if (i12 - 1 > 0) {
            this.f74167i = i12 - 1;
        } else {
            this.f74167i = 12;
            this.f74168j--;
        }
    }

    /* renamed from: c */
    public void m79750c() {
        this.f74163e.setVisibility(8);
        setGroupId(-1);
    }

    /* renamed from: e */
    public void m79752e(List<CountDateBean> list) {
        this.f74170l.clear();
        int i11 = 0;
        while (i11 < this.f74172n) {
            HashMap<String, Object> map = new HashMap<>();
            i11++;
            map.put("x_position", Integer.valueOf(i11));
            map.put("value", 0);
            this.f74170l.add(map);
        }
        if (!C22766f.m91330a(list)) {
            for (int i12 = 0; i12 < list.size(); i12++) {
                CountDateBean countDateBean = list.get(i12);
                int iM79749b = m79749b(countDateBean.getDate());
                int count = countDateBean.getCount();
                int i13 = 0;
                while (i13 < this.f74172n) {
                    int i14 = i13 + 1;
                    if (iM79749b == i14) {
                        this.f74170l.get(i13).put("value", Integer.valueOf(count));
                    }
                    i13 = i14;
                }
            }
        }
        this.f74161c.m79784m(this.f74162d, this.f74174p);
        this.f74161c.m79783l(this.f74170l, this.f74160b, this.f74159a);
    }

    /* renamed from: f */
    public final void m79753f(int visible) {
        this.f74166h.setVisibility(visible);
        this.f74173o.setVisibility(visible);
    }

    /* renamed from: g */
    public void m79754g(int id2, String name, List<AttendanceRules> list) {
        this.f74163e.setVisibility(0);
        this.f74163e.m79639b(id2, name, list);
        setGroupId(id2);
    }

    public long getDateTime() {
        return this.f74171m;
    }

    public int getDepartmentID() {
        return this.f74163e.getAttendanceGroupID();
    }

    /* renamed from: h */
    public MSHeaderView m79755h(int id2) {
        this.f74163e.setAttendanceGroupID(id2);
        return this;
    }

    /* renamed from: i */
    public MSHeaderView m79756i(String name) {
        this.f74163e.setAttendanceGroupName(name);
        return this;
    }

    /* renamed from: j */
    public MSHeaderView m79757j(InterfaceC20171a onDateChangedListener) {
        this.f74169k = onDateChangedListener;
        return this;
    }

    public void setGroupId(int id2) {
        this.f74163e.setAttendanceGroupID(id2);
    }

    public void setOnAttendanceGroupSelectListener(AttendanceGroupSelectLayout.InterfaceC20161a onAttendanceGroupSelectListener) {
        this.f74163e.setOnAttendanceGroupSelectListener(onAttendanceGroupSelectListener);
    }

    public MSHeaderView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74170l = new ArrayList<>();
        m79751d();
    }

    /* renamed from: b */
    public int m79749b(String date) {
        if (C26117w.m106867s(date)) {
            return -1;
        }
        return Integer.parseInt(date.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[2]);
    }

    /* renamed from: d */
    public final void m79751d() {
        View.inflate(getContext(), C8207R.layout.view_monthly_statistics_header, this);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f74173o = (ImageView) findViewById(C8207R.id.ivMaskRight);
        this.f74166h = (TextView) findViewById(C8207R.id.nextDateTv);
        this.f74164f = (TextView) findViewById(C8207R.id.currentDateTv);
        this.f74165g = (TextView) findViewById(C8207R.id.preDateTv);
        this.f74159a = (LinearLayout) findViewById(C8207R.id.yAxisParent);
        this.f74160b = (LinearLayout) findViewById(C8207R.id.yAxisTextLayout);
        this.f74162d = (MSHorizontalScrollView) findViewById(C8207R.id.histogramScrollView);
        this.f74161c = (MonthlyStatisticsHistogramView) findViewById(C8207R.id.monthly_statistics_histogram_view);
        this.f74163e = (AttendanceGroupSelectLayout) findViewById(C8207R.id.attendanceGroupSelectLayout);
        this.f74166h.setOnClickListener(this);
        this.f74164f.setOnClickListener(this);
        this.f74165g.setOnClickListener(this);
        m79758k(true, false);
    }

    /* renamed from: k */
    public final void m79758k(boolean today, boolean next) {
        Calendar calendar = Calendar.getInstance();
        boolean z11 = true;
        if (today) {
            this.f74167i = calendar.get(2) + 1;
            this.f74168j = calendar.get(1);
        } else {
            m79748a(next);
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(this.f74168j, this.f74167i - 1, 1);
        int i11 = 0;
        if (calendar2.get(2) + 1 != calendar.get(2) + 1 || calendar.get(1) != calendar2.get(1)) {
            z11 = false;
        }
        this.f74174p = z11;
        if (z11) {
            i11 = 8;
        }
        m79753f(i11);
        this.f74164f.setText(C20143w1.m79509z(calendar2.getTimeInMillis()));
        this.f74165g.setText(C20143w1.m79506w(getContext(), calendar2));
        this.f74166h.setText(C20143w1.m79505v(getContext(), calendar2));
        this.f74171m = calendar2.getTimeInMillis();
        this.f74172n = calendar2.getActualMaximum(5);
        InterfaceC20171a interfaceC20171a = this.f74169k;
        if (interfaceC20171a != null) {
            interfaceC20171a.mo79759a(this.f74171m);
        }
        m79752e(null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f74164f) {
            m79758k(true, false);
        } else if (v11 == this.f74165g) {
            m79758k(false, false);
        } else if (v11 == this.f74166h) {
            m79758k(false, true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
