package com.fanzhou.upload.book;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.download.C6857d;
import com.chaoxing.download.C6858e;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AlertDialogActivity extends DefaultActivity {

    /* renamed from: a */
    public Button f100186a;

    /* renamed from: b */
    public Button f100187b;

    /* renamed from: c */
    public LinearLayout f100188c;

    /* renamed from: d */
    public View f100189d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.upload.book.AlertDialogActivity$a */
    public class ViewOnClickListenerC26092a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f100190a;

        public ViewOnClickListenerC26092a(final String val$id) {
            this.f100190a = val$id;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AlertDialogActivity.this.m106563U4(this.f100190a, 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.upload.book.AlertDialogActivity$b */
    public class ViewOnClickListenerC26093b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f100192a;

        public ViewOnClickListenerC26093b(final String val$id) {
            this.f100192a = val$id;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AlertDialogActivity.this.m106563U4(this.f100192a, 2);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: T4 */
    private void m106562T4() {
        this.f100187b = (Button) findViewById(C25727R.id.btnCancel);
        this.f100186a = (Button) findViewById(C25727R.id.btnOk);
        this.f100189d = findViewById(C25727R.id.vDividerLine);
        LinearLayout linearLayout = (LinearLayout) findViewById(C25727R.id.vContent);
        this.f100188c = linearLayout;
        linearLayout.setVisibility(0);
        this.f100186a.setVisibility(0);
        this.f100187b.setVisibility(0);
        this.f100186a.setText("继续");
        this.f100187b.setText(EditorForHtmlFragment.f41743O1);
        this.f100189d.setVisibility(0);
        String stringExtra = getIntent().getStringExtra("id");
        String stringExtra2 = getIntent().getStringExtra("msg");
        TextView textView = (TextView) LayoutInflater.from(this).inflate(C25727R.layout.customer_dialog_message, (ViewGroup) null).findViewById(C25727R.id.tvMessage);
        textView.setText(stringExtra2);
        this.f100188c.addView(textView);
        this.f100186a.setOnClickListener(new ViewOnClickListenerC26092a(stringExtra));
        this.f100187b.setOnClickListener(new ViewOnClickListenerC26093b(stringExtra));
    }

    /* renamed from: U4 */
    public final void m106563U4(String taskId, int status) {
        C6858e c6858eM25090j = C6857d.m25090j(taskId);
        if (c6858eM25090j != null) {
            c6858eM25090j.m25118M(status);
        }
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        setFinishOnTouchOutside(false);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.customer_dialog);
        m106562T4();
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
    }
}
