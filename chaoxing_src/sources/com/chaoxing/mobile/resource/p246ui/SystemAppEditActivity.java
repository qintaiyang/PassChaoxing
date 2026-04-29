package com.chaoxing.mobile.resource.p246ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.Resource;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SystemAppEditActivity extends DefaultFragmentActivity {

    /* renamed from: a */
    public Button f79254a;

    /* renamed from: b */
    public TextView f79255b;

    /* renamed from: c */
    public TextView f79256c;

    /* renamed from: d */
    public LinearLayout f79257d;

    /* renamed from: e */
    public Resource f79258e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.SystemAppEditActivity$a */
    public class ViewOnClickListenerC21558a implements View.OnClickListener {
        public ViewOnClickListenerC21558a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SystemAppEditActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.SystemAppEditActivity$b */
    public class ViewOnClickListenerC21559b implements View.OnClickListener {
        public ViewOnClickListenerC21559b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SystemAppEditActivity.this.m85047T4();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f79254a = button;
        button.setOnClickListener(new ViewOnClickListenerC21558a());
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f79255b = textView;
        textView.setText(getString(C8207R.string.folder_move_to));
        this.f79256c = (TextView) findViewById(C8207R.id.tvFolderName);
        Resource resource = this.f79258e;
        if (resource != null) {
            if (resource.getCfid() == 0) {
                this.f79256c.setText(getString(C8207R.string.note_root));
            } else {
                this.f79256c.setText(getString(C8207R.string.system_app));
            }
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.llFolder);
        this.f79257d = linearLayout;
        linearLayout.setOnClickListener(new ViewOnClickListenerC21559b());
    }

    /* renamed from: T4 */
    public final void m85047T4() {
        if (this.f79258e.getCfid() == 0) {
            this.f79258e.setCfid(-1L);
        } else {
            this.f79258e.setCfid(0L);
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("resource", this.f79258e);
        intent.putExtra("data", bundle);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_system_app_edit);
        this.f79258e = (Resource) getIntent().getParcelableExtra("resource");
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
