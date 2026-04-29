package com.baidu.location.p106f;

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
import com.baidu.location.indoor.C4288h;
import com.baidu.location.p102b.C4147b;
import com.baidu.location.p102b.C4149c;
import com.baidu.location.p102b.C4164o;
import com.baidu.location.p102b.C4170u;
import com.baidu.location.p102b.C4175z;
import com.baidu.location.p103c.C4177b;
import com.baidu.location.p106f.C4244g;
import com.baidu.location.p106f.p107a.C4198d;
import com.baidu.location.p106f.p107a.C4205g0;
import com.baidu.location.p106f.p107a.C4211j0;
import com.baidu.location.p106f.p107a.C4212k;
import com.baidu.location.p106f.p107a.C4213k0;
import com.baidu.location.p106f.p107a.C4227w;
import com.baidu.location.p110h.C4280i;
import com.baidu.location.p115pb.CellCommonValue;
import com.baidu.location.p115pb.CellValue;
import com.baidu.location.p115pb.CellValueList;
import com.baidu.location.p115pb.LteCellValue;
import com.baidu.location.p115pb.NrCellValue;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p284n2.C6273f;

/* renamed from: com.baidu.location.f.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4242f {

    /* renamed from: e */
    private C4244g f9854e;

    /* renamed from: f */
    private b f9855f;

    /* renamed from: g */
    private TelephonyManager f9856g;

    /* renamed from: a */
    private final String f9850a = "NetLocDataManager";

    /* renamed from: b */
    private final int f9851b = 2000;

    /* renamed from: c */
    private final int f9852c = 100;

    /* renamed from: d */
    private final int f9853d = 30000;

    /* renamed from: h */
    private ConnectivityManager f9857h = null;

    /* renamed from: i */
    private WifiManager f9858i = null;

    /* renamed from: j */
    private Handler f9859j = null;

    /* renamed from: k */
    private String f9860k = null;

    /* renamed from: l */
    private boolean f9861l = false;

    /* renamed from: m */
    private long f9862m = 0;

    /* renamed from: n */
    private long f9863n = 0;

    /* renamed from: o */
    private long f9864o = 0;

    /* renamed from: p */
    private long f9865p = 0;

    /* renamed from: q */
    private boolean f9866q = false;

    /* renamed from: r */
    private long f9867r = 0;

    /* renamed from: com.baidu.location.f.f$a */
    public static class a {

        /* renamed from: a */
        private static final C4242f f9868a = new C4242f();
    }

    /* renamed from: com.baidu.location.f.f$b */
    public class b extends C4240e {

        /* renamed from: b */
        private long f9870b = 0;

        /* renamed from: c */
        private boolean f9871c = false;

        @Override // com.baidu.location.p106f.C4240e
        /* renamed from: a */
        public void mo10407a(String str) {
        }

        public b() {
        }

        @Override // com.baidu.location.p106f.C4240e
        /* renamed from: a */
        public boolean mo10408a(Intent intent) {
            String action = intent.getAction();
            if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                final boolean booleanExtra = intent.getBooleanExtra("resultsUpdated", true);
                C4242f.this.f9863n = System.currentTimeMillis() / 1000;
                if (C4242f.this.f9859j == null) {
                    return true;
                }
                C4242f.this.f9859j.post(new Runnable() { // from class: com.baidu.location.f.f.b.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (!C4242f.this.f9861l) {
                            C4242f.this.f9861l = booleanExtra;
                        }
                        C4164o.m9793c().m9821j();
                        if (C4288h.m10729a().m10789e()) {
                            C4288h.m10729a().f10354a.obtainMessage(41).sendToTarget();
                        }
                        if (System.currentTimeMillis() - C4170u.m9882b() <= 5000) {
                            C4175z.m9921a().m9925c();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            } else if (action.equals("android.net.wifi.STATE_CHANGE")) {
                if (!((NetworkInfo) intent.getParcelableExtra("networkInfo")).getState().equals(NetworkInfo.State.CONNECTED) || System.currentTimeMillis() - this.f9870b < 5000) {
                    return false;
                }
                this.f9870b = System.currentTimeMillis();
                if (!this.f9871c) {
                    this.f9871c = true;
                    return false;
                }
                if (C4242f.this.f9859j == null) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.baidu.location.p106f.C4240e
        /* renamed from: a */
        public boolean mo10409a(List<CellInfo> list) {
            C4177b.m9941a().m9951e();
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
    public static class d implements Comparator<C4246h> {
        private d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C4246h c4246h, C4246h c4246h2) {
            return c4246h.f9890g - c4246h2.f9890g;
        }
    }

    /* renamed from: v */
    private synchronized String m10425v() {
        String str;
        str = this.f9860k;
        return (str == null || str.length() == 0) ? null : this.f9860k.replace("\n", "");
    }

    /* renamed from: a */
    public int m10427a(CellIdentityNr cellIdentityNr) {
        try {
            return C4280i.m10586a(cellIdentityNr, "getHwTac");
        } catch (Throwable unused) {
            return -1;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public long m10441b(C4250k c4250k) {
        long jElapsedRealtimeNanos;
        long j9;
        List<ScanResult> list = c4250k.f9912a;
        if (list == null || list.size() == 0) {
            return 0L;
        }
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z9 = jElapsedRealtimeNanos > 0;
        if (!z9) {
            return 0L;
        }
        int size = c4250k.f9912a.size();
        if (size > 16) {
            size = 16;
        }
        long j10 = 2147483647L;
        for (int i9 = 0; i9 < size; i9++) {
            if (c4250k.f9912a.get(i9) != null && c4250k.f9912a.get(i9).level != 0 && z9) {
                try {
                    j9 = (jElapsedRealtimeNanos - c4250k.f9912a.get(i9).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j9 = 0;
                }
                if (j9 < j10) {
                    j10 = j9;
                }
            }
        }
        if (!z9) {
            j10 = 0;
        }
        if (j10 < 0) {
            return 0L;
        }
        return j10;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public long m10446c(C4250k c4250k) {
        long jElapsedRealtimeNanos;
        long j9;
        List<ScanResult> list = c4250k.f9912a;
        if (list != null && list.size() != 0) {
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            } catch (Error | Exception unused) {
                jElapsedRealtimeNanos = 0;
            }
            boolean z9 = jElapsedRealtimeNanos > 0;
            if (z9) {
                int size = c4250k.f9912a.size();
                if (size > 16) {
                    size = 16;
                }
                long j10 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    if (c4250k.f9912a.get(i9) != null && c4250k.f9912a.get(i9).level != 0 && z9) {
                        try {
                            j9 = (jElapsedRealtimeNanos - c4250k.f9912a.get(i9).timestamp) / 1000000;
                        } catch (Error | Exception unused2) {
                            j9 = 0;
                        }
                        if (j9 > j10) {
                            j10 = j9;
                        }
                    }
                }
                return j10;
            }
        }
        return 0L;
    }

    /* renamed from: d */
    public long m10449d(C4250k c4250k) {
        long jElapsedRealtimeNanos;
        long j9;
        if (c4250k.m10502a() != 0) {
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            } catch (Error | Exception unused) {
                jElapsedRealtimeNanos = 0;
            }
            boolean z9 = jElapsedRealtimeNanos > 0;
            if (z9) {
                int size = c4250k.f9912a.size();
                if (size > 16) {
                    size = 16;
                }
                long j10 = 0;
                long j11 = 0;
                long j12 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    if (c4250k.f9912a.get(i9) != null && c4250k.f9912a.get(i9).level != 0 && z9) {
                        try {
                            j9 = (jElapsedRealtimeNanos - c4250k.f9912a.get(i9).timestamp) / 1000000;
                        } catch (Error | Exception unused2) {
                            j9 = 0;
                        }
                        j12 += j9;
                        j10++;
                        if (j9 > j11) {
                            j11 = j9;
                        }
                    }
                }
                return j10 > 1 ? (j12 - j11) / (j10 - 1) : j11;
            }
        }
        return 0L;
    }

    /* renamed from: f */
    public synchronized C4191a m10453f() {
        try {
            try {
                if (this.f9854e == null) {
                    return null;
                }
                m10418a(this.f9856g, C4280i.f10108aJ, C4280i.f10109aK, C4280i.f10110aL, C4280i.f10111aM);
                C4191a c4191aM10493d = this.f9854e.m10493d(30000);
                this.f9866q = m10419a(c4191aM10493d, 30000, C4149c.m9617a().f9028dI);
                return c4191aM10493d;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* renamed from: g */
    public int m10454g() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = this.f9857h;
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return 0;
            }
            return activeNetworkInfo.getSubtype();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: h */
    public String m10455h() {
        int simState = -1;
        try {
            TelephonyManager telephonyManager = this.f9856g;
            if (telephonyManager != null) {
                simState = telephonyManager.getSimState();
            }
        } catch (Exception unused) {
        }
        return "&sim=" + simState;
    }

    /* renamed from: m */
    public boolean m10460m() {
        try {
            ConnectivityManager connectivityManager = this.f9857h;
            if (connectivityManager != null) {
                return connectivityManager.getNetworkInfo(1).isConnected();
            }
            return false;
        } catch (Error | Exception unused) {
            return false;
        }
    }

    /* renamed from: n */
    public boolean m10461n() {
        return false;
    }

    /* renamed from: o */
    public List<WifiConfiguration> m10462o() {
        try {
            WifiManager wifiManager = this.f9858i;
            if (wifiManager != null) {
                return wifiManager.getConfiguredNetworks();
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: s */
    public boolean m10466s() {
        try {
            if (!this.f9858i.isWifiEnabled()) {
                if (!this.f9858i.isScanAlwaysAvailable()) {
                    return false;
                }
            }
            return true;
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    /* renamed from: c */
    private String m10424c(String str) {
        return str != null ? (str.contains("&") || str.contains(C6273f.f19308b)) ? str.replace("&", "_").replace(C6273f.f19308b, "_") : str : str;
    }

    /* renamed from: w */
    private int m10426w() {
        try {
            TelephonyManager telephonyManager = this.f9856g;
            if (telephonyManager != null) {
                return C4280i.m10586a(telephonyManager.getSignalStrength(), "getLteRssnr");
            }
            return Integer.MAX_VALUE;
        } catch (Exception unused) {
            return Integer.MAX_VALUE;
        }
    }

    /* renamed from: a */
    public int m10428a(C4250k c4250k) {
        int i9;
        for (int i10 = 0; i10 < c4250k.m10502a(); i10++) {
            if (c4250k.f9912a.get(i10) != null && (i9 = -c4250k.f9912a.get(i10).level) > 0) {
                return i9;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public String m10442b(int i9, C4250k c4250k) {
        if (i9 == 0) {
            return null;
        }
        int i10 = 1;
        if (c4250k.m10502a() < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(256);
        int size = c4250k.f9912a.size();
        int i11 = C4280i.f10085N;
        if (size > i11) {
            size = i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            if (c4250k.f9912a.get(i13) != null) {
                if ((i10 & i9) != 0 && c4250k.f9912a.get(i13).BSSID != null) {
                    stringBuffer.append(i12 == 0 ? "&ssid=" : "|");
                    stringBuffer.append(c4250k.f9912a.get(i13).BSSID.replace(":", ""));
                    stringBuffer.append(C6273f.f19308b);
                    stringBuffer.append(m10424c(c4250k.f9912a.get(i13).SSID));
                    i12++;
                }
                i10 <<= 1;
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: d */
    public String m10450d(C4191a c4191a) {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append(c4191a.f9667b + 23);
        stringBuffer.append("H");
        stringBuffer.append(c4191a.f9666a + 45);
        stringBuffer.append("K");
        stringBuffer.append(c4191a.f9669d + 54);
        stringBuffer.append("Q");
        stringBuffer.append(c4191a.f9668c + 203);
        return stringBuffer.toString();
    }

    /* renamed from: e */
    public boolean m10452e() {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            return c4244g.m10494d();
        }
        return false;
    }

    /* renamed from: i */
    public void m10456i() {
        this.f9867r = 0L;
    }

    /* renamed from: l */
    public long m10459l() {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            return c4244g.m10490c();
        }
        return 0L;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: p */
    public String m10463p() {
        WifiManager wifiManager = this.f9858i;
        if (wifiManager == null) {
            return "";
        }
        try {
            return !wifiManager.isWifiEnabled() ? this.f9858i.isScanAlwaysAvailable() ? "&wifio=1" : "" : "&wifio=1";
        } catch (Exception | NoSuchMethodError unused) {
            return "";
        }
    }

    /* renamed from: q */
    public String m10464q() {
        C4244g c4244g = this.f9854e;
        if (c4244g == null || C4280i.f10159f == 4) {
            return null;
        }
        return c4244g.m10496e();
    }

    /* renamed from: r */
    public WifiInfo m10465r() {
        C4244g c4244g;
        if (C4280i.f10159f == 4 || (c4244g = this.f9854e) == null) {
            return null;
        }
        return c4244g.m10497f();
    }

    /* renamed from: u */
    public C4250k m10468u() {
        C4244g c4244g = this.f9854e;
        return (c4244g == null || C4280i.f10159f == 4) ? new C4250k(null, 0L) : c4244g.m10498g();
    }

    /* renamed from: a */
    public int m10429a(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i9 = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    try {
                        i9 = Integer.parseInt(matcher.group(1));
                    } catch (Throwable unused) {
                    }
                }
            }
            return i9;
        }
    }

    /* renamed from: b */
    public String m10443b(C4191a c4191a) {
        if (this.f9854e == null) {
            return null;
        }
        return this.f9854e.m10491c(c4191a) + "&cl_list=" + m10425v();
    }

    /* renamed from: c */
    public HashSet<String> m10447c(C4191a c4191a) {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            return c4244g.m10486b(c4191a);
        }
        return null;
    }

    /* renamed from: d */
    public synchronized void m10451d() {
        m10448c();
        this.f9856g = null;
        this.f9858i = null;
        this.f9855f = null;
    }

    /* renamed from: j */
    public boolean m10457j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j9 = this.f9862m;
        if (jCurrentTimeMillis - j9 > 0 && jCurrentTimeMillis - j9 <= 5000) {
            return false;
        }
        this.f9862m = jCurrentTimeMillis;
        m10456i();
        return m10458k();
    }

    /* renamed from: k */
    public boolean m10458k() {
        long jM10490c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            jM10490c = c4244g.m10490c();
        } else {
            jM10490c = 0;
        }
        long j9 = jCurrentTimeMillis - jM10490c;
        if (j9 > 0) {
            long j10 = this.f9867r;
            if (j9 <= j10 + 5000 || jCurrentTimeMillis - (this.f9863n * 1000) <= j10 + 5000) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 28 && j9 < 25000) {
                return false;
            }
            if (m10460m() && !m10461n() && j9 <= this.f9867r + 10000) {
                return false;
            }
        }
        return m10438a(jM10490c);
    }

    /* renamed from: t */
    public String m10467t() {
        C4250k c4250kM10468u;
        if (C4149c.m9617a().f9043dl == 0 || (c4250kM10468u = m10468u()) == null || c4250kM10468u.m10502a() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ScanResult scanResult : c4250kM10468u.f9912a) {
            if (scanResult != null && scanResult.level != 0 && scanResult.BSSID != null) {
                arrayList.add(scanResult);
            }
        }
        Collections.sort(arrayList, new c());
        int iMin = Math.min(C4149c.m9617a().f9045dn, arrayList.size());
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < iMin; i9++) {
            sb.append(((ScanResult) arrayList.get(i9)).BSSID.replace(":", "") + "," + m10422b(((ScanResult) arrayList.get(i9)).SSID));
            sb.append(C6273f.f19308b);
        }
        return sb.toString();
    }

    /* renamed from: b */
    private String m10422b(String str) {
        if (str != null && str.length() > C4149c.m9617a().f9044dm) {
            str = str.substring(0, C4149c.m9617a().f9044dm);
        }
        return str != null ? (str.contains("&") || str.contains(C6273f.f19308b)) ? str.replace("&", "_").replace(C6273f.f19308b, "_") : str : str;
    }

    /* renamed from: c */
    public void m10448c() {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            c4244g.m10487b();
        }
    }

    /* renamed from: b */
    public synchronized void m10444b() {
        if (this.f9854e == null) {
            this.f9854e = new C4244g();
        }
        try {
            b bVar = new b();
            this.f9855f = bVar;
            C4244g c4244g = this.f9854e;
            if (c4244g != null) {
                c4244g.m10482a(bVar);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public C4191a m10430a(C4191a c4191a, TelephonyManager telephonyManager) {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            return c4244g.m10475a(c4191a, telephonyManager);
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public boolean m10445b(long j9) {
        C4250k c4250kM10468u;
        try {
            if ((!this.f9858i.isWifiEnabled() && !this.f9858i.isScanAlwaysAvailable()) || m10460m() || (c4250kM10468u = m10468u()) == null) {
                return false;
            }
            return m10421a(c4250kM10468u, j9);
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static C4242f m10413a() {
        return a.f9868a;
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
    private C4246h m10414a(CellInfo cellInfo, TelephonyManager telephonyManager) {
        long jElapsedRealtimeNanos;
        long jCurrentTimeMillis;
        int i9 = Build.VERSION.SDK_INT;
        CellIdentityNr cellIdentityNrM10277a = null;
        try {
            if (!(cellInfo instanceof CellInfoGsm)) {
                C4246h c4246h = cellInfo instanceof CellInfoCdma;
                try {
                    if (c4246h != 0) {
                        C4246h c4246h2 = new C4246h();
                        CellIdentityCdma cellIdentity = ((CellInfoCdma) cellInfo).getCellIdentity();
                        c4246h2.f9884a = 2;
                        c4246h2.f9886c = cellIdentity.getSystemId() != Integer.MAX_VALUE ? String.valueOf(cellIdentity.getSystemId()) : null;
                        if (cellInfo.isRegistered()) {
                            c4246h2.f9887d = 1;
                        }
                        if (i9 >= 28) {
                            c4246h2.f9889f = cellInfo.getCellConnectionStatus();
                        }
                        try {
                            String networkOperator = telephonyManager.getNetworkOperator();
                            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                                c4246h2.f9885b = networkOperator.substring(0, 3);
                            }
                        } catch (Exception unused) {
                        }
                        if (i9 >= 30) {
                            c4246h2.f9888e = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis());
                            c4246h = c4246h2;
                        } else {
                            c4246h2.f9888e = System.currentTimeMillis() - ((SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000);
                            c4246h = c4246h2;
                        }
                    } else if (cellInfo instanceof CellInfoWcdma) {
                        C4246h c4246h3 = new C4246h();
                        CellIdentityWcdma cellIdentity2 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                        c4246h3.f9884a = 4;
                        if (cellInfo.isRegistered()) {
                            c4246h3.f9887d = 1;
                        }
                        if (i9 >= 28) {
                            c4246h3.f9885b = cellIdentity2.getMccString();
                            c4246h3.f9886c = cellIdentity2.getMncString();
                            c4246h3.f9889f = cellInfo.getCellConnectionStatus();
                        } else {
                            c4246h3.f9885b = cellIdentity2.getMcc() == Integer.MAX_VALUE ? null : String.valueOf(cellIdentity2.getMcc());
                            c4246h3.f9886c = cellIdentity2.getMnc() != Integer.MAX_VALUE ? String.valueOf(cellIdentity2.getMnc()) : null;
                        }
                        if (i9 >= 30) {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4246h3;
                        } else {
                            jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4246h3;
                        }
                    } else if (i9 >= 29 && C4227w.m10306a(cellInfo)) {
                        C4246h c4246h4 = new C4246h();
                        CellIdentityTdscdma cellIdentity3 = C4205g0.m10284a(cellInfo).getCellIdentity();
                        c4246h4.f9884a = 5;
                        if (cellInfo.isRegistered()) {
                            c4246h4.f9887d = 1;
                        }
                        c4246h4.f9885b = cellIdentity3.getMccString();
                        c4246h4.f9886c = cellIdentity3.getMncString();
                        c4246h4.f9889f = cellInfo.getCellConnectionStatus();
                        if (i9 >= 30) {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4246h4;
                        } else {
                            jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4246h4;
                        }
                    } else if (cellInfo instanceof CellInfoLte) {
                        C4248i c4248i = new C4248i();
                        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                        CellIdentityLte cellIdentity4 = cellInfoLte.getCellIdentity();
                        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                        c4248i.f9884a = 3;
                        if (cellInfo.isRegistered()) {
                            c4248i.f9887d = 1;
                        }
                        c4248i.f9891h = cellIdentity4.getCi();
                        c4248i.f9892i = cellIdentity4.getPci();
                        c4248i.f9893j = cellIdentity4.getTac();
                        c4248i.f9901r = cellSignalStrength.getTimingAdvance();
                        if (i9 >= 28) {
                            c4248i.f9885b = cellIdentity4.getMccString();
                            c4248i.f9886c = cellIdentity4.getMncString();
                            c4248i.f9889f = cellInfo.getCellConnectionStatus();
                            c4248i.f9895l = cellIdentity4.getBandwidth();
                        } else {
                            if (cellIdentity4.getMcc() != Integer.MAX_VALUE) {
                                c4248i.f9885b = String.valueOf(cellIdentity4.getMcc());
                            }
                            if (cellIdentity4.getMnc() != Integer.MAX_VALUE) {
                                c4248i.f9886c = String.valueOf(cellIdentity4.getMnc());
                            }
                        }
                        if (i9 >= 24) {
                            c4248i.f9894k = cellIdentity4.getEarfcn();
                        }
                        if (i9 >= 29) {
                            c4248i.f9896m = Math.abs(cellSignalStrength.getRssi());
                        }
                        if (i9 >= 26) {
                            c4248i.f9897n = Math.abs(cellSignalStrength.getRsrp());
                            c4248i.f9890g = Math.abs(cellSignalStrength.getRsrp());
                            c4248i.f9898o = cellSignalStrength.getRsrq();
                            int rssnr = cellSignalStrength.getRssnr();
                            if (rssnr == Integer.MAX_VALUE && cellInfo.isRegistered()) {
                                rssnr = m10426w();
                            }
                            c4248i.f9899p = rssnr;
                            c4248i.f9900q = cellSignalStrength.getCqi();
                        }
                        if (i9 >= 30) {
                            c4248i.f9888e = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis());
                            c4246h = c4248i;
                        } else {
                            c4248i.f9888e = System.currentTimeMillis() - ((SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000);
                            c4246h = c4248i;
                        }
                    } else {
                        if (i9 < 29 || !C4211j0.m10290a(cellInfo)) {
                            return null;
                        }
                        C4249j c4249j = new C4249j();
                        try {
                            cellIdentityNrM10277a = C4198d.m10277a(C4213k0.m10292a(cellInfo).getCellIdentity());
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        CellSignalStrengthNr cellSignalStrengthNrM10291a = C4212k.m10291a(C4213k0.m10292a(cellInfo).getCellSignalStrength());
                        if (cellIdentityNrM10277a != null) {
                            c4249j.f9884a = 6;
                            c4249j.f9885b = cellIdentityNrM10277a.getMccString();
                            c4249j.f9886c = cellIdentityNrM10277a.getMncString();
                            c4249j.f9902h = cellIdentityNrM10277a.getNci();
                            c4249j.f9903i = cellIdentityNrM10277a.getPci();
                            int tac = cellIdentityNrM10277a.getTac();
                            c4249j.f9904j = tac;
                            if (tac == Integer.MAX_VALUE) {
                                try {
                                    c4249j.f9904j = m10427a(cellIdentityNrM10277a);
                                } catch (Throwable unused2) {
                                }
                            }
                            if (c4249j.f9904j == Integer.MAX_VALUE) {
                                try {
                                    c4249j.f9904j = m10429a(cellIdentityNrM10277a.toString());
                                } catch (Throwable unused3) {
                                }
                            }
                            c4249j.f9905k = cellIdentityNrM10277a.getNrarfcn();
                        }
                        if (cellInfo.isRegistered()) {
                            c4249j.f9887d = 1;
                        }
                        c4249j.f9889f = cellInfo.getCellConnectionStatus();
                        c4249j.f9906l = Math.abs(cellSignalStrengthNrM10291a.getSsRsrp());
                        c4249j.f9890g = Math.abs(cellSignalStrengthNrM10291a.getSsRsrp());
                        c4249j.f9907m = Math.abs(cellSignalStrengthNrM10291a.getSsRsrq());
                        c4249j.f9908n = cellSignalStrengthNrM10291a.getSsSinr();
                        c4249j.f9909o = Math.abs(cellSignalStrengthNrM10291a.getCsiRsrp());
                        c4249j.f9910p = Math.abs(cellSignalStrengthNrM10291a.getCsiRsrq());
                        c4249j.f9911q = cellSignalStrengthNrM10291a.getCsiSinr();
                        if (i9 >= 30) {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4249j;
                        } else {
                            jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            telephonyManager = c4249j;
                        }
                    }
                } catch (Error unused4) {
                    c4246h.f9888e = System.currentTimeMillis();
                }
                return c4246h;
            }
            C4246h c4246h5 = new C4246h();
            CellIdentityGsm cellIdentity5 = ((CellInfoGsm) cellInfo).getCellIdentity();
            c4246h5.f9884a = 1;
            if (cellInfo.isRegistered()) {
                c4246h5.f9887d = 1;
            }
            if (i9 >= 28) {
                c4246h5.f9885b = cellIdentity5.getMccString();
                c4246h5.f9886c = cellIdentity5.getMncString();
                c4246h5.f9889f = cellInfo.getCellConnectionStatus();
            } else {
                c4246h5.f9885b = cellIdentity5.getMcc() == Integer.MAX_VALUE ? null : String.valueOf(cellIdentity5.getMcc());
                c4246h5.f9886c = cellIdentity5.getMnc() != Integer.MAX_VALUE ? String.valueOf(cellIdentity5.getMnc()) : null;
            }
            if (i9 >= 30) {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                jCurrentTimeMillis = System.currentTimeMillis();
                telephonyManager = c4246h5;
            } else {
                jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                jCurrentTimeMillis = System.currentTimeMillis();
                telephonyManager = c4246h5;
            }
            telephonyManager.f9888e = jCurrentTimeMillis - jElapsedRealtimeNanos;
            return telephonyManager;
        } catch (Error unused5) {
            telephonyManager.f9888e = System.currentTimeMillis();
            return telephonyManager;
        }
    }

    /* renamed from: a */
    public C4250k m10431a(int i9) {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            return c4244g.m10495e(i9);
        }
        return null;
    }

    /* renamed from: a */
    public String m10432a(int i9, C4250k c4250k) {
        if (c4250k.m10502a() < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(512);
        int size = c4250k.f9912a.size();
        if (size <= i9) {
            i9 = size;
        }
        boolean z9 = true;
        for (int i10 = 0; i10 < i9; i10++) {
            if (c4250k.f9912a.get(i10) != null && c4250k.f9912a.get(i10).level != 0 && c4250k.f9912a.get(i10).BSSID != null) {
                if (z9) {
                    z9 = false;
                } else {
                    stringBuffer.append("|");
                }
                stringBuffer.append(c4250k.f9912a.get(i10).BSSID.replace(":", ""));
                int i11 = c4250k.f9912a.get(i10).level;
                if (i11 < 0) {
                    i11 = -i11;
                }
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i11)));
            }
        }
        if (z9) {
            return null;
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public String m10433a(int i9, boolean z9, C4250k c4250k, int i10) {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            return c4244g.m10476a(i9, z9, c4250k, i10);
        }
        return null;
    }

    /* renamed from: a */
    public String m10434a(WifiInfo wifiInfo, String str) {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            return c4244g.m10477a(wifiInfo, str);
        }
        return null;
    }

    /* renamed from: a */
    public String m10435a(C4191a c4191a) {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            return c4244g.m10478a(c4191a);
        }
        return null;
    }

    /* renamed from: a */
    public String m10436a(C4250k c4250k, int i9, String str, boolean z9, int i10) {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            return c4244g.m10479a(c4250k, i9, str, z9, i10);
        }
        return null;
    }

    /* renamed from: a */
    private String m10415a(List<CellInfo> list, TelephonyManager telephonyManager, int i9, int[] iArr, boolean z9, int i10) {
        ArrayList arrayList = new ArrayList();
        if (i9 != 1 && C4149c.m9617a().f8994cb != 1) {
            return null;
        }
        boolean z10 = C4149c.m9617a().f8994cb != 1 && z9;
        Iterator<CellInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m10414a(it.next(), telephonyManager));
        }
        return m10416a(m10417a(arrayList, i10), iArr, z10);
    }

    /* renamed from: a */
    private String m10416a(List<C4246h> list, int[] iArr, boolean z9) {
        if (list == null || list.size() == 0) {
            return null;
        }
        CellValueList cellValueList = new CellValueList();
        for (C4246h c4246h : list) {
            CellValue cellValue = new CellValue();
            CellCommonValue cellCommonValue = new CellCommonValue();
            cellCommonValue.setCellType(c4246h.f9884a);
            String str = c4246h.f9885b;
            if (str != null) {
                cellCommonValue.setMcc(cx.a.e(str));
            }
            String str2 = c4246h.f9886c;
            if (str2 != null) {
                cellCommonValue.setMnc(cx.a.e(str2));
            }
            cellCommonValue.setRegistered(c4246h.f9887d);
            cellCommonValue.setTimestamp(c4246h.f9888e);
            int i9 = c4246h.f9889f;
            if (i9 != Integer.MAX_VALUE) {
                cellCommonValue.setCellconnectionstatus(i9);
            }
            if (!z9) {
                cellValue.setCellCommonValue(cellCommonValue);
            }
            if (c4246h instanceof C4248i) {
                LteCellValue lteCellValue = new LteCellValue();
                C4248i c4248i = (C4248i) c4246h;
                int i10 = c4248i.f9891h;
                if (i10 != Integer.MAX_VALUE && (!z9 || iArr[0] == 1)) {
                    lteCellValue.setCi(i10);
                }
                int i11 = c4248i.f9892i;
                if (i11 != Integer.MAX_VALUE && (!z9 || iArr[1] == 1)) {
                    lteCellValue.setPci(i11);
                }
                int i12 = c4248i.f9893j;
                if (i12 != Integer.MAX_VALUE && (!z9 || iArr[2] == 1)) {
                    lteCellValue.setTac(i12);
                }
                int i13 = c4248i.f9894k;
                if (i13 != Integer.MAX_VALUE && (!z9 || iArr[3] == 1)) {
                    lteCellValue.setEarfcn(i13);
                }
                int i14 = c4248i.f9895l;
                if (i14 != Integer.MAX_VALUE && (!z9 || iArr[4] == 1)) {
                    lteCellValue.setBandwidth(i14);
                }
                int i15 = c4248i.f9896m;
                if (i15 != Integer.MAX_VALUE && (!z9 || iArr[5] == 1)) {
                    lteCellValue.setRssi(i15);
                }
                int i16 = c4248i.f9897n;
                if (i16 != Integer.MAX_VALUE && (!z9 || iArr[6] == 1)) {
                    lteCellValue.setRsrp(i16);
                }
                int i17 = c4248i.f9898o;
                if (i17 != Integer.MAX_VALUE && (!z9 || iArr[7] == 1)) {
                    lteCellValue.setRsrq(i17);
                }
                int i18 = c4248i.f9899p;
                if (i18 != Integer.MAX_VALUE && (!z9 || iArr[8] == 1)) {
                    lteCellValue.setRssnr(i18);
                }
                int i19 = c4248i.f9900q;
                if (i19 != Integer.MAX_VALUE && (!z9 || iArr[9] == 1)) {
                    lteCellValue.setCqi(i19);
                }
                int i20 = c4248i.f9901r;
                if (i20 != Integer.MAX_VALUE && (!z9 || iArr[10] == 1)) {
                    lteCellValue.setTimingadvance(i20);
                }
                cellValue.setLteCellValue(lteCellValue);
            } else if (c4246h instanceof C4249j) {
                NrCellValue nrCellValue = new NrCellValue();
                C4249j c4249j = (C4249j) c4246h;
                long j9 = c4249j.f9902h;
                if (j9 != Long.MAX_VALUE && (!z9 || iArr[0] == 1)) {
                    nrCellValue.setCi(j9);
                }
                int i21 = c4249j.f9903i;
                if (i21 != Integer.MAX_VALUE && (!z9 || iArr[1] == 1)) {
                    nrCellValue.setPci(i21);
                }
                int i22 = c4249j.f9904j;
                if (i22 != Integer.MAX_VALUE && (!z9 || iArr[2] == 1)) {
                    nrCellValue.setTac(i22);
                }
                int i23 = c4249j.f9905k;
                if (i23 != Integer.MAX_VALUE && (!z9 || iArr[11] == 1)) {
                    nrCellValue.setNrarfcn(i23);
                }
                int i24 = c4249j.f9906l;
                if (i24 != Integer.MAX_VALUE && (!z9 || iArr[12] == 1)) {
                    nrCellValue.setSsrsrp(i24);
                }
                int i25 = c4249j.f9907m;
                if (i25 != Integer.MAX_VALUE && (!z9 || iArr[13] == 1)) {
                    nrCellValue.setSsrsrq(i25);
                }
                int i26 = c4249j.f9908n;
                if (i26 != Integer.MAX_VALUE && (!z9 || iArr[14] == 1)) {
                    nrCellValue.setSssinr(i26);
                }
                int i27 = c4249j.f9909o;
                if (i27 != Integer.MAX_VALUE && (!z9 || iArr[15] == 1)) {
                    nrCellValue.setCsirsrp(i27);
                }
                int i28 = c4249j.f9910p;
                if (i28 != Integer.MAX_VALUE && (!z9 || iArr[16] == 1)) {
                    nrCellValue.setCsirsrq(i28);
                }
                int i29 = c4249j.f9911q;
                if (i29 != Integer.MAX_VALUE && (!z9 || iArr[17] == 1)) {
                    nrCellValue.setCsisinr(i29);
                }
                cellValue.setNrCellValue(nrCellValue);
            }
            cellValueList.addCellValue(cellValue);
        }
        return Base64.encodeToString(cellValueList.toByteArray(), 0);
    }

    /* renamed from: a */
    private static List<C4246h> m10417a(List<C4246h> list, int i9) {
        if (list.size() == 0) {
            return null;
        }
        if (list.size() == 1) {
            return list;
        }
        Collections.sort(list.subList(1, list.size()), new d());
        list.size();
        return list.subList(0, Math.min(list.size(), i9));
    }

    /* renamed from: a */
    public synchronized void m10437a(Context context) {
        try {
            if (this.f9854e == null) {
                return;
            }
            try {
                this.f9856g = (TelephonyManager) context.getSystemService("phone");
                this.f9858i = (WifiManager) context.getSystemService("wifi");
                this.f9857h = (ConnectivityManager) context.getSystemService("connectivity");
                if (Looper.myLooper() != null) {
                    this.f9859j = new Handler();
                }
                this.f9854e.m10483a(C4244g.a.GET_ALL_DATA);
                this.f9854e.m10480a(100);
                this.f9854e.m10488b(2000);
                this.f9854e.m10489b(true);
                this.f9854e.m10492c(30);
                this.f9854e.m10484a(false);
                this.f9854e.m10481a(context, new ArrayList());
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    private void m10418a(TelephonyManager telephonyManager, int i9, int[] iArr, boolean z9, int i10) {
        if (telephonyManager != null) {
            try {
                try {
                    this.f9860k = m10415a(telephonyManager.getAllCellInfo(), telephonyManager, i9, iArr, z9, i10);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: a */
    public boolean m10438a(long j9) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f9864o;
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 2000) {
            return false;
        }
        this.f9864o = System.currentTimeMillis();
        if (C4280i.f10159f != 4) {
            m10431a(0);
        }
        C4244g c4244g = this.f9854e;
        return c4244g != null && c4244g.m10490c() - j9 > 0;
    }

    /* renamed from: a */
    private boolean m10419a(C4191a c4191a, int i9, int i10) {
        return false;
    }

    /* renamed from: a */
    public boolean m10439a(C4191a c4191a, C4191a c4191a2) {
        C4244g c4244g = this.f9854e;
        if (c4244g != null) {
            return c4244g.m10485a(c4191a, c4191a2);
        }
        return false;
    }

    /* renamed from: a */
    private boolean m10421a(C4250k c4250k, long j9) {
        long jElapsedRealtimeNanos;
        List<ScanResult> list;
        long j10;
        long j11;
        long j12 = 1000;
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z9 = jElapsedRealtimeNanos > 0;
        if (!z9 || (list = c4250k.f9912a) == null || list.size() == 0) {
            return false;
        }
        int size = c4250k.f9912a.size();
        if (size > 16) {
            size = 16;
        }
        long j13 = 0;
        long j14 = 0;
        int i9 = 0;
        while (true) {
            j10 = j12;
            if (i9 >= size) {
                break;
            }
            if (c4250k.f9912a.get(i9) != null && c4250k.f9912a.get(i9).level != 0 && z9) {
                try {
                    j11 = (jElapsedRealtimeNanos - c4250k.f9912a.get(i9).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j11 = 0;
                }
                j13 += j11;
                if (j11 > j14) {
                    j14 = j11;
                }
            }
            i9++;
            j12 = j10;
        }
        return j14 * j10 > j9 || (j13 / ((long) size)) * j10 > j9;
    }

    /* renamed from: a */
    public boolean m10440a(C4250k c4250k, C4250k c4250k2, float f10) {
        boolean zM10504a = c4250k2.m10504a(c4250k, f10);
        long jCurrentTimeMillis = System.currentTimeMillis() - C4147b.f8802c;
        if (jCurrentTimeMillis <= 0 || jCurrentTimeMillis >= 30000 || !zM10504a || m10449d(c4250k2) - m10449d(c4250k) <= 30) {
            return zM10504a;
        }
        return false;
    }
}
