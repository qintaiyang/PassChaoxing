package com.chaoxing.mobile.settings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.p217ui.picker.DatePickerDialog;
import com.chaoxing.mobile.chat.util.C10016g0;
import com.chaoxing.mobile.chat.util.LogcatUtils;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsg;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.AnalyticsConfig;
import de.C32518b;
import de.C32535s;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import p010a9.C0112b;
import p20.C38876c;
import p744lj.InterfaceC37470d;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UploadLogcatActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: x */
    public static final String f81126x = "UploadLogcatActivity";

    /* renamed from: y */
    public static List<String> f81127y;

    /* renamed from: a */
    public CToolbar f81128a;

    /* renamed from: b */
    public LinearLayout f81129b;

    /* renamed from: c */
    public EditText f81130c;

    /* renamed from: d */
    public EditText f81131d;

    /* renamed from: e */
    public EditText f81132e;

    /* renamed from: f */
    public View f81133f;

    /* renamed from: g */
    public Button f81134g;

    /* renamed from: h */
    public Button f81135h;

    /* renamed from: i */
    public RadioGroup f81136i;

    /* renamed from: j */
    public RadioGroup f81137j;

    /* renamed from: k */
    public TextView f81138k;

    /* renamed from: l */
    public TextView f81139l;

    /* renamed from: m */
    public CheckBox f81140m;

    /* renamed from: n */
    public CheckBox f81141n;

    /* renamed from: o */
    public CheckBox f81142o;

    /* renamed from: p */
    public CheckBox f81143p;

    /* renamed from: q */
    public CheckBox f81144q;

    /* renamed from: r */
    public String f81145r;

    /* renamed from: s */
    public long f81146s;

    /* renamed from: t */
    public long f81147t;

    /* renamed from: u */
    public DatePickerDialog f81148u;

    /* renamed from: v */
    public SimpleDateFormat f81149v = new SimpleDateFormat("yyyy年MM月dd日");

    /* renamed from: w */
    public LogcatUtils.InterfaceC10001c f81150w = new C21960b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.UploadLogcatActivity$a */
    public class C21959a implements EMCallBack {
        public C21959a() {
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22909i(UploadLogcatActivity.f81126x, "sendCMDUpload..error." + error);
            UploadLogcatActivity.this.m87657w5(error + "， 请稍后再试");
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22909i(UploadLogcatActivity.f81126x, "sendCMDUpload..onSuccess.");
            UploadLogcatActivity.this.m87657w5("命令已下发, 用户上线后将上传日志");
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.UploadLogcatActivity$b */
    public class C21960b implements LogcatUtils.InterfaceC10001c {
        public C21960b() {
        }

        @Override // com.chaoxing.mobile.chat.util.LogcatUtils.InterfaceC10001c
        /* renamed from: a */
        public void mo38143a(int code, String msg) {
            C6784m.m24779o(UploadLogcatActivity.this.f81133f, false);
            UploadLogcatActivity.this.m87657w5("提交失败 code = " + code + " msg = " + msg);
        }

        @Override // com.chaoxing.mobile.chat.util.LogcatUtils.InterfaceC10001c
        /* renamed from: b */
        public void mo38144b() {
            C6784m.m24779o(UploadLogcatActivity.this.f81133f, true);
        }

        @Override // com.chaoxing.mobile.chat.util.LogcatUtils.InterfaceC10001c
        public void onSuccess(String path) {
            C6784m.m24779o(UploadLogcatActivity.this.f81133f, false);
            UploadLogcatActivity.this.m87657w5("提交成功，感谢您的反馈");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.UploadLogcatActivity$c */
    public class C21961c implements EMCallBack {
        public C21961c() {
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22909i(UploadLogcatActivity.f81126x, "sendCMDUpload..error." + error);
            UploadLogcatActivity.this.m87657w5(error + "， 请稍后再试");
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22909i(UploadLogcatActivity.f81126x, "sendCMDUpload..onSuccess.");
            UploadLogcatActivity.this.m87657w5("命令已下发, 用户上线后将上传日志");
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f81127y = arrayList;
        arrayList.add("27444265");
        f81127y.add("22329826");
        f81127y.add("96266791");
        f81127y.add("189841206");
        f81127y.add("63039367");
        f81127y.add("263967971");
        f81127y.add("22329839");
        f81127y.add("102110789");
        f81127y.add("55290187");
        f81127y.add("128242571");
        f81127y.add("78916669");
        f81127y.add("102927347");
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m87652b5(UploadLogcatActivity uploadLogcatActivity, RadioGroup radioGroup, int i11) {
        if (i11 == C8207R.id.rbMe) {
            uploadLogcatActivity.m87662n5();
        } else if (i11 == C8207R.id.rbOther) {
            uploadLogcatActivity.m87663q5();
        } else {
            uploadLogcatActivity.getClass();
        }
    }

    private void initView() {
        this.f81128a = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f81130c = (EditText) findViewById(C8207R.id.et_content);
        this.f81129b = (LinearLayout) findViewById(C8207R.id.ll_uid);
        this.f81131d = (EditText) findViewById(C8207R.id.et_uid_search);
        this.f81132e = (EditText) findViewById(C8207R.id.et_message_search);
        this.f81134g = (Button) findViewById(C8207R.id.btn_search);
        this.f81135h = (Button) findViewById(C8207R.id.btn_search_message);
        this.f81133f = findViewById(C8207R.id.vWaiting);
        this.f81140m = (CheckBox) findViewById(C8207R.id.cbIM);
        this.f81141n = (CheckBox) findViewById(C8207R.id.cbLesson);
        this.f81142o = (CheckBox) findViewById(C8207R.id.cbCurriculum);
        this.f81143p = (CheckBox) findViewById(C8207R.id.cb_contact);
        this.f81144q = (CheckBox) findViewById(C8207R.id.cb_notice);
        TextView textView = (TextView) findViewById(C8207R.id.tv_start);
        this.f81139l = textView;
        textView.setOnClickListener(this);
        this.f81138k = (TextView) findViewById(C8207R.id.tvUser);
        this.f81136i = (RadioGroup) findViewById(C8207R.id.radioGroup);
        RadioGroup radioGroup = (RadioGroup) findViewById(C8207R.id.feedback_type);
        this.f81137j = radioGroup;
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.chaoxing.mobile.settings.y
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i11) {
                UploadLogcatActivity.m87652b5(this.f81290a, radioGroup2, i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m87657w5(final String msg) {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.settings.z
            @Override // java.lang.Runnable
            public final void run() {
                UploadLogcatActivity.m87651a5(this.f81291a, msg);
            }
        });
    }

    /* renamed from: j5 */
    public final void m87660j5() {
        new C38876c(this).m158743q("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.settings.b0
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                UploadLogcatActivity.m87649W4(this.f81195a, (Boolean) obj);
            }
        });
    }

    /* renamed from: l5 */
    public final void m87661l5() {
        String string;
        if (TextUtils.isEmpty(this.f81131d.getText())) {
            C6518a.m23606k(this, "请输入查询用户id").m23623s();
            return;
        }
        String string2 = "";
        if (this.f81136i.getCheckedRadioButtonId() == C8207R.id.rbPuid) {
            string2 = this.f81131d.getText().toString();
            string = "";
        } else {
            string = this.f81131d.getText().toString();
        }
        ((InterfaceC37470d) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153983c(AccountManager.m97946E().m97969F().getPuid(), string2, string).observe(this, new Observer() { // from class: com.chaoxing.mobile.settings.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UploadLogcatActivity.m87653c5(this.f81289a, (C32518b) obj);
            }
        });
    }

    /* renamed from: n5 */
    public final void m87662n5() {
        ActionView rightAction = this.f81128a.getRightAction();
        rightAction.setVisibility(0);
        rightAction.setActionText("提交");
        this.f81129b.setVisibility(8);
        this.f81130c.setVisibility(0);
    }

    /* renamed from: q5 */
    public final void m87663q5() {
        this.f81128a.getRightAction().setVisibility(8);
        this.f81130c.setVisibility(8);
        this.f81129b.setVisibility(0);
        this.f81134g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.settings.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadLogcatActivity.m87648U4(this.f81224a, view);
            }
        });
        this.f81135h.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.settings.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadLogcatActivity.m87650X4(this.f81225a, view);
            }
        });
    }

    /* renamed from: s5 */
    public final void m87664s5(DatePickerDialog dialog) {
        if (dialog == null) {
            return;
        }
        this.f81146s = dialog.m38064d();
        long jM38063c = dialog.m38063c();
        this.f81147t = jM38063c;
        if (jM38063c < this.f81146s) {
            this.f81147t = System.currentTimeMillis();
        }
        this.f81139l.setText(this.f81149v.format(Long.valueOf(this.f81146s)) + " 至 " + this.f81149v.format(Long.valueOf(this.f81147t)));
    }

    /* renamed from: v5 */
    public final void m87667v5() {
        if (this.f81148u == null) {
            this.f81148u = new DatePickerDialog(this).m38068h(new Date(1704038400000L), new Date()).m38067g(new View.OnClickListener() { // from class: com.chaoxing.mobile.settings.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UploadLogcatActivity.m87654e5(this.f81288a, view);
                }
            });
        }
        this.f81148u.show();
    }

    /* renamed from: x5 */
    public final void m87668x5() {
        C6335d.m22919d().m23008u().mo22909i(f81126x, "zipLogcat..." + this.f81146s);
        LogcatUtils.SdkType sdkType = (!this.f81140m.isChecked() && this.f81141n.isChecked()) ? LogcatUtils.SdkType.ALL : LogcatUtils.SdkType.IM;
        LogcatUtils.SdkType sdkType2 = sdkType;
        String string = this.f81130c.getText().toString();
        LogcatUtils logcatUtilsM38119t = LogcatUtils.m38119t();
        boolean zIsChecked = this.f81140m.isChecked();
        boolean zIsChecked2 = this.f81141n.isChecked();
        boolean zIsChecked3 = this.f81142o.isChecked();
        long j11 = this.f81146s;
        long j12 = this.f81147t;
        if (TextUtils.isEmpty(string)) {
            string = "用户问题反馈";
        }
        logcatUtilsM38119t.m38128k("", sdkType2, true, zIsChecked, zIsChecked2, zIsChecked3, j11, j12, string, "1", this.f81143p.isChecked(), this.f81144q.isChecked());
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m87647T4(UploadLogcatActivity uploadLogcatActivity, CToolbar cToolbar, View view) {
        uploadLogcatActivity.getClass();
        if (view == cToolbar.getLeftAction()) {
            uploadLogcatActivity.onBackPressed();
        } else if (view == cToolbar.getRightAction()) {
            uploadLogcatActivity.m87658h5();
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m87648U4(UploadLogcatActivity uploadLogcatActivity, View view) {
        uploadLogcatActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        uploadLogcatActivity.m87661l5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m87649W4(UploadLogcatActivity uploadLogcatActivity, Boolean bool) {
        uploadLogcatActivity.getClass();
        if (bool.booleanValue()) {
            uploadLogcatActivity.m87668x5();
        } else {
            C6784m.m24779o(uploadLogcatActivity.f81133f, false);
            C6518a.m23605j(uploadLogcatActivity, C25727R.string.fz_permission_write_external_storage).m23623s();
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m87650X4(UploadLogcatActivity uploadLogcatActivity, View view) {
        uploadLogcatActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        uploadLogcatActivity.m87666u5(uploadLogcatActivity.f81145r);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m87651a5(UploadLogcatActivity uploadLogcatActivity, String str) {
        uploadLogcatActivity.getClass();
        C6518a.m23606k(uploadLogcatActivity, str).m23623s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c5 */
    public static /* synthetic */ void m87653c5(UploadLogcatActivity uploadLogcatActivity, C32518b c32518b) {
        uploadLogcatActivity.getClass();
        if (c32518b.m132376g()) {
            TMsg tMsg = (TMsg) c32518b.f125855c;
            if (tMsg != null && tMsg.getMsg() != null) {
                UserProfile userProfile = (UserProfile) tMsg.getMsg();
                uploadLogcatActivity.f81138k.setText("查询成功：\n姓名：" + userProfile.getName() + "\n超星uid：" + userProfile.getPuid() + "\n环信uid：" + userProfile.getUid() + "\n\n用户下次上线时将上传日志\n日志下载地址：\nhttps://specialpack.chaoxing.com/res/view/pullUser.html");
                uploadLogcatActivity.f81145r = userProfile.getUid();
                uploadLogcatActivity.m87665t5(userProfile.getUid());
                return;
            }
            uploadLogcatActivity.f81138k.setText("无查询结果");
            return;
        }
        if (c32518b.m132373d()) {
            uploadLogcatActivity.f81138k.setText("查询 error");
        } else if (c32518b.m132375f()) {
            uploadLogcatActivity.f81138k.setText("查询中...");
        }
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m87654e5(UploadLogcatActivity uploadLogcatActivity, View view) {
        uploadLogcatActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        uploadLogcatActivity.m87664s5(uploadLogcatActivity.f81148u);
        uploadLogcatActivity.f81148u.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void initData() {
        this.f81146s = System.currentTimeMillis() - 432000000;
        this.f81147t = System.currentTimeMillis();
        this.f81139l.setText(this.f81149v.format(Long.valueOf(this.f81146s)) + " - " + this.f81149v.format(Long.valueOf(this.f81147t)));
        this.f81128a.setTitle("问题反馈");
        C6784m.m24777m((TextView) this.f81133f.findViewById(C8207R.id.tvLoading), "正在上传，请稍候...");
        if (LogcatUtils.f33433n) {
            C6784m.m24779o(this.f81133f, true);
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if ((C0112b.m563d() || f81127y.contains(puid)) && C0112b.m561b()) {
            this.f81137j.setVisibility(0);
        } else {
            this.f81137j.setVisibility(8);
            this.f81129b.setVisibility(8);
        }
        this.f81128a.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.settings.a0
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar, View view) {
                UploadLogcatActivity.m87647T4(this.f81162a, cToolbar, view);
            }
        });
        m87662n5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m87658h5() {
        m87659i5();
    }

    /* renamed from: i5 */
    public final void m87659i5() {
        C6335d.m22919d().m23008u().mo22909i(f81126x, "commit...");
        C6335d.m22919d().m23008u().mo22907e(f81126x, C10016g0.m38232c() + "用户反馈 = " + this.f81130c.getText().toString());
        C6784m.m24779o(this.f81133f, true);
        m87660j5();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.tv_start) {
            m87667v5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_upload_logcat);
        LogcatUtils.m38119t().m38132o(this.f81150w);
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LogcatUtils.m38119t().m38142z(this.f81150w);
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

    /* renamed from: t5 */
    public final void m87665t5(String hxUid) {
        if (TextUtils.isEmpty(hxUid)) {
            C6518a.m23606k(this, "uid is null").m23623s();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f81126x, "sendCMDUpload...");
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28072I));
        eMMessageCreateSendMessage.setTo(hxUid);
        eMMessageCreateSendMessage.setAttribute("im", this.f81140m.isChecked());
        eMMessageCreateSendMessage.setAttribute("lesson", this.f81141n.isChecked());
        eMMessageCreateSendMessage.setAttribute("curriculum", this.f81142o.isChecked());
        eMMessageCreateSendMessage.setAttribute(AnalyticsConfig.RTD_START_TIME, this.f81146s);
        eMMessageCreateSendMessage.setAttribute("endTime", this.f81147t);
        eMMessageCreateSendMessage.setAttribute("isUploadContactSqlData", this.f81143p.isChecked());
        eMMessageCreateSendMessage.setAttribute("isUploadNoticeSqlData", this.f81144q.isChecked());
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        eMMessageCreateSendMessage.setMessageStatusCallback(new C21959a());
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: u5 */
    public void m87666u5(String hxUid) {
        if (TextUtils.isEmpty(hxUid)) {
            C6518a.m23606k(this, "uid is null").m23623s();
            return;
        }
        if (TextUtils.isEmpty(this.f81132e.getText())) {
            C6518a.m23606k(this, "messageId is null").m23623s();
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28074K));
        eMMessageCreateSendMessage.setTo(hxUid);
        eMMessageCreateSendMessage.setAttribute("messageId", this.f81132e.getText().toString());
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        eMMessageCreateSendMessage.setMessageStatusCallback(new C21961c());
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }
}
