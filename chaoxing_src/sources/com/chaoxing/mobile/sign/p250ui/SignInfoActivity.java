package com.chaoxing.mobile.sign.p250ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.scan.C6475c;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.scan.ScanResult;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26104j;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.PushClientConstants;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import im.C33994a;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import mm.C37784b;
import org.json.JSONException;
import org.json.JSONObject;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SignInfoActivity extends DefaultActivity {

    /* renamed from: B */
    public static final int f81293B = 51721;

    /* renamed from: a */
    public Context f81295a;

    /* renamed from: b */
    public String f81296b;

    /* renamed from: c */
    public String f81297c;

    /* renamed from: d */
    public String f81298d;

    /* renamed from: e */
    public String f81299e;

    /* renamed from: f */
    public RequestQueue f81300f;

    /* renamed from: g */
    public LinearLayout f81301g;

    /* renamed from: h */
    public LinearLayout f81302h;

    /* renamed from: i */
    public LinearLayout f81303i;

    /* renamed from: j */
    public LinearLayout f81304j;

    /* renamed from: k */
    public LinearLayout f81305k;

    /* renamed from: l */
    public String f81306l;

    /* renamed from: m */
    public String f81307m;

    /* renamed from: n */
    public String f81308n;

    /* renamed from: o */
    public String f81309o;

    /* renamed from: q */
    public int f81311q;

    /* renamed from: r */
    public TextView f81312r;

    /* renamed from: s */
    public TextView f81313s;

    /* renamed from: t */
    public TextView f81314t;

    /* renamed from: u */
    public TextView f81315u;

    /* renamed from: v */
    public TextView f81316v;

    /* renamed from: w */
    public Button f81317w;

    /* renamed from: x */
    public Button f81318x;

    /* renamed from: y */
    public TextView f81319y;

    /* renamed from: z */
    public ActivityResultLauncher<ScanOptions> f81320z;

    /* renamed from: p */
    public String f81310p = "";

    /* renamed from: A */
    public Handler f81294A = new HandlerC22017c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.sign.ui.SignInfoActivity$a */
    public class C22015a extends ActivityResultContract<ScanOptions, ScanResult> {
        public C22015a() {
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        public Intent createIntent(@NonNull Context context, ScanOptions scanOptions) {
            return C6475c.m23582a(context, scanOptions);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        public ScanResult parseResult(int resultCode, @Nullable Intent intent) {
            if (resultCode == -1) {
                return (ScanResult) intent.getParcelableExtra("SCAN_RESULT");
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.sign.ui.SignInfoActivity$b */
    public class C22016b implements ActivityResultCallback<ScanResult> {
        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ScanResult result) throws NoSuchAlgorithmException {
            ScanResult.Scan[] scanArr;
            if (result != null && (scanArr = result.scans) != null) {
                SignInfoActivity.this.m87838i5(scanArr[0].content);
            } else {
                SignInfoActivity.this.setResult(0);
                SignInfoActivity.this.finish();
            }
        }

        public C22016b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.sign.ui.SignInfoActivity$c */
    public class HandlerC22017c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC22017c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            JSONObject jSONObject;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = (String) msg.obj;
            C6335d.m22919d().mo22935D(str);
            try {
                jSONObject = new JSONObject(str);
                SignInfoActivity.this.f81311q = jSONObject.getInt(HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
            } catch (JSONException e11) {
                SignInfoActivity.this.m87842s5(false, "");
                C6518a.m23605j(SignInfoActivity.this.f81295a, C8207R.string.json_unusual).m23623s();
                e11.printStackTrace();
            }
            if (300 != SignInfoActivity.this.f81311q) {
                SignInfoActivity signInfoActivity = SignInfoActivity.this;
                SignInfoActivity.this.m87842s5(false, signInfoActivity.m87839j5(signInfoActivity.f81311q));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            boolean z11 = jSONObject.getBoolean("status");
            String string = jSONObject.getString("msg");
            SignInfoActivity.this.f81310p = jSONObject.getString("stuName");
            if (!z11) {
                SignInfoActivity.this.m87842s5(z11, string);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            SignInfoActivity.this.f81306l = jSONObject2.getString(C41199a.f149530c);
            SignInfoActivity.this.f81307m = jSONObject2.getString("courseName");
            SignInfoActivity.this.f81308n = jSONObject2.getString(PushClientConstants.TAG_CLASS_NAME);
            Date date = new Date(jSONObject2.getJSONObject("addTime").getLong("time"));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:MM");
            SignInfoActivity.this.f81309o = simpleDateFormat.format(date);
            SignInfoActivity.this.m87842s5(z11, string);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.sign.ui.SignInfoActivity$d */
    public class ViewOnClickListenerC22018d implements View.OnClickListener {
        public ViewOnClickListenerC22018d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View arg0) {
            NBSActionInstrumentation.onClickEventEnter(arg0);
            SignInfoActivity.this.m87837n5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.sign.ui.SignInfoActivity$e */
    public class ViewOnClickListenerC22019e implements View.OnClickListener {
        public ViewOnClickListenerC22019e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SignInfoActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.sign.ui.SignInfoActivity$f */
    public class C22020f implements Response.Listener<String> {
        public C22020f() {
        }

        @Override // com.android.volley.Response.Listener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResponse(String str) {
            Message messageObtainMessage = SignInfoActivity.this.f81294A.obtainMessage();
            messageObtainMessage.obj = str;
            SignInfoActivity.this.f81294A.sendMessage(messageObtainMessage);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.sign.ui.SignInfoActivity$g */
    public class C22021g implements Response.ErrorListener {
        public C22021g() {
        }

        @Override // com.android.volley.Response.ErrorListener
        public void onErrorResponse(VolleyError arg0) {
            C6518a.m23605j(SignInfoActivity.this.f81295a, C8207R.string.request_unusual).m23617m(1).m23623s();
            SignInfoActivity.this.m87842s5(false, "");
        }
    }

    private void initView() {
        this.f81300f = Volley.newRequestQueue(this.f81295a);
        this.f81315u = (TextView) findViewById(C8207R.id.sign_course);
        this.f81312r = (TextView) findViewById(C8207R.id.sign_time);
        this.f81313s = (TextView) findViewById(C8207R.id.sign_user);
        this.f81314t = (TextView) findViewById(C8207R.id.sign_tea);
        this.f81316v = (TextView) findViewById(C8207R.id.sign_fail_msg);
        this.f81317w = (Button) findViewById(C8207R.id.bt_again);
        Button button = (Button) findViewById(C8207R.id.btnBack);
        this.f81318x = button;
        button.setOnClickListener(new ViewOnClickListenerC22019e());
        this.f81301g = (LinearLayout) findViewById(C8207R.id.sign_success);
        this.f81302h = (LinearLayout) findViewById(C8207R.id.sign_false);
        this.f81303i = (LinearLayout) findViewById(C8207R.id.sign_loading);
        this.f81301g.setVisibility(8);
        this.f81302h.setVisibility(8);
        this.f81305k = (LinearLayout) findViewById(C8207R.id.ll_course);
        this.f81304j = (LinearLayout) findViewById(C8207R.id.ll_teacher);
        this.f81319y = (TextView) findViewById(C8207R.id.tv_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m87837n5() {
        this.f81320z.launch(null);
    }

    /* renamed from: j5 */
    public String m87839j5(int code) {
        if (code == 301) {
            return "签到失败（数据库插入失败）";
        }
        switch (code) {
            case 306:
                return "enc验证错误";
            case 307:
                return "二维码时间过期";
            case 308:
                return "签到id不存在";
            case 309:
                return "用户不存在";
            case 310:
                return "用户单位信息错误";
            case 311:
                return "用户角色错误 ";
            case 312:
                return "系统错误";
            default:
                return null;
        }
    }

    /* renamed from: l5 */
    public final void m87840l5(String str, String userId) throws NoSuchAlgorithmException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f81296b = jSONObject.getString("time");
            this.f81297c = jSONObject.getString("signId");
            this.f81299e = C37784b.m155438d();
            String str2 = C33994a.f129493a + "signId=" + this.f81297c + "&userId=" + userId + "&time=" + this.f81296b + "&phoneId=" + this.f81299e + "&enc=" + C26104j.m106658d(this.f81297c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + userId + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.f81296b + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.f81299e) + "&ctype=stusign";
            C6335d.m22919d().mo22935D(str2);
            m87841q5(str2);
        } catch (JSONException e11) {
            C6518a.m23605j(this.f81295a, C8207R.string.json_unusual).m23623s();
            e11.printStackTrace();
        }
    }

    /* renamed from: q5 */
    public final void m87841q5(String url) {
        this.f81300f.add(new StringRequest(url, new C22020f(), new C22021g()));
    }

    /* renamed from: s5 */
    public final void m87842s5(boolean status, String str) {
        this.f81303i.setVisibility(8);
        if (status) {
            if (status) {
                this.f81301g.setVisibility(0);
                this.f81302h.setVisibility(8);
                WebViewerUtil.m93623c().m93628g();
                return;
            }
            return;
        }
        this.f81301g.setVisibility(8);
        this.f81302h.setVisibility(0);
        this.f81317w.setVisibility(0);
        if (C33960f.m137137m(str)) {
            this.f81319y.setText(str);
        }
        this.f81317w.setOnClickListener(new ViewOnClickListenerC22018d());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final void m87838i5(String result) throws NoSuchAlgorithmException {
        C6335d.m22919d().mo22935D("userId==" + this.f81298d);
        String str = this.f81298d;
        if (str != null && !TextUtils.isEmpty(str)) {
            m87840l5(result, this.f81298d);
        } else {
            C6518a.m23605j(this, C8207R.string.user_error).m23617m(1).m23623s();
            finish();
        }
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_signinfo);
        this.f81295a = this;
        this.f81298d = AccountManager.m97946E().m97969F().getPuid();
        initView();
        this.f81320z = registerForActivityResult(new C22015a(), new C22016b());
        m87837n5();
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        RequestQueue requestQueue = this.f81300f;
        if (requestQueue != null) {
            requestQueue.cancelAll(this);
        }
    }
}
