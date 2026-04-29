package com.chaoxing.mobile.datamigration;

import android.R;
import android.app.AppOpsManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.datamigration.DataMigrationActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DataMigrationActivity extends BaseActivity {

    /* renamed from: a */
    public static final int f41382a = 65281;

    /* renamed from: b */
    public static final int f41383b = 65282;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.datamigration.DataMigrationActivity$a */
    public class DialogInterfaceOnClickListenerC12030a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12030a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DataMigrationActivity.this.m46368b5(false);
        }
    }

    /* renamed from: X4 */
    public final boolean m46366X4() {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) getApplication().getSystemService("appops");
            Class cls = Integer.TYPE;
            return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class).invoke(appOpsManager, 60, Integer.valueOf(Binder.getCallingUid()), getPackageName())).intValue() == 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: a5 */
    public final void m46367a5(int requestCode) {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivityForResult(intent, requestCode);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b5 */
    public final void m46368b5(boolean onRequestPermissionDialog) {
        if (ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") == 0 || m46366X4()) {
            DataMigrationFragment dataMigrationFragment = new DataMigrationFragment();
            dataMigrationFragment.setCancelable(false);
            dataMigrationFragment.show(getSupportFragmentManager(), DataMigrationFragment.class.getName());
        } else if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.READ_EXTERNAL_STORAGE")) {
            new AlertDialog.Builder(this).setMessage(C8207R.string.data_migration_request_permission_rationale_storage).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: ug.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    DataMigrationActivity.m46364U4(this.f147862a, dialogInterface, i11);
                }
            }).setCancelable(false).show();
        } else if (onRequestPermissionDialog) {
            new AlertDialog.Builder(this).setMessage(C8207R.string.data_migration_request_permission_setting_storage).setPositiveButton(C8207R.string.data_migration_storage_button, new DialogInterface.OnClickListener() { // from class: ug.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    this.f147863a.m46367a5(65282);
                }
            }).setCancelable(false).show();
        } else {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 65281);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m46364U4(DataMigrationActivity dataMigrationActivity, DialogInterface dialogInterface, int i11) {
        dataMigrationActivity.getClass();
        ActivityCompat.requestPermissions(dataMigrationActivity, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 65281);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65282) {
            m46368b5(true);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_data_migrate);
        C8121c.m31110c(this).m31129n(false);
        if (ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") != 0 && !ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.READ_EXTERNAL_STORAGE") && !m46366X4()) {
            DialogC8106g dialogC8106g = new DialogC8106g(this);
            dialogC8106g.m31044y(C8207R.string.data_migration_request_permission_rationale_storage);
            dialogC8106g.m31026K(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC12030a());
            dialogC8106g.show();
        } else {
            m46368b5(false);
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 65281) {
            m46368b5(true);
        }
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
