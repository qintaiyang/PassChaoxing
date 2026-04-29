package com.chaoxing.mobile.mobileoa.schedule;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC17263o extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public Context f61729a;

    /* renamed from: b */
    public a f61730b;

    /* renamed from: c */
    public CheckBox f61731c;

    /* renamed from: d */
    public CheckBox f61732d;

    /* renamed from: e */
    public CheckBox f61733e;

    /* renamed from: f */
    public TextView f61734f;

    /* renamed from: g */
    public TextView f61735g;

    /* renamed from: h */
    public int f61736h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.o$a */
    public interface a {
        /* renamed from: k1 */
        void mo66737k1(int priority);
    }

    public DialogC17263o(Context context) {
        this(context, C8207R.style.schedule_common_dialog_style);
    }

    public DialogC17263o(Context context, int themeResId) {
        super(context, themeResId);
        this.f61729a = context;
    }

    /* renamed from: a */
    public void m66880a() {
        View viewInflate = LayoutInflater.from(this.f61729a).inflate(C8207R.layout.dialog_schedule_priority_check_layout, (ViewGroup) null);
        setContentView(viewInflate);
        m66881b(viewInflate);
        Window window = getWindow();
        window.setGravity(17);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
    }

    /* renamed from: b */
    public void m66881b(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rl_priority_high);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C8207R.id.rl_priority_mid);
        RelativeLayout relativeLayout3 = (RelativeLayout) view.findViewById(C8207R.id.rl_priority_no);
        this.f61731c = (CheckBox) view.findViewById(C8207R.id.priority_high_cb);
        this.f61732d = (CheckBox) view.findViewById(C8207R.id.priority_mid_cb);
        this.f61733e = (CheckBox) view.findViewById(C8207R.id.priority_no_cb);
        this.f61734f = (TextView) view.findViewById(C8207R.id.set_priority_cancle);
        this.f61735g = (TextView) view.findViewById(C8207R.id.set_priority_done);
        relativeLayout.setOnClickListener(this);
        relativeLayout2.setOnClickListener(this);
        relativeLayout3.setOnClickListener(this);
        this.f61734f.setOnClickListener(this);
        this.f61735g.setOnClickListener(this);
    }

    /* renamed from: c */
    public void m66882c(int checkedpriority) {
        this.f61736h = checkedpriority;
        if (checkedpriority == 0) {
            this.f61733e.setChecked(true);
        } else if (checkedpriority == 1) {
            this.f61732d.setChecked(true);
        } else {
            this.f61731c.setChecked(true);
        }
    }

    /* renamed from: d */
    public void m66883d(a priorityCheckedListener) {
        this.f61730b = priorityCheckedListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.rl_priority_high) {
            this.f61731c.setChecked(true);
            this.f61732d.setChecked(false);
            this.f61733e.setChecked(false);
            this.f61730b.mo66737k1(2);
        } else if (id2 == C8207R.id.rl_priority_mid) {
            this.f61732d.setChecked(true);
            this.f61731c.setChecked(false);
            this.f61733e.setChecked(false);
            this.f61730b.mo66737k1(1);
        } else if (id2 == C8207R.id.rl_priority_no) {
            this.f61733e.setChecked(true);
            this.f61732d.setChecked(false);
            this.f61731c.setChecked(false);
            this.f61730b.mo66737k1(0);
        } else if (id2 == C8207R.id.set_priority_cancle) {
            dismiss();
        } else if (id2 == C8207R.id.set_priority_done) {
            this.f61730b.mo66737k1(this.f61736h);
            dismiss();
        }
        dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m66880a();
    }
}
