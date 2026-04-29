package com.chaoxing.mobile.webapp.jsprotocal.common;

import ae.C0133a;
import android.R;
import android.app.Activity;
import android.bluetooth.BluetoothManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.beacon.BluetoothDeviceEntity;
import com.chaoxing.beacon.BluetoothState;
import com.chaoxing.beacon.C6526a;
import com.chaoxing.beacon.InterfaceC6534i;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.common.C22927d0;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.iflytek.cloud.SpeechConstant;
import io.reactivex.disposables.C34339a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SEAT_RESERVE_SIGN_IN")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22927d0 extends AbstractC22898a {

    /* renamed from: n */
    public static final String f84638n = "ClientSeatReserveSignInJsProtocalExecutor";

    /* renamed from: o */
    public static final int f84639o = 24576;

    /* renamed from: p */
    public static final int f84640p = 24577;

    /* renamed from: q */
    public static final int f84641q = 24578;

    /* renamed from: k */
    public final C34339a f84642k;

    /* renamed from: l */
    public String f84643l;

    /* renamed from: m */
    public final Handler f84644m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.d0$a */
    public class a implements InterfaceC6534i {
        public a() {
        }

        /* renamed from: c */
        public static /* synthetic */ void m92047c(a aVar, Exception exc) {
            C22927d0 c22927d0 = C22927d0.this;
            c22927d0.m91917r(c22927d0.f84532c, exc.getLocalizedMessage());
        }

        /* renamed from: d */
        public static /* synthetic */ void m92048d(a aVar, JSONObject jSONObject) {
            C22927d0 c22927d0 = C22927d0.this;
            c22927d0.m91917r(c22927d0.f84532c, jSONObject.toString());
        }

        /* renamed from: e */
        public static /* synthetic */ void m92049e(a aVar, Exception exc) {
            C22927d0 c22927d0 = C22927d0.this;
            c22927d0.m91917r(c22927d0.f84532c, exc.getLocalizedMessage());
        }

        /* renamed from: f */
        public static /* synthetic */ void m92050f(a aVar, JSONObject jSONObject) {
            C22927d0 c22927d0 = C22927d0.this;
            c22927d0.m91917r(c22927d0.f84532c, jSONObject.toString());
        }

        @Override // com.chaoxing.beacon.InterfaceC6534i
        /* renamed from: a */
        public void mo23699a(List<BluetoothDeviceEntity> list) {
            try {
                final JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", true);
                jSONObject.put("data", C0133a.m642g(list));
                C22927d0.this.f84644m.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        C22927d0.a.m92050f(this.f84828a, jSONObject);
                    }
                });
            } catch (Exception e11) {
                C22927d0.this.f84644m.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C22927d0.a.m92049e(this.f84623a, e11);
                    }
                });
                C6335d.m22919d().mo22908e(C22927d0.f84638n, (String) null, e11);
            }
        }

        @Override // com.chaoxing.beacon.InterfaceC6534i
        /* renamed from: b */
        public void mo23700b(boolean signInSuccess, String bluetoothName, String bluetoothMac) {
            try {
                final JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", signInSuccess);
                jSONObject.put("data", C0133a.m642g(new ArrayList()));
                C22927d0.this.f84644m.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C22927d0.a.m92048d(this.f84630a, jSONObject);
                    }
                });
            } catch (Exception e11) {
                C22927d0.this.f84644m.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C22927d0.a.m92047c(this.f84636a, e11);
                    }
                });
                C6335d.m22919d().mo22908e(C22927d0.f84638n, (String) null, e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e0 */
    public void m92038e0() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", m91909j().getPackageName(), null));
            m91904D(intent, 24576);
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f84638n, (String) null, e11);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        try {
            C6526a.m23665a(m91909j().getApplicationContext()).m23666b();
            this.f84642k.m137942e();
            this.f84644m.removeCallbacksAndMessages(null);
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f84638n, (String) null, e11);
        }
        super.destory();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.d0$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f84646a;

        static {
            int[] iArr = new int[BluetoothState.values().length];
            f84646a = iArr;
            try {
                iArr[BluetoothState.BluetoothStatePowerOn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84646a[BluetoothState.BluetoothStateNotSupported.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84646a[BluetoothState.BluetoothStatePowerOff.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a0 */
    private void m92036a0() {
        final C38876c c38876c = new C38876c(m91910k());
        this.f84642k.mo137940c(c38876c.m158745s("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.p
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C22927d0.m92026O(this.f84790a, c38876c, (C38875b) obj);
            }
        }));
    }

    /* renamed from: f0 */
    private void m92039f0() {
        m91904D(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 24577);
    }

    /* renamed from: g0 */
    private void m92040g0() {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24858C("学习通请求开启高精度位置信息服务");
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f84810a.m92044b0();
            }
        });
        customerDialog.m24862G(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.v
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f84811a.m92045c0();
            }
        });
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: i0 */
    private void m92041i0() {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_bluetooth);
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f84819a.m92038e0();
            }
        });
        customerDialog.m24862G(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.x
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C22927d0.m92019H(this.f84820a, dialogInterface, i11);
            }
        });
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: j0 */
    private void m92042j0() {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_location);
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.y
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f84823a.m92038e0();
            }
        });
        customerDialog.m24862G(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C22927d0.m92025N(this.f84789a, dialogInterface, i11);
            }
        });
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: b0 */
    public void m92044b0() {
        m91904D(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 24578);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing() || C26117w.m106865q(value)) {
            return;
        }
        this.f84643l = value;
        m92037d0();
    }

    /* renamed from: h0 */
    public final void m92046h0() {
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", false);
            jSONObject.put("data", C0133a.m642g(new ArrayList()));
            jSONObject.put("errorMsg", "请开启蓝牙");
            this.f84644m.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.n
                @Override // java.lang.Runnable
                public final void run() {
                    C22927d0 c22927d0 = this.f84775a;
                    c22927d0.m91917r(c22927d0.f84532c, jSONObject.toString());
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f84638n, (String) null, e11);
        }
    }

    public C22927d0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84642k = new C34339a();
        this.f84644m = new Handler(Looper.getMainLooper());
    }

    /* renamed from: H */
    public static /* synthetic */ void m92019H(final C22927d0 c22927d0, DialogInterface dialogInterface, int i11) {
        C6518a.m23605j(c22927d0.m91909j(), C8207R.string.request_permission_bluetooth_failed).m23623s();
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", false);
            jSONObject.put("data", C0133a.m642g(new ArrayList()));
            jSONObject.put("errorMsg", "获取蓝牙设备失败,请开启附近设备权限");
            c22927d0.f84644m.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.t
                @Override // java.lang.Runnable
                public final void run() {
                    C22927d0 c22927d02 = this.f84807a;
                    c22927d02.m91917r(c22927d02.f84532c, jSONObject.toString());
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f84638n, (String) null, e11);
        }
    }

    /* renamed from: M */
    public static /* synthetic */ void m92024M(C22927d0 c22927d0, C38875b c38875b) {
        c22927d0.getClass();
        if (c38875b.f141759b) {
            c22927d0.m92035Y();
        } else if (c38875b.f141760c) {
            c22927d0.m92041i0();
        } else {
            c22927d0.m92041i0();
        }
    }

    /* renamed from: N */
    public static /* synthetic */ void m92025N(final C22927d0 c22927d0, DialogInterface dialogInterface, int i11) {
        C6518a.m23605j(c22927d0.m91909j(), C8207R.string.request_permission_location_failed).m23623s();
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", false);
            jSONObject.put("data", C0133a.m642g(new ArrayList()));
            jSONObject.put("errorMsg", "获取蓝牙设备失败,请开启位置权限");
            c22927d0.f84644m.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.r
                @Override // java.lang.Runnable
                public final void run() {
                    C22927d0 c22927d02 = this.f84803a;
                    c22927d02.m91917r(c22927d02.f84532c, jSONObject.toString());
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f84638n, (String) null, e11);
        }
    }

    /* renamed from: O */
    public static /* synthetic */ void m92026O(final C22927d0 c22927d0, C38876c c38876c, C38875b c38875b) {
        c22927d0.getClass();
        if (c38875b.f141759b) {
            if (Build.VERSION.SDK_INT >= 31) {
                c22927d0.f84642k.mo137940c(c38876c.m158745s("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_ADVERTISE", "android.permission.BLUETOOTH_CONNECT").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.q
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        C22927d0.m92024M(this.f84793a, (C38875b) obj);
                    }
                }));
                return;
            } else {
                c22927d0.m92035Y();
                return;
            }
        }
        if (c38875b.f141760c) {
            c22927d0.m92042j0();
        } else {
            c22927d0.m92042j0();
        }
    }

    /* renamed from: Y */
    private void m92035Y() {
        if (C20077a2.m79213A() && !C20077a2.m79215C(m91909j().getApplicationContext())) {
            m92040g0();
        } else {
            m92045c0();
        }
    }

    /* renamed from: d0 */
    private void m92037d0() {
        int i11 = b.f84646a[m92043X().ordinal()];
        if (i11 != 1) {
            if (i11 != 3) {
                return;
            }
            m92039f0();
            return;
        }
        m92036a0();
    }

    /* renamed from: X */
    public BluetoothState m92043X() {
        if (!m91909j().getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            return BluetoothState.BluetoothStateNotSupported;
        }
        BluetoothManager bluetoothManager = (BluetoothManager) m91909j().getApplicationContext().getSystemService(SpeechConstant.BLUETOOTH);
        if (bluetoothManager != null) {
            if (bluetoothManager.getAdapter().isEnabled()) {
                return BluetoothState.BluetoothStatePowerOn;
            }
            return BluetoothState.BluetoothStatePowerOff;
        }
        return BluetoothState.BluetoothStatePowerOff;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 24577) {
            if (resultCode != -1) {
                C6518a.m23606k(m91909j().getApplicationContext(), "请开启蓝牙").m23623s();
                m92046h0();
                return;
            } else {
                m92036a0();
                return;
            }
        }
        if (requestCode == 24576) {
            m92036a0();
        } else if (requestCode == 24578) {
            m92045c0();
        }
    }

    /* renamed from: c0 */
    public final void m92045c0() {
        try {
            C6526a.m23665a(m91909j().getApplicationContext()).m23667c(this.f84643l, new a());
        } catch (Exception e11) {
            this.f84644m.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.s
                @Override // java.lang.Runnable
                public final void run() {
                    C22927d0 c22927d0 = this.f84805a;
                    c22927d0.m91917r(c22927d0.f84532c, e11.getLocalizedMessage());
                }
            });
            C6335d.m22919d().mo22908e(f84638n, (String) null, e11);
        }
    }
}
