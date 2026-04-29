package com.chaoxing.mobile.intelligentclassroom;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroom.bean.NetInfo;
import com.chaoxing.mobile.intelligentclassroom.bean.ScanInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ConfirmScreenActivity extends BaseActivity {

    /* renamed from: b */
    public static final String f57565b = "scan_info";

    /* renamed from: a */
    public ScanInfo f57566a;

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.tool_bar);
        cToolbar.setTitle(C8207R.string.ic_confirm_screen);
        cToolbar.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.intelligentclassroom.a
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar2, View view) {
                ConfirmScreenActivity.m62282U4(this.f57633a, cToolbar2, view);
            }
        });
        TextView textView = (TextView) findViewById(C8207R.id.screen_name);
        final String name = this.f57566a.getName();
        textView.setText(name);
        textView.setVisibility(TextUtils.isEmpty(name) ? 8 : 0);
        ((TextView) findViewById(C8207R.id.network_name)).setText(m62283W4());
        ((TextView) findViewById(C8207R.id.confirm_screen)).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfirmScreenActivity.m62281T4(this.f57645a, name, view);
            }
        });
    }

    /* renamed from: W4 */
    public final String m62283W4() {
        List<NetInfo> data = this.f57566a.getData();
        if (data == null || data.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int size = data.size();
        for (int i11 = 0; i11 < size; i11++) {
            NetInfo netInfo = data.get(i11);
            if (i11 == size - 1) {
                sb2.append(netInfo.getNetname());
            } else {
                sb2.append(netInfo.getNetname());
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62281T4(ConfirmScreenActivity confirmScreenActivity, String str, View view) {
        confirmScreenActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (C16177y0.m62517m().m62520n()) {
            C6518a.m23605j(confirmScreenActivity, C8207R.string.ic_student_show_duplicate).m23623s();
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        List<NetInfo> data = confirmScreenActivity.f57566a.getData();
        ArrayList arrayList = new ArrayList(data.size());
        Iterator<NetInfo> it = data.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getIp());
        }
        C16180z0.m62530c(confirmScreenActivity, str, arrayList);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62282U4(ConfirmScreenActivity confirmScreenActivity, CToolbar cToolbar, View view) {
        confirmScreenActivity.getClass();
        if (view == cToolbar.getLeftAction()) {
            confirmScreenActivity.finish();
        }
    }

    private void initData() {
        this.f57566a = (ScanInfo) getIntent().getParcelableExtra("scan_info");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_confirm_screen);
        initData();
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
