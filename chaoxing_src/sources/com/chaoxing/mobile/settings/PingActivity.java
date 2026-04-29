package com.chaoxing.mobile.settings;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PingActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    public static final String f80958u = "s1.ananas.chaoxing.com";

    /* renamed from: v */
    public static final String f80959v = "s2.ananas.chaoxing.com";

    /* renamed from: w */
    public static final String f80960w = "https://learn.chaoxing.com/html/printAll.html";

    /* renamed from: x */
    public static final String f80961x = "ping -c 1 -w 10 ";

    /* renamed from: y */
    public static final int f80962y = 0;

    /* renamed from: z */
    public static final int f80963z = 1;

    /* renamed from: a */
    public Button f80964a;

    /* renamed from: b */
    public Button f80965b;

    /* renamed from: c */
    public Button f80966c;

    /* renamed from: d */
    public TextView f80967d;

    /* renamed from: e */
    public TextView f80968e;

    /* renamed from: f */
    public TextView f80969f;

    /* renamed from: g */
    public TextView f80970g;

    /* renamed from: h */
    public TextView f80971h;

    /* renamed from: i */
    public TextView f80972i;

    /* renamed from: j */
    public TextView f80973j;

    /* renamed from: k */
    public TextView f80974k;

    /* renamed from: l */
    public TextView f80975l;

    /* renamed from: m */
    public TextView f80976m;

    /* renamed from: n */
    public TextView f80977n;

    /* renamed from: o */
    public TextView f80978o;

    /* renamed from: p */
    public View f80979p;

    /* renamed from: q */
    public View f80980q;

    /* renamed from: r */
    public Handler f80981r = new HandlerC21930b(this, null);

    /* renamed from: s */
    public List<String> f80982s = new ArrayList();

    /* renamed from: t */
    public List<String> f80983t = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.PingActivity$a */
    public class RunnableC21929a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$ip1;

        public RunnableC21929a(final String val$ip1) {
            this.val$ip1 = val$ip1;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (int i11 = 0; i11 < 10; i11++) {
                new ArrayList();
                List<String> listM87815a = C22009v.m87815a(PingActivity.f80961x + this.val$ip1);
                String strM87821g = C22009v.m87821g(listM87815a);
                String strM87822h = C22009v.m87822h(listM87815a);
                String strM87819e = C22009v.m87819e(listM87815a);
                String strM87820f = C22009v.m87820f(listM87815a);
                Ping ping = new Ping();
                if (strM87821g != null && strM87822h != null) {
                    Message message = new Message();
                    ping.setHost(this.val$ip1);
                    ping.setRealHost(strM87821g);
                    ping.setIp(strM87822h);
                    message.obj = ping;
                    message.what = 0;
                    PingActivity.this.f80981r.sendMessage(message);
                } else {
                    Message message2 = new Message();
                    ping.setHost(this.val$ip1);
                    message2.obj = ping;
                    message2.what = 0;
                    PingActivity.this.f80981r.sendMessage(message2);
                }
                if (strM87819e != null && strM87820f != null) {
                    PingActivity.this.f80983t.add(strM87819e);
                    PingActivity.this.f80982s.add(strM87820f);
                    Message message3 = new Message();
                    ping.setHost(this.val$ip1);
                    ping.setDelay(C22009v.m87817c(PingActivity.this.f80983t));
                    ping.setLost(C22009v.m87818d(PingActivity.this.f80982s));
                    message3.what = 1;
                    message3.obj = ping;
                    PingActivity.this.f80981r.sendMessage(message3);
                } else {
                    PingActivity.this.f80983t.add("0");
                    PingActivity.this.f80982s.add("1");
                    Message message4 = new Message();
                    ping.setHost(this.val$ip1);
                    ping.setDelay(C22009v.m87817c(PingActivity.this.f80983t));
                    ping.setLost(C22009v.m87818d(PingActivity.this.f80982s));
                    message4.what = 1;
                    message4.obj = ping;
                    PingActivity.this.f80981r.sendMessage(message4);
                }
                SystemClock.sleep(1000L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.PingActivity$b */
    public class HandlerC21930b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC21930b() {
        }

        public /* synthetic */ HandlerC21930b(PingActivity pingActivity, RunnableC21929a runnableC21929a) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            String ip2;
            String delay;
            String host;
            String realHost;
            String lost;
            NBSRunnableInstrumentation.preRunMethod(this);
            Ping ping = (Ping) msg.obj;
            if (ping != null) {
                ip2 = ping.getIp();
                host = ping.getHost();
                realHost = ping.getRealHost();
                lost = ping.getLost();
                delay = ping.getDelay();
            } else {
                ip2 = null;
                delay = null;
                host = null;
                realHost = null;
                lost = null;
            }
            PingActivity.this.f80979p.setVisibility(8);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 == 1) {
                    if (!C26117w.m106865q(delay) && C26117w.m106852d(PingActivity.f80958u, host)) {
                        PingActivity.this.f80973j.setText(lost);
                        PingActivity.this.f80975l.setText(delay);
                    } else if (!C26117w.m106865q(delay) && C26117w.m106852d(PingActivity.f80959v, host)) {
                        PingActivity.this.f80974k.setText(lost);
                        PingActivity.this.f80976m.setText(delay);
                    }
                }
            } else if (!C26117w.m106865q(host) && C26117w.m106852d(PingActivity.f80958u, host)) {
                if (!C26117w.m106865q(realHost) && !C26117w.m106865q(ip2)) {
                    PingActivity.this.f80968e.setText(realHost);
                    PingActivity.this.f80971h.setText(ip2);
                }
            } else if (!C26117w.m106865q(host) && C26117w.m106852d(PingActivity.f80959v, host) && !C26117w.m106865q(realHost) && !C26117w.m106865q(ip2)) {
                PingActivity.this.f80969f.setText(realHost);
                PingActivity.this.f80972i.setText(ip2);
                PingActivity.this.f80974k.setText(lost);
                PingActivity.this.f80976m.setText(delay);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f80964a = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btn_host1);
        this.f80965b = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) findViewById(C8207R.id.btn_host2);
        this.f80966c = button3;
        button3.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f80967d = textView;
        textView.setText("开发辅助");
        this.f80968e = (TextView) findViewById(C8207R.id.tv_real_host1);
        this.f80969f = (TextView) findViewById(C8207R.id.tv_real_host2);
        this.f80971h = (TextView) findViewById(C8207R.id.tv_ip1);
        this.f80972i = (TextView) findViewById(C8207R.id.tv_ip2);
        this.f80970g = (TextView) findViewById(C8207R.id.tv_web);
        this.f80980q = findViewById(C8207R.id.ll_web);
        findViewById(C8207R.id.ll_upload_logcat).setOnClickListener(this);
        this.f80980q.setOnClickListener(this);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_host1);
        this.f80977n = textView2;
        textView2.setText(f80958u);
        TextView textView3 = (TextView) findViewById(C8207R.id.tv_host2);
        this.f80978o = textView3;
        textView3.setText(f80959v);
        this.f80973j = (TextView) findViewById(C8207R.id.tv_miss1);
        this.f80974k = (TextView) findViewById(C8207R.id.tv_miss2);
        this.f80975l = (TextView) findViewById(C8207R.id.tv_average1);
        this.f80976m = (TextView) findViewById(C8207R.id.tv_average2);
        this.f80979p = findViewById(C8207R.id.vWaiting);
    }

    /* renamed from: j5 */
    public final void m87567j5() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setUrl(f80960w);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: l5 */
    public final void m87568l5(final String ip1) {
        this.f80983t.clear();
        this.f80982s.clear();
        this.f80979p.setVisibility(0);
        new Thread(new RunnableC21929a(ip1)).start();
    }

    /* renamed from: n5 */
    public final void m87569n5() {
        startActivity(new Intent(this, (Class<?>) UploadLogcatActivity.class));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f80979p.getVisibility() == 0) {
            this.f80979p.setVisibility(8);
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f80983t.clear();
        this.f80982s.clear();
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
            overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
        } else if (id2 == C8207R.id.btn_host1) {
            m87568l5(f80958u);
        } else if (id2 == C8207R.id.btn_host2) {
            m87568l5(f80959v);
        } else if (id2 == C8207R.id.ll_web) {
            m87567j5();
        } else if (id2 == C8207R.id.ll_upload_logcat) {
            m87569n5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_ping);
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
