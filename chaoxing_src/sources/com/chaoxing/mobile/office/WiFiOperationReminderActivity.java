package com.chaoxing.mobile.office;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.apiresponse.PunchReminderInfo;
import com.chaoxing.mobile.office.bean.RemindConfig;
import com.chaoxing.mobile.office.bean.RemindInfo;
import com.chaoxing.mobile.office.bean.WeekBean;
import com.chaoxing.mobile.office.utils.AbstractViewOnClickListenerC20080b1;
import com.chaoxing.mobile.office.utils.C20074a;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.utils.C20149y1;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.pickerview.TextPickerView;
import com.chaoxing.pickerview.lib.WheelView;
import com.chaoxing.pickerview.view.C23500d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import sk.C40072k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiOperationReminderActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: r */
    public static final int f73016r = 4369;

    /* renamed from: s */
    public static final int f73017s = 1000;

    /* renamed from: a */
    public RelativeLayout f73018a;

    /* renamed from: b */
    public RelativeLayout f73019b;

    /* renamed from: c */
    public WheelView f73020c;

    /* renamed from: d */
    public WheelView f73021d;

    /* renamed from: e */
    public Button f73022e;

    /* renamed from: f */
    public int f73023f;

    /* renamed from: g */
    public int f73024g;

    /* renamed from: i */
    public TextView f73026i;

    /* renamed from: j */
    public TextView f73027j;

    /* renamed from: k */
    public String f73028k;

    /* renamed from: l */
    public String f73029l;

    /* renamed from: m */
    public TextView f73030m;

    /* renamed from: o */
    public String f73032o;

    /* renamed from: p */
    public int f73033p;

    /* renamed from: q */
    public PunchReminderInfo f73034q;

    /* renamed from: h */
    public final List<String> f73025h = new ArrayList();

    /* renamed from: n */
    public List<WeekBean> f73031n = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiOperationReminderActivity$a */
    public class C19815a implements C23500d.c {
        public C19815a() {
        }

        @Override // com.chaoxing.pickerview.view.C23500d.c
        /* renamed from: a */
        public void mo78337a(int min) {
            WiFiOperationReminderActivity.this.f73024g = min;
        }

        @Override // com.chaoxing.pickerview.view.C23500d.c
        /* renamed from: b */
        public void mo78338b(int hour) {
            WiFiOperationReminderActivity.this.f73023f = hour;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiOperationReminderActivity$b */
    public class C19816b extends AbstractViewOnClickListenerC20080b1 {
        public C19816b() {
        }

        @Override // com.chaoxing.mobile.office.utils.AbstractViewOnClickListenerC20080b1
        /* renamed from: a */
        public void mo78339a(View v11) {
            WiFiOperationReminderActivity.this.m78330b5();
        }
    }

    /* renamed from: h5 */
    private void m78328h5() {
        this.f73018a.setOnClickListener(this);
        this.f73019b.setOnClickListener(this);
        findViewById(C8207R.id.btnLeft).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.p2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiOperationReminderActivity.m78323U4(this.f73632a, view);
            }
        });
        this.f73022e.setOnClickListener(new C19816b());
    }

    /* renamed from: i5 */
    private void m78329i5() {
        this.f73030m = (TextView) findViewById(C8207R.id.tvTitle);
        getIntent().getLongExtra("remindId", 0L);
        this.f73034q = (PunchReminderInfo) getIntent().getParcelableExtra("remindInfo");
        this.f73028k = AccountManager.m97946E().m97969F().getPuid();
        this.f73027j = (TextView) findViewById(C8207R.id.repeatTv);
        this.f73026i = (TextView) findViewById(C8207R.id.remindTypeTv);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f73022e = button;
        button.setVisibility(0);
        this.f73022e.setText(getResources().getString(C8207R.string.commen_done));
        this.f73022e.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        this.f73018a = (RelativeLayout) findViewById(C8207R.id.reminderLayout);
        this.f73019b = (RelativeLayout) findViewById(C8207R.id.repeatLayout);
        this.f73020c = (WheelView) findViewById(C8207R.id.hour);
        this.f73021d = (WheelView) findViewById(C8207R.id.min);
    }

    private void initData() throws Resources.NotFoundException {
        C23500d c23500d = new C23500d(this.f73020c, this.f73021d);
        c23500d.m94516d(Boolean.FALSE);
        c23500d.m94523k(17);
        c23500d.m94524l(17);
        c23500d.m94528p(17);
        c23500d.m94518f(true);
        c23500d.m94525m("  ", " ");
        c23500d.m94530r(40);
        c23500d.m94531s(30);
        int[] iArrM79502s = C20143w1.m79502s();
        this.f73030m.setText(getResources().getString(C8207R.string.wifi_add_remind));
        this.f73029l = this.f73026i.getText().toString();
        this.f73032o = m78327e5().getResources().getString(C8207R.string.working_day_text);
        this.f73027j.setText(C20149y1.m79519c(m78327e5(), ""));
        if (this.f73034q != null) {
            this.f73030m.setText(getResources().getString(C8207R.string.wifi_edit_remind));
            String noticeName = this.f73034q.getNoticeName();
            this.f73029l = noticeName;
            this.f73026i.setText(noticeName);
            this.f73033p = !this.f73034q.getNoticeName().equals(m78327e5().getResources().getString(C8207R.string.punch_remind)) ? 1 : 0;
            this.f73032o = this.f73034q.getNoticeCycleConfig();
            this.f73027j.setText(C20149y1.m79519c(m78327e5(), this.f73034q.getNoticeCycleConfig()));
            String[] strArrSplit = this.f73034q.getNoticeTime().split(Constants.COLON_SEPARATOR);
            iArrM79502s[0] = Integer.parseInt(strArrSplit[0]);
            iArrM79502s[1] = Integer.parseInt(strArrSplit[1]);
        }
        int i11 = iArrM79502s[0];
        this.f73023f = i11;
        int i12 = iArrM79502s[1];
        this.f73024g = i12;
        c23500d.m94532t(i11, i12);
        c23500d.m94529q(new C19815a());
    }

    /* renamed from: f5 */
    public final List<String> m78332f5() {
        this.f73025h.clear();
        this.f73025h.add(getResources().getString(C8207R.string.punch_remind));
        this.f73025h.add(getResources().getString(C8207R.string.after_work_remind));
        return this.f73025h;
    }

    /* renamed from: g5 */
    public final void m78333g5() {
        Intent intent = new Intent(m78327e5(), (Class<?>) WiFiReminderCycleActivity.class);
        if (!C26117w.m106867s(this.f73032o) && C22766f.m91330a(this.f73031n)) {
            this.f73031n.clear();
            if (this.f73032o.equalsIgnoreCase(m78327e5().getResources().getString(C8207R.string.working_day_text))) {
                this.f73031n.addAll(C20149y1.m79518b(m78327e5()));
            } else if (this.f73032o.equalsIgnoreCase(m78327e5().getResources().getString(C8207R.string.every_day_text))) {
                this.f73031n.addAll(C20149y1.m79517a(m78327e5()));
            } else {
                this.f73031n.addAll(C20149y1.m79521e(m78327e5(), this.f73032o));
            }
        }
        intent.putParcelableArrayListExtra("selectList", (ArrayList) this.f73031n);
        startActivityForResult(intent, 4369);
    }

    /* renamed from: n5 */
    public final void m78336n5() {
        this.f73033p = (C26117w.m106865q(this.f73029l) || !this.f73029l.equals(m78327e5().getResources().getString(C8207R.string.punch_remind))) ? 1 : 0;
        new TextPickerView.C23488a(this, new TextPickerView.InterfaceC23489b() { // from class: com.chaoxing.mobile.office.q2
            @Override // com.chaoxing.pickerview.TextPickerView.InterfaceC23489b
            /* renamed from: a */
            public final void mo79086a(String str, int i11) {
                WiFiOperationReminderActivity.m78322T4(this.f73638a, str, i11);
            }
        }).m94310K(false).m94328c0(this.f73033p).m94320U(2.0f).m94311L(false).m94312M(false).m94314O(getResources().getColor(C8207R.color.chaoxing_blue)).m94324Y(getResources().getColor(C8207R.color.chaoxing_blue)).m94309J(17).m94329d0(m78332f5()).m94308I().m94443t();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78322T4(WiFiOperationReminderActivity wiFiOperationReminderActivity, String str, int i11) {
        int i12;
        wiFiOperationReminderActivity.getClass();
        if (!C26117w.m106865q(str)) {
            wiFiOperationReminderActivity.f73029l = str;
            if (!C26117w.m106865q(str) && wiFiOperationReminderActivity.f73029l.equals(wiFiOperationReminderActivity.m78327e5().getResources().getString(C8207R.string.punch_remind))) {
                i12 = 0;
            } else {
                i12 = 1;
            }
            wiFiOperationReminderActivity.f73033p = i12;
            wiFiOperationReminderActivity.f73026i.setText(wiFiOperationReminderActivity.f73029l);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m78323U4(WiFiOperationReminderActivity wiFiOperationReminderActivity, View view) {
        wiFiOperationReminderActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        wiFiOperationReminderActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b5 */
    public final void m78330b5() {
        PunchReminderInfo punchReminderInfoM78331c5 = m78331c5();
        Intent intent = new Intent();
        intent.putExtra("remindInfo", punchReminderInfoM78331c5);
        setResult(-1, intent);
        onBackPressed();
    }

    /* renamed from: c5 */
    public final PunchReminderInfo m78331c5() {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5), this.f73023f, this.f73024g, 0);
        PunchReminderInfo punchReminderInfo = new PunchReminderInfo();
        punchReminderInfo.setNoticeCycleConfig(this.f73032o);
        punchReminderInfo.setNoticeTime(C20143w1.m79500q(calendar2.getTimeInMillis()));
        punchReminderInfo.setNoticeName(this.f73026i.getText().toString());
        punchReminderInfo.setOpenStatus(1);
        return punchReminderInfo;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j5 */
    public final void m78334j5(RemindInfo remindInfo, RemindConfig remindConfig, String[] weekFlag) {
        if (remindInfo.getLooperType() != RemindInfo.Looper.EVERY_DAY.ordinal()) {
            if (weekFlag != null && weekFlag.length > 0) {
                for (int i11 = 0; i11 < weekFlag.length; i11++) {
                    if (i11 == 0) {
                        long remindId = remindInfo.getRemindId();
                        C20074a.m79198e(m78327e5(), Integer.parseInt(weekFlag[i11]), remindInfo);
                        remindConfig.setClockId1(remindId);
                    } else if (Integer.parseInt(weekFlag[i11]) == 2) {
                        long remindId2 = remindInfo.getRemindId() * 1000;
                        C20074a.m79199f(m78327e5(), Integer.parseInt(weekFlag[i11]), remindInfo.getRemindTime(), remindId2);
                        remindConfig.setClockId2(remindId2);
                    } else if (Integer.parseInt(weekFlag[i11]) == 3) {
                        long remindId3 = (remindInfo.getRemindId() * 1000) + 1;
                        C20074a.m79199f(m78327e5(), Integer.parseInt(weekFlag[i11]), remindInfo.getRemindTime(), remindId3);
                        remindConfig.setClockId3(remindId3);
                    } else if (Integer.parseInt(weekFlag[i11]) == 4) {
                        long remindId4 = (remindInfo.getRemindId() * 1000) + 2;
                        C20074a.m79199f(m78327e5(), Integer.parseInt(weekFlag[i11]), remindInfo.getRemindTime(), remindId4);
                        remindConfig.setClockId4(remindId4);
                    } else if (Integer.parseInt(weekFlag[i11]) == 5) {
                        long remindId5 = (remindInfo.getRemindId() * 1000) + 3;
                        C20074a.m79199f(m78327e5(), Integer.parseInt(weekFlag[i11]), remindInfo.getRemindTime(), remindId5);
                        remindConfig.setClockId5(remindId5);
                    } else if (Integer.parseInt(weekFlag[i11]) == 6) {
                        long remindId6 = (remindInfo.getRemindId() * 1000) + 4;
                        C20074a.m79199f(m78327e5(), Integer.parseInt(weekFlag[i11]), remindInfo.getRemindTime(), remindId6);
                        remindConfig.setClockId6(remindId6);
                    } else if (Integer.parseInt(weekFlag[i11]) == 7) {
                        long remindId7 = (remindInfo.getRemindId() * 1000) + 5;
                        C20074a.m79199f(m78327e5(), Integer.parseInt(weekFlag[i11]), remindInfo.getRemindTime(), remindId7);
                        remindConfig.setClockId7(remindId7);
                    }
                    C40072k.m162909d(m78327e5()).m162919k(remindConfig);
                }
            }
        } else {
            C20074a.m79198e(m78327e5(), 0, remindInfo);
            C40072k.m162909d(this).m162919k(remindConfig);
        }
        C40072k.m162909d(this).m162918j(remindInfo);
    }

    /* renamed from: l5 */
    public final void m78335l5(List<WeekBean> list) {
        if (C22766f.m91330a(list)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(list.get(i11).getName());
            sb3.append(list.get(i11).getWeekFlag());
            if (i11 != list.size() - 1) {
                sb2.append(",");
                sb3.append(",");
            }
        }
        if (list.size() == 7) {
            this.f73032o = getResources().getString(C8207R.string.every_day_text);
            this.f73027j.setText(getResources().getString(C8207R.string.every_day));
        } else if (sb3.toString().equalsIgnoreCase(getResources().getString(C8207R.string.working_day_text))) {
            this.f73032o = getResources().getString(C8207R.string.working_day_text);
            this.f73027j.setText(getResources().getString(C8207R.string.every_working_day));
        } else {
            this.f73032o = sb3.toString();
            this.f73027j.setText(sb2.toString());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 4369 && data != null) {
            ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectList");
            this.f73031n = parcelableArrayListExtra;
            if (!C22766f.m91330a(parcelableArrayListExtra)) {
                m78335l5(this.f73031n);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f73018a) {
            m78336n5();
        } else if (v11 == this.f73019b) {
            m78333g5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_wifi_operation_reminder);
        m78329i5();
        initData();
        m78328h5();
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

    /* renamed from: e5 */
    private Context m78327e5() {
        return this;
    }
}
