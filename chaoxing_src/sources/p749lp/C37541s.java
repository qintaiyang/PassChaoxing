package p749lp;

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
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.iflytek.cloud.SpeechConstant;
import io.reactivex.disposables.C34339a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p20.C38875b;
import p20.C38876c;
import p749lp.C37541s;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C37541s.f138477n)
/* renamed from: lp.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37541s extends AbstractC22898a {

    /* renamed from: n */
    public static final String f138477n = "BLUETOOTH_INFO";

    /* renamed from: o */
    public static final int f138478o = 24576;

    /* renamed from: p */
    public static final int f138479p = 24577;

    /* renamed from: q */
    public static final int f138480q = 24578;

    /* renamed from: k */
    public final C34339a f138481k;

    /* renamed from: l */
    public String f138482l;

    /* renamed from: m */
    public final Handler f138483m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lp.s$a */
    public class a implements InterfaceC6534i {
        public a() {
        }

        /* renamed from: c */
        public static /* synthetic */ void m154368c(a aVar, JSONObject jSONObject) {
            C37541s c37541s = C37541s.this;
            c37541s.m91917r(c37541s.f84532c, jSONObject.toString());
        }

        /* renamed from: d */
        public static /* synthetic */ void m154369d(a aVar, JSONObject jSONObject) {
            C37541s c37541s = C37541s.this;
            c37541s.m91917r(c37541s.f84532c, jSONObject.toString());
        }

        /* renamed from: e */
        public static /* synthetic */ void m154370e(a aVar, Exception exc) {
            C37541s c37541s = C37541s.this;
            c37541s.m91917r(c37541s.f84532c, exc.getLocalizedMessage());
        }

        @Override // com.chaoxing.beacon.InterfaceC6534i
        /* renamed from: a */
        public void mo23699a(List<BluetoothDeviceEntity> list) {
            final JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                for (BluetoothDeviceEntity bluetoothDeviceEntity : list) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", bluetoothDeviceEntity.getName());
                    jSONObject2.put("mac", bluetoothDeviceEntity.getMacAddress());
                    jSONArray.put(jSONObject2);
                }
                String strM79496m = C20143w1.m79496m(System.currentTimeMillis());
                jSONObject.put("result", jSONArray.toString());
                jSONObject.put("time", strM79496m);
                jSONObject.put("enc", C20077a2.m79234g(jSONArray, strM79496m));
                jSONObject.put("success", true);
                C37541s.this.f138483m.post(new Runnable() { // from class: lp.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        C37541s.a.m154368c(this.f138475a, jSONObject);
                    }
                });
                C6335d.m22919d().m23008u().mo22905d(C37541s.f138477n, "onScanResult =" + jSONArray.toString());
            } catch (Throwable th2) {
                C37541s c37541s = C37541s.this;
                c37541s.m91917r(c37541s.f84532c, th2.getLocalizedMessage());
                C6335d.m22919d().mo22908e(C37541s.f138477n, (String) null, th2);
            }
        }

        @Override // com.chaoxing.beacon.InterfaceC6534i
        /* renamed from: b */
        public void mo23700b(boolean signInSuccess, String bluetoothName, String bluetoothMac) {
            try {
                final JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", true);
                jSONObject.put("result", (Object) new ArrayList());
                String strM79496m = C20143w1.m79496m(System.currentTimeMillis());
                jSONObject.put("time", strM79496m);
                jSONObject.put("enc", C20077a2.m79234g(jSONObject, strM79496m));
                C37541s.this.f138483m.post(new Runnable() { // from class: lp.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        C37541s.a.m154369d(this.f138471a, jSONObject);
                    }
                });
            } catch (Exception e11) {
                C37541s.this.f138483m.post(new Runnable() { // from class: lp.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        C37541s.a.m154370e(this.f138473a, e11);
                    }
                });
                C6335d.m22919d().mo22908e(C37541s.f138477n, (String) null, e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e0 */
    public void m154360e0() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", m91909j().getPackageName(), null));
            m91904D(intent, 24576);
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f138477n, (String) null, e11);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        try {
            C6526a.m23665a(m91909j().getApplicationContext()).m23666b();
            this.f138481k.m137942e();
            this.f138483m.removeCallbacksAndMessages(null);
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f138477n, (String) null, e11);
        }
        super.destory();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lp.s$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f138485a;

        static {
            int[] iArr = new int[BluetoothState.values().length];
            f138485a = iArr;
            try {
                iArr[BluetoothState.BluetoothStatePowerOn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f138485a[BluetoothState.BluetoothStateNotSupported.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f138485a[BluetoothState.BluetoothStatePowerOff.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a0 */
    private void m154357a0() {
        final C38876c c38876c = new C38876c(m91910k());
        this.f138481k.mo137940c(c38876c.m158745s("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: lp.l
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C37541s.m154347O(this.f138465a, c38876c, (C38875b) obj);
            }
        }));
    }

    /* renamed from: f0 */
    private void m154361f0() {
        m91904D(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 24577);
    }

    /* renamed from: g0 */
    private void m154362g0() {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24858C("学习通请求开启高精度位置信息服务");
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterface.OnClickListener() { // from class: lp.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f138454a.m154367b0();
            }
        });
        customerDialog.m24862G(R.string.cancel, new DialogInterface.OnClickListener() { // from class: lp.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f138455a.m154358c0();
            }
        });
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: h0 */
    private void m154363h0() {
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put("result", (Object) new ArrayList());
            jSONObject.put("msg", "请开启蓝牙");
            this.f138483m.post(new Runnable() { // from class: lp.i
                @Override // java.lang.Runnable
                public final void run() {
                    C37541s c37541s = this.f138460a;
                    c37541s.m91917r(c37541s.f84532c, jSONObject.toString());
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f138477n, (String) null, e11);
        }
    }

    /* renamed from: i0 */
    private void m154364i0() {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_bluetooth);
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterface.OnClickListener() { // from class: lp.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f138457a.m154360e0();
            }
        });
        customerDialog.m24862G(R.string.cancel, new DialogInterface.OnClickListener() { // from class: lp.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C37541s.m154339G(this.f138459a, dialogInterface, i11);
            }
        });
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: j0 */
    private void m154365j0() {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_location);
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterface.OnClickListener() { // from class: lp.m
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f138467a.m154360e0();
            }
        });
        customerDialog.m24862G(R.string.cancel, new DialogInterface.OnClickListener() { // from class: lp.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C37541s.m154350R(this.f138468a, dialogInterface, i11);
            }
        });
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: b0 */
    public void m154367b0() {
        m91904D(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 24578);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing() || C26117w.m106865q(value)) {
            return;
        }
        this.f138482l = value;
        C6335d.m22919d().m23008u().mo22905d(f138477n, "execute value=" + value);
        m154359d0();
    }

    public C37541s(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f138481k = new C34339a();
        this.f138483m = new Handler(Looper.getMainLooper());
    }

    /* renamed from: G */
    public static /* synthetic */ void m154339G(final C37541s c37541s, DialogInterface dialogInterface, int i11) {
        C6518a.m23605j(c37541s.m91909j(), C8207R.string.request_permission_bluetooth_failed).m23623s();
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", (Object) new ArrayList());
            jSONObject.put("success", false);
            jSONObject.put("msg", "获取蓝牙设备失败,请开启附近设备权限");
            c37541s.f138483m.post(new Runnable() { // from class: lp.k
                @Override // java.lang.Runnable
                public final void run() {
                    C37541s c37541s2 = this.f138463a;
                    c37541s2.m91917r(c37541s2.f84532c, jSONObject.toString());
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f138477n, (String) null, e11);
        }
    }

    /* renamed from: M */
    public static /* synthetic */ void m154345M(C37541s c37541s, C38875b c38875b) {
        c37541s.getClass();
        if (c38875b.f141759b) {
            c37541s.m154356Y();
        } else if (c38875b.f141760c) {
            c37541s.m154364i0();
        } else {
            c37541s.m154364i0();
        }
    }

    /* renamed from: O */
    public static /* synthetic */ void m154347O(final C37541s c37541s, C38876c c38876c, C38875b c38875b) {
        c37541s.getClass();
        if (c38875b.f141759b) {
            if (Build.VERSION.SDK_INT >= 31) {
                c37541s.f138481k.mo137940c(c38876c.m158745s("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_ADVERTISE", "android.permission.BLUETOOTH_CONNECT").subscribe(new InterfaceC39432g() { // from class: lp.j
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        C37541s.m154345M(this.f138462a, (C38875b) obj);
                    }
                }));
                return;
            } else {
                c37541s.m154356Y();
                return;
            }
        }
        if (c38875b.f141760c) {
            c37541s.m154365j0();
        } else {
            c37541s.m154365j0();
        }
    }

    /* renamed from: R */
    public static /* synthetic */ void m154350R(final C37541s c37541s, DialogInterface dialogInterface, int i11) {
        C6518a.m23605j(c37541s.m91909j(), C8207R.string.request_permission_location_failed).m23623s();
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", (Object) new ArrayList());
            jSONObject.put("success", false);
            jSONObject.put("msg", "获取蓝牙设备失败,请开启位置权限");
            c37541s.f138483m.post(new Runnable() { // from class: lp.o
                @Override // java.lang.Runnable
                public final void run() {
                    C37541s c37541s2 = this.f138469a;
                    c37541s2.m91917r(c37541s2.f84532c, jSONObject.toString());
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f138477n, (String) null, e11);
        }
    }

    /* renamed from: Y */
    private void m154356Y() {
        if (C20077a2.m79213A() && !C20077a2.m79215C(m91909j().getApplicationContext())) {
            m154362g0();
        } else {
            m154358c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public void m154358c0() {
        try {
            C6526a.m23665a(m91909j().getApplicationContext()).m23667c(this.f138482l, new a());
        } catch (Exception e11) {
            this.f138483m.post(new Runnable() { // from class: lp.d
                @Override // java.lang.Runnable
                public final void run() {
                    C37541s c37541s = this.f138452a;
                    c37541s.m91917r(c37541s.f84532c, e11.getLocalizedMessage());
                }
            });
            C6335d.m22919d().m23008u().mo22908e(f138477n, (String) null, e11);
        }
    }

    /* renamed from: d0 */
    private void m154359d0() {
        int i11 = b.f138485a[m154366X().ordinal()];
        if (i11 != 1) {
            if (i11 != 3) {
                return;
            }
            m154361f0();
            return;
        }
        m154357a0();
    }

    /* renamed from: X */
    public BluetoothState m154366X() {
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
                m154363h0();
                return;
            } else {
                m154357a0();
                return;
            }
        }
        if (requestCode == 24576) {
            m154357a0();
        } else if (requestCode == 24578) {
            m154358c0();
        }
    }
}
