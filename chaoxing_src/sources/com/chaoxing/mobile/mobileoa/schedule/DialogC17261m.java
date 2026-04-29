package com.chaoxing.mobile.mobileoa.schedule;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.TimePicker;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC17261m extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public Context f61710a;

    /* renamed from: b */
    public TimePicker f61711b;

    /* renamed from: c */
    public TextView f61712c;

    /* renamed from: d */
    public TextView f61713d;

    /* renamed from: e */
    public long f61714e;

    /* renamed from: f */
    public TextView f61715f;

    /* renamed from: g */
    public a f61716g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.m$a */
    public interface a {
        /* renamed from: B1 */
        void mo56730B1(int hour, int minute);
    }

    public DialogC17261m(Context context) {
        this(context, C8207R.style.schedule_calendar_happen_time_dialog_style);
    }

    public DialogC17261m(Context context, int themeResId) {
        super(context, themeResId);
        this.f61710a = context;
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.dialog_schedule_happen_time_picker, (ViewGroup) null);
        requestWindowFeature(1);
        setContentView(viewInflate);
        m66870b(viewInflate, 0);
    }

    /* renamed from: b */
    public void m66870b(View view, int type) {
        if (type != 0) {
            TextView textView = (TextView) view.findViewById(C8207R.id.tvtoptimetext);
            this.f61715f = textView;
            if (type == 1) {
                textView.setText(getContext().getString(C8207R.string.start_week_date_time));
            } else {
                textView.setText(getContext().getString(C8207R.string.end_week_date_time));
            }
        }
        this.f61713d = (TextView) view.findViewById(C8207R.id.dialog_happen_time_back);
        this.f61711b = (TimePicker) view.findViewById(C8207R.id.schedule_happen_time_picker);
        this.f61712c = (TextView) view.findViewById(C8207R.id.happen_time_ok);
        this.f61711b.setIs24HourView(Boolean.TRUE);
        this.f61713d.setOnClickListener(this);
        this.f61712c.setOnClickListener(this);
    }

    /* renamed from: c */
    public void m66871c(a happenTimeOkListener) {
        this.f61716g = happenTimeOkListener;
    }

    /* renamed from: d */
    public void m66872d(int hour, int minute) {
        this.f61711b.setCurrentHour(Integer.valueOf(hour));
        this.f61711b.setCurrentMinute(Integer.valueOf(minute));
    }

    /* renamed from: a */
    public void m66869a() {
        Window window = getWindow();
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.dialog_happen_time_back) {
            dismiss();
        } else if (id2 == C8207R.id.happen_time_ok) {
            this.f61716g.mo56730B1(this.f61711b.getCurrentHour().intValue(), this.f61711b.getCurrentMinute().intValue());
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m66869a();
    }

    public DialogC17261m(Context context, int themeResId, int type) {
        super(context, themeResId);
        this.f61710a = context;
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.dialog_schedule_happen_time_picker_check, (ViewGroup) null);
        requestWindowFeature(1);
        setContentView(viewInflate);
        m66870b(viewInflate, type);
    }
}
