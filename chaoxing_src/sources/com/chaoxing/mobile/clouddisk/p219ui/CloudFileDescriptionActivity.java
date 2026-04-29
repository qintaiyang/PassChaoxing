package com.chaoxing.mobile.clouddisk.p219ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.CloudTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudFileDescriptionActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: g */
    public static final String f35685g = "在电脑端登录超星网站个人空间（登录地址：i.chaoxing.com），在“电脑同步云盘”页面上传文件";

    /* renamed from: h */
    public static final String f35686h = "在电脑上下载安装“超星云盘”客户端软件（下载地址：pan.chaoxing.com），拷贝文件至“电脑同步云盘”文件夹";

    /* renamed from: a */
    public Button f35687a;

    /* renamed from: b */
    public TextView f35688b;

    /* renamed from: c */
    public CloudTextView f35689c;

    /* renamed from: d */
    public CloudTextView f35690d;

    /* renamed from: e */
    public TextView f35691e;

    /* renamed from: f */
    public View f35692f;

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f35687a = button;
        button.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f35688b = textView;
        textView.setVisibility(0);
        this.f35688b.setText(getResources().getString(C8207R.string.bookCollections_PCSyncCloudDrive));
        this.f35689c = (CloudTextView) findViewById(C8207R.id.tvTip1);
        this.f35690d = (CloudTextView) findViewById(C8207R.id.tvTip2);
        this.f35691e = (TextView) findViewById(C8207R.id.tvTip3);
        View viewFindViewById = findViewById(C8207R.id.description_layout);
        this.f35692f = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f35689c.setText(f35685g);
        this.f35690d.setText(f35686h);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cloud_file_description);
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
