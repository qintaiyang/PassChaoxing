package com.chaoxing.mobile.mobileoa.schedule.p237ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TodoHeaderView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public LinearLayout f61808a;

    public TodoHeaderView(Context context) {
        this(context, null);
    }

    public TodoHeaderView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public TodoHeaderView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m66929a();
    }

    /* renamed from: a */
    public final void m66929a() {
        View.inflate(getContext(), C8207R.layout.layout_todo_top_schedule, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.top_schedule);
        this.f61808a = linearLayout;
        linearLayout.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f61808a) {
            C22674c.m90872c(v11.getContext(), "日程", "https://office.chaoxing.com/front/apps/schedule/index");
            C24204b.m98703Y();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
