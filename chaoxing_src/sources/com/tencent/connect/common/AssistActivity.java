package com.tencent.connect.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.p446b.C30338a;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30393e;
import com.tencent.open.p451b.C30396h;
import com.tencent.open.utils.C30414b;
import com.tencent.open.utils.C30426n;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import me.C37737b;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AssistActivity extends Activity {
    public static final String EXTRA_INTENT = "openSDK_LOG.AssistActivity.ExtraIntent";
    public static final String KEY_EXTRA_PENDING_INTENT = "key_extra_pending_intent";
    public static final String KEY_REQUEST_ORIENTATION = "key_request_orientation";

    /* renamed from: d */
    private String f115520d;

    /* renamed from: e */
    private QQStayReceiver f115521e;

    /* renamed from: f */
    private boolean f115522f;

    /* renamed from: c */
    private boolean f115519c = false;

    /* renamed from: a */
    protected boolean f115517a = false;

    /* renamed from: b */
    protected Handler f115518b = new Handler() { // from class: com.tencent.connect.common.AssistActivity.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (message.what == 0 && !AssistActivity.this.isFinishing()) {
                SLog.m123124w("openSDK_LOG.AssistActivity", "-->finish by timeout");
                AssistActivity.this.finish();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class QQStayReceiver extends BroadcastReceiver {
        private QQStayReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = "#";
            Intent intent2 = new Intent();
            String stringExtra = intent.getStringExtra(Constants.KEY_ACTION);
            if (stringExtra == null || stringExtra.isEmpty()) {
                intent2.putExtra(Constants.KEY_ACTION, "action_share");
            } else {
                SLog.m123118i("openSDK_LOG.AssistActivity", "QQStayReceiver action: " + stringExtra);
                intent2.putExtra(Constants.KEY_ACTION, stringExtra);
            }
            try {
                Uri uri = (Uri) intent.getParcelableExtra("uriData");
                String string = uri.toString();
                if (!string.contains("#")) {
                    str = "?";
                }
                for (String str2 : string.substring(string.indexOf(str) + 1).split("&")) {
                    String[] strArrSplit = str2.split("=");
                    intent2.putExtra(strArrSplit[0], strArrSplit[1]);
                }
                intent2.setData(uri);
            } catch (Exception e11) {
                SLog.m123118i("openSDK_LOG.AssistActivity", "QQStayReceiver parse uri error : " + e11.getMessage());
                intent2.putExtra("result", "error");
                intent2.putExtra("response", "parse error.");
            }
            AssistActivity.this.setResult(-1, intent2);
        }
    }

    /* renamed from: a */
    private void m122920a(Intent intent, boolean z11) {
        if (intent == null) {
            SLog.m123114d("openSDK_LOG.AssistActivity", "reportStartActivitySuccess, but intent is null.");
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra(Constants.KEY_PASS_REPORT_VIA_PARAM);
        if (bundleExtra != null) {
            C30426n.m123272a(bundleExtra, z11 ? "0" : "1");
            C30396h.m123085a().m123087a(bundleExtra, this.f115520d, intent.getBooleanExtra(Constants.KEY_PASS_REPORT_VIA_TIMELY, false));
        }
    }

    public void setResultData(int i11, Intent intent) {
        if (intent == null) {
            SLog.m123124w("openSDK_LOG.AssistActivity", "--setResultData--intent is null, setResult ACTIVITY_CANCEL");
            setResult(0);
            if (i11 == 11101) {
                C30393e.m123074a().m123076a("", this.f115520d, "2", "1", "7", "2");
                return;
            }
            return;
        }
        try {
            String stringExtra = intent.getStringExtra(Constants.KEY_RESPONSE);
            SLog.m123114d("openSDK_LOG.AssistActivity", "--setResultDataForLogin-- ");
            if (TextUtils.isEmpty(stringExtra)) {
                SLog.m123124w("openSDK_LOG.AssistActivity", "--setResultData--response is empty, setResult ACTIVITY_OK");
                setResult(-1, intent);
                return;
            }
            JSONObject jSONObject = new JSONObject(stringExtra);
            String strOptString = jSONObject.optString("openid");
            String strOptString2 = jSONObject.optString("access_token");
            String strOptString3 = jSONObject.optString("proxy_code");
            long jOptLong = jSONObject.optLong("proxy_expires_in");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                SLog.m123118i("openSDK_LOG.AssistActivity", "--setResultData--openid and token not empty, setResult ACTIVITY_OK");
                setResult(-1, intent);
                C30393e.m123074a().m123076a(strOptString, this.f115520d, "2", "1", "7", "0");
            } else if (!TextUtils.isEmpty(strOptString3) && jOptLong != 0) {
                SLog.m123118i("openSDK_LOG.AssistActivity", "--setResultData--proxy_code and proxy_expires_in are valid");
                setResult(-1, intent);
            } else {
                SLog.m123124w("openSDK_LOG.AssistActivity", "--setResultData--openid or token is empty, setResult ACTIVITY_CANCEL");
                setResult(0, intent);
                C30393e.m123074a().m123076a("", this.f115520d, "2", "1", "7", "1");
            }
        } catch (Exception e11) {
            SLog.m123116e("openSDK_LOG.AssistActivity", "--setResultData--parse response failed");
            e11.printStackTrace();
        }
    }

    public static Intent getAssistActivityIntent(Context context) {
        return new Intent(context, (Class<?>) AssistActivity.class);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--onActivityResult--requestCode: ");
        sb2.append(i11);
        sb2.append(" | resultCode: ");
        sb2.append(i12);
        sb2.append("data = null ? ");
        sb2.append(intent == null);
        SLog.m123118i("openSDK_LOG.AssistActivity", sb2.toString());
        super.onActivityResult(i11, i12, intent);
        if (i11 == 0) {
            return;
        }
        if (C30338a.m122919a(this)) {
            SLog.m123116e("openSDK_LOG.AssistActivity", "onActivityResult callPack: " + getCallingPackage());
            return;
        }
        if (intent != null) {
            intent.putExtra(Constants.KEY_ACTION, "action_login");
        }
        setResultData(i11, intent);
        if (this.f115522f) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.tencent.connect.common.AssistActivity.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    SLog.m123118i("openSDK_LOG.AssistActivity", "onActivityResult finish delay");
                    AssistActivity.this.finish();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 200L);
        } else {
            SLog.m123118i("openSDK_LOG.AssistActivity", "onActivityResult finish immediate");
            finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01bf  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) throws Throwable {
        int i11;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        getWindow().addFlags(67108864);
        requestWindowFeature(1);
        C30414b.m123186a(this);
        super.onCreate(bundle);
        if (C30338a.m122919a(this)) {
            SLog.m123116e("openSDK_LOG.AssistActivity", "--onCreate-- callPack: " + getCallingPackage());
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f115522f = getIntent().getBooleanExtra(Constants.KEY_RESTORE_LANDSCAPE, false);
        SLog.m123118i("openSDK_LOG.AssistActivity", "--onCreate-- mRestoreLandscape=" + this.f115522f);
        if (getIntent() == null) {
            SLog.m123116e("openSDK_LOG.AssistActivity", "-->onCreate--getIntent() returns null");
            finish();
        }
        Intent intent = (Intent) getIntent().getParcelableExtra(EXTRA_INTENT);
        int intExtra = intent == null ? 0 : intent.getIntExtra(Constants.KEY_REQUEST_CODE, 0);
        this.f115520d = intent == null ? "" : intent.getStringExtra("appid");
        Bundle bundleExtra = getIntent().getBundleExtra("h5_share_data");
        if (bundle != null) {
            this.f115519c = bundle.getBoolean("RESTART_FLAG");
            this.f115517a = bundle.getBoolean("RESUME_FLAG", false);
        }
        if (this.f115519c) {
            SLog.m123114d("openSDK_LOG.AssistActivity", "is restart");
        } else if (bundleExtra == null) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra(KEY_EXTRA_PENDING_INTENT);
            if (intent == null || pendingIntent == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("--onCreate--activityIntent or pendingIntent is null. activityIntent is null? ");
                sb2.append(intent == null);
                sb2.append(", pendingIntent is null? ");
                sb2.append(pendingIntent == null);
                SLog.m123116e("openSDK_LOG.AssistActivity", sb2.toString());
                finish();
            } else {
                SLog.m123118i("openSDK_LOG.AssistActivity", "--onCreate--activityIntent not null, will start activity, reqcode = " + intExtra);
                try {
                    IntentFilter intentFilter = new IntentFilter(Constants.SHARE_QQ_AND_STAY + intent.getData().getQueryParameter("share_id"));
                    if (this.f115521e == null) {
                        this.f115521e = new QQStayReceiver();
                    }
                    registerReceiver(this.f115521e, intentFilter);
                } catch (Exception e11) {
                    SLog.m123118i("openSDK_LOG.AssistActivity", "registerReceiver exception : " + e11.getMessage());
                }
                try {
                    try {
                        try {
                            IntentSender intentSender = pendingIntent.getIntentSender();
                            if (intent.getBooleanExtra(Constants.FOR_RESULT, true)) {
                                startIntentSenderForResult(intentSender, intExtra, null, 0, 0, 0);
                                i11 = intExtra;
                            } else {
                                i11 = intExtra;
                                try {
                                    startIntentSender(intentSender, null, 0, 0, 0);
                                } catch (ActivityNotFoundException e12) {
                                    e = e12;
                                    SLog.m123116e("openSDK_LOG.AssistActivity", "--onCreate--startActivity exception, ActivityNotFoundException : " + e);
                                    IUiListener listnerWithRequestCode = UIListenerManager.getInstance().getListnerWithRequestCode(i11);
                                    if (listnerWithRequestCode != null) {
                                        listnerWithRequestCode.onError(new UiError(-20, Constants.MSG_PARAM_VERSION_TOO_LOW, ""));
                                    }
                                    m122920a(intent, false);
                                    NBSAppInstrumentation.activityCreateEndIns();
                                }
                            }
                            m122920a(intent, true);
                        } catch (Throwable th2) {
                            th = th2;
                            z = false;
                            if (z) {
                                SLog.m123116e("openSDK_LOG.AssistActivity", "--onCreate--startActException");
                                finish();
                            }
                            NBSAppInstrumentation.activityCreateEndIns();
                            throw th;
                        }
                    } catch (ActivityNotFoundException e13) {
                        e = e13;
                        i11 = intExtra;
                    }
                } catch (Exception e14) {
                    try {
                        SLog.m123116e("openSDK_LOG.AssistActivity", "--onCreate--startActivity exception: " + e14.getMessage());
                        SLog.m123116e("openSDK_LOG.AssistActivity", "--onCreate--startActException");
                        finish();
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        NBSAppInstrumentation.activityCreateEndIns();
                        throw th;
                    }
                }
            }
        } else {
            SLog.m123124w("openSDK_LOG.AssistActivity", "--onCreate--h5 bundle not null, will open browser");
            m122921a(bundleExtra);
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        SLog.m123118i("openSDK_LOG.AssistActivity", "-->onDestroy");
        super.onDestroy();
        QQStayReceiver qQStayReceiver = this.f115521e;
        if (qQStayReceiver != null) {
            unregisterReceiver(qQStayReceiver);
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        SLog.m123118i("openSDK_LOG.AssistActivity", "--onNewIntent");
        super.onNewIntent(intent);
        C30338a.m122918a(intent);
        int intExtra = intent.getIntExtra(Constants.KEY_REQUEST_CODE, -1);
        SLog.m123118i("openSDK_LOG.AssistActivity", "--onNewIntent callbackRequestCode= " + intExtra);
        if (intExtra == 10108) {
            intent.putExtra(Constants.KEY_ACTION, "action_request_avatar");
            if (intent.getBooleanExtra(Constants.KEY_STAY, false)) {
                moveTaskToBack(true);
            }
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            finish();
            return;
        }
        if (intExtra == 10109) {
            intent.putExtra(Constants.KEY_ACTION, "action_request_set_emotion");
            if (intent.getBooleanExtra(Constants.KEY_STAY, false)) {
                moveTaskToBack(true);
            }
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            finish();
            return;
        }
        if (intExtra == 10110) {
            intent.putExtra(Constants.KEY_ACTION, "action_request_dynamic_avatar");
            if (intent.getBooleanExtra(Constants.KEY_STAY, false)) {
                moveTaskToBack(true);
            }
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            finish();
            return;
        }
        if (intExtra == 10111) {
            intent.putExtra(Constants.KEY_ACTION, "joinGroup");
            if (intent.getBooleanExtra(Constants.KEY_STAY, false)) {
                moveTaskToBack(true);
            }
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            finish();
            return;
        }
        if (intExtra == 10112) {
            intent.putExtra(Constants.KEY_ACTION, "bindGroup");
            if (intent.getBooleanExtra(Constants.KEY_STAY, false)) {
                moveTaskToBack(true);
            }
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            finish();
            return;
        }
        if (intExtra == 10113) {
            intent.putExtra(Constants.KEY_ACTION, intent.getStringExtra("action"));
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            SLog.m123118i("openSDK_LOG.AssistActivity", "--onNewIntent--activity not finished, finish now");
            finish();
            return;
        }
        if (intExtra != 10114) {
            intent.putExtra(Constants.KEY_ACTION, "action_share");
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            SLog.m123118i("openSDK_LOG.AssistActivity", "--onNewIntent--activity not finished, finish now");
            finish();
            return;
        }
        intent.putExtra(Constants.KEY_ACTION, intent.getStringExtra("action"));
        setResult(-1, intent);
        if (isFinishing()) {
            return;
        }
        SLog.m123118i("openSDK_LOG.AssistActivity", "--onNewIntent--activity not finished, finish now");
        finish();
    }

    @Override // android.app.Activity
    public void onPause() {
        SLog.m123118i("openSDK_LOG.AssistActivity", "-->onPause");
        this.f115518b.removeMessages(0);
        super.onPause();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        SLog.m123118i("openSDK_LOG.AssistActivity", "--onSaveInstanceState--");
        bundle.putBoolean("RESTART_FLAG", true);
        bundle.putBoolean("RESUME_FLAG", this.f115517a);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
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

    @Override // android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        SLog.m123118i("openSDK_LOG.AssistActivity", "-->onResume");
        super.onResume();
        Intent intent = getIntent();
        if (intent.getBooleanExtra("is_login", false)) {
            NBSAppInstrumentation.activityResumeEndIns();
            return;
        }
        if (!intent.getBooleanExtra("is_qq_mobile_share", false) && this.f115519c && !isFinishing()) {
            finish();
        }
        if (this.f115517a) {
            this.f115518b.sendMessage(this.f115518b.obtainMessage(0));
            NBSAppInstrumentation.activityResumeEndIns();
        } else {
            this.f115517a = true;
            NBSAppInstrumentation.activityResumeEndIns();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        SLog.m123118i("openSDK_LOG.AssistActivity", "-->onStart");
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        SLog.m123118i("openSDK_LOG.AssistActivity", "-->onStop");
        super.onStop();
        if (!Tencent.disableResetOrientation) {
            try {
                int intExtra = getIntent().getIntExtra(KEY_REQUEST_ORIENTATION, -1);
                SLog.m123118i("openSDK_LOG.AssistActivity", "getRequestedOrientation= " + intExtra);
                if (intExtra != -1) {
                    setRequestedOrientation(intExtra);
                }
            } catch (Throwable th2) {
                SLog.m123117e("openSDK_LOG.AssistActivity", "reset requestedOrientation catch exception", th2);
            }
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i11) {
        if (C30414b.m123187b(this)) {
            return;
        }
        super.setRequestedOrientation(i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0081  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m122921a(Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        String string = bundle.getString("viaShareType");
        String string2 = bundle.getString("callbackAction");
        String string3 = bundle.getString("url");
        String string4 = bundle.getString("openId");
        String string5 = bundle.getString(C37737b.f139172f);
        if ("shareToQQ".equals(string2)) {
            str3 = Constants.VIA_SHARE_TO_QQ;
            str4 = "10";
        } else if ("shareToQzone".equals(string2)) {
            str3 = Constants.VIA_SHARE_TO_QZONE;
            str4 = "11";
        } else {
            str = "";
            str2 = str;
            if (C30426n.m123287a(this, string3)) {
                IUiListener listnerWithAction = UIListenerManager.getInstance().getListnerWithAction(string2);
                if (listnerWithAction != null) {
                    listnerWithAction.onError(new UiError(-6, Constants.MSG_OPEN_BROWSER_ERROR, null));
                }
                C30393e.m123074a().m123078a(string4, string5, str, str2, "3", "1", string, "0", "2", "0");
                finish();
            } else {
                C30393e.m123074a().m123078a(string4, string5, str, str2, "3", "0", string, "0", "2", "0");
            }
            getIntent().removeExtra("shareH5");
        }
        str2 = str4;
        str = str3;
        if (C30426n.m123287a(this, string3)) {
        }
        getIntent().removeExtra("shareH5");
    }
}
