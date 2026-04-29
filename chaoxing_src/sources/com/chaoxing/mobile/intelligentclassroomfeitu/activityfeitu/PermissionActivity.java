package com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.hardware.Camera;
import android.media.AudioRecord;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PermissionActivity extends Activity {

    /* renamed from: k */
    public static final int f58004k = 200;

    /* renamed from: l */
    public static final int f58005l = 300;

    /* renamed from: m */
    public static final String f58006m = "PermissionActivity";

    /* renamed from: n */
    public static String[] f58007n = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: o */
    public static String[] f58008o = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};

    /* renamed from: d */
    public boolean f58012d;

    /* renamed from: j */
    public AudioRecord f58018j;

    /* renamed from: a */
    public int f58009a = 0;

    /* renamed from: b */
    public int f58010b = -1;

    /* renamed from: c */
    public int f58011c = 200;

    /* renamed from: e */
    public int f58013e = 1;

    /* renamed from: f */
    public int f58014f = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;

    /* renamed from: g */
    public int f58015g = 12;

    /* renamed from: h */
    public int f58016h = 2;

    /* renamed from: i */
    public int f58017i = 0;

    /* renamed from: d */
    public boolean m62725d(final Context context) throws IllegalStateException {
        this.f58017i = 0;
        this.f58017i = AudioRecord.getMinBufferSize(this.f58014f, this.f58015g, this.f58016h);
        if (this.f58018j == null) {
            this.f58018j = new AudioRecord(this.f58013e, this.f58014f, this.f58015g, this.f58016h, this.f58017i);
        }
        try {
            this.f58018j.startRecording();
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        }
        boolean z11 = this.f58018j.getRecordingState() == 3;
        this.f58018j.stop();
        this.f58018j.release();
        this.f58018j = null;
        return z11;
    }

    /* renamed from: e */
    public boolean m62726e() {
        Camera cameraOpen;
        boolean z11 = false;
        try {
            cameraOpen = Camera.open(0);
            try {
                cameraOpen.setDisplayOrientation(0);
                z11 = true;
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            cameraOpen = null;
        }
        if (z11) {
            cameraOpen.release();
        }
        return z11;
    }

    /* renamed from: a */
    public final int m62722a() {
        int iCheckSelfPermission = ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO");
        return iCheckSelfPermission == 0 ? m62725d(this) ? 0 : -1 : iCheckSelfPermission;
    }

    /* renamed from: b */
    public int m62723b() {
        return (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this)) ? 0 : 1;
    }

    /* renamed from: c */
    public final void m62724c() {
        int i11 = this.f58010b;
        if (i11 == -1) {
            finish();
        } else {
            if (!this.f58012d) {
                finish();
                return;
            }
            if (i11 == 2) {
                startActivity(new Intent(this, (Class<?>) DocListActivity.class));
            }
            finish();
        }
    }

    /* renamed from: h */
    public void m62729h() throws IOException {
        int iCheckSelfPermission = ContextCompat.checkSelfPermission(this, "android.permission.CAMERA");
        int iCheckSelfPermission2 = ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO");
        if (iCheckSelfPermission == 0 && iCheckSelfPermission2 == 0) {
            C30685a.m124438h("We have permission so try again", new Object[0]);
            m62727f();
        } else {
            C30685a.m124438h("We don't have permission so prompt the user", new Object[0]);
            this.f58012d = false;
            ActivityCompat.requestPermissions(this, f58008o, 300);
        }
    }

    /* renamed from: i */
    public void m62730i() throws IOException {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            C30685a.m124438h("We don't have permission so prompt the user", new Object[0]);
            this.f58012d = false;
            ActivityCompat.requestPermissions(this, f58007n, 200);
        } else {
            C30685a.m124438h("We have permission so try again", new Object[0]);
            this.f58012d = true;
            m62724c();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f */
    public void m62727f() {
        int iM62723b = m62723b();
        this.f58009a = iM62723b;
        if (iM62723b == 0) {
            this.f58012d = true;
            m62724c();
            return;
        }
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + getPackageName()));
        startActivityForResult(intent, 1001);
        C6518a.m23605j(this, C8207R.string.haveno_float_permission).m23623s();
        this.f58012d = false;
        m62724c();
    }

    /* renamed from: g */
    public final void m62728g(String msg) {
        C6518a.m23606k(getApplicationContext(), msg).m23623s();
    }

    @Override // android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IOException {
        super.onActivityResult(requestCode, resultCode, data);
        C30685a.m124434d("mRequestCode=" + requestCode + ", resultCode=" + resultCode + ", data=" + data);
        if (1001 == requestCode) {
            this.f58009a = m62723b();
            C30685a.m124438h("before f_permission=" + this.f58009a, new Object[0]);
            if (this.f58009a == 0) {
                this.f58012d = true;
                m62724c();
            } else {
                m62728g("请先开启浮层权限");
                this.f58012d = false;
                m62724c();
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IOException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_feitu_permission);
        C30685a.m124438h(f58006m, "onCreate()");
        Intent intent = getIntent();
        this.f58010b = intent.getIntExtra("target_activity", -1);
        int intExtra = intent.getIntExtra("request_code", 0);
        this.f58011c = intExtra;
        if (intExtra == 200) {
            m62730i();
        } else if (intExtra == 300) {
            m62729h();
        } else {
            finish();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        C30685a.m124438h(f58006m, "onDestroy()");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() throws IOException {
        super.onPause();
        C30685a.m124438h(f58006m, "onPause()");
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) throws IOException {
        int i11;
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        C30685a.m124434d("mRequestCode=" + requestCode + ", permissions=" + permissions + ", grantResults=" + grantResults);
        if (requestCode != 200) {
            if (requestCode == 300) {
                if (grantResults.length > 1 && grantResults[0] == 0 && grantResults[1] == 0) {
                    C30685a.m124438h("获得相机和录音权限，继续对应的操作", new Object[0]);
                    m62727f();
                    return;
                }
                C30685a.m124438h("未能获得相机和录音权限，取消该操作但不要让应用退出", new Object[0]);
                this.f58012d = false;
                if (grantResults.length > 1 && grantResults[0] != 0 && grantResults[1] == 0) {
                    i11 = C8207R.string.open_camera_permission_first;
                } else if (grantResults.length > 1 && grantResults[0] == 0 && grantResults[1] != 0) {
                    i11 = C8207R.string.open_audio_permission_first;
                } else {
                    i11 = C8207R.string.open_camera_audio_record_permission_first;
                }
                m62728g(getString(i11));
                m62724c();
                return;
            }
            return;
        }
        if (grantResults.length > 0 && grantResults[0] == 0) {
            C30685a.m124438h("获得存储权限，继续对应的操作", new Object[0]);
            if (this.f58011c == 200) {
                this.f58012d = true;
                m62724c();
                return;
            }
            return;
        }
        C30685a.m124438h("未能获得存储权限，取消该操作但不要让应用退出", new Object[0]);
        this.f58012d = false;
        m62728g("请先开启储存权限");
        m62724c();
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // android.app.Activity
    public void onResume() throws IOException {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        C30685a.m124438h(f58006m, "onResume()");
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() throws IOException {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        C30685a.m124438h(f58006m, "onStop()");
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() throws IOException {
        super.onUserLeaveHint();
        C30685a.m124438h(f58006m, "onUserLeaveHint()");
    }
}
