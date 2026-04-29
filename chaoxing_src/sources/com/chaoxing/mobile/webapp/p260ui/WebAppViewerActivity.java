package com.chaoxing.mobile.webapp.p260ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.webkit.ValueCallback;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.app.swipeback.InterfaceC8122d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.InterfaceC8254e;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.webapp.C23294q;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22908c;
import com.chaoxing.mobile.webapp.jsprotocal.InterfaceC22900b;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23247c0;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebAppViewerActivity extends BaseActivity implements InterfaceC22900b {

    /* renamed from: q */
    public static final String f85997q = "com.chaoxing.mobile.webapp.ui.MapWebAppViewerActivity";

    /* renamed from: a */
    public WebViewerParams f85998a;

    /* renamed from: b */
    public WebAppViewerFragment f85999b;

    /* renamed from: c */
    public int f86000c;

    /* renamed from: e */
    public C23322f f86002e;

    /* renamed from: g */
    public AbstractC22908c f86004g;

    /* renamed from: h */
    public C23323g f86005h;

    /* renamed from: i */
    public C23294q f86006i;

    /* renamed from: j */
    public WebAppViewerFragment.OnLoadUrlListener f86007j;

    /* renamed from: d */
    public Timer f86001d = new Timer();

    /* renamed from: f */
    public Handler f86003f = new Handler();

    /* renamed from: k */
    public InterfaceC8122d f86008k = new C23317a();

    /* renamed from: l */
    public int f86009l = 0;

    /* renamed from: m */
    public boolean f86010m = false;

    /* renamed from: n */
    public boolean f86011n = false;

    /* renamed from: o */
    public long f86012o = 0;

    /* renamed from: p */
    public InterfaceC8254e f86013p = new C23321e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerActivity$a */
    public class C23317a implements InterfaceC8122d {
        public C23317a() {
        }

        @Override // com.chaoxing.library.app.swipeback.InterfaceC8122d
        /* renamed from: S1 */
        public boolean mo31115S1() {
            if (WebAppViewerActivity.this.f85999b != null) {
                return WebAppViewerActivity.this.f85999b.hasPrevious() || WebAppViewerActivity.this.f85999b.m93562ja();
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerActivity$b */
    public class C23318b extends TimerTask {
        public C23318b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            WebAppViewerActivity.this.f86000c = 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerActivity$c */
    public class C23319c implements Observer<Boolean> {
        public C23319c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean aBoolean) {
            if (aBoolean == null || !aBoolean.booleanValue()) {
                return;
            }
            WebAppViewerActivity.super.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerActivity$d */
    public class RunnableC23320d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$isTopResumedActivity;

        public RunnableC23320d(final boolean val$isTopResumedActivity) {
            this.val$isTopResumedActivity = val$isTopResumedActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!WebAppViewerActivity.this.f86011n && WebAppViewerActivity.this.m93461v5(this.val$isTopResumedActivity)) {
                Log.d("xxxxxx::", "notify:true");
                WebAppViewerActivity.this.f86012o = System.currentTimeMillis();
                EventBus.getDefault().post(new C23247c0(this.val$isTopResumedActivity));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerActivity$e */
    public class C23321e implements InterfaceC8254e {
        public C23321e() {
        }

        @Override // com.chaoxing.mobile.activity.InterfaceC8254e
        /* renamed from: b */
        public void mo31482b() {
            WebAppViewerActivity.this.m93463x5();
        }

        @Override // com.chaoxing.mobile.activity.InterfaceC8254e
        /* renamed from: a */
        public void mo31481a() {
        }

        @Override // com.chaoxing.mobile.activity.InterfaceC8254e
        /* renamed from: c */
        public void mo31483c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerActivity$f */
    public class C23322f extends BroadcastReceiver {
        public C23322f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (WebAppViewerActivity.this.f85999b == null || WebAppViewerActivity.this.f85999b.m93541Z9() == null) {
                return;
            }
            WebAppViewerActivity.this.f85999b.m93541Z9().m106556z();
            WebAppViewerActivity.this.f85999b.m93577wa(1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerActivity$g */
    public class C23323g extends OrientationEventListener {
        public C23323g(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int orientation) {
            if (orientation > 350 || orientation < 20) {
                if (WebAppViewerActivity.this.f86009l == 0) {
                    return;
                }
                WebAppViewerActivity.this.f86009l = 0;
                WebAppViewerActivity.this.m93464y5();
            } else if (orientation <= 70 || orientation >= 110) {
                if (orientation <= 160 || orientation >= 200) {
                    if (orientation > 250 && orientation < 290) {
                        if (WebAppViewerActivity.this.f86009l == 1) {
                            return;
                        }
                        WebAppViewerActivity.this.f86009l = 1;
                        WebAppViewerActivity.this.m93464y5();
                    }
                } else {
                    if (WebAppViewerActivity.this.f86009l == 2) {
                        return;
                    }
                    WebAppViewerActivity.this.f86009l = 2;
                    WebAppViewerActivity.this.m93464y5();
                }
            } else {
                if (WebAppViewerActivity.this.f86009l == 3) {
                    return;
                }
                WebAppViewerActivity.this.f86009l = 3;
                WebAppViewerActivity.this.m93464y5();
            }
            WebViewerParams webViewerParams = WebAppViewerActivity.this.f85998a;
            if (webViewerParams == null || webViewerParams.getAutoRotateFlag() != 1) {
                return;
            }
            WebAppViewerActivity.this.m93442A5();
        }
    }

    /* renamed from: l5 */
    private boolean m93455l5() {
        try {
            return Settings.System.getInt(getContentResolver(), "accelerometer_rotation") == 1;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m93442A5() {
        int i11 = this.f86009l;
        if (i11 == 0) {
            setRequestedOrientation(1);
            return;
        }
        if (i11 == 1) {
            setRequestedOrientation(0);
        } else if (i11 == 2) {
            setRequestedOrientation(9);
        } else {
            if (i11 != 3) {
                return;
            }
            setRequestedOrientation(8);
        }
    }

    /* renamed from: j5 */
    private void m93454j5() {
        int i11 = this.f86000c + 1;
        this.f86000c = i11;
        if (i11 >= 2) {
            C8104e.m30969l().m30975h();
            this.f86000c = 0;
            return;
        }
        C6518a.m23605j(this, C8207R.string.hint_app_exit).m23623s();
        this.f86001d.cancel();
        Timer timer = new Timer();
        this.f86001d = timer;
        timer.schedule(new C23318b(), C23470c.f86893b);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        LiveData<Boolean> liveDataM93511K9;
        C23294q c23294q = this.f86006i;
        if (c23294q != null && c23294q.m93318d()) {
            this.f86006i.m93317c();
        }
        WebAppViewerFragment webAppViewerFragment = this.f85999b;
        if (webAppViewerFragment == null || (liveDataM93511K9 = webAppViewerFragment.m93511K9()) == null) {
            super.finish();
        } else {
            liveDataM93511K9.observe(this, new C23319c());
        }
    }

    /* renamed from: n5 */
    public C23294q m93457n5() {
        return this.f86006i;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f86002e != null) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f86002e);
        }
        C23323g c23323g = this.f86005h;
        if (c23323g != null) {
            c23323g.disable();
        }
        this.f86006i.m93319e();
        super.onDestroy();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        if (this.f86006i.m93318d()) {
            this.f86006i.m93317c();
        }
    }

    /* renamed from: q5 */
    public final String m93458q5(int orientation) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orientation", orientation);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: s5 */
    public final String m93459s5(int keyCode) {
        JSONObject jSONObject = new JSONObject();
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (keyCode != 24) {
            if (keyCode == 25) {
                jSONObject.put("status", 2);
            }
            return jSONObject.toString();
        }
        jSONObject.put("status", 1);
        return jSONObject.toString();
    }

    /* renamed from: u5 */
    public WebClient m93460u5() {
        WebAppViewerFragment webAppViewerFragment = this.f85999b;
        if (webAppViewerFragment != null) {
            return webAppViewerFragment.m93541Z9();
        }
        return null;
    }

    /* renamed from: v5 */
    public final boolean m93461v5(boolean hasFocus) {
        WebAppViewerFragment webAppViewerFragment = this.f85999b;
        if (webAppViewerFragment == null || !webAppViewerFragment.isAdded() || hasFocus || !this.f85999b.m93568ma()) {
            return false;
        }
        return this.f86012o == 0 || System.currentTimeMillis() - this.f86012o >= this.f85999b.m93543aa();
    }

    /* renamed from: w5 */
    public void m93462w5() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f85997q);
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f86002e, intentFilter);
    }

    /* renamed from: x5 */
    public final void m93463x5() {
        C23323g c23323g = new C23323g(this);
        this.f86005h = c23323g;
        if (c23323g.canDetectOrientation()) {
            this.f86005h.enable();
        } else {
            this.f86005h.disable();
        }
    }

    /* renamed from: y5 */
    public final void m93464y5() {
        WebAppViewerFragment webAppViewerFragment;
        if (!this.f86010m || (webAppViewerFragment = this.f85999b) == null) {
            return;
        }
        webAppViewerFragment.m93507Ha("CLIENT_ORIENTATION_EVENT", m93458q5(this.f86009l));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.InterfaceC22900b
    /* renamed from: z4 */
    public void mo91925z4(AbstractC22908c androidBackInterceptor) {
        this.f86004g = androidBackInterceptor;
    }

    /* renamed from: z5 */
    public void m93465z5(WebAppViewerFragment.OnLoadUrlListener onLoadUrlListener) {
        this.f86007j = onLoadUrlListener;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public void m93456i5() {
        View currentFocus = getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(this);
        }
        C26119y.m106911a0(this, currentFocus);
        WebViewerParams webViewerParams = this.f85998a;
        if (webViewerParams != null && webViewerParams.getSystemBtnCanBack() == 1) {
            m93454j5();
            return;
        }
        WebAppViewerFragment webAppViewerFragment = this.f85999b;
        if (webAppViewerFragment != null && webAppViewerFragment.isAdded()) {
            this.f85999b.m93572sa();
        }
        if (this.f86006i.m93318d()) {
            this.f86006i.m93317c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ValueCallback<Uri> valueCallbackM106539i;
        Uri uriFromFile;
        String strM106537g;
        WebAppViewerFragment webAppViewerFragment;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 20565) {
            if (data != null) {
                int intExtra = data.getIntExtra("level", -1);
                if (intExtra != -1) {
                    if (intExtra > 0) {
                        data.putExtra("level", intExtra - 1);
                        setResult(-1, data);
                        finish();
                        return;
                    }
                    return;
                }
                String stringExtra = data.getStringExtra("value");
                if (stringExtra != null && (webAppViewerFragment = this.f85999b) != null) {
                    webAppViewerFragment.m93507Ha("CLIENT_WEB_EXTRAINFO", stringExtra);
                }
                if (data.getBooleanExtra("goBack", false)) {
                    setResult(-1, data);
                    finish();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 34928) {
            setResult(-1, data);
            finish();
            return;
        }
        if (requestCode == 12 && (valueCallbackM106539i = this.f85999b.m93541Z9().m106539i()) != null) {
            if (resultCode == -1) {
                if (data != null && resultCode == -1) {
                    uriFromFile = data.getData();
                } else {
                    uriFromFile = null;
                }
                if (uriFromFile == null && data == null) {
                    if (this.f85999b.m93541Z9().m106537g() == null) {
                        strM106537g = "";
                    } else {
                        strM106537g = this.f85999b.m93541Z9().m106537g();
                    }
                    File file = new File(strM106537g);
                    if (file.exists()) {
                        uriFromFile = Uri.fromFile(file);
                        sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriFromFile));
                    }
                }
                C6335d.m22919d().mo22909i(WebAppViewerActivity.class.getSimpleName(), "path:" + this.f85999b.m93541Z9().m106537g() + ", " + uriFromFile);
                valueCallbackM106539i.onReceiveValue(uriFromFile);
                this.f85999b.m93541Z9().m106523F(null);
                return;
            }
            valueCallbackM106539i.onReceiveValue(null);
            this.f85999b.m93541Z9().m106523F(null);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        View currentFocus = getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(this);
        }
        C26119y.m106911a0(this, currentFocus);
        WebAppViewerFragment webAppViewerFragment = this.f85999b;
        if (webAppViewerFragment != null && webAppViewerFragment.isAdded() && this.f85999b.hasPrevious()) {
            this.f85999b.onBackPressed();
            return;
        }
        WebViewerParams webViewerParams = this.f85998a;
        if (webViewerParams != null && webViewerParams.getSystemBtnCanBack() == 1) {
            m93454j5();
            return;
        }
        WebAppViewerFragment webAppViewerFragment2 = this.f85999b;
        if (webAppViewerFragment2 != null && webAppViewerFragment2.isAdded()) {
            this.f85999b.m93572sa();
        }
        if (this.f86006i.m93318d()) {
            this.f86006i.m93317c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_web_app_viewer);
        C8121c.m31110c(this).m31127l(this.f86008k);
        this.f86006i = new C23294q(this);
        this.f86002e = new C23322f();
        this.f86010m = m93455l5();
        WebViewerParams webViewerParams = (WebViewerParams) getIntent().getParcelableExtra("webViewerParams");
        this.f85998a = webViewerParams;
        if (webViewerParams == null) {
            String stringExtra = getIntent().getStringExtra("url");
            if (!TextUtils.isEmpty(stringExtra)) {
                String stringExtra2 = getIntent().getStringExtra("extras");
                String stringExtra3 = getIntent().getStringExtra("title");
                WebViewerParams webViewerParams2 = new WebViewerParams();
                this.f85998a = webViewerParams2;
                webViewerParams2.setUrl(stringExtra);
                this.f85998a.setTitle(stringExtra3);
                this.f85998a.setExtras(stringExtra2);
                this.f85998a.setUseClientTool(getIntent().getIntExtra("useClientTool", 0));
            }
        }
        if (!PrivacyPolicyHelper.m31548e(this) && AccountManager.m97946E().m98012c0()) {
            PrivacyPolicyHelper.m31545b(this, this.f86013p);
        } else {
            m93463x5();
        }
        if (this.f85998a != null) {
            WebAppViewerFragment webAppViewerFragmentMo49699t5 = mo49699t5();
            this.f85999b = webAppViewerFragmentMo49699t5;
            webAppViewerFragmentMo49699t5.m93540Ya(this.f86007j);
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.container, this.f85999b).commit();
        }
        m93462w5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        WebViewerParams webViewerParams;
        WebViewerParams webViewerParams2;
        NBSActionInstrumentation.onKeyDownAction(keyCode);
        if (keyCode == 4) {
            AbstractC22908c abstractC22908c = this.f86004g;
            if (abstractC22908c != null) {
                return abstractC22908c.mo91951a();
            }
            return super.onKeyDown(keyCode, event);
        }
        if (keyCode == 24) {
            if (this.f85999b != null && (webViewerParams2 = this.f85998a) != null && webViewerParams2.getVolumeEnable() == 1) {
                this.f85999b.m93507Ha("CLIENT_VOLUME_CONTROL", m93459s5(keyCode));
                return true;
            }
        } else if (keyCode == 25 && this.f85999b != null && (webViewerParams = this.f85998a) != null && webViewerParams.getVolumeEnable() == 1) {
            this.f85999b.m93507Ha("CLIENT_VOLUME_CONTROL", m93459s5(keyCode));
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f86011n = true;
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
        this.f86011n = false;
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

    @Override // android.app.Activity
    public void onTopResumedActivityChanged(boolean isTopResumedActivity) {
        super.onTopResumedActivityChanged(isTopResumedActivity);
        this.f86003f.removeCallbacksAndMessages(null);
        this.f86003f.postDelayed(new RunnableC23320d(isTopResumedActivity), 1000L);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
    }

    /* renamed from: t5 */
    public WebAppViewerFragment mo49699t5() {
        return WebAppViewerFragment.m93490ra(getIntent().getStringExtra(WebAppViewerFragment.f86021C0), this.f85998a);
    }
}
