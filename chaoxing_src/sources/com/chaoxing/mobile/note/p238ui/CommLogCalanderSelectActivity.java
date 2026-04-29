package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.calendarview.CalendarPunchView;
import com.chaoxing.pickerview.TimePickerView;
import com.chaoxing.pickerview.view.C23499c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.AnalyticsConfig;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import p691jq.InterfaceC35180b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CommLogCalanderSelectActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f62688a;

    /* renamed from: b */
    public TextView f62689b;

    /* renamed from: c */
    public TextView f62690c;

    /* renamed from: d */
    public TextView f62691d;

    /* renamed from: e */
    public TextView f62692e;

    /* renamed from: f */
    public RelativeLayout f62693f;

    /* renamed from: g */
    public RelativeLayout f62694g;

    /* renamed from: h */
    public Date f62695h;

    /* renamed from: i */
    public Date f62696i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CommLogCalanderSelectActivity$a */
    public class C17466a implements C23499c.e {
        public C17466a() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CommLogCalanderSelectActivity$b */
    public class C17467b implements TimePickerView.InterfaceC23491b {

        /* renamed from: a */
        public final /* synthetic */ boolean f62698a;

        public C17467b(final boolean val$isStart) {
            this.f62698a = val$isStart;
        }

        @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
        /* renamed from: M */
        public void mo56619M(Date date, View v11) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
            if (this.f62698a) {
                CommLogCalanderSelectActivity.this.f62695h = date;
                CommLogCalanderSelectActivity.this.f62690c.setText(simpleDateFormat.format(date));
                CommLogCalanderSelectActivity.this.f62690c.setTextColor(-16737793);
            } else {
                CommLogCalanderSelectActivity.this.f62696i = date;
                CommLogCalanderSelectActivity.this.f62691d.setText(simpleDateFormat.format(date));
                CommLogCalanderSelectActivity.this.f62691d.setTextColor(-16737793);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CommLogCalanderSelectActivity$c */
    public class C17468c implements InterfaceC35180b {
        public C17468c() {
        }

        @Override // p691jq.InterfaceC35180b
        /* renamed from: a */
        public void mo68083a(Object o11) {
            if (CommLogCalanderSelectActivity.this.f62695h == null || CommLogCalanderSelectActivity.this.f62696i == null) {
                CommLogCalanderSelectActivity.this.f62692e.setClickable(false);
                CommLogCalanderSelectActivity.this.f62692e.setBackgroundResource(C8207R.drawable.bg_circular_bead_ffcdcdcd);
            } else {
                CommLogCalanderSelectActivity.this.f62692e.setClickable(true);
                CommLogCalanderSelectActivity.this.f62692e.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
            }
        }
    }

    private void initView() {
        this.f62688a = (ImageView) findViewById(C8207R.id.iv_back);
        this.f62689b = (TextView) findViewById(C8207R.id.tv_title);
        this.f62690c = (TextView) findViewById(C8207R.id.tv_startTime);
        this.f62691d = (TextView) findViewById(C8207R.id.tv_endTime);
        this.f62692e = (TextView) findViewById(C8207R.id.tv_ok);
        this.f62693f = (RelativeLayout) findViewById(C8207R.id.rl_start);
        this.f62694g = (RelativeLayout) findViewById(C8207R.id.rl_end);
        this.f62688a.setOnClickListener(this);
        this.f62692e.setOnClickListener(this);
        this.f62693f.setOnClickListener(this);
        this.f62694g.setOnClickListener(this);
        this.f62692e.setClickable(false);
        this.f62692e.setBackgroundResource(C8207R.drawable.bg_circular_bead_ffcdcdcd);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m68082e5(boolean isStart) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.set(CalendarPunchView.f73522u, 0, 1);
        if (isStart) {
            Date date = this.f62696i;
            if (date != null) {
                calendar2.setTime(date);
            }
        } else {
            Date date2 = this.f62695h;
            if (date2 != null) {
                calendar.setTime(date2);
            }
        }
        TimePickerView timePickerViewM94380M = new TimePickerView.C23490a(this, new C17467b(isStart)).m94382O(true).m94397d0(calendar, calendar2).m94389V(calendar2).m94383P(false).m94382O(false).m94384Q(false).m94381N(17).m94407n0(getResources().getString(C8207R.string.choose_year)).m94405l0(getResources().getColor(C8207R.color.color_333333)).m94408o0(TimePickerView.Type.YEAR_MONTH_DAY).m94386S(getResources().getColor(C8207R.color.chaoxing_blue)).m94400g0(getResources().getColor(C8207R.color.chaoxing_blue)).m94395b0(new C17466a()).m94380M();
        timePickerViewM94380M.m94441r(new C17468c());
        timePickerViewM94380M.m94443t();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f62688a) {
            finish();
        } else if (v11 == this.f62693f) {
            m68082e5(true);
        } else if (v11 == this.f62694g) {
            m68082e5(false);
        } else if (v11 == this.f62692e) {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putSerializable(AnalyticsConfig.RTD_START_TIME, this.f62695h);
            extras.putSerializable("endTime", this.f62696i);
            Intent intent = new Intent(this, (Class<?>) ShareCommonLogListActivity.class);
            intent.putExtras(extras);
            startActivity(intent);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_commonlog_calander_select);
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
