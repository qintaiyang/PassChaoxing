package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.bean.NoticeRemindInfo;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.chaoxing.pickerview.TimePickerView;
import com.fanzhou.C25727R;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import lr.ViewOnClickListenerC37550a;
import nr.C37996a;
import nr.C37997b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeRemindInfoActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: J */
    public static final String f70863J = "NoticeRemindInfoActivity";

    /* renamed from: A */
    public Date f70864A;

    /* renamed from: B */
    public Date f70865B;

    /* renamed from: C */
    public NoticeSendAuthInfo f70866C;

    /* renamed from: D */
    public long f70867D;

    /* renamed from: F */
    public int f70869F;

    /* renamed from: G */
    public NoticeRemindInfo f70870G;

    /* renamed from: a */
    public LinearLayout f70873a;

    /* renamed from: b */
    public RelativeLayout f70874b;

    /* renamed from: c */
    public SwitchButton f70875c;

    /* renamed from: d */
    public RelativeLayout f70876d;

    /* renamed from: e */
    public TextView f70877e;

    /* renamed from: f */
    public RelativeLayout f70878f;

    /* renamed from: g */
    public SwitchButton f70879g;

    /* renamed from: h */
    public RelativeLayout f70880h;

    /* renamed from: i */
    public TextView f70881i;

    /* renamed from: j */
    public RelativeLayout f70882j;

    /* renamed from: k */
    public SwitchButton f70883k;

    /* renamed from: l */
    public RelativeLayout f70884l;

    /* renamed from: m */
    public TextView f70885m;

    /* renamed from: n */
    public RelativeLayout f70886n;

    /* renamed from: o */
    public SwitchButton f70887o;

    /* renamed from: p */
    public RelativeLayout f70888p;

    /* renamed from: q */
    public TextView f70889q;

    /* renamed from: r */
    public RelativeLayout f70890r;

    /* renamed from: s */
    public SwitchButton f70891s;

    /* renamed from: t */
    public RelativeLayout f70892t;

    /* renamed from: u */
    public TextView f70893u;

    /* renamed from: v */
    public TextView f70894v;

    /* renamed from: w */
    public TextView f70895w;

    /* renamed from: x */
    public Date f70896x;

    /* renamed from: y */
    public Date f70897y;

    /* renamed from: z */
    public Date f70898z;

    /* renamed from: E */
    public final long f70868E = 1200000;

    /* renamed from: H */
    public CompoundButton.OnCheckedChangeListener f70871H = new C19373a();

    /* renamed from: I */
    public CToolbar.InterfaceC8173c f70872I = new C19374b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeRemindInfoActivity$a */
    public class C19373a implements CompoundButton.OnCheckedChangeListener {
        public C19373a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            int id2 = buttonView.getId();
            int i11 = 8;
            if (id2 == C8207R.id.cb_email_remind) {
                RelativeLayout relativeLayout = NoticeRemindInfoActivity.this.f70876d;
                if (isChecked) {
                    i11 = 0;
                }
                relativeLayout.setVisibility(i11);
                NoticeRemindInfoActivity noticeRemindInfoActivity = NoticeRemindInfoActivity.this;
                noticeRemindInfoActivity.f70896x = noticeRemindInfoActivity.m76315E5(noticeRemindInfoActivity.f70896x);
                NoticeRemindInfoActivity noticeRemindInfoActivity2 = NoticeRemindInfoActivity.this;
                noticeRemindInfoActivity2.m76318I5(noticeRemindInfoActivity2.f70877e, NoticeRemindInfoActivity.this.f70896x);
                return;
            }
            if (id2 == C8207R.id.cb_sms_remind) {
                RelativeLayout relativeLayout2 = NoticeRemindInfoActivity.this.f70880h;
                if (isChecked) {
                    i11 = 0;
                }
                relativeLayout2.setVisibility(i11);
                NoticeRemindInfoActivity noticeRemindInfoActivity3 = NoticeRemindInfoActivity.this;
                noticeRemindInfoActivity3.f70897y = noticeRemindInfoActivity3.m76315E5(noticeRemindInfoActivity3.f70897y);
                NoticeRemindInfoActivity noticeRemindInfoActivity4 = NoticeRemindInfoActivity.this;
                noticeRemindInfoActivity4.m76318I5(noticeRemindInfoActivity4.f70881i, NoticeRemindInfoActivity.this.f70897y);
                return;
            }
            if (id2 == C8207R.id.cb_phone_remind) {
                RelativeLayout relativeLayout3 = NoticeRemindInfoActivity.this.f70884l;
                if (isChecked) {
                    i11 = 0;
                }
                relativeLayout3.setVisibility(i11);
                NoticeRemindInfoActivity noticeRemindInfoActivity5 = NoticeRemindInfoActivity.this;
                noticeRemindInfoActivity5.f70898z = noticeRemindInfoActivity5.m76315E5(noticeRemindInfoActivity5.f70898z);
                NoticeRemindInfoActivity noticeRemindInfoActivity6 = NoticeRemindInfoActivity.this;
                noticeRemindInfoActivity6.m76318I5(noticeRemindInfoActivity6.f70885m, NoticeRemindInfoActivity.this.f70898z);
                return;
            }
            if (id2 == C8207R.id.cb_app_remind) {
                RelativeLayout relativeLayout4 = NoticeRemindInfoActivity.this.f70888p;
                if (isChecked) {
                    i11 = 0;
                }
                relativeLayout4.setVisibility(i11);
                NoticeRemindInfoActivity noticeRemindInfoActivity7 = NoticeRemindInfoActivity.this;
                noticeRemindInfoActivity7.f70864A = noticeRemindInfoActivity7.m76315E5(noticeRemindInfoActivity7.f70864A);
                NoticeRemindInfoActivity noticeRemindInfoActivity8 = NoticeRemindInfoActivity.this;
                noticeRemindInfoActivity8.m76318I5(noticeRemindInfoActivity8.f70889q, NoticeRemindInfoActivity.this.f70864A);
                return;
            }
            if (id2 == C8207R.id.cb_wx_remind) {
                RelativeLayout relativeLayout5 = NoticeRemindInfoActivity.this.f70892t;
                if (isChecked) {
                    i11 = 0;
                }
                relativeLayout5.setVisibility(i11);
                NoticeRemindInfoActivity noticeRemindInfoActivity9 = NoticeRemindInfoActivity.this;
                noticeRemindInfoActivity9.f70865B = noticeRemindInfoActivity9.m76315E5(noticeRemindInfoActivity9.f70865B);
                NoticeRemindInfoActivity noticeRemindInfoActivity10 = NoticeRemindInfoActivity.this;
                noticeRemindInfoActivity10.m76318I5(noticeRemindInfoActivity10.f70893u, NoticeRemindInfoActivity.this.f70865B);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeRemindInfoActivity$b */
    public class C19374b implements CToolbar.InterfaceC8173c {
        public C19374b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                NoticeRemindInfoActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeRemindInfoActivity$c */
    public class C19375c implements TimePickerView.InterfaceC23491b {

        /* renamed from: a */
        public final /* synthetic */ TextView f70901a;

        public C19375c(final TextView val$tvShowTime) {
            this.f70901a = val$tvShowTime;
        }

        @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
        /* renamed from: M */
        public void mo56619M(Date date, View v11) {
            if (date.getTime() < System.currentTimeMillis()) {
                NoticeRemindInfoActivity noticeRemindInfoActivity = NoticeRemindInfoActivity.this;
                new ViewOnClickListenerC37550a(noticeRemindInfoActivity, noticeRemindInfoActivity.getString(C8207R.string.message_notice_remind_not_valid));
                return;
            }
            int id2 = this.f70901a.getId();
            if (id2 == NoticeRemindInfoActivity.this.f70885m.getId()) {
                NoticeRemindInfoActivity.this.f70898z = date;
            } else if (id2 == NoticeRemindInfoActivity.this.f70889q.getId()) {
                NoticeRemindInfoActivity.this.f70864A = date;
            } else if (id2 == NoticeRemindInfoActivity.this.f70877e.getId()) {
                NoticeRemindInfoActivity.this.f70896x = date;
            } else if (id2 == NoticeRemindInfoActivity.this.f70881i.getId()) {
                NoticeRemindInfoActivity.this.f70897y = date;
            } else if (id2 == NoticeRemindInfoActivity.this.f70893u.getId()) {
                NoticeRemindInfoActivity.this.f70865B = date;
            }
            NoticeRemindInfoActivity.this.m76289G5(date, this.f70901a);
        }
    }

    private void initData() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getString(C8207R.string.time_formart), Locale.getDefault());
        NoticeRemindInfo noticeRemindInfo = (NoticeRemindInfo) getIntent().getParcelableExtra("noticeRemindInfo");
        this.f70870G = noticeRemindInfo;
        if (noticeRemindInfo == null) {
            this.f70875c.setChecked(false);
            this.f70879g.setChecked(false);
            this.f70883k.setChecked(false);
            this.f70887o.setChecked(false);
            this.f70891s.setChecked(false);
            return;
        }
        if (this.f70869F == 0) {
            this.f70875c.setChecked(noticeRemindInfo.getSend_msg_email() == 1);
            this.f70879g.setChecked(this.f70870G.getSend_msg_sms() == 1);
            this.f70883k.setChecked(this.f70870G.getSend_msg_voice() == 1);
            this.f70887o.setChecked(this.f70870G.getSend_msg_app() == 1);
            this.f70891s.setChecked(this.f70870G.getSend_msg_wx() == 1);
            if (this.f70870G.getSend_email_time() > 0) {
                Date date = new Date(this.f70870G.getSend_email_time());
                this.f70896x = date;
                this.f70877e.setText(simpleDateFormat.format(date));
            }
            if (this.f70870G.getSend_msg_time() > 0) {
                Date date2 = new Date(this.f70870G.getSend_msg_time());
                this.f70897y = date2;
                this.f70881i.setText(simpleDateFormat.format(date2));
            }
            if (this.f70870G.getSend_voice_time() > 0) {
                Date date3 = new Date(this.f70870G.getSend_voice_time());
                this.f70898z = date3;
                this.f70885m.setText(simpleDateFormat.format(date3));
            }
            if (this.f70870G.getSend_app_time() > 0) {
                Date date4 = new Date(this.f70870G.getSend_app_time());
                this.f70864A = date4;
                this.f70889q.setText(simpleDateFormat.format(date4));
            }
            if (this.f70870G.getSend_wx_time() > 0) {
                Date date5 = new Date(this.f70870G.getSend_wx_time());
                this.f70865B = date5;
                this.f70893u.setText(simpleDateFormat.format(date5));
                return;
            }
            return;
        }
        this.f70875c.setChecked(noticeRemindInfo.getSend_msg_email_self() == 1);
        this.f70879g.setChecked(this.f70870G.getSend_msg_sms_self() == 1);
        this.f70883k.setChecked(this.f70870G.getSend_msg_voice_self() == 1);
        this.f70887o.setChecked(this.f70870G.getSend_msg_app_self() == 1);
        this.f70891s.setChecked(this.f70870G.getSend_msg_wx_self() == 1);
        if (this.f70870G.getSend_email_time_self() > 0) {
            Date date6 = new Date(this.f70870G.getSend_email_time_self());
            this.f70896x = date6;
            this.f70877e.setText(simpleDateFormat.format(date6));
        }
        if (this.f70870G.getSend_msg_time_self() > 0) {
            Date date7 = new Date(this.f70870G.getSend_msg_time_self());
            this.f70897y = date7;
            this.f70881i.setText(simpleDateFormat.format(date7));
        }
        if (this.f70870G.getSend_voice_time_self() > 0) {
            Date date8 = new Date(this.f70870G.getSend_voice_time_self());
            this.f70898z = date8;
            this.f70885m.setText(simpleDateFormat.format(date8));
        }
        if (this.f70870G.getSend_app_time_self() > 0) {
            Date date9 = new Date(this.f70870G.getSend_app_time_self());
            this.f70864A = date9;
            this.f70889q.setText(simpleDateFormat.format(date9));
        }
        if (this.f70870G.getSend_wx_time_self() > 0) {
            Date date10 = new Date(this.f70870G.getSend_wx_time_self());
            this.f70865B = date10;
            this.f70893u.setText(simpleDateFormat.format(date10));
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.cToolBar);
        cToolbar.setTitle(getString(this.f70869F == 0 ? C8207R.string.notice_setting_receive_remind_setting : C8207R.string.notice_setting_send_remind_setting));
        cToolbar.setOnActionClickListener(this.f70872I);
        this.f70873a = (LinearLayout) findViewById(C8207R.id.ll_unread_remind_receive);
        this.f70874b = (RelativeLayout) findViewById(C8207R.id.rl_email_switch);
        SwitchButton switchButton = (SwitchButton) findViewById(C8207R.id.cb_email_remind);
        this.f70875c = switchButton;
        switchButton.setOnCheckedChangeListener(this.f70871H);
        this.f70876d = (RelativeLayout) findViewById(C8207R.id.rl_email_time);
        this.f70877e = (TextView) findViewById(C8207R.id.tv_email_time);
        this.f70876d.setOnClickListener(this);
        this.f70878f = (RelativeLayout) findViewById(C8207R.id.rl_sms_switch);
        SwitchButton switchButton2 = (SwitchButton) findViewById(C8207R.id.cb_sms_remind);
        this.f70879g = switchButton2;
        switchButton2.setOnCheckedChangeListener(this.f70871H);
        this.f70880h = (RelativeLayout) findViewById(C8207R.id.rl_sms_time);
        this.f70881i = (TextView) findViewById(C8207R.id.tv_sms_time);
        this.f70880h.setOnClickListener(this);
        this.f70882j = (RelativeLayout) findViewById(C8207R.id.rl_phone_switch);
        SwitchButton switchButton3 = (SwitchButton) findViewById(C8207R.id.cb_phone_remind);
        this.f70883k = switchButton3;
        switchButton3.setOnCheckedChangeListener(this.f70871H);
        this.f70884l = (RelativeLayout) findViewById(C8207R.id.rl_phone_time);
        this.f70885m = (TextView) findViewById(C8207R.id.tv_phone_time);
        this.f70884l.setOnClickListener(this);
        this.f70886n = (RelativeLayout) findViewById(C8207R.id.rl_app_switch);
        SwitchButton switchButton4 = (SwitchButton) findViewById(C8207R.id.cb_app_remind);
        this.f70887o = switchButton4;
        switchButton4.setOnCheckedChangeListener(this.f70871H);
        this.f70888p = (RelativeLayout) findViewById(C8207R.id.rl_app_time);
        this.f70889q = (TextView) findViewById(C8207R.id.tv_app_time);
        this.f70888p.setOnClickListener(this);
        this.f70890r = (RelativeLayout) findViewById(C8207R.id.rl_wx_switch);
        SwitchButton switchButton5 = (SwitchButton) findViewById(C8207R.id.cb_wx_remind);
        this.f70891s = switchButton5;
        switchButton5.setOnCheckedChangeListener(this.f70871H);
        this.f70892t = (RelativeLayout) findViewById(C8207R.id.rl_wx_time);
        this.f70893u = (TextView) findViewById(C8207R.id.tv_wx_time);
        this.f70892t.setOnClickListener(this);
        m76314C5(this.f70866C);
        m76313A5();
    }

    /* renamed from: A5 */
    public final void m76313A5() {
        C6784m.m24779o(this.f70873a, m76325T5(this.f70874b) || m76325T5(this.f70878f) || m76325T5(this.f70882j) || m76325T5(this.f70886n) || m76325T5(this.f70890r));
    }

    /* renamed from: C5 */
    public final void m76314C5(NoticeSendAuthInfo authInfo) {
        if (authInfo != null) {
            C6784m.m24779o(this.f70874b, authInfo.getShowEmailRemindSet() == 1);
            C6784m.m24779o(this.f70878f, authInfo.getShowSmsRemindSet() == 1);
            C6784m.m24779o(this.f70882j, authInfo.getShowVoiceRemindSet() == 1);
            C6784m.m24779o(this.f70886n, authInfo.getShowAppRemindSet() == 1);
            C6784m.m24779o(this.f70890r, authInfo.getShowWxRemindSet() == 1);
        }
    }

    /* renamed from: E5 */
    public final Date m76315E5(Date date) {
        return date == null ? new Date(m76316F5()) : date;
    }

    /* renamed from: F5 */
    public final long m76316F5() {
        long j11;
        long jCurrentTimeMillis = this.f70867D;
        if (jCurrentTimeMillis > 0) {
            j11 = 1200000;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            j11 = 1800000;
        }
        return jCurrentTimeMillis + j11;
    }

    /* renamed from: H5 */
    public final void m76317H5() {
        Date date;
        Date date2;
        Date date3;
        Date date4;
        Date date5;
        Date date6;
        Date date7;
        Date date8;
        Date date9;
        Date date10;
        Intent intent = new Intent();
        if (this.f70870G == null) {
            this.f70870G = new NoticeRemindInfo();
        }
        boolean z11 = true;
        boolean z12 = false;
        if (this.f70869F == 0) {
            this.f70870G.setSend_msg_email(this.f70875c.isChecked() ? 1 : 0);
            this.f70870G.setSend_msg_sms(this.f70879g.isChecked() ? 1 : 0);
            this.f70870G.setSend_msg_voice(this.f70883k.isChecked() ? 1 : 0);
            this.f70870G.setSend_msg_app(this.f70887o.isChecked() ? 1 : 0);
            this.f70870G.setSend_msg_wx(this.f70891s.isChecked() ? 1 : 0);
            if (this.f70870G.getSend_msg_email() == 1) {
                Date dateM76315E5 = m76315E5(this.f70896x);
                this.f70896x = dateM76315E5;
                this.f70870G.setSend_email_time(dateM76315E5.getTime());
                if (this.f70867D > 0 && (date10 = this.f70896x) != null && date10.getTime() - this.f70867D < 1200000) {
                    m76326z5();
                    return;
                }
            }
            if (this.f70870G.getSend_msg_sms() == 1) {
                Date dateM76315E52 = m76315E5(this.f70897y);
                this.f70897y = dateM76315E52;
                this.f70870G.setSend_msg_time(dateM76315E52.getTime());
                if (this.f70867D > 0 && (date9 = this.f70897y) != null && date9.getTime() - this.f70867D < 1200000) {
                    m76326z5();
                    return;
                }
            }
            if (this.f70870G.getSend_msg_voice() == 1) {
                Date dateM76315E53 = m76315E5(this.f70898z);
                this.f70898z = dateM76315E53;
                this.f70870G.setSend_voice_time(dateM76315E53.getTime());
                if (this.f70867D > 0 && (date8 = this.f70898z) != null && date8.getTime() - this.f70867D < 1200000) {
                    m76326z5();
                    return;
                }
            }
            if (this.f70870G.getSend_msg_app() == 1) {
                Date dateM76315E54 = m76315E5(this.f70864A);
                this.f70864A = dateM76315E54;
                this.f70870G.setSend_app_time(dateM76315E54.getTime());
                if (this.f70867D > 0 && (date7 = this.f70864A) != null && date7.getTime() - this.f70867D < 1200000) {
                    m76326z5();
                    return;
                }
            }
            if (this.f70870G.getSend_msg_wx() == 1) {
                Date dateM76315E55 = m76315E5(this.f70865B);
                this.f70865B = dateM76315E55;
                this.f70870G.setSend_wx_time(dateM76315E55.getTime());
                if (this.f70867D > 0 && (date6 = this.f70865B) != null && date6.getTime() - this.f70867D < 1200000) {
                    m76326z5();
                    return;
                }
            }
            z11 = false;
        } else {
            this.f70870G.setSend_msg_email_self(this.f70875c.isChecked() ? 1 : 0);
            this.f70870G.setSend_msg_sms_self(this.f70879g.isChecked() ? 1 : 0);
            this.f70870G.setSend_msg_voice_self(this.f70883k.isChecked() ? 1 : 0);
            this.f70870G.setSend_msg_app_self(this.f70887o.isChecked() ? 1 : 0);
            this.f70870G.setSend_msg_wx_self(this.f70891s.isChecked() ? 1 : 0);
            if (this.f70870G.getSend_msg_email_self() == 1) {
                Date dateM76315E56 = m76315E5(this.f70896x);
                this.f70896x = dateM76315E56;
                this.f70870G.setSend_email_time_self(dateM76315E56.getTime());
                if (this.f70867D > 0 && (date5 = this.f70896x) != null && date5.getTime() - this.f70867D < 1200000) {
                    m76326z5();
                    return;
                }
                z12 = true;
            }
            if (this.f70870G.getSend_msg_sms_self() == 1) {
                Date dateM76315E57 = m76315E5(this.f70897y);
                this.f70897y = dateM76315E57;
                this.f70870G.setSend_msg_time_self(dateM76315E57.getTime());
                if (this.f70867D > 0 && (date4 = this.f70897y) != null && date4.getTime() - this.f70867D < 1200000) {
                    m76326z5();
                    return;
                }
                z12 = true;
            }
            if (this.f70870G.getSend_msg_voice_self() == 1) {
                Date dateM76315E58 = m76315E5(this.f70898z);
                this.f70898z = dateM76315E58;
                this.f70870G.setSend_voice_time_self(dateM76315E58.getTime());
                if (this.f70867D > 0 && (date3 = this.f70898z) != null && date3.getTime() - this.f70867D < 1200000) {
                    m76326z5();
                    return;
                }
                z12 = true;
            }
            if (this.f70870G.getSend_msg_app_self() == 1) {
                Date dateM76315E59 = m76315E5(this.f70864A);
                this.f70864A = dateM76315E59;
                this.f70870G.setSend_app_time_self(dateM76315E59.getTime());
                if (this.f70867D > 0 && (date2 = this.f70864A) != null && date2.getTime() - this.f70867D < 1200000) {
                    m76326z5();
                    return;
                }
                z12 = true;
            }
            if (this.f70870G.getSend_msg_wx_self() == 1) {
                Date dateM76315E510 = m76315E5(this.f70865B);
                this.f70865B = dateM76315E510;
                this.f70870G.setSend_wx_time_self(dateM76315E510.getTime());
                if (this.f70867D > 0 && (date = this.f70865B) != null && date.getTime() - this.f70867D < 1200000) {
                    m76326z5();
                    return;
                }
            } else {
                z11 = z12;
            }
        }
        intent.putExtra("noticeRemindInfo", this.f70870G);
        intent.putExtra("isRemind", z11);
        setResult(-1, intent);
        super.finish();
    }

    /* renamed from: I5 */
    public final void m76318I5(TextView textView, Date date) {
        if (date == null) {
            date = new Date(m76316F5());
        }
        textView.setText(new SimpleDateFormat(getString(C8207R.string.time_formart), Locale.getDefault()).format(date));
    }

    /* renamed from: K5 */
    public void m76320K5() {
        m76319J5(this.f70864A, this.f70889q);
    }

    /* renamed from: L5 */
    public void m76321L5() {
        m76319J5(this.f70896x, this.f70877e);
    }

    /* renamed from: O5 */
    public void m76322O5() {
        m76319J5(this.f70898z, this.f70885m);
    }

    /* renamed from: P5 */
    public void m76323P5() {
        m76319J5(this.f70897y, this.f70881i);
    }

    /* renamed from: R5 */
    public void m76324R5() {
        m76319J5(this.f70865B, this.f70893u);
    }

    /* renamed from: T5 */
    public final boolean m76325T5(View view) {
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: z5 */
    public final void m76326z5() {
        new CustomerDialog(this).m24858C("定时发送时间需比未读提醒时间早至少20分钟，请重新设置").m24862G(C25727R.string.i_know, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G5 */
    public void m76289G5(Date date, TextView textView) {
        long time = date.getTime() - System.currentTimeMillis();
        Long l11 = C37996a.f140407b;
        long jLongValue = time / l11.longValue();
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        int i12 = calendar.get(2);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        int i13 = (calendar2.get(2) - i12) + ((calendar2.get(1) - i11) * 12);
        calendar.set(1, 0);
        calendar.set(2, 0);
        calendar2.set(1, 0);
        calendar2.set(2, 0);
        if (calendar2.getTimeInMillis() - calendar.getTimeInMillis() < 0) {
            i13--;
        }
        String str = C37997b.f140411a.format(date);
        if (i13 < 1) {
            if (jLongValue < 1) {
                if ((date.getTime() - System.currentTimeMillis()) / 60000 < 60) {
                    if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 1) {
                        textView.setText(((date.getTime() - System.currentTimeMillis()) / 60000) + " 分钟后");
                        return;
                    }
                    textView.setText("半分钟后");
                    return;
                }
                textView.setText(((date.getTime() - System.currentTimeMillis()) / 3600000) + " 小时后");
                return;
            }
            textView.setText(((date.getTime() - System.currentTimeMillis()) / l11.longValue()) + " 天后 " + str);
            return;
        }
        textView.setText(i13 + "个月后 " + str);
    }

    /* renamed from: J5 */
    public final void m76319J5(Date selectedTime, TextView tvShowTime) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        TimePickerView timePickerViewM94380M = new TimePickerView.C23490a(this, new C19375c(tvShowTime)).m94408o0(TimePickerView.Type.YEAR_MONTH_DAY_HOUR_MIN).m94382O(true).m94397d0(calendar, null).m94394a0(2.0f).m94407n0(getString(C8207R.string.pcenter_contents_sendtime)).m94405l0(getResources().getColor(C8207R.color.color_333333)).m94386S(getResources().getColor(C8207R.color.chaoxing_blue)).m94400g0(getResources().getColor(C8207R.color.chaoxing_blue)).m94380M();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(selectedTime);
        timePickerViewM94380M.m94341z(calendar2);
        timePickerViewM94380M.m94443t();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C6335d.m22919d().m23008u().mo22909i(f70863J, " onBackPressed... ");
        m76317H5();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.rl_email_time) {
            m76321L5();
        } else if (v11.getId() == C8207R.id.rl_sms_time) {
            m76323P5();
        } else if (v11.getId() == C8207R.id.rl_phone_time) {
            m76322O5();
        } else if (v11.getId() == C8207R.id.rl_app_time) {
            m76320K5();
        } else if (v11.getId() == C8207R.id.rl_wx_time) {
            m76324R5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_notice_remind_info);
        this.f70869F = getIntent().getIntExtra("type", 0);
        this.f70867D = getIntent().getLongExtra("sendTime", 0L);
        this.f70866C = (NoticeSendAuthInfo) getIntent().getParcelableExtra("sendAuthInfo");
        initView();
        initData();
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
