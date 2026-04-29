package com.chaoxing.study.scan;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.android.scan.C6475c;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.scan.ScanResult;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.main.C16968f;
import com.fanzhou.C25727R;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class JumpToScanActivity extends AppCompatActivity {

    /* renamed from: e */
    public static String f93994e = "options";

    /* renamed from: a */
    public ScanOptions f93995a;

    /* renamed from: b */
    public C24714e f93996b;

    /* renamed from: c */
    public C16968f f93997c;

    /* renamed from: d */
    public ActivityResultLauncher<ScanOptions> f93998d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.scan.JumpToScanActivity$a */
    public class C24710a extends ActivityResultContract<ScanOptions, ScanResult> {
        public C24710a() {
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
    /* renamed from: com.chaoxing.study.scan.JumpToScanActivity$b */
    public class C24711b implements ActivityResultCallback<ScanResult> {
        public C24711b() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ScanResult result) {
            if (result != null) {
                try {
                    if (result.scans != null) {
                        JumpToScanActivity.this.f93996b.f94004b = false;
                        JumpToScanActivity.this.f93997c.m65736s(result.scans[0].content);
                    }
                } finally {
                    if (!JumpToScanActivity.this.f93996b.f94004b) {
                        JumpToScanActivity.this.finish();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.scan.JumpToScanActivity$c */
    public class DialogInterfaceOnClickListenerC24712c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24712c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            JumpToScanActivity.this.f93998d.launch(new ScanOptions.C6453b().m23463c(true).m23462b(true).m23461a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.scan.JumpToScanActivity$d */
    public class DialogInterfaceOnClickListenerC24713d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24713d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            JumpToScanActivity.this.m101083U4();
            JumpToScanActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.scan.JumpToScanActivity$e */
    public static class C24714e {

        /* renamed from: a */
        public final JumpToScanActivity f94003a;

        /* renamed from: b */
        public boolean f94004b;

        /* renamed from: c */
        public void m101088c() {
            this.f94004b = true;
        }

        public C24714e(@NonNull JumpToScanActivity activity) {
            this.f94003a = activity;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        JniLib.m107279cV(JumpToScanActivity.class, this, savedInstanceState, Integer.valueOf(InterfaceC32369r.f125141E0));
    }

    /* renamed from: W4 */
    public static Intent m101082W4(@NonNull Context context, @Nullable ScanOptions options) {
        Intent intent = new Intent(context, (Class<?>) JumpToScanActivity.class);
        intent.putExtra(f93994e, options);
        return intent;
    }

    /* renamed from: U4 */
    public void m101083U4() {
        Intent intent = new Intent(this, (Class<?>) BookShelf.class);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    /* renamed from: X4 */
    public final void m101084X4() {
        new CustomerDialog(this).m24883z(C25727R.string.already_add_to_bookshelf).m24862G(C25727R.string.goto_bookshelf, new DialogInterfaceOnClickListenerC24713d()).m24867L(C25727R.string.continue_to_scan, new DialogInterfaceOnClickListenerC24712c()).show();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 993) {
            if (resultCode == 1) {
                m101084X4();
            } else {
                finish();
            }
        }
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

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("started", true);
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
