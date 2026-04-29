package com.chaoxing.mobile.chat.p217ui.picker;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.NonNull;
import com.chaoxing.core.widget.BaseDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.picker.CalendarView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Calendar;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DatePickerDialog extends BaseDialog implements View.OnClickListener {

    /* renamed from: b */
    public Context f33265b;

    /* renamed from: c */
    public CalendarView f33266c;

    /* renamed from: d */
    public View f33267d;

    /* renamed from: e */
    public long f33268e;

    /* renamed from: f */
    public long f33269f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.picker.DatePickerDialog$a */
    public class C9947a implements CalendarView.InterfaceC9946b {
        public C9947a() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.picker.CalendarView.InterfaceC9946b
        /* renamed from: a */
        public void mo38061a(Date startDate, Date endDate) {
            DatePickerDialog.this.f33268e = startDate == null ? 0L : startDate.getTime();
            if (endDate == null) {
                DatePickerDialog.this.f33269f = 0L;
            } else {
                DatePickerDialog.this.m38066f(endDate);
            }
        }
    }

    public DatePickerDialog(@NonNull Context context) {
        super(context, C8207R.style.bottom_dialog_style);
        this.f33265b = context;
        m38065e();
    }

    /* renamed from: c */
    public long m38063c() {
        return this.f33269f;
    }

    /* renamed from: d */
    public long m38064d() {
        return this.f33268e;
    }

    /* renamed from: e */
    public final void m38065e() {
        setContentView(LayoutInflater.from(this.f33265b).inflate(C8207R.layout.dialog_date_picker, (ViewGroup) null));
        this.f33266c = (CalendarView) findViewById(C8207R.id.calendarList);
        View viewFindViewById = findViewById(C8207R.id.cancel);
        this.f33267d = findViewById(C8207R.id.f26740ok);
        viewFindViewById.setOnClickListener(this);
        this.f33267d.setOnClickListener(this);
        this.f33266c.setOnDateSelected(new C9947a());
    }

    /* renamed from: g */
    public DatePickerDialog m38067g(View.OnClickListener positiveListener) {
        View view = this.f33267d;
        if (view != null) {
            view.setOnClickListener(positiveListener);
        }
        return this;
    }

    /* renamed from: h */
    public DatePickerDialog m38068h(Date start, Date end) {
        CalendarView calendarView = this.f33266c;
        if (calendarView != null) {
            calendarView.m38055n(start, end);
        }
        return this;
    }

    /* renamed from: f */
    public final void m38066f(Date endDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(endDate);
        calendar.add(10, 23);
        calendar.add(12, 59);
        calendar.add(13, 59);
        calendar.add(14, 999);
        this.f33269f = calendar.getTimeInMillis();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.cancel || view.getId() == C8207R.id.f26740ok) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            int i11 = Build.VERSION.SDK_INT;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (i11 < 23) {
                window.addFlags(67108864);
            }
            window.setLayout(-1, -1);
        }
    }
}
