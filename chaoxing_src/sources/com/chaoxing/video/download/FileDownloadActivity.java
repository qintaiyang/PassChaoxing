package com.chaoxing.video.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.DefaultActivity;
import com.fanzhou.C25727R;
import com.iflytek.cloud.SpeechConstant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ht.C33687b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FileDownloadActivity extends DefaultActivity {

    /* renamed from: h */
    public static final String f94579h = "System.out";

    /* renamed from: a */
    public ListView f94580a;

    /* renamed from: b */
    public List<Map<String, Object>> f94581b;

    /* renamed from: d */
    public String f94583d;

    /* renamed from: g */
    public IntentFilter f94586g;

    /* renamed from: c */
    public C33687b f94582c = null;

    /* renamed from: e */
    public DownloadBroadcastReceiver f94584e = null;

    /* renamed from: f */
    public C24889b f94585f = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class DownloadBroadcastReceiver extends BroadcastReceiver {
        public DownloadBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.chaoxing.video.download.DownloadBroadcastReceiver")) {
                Bundle extras = intent.getExtras();
                if (extras.getInt("type") == 1) {
                    FileDownloadActivity.this.f94581b = (List) extras.getSerializable("downloadList");
                    FileDownloadActivity fileDownloadActivity = FileDownloadActivity.this;
                    FileDownloadActivity fileDownloadActivity2 = FileDownloadActivity.this;
                    fileDownloadActivity.f94585f = new C24889b(fileDownloadActivity2, fileDownloadActivity2.f94581b);
                    FileDownloadActivity.this.f94580a.setAdapter((ListAdapter) FileDownloadActivity.this.f94585f);
                    return;
                }
                if (extras.getInt("type") == 0) {
                    int i11 = extras.getInt("threadId");
                    int i12 = extras.getInt("status");
                    if (i12 == 0) {
                        FileDownloadActivity.this.f94581b.remove(i11);
                        if (FileDownloadActivity.this.f94581b.isEmpty()) {
                            FileDownloadActivity.this.stopService(new Intent("com.chaoxing.video.download.FileService"));
                        }
                    }
                    int i13 = extras.getInt("progress");
                    String string = extras.getString(SpeechConstant.SPEED);
                    int i14 = extras.getInt("fileSize");
                    C6335d.m22919d().mo22909i("System.out", "threadId+++++++++++++++++++++++++ " + i11);
                    ((Map) FileDownloadActivity.this.f94581b.get(i11)).remove("progress");
                    ((Map) FileDownloadActivity.this.f94581b.get(i11)).put("progress", Integer.valueOf(i13));
                    ((Map) FileDownloadActivity.this.f94581b.get(i11)).remove(SpeechConstant.SPEED);
                    ((Map) FileDownloadActivity.this.f94581b.get(i11)).put(SpeechConstant.SPEED, string);
                    ((Map) FileDownloadActivity.this.f94581b.get(i11)).remove("fileSize");
                    ((Map) FileDownloadActivity.this.f94581b.get(i11)).put("fileSize", Integer.valueOf(i14));
                    ((Map) FileDownloadActivity.this.f94581b.get(i11)).remove("status");
                    ((Map) FileDownloadActivity.this.f94581b.get(i11)).put("status", Integer.valueOf(i12));
                    FileDownloadActivity.this.f94585f.notifyDataSetChanged();
                }
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f94584e != null) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f94584e);
        }
        super.onDestroy();
    }

    /* renamed from: a5 */
    public final void m101715a5(Bundle bundle) {
        C6335d.m22919d().mo22909i("System.out", "FileDownloadActivity download-----");
        Intent intent = new Intent(this, (Class<?>) FileService.class);
        intent.putExtras(bundle);
        startService(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Bundle extras;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.file_download);
        this.f94584e = new DownloadBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        this.f94586g = intentFilter;
        intentFilter.addAction("com.chaoxing.video.download.DownloadBroadcastReceiver");
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f94584e, this.f94586g);
        this.f94580a = (ListView) findViewById(C25727R.id.lv_download_file_list);
        this.f94581b = new ArrayList();
        this.f94582c = new C33687b(this);
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            extras.putInt("op", 0);
            m101715a5(extras);
        }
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
