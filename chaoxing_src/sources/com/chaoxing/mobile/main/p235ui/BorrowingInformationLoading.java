package com.chaoxing.mobile.main.p235ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.PersonalCenterInfo;
import com.chaoxing.pathserver.LoadingActivity;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BorrowingInformationLoading extends LoadingActivity {

    /* renamed from: c */
    public ArrayList<PersonalCenterInfo> f60637c;

    /* renamed from: d */
    public int f60638d;

    /* renamed from: e */
    public boolean f60639e = false;

    /* renamed from: f */
    public int f60640f = 1;

    /* renamed from: g */
    public int f60641g = 2;

    /* renamed from: h */
    public Handler f60642h = new HandlerC17011a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.BorrowingInformationLoading$a */
    public class HandlerC17011a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC17011a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == BorrowingInformationLoading.this.f60640f) {
                C6518a.m23606k(BorrowingInformationLoading.this, "相关内容为空").m23623s();
            } else if (msg.what == BorrowingInformationLoading.this.f60641g) {
                C6518a.m23605j(BorrowingInformationLoading.this, C25727R.string.message_no_network).m23623s();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.pathserver.LoadingActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f60639e = true;
        finish();
    }

    /* renamed from: a5 */
    public static int m65938a5(String url, List<PersonalCenterInfo> list) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            JSONArray jSONArray = jSONObject.getJSONArray("opacUrl");
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    PersonalCenterInfo personalCenterInfo = new PersonalCenterInfo();
                    personalCenterInfo.setOpaclendurl(jSONObjectOptJSONObject.optString("opaclendurl"));
                    personalCenterInfo.setShowName(jSONObjectOptJSONObject.optString("showName"));
                    list.add(personalCenterInfo);
                }
            }
            return jSONObject.optInt("result");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    @Override // com.chaoxing.pathserver.LoadingActivity
    /* renamed from: U4 */
    public int mo65939U4(Intent response) {
        if (!C33960f.m137136l(this)) {
            this.f60642h.sendEmptyMessage(this.f60641g);
            return 0;
        }
        this.f60638d = m65938a5(C8510b0.f27933m0, this.f60637c);
        if (this.f60639e) {
            return 0;
        }
        if (this.f60637c.size() > 0) {
            if (this.f60637c.size() == 1) {
                PersonalCenterInfo personalCenterInfo = this.f60637c.get(0);
                response.putExtra("url", personalCenterInfo.getOpaclendurl());
                response.putExtra("title", personalCenterInfo.getShowName());
                return 1;
            }
            if (this.f60637c.size() > 1) {
                response.putParcelableArrayListExtra("pcInfo", this.f60637c);
                return 2;
            }
        } else {
            this.f60642h.sendEmptyMessage(this.f60640f);
        }
        return 0;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.pathserver.LoadingActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f60637c = new ArrayList<>();
        ((TextView) findViewById(C8207R.id.tvLoading)).setText(C8207R.string.loading_data_please_wait);
        m94254T4();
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
        this.f60639e = true;
    }
}
