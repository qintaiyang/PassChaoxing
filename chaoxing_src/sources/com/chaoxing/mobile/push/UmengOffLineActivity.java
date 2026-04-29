package com.chaoxing.mobile.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.SplashActivity;
import com.chaoxing.mobile.messagecenter.MessageProfile;
import com.chaoxing.study.account.AccountManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.UmengNotifyClick;
import com.umeng.message.entity.UMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UmengOffLineActivity extends Activity {

    /* renamed from: b */
    public static String f76046b = "com.chaoxing.mobile.push.UmengOffLineActivity";

    /* renamed from: a */
    public final UmengNotifyClick f76047a = new C20708a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.UmengOffLineActivity$a */
    public class C20708a extends UmengNotifyClick {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.push.UmengOffLineActivity$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$body;

            public a(final String val$body) {
                this.val$body = val$body;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6335d.m22919d().mo22909i(UmengOffLineActivity.f76046b, this.val$body);
                if (!TextUtils.isEmpty(this.val$body)) {
                    Intent intent = new Intent();
                    intent.putExtra(RemoteMessageConst.MSGBODY, this.val$body);
                    intent.setClass(UmengOffLineActivity.this, SplashActivity.class);
                    UmengOffLineActivity.this.startActivity(intent);
                    UmengOffLineActivity.this.finish();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C20708a() {
        }

        @Override // com.umeng.message.UmengNotifyClick
        public void onMessage(UMessage msg) {
            String string = msg.getRaw().toString();
            C6335d.m22919d().mo22905d(UmengOffLineActivity.f76046b, "body: " + string);
            if (!TextUtils.isEmpty(string)) {
                UmengOffLineActivity.this.runOnUiThread(new a(string));
            }
        }
    }

    /* renamed from: b */
    public Intent m81868b(Context context, String title, String message, String customMessage) {
        MessageProfile messageProfileM81979b = C20724p.m81979b(customMessage, true);
        if (messageProfileM81979b == null) {
            return null;
        }
        messageProfileM81979b.setUid(AccountManager.m97946E().m97969F().getUid());
        Intent intentM81951r = C20722n.m81951r(context, messageProfileM81979b);
        if (intentM81951r != null) {
            return intentM81951r;
        }
        return null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C8207R.layout.activity_mipush);
        this.f76047a.onCreate(this, getIntent());
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f76047a.onNewIntent(intent);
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
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
