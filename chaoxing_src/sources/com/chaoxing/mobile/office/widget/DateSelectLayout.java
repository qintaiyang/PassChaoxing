package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.calendarview.CalendarPunchView;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.utils.C20149y1;
import com.chaoxing.pickerview.TimePickerView;
import com.chaoxing.pickerview.view.C23499c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DateSelectLayout extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f74119a;

    /* renamed from: b */
    public Date f74120b;

    /* renamed from: c */
    public InterfaceC20168b f74121c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.DateSelectLayout$a */
    public class C20167a implements C23499c.e {
        public C20167a() {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: a */
        public void mo56616a(int month) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: b */
        public void mo56617b(int year) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: c */
        public void mo56618c(int day) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.DateSelectLayout$b */
    public interface InterfaceC20168b {
        /* renamed from: a */
        void m79718a(Date date);
    }

    public DateSelectLayout(Context context) {
        this(context, null);
    }

    public DateSelectLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public static /* synthetic */ void m79713a(DateSelectLayout dateSelectLayout, Date date, View view) {
        dateSelectLayout.f74120b = date;
        if (C20143w1.m79483F(date.getTime())) {
            dateSelectLayout.m79716d();
        } else {
            dateSelectLayout.setText(date);
        }
        InterfaceC20168b interfaceC20168b = dateSelectLayout.f74121c;
        if (interfaceC20168b != null) {
            interfaceC20168b.m79718a(date);
        }
    }

    /* renamed from: b */
    public final String m79714b(Date date) {
        return new SimpleDateFormat("yyyy.MM.dd").format(date);
    }

    /* renamed from: d */
    public void m79716d() {
        this.f74119a.setText(String.format(getResources().getString(C8207R.string.ds_select_time), m79714b(this.f74120b)));
    }

    public Date getSelectDate() {
        return this.f74120b;
    }

    public void setDateSelectListener(InterfaceC20168b onDateSelectListener) {
        this.f74121c = onDateSelectListener;
    }

    public void setText(Date date) {
        this.f74119a.setText(String.format(Locale.getDefault(), "%s %s", C20149y1.m79520d(C20143w1.m79480C(date.getTime())), m79714b(date)));
    }

    public DateSelectLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m79715c();
    }

    /* renamed from: c */
    public final void m79715c() {
        View.inflate(getContext(), C8207R.layout.item_date_select, this);
        setGravity(16);
        TextView textView = (TextView) findViewById(C8207R.id.chooseDateTv);
        this.f74119a = textView;
        textView.setOnClickListener(this);
        this.f74120b = new Date();
    }

    /* renamed from: e */
    public final void m79717e() {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5));
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(CalendarPunchView.f73522u, 7, 8);
        new TimePickerView.C23490a(getContext(), new TimePickerView.InterfaceC23491b() { // from class: com.chaoxing.mobile.office.widget.z
            @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
            /* renamed from: M */
            public final void mo56619M(Date date, View view) {
                DateSelectLayout.m79713a(this.f74603a, date, view);
            }
        }).m94382O(true).m94397d0(calendar3, calendar2).m94389V(calendar).m94383P(false).m94382O(false).m94384Q(false).m94381N(17).m94407n0(getResources().getString(C8207R.string.choose_date)).m94405l0(getResources().getColor(C8207R.color.color_333333)).m94408o0(TimePickerView.Type.YEAR_MONTH_DAY).m94386S(getResources().getColor(C8207R.color.chaoxing_blue)).m94400g0(getResources().getColor(C8207R.color.chaoxing_blue)).m94395b0(new C20167a()).m94380M().m94443t();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f74119a) {
            m79717e();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
