package com.toofifi.mobile.base;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.utils.C3734b;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30690f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import t20.C40133d;
import u20.C40427g;
import u20.C40428h;
import v20.DialogC40620d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class BaseActivity extends FragmentActivity {

    /* renamed from: l */
    public static final int f116026l = 1;

    /* renamed from: m */
    public static final int f116027m = 2;

    /* renamed from: n */
    public static final int f116028n = 3;

    /* renamed from: a */
    public HandlerC30463f f116029a;

    /* renamed from: b */
    public DialogC40620d f116030b;

    /* renamed from: c */
    public String f116031c;

    /* renamed from: d */
    public boolean f116032d;

    /* renamed from: e */
    public boolean f116033e;

    /* renamed from: g */
    public boolean f116035g;

    /* renamed from: h */
    public Toast f116036h;

    /* renamed from: f */
    public boolean f116034f = false;

    /* renamed from: i */
    public List<Toast> f116037i = new ArrayList();

    /* renamed from: j */
    public long f116038j = 0;

    /* renamed from: k */
    public BroadcastReceiver f116039k = new C30458a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.BaseActivity$a */
    public class C30458a extends BroadcastReceiver {

        /* renamed from: a */
        public NetworkInfo.DetailedState f116040a;

        /* renamed from: b */
        public boolean f116041b;

        public C30458a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (BaseActivity.this.f116032d) {
                return;
            }
            String action = intent.getAction();
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                boolean zM123574X4 = BaseActivity.this.m123574X4();
                Log.i("network_receiver", "onReceive() case1 action=" + action + ", wifiConnectState=" + this.f116041b + ", state=" + zM123574X4);
                if (zM123574X4 != this.f116041b) {
                    this.f116041b = zM123574X4;
                    return;
                }
                return;
            }
            if ("android.net.wifi.STATE_CHANGE".equals(action)) {
                Log.i("network_receiver", "onReceive() case2 action=" + action);
                NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                if (networkInfo != null) {
                    NetworkInfo.DetailedState detailedState = networkInfo.getDetailedState();
                    Log.i("network_receiver", "onReceive() case2.1 getDetailedState()=" + detailedState);
                    NetworkInfo.DetailedState detailedState2 = NetworkInfo.DetailedState.DISCONNECTED;
                    if (detailedState != detailedState2) {
                        if (detailedState == NetworkInfo.DetailedState.CONNECTING) {
                            BaseActivity.this.mo123579f5(1);
                        } else if (detailedState == NetworkInfo.DetailedState.CONNECTED) {
                            BaseActivity.this.mo123578e5(true);
                            BaseActivity.this.mo123579f5(2);
                        } else if (detailedState == detailedState2 && this.f116040a == NetworkInfo.DetailedState.AUTHENTICATING) {
                        }
                        this.f116040a = detailedState;
                        return;
                    }
                    BaseActivity.this.mo123578e5(false);
                    BaseActivity.this.mo123579f5(3);
                    this.f116040a = detailedState;
                    return;
                }
                return;
            }
            if (!"android.net.wifi.WIFI_STATE_CHANGED".equals(action)) {
                Log.i("network_receiver", "onReceive() case4 action=" + action + ", childName=" + BaseActivity.this.f116031c);
                return;
            }
            int intExtra = intent.getIntExtra("wifi_state", 0);
            Log.i("network_receiver", "onReceive() case3 action=" + action + ", wifiState=" + intExtra + ", wifiOpenTime=" + BaseActivity.this.f116038j);
            if (intExtra == 1) {
                BaseActivity baseActivity = BaseActivity.this;
                baseActivity.m123592y5(baseActivity.getString(C30454R.string.wifi_state_disabled));
            } else {
                if (intExtra != 3) {
                    return;
                }
                BaseActivity baseActivity2 = BaseActivity.this;
                if (baseActivity2.f116038j > 0) {
                    baseActivity2.m123592y5(baseActivity2.getString(C30454R.string.wifi_state_enabled));
                    BaseActivity.this.mo123593z5();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.BaseActivity$b */
    public class DialogInterfaceOnDismissListenerC30459b implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC30459b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            BaseActivity baseActivity = BaseActivity.this;
            baseActivity.mo123577c5(baseActivity.f116030b.f148162d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.BaseActivity$c */
    public class DialogInterfaceOnDismissListenerC30460c implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC30460c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            BaseActivity baseActivity = BaseActivity.this;
            baseActivity.mo123577c5(baseActivity.f116030b.f148162d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.BaseActivity$d */
    public class DialogInterfaceOnDismissListenerC30461d implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC30461d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            BaseActivity baseActivity = BaseActivity.this;
            baseActivity.mo123577c5(baseActivity.f116030b.f148162d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.BaseActivity$e */
    public class DialogInterfaceOnDismissListenerC30462e implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC30462e() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            BaseActivity baseActivity = BaseActivity.this;
            baseActivity.mo123577c5(baseActivity.f116030b.f148162d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.BaseActivity$f */
    public final class HandlerC30463f extends AbstractHandlerC30493a {
        public HandlerC30463f(Activity activity) {
            super(activity);
        }

        @Override // com.toofifi.mobile.base.AbstractHandlerC30493a
        public void handleMessage(Message message, int i11) {
            BaseActivity.this.mo123575a5(message, i11);
        }
    }

    /* renamed from: b5 */
    public abstract void mo123576b5();

    /* renamed from: x5 */
    public void m123591x5(int i11) {
        Toast toastMakeText = Toast.makeText(this, i11, 0);
        this.f116036h = toastMakeText;
        toastMakeText.show();
        this.f116037i.add(this.f116036h);
    }

    /* renamed from: y5 */
    public void m123592y5(String str) {
        Toast toastMakeText = Toast.makeText(this, str, 0);
        this.f116036h = toastMakeText;
        toastMakeText.show();
        this.f116037i.add(this.f116036h);
    }

    /* renamed from: g5 */
    private void m123570g5() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        registerReceiver(this.f116039k, intentFilter);
    }

    /* renamed from: T4 */
    public void m123571T4() {
        DialogC40620d dialogC40620d = this.f116030b;
        if (dialogC40620d == null || !dialogC40620d.isShowing()) {
            return;
        }
        mo123577c5(0);
        this.f116030b.m165275b(null);
        this.f116030b.dismiss();
    }

    /* renamed from: U4 */
    public void m123572U4() {
        for (Toast toast : this.f116037i) {
            if (toast != null) {
                toast.cancel();
            }
        }
        this.f116037i.clear();
    }

    /* renamed from: W4 */
    public Handler m123573W4() throws IOException {
        if (this.f116029a == null) {
            this.f116029a = new HandlerC30463f(this);
            C30496d.m123640d().m123641a(C30496d.m123640d().m123642b(2), this.f116029a);
        }
        return this.f116029a;
    }

    /* renamed from: X4 */
    public boolean m123574X4() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && 1 == activeNetworkInfo.getType();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00be A[PHI: r1
  0x00be: PHI (r1v5 t20.d) = (r1v1 t20.d), (r1v12 t20.d) binds: [B:44:0x00bc, B:24:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo123575a5(Message message, int i11) {
        int i12;
        if (i11 == 4097) {
            finish();
            return;
        }
        C40133d c40133dM123617e = null;
        if (i11 == -1) {
            if (this.f116029a != null) {
                C30685a.m124434d("removeCallbacksAndMessages && removeHandler");
                this.f116029a.removeCallbacksAndMessages(null);
                C30496d.m123640d().m123644e(this.f116029a);
                this.f116029a = null;
                return;
            }
            return;
        }
        if (this.f116033e || i11 == 4252) {
            return;
        }
        switch (i11) {
            case 4099:
                c40133dM123617e = DialogManager.m123617e(0);
                int iIntValue = ((Integer) message.obj).intValue();
                c40133dM123617e.f146265d = iIntValue;
                if (iIntValue != 0 && C40428h.f147567N && DialogManager.m123613a() == 0) {
                    DialogManager.m123623k();
                    break;
                }
                break;
            case 4100:
                c40133dM123617e = DialogManager.m123617e(1);
                c40133dM123617e.f146264c = message.arg1;
                c40133dM123617e.f146266e = message.arg2;
                break;
            case 4101:
                i12 = 2;
                c40133dM123617e = DialogManager.m123617e(i12);
                break;
            default:
                switch (i11) {
                    case 4103:
                        i12 = 4;
                        c40133dM123617e = DialogManager.m123617e(i12);
                        break;
                    case 4104:
                        i12 = 5;
                        c40133dM123617e = DialogManager.m123617e(i12);
                        break;
                    case 4105:
                        c40133dM123617e = DialogManager.m123617e(6);
                        c40133dM123617e.f146264c = 0;
                        break;
                    default:
                        switch (i11) {
                            case 4109:
                                i12 = 7;
                                c40133dM123617e = DialogManager.m123617e(i12);
                                break;
                            case 4110:
                                c40133dM123617e = DialogManager.m123617e(8);
                                c40133dM123617e.f146267f = message.obj;
                                break;
                            case 4111:
                                c40133dM123617e = DialogManager.m123617e(9);
                                c40133dM123617e.f146264c = message.arg1;
                                c40133dM123617e.f146267f = message.obj;
                                break;
                            case 4112:
                                c40133dM123617e = DialogManager.m123617e(10);
                                c40133dM123617e.f146264c = message.arg1;
                                break;
                            case 4113:
                                c40133dM123617e = DialogManager.m123617e(12);
                                c40133dM123617e.f146265d = 1;
                                break;
                            case 4114:
                                i12 = 13;
                                c40133dM123617e = DialogManager.m123617e(i12);
                                break;
                            case 4115:
                                c40133dM123617e = DialogManager.m123617e(14);
                                int iIntValue2 = ((Integer) message.obj).intValue();
                                c40133dM123617e.f146265d = iIntValue2;
                                if (iIntValue2 == 1 && DialogManager.m123613a() == 14) {
                                }
                                break;
                        }
                }
        }
        if (c40133dM123617e != null) {
            DialogManager.m123624l(c40133dM123617e);
            DialogManager.m123620h();
        }
    }

    /* renamed from: e5 */
    public void mo123578e5(boolean z11) {
        this.f116035g = z11;
        C40428h.f147606r = z11;
        C30685a.m124434d("isWifiConnected=" + z11);
    }

    @Override // android.app.Activity
    public void finish() {
        C30685a.m124434d("childName=" + this.f116031c);
        C30690f.m124477e(this, getCurrentFocus());
        super.finish();
    }

    /* renamed from: h5 */
    public void m123580h5(int i11) {
        m123581i5(i11, 0L);
    }

    /* renamed from: i5 */
    public void m123581i5(int i11, long j11) {
        HandlerC30463f handlerC30463f = this.f116029a;
        if (handlerC30463f != null) {
            handlerC30463f.sendEmptyMessageDelayed(i11, j11);
        }
    }

    /* renamed from: l5 */
    public void m123583l5(Message message) {
        m123584n5(message, 0L);
    }

    /* renamed from: n5 */
    public void m123584n5(Message message, long j11) {
        HandlerC30463f handlerC30463f = this.f116029a;
        if (handlerC30463f != null) {
            handlerC30463f.sendMessageDelayed(message, j11);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String className = new Throwable().getStackTrace()[1].getClassName();
        this.f116031c = className;
        int iLastIndexOf = className.lastIndexOf(C3734b.f7400h);
        this.f116031c = this.f116031c.substring(iLastIndexOf < 0 ? 0 : iLastIndexOf + 1);
        C30685a.m124434d("childName=" + this.f116031c);
        mo123576b5();
        m123570g5();
        C40427g.m164309f(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C30685a.m124434d("childName=" + this.f116031c);
        this.f116032d = true;
        if (this.f116029a != null) {
            C30685a.m124434d("removeCallbacksAndMessages && removeHandler");
            this.f116029a.removeCallbacksAndMessages(null);
            C30496d.m123640d().m123644e(this.f116029a);
            this.f116029a = null;
        }
        try {
            BroadcastReceiver broadcastReceiver = this.f116039k;
            if (broadcastReceiver != null) {
                unregisterReceiver(broadcastReceiver);
            }
        } catch (IllegalArgumentException unused) {
        }
        C40427g.m164313j(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IOException {
        C30685a.m124434d("childName=" + this.f116031c);
        this.f116034f = false;
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        C30685a.m124434d("childName=" + this.f116031c);
        this.f116032d = false;
        C40428h.f147605q = this;
        this.f116034f = true;
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        C30685a.m124434d("childName=" + this.f116031c);
        this.f116033e = false;
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        C30685a.m124434d("childName=" + this.f116031c);
        super.onStop();
        this.f116033e = true;
    }

    /* renamed from: q5 */
    public void m123585q5(Runnable runnable) {
        m123586s5(runnable, 0L);
    }

    /* renamed from: s5 */
    public void m123586s5(Runnable runnable, long j11) {
        HandlerC30463f handlerC30463f = this.f116029a;
        if (handlerC30463f != null) {
            handlerC30463f.postDelayed(runnable, j11);
        }
    }

    /* renamed from: t5 */
    public void m123587t5() {
        if (this.f116030b == null) {
            DialogC40620d dialogC40620d = new DialogC40620d(this, C30454R.style.dialogTheme);
            dialogC40620d.f148162d = 0;
            this.f116030b = dialogC40620d;
            dialogC40620d.setOnDismissListener(new DialogInterfaceOnDismissListenerC30459b());
        }
        this.f116030b.show();
    }

    /* renamed from: u5 */
    public void m123588u5(int i11) throws Resources.NotFoundException {
        if (this.f116030b == null) {
            DialogC40620d dialogC40620d = new DialogC40620d(this, C30454R.style.dialogTheme);
            dialogC40620d.f148162d = 0;
            this.f116030b = dialogC40620d;
            dialogC40620d.setOnDismissListener(new DialogInterfaceOnDismissListenerC30460c());
        }
        this.f116030b.m165274a(i11);
        this.f116030b.show();
    }

    /* renamed from: v5 */
    public void m123589v5(int i11, int i12) {
        if (this.f116030b == null) {
            DialogC40620d dialogC40620d = new DialogC40620d(this, C30454R.style.dialogTheme);
            dialogC40620d.f148162d = 0;
            this.f116030b = dialogC40620d;
            dialogC40620d.setOnDismissListener(new DialogInterfaceOnDismissListenerC30461d());
            this.f116030b.f148162d = i12;
        }
        this.f116030b.m165274a(i11);
        this.f116030b.show();
    }

    /* renamed from: w5 */
    public void m123590w5(String str) throws Resources.NotFoundException {
        if (this.f116030b == null) {
            DialogC40620d dialogC40620d = new DialogC40620d(this, C30454R.style.dialogTheme);
            dialogC40620d.f148162d = 0;
            this.f116030b = dialogC40620d;
            dialogC40620d.setOnDismissListener(new DialogInterfaceOnDismissListenerC30462e());
        }
        this.f116030b.m165275b(str);
        this.f116030b.show();
    }

    /* renamed from: j5 */
    public void m123582j5(int i11, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i11;
        messageObtain.obj = obj;
        m123583l5(messageObtain);
    }

    /* renamed from: z5 */
    public void mo123593z5() {
    }

    /* renamed from: c5 */
    public void mo123577c5(int i11) {
    }

    /* renamed from: f5 */
    public void mo123579f5(int i11) {
    }
}
