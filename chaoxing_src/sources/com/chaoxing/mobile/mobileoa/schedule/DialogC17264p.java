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
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC17264p extends Dialog implements View.OnClickListener {

    /* renamed from: A */
    public CheckBox f61737A;

    /* renamed from: a */
    public Context f61738a;

    /* renamed from: b */
    public a f61739b;

    /* renamed from: c */
    public TextView f61740c;

    /* renamed from: d */
    public TextView f61741d;

    /* renamed from: e */
    public TextView f61742e;

    /* renamed from: f */
    public TextView f61743f;

    /* renamed from: g */
    public TextView f61744g;

    /* renamed from: h */
    public TextView f61745h;

    /* renamed from: i */
    public TextView f61746i;

    /* renamed from: j */
    public TextView f61747j;

    /* renamed from: k */
    public TextView f61748k;

    /* renamed from: l */
    public LinearLayout f61749l;

    /* renamed from: m */
    public LinearLayout f61750m;

    /* renamed from: n */
    public LinearLayout f61751n;

    /* renamed from: o */
    public LinearLayout f61752o;

    /* renamed from: p */
    public LinearLayout f61753p;

    /* renamed from: q */
    public LinearLayout f61754q;

    /* renamed from: r */
    public LinearLayout f61755r;

    /* renamed from: s */
    public LinearLayout f61756s;

    /* renamed from: t */
    public CheckBox f61757t;

    /* renamed from: u */
    public CheckBox f61758u;

    /* renamed from: v */
    public CheckBox f61759v;

    /* renamed from: w */
    public CheckBox f61760w;

    /* renamed from: x */
    public CheckBox f61761x;

    /* renamed from: y */
    public CheckBox f61762y;

    /* renamed from: z */
    public CheckBox f61763z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.p$a */
    public interface a {
        /* renamed from: a */
        void mo66860a(boolean remindState, long remindTime);
    }

    public DialogC17264p(Context context) {
        this(context, C8207R.style.schedule_common_dialog_style);
    }

    public DialogC17264p(Context context, int themeResId) {
        super(context, themeResId);
        this.f61738a = context;
    }

    /* renamed from: a */
    public void m66884a() {
        View viewInflate = LayoutInflater.from(this.f61738a).inflate(C8207R.layout.dialog_schedule_remind_time_picker, (ViewGroup) null);
        setContentView(viewInflate);
        m66885b(viewInflate);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setGravity(17);
        attributes.width = -2;
        attributes.height = -2;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
    }

    /* renamed from: b */
    public void m66885b(View view) {
        this.f61740c = (TextView) view.findViewById(C8207R.id.dialog_remind_back);
        this.f61742e = (TextView) view.findViewById(C8207R.id.zhunshi_remind);
        this.f61743f = (TextView) view.findViewById(C8207R.id.two_min_remind);
        this.f61744g = (TextView) view.findViewById(C8207R.id.five_min_remind);
        this.f61745h = (TextView) view.findViewById(C8207R.id.thirty_min_remind);
        this.f61746i = (TextView) view.findViewById(C8207R.id.one_hour_remind);
        this.f61741d = (TextView) view.findViewById(C8207R.id.no_schedule_remind);
        this.f61747j = (TextView) view.findViewById(C8207R.id.one_day_remind);
        this.f61748k = (TextView) view.findViewById(C8207R.id.two_day_remind);
        this.f61749l = (LinearLayout) view.findViewById(C8207R.id.ll_no_remind);
        this.f61750m = (LinearLayout) view.findViewById(C8207R.id.ll_zhunshi_remind);
        this.f61751n = (LinearLayout) view.findViewById(C8207R.id.ll_2_min_remind);
        this.f61752o = (LinearLayout) view.findViewById(C8207R.id.ll_5_min_remind);
        this.f61753p = (LinearLayout) view.findViewById(C8207R.id.ll_30_min_remind);
        this.f61754q = (LinearLayout) view.findViewById(C8207R.id.ll_one_hour_remind);
        this.f61755r = (LinearLayout) view.findViewById(C8207R.id.ll_one_day_remind);
        this.f61756s = (LinearLayout) view.findViewById(C8207R.id.ll_two_day_remind);
        this.f61757t = (CheckBox) view.findViewById(C8207R.id.cb_no_remind);
        this.f61758u = (CheckBox) view.findViewById(C8207R.id.cb_zhunshi);
        this.f61759v = (CheckBox) view.findViewById(C8207R.id.cb_2_min);
        this.f61760w = (CheckBox) view.findViewById(C8207R.id.cb_5_min);
        this.f61761x = (CheckBox) view.findViewById(C8207R.id.cb_30_min);
        this.f61762y = (CheckBox) view.findViewById(C8207R.id.cb_one_hour);
        this.f61763z = (CheckBox) view.findViewById(C8207R.id.cb_one_day);
        this.f61737A = (CheckBox) view.findViewById(C8207R.id.cb_two_day);
        this.f61740c.setOnClickListener(this);
        this.f61749l.setOnClickListener(this);
        this.f61750m.setOnClickListener(this);
        this.f61751n.setOnClickListener(this);
        this.f61752o.setOnClickListener(this);
        this.f61753p.setOnClickListener(this);
        this.f61754q.setOnClickListener(this);
        this.f61755r.setOnClickListener(this);
        this.f61756s.setOnClickListener(this);
    }

    /* renamed from: c */
    public void m66886c(long remindTime) {
        this.f61757t.setChecked(-1 == remindTime);
        this.f61758u.setChecked(0 == remindTime);
        this.f61759v.setChecked(120000 == remindTime);
        this.f61760w.setChecked(300000 == remindTime);
        this.f61761x.setChecked(1800000 == remindTime);
        this.f61762y.setChecked(3600000 == remindTime);
        this.f61763z.setChecked(86400000 == remindTime);
        this.f61737A.setChecked(172800000 == remindTime);
    }

    /* renamed from: d */
    public void m66887d(a remindTimeOKListener) {
        this.f61739b = remindTimeOKListener;
    }

    /* renamed from: e */
    public void m66888e(long duringTime) {
        m66886c(duringTime);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 != C8207R.id.dialog_remind_back) {
            if (id2 == C8207R.id.ll_no_remind) {
                this.f61739b.mo66860a(false, -1L);
                m66886c(-1L);
            } else if (id2 == C8207R.id.ll_zhunshi_remind) {
                this.f61739b.mo66860a(true, 0L);
                m66886c(0L);
            } else if (id2 == C8207R.id.ll_2_min_remind) {
                this.f61739b.mo66860a(true, 120000L);
                m66886c(120000L);
            } else if (id2 == C8207R.id.ll_5_min_remind) {
                this.f61739b.mo66860a(true, 300000L);
                m66886c(300000L);
            } else if (id2 == C8207R.id.ll_30_min_remind) {
                this.f61739b.mo66860a(true, 1800000L);
                m66886c(1800000L);
            } else if (id2 == C8207R.id.ll_one_hour_remind) {
                this.f61739b.mo66860a(true, 3600000L);
                m66886c(3600000L);
            } else if (id2 == C8207R.id.ll_one_day_remind) {
                this.f61739b.mo66860a(true, 86400000L);
                m66886c(86400000L);
            } else if (id2 == C8207R.id.ll_two_day_remind) {
                this.f61739b.mo66860a(true, 172800000L);
                m66886c(172800000L);
            }
        }
        dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m66884a();
    }
}
