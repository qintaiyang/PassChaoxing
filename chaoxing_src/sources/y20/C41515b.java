package y20;

import a30.ApplicationC0064a;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.alibaba.android.arouter.utils.C3734b;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.bean.DeviceInfo;
import com.toofifi.mobile.common.AppStatusManager;
import com.toofifi.mobile.component.net.C30539l;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.utils.C30686b;
import com.toofifi.mobile.utils.C30688d;
import com.toofifi.mobile.utils.C30693i;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import u20.C40423c;
import u20.C40427g;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y20.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41515b {

    /* renamed from: i */
    public static final String f150844i = "b";

    /* renamed from: j */
    public static C41515b f150845j;

    /* renamed from: k */
    public static Object f150846k = new Object();

    /* renamed from: l */
    public static final /* synthetic */ boolean f150847l = false;

    /* renamed from: a */
    public long f150848a = 0;

    /* renamed from: b */
    public byte[] f150849b = new byte[72];

    /* renamed from: c */
    public Lock f150850c = new ReentrantLock();

    /* renamed from: d */
    public int f150851d = 0;

    /* renamed from: e */
    public long f150852e = 0;

    /* renamed from: f */
    public boolean f150853f = false;

    /* renamed from: g */
    public float f150854g;

    /* renamed from: h */
    public float f150855h;

    /* renamed from: g */
    public static C41515b m167933g() {
        synchronized (f150846k) {
            try {
                if (f150845j == null) {
                    f150845j = new C41515b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f150845j;
    }

    /* renamed from: A */
    public void m167934A(int i11) {
        String str = f150844i;
        Log.e(str, "seekMediaProgress() enter. progress=" + i11);
        ApplicationC0064a.m247b().f216a.m123800n0(i11);
        Log.e(str, "seekMediaProgress() exit.");
    }

    /* renamed from: B */
    public void m167935B(int i11) {
        if (i11 == 13) {
            ApplicationC0064a.m247b().f216a.m123806q0(C40428h.f147602n, 1);
        } else if (i11 == 1) {
            ApplicationC0064a.m247b().f216a.m123790g1();
            C40428h.f147573T = 1;
            String str = C40428h.f147602n;
            AppStatusManager.f116089c.lock();
            C40428h.f147575V = str;
            AppStatusManager.f116089c.unlock();
        }
        ApplicationC0064a.m247b().f216a.m123748G(C40428h.f147602n, i11);
    }

    /* renamed from: C */
    public int m167936C(byte[] bArr, int i11, int i12) {
        String str = C40428h.f147602n;
        if (!TextUtils.isEmpty(str)) {
            return 0;
        }
        Log.e(f150844i, "sendClientExtendCmd() failed, rstCode=1,cause by:ip=" + str);
        return 1;
    }

    /* renamed from: E */
    public void m167938E(String str) {
        String str2 = C40428h.f147602n;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ApplicationC0064a.m247b().f216a.m123743A0(str2, str);
    }

    /* renamed from: F */
    public void m167939F(int i11) {
        if (TextUtils.isEmpty(C40428h.f147602n)) {
            return;
        }
        ApplicationC0064a.m247b().f216a.m123822x(i11);
    }

    /* renamed from: G */
    public void m167940G(int i11) {
        String str = C40428h.f147602n;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ApplicationC0064a.m247b().f216a.m123750H(str, i11, 0, 0);
    }

    /* renamed from: H */
    public void m167941H(String str, int i11) {
        if (i11 == 0) {
            ApplicationC0064a.m247b().f216a.m123793i0(C40428h.f147602n, str);
        } else {
            ApplicationC0064a.m247b().f216a.m123746F(C40428h.f147602n);
        }
    }

    /* renamed from: J */
    public void m167943J(int i11) {
        String str = f150844i;
        Log.e(str, "setMediaVol() enter. type=" + i11);
        if (i11 == 0) {
            ApplicationC0064a.m247b().f216a.m123783c1();
        } else if (1 == i11) {
            ApplicationC0064a.m247b().f216a.m123747F0(0);
        }
        Log.e(str, "setMediaVol() exit.");
    }

    /* renamed from: L */
    public void m167945L(Intent intent) {
        String str = f150844i;
        Log.e(str, "setProjectionResultData() enter. data=" + intent);
        ApplicationC0064a.m247b().f216a.m123825z(intent);
        Log.e(str, "setProjectionResultData() exit. data=" + intent);
    }

    /* renamed from: M */
    public int m167946M(int i11, int i12) {
        String str = C40428h.f147602n;
        if (!TextUtils.isEmpty(str)) {
            ApplicationC0064a.m247b().f216a.m123796k().m124066l(i11, i12);
            return 0;
        }
        Log.e(f150844i, "setServerScreenPlayMarkingPan() failed, rstCode=1,cause by:ip=" + str);
        return 1;
    }

    /* renamed from: N */
    public int m167947N(int i11) {
        String str = C40428h.f147602n;
        if (!TextUtils.isEmpty(str)) {
            ApplicationC0064a.m247b().f216a.m123796k().m124073y(i11);
            return 0;
        }
        Log.e(f150844i, "setServerScreenPlayMode() failed, rstCode=1,cause by:ip=" + str);
        return 1;
    }

    /* renamed from: O */
    public int m167948O(String str, long j11, long j12) {
        String str2;
        StringBuilder sb2;
        int i11;
        String str3 = C40428h.f147602n;
        if (str == null || str.length() < 1 || str3 == null || str3.length() < 1) {
            Log.e(f150844i, "startTffDocument() failed. path == null || path.length() < 1 || ip == null || ip.length() < 1. rstCode=1");
            return 1;
        }
        if (C30539l.m123859a().m123863e(str)) {
            String strSubstring = str.substring(str.lastIndexOf(47) + 1);
            if (strSubstring != null) {
                ApplicationC0064a.m247b().f216a.m123754J(str3, strSubstring, j11, j12);
                Log.e(f150844i, "startTffDocument() exit.");
                return 0;
            }
            str2 = f150844i;
            sb2 = new StringBuilder();
            sb2.append("startTffDocument() failed. file_name == null, rstCode=");
            i11 = 3;
        } else {
            str2 = f150844i;
            sb2 = new StringBuilder();
            sb2.append("startTffDocument() call startServer(path) failed. rstCode=");
            i11 = 2;
        }
        sb2.append(i11);
        Log.e(str2, sb2.toString());
        return i11;
    }

    /* renamed from: P */
    public int m167949P(int i11, String str) {
        StringBuilder sb2;
        int i12;
        String str2 = C40428h.f147602n;
        String str3 = f150844i;
        Log.d(str3, "startTffMovie() enter.ip=" + str2 + "; path=" + str);
        boolean zM123863e = C30539l.m123859a().m123863e(str);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("startTffMovie() call startServer(path) serverStartedSuccess=");
        sb3.append(zM123863e);
        Log.e(str3, sb3.toString());
        if (zM123863e) {
            String strSubstring = str.substring(str.lastIndexOf(47) + 1);
            if (strSubstring != null) {
                ApplicationC0064a.m247b().f216a.m123823y(i11, str2, strSubstring);
                Log.d(str3, "startTffMovie() exit.");
                return 0;
            }
            sb2 = new StringBuilder();
            sb2.append("startTffMovie() failed. file_name == null, rstCode=");
            i12 = 3;
        } else {
            sb2 = new StringBuilder();
            sb2.append("startTffMovie() call startServer(path) failed. rstCode=");
            i12 = 2;
        }
        sb2.append(i12);
        Log.d(str3, sb2.toString());
        return i12;
    }

    /* renamed from: Q */
    public void m167950Q() {
        String str = f150844i;
        Log.d(str, "startTffMirror() enter.ip=" + C40428h.f147602n);
        ApplicationC0064a.m247b().f216a.m123824y0(C40428h.f147602n);
        Log.d(str, "startTffMirror() exit.");
    }

    /* renamed from: R */
    public void m167951R() {
        String str = C40428h.f147602n;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ApplicationC0064a.m247b().f216a.m123751H0(str, 0);
    }

    /* renamed from: S */
    public void m167952S(String str) {
        String str2 = C40428h.f147602n;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ApplicationC0064a.m247b().f216a.m123765P0(str2, str);
    }

    /* renamed from: T */
    public int m167953T(LinearLayout linearLayout) {
        String str = C40428h.f147602n;
        if (TextUtils.isEmpty(str)) {
            Log.e(f150844i, "startServerScreenPlay() failed, rstCode=1,cause by:ip=" + str);
            return 1;
        }
        if (linearLayout == null) {
            Log.e(f150844i, "startServerScreenPlay() failed, rstCode=2,cause by:(linearLayout == null)");
            return 2;
        }
        RelativeLayout relativeLayout = (RelativeLayout) ((LayoutInflater) ApplicationC0064a.m247b().getApplicationContext().getSystemService("layout_inflater")).inflate(C30454R.layout.subview_server_screen, (ViewGroup) null);
        linearLayout.addView(relativeLayout);
        C40428h.f147558E = 1;
        C40428h.f147574U = 1;
        ApplicationC0064a.m247b().f216a.m123796k().m124067m(relativeLayout);
        ApplicationC0064a.m247b().f216a.m123778Y0(str);
        return 0;
    }

    /* renamed from: U */
    public int m167954U(int i11, InterfaceC41517d interfaceC41517d) {
        String str = C40428h.f147602n;
        if (TextUtils.isEmpty(str)) {
            Log.e(f150844i, "startTffSnapshot() failed, rstCode=1,cause by:ip=" + str);
            return 1;
        }
        boolean zM123862d = C30539l.m123859a().m123862d(interfaceC41517d);
        if (zM123862d) {
            ApplicationC0064a.m247b().f216a.m123763O0(str, i11);
            return 0;
        }
        Log.e(f150844i, "startTffSnapshot() call startSnapServer(snapshotListener) failed. serverStartedSuccess=" + zM123862d + ",snapshotListener=" + interfaceC41517d);
        return 2;
    }

    /* renamed from: V */
    public int m167955V(Context context) {
        String str = f150844i;
        Log.d(str, "startTffMobileService() enter.");
        ApplicationC0064a applicationC0064aM247b = ApplicationC0064a.m247b();
        applicationC0064aM247b.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            applicationC0064aM247b.getApplicationContext().startForegroundService(new Intent(applicationC0064aM247b.getApplicationContext(), (Class<?>) UdpService.class));
        } else {
            applicationC0064aM247b.getApplicationContext().startService(new Intent(applicationC0064aM247b.getApplicationContext(), (Class<?>) UdpService.class));
        }
        Log.d(str, "startTffMobileService() exit.");
        return 0;
    }

    /* renamed from: W */
    public void m167956W() {
        String str = f150844i;
        Log.d(str, "stopTffMovie() enter.");
        ApplicationC0064a.m247b().f216a.m123777X0();
        C30539l.m123859a().m123861c(str + " case What.STOP_MOVIE");
        C40428h.f147603o.m163124a();
        synchronized (C40423c.m164300a()) {
            C40423c.m164300a().m164301b(1);
            C40423c.m164300a().notify();
        }
        Log.d(str, "stopTffMovie() exit.");
    }

    /* renamed from: X */
    public void m167957X() {
        String str = f150844i;
        Log.d(str, "stopMediaProjection() enter.");
        if (ApplicationC0064a.m247b().f216a != null) {
            ApplicationC0064a.m247b().f216a.m123807q1();
            ApplicationC0064a.m247b().f216a.m123801n1();
        }
        Log.d(str, "stopMediaProjection() exit.");
    }

    /* renamed from: Y */
    public void m167958Y() {
        String str = f150844i;
        Log.d(str, "stopTffMirror() enter.");
        ApplicationC0064a.m247b().f216a.m123745E0();
        synchronized (C40423c.m164300a()) {
            C40423c.m164300a().m164301b(1);
            C40423c.m164300a().notify();
        }
        Log.d(str, "stopTffMirror() exit.");
    }

    /* renamed from: Z */
    public int m167959Z() {
        String str = C40428h.f147602n;
        if (!TextUtils.isEmpty(str)) {
            ApplicationC0064a.m247b().f216a.m123785d1(str);
            ApplicationC0064a.m247b().f216a.m123796k().m124070u();
            C40428h.f147558E = 0;
            C40428h.f147574U = 0;
            return 0;
        }
        Log.e(f150844i, "stopServerScreenPlay() failed, rstCode=1,cause by:ip=" + str);
        return 1;
    }

    /* renamed from: a */
    public void m167960a(String str, String str2) {
        C40428h.f147609u = str2;
        ApplicationC0064a.m247b().f216a.m123809r0(str, str2);
    }

    /* renamed from: b0 */
    public int m167963b0(Context context) {
        String str = f150844i;
        Log.d(str, "startTffMobileService() enter.");
        ApplicationC0064a.m247b().m254h();
        Log.d(str, "startTffMobileService() exit.");
        return 0;
    }

    /* renamed from: c */
    public void m167964c(DeviceInfo deviceInfo) {
        String str = f150844i;
        Log.d(str, "connect() enter. before call manualSendMobileDevConnect() ip=" + deviceInfo.f116086ip);
        String str2 = deviceInfo.f116086ip;
        byte b11 = deviceInfo.compatibleId;
        ApplicationC0064a.m247b().f216a.m123752I(C40428h.f147602n, str2);
        if (b11 >= 6) {
            ApplicationC0064a.m247b().f216a.m123786e(str2, "");
        } else if (b11 >= 5) {
            ApplicationC0064a.m247b().f216a.m123826z0(str2, 1);
        }
        C40428h.m164326k(str2);
        Log.d(str, "connect() exit. after call manualSendMobileDevConnect() ip=" + deviceInfo.f116086ip);
    }

    /* renamed from: c0 */
    public void m167965c0(Context context) {
        String str = f150844i;
        Log.e(str, "updateDataWhenWifiConnected() enter.");
        String strM167977o = m167977o(((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getIpAddress());
        String strM167973k = m167973k(context);
        C40428h.f147601m = strM167973k;
        if (strM167977o == null) {
            strM167977o = strM167973k;
        }
        C40428h.f147599k = strM167977o;
        if (strM167977o != null) {
            C40428h.f147600l = Integer.parseInt(C40428h.f147599k.substring(strM167977o.lastIndexOf(C3734b.f7400h) + 1));
        }
        Log.e(str, "updateDataWhenWifiConnected() exit. GlobalData.CURRENT_WIFI_SSID=" + C40428h.f147601m + ",GlobalData.LOCAL_IP=" + C40428h.f147599k + ",GlobalData.LOCAL_IP_SUFFIX=" + C40428h.f147600l);
    }

    /* renamed from: d */
    public void m167966d(String str) {
        String str2 = f150844i;
        Log.d(str2, "disconnect() enter.before call manualSendMobileDevDisonnect() ip=" + str);
        if (!TextUtils.isEmpty(str)) {
            if (!AppStatusManager.m123663g()) {
                ApplicationC0064a.m247b().f216a.m123792h1(AppStatusManager.m123658b());
            }
            ApplicationC0064a.m247b().f216a.m123772T0(str);
            SystemClock.sleep(100L);
            ApplicationC0064a.m247b().f216a.m123752I(str, "");
        }
        Log.d(str2, "disconnect() exit.after call manualSendMobileDevDisonnect() ip=" + str);
    }

    /* renamed from: d0 */
    public void m167967d0() {
        String str = f150844i;
        Log.e(str, "updateDataWhenWifiDisconnected() enter.");
        C40428h.f147601m = null;
        C40428h.m164325j();
        C40428h.m164326k(null);
        Log.e(str, "updateDataWhenWifiDisconnected() exit.");
    }

    /* renamed from: e */
    public String m167968e(String str) {
        String str2 = f150844i;
        Log.d(str2, "getDevName() enter.");
        String strM164323h = C40428h.m164323h(str);
        Log.d(str2, "getDevName() devName=" + strM164323h);
        return strM164323h;
    }

    /* renamed from: j */
    public int m167972j(int[] iArr) {
        String str = C40428h.f147602n;
        if (TextUtils.isEmpty(str)) {
            Log.e(f150844i, "procClickEvent() failed, rstCode=1,cause by:ip=" + str);
            return 1;
        }
        if (iArr != null && iArr.length >= 2) {
            iArr[0] = C40428h.f147555B;
            iArr[1] = C40428h.f147556C;
            return 0;
        }
        Log.e(f150844i, "procClickEvent() failed, rstCode=2,cause by:(receiver_screen_wh == null || receiver_screen_wh.length < 2)");
        return 2;
    }

    /* renamed from: k */
    public final String m167973k(Context context) {
        String ssid;
        NetworkInfo activeNetworkInfo;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 <= 26 || i11 == 28) {
            ssid = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getSSID();
        } else {
            if (i11 != 27 || (activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected() || activeNetworkInfo.getExtraInfo() == null) {
                return "unknown id";
            }
            ssid = activeNetworkInfo.getExtraInfo();
        }
        return ssid.replace("\"", "");
    }

    /* renamed from: l */
    public String m167974l() {
        Log.e(f150844i, "getWifiSsid() enter. wifiSsid=" + C40428h.f147601m);
        return C40428h.f147601m;
    }

    /* renamed from: m */
    public boolean m167975m() {
        String str = C40428h.f147602n;
        if (!TextUtils.isEmpty(str)) {
            return ApplicationC0064a.m247b().f216a.m123796k().m124069p();
        }
        Log.e(f150844i, "hasPaintLine() failed, rstCode=false,cause by:ip=" + str);
        return false;
    }

    /* renamed from: n */
    public int m167976n(Context context) {
        String str = f150844i;
        Log.d(str, "init() enter.");
        ApplicationC0064a.m247b().m252d(context);
        Log.d(str, "init() exit.");
        return 0;
    }

    /* renamed from: o */
    public final String m167977o(int i11) {
        return (i11 & 255) + C3734b.f7400h + ((i11 >> 8) & 255) + C3734b.f7400h + ((i11 >> 16) & 255) + C3734b.f7400h + ((i11 >> 24) & 255);
    }

    /* renamed from: p */
    public int m167978p(String str, String str2, String str3) {
        StringBuilder sb2;
        int i11;
        String str4 = C40428h.f147601m;
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(str);
        String str5 = f150844i;
        Log.e(str5, "isDeviceExisted() enter. ip=" + str + "; wifiSsid=" + str2 + "; devName=" + str3 + "; curWifSsid=" + str4);
        if (deviceInfoM164321f == null) {
            sb2 = new StringBuilder();
            sb2.append("isDeviceExisted(), device is not exist. deviceInfo == null, rstCode=");
            i11 = 1;
        } else if (str2 == null || str4 == null) {
            sb2 = new StringBuilder();
            sb2.append("isDeviceExisted(), device is not exist. wifiSsid == null ||curWifSsid == null, rstCode=");
            i11 = 2;
        } else if (str2.equals(str4)) {
            String str6 = deviceInfoM164321f.devname;
            Log.e(str5, "isDeviceExisted() curDevName=" + str6);
            if (str6 == null || str3 == null) {
                sb2 = new StringBuilder();
                sb2.append("isDeviceExisted(), device is not exist. curDevName == null || devName == null, rstCode=");
                i11 = 4;
            } else {
                if (str6.equals(str3)) {
                    Log.e(str5, "isDeviceExisted() exit.");
                    return 0;
                }
                sb2 = new StringBuilder();
                sb2.append("isDeviceExisted(), device is not exist. !curDevName.equals(devName), rstCode=");
                i11 = 5;
            }
        } else {
            sb2 = new StringBuilder();
            sb2.append("isDeviceExisted(), device is not exist. !wifiSsid.equals(curWifSsid), rstCode=");
            i11 = 3;
        }
        sb2.append(i11);
        Log.e(str5, sb2.toString());
        return i11;
    }

    /* renamed from: r */
    public void m167980r() {
        String str = f150844i;
        Log.e(str, "pausePlay() enter.");
        ApplicationC0064a.m247b().f216a.m123758L0();
        Log.e(str, "pausePlay() exit.");
    }

    /* renamed from: s */
    public int m167981s(float f11, float f12) {
        String str = C40428h.f147602n;
        if (!TextUtils.isEmpty(str)) {
            ApplicationC0064a.m247b().f216a.m123796k().m124064j(f11, f12);
            return 0;
        }
        Log.e(f150844i, "procClickEvent() failed, rstCode=1,cause by:ip=" + str);
        return 1;
    }

    /* renamed from: u */
    public int m167983u(InterfaceC41516c interfaceC41516c) {
        String str = C40428h.f147602n;
        if (TextUtils.isEmpty(str)) {
            Log.e(f150844i, "registerServerExtendCmd() failed, rstCode=1,cause by:ip=" + str);
            return 1;
        }
        if (interfaceC41516c != null) {
            return 0;
        }
        Log.e(f150844i, "registerServerExtendCmd() failed, rstCode=2,cause by:(listener == null)");
        return 2;
    }

    /* renamed from: v */
    public void m167984v(List<String> list) {
        C40428h.f147593g0 = list;
        String str = C40428h.f147602n;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ApplicationC0064a.m247b().f216a.m123789g0(str);
    }

    /* renamed from: w */
    public void m167985w() {
        String str = f150844i;
        Log.e(str, "resumePlay() enter.");
        ApplicationC0064a.m247b().f216a.m123770S0();
        Log.e(str, "resumePlay() exit.");
    }

    /* renamed from: D */
    public void m167937D(int i11) {
        ApplicationC0064a.m247b().f216a.m123791h0(C40428h.f147602n, i11);
    }

    /* renamed from: I */
    public void m167942I(byte b11, int i11, int i12, int i13, int i14, int i15, int i16) {
        ApplicationC0064a.m247b().f216a.m123817v(b11, i11, i12, i13, i14, i15, i16);
    }

    /* renamed from: K */
    public void m167944K(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C40428h.f147597i0.lock();
        C30686b.m124459h("spkey_mobile_devname", str);
        C40428h.f147597i0.unlock();
    }

    /* renamed from: a0 */
    public int m167961a0() {
        C30539l.m123859a().m123860b();
        return 0;
    }

    /* renamed from: b */
    public void m167962b() {
        C40428h.m164325j();
    }

    /* renamed from: f */
    public Collection<DeviceInfo> m167969f() {
        return C40428h.m164324i();
    }

    /* renamed from: h */
    public int m167970h() {
        AppStatusManager.EnumAppStatus enumAppStatusM123657a = AppStatusManager.m123657a();
        String str = f150844i;
        Log.e(str, "getMirrorStatus() enter. appStatus=" + enumAppStatusM123657a);
        int i11 = 0;
        if (AppStatusManager.EnumAppStatus.free != enumAppStatusM123657a) {
            if (AppStatusManager.EnumAppStatus.played_mirror == enumAppStatusM123657a) {
                i11 = 1;
            } else if (AppStatusManager.EnumAppStatus.played_video == enumAppStatusM123657a) {
                i11 = 2;
            } else if (AppStatusManager.EnumAppStatus.played_music == enumAppStatusM123657a) {
                i11 = 3;
            } else if (AppStatusManager.EnumAppStatus.played_photo == enumAppStatusM123657a) {
                i11 = 4;
            } else if (AppStatusManager.m123674r()) {
                i11 = 10;
            } else if (AppStatusManager.m123675s()) {
                i11 = 11;
            }
        }
        Log.e(str, "getMirrorStatus() exit.");
        return i11;
    }

    /* renamed from: i */
    public String m167971i() {
        return C40428h.m164322g();
    }

    /* renamed from: q */
    public boolean m167979q(String str) {
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(str);
        String str2 = f150844i;
        Log.e(str2, "isDeviceExisted() enter. ip=" + str);
        if (deviceInfoM164321f != null) {
            return true;
        }
        Log.e(str2, "isDeviceExisted(), device is not exist. deviceInfo == null, rstCode=1");
        return false;
    }

    /* renamed from: t */
    public void m167982t(MotionEvent motionEvent, int i11, int i12) {
        int action = motionEvent.getAction();
        int actionMasked = motionEvent.getActionMasked();
        int pointerCount = motionEvent.getPointerCount();
        if (action == 2) {
            this.f150853f = false;
            if (SystemClock.uptimeMillis() - this.f150848a > 40) {
                this.f150848a = SystemClock.uptimeMillis();
            } else {
                return;
            }
        } else if (action == 0) {
            this.f150852e = SystemClock.uptimeMillis();
            this.f150854g = motionEvent.getX(0);
            this.f150855h = motionEvent.getY(0);
            this.f150853f = false;
        } else if (action == 1 && SystemClock.uptimeMillis() - this.f150852e <= 400 && Math.abs(motionEvent.getX(0) - this.f150854g) < 10.0f && Math.abs(motionEvent.getY(0) - this.f150855h) < 10.0f) {
            this.f150853f = true;
        }
        this.f150850c.lock();
        int i13 = this.f150851d;
        byte[] bArr = this.f150849b;
        if (i13 == 2) {
            bArr[0] = 1;
            if (this.f150853f) {
                bArr[61] = 0;
            } else {
                bArr[61] = (byte) pointerCount;
            }
        } else {
            bArr[0] = 2;
            bArr[61] = (byte) pointerCount;
        }
        this.f150849b[62] = (byte) i13;
        byte[] bArrM124467f = C30688d.m124467f(action);
        System.arraycopy(bArrM124467f, 0, this.f150849b, 63, 4);
        System.arraycopy(bArrM124467f, 0, this.f150849b, 67, 4);
        this.f150849b[71] = (byte) this.f150851d;
        for (int i14 = 0; i14 <= pointerCount - 1 && i14 < 10; i14++) {
            byte[] bArr2 = this.f150849b;
            int i15 = i14 * 6;
            bArr2[i15 + 1] = (byte) actionMasked;
            bArr2[i15 + 2] = (byte) i14;
            int x11 = (int) motionEvent.getX(i14);
            int y11 = (int) motionEvent.getY(i14);
            int i16 = (x11 * 1920) / i11;
            int i17 = this.f150851d;
            if (i17 == 2) {
                byte[] bArr3 = this.f150849b;
                bArr3[i15 + 3] = (byte) (x11 & 255);
                bArr3[i15 + 4] = (byte) ((x11 >> 8) & 255);
            } else {
                byte[] bArr4 = this.f150849b;
                bArr4[i15 + 3] = (byte) (i16 & 255);
                bArr4[i15 + 4] = (byte) ((i16 >> 8) & 255);
            }
            int i18 = (y11 * 1080) / i12;
            if (i17 == 2) {
                byte[] bArr5 = this.f150849b;
                bArr5[i15 + 5] = (byte) (y11 & 255);
                bArr5[i15 + 6] = (byte) ((y11 >> 8) & 255);
            } else {
                byte[] bArr6 = this.f150849b;
                bArr6[i15 + 5] = (byte) (i18 & 255);
                bArr6[i15 + 6] = (byte) ((i18 >> 8) & 255);
            }
        }
        ApplicationC0064a.m247b().f216a.m123757L(C40428h.f147602n, this.f150849b);
        this.f150850c.unlock();
    }

    /* renamed from: x */
    public void m167986x(float f11, float f12, float f13) {
        ApplicationC0064a.m247b().f216a.m123820w(f11, f12, f13);
    }

    /* renamed from: y */
    public void m167987y() {
        String str;
        String str2;
        if (ApplicationC0064a.m247b().f216a == null) {
            str = f150844i;
            str2 = "scanDevices() failed, ClientApplication.getInstance().udpService == null";
        } else {
            if (C40427g.m164311h() == 0) {
                Log.e("broadcast_debug", "scanDevices() before call udpService.getDeviceList()");
                ApplicationC0064a.m247b().f216a.m123813t();
            } else {
                C40427g.m164308e(0);
            }
            str = f150844i;
            str2 = "scanDevices() exit.";
        }
        Log.d(str, str2);
    }

    /* renamed from: z */
    public void m167988z(String str) throws NumberFormatException {
        if (!AppStatusManager.m123663g()) {
            ApplicationC0064a.m247b().f216a.m123792h1(AppStatusManager.m123658b());
        }
        ApplicationC0064a.m247b().f216a.m123772T0(C40428h.f147602n);
        if (!C40427g.m164314k(str)) {
            int length = 8;
            byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
            byte[] bytes = str.getBytes();
            if (bytes.length <= 8) {
                length = bytes.length;
            }
            System.arraycopy(bytes, 0, bArr, 0, length);
            Collection<DeviceInfo> collectionM164324i = C40428h.m164324i();
            String strM124495d = C30693i.m124495d(str);
            Iterator<DeviceInfo> it = collectionM164324i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DeviceInfo next = it.next();
                if (next.isUsePinCode == 1 && C30688d.m124466e(next.pincodeBytes, bArr)) {
                    Log.e("Pincode", "pincodeBytes = " + Arrays.toString(bArr) + ", ip already exist, ip = " + next.f116086ip);
                    strM124495d = next.f116086ip;
                    break;
                }
            }
            ApplicationC0064a.m247b().f216a.m123752I(C40428h.f147602n, strM124495d);
            ApplicationC0064a.m247b().f216a.m123786e(strM124495d, str);
            return;
        }
        ApplicationC0064a.m247b().f216a.m123752I(C40428h.f147602n, str);
        ApplicationC0064a.m247b().f216a.m123786e(str, "");
    }
}
