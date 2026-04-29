package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.base.HandlerC30494b;
import com.toofifi.mobile.bean.DeviceInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import u20.C40425e;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FeituConnectingDialogActivity extends BaseActivity {

    /* renamed from: d */
    public static final String f57835d = "screen_ips";

    /* renamed from: a */
    public ArrayList<String> f57836a;

    /* renamed from: b */
    public DeviceInfo f57837b;

    /* renamed from: c */
    public HandlerC30494b f57838c = new HandlerC16184a(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.FeituConnectingDialogActivity$a */
    public class HandlerC16184a extends HandlerC30494b {
        public HandlerC16184a(Activity arg0) {
            super(arg0);
        }

        @Override // com.toofifi.mobile.base.HandlerC30494b, com.toofifi.mobile.base.AbstractHandlerC30493a
        public void handleMessage(Message msg, int what) {
            super.handleMessage(msg, what);
            if (what != 4098) {
                if (what != 4208) {
                    if (what != 4209) {
                        if (what != 4239) {
                            if (what != 4240) {
                                return;
                            }
                            int i11 = msg.arg1;
                            if (i11 == 1) {
                                C6518a.m23606k(FeituConnectingDialogActivity.this, "设备连接失败").m23623s();
                            } else if (i11 == 2) {
                                C6518a.m23606k(FeituConnectingDialogActivity.this, "投屏码错误").m23623s();
                            }
                            FeituConnectingDialogActivity.this.finish();
                            return;
                        }
                        C6518a.m23606k(FeituConnectingDialogActivity.this, "设备连接成功").m23623s();
                        Intent intent = new Intent(FeituConnectingDialogActivity.this, (Class<?>) FeituSelectScreenModeActivity.class);
                        intent.putExtra(FeituSelectScreenModeActivity.f57874z, FeituConnectingDialogActivity.this.f57837b);
                        FeituConnectingDialogActivity.this.startActivity(intent);
                        FeituConnectingDialogActivity.this.finish();
                        return;
                    }
                    C6518a.m23606k(FeituConnectingDialogActivity.this, "获取设备超时，或局域网暂无相关设备").m23623s();
                    FeituConnectingDialogActivity.this.finish();
                    return;
                }
                Collection<DeviceInfo> collectionM167969f = C41515b.m167933g().m167969f();
                if (C41515b.m167933g().m167979q((String) FeituConnectingDialogActivity.this.f57836a.get(0))) {
                    Iterator<DeviceInfo> it = collectionM167969f.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        DeviceInfo next = it.next();
                        if (C26117w.m106852d(next.f116086ip, (String) FeituConnectingDialogActivity.this.f57836a.get(0))) {
                            FeituConnectingDialogActivity.this.f57837b = next;
                            break;
                        }
                    }
                    if (C41515b.m167933g().m167970h() != 0) {
                        FeituConnectingDialogActivity.this.m62556a5(0);
                        return;
                    }
                    FeituConnectingDialogActivity feituConnectingDialogActivity = FeituConnectingDialogActivity.this;
                    if (feituConnectingDialogActivity.f57837b != null) {
                        C41515b.m167933g().m167964c(FeituConnectingDialogActivity.this.f57837b);
                    } else {
                        feituConnectingDialogActivity.finish();
                    }
                    C30496d.m123640d().m123649j(10004, 50L);
                    return;
                }
                C6518a.m23606k(FeituConnectingDialogActivity.this, "展示ip设备不存在").m23623s();
                FeituConnectingDialogActivity.this.finish();
                return;
            }
            synchronized (C40425e.m164302a()) {
                C40425e.m164302a().m164303b(1);
                C40425e.m164302a().notify();
            }
            FeituConnectingDialogActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a5 */
    public void m62556a5(final int closeType) {
        final CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setCancelable(false);
        customerDialog.m24883z(C8207R.string.ic_screen_interrupt);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                customerDialog.dismiss();
            }
        });
        customerDialog.m24867L(C8207R.string.screen_interrupt, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                FeituConnectingDialogActivity.m62552T4(this.f58317a, customerDialog, closeType, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62552T4(FeituConnectingDialogActivity feituConnectingDialogActivity, CustomerDialog customerDialog, int i11, DialogInterface dialogInterface, int i12) {
        feituConnectingDialogActivity.getClass();
        customerDialog.dismiss();
        if (i11 == 0) {
            C41515b.m167933g().m167958Y();
            C16221b0.m62769b(feituConnectingDialogActivity).m62771d();
            feituConnectingDialogActivity.finish();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IOException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_feitu_connecting_dialog);
        C8121c.m31110c(this).m31129n(false);
        this.f57836a = getIntent().getStringArrayListExtra("screen_ips");
        C30496d.m123640d().m123641a(C30496d.m123640d().m123642b(4), this.f57838c);
        ArrayList<String> arrayList = this.f57836a;
        if (arrayList == null && arrayList.size() == 0) {
            C6518a.m23606k(this, "ip不能为空").m23623s();
            finish();
        }
        if (!C41515b.m167933g().m167979q(this.f57836a.get(0))) {
            C6518a.m23606k(this, "展示ip设备不存在").m23623s();
            finish();
        }
        C41515b.m167933g().m167987y();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        C30496d.m123640d().m123644e(this.f57838c);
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
