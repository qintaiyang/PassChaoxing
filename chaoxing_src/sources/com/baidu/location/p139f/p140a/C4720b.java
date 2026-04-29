package com.baidu.location.p139f.p140a;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.DhcpInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.location.p139f.C4766e;
import com.baidu.location.p139f.C4770g;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p139f.p141b.InterfaceC4759a;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Pattern;

/* renamed from: com.baidu.location.f.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4720b implements InterfaceC4759a {

    /* renamed from: h */
    private Context f11455h;

    /* renamed from: b */
    private boolean f11451b = false;

    /* renamed from: e */
    private WifiManager f11452e = null;

    /* renamed from: f */
    private b f11453f = null;

    /* renamed from: g */
    private C4776k f11454g = null;

    /* renamed from: i */
    private int f11456i = 2000;

    /* renamed from: a */
    public long f11450a = 0;

    /* renamed from: j */
    private long f11457j = 0;

    /* renamed from: k */
    private long f11458k = 0;

    /* renamed from: l */
    private long f11459l = 0;

    /* renamed from: m */
    private String f11460m = null;

    /* renamed from: n */
    private final Object f11461n = new Object();

    /* renamed from: o */
    private final Object f11462o = new Object();

    /* renamed from: p */
    private Handler f11463p = null;

    /* renamed from: q */
    private String f11464q = null;

    /* renamed from: com.baidu.location.f.a.b$a */
    public static class a {

        /* renamed from: a */
        private static C4720b f11465a = new C4720b();
    }

    /* renamed from: com.baidu.location.f.a.b$b */
    public class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null) {
                return;
            }
            if ((!InterfaceC4759a.f11469d || C4770g.m13755h().mo13689a(intent)) && intent.getAction().equals("android.net.wifi.SCAN_RESULTS")) {
                C4720b.this.f11450a = System.currentTimeMillis() / 1000;
                C4720b.this.f11463p.post(new Runnable() { // from class: com.baidu.location.f.a.b.b.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4720b.this.m13541i();
                        synchronized (C4720b.this.f11461n) {
                            try {
                                C4720b.this.f11461n.notifyAll();
                                if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                                    C4770g.m13755h().mo13688a("WifiScan finished, in callback.");
                                }
                            } catch (Throwable th2) {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th2;
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public static C4720b m13530a() {
        return a.f11465a;
    }

    /* renamed from: c */
    public long m13550c() {
        return this.f11457j;
    }

    /* renamed from: b */
    private String m13536b(long j11) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.valueOf((int) (j11 & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j11 >> 8) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j11 >> 16) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j11 >> 24) & 255)));
        return stringBuffer.toString();
    }

    /* renamed from: g */
    private void m13539g() {
        int i11;
        try {
            if (this.f11452e.isWifiEnabled() || this.f11452e.isScanAlwaysAvailable()) {
                this.f11452e.startScan();
                if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                    C4770g.m13755h().mo13688a("wifimanager start scan ...");
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f11457j = System.currentTimeMillis();
        synchronized (this.f11461n) {
            try {
                i11 = this.f11456i;
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            if (i11 != 0) {
                this.f11461n.wait(i11);
            }
        }
    }

    /* renamed from: h */
    private String m13540h() {
        DhcpInfo dhcpInfo;
        WifiManager wifiManager = this.f11452e;
        if (wifiManager == null || (dhcpInfo = wifiManager.getDhcpInfo()) == null) {
            return null;
        }
        return m13536b(dhcpInfo.gateway);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m13541i() {
        WifiManager wifiManager = this.f11452e;
        if (wifiManager == null) {
            return;
        }
        try {
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (scanResults != null && scanResults.size() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    long j11 = 0;
                    for (int i11 = 0; i11 < scanResults.size(); i11++) {
                        if (i11 == 0) {
                            try {
                                j11 = (jCurrentTimeMillis - scanResults.get(0).timestamp) / 1000000;
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                j11 = 0;
                            }
                            sb2.append(scanResults.get(0).BSSID + ";" + Math.abs(scanResults.get(0).level) + ";" + scanResults.get(0).SSID.trim() + ";" + scanResults.get(0).frequency + ";" + j11 + "|");
                        }
                        sb2.append(scanResults.get(i11).BSSID + ";" + Math.abs(scanResults.get(i11).level) + ";" + scanResults.get(i11).SSID.trim() + ";" + scanResults.get(i11).frequency + ";" + (((jCurrentTimeMillis - scanResults.get(i11).timestamp) / 1000000) - j11) + "|");
                    }
                    sb2.append("\t");
                    sb2.append(simpleDateFormat.format(new Date(jCurrentTimeMillis)));
                    sb2.append("\t");
                    sb2.append(jCurrentTimeMillis);
                    sb2.append("\tnull\n");
                    C4770g.m13755h().mo13688a(sb2.toString());
                }
            }
            if (scanResults != null) {
                C4776k c4776k = new C4776k(scanResults, System.currentTimeMillis());
                synchronized (this.f11462o) {
                    try {
                        C4776k c4776k2 = this.f11454g;
                        if (c4776k2 == null || !m13548a(c4776k, c4776k2)) {
                            this.f11454g = c4776k;
                        }
                    } finally {
                    }
                }
            }
        } catch (Exception e12) {
            if (InterfaceC4759a.f11468c) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public C4776k m13542a(long j11) {
        C4766e c4766eM13755h;
        String str;
        if (this.f11452e != null && j11 < 2147483647L) {
            boolean z11 = InterfaceC4759a.f11468c;
            if (z11 && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("Wi-Fi diffTime = " + j11 + "mLastDiffTime = " + this.f11458k);
            }
            if (j11 == this.f11458k) {
                if (z11 && InterfaceC4759a.f11469d) {
                    C4770g.m13755h().mo13688a("System.currentTimeMillis() = " + System.currentTimeMillis() + "wifi diffTime = " + j11 + ", mScanTime = " + this.f11457j);
                }
                if (System.currentTimeMillis() - this.f11457j > j11) {
                    if (z11 && InterfaceC4759a.f11469d) {
                        c4766eM13755h = C4770g.m13755h();
                        str = "time is over";
                        c4766eM13755h.mo13688a(str);
                    }
                    m13539g();
                }
            } else {
                if (z11 && InterfaceC4759a.f11469d) {
                    c4766eM13755h = C4770g.m13755h();
                    str = "diffTime is changed";
                    c4766eM13755h.mo13688a(str);
                }
                m13539g();
            }
        }
        this.f11458k = j11;
        return this.f11454g;
    }

    /* renamed from: d */
    public C4776k m13551d() {
        C4776k c4776kM13531a;
        synchronized (this.f11462o) {
            c4776kM13531a = m13531a(this.f11454g);
        }
        if (c4776kM13531a == null || !c4776kM13531a.m13786b()) {
            try {
                WifiManager wifiManager = this.f11452e;
                return wifiManager != null ? new C4776k(wifiManager.getScanResults(), this.f11457j) : new C4776k(null, 0L);
            } catch (Exception e11) {
                if (InterfaceC4759a.f11468c) {
                    e11.printStackTrace();
                }
            }
        }
        return c4776kM13531a;
    }

    /* renamed from: e */
    public String m13552e() {
        StringBuffer stringBuffer = new StringBuffer();
        WifiInfo wifiInfoM13553f = m13530a().m13553f();
        String strM13544a = m13544a(wifiInfoM13553f, (String) null);
        if (wifiInfoM13553f != null && strM13544a != null) {
            String strReplace = strM13544a.replace(Constants.COLON_SEPARATOR, "");
            int rssi = wifiInfoM13553f.getRssi();
            String strM13540h = m13530a().m13540h();
            if (rssi < 0) {
                rssi = -rssi;
            }
            if (strReplace != null && rssi < 100 && !"020000000000".equals(strReplace)) {
                stringBuffer.append("&wf=");
                stringBuffer.append(strReplace);
                stringBuffer.append(";");
                stringBuffer.append("" + rssi + ";");
                String ssid = wifiInfoM13553f.getSSID();
                if (ssid != null && (ssid.contains("&") || ssid.contains(";"))) {
                    ssid = ssid.replace("&", "_");
                }
                stringBuffer.append(ssid);
                stringBuffer.append("&wf_n=1");
                if (strM13540h != null) {
                    stringBuffer.append("&wf_gw=");
                    stringBuffer.append(strM13540h);
                }
                return stringBuffer.toString();
            }
        }
        return null;
    }

    /* renamed from: f */
    public WifiInfo m13553f() {
        try {
            WifiManager wifiManager = this.f11452e;
            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
            String strM13544a = m13544a(connectionInfo, (String) null);
            if (connectionInfo != null && strM13544a != null && connectionInfo.getRssi() > -100) {
                String strReplace = strM13544a.replace(Constants.COLON_SEPARATOR, "");
                if (!"000000000000".equals(strReplace) && !"".equals(strReplace)) {
                    if (!"020000000000".equals(strReplace)) {
                        return connectionInfo;
                    }
                }
            }
        } catch (Error | Exception unused) {
        }
        return null;
    }

    /* renamed from: a */
    private C4776k m13531a(C4776k c4776k) {
        if (c4776k != null) {
            return new C4776k(c4776k.f11639a, c4776k.f11640b);
        }
        return null;
    }

    /* renamed from: b */
    private String m13537b(String str) {
        return str != null ? (str.contains("&") || str.contains(";")) ? str.replace("&", "_").replace(";", "_") : str : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c0 A[Catch: Exception -> 0x0154, Error -> 0x0159, TryCatch #12 {Error -> 0x0159, Exception -> 0x0154, blocks: (B:72:0x012e, B:74:0x0132, B:76:0x0136, B:82:0x015f, B:85:0x016c, B:88:0x018e, B:103:0x01bb, B:105:0x01c0, B:107:0x01cf, B:109:0x01db, B:112:0x01f2, B:114:0x020b, B:116:0x0211, B:106:0x01c9, B:68:0x0125), top: B:249:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c9 A[Catch: Exception -> 0x0154, Error -> 0x0159, TryCatch #12 {Error -> 0x0159, Exception -> 0x0154, blocks: (B:72:0x012e, B:74:0x0132, B:76:0x0136, B:82:0x015f, B:85:0x016c, B:88:0x018e, B:103:0x01bb, B:105:0x01c0, B:107:0x01cf, B:109:0x01db, B:112:0x01f2, B:114:0x020b, B:116:0x0211, B:106:0x01c9, B:68:0x0125), top: B:249:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01db A[Catch: Exception -> 0x0154, Error -> 0x0159, TryCatch #12 {Error -> 0x0159, Exception -> 0x0154, blocks: (B:72:0x012e, B:74:0x0132, B:76:0x0136, B:82:0x015f, B:85:0x016c, B:88:0x018e, B:103:0x01bb, B:105:0x01c0, B:107:0x01cf, B:109:0x01db, B:112:0x01f2, B:114:0x020b, B:116:0x0211, B:106:0x01c9, B:68:0x0125), top: B:249:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d7 A[Catch: Exception -> 0x008e, Error -> 0x0091, TryCatch #0 {Error -> 0x0091, blocks: (B:19:0x005b, B:44:0x00c2, B:54:0x00f2, B:56:0x00fa, B:60:0x010c, B:62:0x0116, B:118:0x021d, B:125:0x0237, B:127:0x023d, B:129:0x0249, B:131:0x0259, B:161:0x0338, B:148:0x02d3, B:150:0x02d7, B:139:0x028d, B:141:0x0293, B:143:0x029f, B:145:0x02af, B:153:0x02de, B:155:0x02e6, B:157:0x02ea, B:158:0x030d, B:70:0x0129, B:162:0x0342, B:164:0x034e, B:166:0x0352, B:169:0x0372, B:171:0x037a, B:173:0x0386, B:177:0x0397, B:179:0x03a2, B:181:0x03ae, B:184:0x03c2, B:188:0x03d9, B:178:0x039f, B:190:0x03de, B:192:0x03f7, B:196:0x040b, B:199:0x0426, B:201:0x042c, B:203:0x043b, B:204:0x0454, B:206:0x045a, B:208:0x0462, B:212:0x047e, B:209:0x046b, B:211:0x0478, B:213:0x0482, B:215:0x0486, B:217:0x048a, B:218:0x04a7, B:219:0x04ae, B:221:0x04d1, B:223:0x04e1, B:224:0x04ec), top: B:231:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02db A[PHI: r4 r5
  0x02db: PHI (r4v37 boolean) = (r4v35 boolean), (r4v35 boolean), (r4v35 boolean), (r4v35 boolean), (r4v42 boolean) binds: [B:137:0x0289, B:140:0x0291, B:142:0x029d, B:144:0x02ad, B:135:0x0281] A[DONT_GENERATE, DONT_INLINE]
  0x02db: PHI (r5v24 java.util.Random) = 
  (r5v22 java.util.Random)
  (r5v22 java.util.Random)
  (r5v22 java.util.Random)
  (r5v22 java.util.Random)
  (r5v26 java.util.Random)
 binds: [B:137:0x0289, B:140:0x0291, B:142:0x029d, B:144:0x02ad, B:135:0x0281] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0338 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0 A[PHI: r12
  0x00d0: PHI (r12v2 int) = (r12v1 int), (r12v12 int) binds: [B:45:0x00c8, B:47:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016a  */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [java.lang.StringBuffer] */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v44 */
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m13543a(int i11, boolean z11, C4776k c4776k, int i12) {
        String str;
        Random random;
        StringBuffer stringBuffer;
        StringBuilder sb2;
        ArrayList<Long> arrayList;
        WifiInfo wifiInfoM13553f;
        String strM13544a;
        String strReplace;
        String strM13540h;
        int rssi;
        long jElapsedRealtimeNanos;
        int i13;
        int i14;
        StringBuffer stringBuffer2;
        boolean z12;
        long j11;
        boolean z13;
        Random random2;
        String str2;
        boolean z14;
        C4720b c4720b = this;
        if (c4776k == null || c4776k.m13783a() < 1) {
            return null;
        }
        try {
            random = new Random();
            stringBuffer = new StringBuffer(512);
            sb2 = new StringBuilder();
            arrayList = new ArrayList();
            wifiInfoM13553f = c4720b.m13553f();
            strM13544a = c4720b.m13544a(wifiInfoM13553f, (String) null);
        } catch (Error | Exception e11) {
            e = e11;
            str = null;
        }
        if (wifiInfoM13553f != null && strM13544a != null) {
            strReplace = strM13544a.replace(Constants.COLON_SEPARATOR, "");
            rssi = wifiInfoM13553f.getRssi();
            strM13540h = m13530a().m13540h();
            if (rssi < 0) {
                rssi = -rssi;
            }
            if (InterfaceC4759a.f11468c) {
                if (InterfaceC4759a.f11469d) {
                    str = null;
                    try {
                        try {
                            C4770g.m13755h().mo13688a("wifi connected mac = " + strReplace);
                            C4770g.m13755h().mo13688a("wifi connected mac rssi= " + rssi);
                        } catch (Error e12) {
                            e = e12;
                        }
                    } catch (Exception e13) {
                        e = e13;
                    }
                } else {
                    str = null;
                }
            }
            if (InterfaceC4759a.f11468c) {
                return str;
            }
            e.printStackTrace();
            return str;
        }
        str = null;
        strReplace = null;
        strM13540h = null;
        rssi = -1;
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z15 = jElapsedRealtimeNanos > 0;
        if (z15) {
            z15 = z15 && z11;
        }
        int size = c4776k.f11639a.size();
        if (size > i11) {
            size = i11;
            boolean z16 = i11 < i12;
            boolean z17 = z15;
            int i15 = rssi;
            String str3 = strM13540h;
            ?? r29 = str;
            long j12 = 0;
            int i16 = 0;
            boolean z18 = false;
            int i17 = 0;
            int i18 = 0;
            boolean z19 = true;
            int i19 = 0;
            while (true) {
                i13 = i18;
                if (i17 >= size) {
                    break;
                }
                int i21 = i16 + 1;
                if (c4776k.f11639a.get(i17) == null || c4776k.f11639a.get(i17).level == 0) {
                    i14 = size;
                    stringBuffer2 = r29;
                } else {
                    if (z17) {
                        try {
                            z12 = z18;
                            try {
                                j11 = (jElapsedRealtimeNanos - c4776k.f11639a.get(i17).timestamp) / 1000000;
                            } catch (Exception e14) {
                                e = e14;
                                if (InterfaceC4759a.f11468c) {
                                    e.printStackTrace();
                                }
                                j11 = 0;
                                z13 = InterfaceC4759a.f11468c;
                                if (z13) {
                                    random2 = random;
                                    i14 = size;
                                    arrayList.add(Long.valueOf(j11));
                                    if (j11 > j12) {
                                    }
                                    stringBuffer2 = r29;
                                    if (Build.VERSION.SDK_INT >= 23) {
                                    }
                                    if (z19) {
                                    }
                                    str2 = c4776k.f11639a.get(i17).BSSID;
                                    if (str2 != null) {
                                    }
                                }
                                i17++;
                                i16 = i21;
                                size = i14;
                                r29 = stringBuffer2;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            z12 = z18;
                        }
                        try {
                            z13 = InterfaceC4759a.f11468c;
                            if (z13 || !InterfaceC4759a.f11469d) {
                                random2 = random;
                                i14 = size;
                            } else {
                                i14 = size;
                                random2 = random;
                                C4770g.m13755h().mo13688a("wifi noUpdateTime = " + j11);
                            }
                            arrayList.add(Long.valueOf(j11));
                            if (j11 > j12) {
                                if (z13) {
                                    C4770g.m13755h().mo13688a("wifi maxScanTime = " + j11);
                                }
                                j12 = j11;
                            }
                        } catch (Error e16) {
                            e = e16;
                            if (InterfaceC4759a.f11468c) {
                            }
                        } catch (Exception e17) {
                            e = e17;
                            if (InterfaceC4759a.f11468c) {
                            }
                        }
                    } else {
                        z12 = z18;
                        random2 = random;
                        i14 = size;
                    }
                    stringBuffer2 = r29;
                    if (Build.VERSION.SDK_INT >= 23) {
                        try {
                            stringBuffer2 = r29;
                            if (c4776k.f11639a.get(i17).is80211mcResponder()) {
                                StringBuffer stringBuffer3 = r29 == 0 ? new StringBuffer() : r29;
                                try {
                                    stringBuffer3.append(i17);
                                    stringBuffer3.append("|");
                                    stringBuffer2 = stringBuffer3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r29 = stringBuffer3;
                                    th.printStackTrace();
                                    stringBuffer2 = r29;
                                    if (z19) {
                                    }
                                    str2 = c4776k.f11639a.get(i17).BSSID;
                                    if (str2 != null) {
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    if (z19) {
                        stringBuffer.append("&wf=");
                        z19 = false;
                    } else {
                        stringBuffer.append("|");
                        sb2.append("|");
                    }
                    str2 = c4776k.f11639a.get(i17).BSSID;
                    if (str2 != null) {
                        String strReplace2 = str2.replace(Constants.COLON_SEPARATOR, "");
                        stringBuffer.append(strReplace2);
                        sb2.append(strReplace2);
                        int i22 = c4776k.f11639a.get(i17).level;
                        if (i22 < 0) {
                            i22 = -i22;
                        }
                        String str4 = String.format(Locale.CHINA, ";%d;", Integer.valueOf(i22));
                        stringBuffer.append(str4);
                        sb2.append(str4);
                        i19++;
                        if (strReplace == null || !strReplace.equals(strReplace2)) {
                            c4720b = this;
                            i18 = i13;
                            z14 = false;
                        } else {
                            c4720b = this;
                            c4776k.f11643e = c4720b.m13534a(c4776k.f11639a.get(i17).capabilities);
                            i18 = i19;
                            z14 = true;
                        }
                        if (z14) {
                            z18 = z12;
                            random = random2;
                            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                                C4770g.m13755h().mo13688a("wifi str add connected ssid = " + c4776k.f11639a.get(i17).SSID);
                            }
                            stringBuffer.append(c4720b.m13537b(c4776k.f11639a.get(i17).SSID));
                            sb2.append(c4720b.m13537b(c4776k.f11639a.get(i17).SSID));
                        } else {
                            ?? r32 = 2;
                            if (z12) {
                                z18 = z12;
                                random = random2;
                                if (z18) {
                                    try {
                                        if (random.nextInt(20) != 1 || c4776k.f11639a.get(i17).SSID == null || c4776k.f11639a.get(i17).SSID.length() >= 30) {
                                            r32 = z18;
                                        } else {
                                            stringBuffer.append(c4720b.m13537b(c4776k.f11639a.get(i17).SSID));
                                            sb2.append(c4720b.m13537b(c4776k.f11639a.get(i17).SSID));
                                        }
                                        z18 = r32;
                                    } catch (Exception e18) {
                                        e = e18;
                                        if (!InterfaceC4759a.f11468c) {
                                            e.printStackTrace();
                                        }
                                        i17++;
                                        i16 = i21;
                                        size = i14;
                                        r29 = stringBuffer2;
                                    }
                                }
                            } else {
                                random = random2;
                                try {
                                    if (random.nextInt(10) != 2 || c4776k.f11639a.get(i17).SSID == null || c4776k.f11639a.get(i17).SSID.length() >= 30) {
                                        z18 = z12;
                                        r32 = z18;
                                        z18 = r32;
                                    } else {
                                        stringBuffer.append(c4720b.m13537b(c4776k.f11639a.get(i17).SSID));
                                        sb2.append(c4720b.m13537b(c4776k.f11639a.get(i17).SSID));
                                        r32 = 1;
                                        z18 = r32;
                                    }
                                } catch (Exception e19) {
                                    e = e19;
                                    z18 = z12;
                                    if (!InterfaceC4759a.f11468c) {
                                    }
                                    i17++;
                                    i16 = i21;
                                    size = i14;
                                    r29 = stringBuffer2;
                                }
                            }
                        }
                        i17++;
                        i16 = i21;
                        size = i14;
                        r29 = stringBuffer2;
                    } else {
                        c4720b = this;
                        z18 = z12;
                        random = random2;
                        stringBuffer2 = stringBuffer2;
                    }
                }
                i18 = i13;
                i17++;
                i16 = i21;
                size = i14;
                r29 = stringBuffer2;
            }
            int i23 = size;
            c4720b.f11464q = sb2.toString();
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("last wifi str = " + c4720b.f11464q);
            }
            if (z16) {
                boolean z21 = true;
                for (int i24 = i23; i24 < c4776k.f11639a.size(); i24++) {
                    i16++;
                    if (c4776k.f11639a.get(i24) != null && c4776k.f11639a.get(i24).level != 0) {
                        if (z21) {
                            stringBuffer.append("&wf2=");
                            z21 = false;
                        } else {
                            stringBuffer.append("|");
                        }
                        String str5 = c4776k.f11639a.get(i24).BSSID;
                        if (str5 != null) {
                            stringBuffer.append(str5.replace(Constants.COLON_SEPARATOR, ""));
                            int i25 = c4776k.f11639a.get(i24).level;
                            if (i25 < 0) {
                                i25 = -i25;
                            }
                            stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i25)));
                        }
                        if (i16 >= i12) {
                            break;
                        }
                    }
                }
            }
            if (z19) {
                return str;
            }
            stringBuffer.append("&wf_n=" + i13);
            if (r29 != 0) {
                stringBuffer.append("&wf_mc=");
                stringBuffer.append(r29.toString());
            }
            if (strReplace != null && i15 != -1) {
                stringBuffer.append("&wf_rs=" + i15);
            }
            if (j12 > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > 0) {
                StringBuffer stringBuffer4 = new StringBuffer(128);
                stringBuffer4.append("&wf_ut=");
                Long l11 = (Long) arrayList.get(0);
                boolean z22 = true;
                for (Long l12 : arrayList) {
                    if (z22) {
                        stringBuffer4.append(l12.longValue());
                        z22 = false;
                    } else {
                        long jLongValue = l12.longValue() - l11.longValue();
                        if (jLongValue != 0) {
                            stringBuffer4.append("");
                            stringBuffer4.append(jLongValue);
                        }
                    }
                    stringBuffer4.append("|");
                }
                if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                    C4770g.m13755h().mo13688a("wifi scantime list str = " + stringBuffer4.toString());
                }
                stringBuffer.append(stringBuffer4.toString());
            }
            stringBuffer.append("&wf_st=");
            stringBuffer.append(c4776k.f11640b);
            stringBuffer.append("&wf_et=");
            stringBuffer.append(c4776k.f11641c);
            stringBuffer.append("&wf_vt=");
            stringBuffer.append(c4720b.f11450a);
            if (i13 > 0) {
                c4776k.f11642d = true;
                stringBuffer.append("&wf_en=");
                stringBuffer.append(c4776k.f11643e ? 1 : 0);
            }
            if (str3 != null) {
                stringBuffer.append("&wf_gw=");
                stringBuffer.append(str3);
            }
            return stringBuffer.toString();
        }
        if (InterfaceC4759a.f11468c) {
        }
    }

    /* renamed from: b */
    public void m13549b() {
        if (this.f11451b) {
            try {
                this.f11455h.unregisterReceiver(this.f11453f);
                this.f11450a = 0L;
            } catch (Exception e11) {
                if (InterfaceC4759a.f11468c) {
                    e11.printStackTrace();
                }
            }
            this.f11453f = null;
            this.f11452e = null;
            this.f11451b = false;
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("wifimanager stop ...");
            }
        }
    }

    /* renamed from: a */
    public synchronized String m13544a(WifiInfo wifiInfo, String str) {
        if (wifiInfo == null && str == null) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f11459l > 1000) {
                if (wifiInfo != null) {
                    this.f11460m = wifiInfo.getBSSID();
                } else {
                    this.f11460m = str;
                }
                this.f11459l = jCurrentTimeMillis;
            }
            return this.f11460m;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public String m13545a(C4776k c4776k, int i11, String str, boolean z11, int i12) {
        long jElapsedRealtimeNanos;
        int i13;
        boolean z12;
        int i14;
        long j11;
        boolean z13;
        long j12;
        boolean z14;
        String str2 = str;
        if (c4776k.m13783a() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z15 = jElapsedRealtimeNanos > 0;
        StringBuffer stringBuffer = new StringBuffer(512);
        int size = c4776k.f11639a.size();
        long j13 = 0;
        int i15 = 0;
        int i16 = 0;
        boolean z16 = true;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i16 >= size) {
                i13 = i17;
                break;
            }
            int i19 = i15;
            if (c4776k.f11639a.get(i16) == null || c4776k.f11639a.get(i16).level == 0) {
                i14 = i16;
                j11 = jElapsedRealtimeNanos;
                z13 = z15;
            } else {
                i19++;
                if (z16) {
                    stringBuffer.append("&wf=");
                    z16 = false;
                } else {
                    stringBuffer.append("|");
                }
                String strReplace = c4776k.f11639a.get(i16).BSSID.replace(Constants.COLON_SEPARATOR, "");
                stringBuffer.append(strReplace);
                if (str2 != null && strReplace.equals(str2)) {
                    i18 = i19;
                }
                int i21 = c4776k.f11639a.get(i16).level;
                if (i21 < 0) {
                    i21 = -i21;
                }
                j11 = jElapsedRealtimeNanos;
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i21)));
                i13 = i17 + 1;
                if (z15) {
                    try {
                        j12 = (j11 - c4776k.f11639a.get(i16).timestamp) / 1000000;
                    } catch (Throwable th2) {
                        if (InterfaceC4759a.f11468c) {
                            th2.printStackTrace();
                        }
                        j12 = 0;
                    }
                    boolean z17 = InterfaceC4759a.f11468c;
                    if (z17 && InterfaceC4759a.f11469d) {
                        z14 = z17;
                        C4766e c4766eM13755h = C4770g.m13755h();
                        i14 = i16;
                        StringBuilder sb2 = new StringBuilder();
                        z13 = z15;
                        sb2.append("wifi noUpdateTime = ");
                        sb2.append(j12);
                        c4766eM13755h.mo13688a(sb2.toString());
                    } else {
                        z14 = z17;
                        i14 = i16;
                        z13 = z15;
                    }
                    arrayList.add(Long.valueOf(j12));
                    if (j12 > j13) {
                        if (z14 && InterfaceC4759a.f11469d) {
                            C4770g.m13755h().mo13688a("wifi maxScanTime = " + j12);
                        }
                        j13 = j12;
                    }
                } else {
                    i14 = i16;
                    z13 = z15;
                }
                if (i13 > i11) {
                    break;
                }
                i17 = i13;
            }
            i15 = i19;
            i16 = i14 + 1;
            str2 = str;
            jElapsedRealtimeNanos = j11;
            z15 = z13;
        }
        int i22 = i18;
        if (z11) {
            return stringBuffer.toString();
        }
        if (i22 > 0) {
            stringBuffer.append("&wf_n=");
            stringBuffer.append(i22);
        }
        if (i13 <= i11 || i12 <= i11 + 1) {
            z12 = true;
        } else {
            for (int i23 = i13; i23 < size; i23++) {
                if (i23 == i13) {
                    stringBuffer.append("&wf2=");
                } else {
                    stringBuffer.append("|");
                }
                stringBuffer.append(c4776k.f11639a.get(i23).BSSID.replace(Constants.COLON_SEPARATOR, ""));
                int i24 = c4776k.f11639a.get(i23).level;
                if (i24 < 0) {
                    i24 = -i24;
                }
                z12 = true;
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i24)));
                if (i23 >= i12) {
                    break;
                }
            }
            z12 = true;
        }
        if (z16) {
            return null;
        }
        if (j13 > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > 0) {
            StringBuffer stringBuffer2 = new StringBuffer(128);
            stringBuffer2.append("&wf_ut=");
            Long l11 = (Long) arrayList.get(0);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                if (z12) {
                    stringBuffer2.append(jLongValue);
                    z12 = false;
                } else {
                    long jLongValue2 = jLongValue - l11.longValue();
                    if (jLongValue2 != 0) {
                        stringBuffer2.append("" + jLongValue2);
                    }
                }
                stringBuffer2.append("|");
            }
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("wifi scantime list str = " + stringBuffer2.toString());
            }
            stringBuffer.append(stringBuffer2.toString());
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m13546a(int i11) {
        this.f11456i = i11;
    }

    /* renamed from: a */
    public void m13547a(Context context, List<String> list) {
        if (this.f11451b) {
            return;
        }
        this.f11455h = context;
        this.f11452e = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.f11453f = new b();
        if (this.f11463p == null) {
            this.f11463p = new Handler(Looper.getMainLooper());
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        if (!list.contains("android.net.wifi.SCAN_RESULTS")) {
            list.add("android.net.wifi.SCAN_RESULTS");
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f11455h.registerReceiver(this.f11453f, new IntentFilter(it.next()));
            }
        } catch (Exception e11) {
            if (InterfaceC4759a.f11468c) {
                e11.printStackTrace();
            }
        }
        this.f11451b = true;
        if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
            C4770g.m13755h().mo13688a("wifimanager start ...");
        }
    }

    /* renamed from: a */
    public boolean m13548a(C4776k c4776k, C4776k c4776k2) {
        List<ScanResult> list = c4776k.f11639a;
        if (list == null || c4776k2 == null || c4776k2.f11639a == null) {
            return false;
        }
        int iMin = Math.min(list.size(), c4776k2.f11639a.size());
        for (int i11 = 0; i11 < iMin; i11++) {
            try {
                if (c4776k.f11639a.get(i11) != null) {
                    String str = c4776k.f11639a.get(i11).BSSID;
                    String str2 = c4776k2.f11639a.get(i11).BSSID;
                    if (!TextUtils.isEmpty(str) && !str.equals(str2)) {
                        return false;
                    }
                }
            } catch (Exception e11) {
                if (InterfaceC4759a.f11468c) {
                    e11.printStackTrace();
                }
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m13533a(C4776k c4776k, C4776k c4776k2, float f11) {
        if (c4776k != null && c4776k2 != null) {
            List<ScanResult> list = c4776k.f11639a;
            List<ScanResult> list2 = c4776k2.f11639a;
            if (list == list2) {
                return true;
            }
            if (list != null && list2 != null) {
                int size = list.size();
                int size2 = list2.size();
                if (size == 0 && size2 == 0) {
                    return true;
                }
                if (size != 0 && size2 != 0) {
                    int i11 = 0;
                    for (int i12 = 0; i12 < size; i12++) {
                        String str = list.get(i12) != null ? list.get(i12).BSSID : null;
                        if (str != null) {
                            int i13 = 0;
                            while (true) {
                                if (i13 >= size2) {
                                    break;
                                }
                                String str2 = list2.get(i13) != null ? list2.get(i13).BSSID : null;
                                if (str2 != null && str.equals(str2)) {
                                    i11++;
                                    break;
                                }
                                i13++;
                            }
                        }
                    }
                    if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                        C4770g.m13755h().mo13688a("wifi same!" + (i11 / size));
                    }
                    if (i11 >= size * f11) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m13534a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("wpa|wep", 2).matcher(str).find();
    }
}
