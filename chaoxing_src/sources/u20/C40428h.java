package u20;

import a30.ApplicationC0064a;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.base.DialogManager;
import com.toofifi.mobile.bean.DeviceInfo;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30686b;
import com.toofifi.mobile.utils.C30688d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import t20.C40133d;
import t20.C40141l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u20.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40428h {

    /* renamed from: A */
    public static int f147554A;

    /* renamed from: F */
    public static byte f147559F;

    /* renamed from: G */
    public static byte f147560G;

    /* renamed from: H */
    public static byte f147561H;

    /* renamed from: I */
    public static byte f147562I;

    /* renamed from: J */
    public static int f147563J;

    /* renamed from: K */
    public static int f147564K;

    /* renamed from: L */
    public static int f147565L;

    /* renamed from: M */
    public static int f147566M;

    /* renamed from: N */
    public static boolean f147567N;

    /* renamed from: W */
    public static ConcurrentHashMap<String, DeviceInfo> f147576W;

    /* renamed from: X */
    public static Lock f147577X;

    /* renamed from: Y */
    public static Bitmap f147578Y;

    /* renamed from: Z */
    public static boolean f147579Z;

    /* renamed from: a */
    public static String f147580a;

    /* renamed from: a0 */
    public static int f147581a0;

    /* renamed from: b */
    public static String f147582b;

    /* renamed from: b0 */
    public static Lock f147583b0;

    /* renamed from: c */
    public static String f147584c;

    /* renamed from: c0 */
    public static byte f147585c0;

    /* renamed from: d */
    public static int f147586d;

    /* renamed from: d0 */
    public static Lock f147587d0;

    /* renamed from: e */
    public static boolean f147588e;

    /* renamed from: e0 */
    public static String f147589e0;

    /* renamed from: f */
    public static int f147590f;

    /* renamed from: f0 */
    public static List<String> f147591f0;

    /* renamed from: g */
    public static int f147592g;

    /* renamed from: g0 */
    public static List<String> f147593g0;

    /* renamed from: h */
    public static int f147594h;

    /* renamed from: h0 */
    public static Handler f147595h0;

    /* renamed from: i */
    public static int f147596i;

    /* renamed from: i0 */
    public static Lock f147597i0;

    /* renamed from: j */
    public static int f147598j;

    /* renamed from: k */
    public static String f147599k;

    /* renamed from: l */
    public static int f147600l;

    /* renamed from: m */
    public static String f147601m;

    /* renamed from: n */
    public static String f147602n;

    /* renamed from: q */
    public static Context f147605q;

    /* renamed from: r */
    public static boolean f147606r;

    /* renamed from: s */
    public static String f147607s;

    /* renamed from: u */
    public static String f147609u;

    /* renamed from: x */
    public static boolean f147612x;

    /* renamed from: y */
    public static boolean f147613y;

    /* renamed from: z */
    public static boolean f147614z;

    /* renamed from: o */
    public static C40141l f147603o = new C40141l();

    /* renamed from: p */
    public static List<String> f147604p = new ArrayList();

    /* renamed from: t */
    public static int f147608t = 1;

    /* renamed from: v */
    public static byte f147610v = 0;

    /* renamed from: w */
    public static int f147611w = 0;

    /* renamed from: B */
    public static int f147555B = 0;

    /* renamed from: C */
    public static int f147556C = 0;

    /* renamed from: D */
    public static int f147557D = 0;

    /* renamed from: E */
    public static int f147558E = 0;

    /* renamed from: O */
    public static int f147568O = 0;

    /* renamed from: P */
    public static int f147569P = 0;

    /* renamed from: Q */
    public static int f147570Q = 0;

    /* renamed from: R */
    public static int f147571R = 0;

    /* renamed from: S */
    public static int f147572S = 0;

    /* renamed from: T */
    public static int f147573T = 0;

    /* renamed from: U */
    public static int f147574U = 0;

    /* renamed from: V */
    public static String f147575V = "0.0.0.0";

    /* renamed from: c */
    public static byte m164318c(byte b11, int i11) {
        if (i11 > 7 || i11 < 0) {
            return (byte) 0;
        }
        return (byte) ((b11 >> i11) & 1);
    }

    /* renamed from: f */
    public static DeviceInfo m164321f(String str) {
        if (str != null && !str.isEmpty()) {
            f147577X.lock();
            int size = f147576W.size();
            f147577X.unlock();
            if (size > 0) {
                f147577X.lock();
                DeviceInfo deviceInfo = f147576W.get(str);
                f147577X.unlock();
                return deviceInfo;
            }
        }
        return null;
    }

    /* renamed from: n */
    public static boolean m164329n(DeviceInfo deviceInfo) {
        int iIntValue = ((Integer) C30686b.m124455d("spkey_support_acrossip_play", 0)).intValue();
        if (iIntValue == 1 && f147608t != 0) {
            f147608t = 0;
        }
        return deviceInfo.isUsePinCode == 0 || deviceInfo.PINCODE == 0 || iIntValue == 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: u20.h$a */
    public static class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            int i11 = message.what;
            if (i11 != 4102) {
                if (i11 != 4106) {
                    if (i11 == 4257) {
                        Log.i("gHandler", "case What.MSG_PULLPLAY_WAIT_TIMEOUT:");
                    }
                } else {
                    Toast.makeText(ApplicationC0064a.m247b().getApplicationContext(), message.obj + "", 0).show();
                }
            } else {
                C40133d c40133dM123617e = DialogManager.m123617e(3);
                c40133dM123617e.f146263b = (String) message.obj;
                DialogManager.m123624l(c40133dM123617e);
                DialogManager.m123620h();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    static {
        new ReentrantLock();
        f147576W = new ConcurrentHashMap<>();
        f147577X = new ReentrantLock();
        f147578Y = null;
        f147581a0 = 0;
        f147583b0 = new ReentrantLock();
        f147585c0 = (byte) 1;
        f147587d0 = new ReentrantLock();
        f147589e0 = "0.0.0.0";
        f147591f0 = null;
        f147593g0 = null;
        f147595h0 = new a();
        f147597i0 = new ReentrantLock();
    }

    /* renamed from: a */
    public static byte m164316a() {
        DeviceInfo deviceInfoM164321f = m164321f(f147602n);
        if (deviceInfoM164321f != null) {
            return deviceInfoM164321f.compatibleId;
        }
        return (byte) 7;
    }

    /* renamed from: b */
    public static byte m164317b(byte b11) {
        return (byte) ((b11 & 255) >> 6);
    }

    /* renamed from: e */
    public static int m164320e() {
        int i11 = (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(ApplicationC0064a.m247b().getApplicationContext())) ? 0 : 1;
        C30686b.m124459h("spkey_has_float_permission", Integer.valueOf(i11 ^ 1));
        return i11;
    }

    /* renamed from: g */
    public static String m164322g() {
        byte[] bArr = new byte[48];
        f147597i0.lock();
        String strM124456e = C30686b.m124456e("spkey_mobile_devname");
        if (TextUtils.isEmpty(strM124456e)) {
            strM124456e = Build.BRAND + " " + Build.MODEL;
        }
        byte[] bytes = strM124456e.getBytes();
        if (bytes.length > 48) {
            System.arraycopy(bytes, 0, bArr, 0, 48);
            strM124456e = new String(bArr).trim();
        }
        if (strM124456e.length() > 16) {
            strM124456e = strM124456e.substring(0, 16);
        }
        f147597i0.unlock();
        return strM124456e;
    }

    /* renamed from: i */
    public static Collection<DeviceInfo> m164324i() {
        f147577X.lock();
        Collection<DeviceInfo> collectionValues = f147576W.values();
        f147577X.unlock();
        return collectionValues;
    }

    /* renamed from: j */
    public static void m164325j() {
        f147577X.lock();
        f147576W.clear();
        f147577X.unlock();
    }

    /* renamed from: k */
    public static void m164326k(String str) {
        StringBuilder sb2;
        String string;
        f147602n = str;
        C30686b.m124459h("spkey_last_selected_ip", str + "");
        if (!TextUtils.isEmpty(str)) {
            String str2 = (String) C30686b.m124455d("spkey_connected_ip_list", "");
            if (TextUtils.isEmpty(str2)) {
                string = str + "a";
            } else {
                String strReplace = str2.replace(str + "a", "");
                if (strReplace.split("a").length >= 4) {
                    sb2 = new StringBuilder();
                    strReplace = strReplace.substring(strReplace.indexOf("a") + 1);
                } else {
                    sb2 = new StringBuilder();
                }
                sb2.append(strReplace);
                sb2.append(str);
                sb2.append("a");
                string = sb2.toString();
            }
            C30686b.m124459h("spkey_connected_ip_list", string);
            m164332q();
        }
        f147587d0.lock();
        f147585c0 = (byte) 1;
        f147587d0.unlock();
        Log.e("GlobalData", "after setCurrentSelectedIp --  ip = " + str + " , m_tag_support_tcp = 1, who=" + C30685a.m124451u(2));
    }

    /* renamed from: l */
    public static void m164327l(String str, String str2, long j11, byte b11, byte b12, byte b13, byte b14, byte b15, int i11, byte[] bArr, int i12) {
        f147577X.lock();
        DeviceInfo deviceInfo = f147576W.get(str2);
        f147577X.unlock();
        if (deviceInfo == null) {
            deviceInfo = new DeviceInfo(str2, j11);
        }
        if (str == null || str.isEmpty()) {
            str = null;
        }
        if (f147591f0 == null) {
            m164332q();
        }
        if (b15 <= 4000) {
            b15 = 10;
        }
        deviceInfo.responseTime = j11;
        deviceInfo.devname = str;
        deviceInfo.isUsePinCode = b11;
        deviceInfo.receiverConfig = b12;
        deviceInfo.PINCODE = b11 == 0 ? 0 : deviceInfo.INI_PINCODE;
        deviceInfo.receiverType = b13;
        deviceInfo.compatibleId = b14;
        deviceInfo.androidDeviceConnectTimeOut = b15;
        deviceInfo.protocolConfig = i11;
        deviceInfo.sortFlag = f147591f0.indexOf(str2);
        deviceInfo.pincodeBytes = bArr;
        deviceInfo.isSupportAuth = i12;
        f147577X.lock();
        f147576W.put(str2, deviceInfo);
        f147577X.unlock();
    }

    /* renamed from: o */
    public static byte m164330o() {
        DeviceInfo deviceInfoM164321f = m164321f(f147602n);
        if (deviceInfoM164321f != null) {
            return deviceInfoM164321f.receiverType;
        }
        return (byte) 0;
    }

    /* renamed from: p */
    public static int m164331p() {
        f147577X.lock();
        int size = f147576W.size();
        f147577X.unlock();
        return size;
    }

    /* renamed from: s */
    public static byte m164334s() {
        f147587d0.lock();
        byte b11 = f147585c0;
        f147587d0.unlock();
        return b11;
    }

    /* renamed from: t */
    public static int m164335t() {
        f147583b0.lock();
        int i11 = f147581a0 + 1;
        f147581a0 = i11;
        if (1000 < i11) {
            f147581a0 = 0;
        }
        int i12 = f147581a0;
        f147583b0.unlock();
        return i12;
    }

    /* renamed from: d */
    public static byte m164319d(int i11, int i12) {
        byte b11;
        byte[] bArrM124467f = C30688d.m124467f(i11);
        int i13 = 8;
        if (i12 >= 0 && i12 < 8) {
            b11 = bArrM124467f[0];
        } else {
            if (i12 >= 8 && i12 < 16) {
                b11 = bArrM124467f[1];
            } else {
                i13 = 24;
                if (i12 >= 16 && i12 < 24) {
                    b11 = bArrM124467f[2];
                    i12 -= 16;
                } else {
                    if (i12 < 24 || i12 >= 32) {
                        return (byte) 0;
                    }
                    b11 = bArrM124467f[3];
                }
            }
            i12 -= i13;
        }
        return m164318c(b11, i12);
    }

    /* renamed from: h */
    public static String m164323h(String str) {
        String str2;
        DeviceInfo deviceInfoM164321f = m164321f(str);
        if (deviceInfoM164321f != null && deviceInfoM164321f.devname != null) {
            str2 = deviceInfoM164321f.devname + "(" + str + ")";
        } else {
            str2 = f147601m + "(" + str + ")";
        }
        if (!str2.equals(f147607s)) {
            f147607s = str2;
            if (ApplicationC0064a.m247b().f216a != null && 1 == C40427g.m164311h()) {
                Log.e("broadcast_debug", "getDeviceName() before call udpService.sendGetDeviceInfoCmd() lastTipDevName=" + f147607s + ",devname=" + str2 + ",CURRENT_SELECTED_IP=" + f147602n);
                ApplicationC0064a.m247b().f216a.m123804p0(f147602n);
            }
        }
        return str2;
    }

    /* renamed from: m */
    public static boolean m164328m() {
        if (m164316a() > 7) {
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public static void m164332q() {
        List<String> arrayList;
        String str = (String) C30686b.m124455d("spkey_connected_ip_list", "");
        if (!TextUtils.isEmpty(str)) {
            arrayList = Arrays.asList(str.split("a"));
        } else {
            arrayList = new ArrayList<>();
        }
        f147591f0 = arrayList;
        Log.e("GlobalData", "updateConnectedIpList --  ipListStr = " + str + ", connectedIpList.size = " + f147591f0.size());
    }

    /* renamed from: r */
    public static void m164333r(String str) {
        byte bM164319d = 1;
        if (1 != C40427g.m164311h()) {
            DeviceInfo deviceInfoM164321f = m164321f(str);
            bM164319d = 0;
            if (deviceInfoM164321f != null) {
                bM164319d = m164319d(deviceInfoM164321f.protocolConfig, 0);
            }
        }
        Log.e("GlobalData", "after updateByNewIp --  ip = " + str + " , m_tag_support_tcp = " + ((int) bM164319d));
        f147587d0.lock();
        f147585c0 = bM164319d;
        f147587d0.unlock();
    }

    /* renamed from: u */
    public static int m164336u() {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f147577X.lock();
        Collection<DeviceInfo> collectionValues = f147576W.values();
        f147577X.unlock();
        int i11 = 0;
        if (collectionValues == null) {
            return 0;
        }
        for (DeviceInfo deviceInfo : collectionValues) {
            long j11 = jCurrentTimeMillis - deviceInfo.responseTime;
            byte b11 = deviceInfo.androidDeviceConnectTimeOut;
            if (b11 == 0) {
                b11 = 12;
            }
            if (4 > b11) {
                b11 = 4;
            }
            if (j11 > b11 * 1000) {
                Log.e("devconn", "removeOldDevice(" + deviceInfo.f116086ip + ") difftime=" + j11 + ",androidDeviceConnectTimeOut=" + ((int) b11) + ", device.androidDeviceConnectTimeOut=" + ((int) deviceInfo.androidDeviceConnectTimeOut));
                f147577X.lock();
                f147576W.remove(deviceInfo.f116086ip);
                f147577X.unlock();
                String str2 = f147602n;
                if (str2 != null && (str = deviceInfo.f116086ip) != null && str.equals(str2)) {
                    i11 = 1;
                }
            }
        }
        return i11;
    }
}
