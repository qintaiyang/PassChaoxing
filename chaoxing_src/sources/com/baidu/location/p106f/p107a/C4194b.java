package com.baidu.location.p106f.p107a;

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
import com.baidu.location.p106f.C4240e;
import com.baidu.location.p106f.C4244g;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p106f.p108b.InterfaceC4233a;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Pattern;
import p284n2.C6273f;

/* renamed from: com.baidu.location.f.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4194b implements InterfaceC4233a {

    /* renamed from: h */
    private Context f9728h;

    /* renamed from: b */
    private boolean f9724b = false;

    /* renamed from: e */
    private WifiManager f9725e = null;

    /* renamed from: f */
    private b f9726f = null;

    /* renamed from: g */
    private C4250k f9727g = null;

    /* renamed from: i */
    private int f9729i = 2000;

    /* renamed from: a */
    public long f9723a = 0;

    /* renamed from: j */
    private long f9730j = 0;

    /* renamed from: k */
    private long f9731k = 0;

    /* renamed from: l */
    private long f9732l = 0;

    /* renamed from: m */
    private String f9733m = null;

    /* renamed from: n */
    private final Object f9734n = new Object();

    /* renamed from: o */
    private final Object f9735o = new Object();

    /* renamed from: p */
    private Handler f9736p = null;

    /* renamed from: q */
    private String f9737q = null;

    /* renamed from: com.baidu.location.f.a.b$a */
    public static class a {

        /* renamed from: a */
        private static C4194b f9738a = new C4194b();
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
            if ((!InterfaceC4233a.f9742d || C4244g.m10474h().mo10408a(intent)) && intent.getAction().equals("android.net.wifi.SCAN_RESULTS")) {
                C4194b.this.f9723a = System.currentTimeMillis() / 1000;
                C4194b.this.f9736p.post(new Runnable() { // from class: com.baidu.location.f.a.b.b.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4194b.this.m10260i();
                        synchronized (C4194b.this.f9734n) {
                            try {
                                C4194b.this.f9734n.notifyAll();
                                if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                                    C4244g.m10474h().mo10407a("WifiScan finished, in callback.");
                                }
                            } catch (Throwable th) {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th;
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public static C4194b m10249a() {
        return a.f9738a;
    }

    /* renamed from: c */
    public long m10269c() {
        return this.f9730j;
    }

    /* renamed from: b */
    private String m10255b(long j9) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.valueOf((int) (j9 & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j9 >> 8) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j9 >> 16) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j9 >> 24) & 255)));
        return stringBuffer.toString();
    }

    /* renamed from: g */
    private void m10258g() {
        int i9;
        try {
            if (this.f9725e.isWifiEnabled() || this.f9725e.isScanAlwaysAvailable()) {
                this.f9725e.startScan();
                if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                    C4244g.m10474h().mo10407a("wifimanager start scan ...");
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f9730j = System.currentTimeMillis();
        synchronized (this.f9734n) {
            try {
                i9 = this.f9729i;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (i9 != 0) {
                this.f9734n.wait(i9);
            }
        }
    }

    /* renamed from: h */
    private String m10259h() {
        DhcpInfo dhcpInfo;
        WifiManager wifiManager = this.f9725e;
        if (wifiManager == null || (dhcpInfo = wifiManager.getDhcpInfo()) == null) {
            return null;
        }
        return m10255b(dhcpInfo.gateway);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m10260i() {
        WifiManager wifiManager = this.f9725e;
        if (wifiManager == null) {
            return;
        }
        try {
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (scanResults != null && scanResults.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    long j9 = 0;
                    for (int i9 = 0; i9 < scanResults.size(); i9++) {
                        if (i9 == 0) {
                            try {
                                j9 = (jCurrentTimeMillis - scanResults.get(0).timestamp) / 1000000;
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                j9 = 0;
                            }
                            sb.append(scanResults.get(0).BSSID + C6273f.f19308b + Math.abs(scanResults.get(0).level) + C6273f.f19308b + scanResults.get(0).SSID.trim() + C6273f.f19308b + scanResults.get(0).frequency + C6273f.f19308b + j9 + "|");
                        }
                        sb.append(scanResults.get(i9).BSSID + C6273f.f19308b + Math.abs(scanResults.get(i9).level) + C6273f.f19308b + scanResults.get(i9).SSID.trim() + C6273f.f19308b + scanResults.get(i9).frequency + C6273f.f19308b + (((jCurrentTimeMillis - scanResults.get(i9).timestamp) / 1000000) - j9) + "|");
                    }
                    sb.append("\t");
                    sb.append(simpleDateFormat.format(new Date(jCurrentTimeMillis)));
                    sb.append("\t");
                    sb.append(jCurrentTimeMillis);
                    sb.append("\tnull\n");
                    C4244g.m10474h().mo10407a(sb.toString());
                }
            }
            if (scanResults != null) {
                C4250k c4250k = new C4250k(scanResults, System.currentTimeMillis());
                synchronized (this.f9735o) {
                    try {
                        C4250k c4250k2 = this.f9727g;
                        if (c4250k2 == null || !m10267a(c4250k, c4250k2)) {
                            this.f9727g = c4250k;
                        }
                    } finally {
                    }
                }
            }
        } catch (Exception e11) {
            if (InterfaceC4233a.f9741c) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public C4250k m10261a(long j9) {
        C4240e c4240eM10474h;
        String str;
        if (this.f9725e != null && j9 < 2147483647L) {
            boolean z9 = InterfaceC4233a.f9741c;
            if (z9 && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("Wi-Fi diffTime = " + j9 + "mLastDiffTime = " + this.f9731k);
            }
            if (j9 == this.f9731k) {
                if (z9 && InterfaceC4233a.f9742d) {
                    C4244g.m10474h().mo10407a("System.currentTimeMillis() = " + System.currentTimeMillis() + "wifi diffTime = " + j9 + ", mScanTime = " + this.f9730j);
                }
                if (System.currentTimeMillis() - this.f9730j > j9) {
                    if (z9 && InterfaceC4233a.f9742d) {
                        c4240eM10474h = C4244g.m10474h();
                        str = "time is over";
                        c4240eM10474h.mo10407a(str);
                    }
                    m10258g();
                }
            } else {
                if (z9 && InterfaceC4233a.f9742d) {
                    c4240eM10474h = C4244g.m10474h();
                    str = "diffTime is changed";
                    c4240eM10474h.mo10407a(str);
                }
                m10258g();
            }
        }
        this.f9731k = j9;
        return this.f9727g;
    }

    /* renamed from: d */
    public C4250k m10270d() {
        C4250k c4250kM10250a;
        synchronized (this.f9735o) {
            c4250kM10250a = m10250a(this.f9727g);
        }
        if (c4250kM10250a == null || !c4250kM10250a.m10505b()) {
            try {
                WifiManager wifiManager = this.f9725e;
                return wifiManager != null ? new C4250k(wifiManager.getScanResults(), this.f9730j) : new C4250k(null, 0L);
            } catch (Exception e10) {
                if (InterfaceC4233a.f9741c) {
                    e10.printStackTrace();
                }
            }
        }
        return c4250kM10250a;
    }

    /* renamed from: e */
    public String m10271e() {
        StringBuffer stringBuffer = new StringBuffer();
        WifiInfo wifiInfoM10272f = m10249a().m10272f();
        String strM10263a = m10263a(wifiInfoM10272f, (String) null);
        if (wifiInfoM10272f != null && strM10263a != null) {
            String strReplace = strM10263a.replace(":", "");
            int rssi = wifiInfoM10272f.getRssi();
            String strM10259h = m10249a().m10259h();
            if (rssi < 0) {
                rssi = -rssi;
            }
            if (strReplace != null && rssi < 100 && !"020000000000".equals(strReplace)) {
                stringBuffer.append("&wf=");
                stringBuffer.append(strReplace);
                stringBuffer.append(C6273f.f19308b);
                stringBuffer.append("" + rssi + C6273f.f19308b);
                String ssid = wifiInfoM10272f.getSSID();
                if (ssid != null && (ssid.contains("&") || ssid.contains(C6273f.f19308b))) {
                    ssid = ssid.replace("&", "_");
                }
                stringBuffer.append(ssid);
                stringBuffer.append("&wf_n=1");
                if (strM10259h != null) {
                    stringBuffer.append("&wf_gw=");
                    stringBuffer.append(strM10259h);
                }
                return stringBuffer.toString();
            }
        }
        return null;
    }

    /* renamed from: f */
    public WifiInfo m10272f() {
        try {
            WifiManager wifiManager = this.f9725e;
            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
            String strM10263a = m10263a(connectionInfo, (String) null);
            if (connectionInfo != null && strM10263a != null && connectionInfo.getRssi() > -100) {
                String strReplace = strM10263a.replace(":", "");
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
    private C4250k m10250a(C4250k c4250k) {
        if (c4250k != null) {
            return new C4250k(c4250k.f9912a, c4250k.f9913b);
        }
        return null;
    }

    /* renamed from: b */
    private String m10256b(String str) {
        return str != null ? (str.contains("&") || str.contains(C6273f.f19308b)) ? str.replace("&", "_").replace(C6273f.f19308b, "_") : str : str;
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
    public String m10262a(int i9, boolean z9, C4250k c4250k, int i10) {
        String str;
        Random random;
        StringBuffer stringBuffer;
        StringBuilder sb;
        ArrayList<Long> arrayList;
        WifiInfo wifiInfoM10272f;
        String strM10263a;
        String strReplace;
        String strM10259h;
        int rssi;
        long jElapsedRealtimeNanos;
        int i11;
        int i12;
        StringBuffer stringBuffer2;
        boolean z10;
        long j9;
        boolean z11;
        Random random2;
        String str2;
        boolean z12;
        C4194b c4194b = this;
        if (c4250k == null || c4250k.m10502a() < 1) {
            return null;
        }
        try {
            random = new Random();
            stringBuffer = new StringBuffer(512);
            sb = new StringBuilder();
            arrayList = new ArrayList();
            wifiInfoM10272f = c4194b.m10272f();
            strM10263a = c4194b.m10263a(wifiInfoM10272f, (String) null);
        } catch (Error | Exception e10) {
            e = e10;
            str = null;
        }
        if (wifiInfoM10272f != null && strM10263a != null) {
            strReplace = strM10263a.replace(":", "");
            rssi = wifiInfoM10272f.getRssi();
            strM10259h = m10249a().m10259h();
            if (rssi < 0) {
                rssi = -rssi;
            }
            if (InterfaceC4233a.f9741c) {
                if (InterfaceC4233a.f9742d) {
                    str = null;
                    try {
                        try {
                            C4244g.m10474h().mo10407a("wifi connected mac = " + strReplace);
                            C4244g.m10474h().mo10407a("wifi connected mac rssi= " + rssi);
                        } catch (Error e11) {
                            e = e11;
                        }
                    } catch (Exception e12) {
                        e = e12;
                    }
                } else {
                    str = null;
                }
            }
            if (InterfaceC4233a.f9741c) {
                return str;
            }
            e.printStackTrace();
            return str;
        }
        str = null;
        strReplace = null;
        strM10259h = null;
        rssi = -1;
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z13 = jElapsedRealtimeNanos > 0;
        if (z13) {
            z13 = z13 && z9;
        }
        int size = c4250k.f9912a.size();
        if (size > i9) {
            size = i9;
            boolean z14 = i9 < i10;
            boolean z15 = z13;
            int i13 = rssi;
            String str3 = strM10259h;
            ?? r29 = str;
            long j10 = 0;
            int i14 = 0;
            boolean z16 = false;
            int i15 = 0;
            int i16 = 0;
            boolean z17 = true;
            int i17 = 0;
            while (true) {
                i11 = i16;
                if (i15 >= size) {
                    break;
                }
                int i18 = i14 + 1;
                if (c4250k.f9912a.get(i15) == null || c4250k.f9912a.get(i15).level == 0) {
                    i12 = size;
                    stringBuffer2 = r29;
                } else {
                    if (z15) {
                        try {
                            z10 = z16;
                            try {
                                j9 = (jElapsedRealtimeNanos - c4250k.f9912a.get(i15).timestamp) / 1000000;
                            } catch (Exception e13) {
                                e = e13;
                                if (InterfaceC4233a.f9741c) {
                                    e.printStackTrace();
                                }
                                j9 = 0;
                                z11 = InterfaceC4233a.f9741c;
                                if (z11) {
                                    random2 = random;
                                    i12 = size;
                                    arrayList.add(Long.valueOf(j9));
                                    if (j9 > j10) {
                                    }
                                    stringBuffer2 = r29;
                                    if (Build.VERSION.SDK_INT >= 23) {
                                    }
                                    if (z17) {
                                    }
                                    str2 = c4250k.f9912a.get(i15).BSSID;
                                    if (str2 != null) {
                                    }
                                }
                                i15++;
                                i14 = i18;
                                size = i12;
                                r29 = stringBuffer2;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            z10 = z16;
                        }
                        try {
                            z11 = InterfaceC4233a.f9741c;
                            if (z11 || !InterfaceC4233a.f9742d) {
                                random2 = random;
                                i12 = size;
                            } else {
                                i12 = size;
                                random2 = random;
                                C4244g.m10474h().mo10407a("wifi noUpdateTime = " + j9);
                            }
                            arrayList.add(Long.valueOf(j9));
                            if (j9 > j10) {
                                if (z11) {
                                    C4244g.m10474h().mo10407a("wifi maxScanTime = " + j9);
                                }
                                j10 = j9;
                            }
                        } catch (Error e15) {
                            e = e15;
                            if (InterfaceC4233a.f9741c) {
                            }
                        } catch (Exception e16) {
                            e = e16;
                            if (InterfaceC4233a.f9741c) {
                            }
                        }
                    } else {
                        z10 = z16;
                        random2 = random;
                        i12 = size;
                    }
                    stringBuffer2 = r29;
                    if (Build.VERSION.SDK_INT >= 23) {
                        try {
                            stringBuffer2 = r29;
                            if (c4250k.f9912a.get(i15).is80211mcResponder()) {
                                StringBuffer stringBuffer3 = r29 == 0 ? new StringBuffer() : r29;
                                try {
                                    stringBuffer3.append(i15);
                                    stringBuffer3.append("|");
                                    stringBuffer2 = stringBuffer3;
                                } catch (Throwable th) {
                                    th = th;
                                    r29 = stringBuffer3;
                                    th.printStackTrace();
                                    stringBuffer2 = r29;
                                    if (z17) {
                                    }
                                    str2 = c4250k.f9912a.get(i15).BSSID;
                                    if (str2 != null) {
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (z17) {
                        stringBuffer.append("&wf=");
                        z17 = false;
                    } else {
                        stringBuffer.append("|");
                        sb.append("|");
                    }
                    str2 = c4250k.f9912a.get(i15).BSSID;
                    if (str2 != null) {
                        String strReplace2 = str2.replace(":", "");
                        stringBuffer.append(strReplace2);
                        sb.append(strReplace2);
                        int i19 = c4250k.f9912a.get(i15).level;
                        if (i19 < 0) {
                            i19 = -i19;
                        }
                        String str4 = String.format(Locale.CHINA, ";%d;", Integer.valueOf(i19));
                        stringBuffer.append(str4);
                        sb.append(str4);
                        i17++;
                        if (strReplace == null || !strReplace.equals(strReplace2)) {
                            c4194b = this;
                            i16 = i11;
                            z12 = false;
                        } else {
                            c4194b = this;
                            c4250k.f9916e = c4194b.m10253a(c4250k.f9912a.get(i15).capabilities);
                            i16 = i17;
                            z12 = true;
                        }
                        if (z12) {
                            z16 = z10;
                            random = random2;
                            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                                C4244g.m10474h().mo10407a("wifi str add connected ssid = " + c4250k.f9912a.get(i15).SSID);
                            }
                            stringBuffer.append(c4194b.m10256b(c4250k.f9912a.get(i15).SSID));
                            sb.append(c4194b.m10256b(c4250k.f9912a.get(i15).SSID));
                        } else {
                            ?? r32 = 2;
                            if (z10) {
                                z16 = z10;
                                random = random2;
                                if (z16) {
                                    try {
                                        if (random.nextInt(20) != 1 || c4250k.f9912a.get(i15).SSID == null || c4250k.f9912a.get(i15).SSID.length() >= 30) {
                                            r32 = z16;
                                        } else {
                                            stringBuffer.append(c4194b.m10256b(c4250k.f9912a.get(i15).SSID));
                                            sb.append(c4194b.m10256b(c4250k.f9912a.get(i15).SSID));
                                        }
                                        z16 = r32;
                                    } catch (Exception e17) {
                                        e = e17;
                                        if (!InterfaceC4233a.f9741c) {
                                            e.printStackTrace();
                                        }
                                        i15++;
                                        i14 = i18;
                                        size = i12;
                                        r29 = stringBuffer2;
                                    }
                                }
                            } else {
                                random = random2;
                                try {
                                    if (random.nextInt(10) != 2 || c4250k.f9912a.get(i15).SSID == null || c4250k.f9912a.get(i15).SSID.length() >= 30) {
                                        z16 = z10;
                                        r32 = z16;
                                        z16 = r32;
                                    } else {
                                        stringBuffer.append(c4194b.m10256b(c4250k.f9912a.get(i15).SSID));
                                        sb.append(c4194b.m10256b(c4250k.f9912a.get(i15).SSID));
                                        r32 = 1;
                                        z16 = r32;
                                    }
                                } catch (Exception e18) {
                                    e = e18;
                                    z16 = z10;
                                    if (!InterfaceC4233a.f9741c) {
                                    }
                                    i15++;
                                    i14 = i18;
                                    size = i12;
                                    r29 = stringBuffer2;
                                }
                            }
                        }
                        i15++;
                        i14 = i18;
                        size = i12;
                        r29 = stringBuffer2;
                    } else {
                        c4194b = this;
                        z16 = z10;
                        random = random2;
                        stringBuffer2 = stringBuffer2;
                    }
                }
                i16 = i11;
                i15++;
                i14 = i18;
                size = i12;
                r29 = stringBuffer2;
            }
            int i20 = size;
            c4194b.f9737q = sb.toString();
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("last wifi str = " + c4194b.f9737q);
            }
            if (z14) {
                boolean z18 = true;
                for (int i21 = i20; i21 < c4250k.f9912a.size(); i21++) {
                    i14++;
                    if (c4250k.f9912a.get(i21) != null && c4250k.f9912a.get(i21).level != 0) {
                        if (z18) {
                            stringBuffer.append("&wf2=");
                            z18 = false;
                        } else {
                            stringBuffer.append("|");
                        }
                        String str5 = c4250k.f9912a.get(i21).BSSID;
                        if (str5 != null) {
                            stringBuffer.append(str5.replace(":", ""));
                            int i22 = c4250k.f9912a.get(i21).level;
                            if (i22 < 0) {
                                i22 = -i22;
                            }
                            stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i22)));
                        }
                        if (i14 >= i10) {
                            break;
                        }
                    }
                }
            }
            if (z17) {
                return str;
            }
            stringBuffer.append("&wf_n=" + i11);
            if (r29 != 0) {
                stringBuffer.append("&wf_mc=");
                stringBuffer.append(r29.toString());
            }
            if (strReplace != null && i13 != -1) {
                stringBuffer.append("&wf_rs=" + i13);
            }
            if (j10 > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > 0) {
                StringBuffer stringBuffer4 = new StringBuffer(128);
                stringBuffer4.append("&wf_ut=");
                Long l9 = (Long) arrayList.get(0);
                boolean z19 = true;
                for (Long l10 : arrayList) {
                    if (z19) {
                        stringBuffer4.append(l10.longValue());
                        z19 = false;
                    } else {
                        long jLongValue = l10.longValue() - l9.longValue();
                        if (jLongValue != 0) {
                            stringBuffer4.append("");
                            stringBuffer4.append(jLongValue);
                        }
                    }
                    stringBuffer4.append("|");
                }
                if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                    C4244g.m10474h().mo10407a("wifi scantime list str = " + stringBuffer4.toString());
                }
                stringBuffer.append(stringBuffer4.toString());
            }
            stringBuffer.append("&wf_st=");
            stringBuffer.append(c4250k.f9913b);
            stringBuffer.append("&wf_et=");
            stringBuffer.append(c4250k.f9914c);
            stringBuffer.append("&wf_vt=");
            stringBuffer.append(c4194b.f9723a);
            if (i11 > 0) {
                c4250k.f9915d = true;
                stringBuffer.append("&wf_en=");
                stringBuffer.append(c4250k.f9916e ? 1 : 0);
            }
            if (str3 != null) {
                stringBuffer.append("&wf_gw=");
                stringBuffer.append(str3);
            }
            return stringBuffer.toString();
        }
        if (InterfaceC4233a.f9741c) {
        }
    }

    /* renamed from: b */
    public void m10268b() {
        if (this.f9724b) {
            try {
                this.f9728h.unregisterReceiver(this.f9726f);
                this.f9723a = 0L;
            } catch (Exception e10) {
                if (InterfaceC4233a.f9741c) {
                    e10.printStackTrace();
                }
            }
            this.f9726f = null;
            this.f9725e = null;
            this.f9724b = false;
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("wifimanager stop ...");
            }
        }
    }

    /* renamed from: a */
    public synchronized String m10263a(WifiInfo wifiInfo, String str) {
        if (wifiInfo == null && str == null) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f9732l > 1000) {
                if (wifiInfo != null) {
                    this.f9733m = wifiInfo.getBSSID();
                } else {
                    this.f9733m = str;
                }
                this.f9732l = jCurrentTimeMillis;
            }
            return this.f9733m;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public String m10264a(C4250k c4250k, int i9, String str, boolean z9, int i10) {
        long jElapsedRealtimeNanos;
        int i11;
        boolean z10;
        int i12;
        long j9;
        boolean z11;
        long j10;
        boolean z12;
        String str2 = str;
        if (c4250k.m10502a() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z13 = jElapsedRealtimeNanos > 0;
        StringBuffer stringBuffer = new StringBuffer(512);
        int size = c4250k.f9912a.size();
        long j11 = 0;
        int i13 = 0;
        int i14 = 0;
        boolean z14 = true;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            if (i14 >= size) {
                i11 = i15;
                break;
            }
            int i17 = i13;
            if (c4250k.f9912a.get(i14) == null || c4250k.f9912a.get(i14).level == 0) {
                i12 = i14;
                j9 = jElapsedRealtimeNanos;
                z11 = z13;
            } else {
                i17++;
                if (z14) {
                    stringBuffer.append("&wf=");
                    z14 = false;
                } else {
                    stringBuffer.append("|");
                }
                String strReplace = c4250k.f9912a.get(i14).BSSID.replace(":", "");
                stringBuffer.append(strReplace);
                if (str2 != null && strReplace.equals(str2)) {
                    i16 = i17;
                }
                int i18 = c4250k.f9912a.get(i14).level;
                if (i18 < 0) {
                    i18 = -i18;
                }
                j9 = jElapsedRealtimeNanos;
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i18)));
                i11 = i15 + 1;
                if (z13) {
                    try {
                        j10 = (j9 - c4250k.f9912a.get(i14).timestamp) / 1000000;
                    } catch (Throwable th) {
                        if (InterfaceC4233a.f9741c) {
                            th.printStackTrace();
                        }
                        j10 = 0;
                    }
                    boolean z15 = InterfaceC4233a.f9741c;
                    if (z15 && InterfaceC4233a.f9742d) {
                        z12 = z15;
                        C4240e c4240eM10474h = C4244g.m10474h();
                        i12 = i14;
                        StringBuilder sb = new StringBuilder();
                        z11 = z13;
                        sb.append("wifi noUpdateTime = ");
                        sb.append(j10);
                        c4240eM10474h.mo10407a(sb.toString());
                    } else {
                        z12 = z15;
                        i12 = i14;
                        z11 = z13;
                    }
                    arrayList.add(Long.valueOf(j10));
                    if (j10 > j11) {
                        if (z12 && InterfaceC4233a.f9742d) {
                            C4244g.m10474h().mo10407a("wifi maxScanTime = " + j10);
                        }
                        j11 = j10;
                    }
                } else {
                    i12 = i14;
                    z11 = z13;
                }
                if (i11 > i9) {
                    break;
                }
                i15 = i11;
            }
            i13 = i17;
            i14 = i12 + 1;
            str2 = str;
            jElapsedRealtimeNanos = j9;
            z13 = z11;
        }
        int i19 = i16;
        if (z9) {
            return stringBuffer.toString();
        }
        if (i19 > 0) {
            stringBuffer.append("&wf_n=");
            stringBuffer.append(i19);
        }
        if (i11 <= i9 || i10 <= i9 + 1) {
            z10 = true;
        } else {
            for (int i20 = i11; i20 < size; i20++) {
                if (i20 == i11) {
                    stringBuffer.append("&wf2=");
                } else {
                    stringBuffer.append("|");
                }
                stringBuffer.append(c4250k.f9912a.get(i20).BSSID.replace(":", ""));
                int i21 = c4250k.f9912a.get(i20).level;
                if (i21 < 0) {
                    i21 = -i21;
                }
                z10 = true;
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i21)));
                if (i20 >= i10) {
                    break;
                }
            }
            z10 = true;
        }
        if (z14) {
            return null;
        }
        if (j11 > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > 0) {
            StringBuffer stringBuffer2 = new StringBuffer(128);
            stringBuffer2.append("&wf_ut=");
            Long l9 = (Long) arrayList.get(0);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                if (z10) {
                    stringBuffer2.append(jLongValue);
                    z10 = false;
                } else {
                    long jLongValue2 = jLongValue - l9.longValue();
                    if (jLongValue2 != 0) {
                        stringBuffer2.append("" + jLongValue2);
                    }
                }
                stringBuffer2.append("|");
            }
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("wifi scantime list str = " + stringBuffer2.toString());
            }
            stringBuffer.append(stringBuffer2.toString());
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m10265a(int i9) {
        this.f9729i = i9;
    }

    /* renamed from: a */
    public void m10266a(Context context, List<String> list) {
        if (this.f9724b) {
            return;
        }
        this.f9728h = context;
        this.f9725e = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.f9726f = new b();
        if (this.f9736p == null) {
            this.f9736p = new Handler(Looper.getMainLooper());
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
                this.f9728h.registerReceiver(this.f9726f, new IntentFilter(it.next()));
            }
        } catch (Exception e10) {
            if (InterfaceC4233a.f9741c) {
                e10.printStackTrace();
            }
        }
        this.f9724b = true;
        if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
            C4244g.m10474h().mo10407a("wifimanager start ...");
        }
    }

    /* renamed from: a */
    public boolean m10267a(C4250k c4250k, C4250k c4250k2) {
        List<ScanResult> list = c4250k.f9912a;
        if (list == null || c4250k2 == null || c4250k2.f9912a == null) {
            return false;
        }
        int iMin = Math.min(list.size(), c4250k2.f9912a.size());
        for (int i9 = 0; i9 < iMin; i9++) {
            try {
                if (c4250k.f9912a.get(i9) != null) {
                    String str = c4250k.f9912a.get(i9).BSSID;
                    String str2 = c4250k2.f9912a.get(i9).BSSID;
                    if (!TextUtils.isEmpty(str) && !str.equals(str2)) {
                        return false;
                    }
                }
            } catch (Exception e10) {
                if (InterfaceC4233a.f9741c) {
                    e10.printStackTrace();
                }
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m10252a(C4250k c4250k, C4250k c4250k2, float f10) {
        if (c4250k != null && c4250k2 != null) {
            List<ScanResult> list = c4250k.f9912a;
            List<ScanResult> list2 = c4250k2.f9912a;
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
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        String str = list.get(i10) != null ? list.get(i10).BSSID : null;
                        if (str != null) {
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size2) {
                                    break;
                                }
                                String str2 = list2.get(i11) != null ? list2.get(i11).BSSID : null;
                                if (str2 != null && str.equals(str2)) {
                                    i9++;
                                    break;
                                }
                                i11++;
                            }
                        }
                    }
                    if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                        C4244g.m10474h().mo10407a("wifi same!" + (i9 / size));
                    }
                    if (i9 >= size * f10) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m10253a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("wpa|wep", 2).matcher(str).find();
    }
}
