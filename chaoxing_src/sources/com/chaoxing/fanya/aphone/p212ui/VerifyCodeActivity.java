package com.chaoxing.fanya.aphone.p212ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.course.VerificationHelper;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p746lm.InterfaceC37478d;
import p963tb.C40266a;
import p963tb.C40267b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VerifyCodeActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public Context f21867a;

    /* renamed from: b */
    public EditText f21868b;

    /* renamed from: c */
    public ImageView f21869c;

    /* renamed from: d */
    public Button f21870d;

    /* renamed from: e */
    public String f21871e;

    /* renamed from: f */
    public String f21872f;

    /* renamed from: g */
    public TextView f21873g;

    /* renamed from: h */
    public String f21874h;

    /* renamed from: i */
    public LinearLayout f21875i;

    /* renamed from: j */
    public Handler f21876j = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.VerifyCodeActivity$a */
    public class C6937a implements InterfaceC39534f<ResponseBody> {
        public C6937a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            ResponseBody responseBodyM160413a;
            byte[] bArrBytes;
            try {
                if (response.m160417g() && !VerifyCodeActivity.this.isFinishing() && (responseBodyM160413a = response.m160413a()) != null && (bArrBytes = responseBodyM160413a.bytes()) != null) {
                    VerifyCodeActivity.this.f21869c.setImageBitmap(NBSBitmapFactoryInstrumentation.decodeByteArray(bArrBytes, 0, bArrBytes.length));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> apiResponse, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.VerifyCodeActivity$b */
    public class C6938b implements Observer<C32518b<String>> {
        public C6938b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (apiResponse.m132375f()) {
                VerifyCodeActivity.this.f21875i.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                VerifyCodeActivity.this.f21875i.setVisibility(8);
                VerifyCodeActivity.this.m25707b5(apiResponse);
            } else if (apiResponse.m132373d()) {
                VerifyCodeActivity.this.f21875i.setVisibility(8);
            }
        }
    }

    /* renamed from: c5 */
    private void m25704c5(View view) {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    private void initView() {
        this.f21873g = (TextView) findViewById(C8207R.id.tvRefresh);
        this.f21870d = (Button) findViewById(C8207R.id.btnVerifyCode);
        this.f21868b = (EditText) findViewById(C8207R.id.etVerifyCode);
        this.f21869c = (ImageView) findViewById(C8207R.id.ivVerifyCode);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.pbWait);
        this.f21875i = linearLayout;
        linearLayout.setVisibility(8);
        this.f21873g.setOnClickListener(this);
        this.f21870d.setOnClickListener(this);
    }

    /* renamed from: X4 */
    public final void m25705X4() {
        m25706a5(this.f21871e);
        this.f21868b.setText("");
    }

    /* renamed from: a5 */
    public final void m25706a5(final String url) {
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154196x1(url).mo160392i(new C6937a());
    }

    /* renamed from: b5 */
    public final void m25707b5(@NonNull C32518b<String> apiResponse) {
        if (C26117w.m106865q(apiResponse.f125855c)) {
            return;
        }
        try {
            if (!new JSONObject(apiResponse.f125855c).optBoolean("success")) {
                C6518a.m23606k(this.f21867a, C40266a.f146609h).m23623s();
                m25705X4();
                return;
            }
            VerificationHelper.m88082c().m88085e();
            C6518a.m23606k(this.f21867a, C40266a.f146608g).m23623s();
            m25704c5(this.f21868b);
            setResult(-1);
            finish();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e5 */
    public final void m25708e5(String name, String code, String path) {
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154156k0(new StringBuilder(path + "?" + name + "=" + code).toString()).observe(this, new C6938b());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        m25704c5(this.f21868b);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.tvRefresh) {
            m25706a5(this.f21871e);
        } else if (id2 == C8207R.id.btnVerifyCode) {
            this.f21875i.setVisibility(0);
            m25708e5(this.f21874h, this.f21868b.getText().toString(), this.f21872f);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.verify_code);
        C8121c.m31110c(this).m31129n(false);
        this.f21867a = this;
        initView();
        Intent intent = getIntent();
        this.f21874h = intent.getStringExtra("name");
        intent.getStringExtra("description");
        this.f21871e = intent.getStringExtra("imgUrl");
        this.f21872f = intent.getStringExtra("path");
        m25705X4();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
