package com.baidu.location.p139f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.indoor.C4814h;
import com.baidu.location.p135b.C4673b;
import com.baidu.location.p135b.C4675c;
import com.baidu.location.p135b.C4690o;
import com.baidu.location.p135b.C4696u;
import com.baidu.location.p135b.C4701z;
import com.baidu.location.p136c.C4703b;
import com.baidu.location.p139f.C4770g;
import com.baidu.location.p139f.p140a.C4724d;
import com.baidu.location.p139f.p140a.C4731g0;
import com.baidu.location.p139f.p140a.C4737j0;
import com.baidu.location.p139f.p140a.C4738k;
import com.baidu.location.p139f.p140a.C4739k0;
import com.baidu.location.p139f.p140a.C4753w;
import com.baidu.location.p143h.C4806i;
import com.baidu.location.p148pb.CellCommonValue;
import com.baidu.location.p148pb.CellValue;
import com.baidu.location.p148pb.CellValueList;
import com.baidu.location.p148pb.LteCellValue;
import com.baidu.location.p148pb.NrCellValue;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import cx.C32309a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.baidu.location.f.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4768f {

    /* renamed from: e */
    private C4770g f11581e;

    /* renamed from: f */
    private b f11582f;

    /* renamed from: g */
    private TelephonyManager f11583g;

    /* renamed from: a */
    private final String f11577a = "NetLocDataManager";

    /* renamed from: b */
    private final int f11578b = 2000;

    /* renamed from: c */
    private final int f11579c = 100;

    /* renamed from: d */
    private final int f11580d = 30000;

    /* renamed from: h */
    private ConnectivityManager f11584h = null;

    /* renamed from: i */
    private WifiManager f11585i = null;

    /* renamed from: j */
    private Handler f11586j = null;

    /* renamed from: k */
    private String f11587k = null;

    /* renamed from: l */
    private boolean f11588l = false;

    /* renamed from: m */
    private long f11589m = 0;

    /* renamed from: n */
    private long f11590n = 0;

    /* renamed from: o */
    private long f11591o = 0;

    /* renamed from: p */
    private long f11592p = 0;

    /* renamed from: q */
    private boolean f11593q = false;

    /* renamed from: r */
    private long f11594r = 0;

    /* renamed from: com.baidu.location.f.f$a */
    public static class a {

        /* renamed from: a */
        private static final C4768f f11595a = new C4768f();
    }

    /* renamed from: com.baidu.location.f.f$b */
    public class b extends C4766e {

        /* renamed from: b */
        private long f11597b = 0;

        /* renamed from: c */
        private boolean f11598c = false;

        @Override // com.baidu.location.p139f.C4766e
        /* renamed from: a */
        public void mo13688a(String str) {
        }

        public b() {
        }

        @Override // com.baidu.location.p139f.C4766e
        /* renamed from: a */
        public boolean mo13689a(Intent intent) {
            String action = intent.getAction();
            if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                final boolean booleanExtra = intent.getBooleanExtra("resultsUpdated", true);
                C4768f.this.f11590n = System.currentTimeMillis() / 1000;
                if (C4768f.this.f11586j == null) {
                    return true;
                }
                C4768f.this.f11586j.post(new Runnable() { // from class: com.baidu.location.f.f.b.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (!C4768f.this.f11588l) {
                            C4768f.this.f11588l = booleanExtra;
                        }
                        C4690o.m13074c().m13102j();
                        if (C4814h.m14010a().m14070e()) {
                            C4814h.m14010a().f12081a.obtainMessage(41).sendToTarget();
                        }
                        if (System.currentTimeMillis() - C4696u.m13163b() <= 5000) {
                            C4701z.m13202a().m13206c();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            } else if (action.equals("android.net.wifi.STATE_CHANGE")) {
                if (!((NetworkInfo) intent.getParcelableExtra("networkInfo")).getState().equals(NetworkInfo.State.CONNECTED) || System.currentTimeMillis() - this.f11597b < 5000) {
                    return false;
                }
                this.f11597b = System.currentTimeMillis();
                if (!this.f11598c) {
                    this.f11598c = true;
                    return false;
                }
                if (C4768f.this.f11586j == null) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.baidu.location.p139f.C4766e
        /* renamed from: a */
        public boolean mo13690a(List<CellInfo> list) {
            C4703b.m13222a().m13232e();
            return true;
        }
    }

    /* renamed from: com.baidu.location.f.f$c */
    public static class c implements Comparator<ScanResult> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ScanResult scanResult, ScanResult scanResult2) {
            return scanResult2.level - scanResult.level;
        }
    }

    /* renamed from: com.baidu.location.f.f$d */
    public static class d implements Comparator<C4772h> {
        private d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C4772h c4772h, C4772h c4772h2) {
            return c4772h.f11617g - c4772h2.f11617g;
        }
    }

    /* renamed from: v */
    private synchronized String m13706v() {
        String str;
        str = this.f11587k;
        return (str == null || str.length() == 0) ? null : this.f11587k.replace("\n", "");
    }

    /* renamed from: a */
    public int m13708a(CellIdentityNr cellIdentityNr) {
        try {
            return C4806i.m13867a(cellIdentityNr, "getHwTac");
        } catch (Throwable unused) {
            return -1;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public long m13722b(C4776k c4776k) {
        long jElapsedRealtimeNanos;
        long j11;
        List<ScanResult> list = c4776k.f11639a;
        if (list == null || list.size() == 0) {
            return 0L;
        }
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z11 = jElapsedRealtimeNanos > 0;
        if (!z11) {
            return 0L;
        }
        int size = c4776k.f11639a.size();
        if (size > 16) {
            size = 16;
        }
        long j12 = 2147483647L;
        for (int i11 = 0; i11 < size; i11++) {
            if (c4776k.f11639a.get(i11) != null && c4776k.f11639a.get(i11).level != 0 && z11) {
                try {
                    j11 = (jElapsedRealtimeNanos - c4776k.f11639a.get(i11).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j11 = 0;
                }
                if (j11 < j12) {
                    j12 = j11;
                }
            }
        }
        if (!z11) {
            j12 = 0;
        }
        if (j12 < 0) {
            return 0L;
        }
        return j12;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public long m13727c(C4776k c4776k) {
        long jElapsedRealtimeNanos;
        long j11;
        List<ScanResult> list = c4776k.f11639a;
        if (list != null && list.size() != 0) {
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            } catch (Error | Exception unused) {
                jElapsedRealtimeNanos = 0;
            }
            boolean z11 = jElapsedRealtimeNanos > 0;
            if (z11) {
                int size = c4776k.f11639a.size();
                if (size > 16) {
                    size = 16;
                }
                long j12 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    if (c4776k.f11639a.get(i11) != null && c4776k.f11639a.get(i11).level != 0 && z11) {
                        try {
                            j11 = (jElapsedRealtimeNanos - c4776k.f11639a.get(i11).timestamp) / 1000000;
                        } catch (Error | Exception unused2) {
                            j11 = 0;
                        }
                        if (j11 > j12) {
                            j12 = j11;
                        }
                    }
                }
                return j12;
            }
        }
        return 0L;
    }

    /* renamed from: d */
    public long m13730d(C4776k c4776k) {
        long jElapsedRealtimeNanos;
        long j11;
        if (c4776k.m13783a() != 0) {
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            } catch (Error | Exception unused) {
                jElapsedRealtimeNanos = 0;
            }
            boolean z11 = jElapsedRealtimeNanos > 0;
            if (z11) {
                int size = c4776k.f11639a.size();
                if (size > 16) {
                    size = 16;
                }
                long j12 = 0;
                long j13 = 0;
                long j14 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    if (c4776k.f11639a.get(i11) != null && c4776k.f11639a.get(i11).level != 0 && z11) {
                        try {
                            j11 = (jElapsedRealtimeNanos - c4776k.f11639a.get(i11).timestamp) / 1000000;
                        } catch (Error | Exception unused2) {
                            j11 = 0;
                        }
                        j14 += j11;
                        j12++;
                        if (j11 > j13) {
                            j13 = j11;
                        }
                    }
                }
                return j12 > 1 ? (j14 - j13) / (j12 - 1) : j13;
            }
        }
        return 0L;
    }

    /* renamed from: f */
    public synchronized C4717a m13734f() {
        try {
            try {
                if (this.f11581e == null) {
                    return null;
                }
                m13699a(this.f11583g, C4806i.f11835aJ, C4806i.f11836aK, C4806i.f11837aL, C4806i.f11838aM);
                C4717a c4717aM13774d = this.f11581e.m13774d(30000);
                this.f11593q = m13700a(c4717aM13774d, 30000, C4675c.m12898a().f10755dI);
                return c4717aM13774d;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* renamed from: g */
    public int m13735g() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = this.f11584h;
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return 0;
            }
            return activeNetworkInfo.getSubtype();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: h */
    public String m13736h() {
        int simState = -1;
        try {
            TelephonyManager telephonyManager = this.f11583g;
            if (telephonyManager != null) {
                simState = telephonyManager.getSimState();
            }
        } catch (Exception unused) {
        }
        return "&sim=" + simState;
    }

    /* renamed from: m */
    public boolean m13741m() {
        try {
            ConnectivityManager connectivityManager = this.f11584h;
            if (connectivityManager != null) {
                return connectivityManager.getNetworkInfo(1).isConnected();
            }
            return false;
        } catch (Error | Exception unused) {
            return false;
        }
    }

    /* renamed from: n */
    public boolean m13742n() {
        return false;
    }

    /* renamed from: o */
    public List<WifiConfiguration> m13743o() {
        try {
            WifiManager wifiManager = this.f11585i;
            if (wifiManager != null) {
                return wifiManager.getConfiguredNetworks();
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: s */
    public boolean m13747s() {
        try {
            if (!this.f11585i.isWifiEnabled()) {
                if (!this.f11585i.isScanAlwaysAvailable()) {
                    return false;
                }
            }
            return true;
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    /* renamed from: c */
    private String m13705c(String str) {
        return str != null ? (str.contains("&") || str.contains(";")) ? str.replace("&", "_").replace(";", "_") : str : str;
    }

    /* renamed from: w */
    private int m13707w() {
        try {
            TelephonyManager telephonyManager = this.f11583g;
            if (telephonyManager != null) {
                return C4806i.m13867a(telephonyManager.getSignalStrength(), "getLteRssnr");
            }
            return Integer.MAX_VALUE;
        } catch (Exception unused) {
            return Integer.MAX_VALUE;
        }
    }

    /* renamed from: a */
    public int m13709a(C4776k c4776k) {
        int i11;
        for (int i12 = 0; i12 < c4776k.m13783a(); i12++) {
            if (c4776k.f11639a.get(i12) != null && (i11 = -c4776k.f11639a.get(i12).level) > 0) {
                return i11;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public String m13723b(int i11, C4776k c4776k) {
        if (i11 == 0) {
            return null;
        }
        int i12 = 1;
        if (c4776k.m13783a() < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(256);
        int size = c4776k.f11639a.size();
        int i13 = C4806i.f11812N;
        if (size > i13) {
            size = i13;
        }
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            if (c4776k.f11639a.get(i15) != null) {
                if ((i12 & i11) != 0 && c4776k.f11639a.get(i15).BSSID != null) {
                    stringBuffer.append(i14 == 0 ? "&ssid=" : "|");
                    stringBuffer.append(c4776k.f11639a.get(i15).BSSID.replace(Constants.COLON_SEPARATOR, ""));
                    stringBuffer.append(";");
                    stringBuffer.append(m13705c(c4776k.f11639a.get(i15).SSID));
                    i14++;
                }
                i12 <<= 1;
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: d */
    public String m13731d(C4717a c4717a) {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append(c4717a.f11394b + 23);
        stringBuffer.append("H");
        stringBuffer.append(c4717a.f11393a + 45);
        stringBuffer.append("K");
        stringBuffer.append(c4717a.f11396d + 54);
        stringBuffer.append("Q");
        stringBuffer.append(c4717a.f11395c + 203);
        return stringBuffer.toString();
    }

    /* renamed from: e */
    public boolean m13733e() {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            return c4770g.m13775d();
        }
        return false;
    }

    /* renamed from: i */
    public void m13737i() {
        this.f11594r = 0L;
    }

    /* renamed from: l */
    public long m13740l() {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            return c4770g.m13771c();
        }
        return 0L;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: p */
    public String m13744p() {
        WifiManager wifiManager = this.f11585i;
        if (wifiManager == null) {
            return "";
        }
        try {
            return !wifiManager.isWifiEnabled() ? this.f11585i.isScanAlwaysAvailable() ? "&wifio=1" : "" : "&wifio=1";
        } catch (Exception | NoSuchMethodError unused) {
            return "";
        }
    }

    /* renamed from: q */
    public String m13745q() {
        C4770g c4770g = this.f11581e;
        if (c4770g == null || C4806i.f11886f == 4) {
            return null;
        }
        return c4770g.m13777e();
    }

    /* renamed from: r */
    public WifiInfo m13746r() {
        C4770g c4770g;
        if (C4806i.f11886f == 4 || (c4770g = this.f11581e) == null) {
            return null;
        }
        return c4770g.m13778f();
    }

    /* renamed from: u */
    public C4776k m13749u() {
        C4770g c4770g = this.f11581e;
        return (c4770g == null || C4806i.f11886f == 4) ? new C4776k(null, 0L) : c4770g.m13779g();
    }

    /* renamed from: a */
    public int m13710a(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i11 = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    try {
                        i11 = Integer.parseInt(matcher.group(1));
                    } catch (Throwable unused) {
                    }
                }
            }
            return i11;
        }
    }

    /* renamed from: b */
    public String m13724b(C4717a c4717a) {
        if (this.f11581e == null) {
            return null;
        }
        return this.f11581e.m13772c(c4717a) + "&cl_list=" + m13706v();
    }

    /* renamed from: c */
    public HashSet<String> m13728c(C4717a c4717a) {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            return c4770g.m13767b(c4717a);
        }
        return null;
    }

    /* renamed from: d */
    public synchronized void m13732d() {
        m13729c();
        this.f11583g = null;
        this.f11585i = null;
        this.f11582f = null;
    }

    /* renamed from: j */
    public boolean m13738j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f11589m;
        if (jCurrentTimeMillis - j11 > 0 && jCurrentTimeMillis - j11 <= 5000) {
            return false;
        }
        this.f11589m = jCurrentTimeMillis;
        m13737i();
        return m13739k();
    }

    /* renamed from: k */
    public boolean m13739k() {
        long jM13771c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            jM13771c = c4770g.m13771c();
        } else {
            jM13771c = 0;
        }
        long j11 = jCurrentTimeMillis - jM13771c;
        if (j11 > 0) {
            long j12 = this.f11594r;
            if (j11 <= j12 + 5000 || jCurrentTimeMillis - (this.f11590n * 1000) <= j12 + 5000) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 28 && j11 < 25000) {
                return false;
            }
            if (m13741m() && !m13742n() && j11 <= this.f11594r + 10000) {
                return false;
            }
        }
        return m13719a(jM13771c);
    }

    /* renamed from: t */
    public String m13748t() {
        C4776k c4776kM13749u;
        if (C4675c.m12898a().f10770dl == 0 || (c4776kM13749u = m13749u()) == null || c4776kM13749u.m13783a() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ScanResult scanResult : c4776kM13749u.f11639a) {
            if (scanResult != null && scanResult.level != 0 && scanResult.BSSID != null) {
                arrayList.add(scanResult);
            }
        }
        Collections.sort(arrayList, new c());
        int iMin = Math.min(C4675c.m12898a().f10772dn, arrayList.size());
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < iMin; i11++) {
            sb2.append(((ScanResult) arrayList.get(i11)).BSSID.replace(Constants.COLON_SEPARATOR, "") + "," + m13703b(((ScanResult) arrayList.get(i11)).SSID));
            sb2.append(";");
        }
        return sb2.toString();
    }

    /* renamed from: b */
    private String m13703b(String str) {
        if (str != null && str.length() > C4675c.m12898a().f10771dm) {
            str = str.substring(0, C4675c.m12898a().f10771dm);
        }
        return str != null ? (str.contains("&") || str.contains(";")) ? str.replace("&", "_").replace(";", "_") : str : str;
    }

    /* renamed from: c */
    public void m13729c() {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            c4770g.m13768b();
        }
    }

    /* renamed from: b */
    public synchronized void m13725b() {
        if (this.f11581e == null) {
            this.f11581e = new C4770g();
        }
        try {
            b bVar = new b();
            this.f11582f = bVar;
            C4770g c4770g = this.f11581e;
            if (c4770g != null) {
                c4770g.m13763a(bVar);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public C4717a m13711a(C4717a c4717a, TelephonyManager telephonyManager) {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            return c4770g.m13756a(c4717a, telephonyManager);
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public boolean m13726b(long j11) {
        C4776k c4776kM13749u;
        try {
            if ((!this.f11585i.isWifiEnabled() && !this.f11585i.isScanAlwaysAvailable()) || m13741m() || (c4776kM13749u = m13749u()) == null) {
                return false;
            }
            return m13702a(c4776kM13749u, j11);
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static C4768f m13694a() {
        return a.f11595a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.telephony.TelephonyManager] */
    /* JADX WARN: Type inference failed for: r14v1, types: [com.baidu.location.f.h] */
    /* JADX WARN: Type inference failed for: r14v23, types: [com.baidu.location.f.h] */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.baidu.location.f.h] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* renamed from: a */
    private C4772h m13695a(CellInfo cellInfo, TelephonyManager telephonyManager) {
        long jElapsedRealtimeNanos;
        long jCurrentTimeMillis;
        int i11 = Build.VERSION.SDK_INT;
        CellIdentityNr cellIdentityNrM13558a = null;
        try {
            if (!(cellInfo instanceof CellInfoGsm)) {
                C4772h c4772h = cellInfo instanceof CellInfoCdma;
                try {
                    if (c4772h != 0) {
                        C4772h c4772h2 = new C4772h();
                        CellIdentityCdma cellIdentity = ((CellInfoCdma) cellInfo).getCellIdentity();
                        c4772h2.f11611a = 2;
                        c4772h2.f11613c = cellIdentity.getSystemId() != Integer.MAX_VALUE ? String.valueOf(cellIdentity.getSystemId()) : null;
                        if (cellInfo.isRegistered()) {
                            c4772h2.f11614d = 1;
                        }
                        if (i11 >= 28) {
                            c4772h2.f11616f = cellInfo.getCellConnectionStatus();
                        }
                        try {
                            String networkOperator = telephonyManager.getNetworkOperator();
                            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                                c4772h2.f11612b = networkOperator.substring(0, 3);
                            }
                        } catch (Exception unused) {
                        }
                        if (i11 >= 30) {
                            c4772h2.f11615e = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis());
                            c4772h = c4772h2;
                        } else {
                            c4772h2.f11615e = System.currentTimeMillis() - ((SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000);
                            c4772h = c4772h2;
                        }
                    } else if (cellInfo instanceof CellInfoWcdma) {
                        C4772h c4772h3 = new C4772h();
                        CellIdentityWcdma cellIdentity2 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                        c4772h3.f11611a = 4;
                        if (cellInfo.isRegistered()) {
                            c4772h3.f11614d = 1;
                        }
                        if (i11 >= 28) {
                            c4772h3.f11612b = cellIdentity2.getMccString();
                            c4772h3.f11613c = cellIdentity2.getMncString();
                            c4772h3.f11616f = cellInfo.getCellConnectionStatus();
                        } else {
                            c4772h3.f11612b = cellIdentity2.getMcc() == Integer.MAX_VALUE ? null : String.valueOf(cellIdentity2.getMcc());
                            c4772h3.f11613c = cellIdentity2.getMnc() != Integer.MAX_VALUE ? String.valueOf(cellIdentity2.getMnc()) : null;
                        }
                        if (i11 >= 30) {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4772h3;
                        } else {
                            jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4772h3;
                        }
                    } else if (i11 >= 29 && C4753w.m13587a(cellInfo)) {
                        C4772h c4772h4 = new C4772h();
                        CellIdentityTdscdma cellIdentity3 = C4731g0.m13565a(cellInfo).getCellIdentity();
                        c4772h4.f11611a = 5;
                        if (cellInfo.isRegistered()) {
                            c4772h4.f11614d = 1;
                        }
                        c4772h4.f11612b = cellIdentity3.getMccString();
                        c4772h4.f11613c = cellIdentity3.getMncString();
                        c4772h4.f11616f = cellInfo.getCellConnectionStatus();
                        if (i11 >= 30) {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4772h4;
                        } else {
                            jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4772h4;
                        }
                    } else if (cellInfo instanceof CellInfoLte) {
                        C4774i c4774i = new C4774i();
                        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                        CellIdentityLte cellIdentity4 = cellInfoLte.getCellIdentity();
                        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                        c4774i.f11611a = 3;
                        if (cellInfo.isRegistered()) {
                            c4774i.f11614d = 1;
                        }
                        c4774i.f11618h = cellIdentity4.getCi();
                        c4774i.f11619i = cellIdentity4.getPci();
                        c4774i.f11620j = cellIdentity4.getTac();
                        c4774i.f11628r = cellSignalStrength.getTimingAdvance();
                        if (i11 >= 28) {
                            c4774i.f11612b = cellIdentity4.getMccString();
                            c4774i.f11613c = cellIdentity4.getMncString();
                            c4774i.f11616f = cellInfo.getCellConnectionStatus();
                            c4774i.f11622l = cellIdentity4.getBandwidth();
                        } else {
                            if (cellIdentity4.getMcc() != Integer.MAX_VALUE) {
                                c4774i.f11612b = String.valueOf(cellIdentity4.getMcc());
                            }
                            if (cellIdentity4.getMnc() != Integer.MAX_VALUE) {
                                c4774i.f11613c = String.valueOf(cellIdentity4.getMnc());
                            }
                        }
                        if (i11 >= 24) {
                            c4774i.f11621k = cellIdentity4.getEarfcn();
                        }
                        if (i11 >= 29) {
                            c4774i.f11623m = Math.abs(cellSignalStrength.getRssi());
                        }
                        if (i11 >= 26) {
                            c4774i.f11624n = Math.abs(cellSignalStrength.getRsrp());
                            c4774i.f11617g = Math.abs(cellSignalStrength.getRsrp());
                            c4774i.f11625o = cellSignalStrength.getRsrq();
                            int rssnr = cellSignalStrength.getRssnr();
                            if (rssnr == Integer.MAX_VALUE && cellInfo.isRegistered()) {
                                rssnr = m13707w();
                            }
                            c4774i.f11626p = rssnr;
                            c4774i.f11627q = cellSignalStrength.getCqi();
                        }
                        if (i11 >= 30) {
                            c4774i.f11615e = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis());
                            c4772h = c4774i;
                        } else {
                            c4774i.f11615e = System.currentTimeMillis() - ((SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000);
                            c4772h = c4774i;
                        }
                    } else {
                        if (i11 < 29 || !C4737j0.m13571a(cellInfo)) {
                            return null;
                        }
                        C4775j c4775j = new C4775j();
                        try {
                            cellIdentityNrM13558a = C4724d.m13558a(C4739k0.m13573a(cellInfo).getCellIdentity());
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        CellSignalStrengthNr cellSignalStrengthNrM13572a = C4738k.m13572a(C4739k0.m13573a(cellInfo).getCellSignalStrength());
                        if (cellIdentityNrM13558a != null) {
                            c4775j.f11611a = 6;
                            c4775j.f11612b = cellIdentityNrM13558a.getMccString();
                            c4775j.f11613c = cellIdentityNrM13558a.getMncString();
                            c4775j.f11629h = cellIdentityNrM13558a.getNci();
                            c4775j.f11630i = cellIdentityNrM13558a.getPci();
                            int tac = cellIdentityNrM13558a.getTac();
                            c4775j.f11631j = tac;
                            if (tac == Integer.MAX_VALUE) {
                                try {
                                    c4775j.f11631j = m13708a(cellIdentityNrM13558a);
                                } catch (Throwable unused2) {
                                }
                            }
                            if (c4775j.f11631j == Integer.MAX_VALUE) {
                                try {
                                    c4775j.f11631j = m13710a(cellIdentityNrM13558a.toString());
                                } catch (Throwable unused3) {
                                }
                            }
                            c4775j.f11632k = cellIdentityNrM13558a.getNrarfcn();
                        }
                        if (cellInfo.isRegistered()) {
                            c4775j.f11614d = 1;
                        }
                        c4775j.f11616f = cellInfo.getCellConnectionStatus();
                        c4775j.f11633l = Math.abs(cellSignalStrengthNrM13572a.getSsRsrp());
                        c4775j.f11617g = Math.abs(cellSignalStrengthNrM13572a.getSsRsrp());
                        c4775j.f11634m = Math.abs(cellSignalStrengthNrM13572a.getSsRsrq());
                        c4775j.f11635n = cellSignalStrengthNrM13572a.getSsSinr();
                        c4775j.f11636o = Math.abs(cellSignalStrengthNrM13572a.getCsiRsrp());
                        c4775j.f11637p = Math.abs(cellSignalStrengthNrM13572a.getCsiRsrq());
                        c4775j.f11638q = cellSignalStrengthNrM13572a.getCsiSinr();
                        if (i11 >= 30) {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4775j;
                        } else {
                            jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4775j;
                        }
                    }
                } catch (Error unused4) {
                    c4772h.f11615e = System.currentTimeMillis();
                }
                return c4772h;
            }
            C4772h c4772h5 = new C4772h();
            CellIdentityGsm cellIdentity5 = ((CellInfoGsm) cellInfo).getCellIdentity();
            c4772h5.f11611a = 1;
            if (cellInfo.isRegistered()) {
                c4772h5.f11614d = 1;
            }
            if (i11 >= 28) {
                c4772h5.f11612b = cellIdentity5.getMccString();
                c4772h5.f11613c = cellIdentity5.getMncString();
                c4772h5.f11616f = cellInfo.getCellConnectionStatus();
            } else {
                c4772h5.f11612b = cellIdentity5.getMcc() == Integer.MAX_VALUE ? null : String.valueOf(cellIdentity5.getMcc());
                c4772h5.f11613c = cellIdentity5.getMnc() != Integer.MAX_VALUE ? String.valueOf(cellIdentity5.getMnc()) : null;
            }
            if (i11 >= 30) {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                jCurrentTimeMillis = System.currentTimeMillis();
                telephonyManager = c4772h5;
            } else {
                jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                jCurrentTimeMillis = System.currentTimeMillis();
                telephonyManager = c4772h5;
            }
            telephonyManager.f11615e = jCurrentTimeMillis - jElapsedRealtimeNanos;
            return telephonyManager;
        } catch (Error unused5) {
            telephonyManager.f11615e = System.currentTimeMillis();
            return telephonyManager;
        }
    }

    /* renamed from: a */
    public C4776k m13712a(int i11) {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            return c4770g.m13776e(i11);
        }
        return null;
    }

    /* renamed from: a */
    public String m13713a(int i11, C4776k c4776k) {
        if (c4776k.m13783a() < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(512);
        int size = c4776k.f11639a.size();
        if (size <= i11) {
            i11 = size;
        }
        boolean z11 = true;
        for (int i12 = 0; i12 < i11; i12++) {
            if (c4776k.f11639a.get(i12) != null && c4776k.f11639a.get(i12).level != 0 && c4776k.f11639a.get(i12).BSSID != null) {
                if (z11) {
                    z11 = false;
                } else {
                    stringBuffer.append("|");
                }
                stringBuffer.append(c4776k.f11639a.get(i12).BSSID.replace(Constants.COLON_SEPARATOR, ""));
                int i13 = c4776k.f11639a.get(i12).level;
                if (i13 < 0) {
                    i13 = -i13;
                }
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i13)));
            }
        }
        if (z11) {
            return null;
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public String m13714a(int i11, boolean z11, C4776k c4776k, int i12) {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            return c4770g.m13757a(i11, z11, c4776k, i12);
        }
        return null;
    }

    /* renamed from: a */
    public String m13715a(WifiInfo wifiInfo, String str) {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            return c4770g.m13758a(wifiInfo, str);
        }
        return null;
    }

    /* renamed from: a */
    public String m13716a(C4717a c4717a) {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            return c4770g.m13759a(c4717a);
        }
        return null;
    }

    /* renamed from: a */
    public String m13717a(C4776k c4776k, int i11, String str, boolean z11, int i12) {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            return c4770g.m13760a(c4776k, i11, str, z11, i12);
        }
        return null;
    }

    /* renamed from: a */
    private String m13696a(List<CellInfo> list, TelephonyManager telephonyManager, int i11, int[] iArr, boolean z11, int i12) {
        ArrayList arrayList = new ArrayList();
        if (i11 != 1 && C4675c.m12898a().f10721cb != 1) {
            return null;
        }
        boolean z12 = C4675c.m12898a().f10721cb != 1 && z11;
        Iterator<CellInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m13695a(it.next(), telephonyManager));
        }
        return m13697a(m13698a(arrayList, i12), iArr, z12);
    }

    /* renamed from: a */
    private String m13697a(List<C4772h> list, int[] iArr, boolean z11) {
        if (list == null || list.size() == 0) {
            return null;
        }
        CellValueList cellValueList = new CellValueList();
        for (C4772h c4772h : list) {
            CellValue cellValue = new CellValue();
            CellCommonValue cellCommonValue = new CellCommonValue();
            cellCommonValue.setCellType(c4772h.f11611a);
            String str = c4772h.f11612b;
            if (str != null) {
                cellCommonValue.setMcc(C32309a.m131677e(str));
            }
            String str2 = c4772h.f11613c;
            if (str2 != null) {
                cellCommonValue.setMnc(C32309a.m131677e(str2));
            }
            cellCommonValue.setRegistered(c4772h.f11614d);
            cellCommonValue.setTimestamp(c4772h.f11615e);
            int i11 = c4772h.f11616f;
            if (i11 != Integer.MAX_VALUE) {
                cellCommonValue.setCellconnectionstatus(i11);
            }
            if (!z11) {
                cellValue.setCellCommonValue(cellCommonValue);
            }
            if (c4772h instanceof C4774i) {
                LteCellValue lteCellValue = new LteCellValue();
                C4774i c4774i = (C4774i) c4772h;
                int i12 = c4774i.f11618h;
                if (i12 != Integer.MAX_VALUE && (!z11 || iArr[0] == 1)) {
                    lteCellValue.setCi(i12);
                }
                int i13 = c4774i.f11619i;
                if (i13 != Integer.MAX_VALUE && (!z11 || iArr[1] == 1)) {
                    lteCellValue.setPci(i13);
                }
                int i14 = c4774i.f11620j;
                if (i14 != Integer.MAX_VALUE && (!z11 || iArr[2] == 1)) {
                    lteCellValue.setTac(i14);
                }
                int i15 = c4774i.f11621k;
                if (i15 != Integer.MAX_VALUE && (!z11 || iArr[3] == 1)) {
                    lteCellValue.setEarfcn(i15);
                }
                int i16 = c4774i.f11622l;
                if (i16 != Integer.MAX_VALUE && (!z11 || iArr[4] == 1)) {
                    lteCellValue.setBandwidth(i16);
                }
                int i17 = c4774i.f11623m;
                if (i17 != Integer.MAX_VALUE && (!z11 || iArr[5] == 1)) {
                    lteCellValue.setRssi(i17);
                }
                int i18 = c4774i.f11624n;
                if (i18 != Integer.MAX_VALUE && (!z11 || iArr[6] == 1)) {
                    lteCellValue.setRsrp(i18);
                }
                int i19 = c4774i.f11625o;
                if (i19 != Integer.MAX_VALUE && (!z11 || iArr[7] == 1)) {
                    lteCellValue.setRsrq(i19);
                }
                int i21 = c4774i.f11626p;
                if (i21 != Integer.MAX_VALUE && (!z11 || iArr[8] == 1)) {
                    lteCellValue.setRssnr(i21);
                }
                int i22 = c4774i.f11627q;
                if (i22 != Integer.MAX_VALUE && (!z11 || iArr[9] == 1)) {
                    lteCellValue.setCqi(i22);
                }
                int i23 = c4774i.f11628r;
                if (i23 != Integer.MAX_VALUE && (!z11 || iArr[10] == 1)) {
                    lteCellValue.setTimingadvance(i23);
                }
                cellValue.setLteCellValue(lteCellValue);
            } else if (c4772h instanceof C4775j) {
                NrCellValue nrCellValue = new NrCellValue();
                C4775j c4775j = (C4775j) c4772h;
                long j11 = c4775j.f11629h;
                if (j11 != Long.MAX_VALUE && (!z11 || iArr[0] == 1)) {
                    nrCellValue.setCi(j11);
                }
                int i24 = c4775j.f11630i;
                if (i24 != Integer.MAX_VALUE && (!z11 || iArr[1] == 1)) {
                    nrCellValue.setPci(i24);
                }
                int i25 = c4775j.f11631j;
                if (i25 != Integer.MAX_VALUE && (!z11 || iArr[2] == 1)) {
                    nrCellValue.setTac(i25);
                }
                int i26 = c4775j.f11632k;
                if (i26 != Integer.MAX_VALUE && (!z11 || iArr[11] == 1)) {
                    nrCellValue.setNrarfcn(i26);
                }
                int i27 = c4775j.f11633l;
                if (i27 != Integer.MAX_VALUE && (!z11 || iArr[12] == 1)) {
                    nrCellValue.setSsrsrp(i27);
                }
                int i28 = c4775j.f11634m;
                if (i28 != Integer.MAX_VALUE && (!z11 || iArr[13] == 1)) {
                    nrCellValue.setSsrsrq(i28);
                }
                int i29 = c4775j.f11635n;
                if (i29 != Integer.MAX_VALUE && (!z11 || iArr[14] == 1)) {
                    nrCellValue.setSssinr(i29);
                }
                int i31 = c4775j.f11636o;
                if (i31 != Integer.MAX_VALUE && (!z11 || iArr[15] == 1)) {
                    nrCellValue.setCsirsrp(i31);
                }
                int i32 = c4775j.f11637p;
                if (i32 != Integer.MAX_VALUE && (!z11 || iArr[16] == 1)) {
                    nrCellValue.setCsirsrq(i32);
                }
                int i33 = c4775j.f11638q;
                if (i33 != Integer.MAX_VALUE && (!z11 || iArr[17] == 1)) {
                    nrCellValue.setCsisinr(i33);
                }
                cellValue.setNrCellValue(nrCellValue);
            }
            cellValueList.addCellValue(cellValue);
        }
        return Base64.encodeToString(cellValueList.toByteArray(), 0);
    }

    /* renamed from: a */
    private static List<C4772h> m13698a(List<C4772h> list, int i11) {
        if (list.size() == 0) {
            return null;
        }
        if (list.size() == 1) {
            return list;
        }
        Collections.sort(list.subList(1, list.size()), new d());
        list.size();
        return list.subList(0, Math.min(list.size(), i11));
    }

    /* renamed from: a */
    public synchronized void m13718a(Context context) {
        try {
            if (this.f11581e == null) {
                return;
            }
            try {
                this.f11583g = (TelephonyManager) context.getSystemService("phone");
                this.f11585i = (WifiManager) context.getSystemService("wifi");
                this.f11584h = (ConnectivityManager) context.getSystemService("connectivity");
                if (Looper.myLooper() != null) {
                    this.f11586j = new Handler();
                }
                this.f11581e.m13764a(C4770g.a.GET_ALL_DATA);
                this.f11581e.m13761a(100);
                this.f11581e.m13769b(2000);
                this.f11581e.m13770b(true);
                this.f11581e.m13773c(30);
                this.f11581e.m13765a(false);
                this.f11581e.m13762a(context, new ArrayList());
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    private void m13699a(TelephonyManager telephonyManager, int i11, int[] iArr, boolean z11, int i12) {
        if (telephonyManager != null) {
            try {
                try {
                    this.f11587k = m13696a(telephonyManager.getAllCellInfo(), telephonyManager, i11, iArr, z11, i12);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: a */
    public boolean m13719a(long j11) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f11591o;
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= C23470c.f86893b) {
            return false;
        }
        this.f11591o = System.currentTimeMillis();
        if (C4806i.f11886f != 4) {
            m13712a(0);
        }
        C4770g c4770g = this.f11581e;
        return c4770g != null && c4770g.m13771c() - j11 > 0;
    }

    /* renamed from: a */
    private boolean m13700a(C4717a c4717a, int i11, int i12) {
        return false;
    }

    /* renamed from: a */
    public boolean m13720a(C4717a c4717a, C4717a c4717a2) {
        C4770g c4770g = this.f11581e;
        if (c4770g != null) {
            return c4770g.m13766a(c4717a, c4717a2);
        }
        return false;
    }

    /* renamed from: a */
    private boolean m13702a(C4776k c4776k, long j11) {
        long jElapsedRealtimeNanos;
        List<ScanResult> list;
        long j12;
        long j13;
        long j14 = 1000;
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z11 = jElapsedRealtimeNanos > 0;
        if (!z11 || (list = c4776k.f11639a) == null || list.size() == 0) {
            return false;
        }
        int size = c4776k.f11639a.size();
        if (size > 16) {
            size = 16;
        }
        long j15 = 0;
        long j16 = 0;
        int i11 = 0;
        while (true) {
            j12 = j14;
            if (i11 >= size) {
                break;
            }
            if (c4776k.f11639a.get(i11) != null && c4776k.f11639a.get(i11).level != 0 && z11) {
                try {
                    j13 = (jElapsedRealtimeNanos - c4776k.f11639a.get(i11).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j13 = 0;
                }
                j15 += j13;
                if (j13 > j16) {
                    j16 = j13;
                }
            }
            i11++;
            j14 = j12;
        }
        return j16 * j12 > j11 || (j15 / ((long) size)) * j12 > j11;
    }

    /* renamed from: a */
    public boolean m13721a(C4776k c4776k, C4776k c4776k2, float f11) {
        boolean zM13785a = c4776k2.m13785a(c4776k, f11);
        long jCurrentTimeMillis = System.currentTimeMillis() - C4673b.f10529c;
        if (jCurrentTimeMillis <= 0 || jCurrentTimeMillis >= 30000 || !zM13785a || m13730d(c4776k2) - m13730d(c4776k) <= 30) {
            return zM13785a;
        }
        return false;
    }
}
