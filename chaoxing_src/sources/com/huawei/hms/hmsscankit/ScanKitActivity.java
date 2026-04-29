package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.huawei.hms.hmsscankit.DialogInterfaceC27480a;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanBase;
import com.huawei.hms.scankit.C27555R;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27795w7;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ScanKitActivity extends Activity {
    private static final int REQUEST_SETTING_DETAILS = 1;
    private static final String TAG = "ScanKitActivity";
    static AlertDialog alertDialog;
    static DialogInterfaceC27480a mDialog;
    private boolean hasCameraPermission;
    private OrientationEventListener mOrientationListener;
    private RemoteView remoteView;
    private int lastRotation = Integer.MAX_VALUE;
    private boolean errorReport = false;
    private boolean showGuide = false;

    private void cameraPermissionChange() {
        DialogInterfaceC27480a dialogInterfaceC27480a = mDialog;
        if (dialogInterfaceC27480a != null) {
            dialogInterfaceC27480a.dismiss();
        }
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null && alertDialog2.isShowing()) {
            alertDialog.dismiss();
        }
        if (isFinishing()) {
            return;
        }
        setResult(-1);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoSetting() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        Uri uriFromParts = Uri.fromParts("package", getPackageName(), null);
        C27718o4.m111790a(TAG, "getPackageName ", getPackageName());
        intent.setData(uriFromParts);
        startActivityForResult(intent, 1);
    }

    private void setActivityUseNotchScreen(Activity activity) {
        if (activity != null) {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            activity.getWindow().setAttributes(attributes);
        }
    }

    private void startOrientationChangeListener() {
        OrientationEventListener orientationEventListener = new OrientationEventListener(this) { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.7
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i11) {
                try {
                    int rotation = ScanKitActivity.this.getWindowManager().getDefaultDisplay().getRotation();
                    if (Math.abs(ScanKitActivity.this.lastRotation - rotation) == 2) {
                        ScanKitActivity.this.recreate();
                        Log.i(ScanKitActivity.TAG, "onOrientationChanged: currentRotation" + rotation);
                    }
                    ScanKitActivity.this.lastRotation = rotation;
                } catch (RuntimeException unused) {
                    Log.e(ScanKitActivity.TAG, "onOrientationChanged: RuntimeException");
                }
            }
        };
        this.mOrientationListener = orientationEventListener;
        orientationEventListener.enable();
    }

    @Override // android.app.Activity
    public void finish() {
        this.remoteView.onStop();
        C27795w7.f104895c = true;
        Log.i(TAG, "ScankitActivity finish");
        super.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013e  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int intExtra;
        int intExtra2;
        int i11;
        int i12;
        boolean zM112301a;
        Window window;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(C27555R.layout.scankit_layout);
        try {
        } catch (NullPointerException unused) {
            intExtra = 0;
        }
        if (getIntent() == null) {
            i12 = 0;
            i11 = 0;
            zM112301a = C27795w7.m112301a((Context) this);
            this.hasCameraPermission = zM112301a;
            if (!zM112301a) {
                if (C27795w7.m112316c()) {
                }
            }
            RemoteView remoteView = new RemoteView(this, false, i12, null, i11, this.hasCameraPermission, this.showGuide);
            this.remoteView = remoteView;
            remoteView.setOnResultCallback(new OnResultCallback() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.5
                @Override // com.huawei.hms.hmsscankit.OnResultCallback
                public void onResult(HmsScan[] hmsScanArr) {
                    HmsScan hmsScan;
                    if (hmsScanArr == null || hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || TextUtils.isEmpty(hmsScan.originalValue)) {
                        return;
                    }
                    Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult begin");
                    Intent intent = new Intent();
                    intent.putExtra(ScanUtil.RESULT_CODE, 0);
                    intent.putExtra("SCAN_RESULT", hmsScanArr[0]);
                    ScanKitActivity.this.setResult(-1, intent);
                    ScanKitActivity.this.finish();
                    Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult end");
                }
            });
            this.remoteView.setOnErrorCallback(new OnErrorCallback() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.6
                @Override // com.huawei.hms.hmsscankit.OnErrorCallback
                public void onError(int i13) {
                    Log.i(ScanKitActivity.TAG, "setOnErrorCallback: need report:" + ScanKitActivity.this.errorReport + " errorCode:" + i13);
                    if (ScanKitActivity.this.errorReport) {
                        Intent intent = new Intent();
                        intent.putExtra(ScanUtil.RESULT_CODE, i13);
                        ScanKitActivity.this.setResult(-1, intent);
                        ScanKitActivity.this.finish();
                        Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult error end");
                    }
                }
            });
            this.remoteView.onCreate(bundle);
            ((ViewGroup) findViewById(C27555R.id.ll_top)).addView(this.remoteView);
            if (Build.VERSION.SDK_INT >= 24) {
            }
            window = getWindow();
            if (window != null) {
            }
            setActivityUseNotchScreen(this);
            Log.i(TAG, "ScankitActivity on create");
            NBSAppInstrumentation.activityCreateEndIns();
        }
        intExtra = getIntent().getIntExtra(HmsScanBase.SCAN_FORMAT_FLAG, 0);
        try {
            intExtra2 = getIntent().getIntExtra(HmsScanBase.SCAN_VIEW_FLAG, 0);
        } catch (NullPointerException unused2) {
            intExtra2 = 0;
            C27718o4.m111794d(TAG, "getIntExtra can not get");
            i12 = intExtra;
            i11 = intExtra2;
            zM112301a = C27795w7.m112301a((Context) this);
            this.hasCameraPermission = zM112301a;
            if (!zM112301a) {
            }
            RemoteView remoteView2 = new RemoteView(this, false, i12, null, i11, this.hasCameraPermission, this.showGuide);
            this.remoteView = remoteView2;
            remoteView2.setOnResultCallback(new OnResultCallback() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.5
                @Override // com.huawei.hms.hmsscankit.OnResultCallback
                public void onResult(HmsScan[] hmsScanArr) {
                    HmsScan hmsScan;
                    if (hmsScanArr == null || hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || TextUtils.isEmpty(hmsScan.originalValue)) {
                        return;
                    }
                    Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult begin");
                    Intent intent = new Intent();
                    intent.putExtra(ScanUtil.RESULT_CODE, 0);
                    intent.putExtra("SCAN_RESULT", hmsScanArr[0]);
                    ScanKitActivity.this.setResult(-1, intent);
                    ScanKitActivity.this.finish();
                    Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult end");
                }
            });
            this.remoteView.setOnErrorCallback(new OnErrorCallback() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.6
                @Override // com.huawei.hms.hmsscankit.OnErrorCallback
                public void onError(int i13) {
                    Log.i(ScanKitActivity.TAG, "setOnErrorCallback: need report:" + ScanKitActivity.this.errorReport + " errorCode:" + i13);
                    if (ScanKitActivity.this.errorReport) {
                        Intent intent = new Intent();
                        intent.putExtra(ScanUtil.RESULT_CODE, i13);
                        ScanKitActivity.this.setResult(-1, intent);
                        ScanKitActivity.this.finish();
                        Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult error end");
                    }
                }
            });
            this.remoteView.onCreate(bundle);
            ((ViewGroup) findViewById(C27555R.id.ll_top)).addView(this.remoteView);
            if (Build.VERSION.SDK_INT >= 24) {
            }
            window = getWindow();
            if (window != null) {
            }
            setActivityUseNotchScreen(this);
            Log.i(TAG, "ScankitActivity on create");
            NBSAppInstrumentation.activityCreateEndIns();
        }
        try {
            this.errorReport = getIntent().getBooleanExtra(HmsScanBase.SCAN_ERROR_CHECK_FLAG, false);
            this.showGuide = getIntent().getBooleanExtra(HmsScanBase.SCAN_GUIDE_FLAG, false);
        } catch (NullPointerException unused3) {
            C27718o4.m111794d(TAG, "getIntExtra can not get");
            i12 = intExtra;
            i11 = intExtra2;
            zM112301a = C27795w7.m112301a((Context) this);
            this.hasCameraPermission = zM112301a;
            if (!zM112301a) {
            }
            RemoteView remoteView22 = new RemoteView(this, false, i12, null, i11, this.hasCameraPermission, this.showGuide);
            this.remoteView = remoteView22;
            remoteView22.setOnResultCallback(new OnResultCallback() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.5
                @Override // com.huawei.hms.hmsscankit.OnResultCallback
                public void onResult(HmsScan[] hmsScanArr) {
                    HmsScan hmsScan;
                    if (hmsScanArr == null || hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || TextUtils.isEmpty(hmsScan.originalValue)) {
                        return;
                    }
                    Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult begin");
                    Intent intent = new Intent();
                    intent.putExtra(ScanUtil.RESULT_CODE, 0);
                    intent.putExtra("SCAN_RESULT", hmsScanArr[0]);
                    ScanKitActivity.this.setResult(-1, intent);
                    ScanKitActivity.this.finish();
                    Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult end");
                }
            });
            this.remoteView.setOnErrorCallback(new OnErrorCallback() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.6
                @Override // com.huawei.hms.hmsscankit.OnErrorCallback
                public void onError(int i13) {
                    Log.i(ScanKitActivity.TAG, "setOnErrorCallback: need report:" + ScanKitActivity.this.errorReport + " errorCode:" + i13);
                    if (ScanKitActivity.this.errorReport) {
                        Intent intent = new Intent();
                        intent.putExtra(ScanUtil.RESULT_CODE, i13);
                        ScanKitActivity.this.setResult(-1, intent);
                        ScanKitActivity.this.finish();
                        Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult error end");
                    }
                }
            });
            this.remoteView.onCreate(bundle);
            ((ViewGroup) findViewById(C27555R.id.ll_top)).addView(this.remoteView);
            if (Build.VERSION.SDK_INT >= 24) {
            }
            window = getWindow();
            if (window != null) {
            }
            setActivityUseNotchScreen(this);
            Log.i(TAG, "ScankitActivity on create");
            NBSAppInstrumentation.activityCreateEndIns();
        }
        i12 = intExtra;
        i11 = intExtra2;
        zM112301a = C27795w7.m112301a((Context) this);
        this.hasCameraPermission = zM112301a;
        if (!zM112301a && this.showGuide) {
            if (C27795w7.m112316c()) {
                DialogInterfaceC27480a.c cVar = new DialogInterfaceC27480a.c(this);
                cVar.m110578b(getString(C27555R.string.permission_dialog_title)).m110575a(getString(C27555R.string.permission_dialog_info)).m110579b(getString(C27555R.string.dialog_go_setting), new DialogInterface.OnClickListener() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i13) {
                        ScanKitActivity.this.gotoSetting();
                    }
                }).m110576a(getString(C27555R.string.dialog_cancel), new DialogInterface.OnClickListener() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i13) {
                    }
                });
                DialogInterfaceC27480a dialogInterfaceC27480aM110577a = cVar.m110577a();
                mDialog = dialogInterfaceC27480aM110577a;
                dialogInterfaceC27480aM110577a.m110561c();
            } else {
                AlertDialog.Builder builder = new AlertDialog.Builder(this, getResources().getIdentifier("androidhwext:style/Theme.Emui.Dialog.Alert", null, null));
                builder.setTitle(getString(C27555R.string.permission_dialog_title)).setMessage(getString(C27555R.string.permission_dialog_info)).setPositiveButton(getString(C27555R.string.dialog_go_setting), new DialogInterface.OnClickListener() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i13) {
                        ScanKitActivity.this.gotoSetting();
                    }
                }).setNegativeButton(getString(C27555R.string.dialog_cancel), new DialogInterface.OnClickListener() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i13) {
                    }
                });
                AlertDialog alertDialogCreate = builder.create();
                alertDialog = alertDialogCreate;
                alertDialogCreate.setCanceledOnTouchOutside(false);
                alertDialog.show();
            }
        }
        RemoteView remoteView222 = new RemoteView(this, false, i12, null, i11, this.hasCameraPermission, this.showGuide);
        this.remoteView = remoteView222;
        remoteView222.setOnResultCallback(new OnResultCallback() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.5
            @Override // com.huawei.hms.hmsscankit.OnResultCallback
            public void onResult(HmsScan[] hmsScanArr) {
                HmsScan hmsScan;
                if (hmsScanArr == null || hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || TextUtils.isEmpty(hmsScan.originalValue)) {
                    return;
                }
                Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult begin");
                Intent intent = new Intent();
                intent.putExtra(ScanUtil.RESULT_CODE, 0);
                intent.putExtra("SCAN_RESULT", hmsScanArr[0]);
                ScanKitActivity.this.setResult(-1, intent);
                ScanKitActivity.this.finish();
                Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult end");
            }
        });
        this.remoteView.setOnErrorCallback(new OnErrorCallback() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.6
            @Override // com.huawei.hms.hmsscankit.OnErrorCallback
            public void onError(int i13) {
                Log.i(ScanKitActivity.TAG, "setOnErrorCallback: need report:" + ScanKitActivity.this.errorReport + " errorCode:" + i13);
                if (ScanKitActivity.this.errorReport) {
                    Intent intent = new Intent();
                    intent.putExtra(ScanUtil.RESULT_CODE, i13);
                    ScanKitActivity.this.setResult(-1, intent);
                    ScanKitActivity.this.finish();
                    Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult error end");
                }
            }
        });
        this.remoteView.onCreate(bundle);
        ((ViewGroup) findViewById(C27555R.id.ll_top)).addView(this.remoteView);
        boolean zIsInMultiWindowMode = Build.VERSION.SDK_INT >= 24 ? isInMultiWindowMode() : false;
        window = getWindow();
        if (window != null) {
            window.addFlags(201326592);
            if (zIsInMultiWindowMode) {
                window.clearFlags(134217728);
            }
        }
        setActivityUseNotchScreen(this);
        Log.i(TAG, "ScankitActivity on create");
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        this.remoteView.onRequestPermissionsResult(i11, strArr, iArr, this);
        super.onRequestPermissionsResult(i11, strArr, iArr);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        this.remoteView.onActivityResult(i11, i12, intent);
        if (i11 == 1) {
            cameraPermissionChange();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.remoteView.onDestroy();
        C27795w7.f104895c = true;
        Log.i(TAG, "ScankitActivity onDestroy");
        OrientationEventListener orientationEventListener = this.mOrientationListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.remoteView.onPause();
        Log.i(TAG, "ScankitActivity onPause");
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
        this.remoteView.onResume();
        C27795w7.f104895c = false;
        if (!this.hasCameraPermission && C27795w7.m112301a((Context) this)) {
            cameraPermissionChange();
        }
        Log.i(TAG, "ScankitActivity onResume");
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        this.remoteView.onStart();
        C27795w7.f104895c = false;
        Log.i(TAG, "ScankitActivity onStart");
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        if (!C27795w7.f104895c) {
            this.remoteView.onStop();
            C27795w7.f104895c = true;
        }
        Log.i(TAG, "ScankitActivity onStop");
    }
}
