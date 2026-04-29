package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.scan.C6475c;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.scan.ScanResult;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MissionControlActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public Button f44157a;

    /* renamed from: b */
    public Button f44158b;

    /* renamed from: c */
    public TextView f44159c;

    /* renamed from: d */
    public ImageView f44160d;

    /* renamed from: e */
    public Clazz f44161e;

    /* renamed from: f */
    public ActivityResultLauncher<ScanOptions> f44162f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionControlActivity$a */
    public class C12885a extends ActivityResultContract<ScanOptions, ScanResult> {
        public C12885a() {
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
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionControlActivity$b */
    public class C12886b implements ActivityResultCallback<ScanResult> {
        public C12886b() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ScanResult result) {
            ScanResult.Scan[] scanArr;
            if (result == null || (scanArr = result.scans) == null) {
                return;
            }
            MissionControlActivity.this.m49796U4(scanArr[0].content);
        }
    }

    /* renamed from: W4 */
    private void m49795W4() {
        this.f44162f.launch(null);
    }

    /* renamed from: U4 */
    public final void m49796U4(String isbn) {
        String str;
        try {
            WebViewerParams webViewerParams = new WebViewerParams();
            if (isbn != null) {
                String strM86601A5 = C21883s.m86601A5(this.f44161e.f23564id);
                if (isbn.contains("?")) {
                    str = isbn + "&backurl=" + URLEncoder.encode(strM86601A5, "utf-8");
                } else {
                    str = isbn + "?backurl=" + URLEncoder.encode(strM86601A5, "utf-8");
                }
                webViewerParams.setUrl(str);
                webViewerParams.setUseClientTool(2);
                Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                startActivity(intent);
            }
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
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
        } else if (id2 == C8207R.id.iv_scan) {
            m49795W4();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_mission_control);
        this.f44161e = (Clazz) getIntent().getParcelableExtra("clazz");
        findViewById(C8207R.id.btnLeft).setOnClickListener(this);
        findViewById(C8207R.id.iv_scan).setOnClickListener(this);
        this.f44162f = registerForActivityResult(new C12885a(), new C12886b());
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
