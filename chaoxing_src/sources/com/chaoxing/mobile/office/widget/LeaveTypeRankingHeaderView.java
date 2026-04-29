package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.LeaveTypeBean;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeaveTypeRankingHeaderView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f74148a;

    /* renamed from: b */
    public TextView f74149b;

    /* renamed from: c */
    public TextView f74150c;

    /* renamed from: d */
    public TextView f74151d;

    /* renamed from: e */
    public TextView f74152e;

    /* renamed from: f */
    public InterfaceC20170a f74153f;

    /* renamed from: g */
    public boolean f74154g;

    /* renamed from: h */
    public boolean f74155h;

    /* renamed from: i */
    public LeaveTypeGridLayout f74156i;

    /* renamed from: j */
    public View f74157j;

    /* renamed from: k */
    public RelativeLayout f74158k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.LeaveTypeRankingHeaderView$a */
    public interface InterfaceC20170a {
        /* renamed from: a */
        void mo78749a(boolean checkCount);

        /* renamed from: b */
        void mo78750b(boolean checkCount);
    }

    public LeaveTypeRankingHeaderView(Context context) {
        this(context, null);
    }

    public LeaveTypeRankingHeaderView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m79742a() {
        if (this.f74155h) {
            this.f74151d.setSelected(true);
            this.f74152e.setSelected(false);
        } else {
            this.f74151d.setSelected(false);
            this.f74152e.setSelected(true);
        }
        InterfaceC20170a interfaceC20170a = this.f74153f;
        if (interfaceC20170a != null) {
            interfaceC20170a.mo78749a(this.f74155h);
        }
    }

    /* renamed from: b */
    public final void m79743b() {
        if (this.f74154g) {
            this.f74150c.setSelected(false);
            this.f74149b.setSelected(true);
        } else {
            this.f74150c.setSelected(true);
            this.f74149b.setSelected(false);
        }
        InterfaceC20170a interfaceC20170a = this.f74153f;
        if (interfaceC20170a != null) {
            interfaceC20170a.mo78750b(this.f74154g);
        }
    }

    /* renamed from: d */
    public void m79745d(List<LeaveTypeBean> typeList, int type) {
        this.f74156i.m79740c(4).m79741d(typeList, type);
    }

    /* renamed from: e */
    public LeaveTypeRankingHeaderView m79746e(String text) {
        this.f74148a.setText(text);
        return this;
    }

    /* renamed from: f */
    public final void m79747f(int visible) {
        this.f74157j.setVisibility(visible);
        this.f74158k.setVisibility(visible);
    }

    public int getLeaveListType() {
        return !this.f74155h ? 1 : 0;
    }

    public int getLeaveType() {
        return !this.f74154g ? 1 : 0;
    }

    public void setOnSwitchCheckedListener(InterfaceC20170a onSwitchCheckedListener) {
        this.f74153f = onSwitchCheckedListener;
    }

    public LeaveTypeRankingHeaderView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m79744c();
    }

    /* renamed from: c */
    public final void m79744c() {
        View.inflate(getContext(), C8207R.layout.view_leave_type_ranking_header, this);
        this.f74151d = (TextView) findViewById(C8207R.id.leaveListCountTv);
        this.f74152e = (TextView) findViewById(C8207R.id.leaveListTimeTv);
        this.f74149b = (TextView) findViewById(C8207R.id.typeCountTv);
        this.f74150c = (TextView) findViewById(C8207R.id.typeTimeTv);
        this.f74148a = (TextView) findViewById(C8207R.id.dateTv);
        this.f74156i = (LeaveTypeGridLayout) findViewById(C8207R.id.typeInfoLayout);
        this.f74157j = findViewById(C8207R.id.divider);
        this.f74158k = (RelativeLayout) findViewById(C8207R.id.leaveListLayout);
        this.f74151d.setOnClickListener(this);
        this.f74152e.setOnClickListener(this);
        this.f74149b.setOnClickListener(this);
        this.f74150c.setOnClickListener(this);
        this.f74149b.performClick();
        this.f74151d.performClick();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f74151d) {
            this.f74155h = true;
            m79742a();
        } else if (v11 == this.f74152e) {
            this.f74155h = false;
            m79742a();
        } else if (v11 == this.f74149b) {
            this.f74154g = true;
            m79743b();
        } else if (v11 == this.f74150c) {
            this.f74154g = false;
            m79743b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
