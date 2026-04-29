package com.chaoxing.android.scan;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class InputCodeActivity extends AppCompatActivity {

    /* renamed from: d */
    public static final String f19890d = "inputCode";

    /* renamed from: a */
    public Toolbar f19891a;

    /* renamed from: b */
    public EditText f19892b;

    /* renamed from: c */
    public Button f19893c;

    private void initView() {
        Toolbar toolbar = (Toolbar) findViewById(C6451R.id.toolbar);
        this.f19891a = toolbar;
        toolbar.setNavigationContentDescription(C6451R.string.cx_scan_content_description_navigation_back);
        this.f19891a.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.scan.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputCodeActivity.m23442T4(this.f20009a, view);
            }
        });
        EditText editText = (EditText) findViewById(C6451R.id.etCode);
        this.f19892b = editText;
        editText.requestFocus();
        Button button = (Button) findViewById(C6451R.id.btnConfirm);
        this.f19893c = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.scan.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputCodeActivity.m23440O4(this.f20010a, view);
            }
        });
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m23440O4(InputCodeActivity inputCodeActivity, View view) {
        inputCodeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        String strTrim = inputCodeActivity.f19892b.getText().toString().trim();
        if (strTrim.length() == 0) {
            Toast.makeText(inputCodeActivity, C6451R.string.cx_scan_toast_input_isbn_code, 0).show();
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(f19890d, strTrim);
        inputCodeActivity.setResult(-1, intent);
        inputCodeActivity.finish();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: Q4 */
    public static /* synthetic */ WindowInsetsCompat m23441Q4(AppBarLayout appBarLayout, int i11, View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(appBarLayout.getPaddingStart(), i11 + windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).f152649top, appBarLayout.getPaddingEnd(), appBarLayout.getPaddingBottom());
        return WindowInsetsCompat.CONSUMED;
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m23442T4(InputCodeActivity inputCodeActivity, View view) {
        inputCodeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        inputCodeActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void setSystemUI() {
        boolean z11;
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if ((getResources().getConfiguration().uiMode & 48) != 32) {
            z11 = true;
        } else {
            z11 = false;
        }
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(z11);
        insetsController.setAppearanceLightNavigationBars(z11);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        final AppBarLayout appBarLayout = (AppBarLayout) findViewById(C6451R.id.appBarLayout);
        final int paddingTop = appBarLayout.getPaddingTop();
        ViewCompat.setOnApplyWindowInsetsListener(appBarLayout, new OnApplyWindowInsetsListener() { // from class: com.chaoxing.android.scan.d
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return InputCodeActivity.m23441Q4(appBarLayout, paddingTop, view, windowInsetsCompat);
            }
        });
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C6451R.layout.cx_scan_activity_input_code);
        setSystemUI();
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
