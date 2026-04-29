package com.baidu.location.p139f.p140a;

import android.annotation.SuppressLint;
import android.content.Context;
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
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthNr;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.util.Log;
import cn.fly.verify.util.C3627p;
import com.baidu.location.p139f.C4717a;
import com.baidu.location.p139f.C4766e;
import com.baidu.location.p139f.C4770g;
import com.baidu.location.p139f.p141b.C4760b;
import com.baidu.location.p139f.p141b.InterfaceC4759a;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.baidu.location.f.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4718a implements InterfaceC4759a {

    /* renamed from: b */
    public static int f11410b;

    /* renamed from: w */
    private static Class<?> f11411w;

    /* renamed from: t */
    private a f11437t;

    /* renamed from: u */
    private b f11438u;

    /* renamed from: v */
    private c f11439v;

    /* renamed from: x */
    private Context f11440x;

    /* renamed from: e */
    private int f11422e = 30;

    /* renamed from: f */
    private int f11423f = 100;

    /* renamed from: g */
    private int f11424g = -1;

    /* renamed from: h */
    private float f11425h = 0.2f;

    /* renamed from: i */
    private boolean f11426i = true;

    /* renamed from: j */
    private boolean f11427j = false;

    /* renamed from: k */
    private TelephonyManager f11428k = null;

    /* renamed from: l */
    private TelephonyManager f11429l = null;

    /* renamed from: m */
    private TelephonyManager f11430m = null;

    /* renamed from: n */
    private SubscriptionManager f11431n = null;

    /* renamed from: o */
    private C4717a f11432o = new C4717a();

    /* renamed from: p */
    private C4717a f11433p = null;

    /* renamed from: q */
    private List<C4717a> f11434q = null;

    /* renamed from: r */
    private Executor f11435r = null;

    /* renamed from: s */
    private d f11436s = null;

    /* renamed from: y */
    private boolean f11441y = false;

    /* renamed from: a */
    public int f11421a = 0;

    /* renamed from: z */
    private boolean f11442z = false;

    /* renamed from: A */
    private long f11412A = 0;

    /* renamed from: B */
    private long f11413B = 0;

    /* renamed from: C */
    private boolean f11414C = false;

    /* renamed from: D */
    private boolean f11415D = true;

    /* renamed from: E */
    private boolean f11416E = false;

    /* renamed from: F */
    private Handler f11417F = null;

    /* renamed from: G */
    private int f11418G = -1;

    /* renamed from: H */
    private int f11419H = -1;

    /* renamed from: I */
    private final Object f11420I = new Object();

    /* renamed from: com.baidu.location.f.a.a$a */
    public class a extends TelephonyManager.CellInfoCallback {
        private a() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            if (!InterfaceC4759a.f11469d || C4770g.m13755h().mo13690a(list)) {
                C4718a.this.m13513i();
            }
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onError(int i11, Throwable th2) {
            if (th2 != null) {
                th2.printStackTrace();
            }
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("cell onError = " + i11);
            }
        }
    }

    /* renamed from: com.baidu.location.f.a.a$b */
    public class b extends TelephonyManager.CellInfoCallback {
        private b() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            boolean z11 = InterfaceC4759a.f11468c;
            if (z11 && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("onCellInfo");
            }
            if (list == null) {
                return;
            }
            boolean z12 = InterfaceC4759a.f11469d;
            if (!z12 || C4770g.m13755h().mo13690a(list)) {
                if (z11 && z12) {
                    C4770g.m13755h().mo13688a("request sim1 cellInfo");
                }
                if (C4718a.this.f11414C) {
                    C4718a.this.f11415D = !r4.f11415D;
                }
                if (!C4718a.this.f11414C || C4718a.this.f11415D) {
                    C4718a.this.m13513i();
                }
            }
        }
    }

    /* renamed from: com.baidu.location.f.a.a$c */
    public class c extends TelephonyManager.CellInfoCallback {
        private c() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            boolean z11 = InterfaceC4759a.f11469d;
            if (!z11 || C4770g.m13755h().mo13690a(list)) {
                if (InterfaceC4759a.f11468c && z11) {
                    C4770g.m13755h().mo13688a("request sim2 cellInfo");
                }
                if (C4718a.this.f11414C) {
                    C4718a.this.f11415D = !r3.f11415D;
                }
                if (!C4718a.this.f11414C || C4718a.this.f11415D) {
                    C4718a.this.m13513i();
                }
            }
        }
    }

    /* renamed from: com.baidu.location.f.a.a$d */
    public class d extends PhoneStateListener {
        public d() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCellInfoChanged(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            C4718a.this.f11417F.post(new Runnable() { // from class: com.baidu.location.f.a.a.d.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                            C4770g.m13755h().mo13688a("cell received cellinfo change");
                        }
                        C4718a.this.m13508f();
                    } catch (Exception e11) {
                        if (InterfaceC4759a.f11468c) {
                            e11.printStackTrace();
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            C4717a c4717a;
            int cdmaDbm;
            if (C4718a.this.f11432o != null) {
                if (C4718a.this.f11432o.f11401i != 'g') {
                    if (C4718a.this.f11432o.f11401i == 'c') {
                        c4717a = C4718a.this.f11432o;
                        cdmaDbm = signalStrength.getCdmaDbm();
                    }
                    if (InterfaceC4759a.f11468c || !InterfaceC4759a.f11469d) {
                    }
                    C4770g.m13755h().mo13688a("cell strength===== cell singal strength changed : " + C4718a.this.f11432o.f11400h);
                    return;
                }
                c4717a = C4718a.this.f11432o;
                cdmaDbm = signalStrength.getGsmSignalStrength();
                c4717a.f11400h = cdmaDbm;
                if (InterfaceC4759a.f11468c) {
                }
            }
        }
    }

    /* renamed from: com.baidu.location.f.a.a$e */
    public static class e {

        /* renamed from: a */
        private static C4718a f11449a = new C4718a();
    }

    /* renamed from: a */
    private static int m13488a(CellIdentityNr cellIdentityNr) {
        try {
            int iM13593a = C4760b.m13593a(cellIdentityNr, "getHwTac");
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a(" get hw tac = " + iM13593a);
            }
            return iM13593a;
        } catch (Throwable th2) {
            if (!InterfaceC4759a.f11468c || !InterfaceC4759a.f11469d) {
                return -1;
            }
            C4770g.m13755h().mo13688a(" get hw tac exception !" + th2);
            return -1;
        }
    }

    /* renamed from: b */
    private static int m13496b(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i11 = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    String strGroup = matcher.group(1);
                    if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                        C4770g.m13755h().mo13688a(" pasrse mnrtac = " + strGroup);
                    }
                    try {
                        i11 = Integer.parseInt(strGroup);
                    } catch (Throwable th2) {
                        if (InterfaceC4759a.f11468c) {
                            th2.printStackTrace();
                        }
                    }
                }
            }
            return i11;
        }
    }

    /* renamed from: d */
    private static int m13499d(int i11) {
        if (i11 == Integer.MAX_VALUE) {
            return -1;
        }
        return i11;
    }

    /* renamed from: c */
    public C4717a m13525c(int i11) {
        C4766e c4766eM13755h;
        String str;
        C4717a c4717a;
        if (this.f11428k != null) {
            try {
                m13508f();
                boolean z11 = InterfaceC4759a.f11468c;
                if (z11 && InterfaceC4759a.f11469d) {
                    C4770g.m13755h().mo13688a(" lastDiffTime = " + this.f11413B + ", diffTime = " + i11);
                }
                if (Build.VERSION.SDK_INT >= 29 && this.f11442z) {
                    if (i11 < Integer.MAX_VALUE) {
                        long j11 = i11;
                        if (j11 != this.f11413B) {
                            if (z11 && InterfaceC4759a.f11469d) {
                                c4766eM13755h = C4770g.m13755h();
                                str = "diff time is changed";
                                c4766eM13755h.mo13688a(str);
                            }
                            m13501d();
                        } else if (System.currentTimeMillis() - this.f11412A > j11) {
                            if (z11 && InterfaceC4759a.f11469d) {
                                c4766eM13755h = C4770g.m13755h();
                                str = " over diff time";
                                c4766eM13755h.mo13688a(str);
                            }
                            m13501d();
                        }
                    }
                    this.f11413B = i11;
                }
            } catch (Exception e11) {
                if (InterfaceC4759a.f11468c) {
                    e11.printStackTrace();
                }
            }
        }
        C4717a c4717a2 = this.f11432o;
        if (c4717a2 != null && c4717a2.m13487e()) {
            this.f11433p = null;
            this.f11433p = new C4717a(this.f11432o);
        }
        C4717a c4717a3 = this.f11432o;
        if (c4717a3 != null && c4717a3.m13486d() && (c4717a = this.f11433p) != null) {
            C4717a c4717a4 = this.f11432o;
            if (c4717a4.f11401i == 'g') {
                c4717a4.f11396d = c4717a.f11396d;
                c4717a4.f11395c = c4717a.f11395c;
            }
        }
        return this.f11432o;
    }

    /* renamed from: a */
    private int m13489a(String str) {
        if (str == null || !str.contains("cl_s2")) {
            return -1;
        }
        try {
            Matcher matcher = Pattern.compile("cl_s2=[0-9]{1,}").matcher(str);
            if (!matcher.find()) {
                return -1;
            }
            String strGroup = matcher.group();
            return Integer.parseInt(strGroup.substring(strGroup.indexOf("cl_s2=") + 6, strGroup.length()));
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0121  */
    @SuppressLint({"NewApi"})
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m13500d(C4717a c4717a) {
        C4717a c4717aM13491a;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = null;
        try {
            List<CellInfo> allCellInfo = this.f11428k.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                sb2.append("&nc=");
                HashSet hashSet = new HashSet();
                long j11 = c4717a != null ? c4717a.f11399g : 0L;
                for (CellInfo cellInfo : allCellInfo) {
                    if (!cellInfo.isRegistered() && (c4717aM13491a = m13491a(cellInfo, this.f11432o, this.f11428k)) != null) {
                        if (c4717aM13491a.f11393a != -1 && c4717aM13491a.f11394b != -1) {
                            String str = c4717aM13491a.f11393a + "|" + c4717aM13491a.f11394b;
                            if (!hashSet.contains(str)) {
                                hashSet.add(str);
                                sb2.append(c4717aM13491a.f11395c);
                                sb2.append("|");
                                sb2.append(c4717aM13491a.f11396d);
                                sb2.append("|");
                                sb2.append(c4717aM13491a.f11393a);
                                sb2.append("|");
                                sb2.append(c4717aM13491a.f11394b);
                                sb2.append("|");
                                sb2.append(c4717aM13491a.f11400h);
                                sb2.append("|");
                                sb2.append(c4717aM13491a.f11399g - j11);
                                sb2.append(";");
                            }
                        }
                        if (Build.VERSION.SDK_INT > 28 && c4717aM13491a.f11404l == 6 && c4717aM13491a.f11408p != null && c4717aM13491a.m13484b()) {
                            if (sb3 == null) {
                                StringBuilder sb4 = new StringBuilder();
                                try {
                                    sb4.append("&ncnr=");
                                    sb3 = sb4;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sb3 = sb4;
                                    if (InterfaceC4759a.f11468c) {
                                        th.printStackTrace();
                                    }
                                    if (sb3 != null) {
                                    }
                                }
                            }
                            sb3.append(m13507f(c4717aM13491a));
                            sb3.append("_");
                            sb3.append(c4717aM13491a.f11408p);
                            sb3.append(";");
                        }
                    }
                }
            } else if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("getAllCellInfo = null");
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (sb3 != null) {
            return sb2.toString();
        }
        return sb2.toString() + sb3.toString();
    }

    /* renamed from: e */
    private String m13504e(C4717a c4717a) {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw2=");
        stringBuffer.append(c4717a.f11401i);
        stringBuffer.append(String.format(Locale.CHINA, "&cl2=%d|%d|%d|%d&cl_s2=%d&clp2=%d&cl_t2=%d", Integer.valueOf(c4717a.f11395c), Integer.valueOf(c4717a.f11396d), Integer.valueOf(c4717a.f11393a), Long.valueOf(c4717a.f11394b), Integer.valueOf(c4717a.f11400h), Integer.valueOf(c4717a.f11404l), Long.valueOf(c4717a.f11399g)));
        if (c4717a.f11402j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs2=");
            stringBuffer.append(c4717a.f11402j);
        }
        if (c4717a.f11408p != null) {
            stringBuffer.append("&clnrs2=");
            stringBuffer.append(c4717a.f11408p);
        }
        return stringBuffer.toString();
    }

    /* renamed from: f */
    private String m13507f(C4717a c4717a) {
        return String.format(Locale.CHINA, "%d|%d|%d|%d", Integer.valueOf(c4717a.f11395c), Integer.valueOf(c4717a.f11396d), Integer.valueOf(c4717a.f11393a), Long.valueOf(c4717a.f11394b));
    }

    /* renamed from: g */
    private void m13510g() throws IOException {
        long j11;
        C4766e c4766eM13755h;
        String str;
        String strM13594a = C4760b.m13594a(this.f11440x);
        if (strM13594a == null) {
            return;
        }
        File file = new File(strM13594a + File.separator + "lcvif2.dat");
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                long j12 = 0;
                randomAccessFile.seek(0L);
                long j13 = randomAccessFile.readLong();
                if (System.currentTimeMillis() - j13 > 60000) {
                    if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                        C4770g.m13755h().mo13688a("cellbuffer System.currentTimeMillis() - time > 1 *60 *1000" + j13);
                    }
                    randomAccessFile.close();
                    file.delete();
                    return;
                }
                randomAccessFile.readInt();
                int i11 = 0;
                while (i11 < 3) {
                    long j14 = randomAccessFile.readLong();
                    int i12 = randomAccessFile.readInt();
                    int i13 = randomAccessFile.readInt();
                    int i14 = randomAccessFile.readInt();
                    long j15 = randomAccessFile.readLong();
                    int i15 = randomAccessFile.readInt();
                    boolean z11 = InterfaceC4759a.f11468c;
                    if (z11 && InterfaceC4759a.f11469d) {
                        j11 = j12;
                        C4770g.m13755h().mo13688a("cellbuffer cell info = " + j14 + " " + i12 + " " + i13 + " " + i14 + " " + j15 + " " + i15);
                    } else {
                        j11 = j12;
                    }
                    char c11 = i15 == 2 ? 'c' : i15 == 1 ? 'g' : (char) 0;
                    if (j14 != j11) {
                        C4717a c4717a = new C4717a(i14, j15, i12, i13, 0, c11, -1);
                        c4717a.f11399g = j14;
                        if (c4717a.m13484b()) {
                            this.f11416E = true;
                            this.f11434q.add(c4717a);
                        }
                        if (z11 && InterfaceC4759a.f11469d) {
                            c4766eM13755h = C4770g.m13755h();
                            str = "loc cell " + m13521b(c4717a);
                            c4766eM13755h.mo13688a(str);
                        }
                    } else if (z11 && InterfaceC4759a.f11469d) {
                        c4766eM13755h = C4770g.m13755h();
                        str = "loc cell time1 == 0";
                        c4766eM13755h.mo13688a(str);
                    }
                    i11++;
                    j12 = j11;
                }
                randomAccessFile.close();
            } catch (Exception e11) {
                if (InterfaceC4759a.f11468c) {
                    e11.printStackTrace();
                }
                file.delete();
            }
        }
    }

    /* renamed from: h */
    private void m13512h() throws IOException {
        List<C4717a> list = this.f11434q;
        if (list == null && this.f11433p == null) {
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("cellbuffer mTrackList == null");
                return;
            }
            return;
        }
        if (list == null && this.f11433p != null) {
            LinkedList linkedList = new LinkedList();
            this.f11434q = linkedList;
            linkedList.add(this.f11433p);
        }
        String strM13594a = C4760b.m13594a(this.f11440x);
        if (strM13594a == null || this.f11434q == null) {
            return;
        }
        File file = new File(strM13594a + File.separator + "lcvif2.dat");
        int size = this.f11434q.size();
        try {
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeLong(this.f11434q.get(size - 1).f11399g);
            randomAccessFile.writeInt(size);
            for (int i11 = 0; i11 < 3 - size; i11++) {
                randomAccessFile.writeLong(0L);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeLong(-1L);
                randomAccessFile.writeInt(2);
            }
            for (int i12 = 0; i12 < size; i12++) {
                randomAccessFile.writeLong(this.f11434q.get(i12).f11399g);
                randomAccessFile.writeInt(this.f11434q.get(i12).f11395c);
                randomAccessFile.writeInt(this.f11434q.get(i12).f11396d);
                randomAccessFile.writeInt(this.f11434q.get(i12).f11393a);
                randomAccessFile.writeLong(this.f11434q.get(i12).f11394b);
                if (this.f11434q.get(i12).f11401i == 'g') {
                    randomAccessFile.writeInt(1);
                } else if (this.f11434q.get(i12).f11401i == 'c') {
                    randomAccessFile.writeInt(2);
                } else {
                    randomAccessFile.writeInt(3);
                }
            }
            randomAccessFile.close();
        } catch (Exception e11) {
            if (InterfaceC4759a.f11468c) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m13513i() {
        this.f11417F.post(new Runnable() { // from class: com.baidu.location.f.a.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C4718a.this.m13508f();
                    synchronized (C4718a.this.f11420I) {
                        try {
                            C4718a.this.f11420I.notifyAll();
                            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                                C4770g.m13755h().mo13688a("update mCellInfo completed");
                            }
                        } finally {
                        }
                    }
                } catch (Exception e11) {
                    if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                        C4770g.m13755h().mo13688a("handleCellInfo error = " + e11);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: b */
    public C4717a m13520b(C4717a c4717a, TelephonyManager telephonyManager) {
        CellLocation cellLocation;
        C4717a c4717aM13514a = m13514a(c4717a, telephonyManager);
        if (Build.VERSION.SDK_INT <= 28 && (c4717aM13514a == null || !c4717aM13514a.m13484b())) {
            try {
                cellLocation = telephonyManager.getCellLocation();
            } catch (Throwable unused) {
                cellLocation = null;
            }
            if (cellLocation != null) {
                c4717aM13514a = m13492a(cellLocation);
            }
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d && c4717aM13514a != null) {
                C4770g.m13755h().mo13688a("main process: old cell api = " + m13507f(c4717aM13514a));
            }
        }
        return c4717aM13514a;
    }

    /* renamed from: c */
    public HashSet<String> m13526c(C4717a c4717a) {
        C4717a c4717aM13491a;
        StringBuilder sb2;
        HashSet<String> hashSet = new HashSet<>();
        try {
            List<CellInfo> allCellInfo = this.f11428k.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                for (CellInfo cellInfo : allCellInfo) {
                    if (!cellInfo.isRegistered() && (c4717aM13491a = m13491a(cellInfo, this.f11432o, this.f11428k)) != null) {
                        int i11 = c4717aM13491a.f11393a;
                        String string = "";
                        if (i11 != -1 && c4717aM13491a.f11394b != -1) {
                            if (c4717a.f11393a != i11) {
                                sb2 = new StringBuilder();
                                sb2.append(c4717aM13491a.f11393a);
                                sb2.append("|");
                                sb2.append(c4717aM13491a.f11394b);
                            } else {
                                sb2 = new StringBuilder();
                                sb2.append(c4717aM13491a.f11394b);
                                sb2.append("");
                            }
                            string = sb2.toString();
                        }
                        hashSet.add(string);
                    }
                }
            } else if (InterfaceC4759a.f11468c) {
                Log.d("getAllCellInfo", "=null");
            }
            return hashSet;
        } catch (Exception e11) {
            e = e11;
            e.printStackTrace();
            return hashSet;
        } catch (NoSuchMethodError e12) {
            e = e12;
            e.printStackTrace();
            return hashSet;
        }
    }

    /* renamed from: a */
    public static C4718a m13490a() {
        return e.f11449a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8 A[Catch: Exception -> 0x0024, TryCatch #1 {Exception -> 0x0024, blocks: (B:6:0x0010, B:8:0x0014, B:11:0x0027, B:13:0x0037, B:15:0x003a, B:18:0x0040, B:20:0x0043, B:21:0x0045, B:23:0x004b, B:25:0x0051, B:27:0x0056, B:29:0x005a, B:31:0x005e, B:32:0x0096, B:34:0x009d, B:36:0x00a1, B:41:0x00af, B:37:0x00a4, B:42:0x00b4, B:44:0x00b8, B:45:0x00bf, B:47:0x00c3, B:49:0x00c7, B:51:0x00d0, B:53:0x00d6, B:55:0x00da, B:56:0x00dc, B:60:0x00ea, B:61:0x00ec, B:63:0x00f0, B:64:0x00f7, B:66:0x00fb, B:68:0x00ff, B:70:0x0108, B:57:0x00e1, B:59:0x00e5, B:69:0x0106, B:38:0x00a7, B:40:0x00ab, B:50:0x00ce, B:26:0x0054), top: B:101:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f0 A[Catch: Exception -> 0x0024, TryCatch #1 {Exception -> 0x0024, blocks: (B:6:0x0010, B:8:0x0014, B:11:0x0027, B:13:0x0037, B:15:0x003a, B:18:0x0040, B:20:0x0043, B:21:0x0045, B:23:0x004b, B:25:0x0051, B:27:0x0056, B:29:0x005a, B:31:0x005e, B:32:0x0096, B:34:0x009d, B:36:0x00a1, B:41:0x00af, B:37:0x00a4, B:42:0x00b4, B:44:0x00b8, B:45:0x00bf, B:47:0x00c3, B:49:0x00c7, B:51:0x00d0, B:53:0x00d6, B:55:0x00da, B:56:0x00dc, B:60:0x00ea, B:61:0x00ec, B:63:0x00f0, B:64:0x00f7, B:66:0x00fb, B:68:0x00ff, B:70:0x0108, B:57:0x00e1, B:59:0x00e5, B:69:0x0106, B:38:0x00a7, B:40:0x00ab, B:50:0x00ce, B:26:0x0054), top: B:101:0x0010 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m13501d() {
        TelephonyManager telephonyManager;
        TelephonyManager telephonyManager2;
        Executor executor;
        TelephonyManager telephonyManager3;
        TelephonyManager telephonyManager4;
        Executor executor2;
        this.f11412A = System.currentTimeMillis();
        if (this.f11426i) {
            boolean z11 = false;
            try {
                if (this.f11431n == null) {
                    this.f11431n = C3627p.m9139a(this.f11440x.getSystemService("telephony_subscription_service"));
                }
                int[] subscriptionIds = this.f11431n.getSubscriptionIds(0);
                int[] subscriptionIds2 = this.f11431n.getSubscriptionIds(1);
                int i11 = -1;
                int i12 = (subscriptionIds == null || subscriptionIds.length <= 0) ? -1 : subscriptionIds[0];
                if (subscriptionIds2 != null && subscriptionIds2.length > 0) {
                    i11 = subscriptionIds2[0];
                }
                if (SubscriptionManager.isValidSubscriptionId(i12) && SubscriptionManager.isValidSubscriptionId(i11)) {
                    this.f11414C = true;
                } else {
                    this.f11414C = false;
                }
                if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                    C4770g.m13755h().mo13688a("getCellInfo: subId0 = " + i12 + ", subId1 = " + i11 + ", mLastSubId0 = " + this.f11418G + ", mLastSubId1 = " + this.f11419H);
                }
                if (SubscriptionManager.isValidSubscriptionId(i12)) {
                    if (this.f11429l == null) {
                        telephonyManager3 = this.f11428k;
                    } else {
                        if (this.f11418G != i12) {
                            this.f11429l = null;
                            telephonyManager3 = this.f11428k;
                        }
                        if (this.f11438u == null) {
                            this.f11438u = new b();
                        }
                        telephonyManager4 = this.f11429l;
                        if (telephonyManager4 != null && (executor2 = this.f11435r) != null) {
                            telephonyManager4.requestCellInfoUpdate(executor2, this.f11438u);
                            z11 = true;
                        }
                    }
                    this.f11429l = telephonyManager3.createForSubscriptionId(i12);
                    if (this.f11438u == null) {
                    }
                    telephonyManager4 = this.f11429l;
                    if (telephonyManager4 != null) {
                        telephonyManager4.requestCellInfoUpdate(executor2, this.f11438u);
                        z11 = true;
                    }
                } else {
                    this.f11429l = null;
                }
                if (SubscriptionManager.isValidSubscriptionId(i11)) {
                    if (this.f11430m == null) {
                        telephonyManager = this.f11428k;
                    } else {
                        if (this.f11419H != i11) {
                            this.f11430m = null;
                            telephonyManager = this.f11428k;
                        }
                        if (this.f11439v == null) {
                            this.f11439v = new c();
                        }
                        telephonyManager2 = this.f11430m;
                        if (telephonyManager2 != null && (executor = this.f11435r) != null) {
                            telephonyManager2.requestCellInfoUpdate(executor, this.f11439v);
                            z11 = true;
                        }
                    }
                    this.f11430m = telephonyManager.createForSubscriptionId(i11);
                    if (this.f11439v == null) {
                    }
                    telephonyManager2 = this.f11430m;
                    if (telephonyManager2 != null) {
                        telephonyManager2.requestCellInfoUpdate(executor, this.f11439v);
                        z11 = true;
                    }
                } else {
                    this.f11430m = null;
                }
                this.f11418G = i12;
                this.f11419H = i11;
            } catch (Exception e11) {
                if (InterfaceC4759a.f11468c) {
                    e11.printStackTrace();
                }
            }
            if (!z11) {
            }
        } else {
            m13505e();
        }
        synchronized (this.f11420I) {
            try {
                try {
                    if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                        C4770g.m13755h().mo13688a("start waiting update to finish");
                    }
                    int i13 = this.f11423f;
                    if (i13 != 0) {
                        this.f11420I.wait(i13);
                    }
                } catch (InterruptedException e12) {
                    if (InterfaceC4759a.f11468c) {
                        e12.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    private void m13505e() {
        if (this.f11437t == null) {
            this.f11437t = new a();
        }
        Executor executor = this.f11435r;
        if (executor != null) {
            this.f11428k.requestCellInfoUpdate(executor, this.f11437t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public synchronized void m13508f() {
        CellLocation cellLocation;
        try {
            C4717a c4717aM13514a = m13514a(this.f11432o, this.f11428k);
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d && c4717aM13514a != null) {
                C4770g.m13755h().mo13688a("new cell api = " + m13507f(c4717aM13514a));
            }
            if (c4717aM13514a != null) {
                m13511g(c4717aM13514a);
            }
            int i11 = this.f11424g;
            if (i11 < 0 || Build.VERSION.SDK_INT <= i11) {
                if (c4717aM13514a == null || !c4717aM13514a.m13484b()) {
                    try {
                        cellLocation = this.f11428k.getCellLocation();
                    } catch (Throwable unused) {
                        cellLocation = null;
                    }
                    C4717a c4717aM13492a = cellLocation != null ? m13492a(cellLocation) : null;
                    if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d && c4717aM13492a != null) {
                        C4770g.m13755h().mo13688a(" old cell api = " + m13507f(c4717aM13492a));
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: g */
    private void m13511g(C4717a c4717a) throws IOException {
        C4717a c4717a2;
        C4717a c4717a3 = this.f11432o;
        if (c4717a.m13484b() && ((c4717a2 = this.f11432o) == null || !c4717a2.m13483a(c4717a) || m13519a(this.f11432o, c4717a))) {
            this.f11432o = c4717a;
        }
        if (c4717a.m13484b()) {
            if (c4717a3 == null || !c4717a3.m13483a(c4717a)) {
                if (!c4717a.m13484b()) {
                    List<C4717a> list = this.f11434q;
                    if (list != null) {
                        list.clear();
                        return;
                    }
                    return;
                }
                int size = this.f11434q.size();
                C4717a c4717a4 = size == 0 ? null : this.f11434q.get(size - 1);
                if (c4717a4 != null) {
                    long j11 = c4717a4.f11394b;
                    C4717a c4717a5 = this.f11432o;
                    if (j11 == c4717a5.f11394b && c4717a4.f11393a == c4717a5.f11393a) {
                        return;
                    }
                }
                this.f11434q.add(this.f11432o);
                if (this.f11434q.size() > 3) {
                    this.f11434q.remove(0);
                }
                if (this.f11427j) {
                    m13512h();
                }
                this.f11416E = false;
            }
        }
    }

    /* renamed from: b */
    public String m13521b(C4717a c4717a) {
        int i11;
        if (c4717a == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw=");
        stringBuffer.append(c4717a.f11401i);
        Locale locale = Locale.CHINA;
        stringBuffer.append(String.format(locale, "&cl=%d|%d|%d|%d&cl_s=%d", Integer.valueOf(c4717a.f11395c), Integer.valueOf(c4717a.f11396d), Integer.valueOf(c4717a.f11393a), Long.valueOf(c4717a.f11394b), Integer.valueOf(c4717a.f11400h)));
        if (c4717a.f11397e < Integer.MAX_VALUE && (i11 = c4717a.f11398f) < Integer.MAX_VALUE) {
            stringBuffer.append(String.format(locale, "&cdmall=%.6f|%.6f", Double.valueOf(i11 / 14400.0d), Double.valueOf(c4717a.f11397e / 14400.0d)));
        }
        stringBuffer.append("&cl_t=");
        stringBuffer.append(c4717a.f11399g);
        stringBuffer.append("&cl_api=");
        stringBuffer.append(c4717a.f11405m);
        stringBuffer.append("&clp=");
        stringBuffer.append(c4717a.f11404l);
        if (c4717a.f11408p != null) {
            stringBuffer.append("&clnrs=");
            stringBuffer.append(c4717a.f11408p);
        }
        if (Build.VERSION.SDK_INT >= 28 && c4717a.f11402j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs=");
            stringBuffer.append(c4717a.f11402j);
        }
        try {
            List<C4717a> list = this.f11434q;
            if (list != null && list.size() > 0) {
                int size = this.f11434q.size();
                stringBuffer.append("&clt=");
                for (int i12 = 0; i12 < size; i12++) {
                    C4717a c4717a2 = this.f11434q.get(i12);
                    if (c4717a2 != null) {
                        int i13 = c4717a2.f11395c;
                        if (i13 != c4717a.f11395c) {
                            stringBuffer.append(i13);
                        }
                        stringBuffer.append("|");
                        int i14 = c4717a2.f11396d;
                        if (i14 != c4717a.f11396d) {
                            stringBuffer.append(i14);
                        }
                        stringBuffer.append("|");
                        int i15 = c4717a2.f11393a;
                        if (i15 != c4717a.f11393a) {
                            stringBuffer.append(i15);
                        }
                        stringBuffer.append("|");
                        long j11 = c4717a2.f11394b;
                        if (j11 != c4717a.f11394b) {
                            stringBuffer.append(j11);
                        }
                        stringBuffer.append("|");
                        stringBuffer.append((System.currentTimeMillis() - c4717a2.f11399g) / 1000);
                        stringBuffer.append(";");
                    }
                }
            }
        } catch (Exception e11) {
            if (InterfaceC4759a.f11468c) {
                e11.printStackTrace();
            }
        }
        if (this.f11421a > 100) {
            this.f11421a = 0;
        }
        int i16 = this.f11421a + (f11410b << 8);
        boolean z11 = InterfaceC4759a.f11468c;
        if (z11 && InterfaceC4759a.f11469d) {
            C4770g.m13755h().mo13688a("sim state:" + this.f11421a + "," + i16);
        }
        stringBuffer.append("&cs=" + i16);
        String str = c4717a.f11406n;
        if (str != null) {
            stringBuffer.append(str);
        }
        if (z11 && InterfaceC4759a.f11469d) {
            C4770g.m13755h().mo13688a("cell sb.toString() = " + stringBuffer.toString());
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public boolean m13527c() {
        return this.f11416E;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C4717a m13491a(CellInfo cellInfo, C4717a c4717a, TelephonyManager telephonyManager) {
        char c11;
        boolean z11;
        int iIntValue;
        C4766e c4766eM13755h;
        StringBuilder sb2;
        String str;
        String networkOperator;
        int i11;
        CellIdentityNr cellIdentityNrM13558a;
        C4766e c4766eM13755h2;
        StringBuilder sb3;
        int i12 = Build.VERSION.SDK_INT;
        C4717a c4717a2 = new C4717a();
        if (cellInfo instanceof CellInfoGsm) {
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("CellInfoGsm");
            }
            c4717a2.f11395c = m13499d(cellIdentity.getMcc());
            c4717a2.f11396d = m13499d(cellIdentity.getMnc());
            c4717a2.f11393a = m13499d(cellIdentity.getLac());
            c4717a2.f11394b = m13499d(cellIdentity.getCid());
            c4717a2.f11401i = 'g';
            c4717a2.f11400h = cellInfoGsm.getCellSignalStrength().getAsuLevel();
            c4717a2.f11404l = 2;
            if (i12 >= 28) {
                c4717a2.f11402j = cellInfo.getCellConnectionStatus();
            }
            z11 = true;
            c11 = 2;
        } else {
            if (cellInfo instanceof CellInfoCdma) {
                CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                boolean z12 = InterfaceC4759a.f11468c;
                if (z12 && InterfaceC4759a.f11469d) {
                    C4770g.m13755h().mo13688a("CellInfoCdma");
                    C4766e c4766eM13755h3 = C4770g.m13755h();
                    StringBuilder sb4 = new StringBuilder();
                    c11 = 2;
                    sb4.append("lat = ");
                    sb4.append(cellIdentity2.getLatitude());
                    c4766eM13755h3.mo13688a(sb4.toString());
                    C4770g.m13755h().mo13688a("lon = " + cellIdentity2.getLongitude());
                } else {
                    c11 = 2;
                }
                c4717a2.f11397e = cellIdentity2.getLatitude();
                c4717a2.f11398f = cellIdentity2.getLongitude();
                c4717a2.f11396d = m13499d(cellIdentity2.getSystemId());
                c4717a2.f11393a = m13499d(cellIdentity2.getNetworkId());
                c4717a2.f11394b = m13499d(cellIdentity2.getBasestationId());
                c4717a2.f11401i = 'c';
                c4717a2.f11400h = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                c4717a2.f11404l = 1;
                if (i12 >= 28) {
                    c4717a2.f11402j = cellInfo.getCellConnectionStatus();
                }
                if (c4717a == null || (i11 = c4717a.f11395c) <= 0) {
                    try {
                        networkOperator = telephonyManager.getNetworkOperator();
                    } catch (Exception e11) {
                        if (InterfaceC4759a.f11468c) {
                            e11.printStackTrace();
                        }
                    }
                    if (networkOperator == null || networkOperator.length() <= 0 || networkOperator.length() < 3) {
                        iIntValue = -1;
                        if (iIntValue > 0) {
                            c4717a2.f11395c = iIntValue;
                            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                                c4766eM13755h = C4770g.m13755h();
                                sb2 = new StringBuilder();
                                str = "cdma set old mcc = ";
                                sb2.append(str);
                                sb2.append(c4717a2.f11395c);
                                c4766eM13755h.mo13688a(sb2.toString());
                            }
                        }
                    } else {
                        iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue();
                        if (iIntValue < 0) {
                        }
                        if (iIntValue > 0) {
                        }
                    }
                } else {
                    c4717a2.f11395c = i11;
                    if (z12 && InterfaceC4759a.f11469d) {
                        c4766eM13755h = C4770g.m13755h();
                        sb2 = new StringBuilder();
                        str = "cdma set old cellinfo mcc = ";
                        sb2.append(str);
                        sb2.append(c4717a2.f11395c);
                        c4766eM13755h.mo13688a(sb2.toString());
                    }
                }
            } else {
                c11 = 2;
                if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                    if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                        C4770g.m13755h().mo13688a("CellInfoLte");
                    }
                    c4717a2.f11395c = m13499d(cellIdentity3.getMcc());
                    c4717a2.f11396d = m13499d(cellIdentity3.getMnc());
                    c4717a2.f11393a = m13499d(cellIdentity3.getTac());
                    c4717a2.f11394b = m13499d(cellIdentity3.getCi());
                    c4717a2.f11401i = 'g';
                    c4717a2.f11400h = cellInfoLte.getCellSignalStrength().getAsuLevel();
                    c4717a2.f11404l = 3;
                    if (i12 >= 28) {
                        c4717a2.f11402j = cellInfo.getCellConnectionStatus();
                    }
                } else {
                    z11 = false;
                }
            }
            z11 = true;
        }
        if (!z11) {
            try {
                if (cellInfo instanceof CellInfoWcdma) {
                    CellIdentityWcdma cellIdentity4 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                    if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                        C4770g.m13755h().mo13688a("CellInfoWcdma");
                    }
                    c4717a2.f11395c = m13499d(cellIdentity4.getMcc());
                    c4717a2.f11396d = m13499d(cellIdentity4.getMnc());
                    c4717a2.f11393a = m13499d(cellIdentity4.getLac());
                    c4717a2.f11394b = m13499d(cellIdentity4.getCid());
                    c4717a2.f11401i = 'g';
                    c4717a2.f11400h = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getAsuLevel();
                    c4717a2.f11404l = 4;
                    if (Build.VERSION.SDK_INT >= 28) {
                        c4717a2.f11402j = cellInfo.getCellConnectionStatus();
                    }
                } else if (Build.VERSION.SDK_INT >= 29) {
                    if (C4753w.m13587a(cellInfo)) {
                        CellIdentityTdscdma cellIdentity5 = C4731g0.m13565a(cellInfo).getCellIdentity();
                        if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                            C4770g.m13755h().mo13688a("CellInfoTdscdma");
                        }
                        if (cellIdentity5.getMccString() != null) {
                            try {
                                c4717a2.f11395c = Integer.valueOf(cellIdentity5.getMccString()).intValue();
                            } catch (Throwable th2) {
                                if (InterfaceC4759a.f11468c) {
                                    th2.printStackTrace();
                                }
                            }
                        }
                        if (cellIdentity5.getMncString() != null) {
                            try {
                                c4717a2.f11396d = Integer.valueOf(cellIdentity5.getMncString()).intValue();
                            } catch (Throwable th3) {
                                if (InterfaceC4759a.f11468c) {
                                    th3.printStackTrace();
                                }
                            }
                        }
                        c4717a2.f11393a = m13499d(cellIdentity5.getLac());
                        c4717a2.f11394b = m13499d(cellIdentity5.getCid());
                        c4717a2.f11401i = 'g';
                        c4717a2.f11400h = C4731g0.m13565a(cellInfo).getCellSignalStrength().getAsuLevel();
                        c4717a2.f11404l = 5;
                        if (Build.VERSION.SDK_INT >= 28) {
                            c4717a2.f11402j = cellInfo.getCellConnectionStatus();
                        }
                    } else if (C4737j0.m13571a(cellInfo)) {
                        try {
                            cellIdentityNrM13558a = C4724d.m13558a(C4739k0.m13573a(cellInfo).getCellIdentity());
                            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                                C4770g.m13755h().mo13688a(" get cell nr = " + cellIdentityNrM13558a.toString());
                            }
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                            cellIdentityNrM13558a = null;
                        }
                        CellIdentityNr cellIdentityNr = cellIdentityNrM13558a;
                        if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                            C4770g.m13755h().mo13688a("CellInfoNr");
                        }
                        if (cellIdentityNr != null) {
                            if (cellIdentityNr.getMccString() != null) {
                                try {
                                    c4717a2.f11395c = Integer.valueOf(cellIdentityNr.getMccString()).intValue();
                                } catch (Throwable th5) {
                                    if (InterfaceC4759a.f11468c) {
                                        th5.printStackTrace();
                                    }
                                }
                            }
                            if (cellIdentityNr.getMncString() != null) {
                                try {
                                    c4717a2.f11396d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                } catch (Throwable th6) {
                                    if (InterfaceC4759a.f11468c) {
                                        th6.printStackTrace();
                                    }
                                }
                            }
                            int iM13499d = m13499d(cellIdentityNr.getTac());
                            c4717a2.f11393a = iM13499d;
                            if (iM13499d == -1) {
                                try {
                                    int iM13488a = m13488a(cellIdentityNr);
                                    if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                                        C4770g.m13755h().mo13688a(" get nrtac for huawei = " + iM13488a);
                                    }
                                    c4717a2.f11393a = m13499d(iM13488a);
                                } catch (Throwable th7) {
                                    if (InterfaceC4759a.f11468c) {
                                        th7.printStackTrace();
                                    }
                                }
                            }
                            if (c4717a2.f11393a == -1) {
                                try {
                                    int iM13496b = m13496b(cellIdentityNr.toString());
                                    if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                                        C4770g.m13755h().mo13688a(" get nrtac for samsung = " + iM13496b);
                                    }
                                    c4717a2.f11393a = m13499d(iM13496b);
                                } catch (Throwable th8) {
                                    if (InterfaceC4759a.f11468c) {
                                        th8.printStackTrace();
                                    }
                                }
                            }
                            int tac = cellIdentityNr.getTac();
                            if (c4717a2.f11393a == -1 && tac != Integer.MAX_VALUE) {
                                c4717a2.f11393a = tac;
                            }
                            if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                c4717a2.f11394b = cellIdentityNr.getNci();
                            }
                            c4717a2.f11401i = 'g';
                            c4717a2.f11404l = 6;
                            if (Build.VERSION.SDK_INT >= 28) {
                                c4717a2.f11402j = cellInfo.getCellConnectionStatus();
                            }
                            CellSignalStrengthNr cellSignalStrengthNrM13572a = C4738k.m13572a(C4739k0.m13573a(cellInfo).getCellSignalStrength());
                            c4717a2.f11400h = cellSignalStrengthNrM13572a.getAsuLevel();
                            if (c4717a2.m13484b()) {
                                Locale locale = Locale.US;
                                Integer numValueOf = Integer.valueOf(cellSignalStrengthNrM13572a.getCsiRsrp());
                                Integer numValueOf2 = Integer.valueOf(cellSignalStrengthNrM13572a.getCsiRsrq());
                                Integer numValueOf3 = Integer.valueOf(cellSignalStrengthNrM13572a.getCsiSinr());
                                Integer numValueOf4 = Integer.valueOf(cellSignalStrengthNrM13572a.getDbm());
                                Integer numValueOf5 = Integer.valueOf(cellSignalStrengthNrM13572a.getLevel());
                                Integer numValueOf6 = Integer.valueOf(cellSignalStrengthNrM13572a.getSsRsrp());
                                Integer numValueOf7 = Integer.valueOf(cellSignalStrengthNrM13572a.getSsRsrq());
                                Integer numValueOf8 = Integer.valueOf(cellSignalStrengthNrM13572a.getSsSinr());
                                Object[] objArr = new Object[8];
                                objArr[0] = numValueOf;
                                objArr[1] = numValueOf2;
                                objArr[c11] = numValueOf3;
                                objArr[3] = numValueOf4;
                                objArr[4] = numValueOf5;
                                objArr[5] = numValueOf6;
                                objArr[6] = numValueOf7;
                                objArr[7] = numValueOf8;
                                c4717a2.f11408p = String.format(locale, "%d|%d|%d|%d|%d|%d|%d|%d", objArr);
                            }
                        }
                    }
                }
            } catch (Exception e12) {
                if (InterfaceC4759a.f11468c) {
                    e12.printStackTrace();
                }
            }
        }
        if (cellInfo.isRegistered()) {
            c4717a2.f11403k = true;
        }
        try {
            if (i12 >= 30) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                boolean z13 = InterfaceC4759a.f11468c;
                if (z13 && InterfaceC4759a.f11469d) {
                    C4770g.m13755h().mo13688a("new cell delta1 time(ms) = " + SystemClock.elapsedRealtime());
                    C4770g.m13755h().mo13688a("new cell delta2 time(ms) = " + cellInfo.getTimestampMillis());
                    C4770g.m13755h().mo13688a("new cell delta3 time(ms) = " + jElapsedRealtime);
                }
                c4717a2.f11399g = System.currentTimeMillis() - jElapsedRealtime;
                if (z13) {
                    c4766eM13755h2 = C4770g.m13755h();
                    sb3 = new StringBuilder();
                    sb3.append("new cell time apilevel up 30 (ms) = ");
                    sb3.append(c4717a2.f11399g);
                    c4766eM13755h2.mo13688a(sb3.toString());
                }
            } else {
                long jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                boolean z14 = InterfaceC4759a.f11468c;
                if (z14 && InterfaceC4759a.f11469d) {
                    C4770g.m13755h().mo13688a("new cell delta1 time(ns) = " + SystemClock.elapsedRealtimeNanos());
                    C4770g.m13755h().mo13688a("new cell delta2 time(ns) = " + cellInfo.getTimeStamp());
                    C4770g.m13755h().mo13688a("new cell delta3 time(ms) = " + jElapsedRealtimeNanos);
                }
                c4717a2.f11399g = System.currentTimeMillis() - jElapsedRealtimeNanos;
                if (z14 && InterfaceC4759a.f11469d) {
                    c4766eM13755h2 = C4770g.m13755h();
                    sb3 = new StringBuilder();
                    sb3.append("new cell time(ms) = ");
                    sb3.append(c4717a2.f11399g);
                    c4766eM13755h2.mo13688a(sb3.toString());
                }
            }
        } catch (Error e13) {
            if (InterfaceC4759a.f11468c) {
                e13.printStackTrace();
            }
            c4717a2.f11399g = System.currentTimeMillis();
        }
        if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
            C4770g.m13755h().mo13688a("mcc = " + c4717a2.f11395c);
            C4770g.m13755h().mo13688a("mnc = " + c4717a2.f11396d);
            C4770g.m13755h().mo13688a("lac = " + c4717a2.f11393a);
            C4770g.m13755h().mo13688a("cid = " + c4717a2.f11394b);
            C4770g.m13755h().mo13688a("cs = " + c4717a2.f11402j);
        }
        return c4717a2;
    }

    /* renamed from: b */
    public void m13522b() {
        TelephonyManager telephonyManager;
        if (this.f11441y) {
            try {
                d dVar = this.f11436s;
                if (dVar != null && (telephonyManager = this.f11428k) != null) {
                    telephonyManager.listen(dVar, 0);
                }
                this.f11436s = null;
                this.f11428k = null;
                this.f11429l = null;
                this.f11430m = null;
                List<C4717a> list = this.f11434q;
                if (list != null) {
                    list.clear();
                    this.f11434q = null;
                }
                if (this.f11427j) {
                    m13512h();
                }
            } catch (Exception e11) {
                if (InterfaceC4759a.f11468c) {
                    e11.printStackTrace();
                }
            }
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("cell manager stop ...");
            }
            this.f11441y = false;
        }
    }

    /* renamed from: a */
    private C4717a m13492a(CellLocation cellLocation) {
        return m13493a(cellLocation, false);
    }

    /* renamed from: b */
    public void m13523b(int i11) {
        this.f11422e = i11;
    }

    /* renamed from: a */
    private C4717a m13493a(CellLocation cellLocation, boolean z11) throws IOException {
        int iIntValue;
        if (cellLocation == null || this.f11428k == null) {
            return null;
        }
        if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
            C4770g.m13755h().mo13688a("set cell info..");
        }
        C4717a c4717a = new C4717a();
        c4717a.f11405m = 1;
        if (z11) {
            c4717a.f11409q = true;
        }
        c4717a.f11399g = System.currentTimeMillis();
        try {
            String networkOperator = this.f11428k.getNetworkOperator();
            if (networkOperator != null && networkOperator.length() > 0) {
                if (networkOperator.length() >= 3) {
                    iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue();
                    c4717a.f11395c = iIntValue < 0 ? this.f11432o.f11395c : iIntValue;
                } else {
                    iIntValue = -1;
                }
                String strSubstring = networkOperator.substring(3);
                if (strSubstring != null) {
                    char[] charArray = strSubstring.toCharArray();
                    int i11 = 0;
                    while (i11 < charArray.length && Character.isDigit(charArray[i11])) {
                        i11++;
                    }
                    iIntValue = Integer.valueOf(strSubstring.substring(0, i11)).intValue();
                }
                if (iIntValue < 0) {
                    iIntValue = this.f11432o.f11396d;
                }
                c4717a.f11396d = iIntValue;
            }
            this.f11421a = this.f11428k.getSimState();
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("sim state:" + this.f11421a);
            }
        } catch (Exception e11) {
            if (InterfaceC4759a.f11468c) {
                e11.printStackTrace();
            }
            f11410b = 1;
        }
        if (cellLocation instanceof GsmCellLocation) {
            c4717a.f11393a = ((GsmCellLocation) cellLocation).getLac();
            c4717a.f11394b = r10.getCid();
            c4717a.f11401i = 'g';
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("bslocation mNetworkType = 'g'");
            }
        } else if (cellLocation instanceof CdmaCellLocation) {
            c4717a.f11401i = 'c';
            boolean z12 = InterfaceC4759a.f11468c;
            if (z12 && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("bslocation mNetworkType = 'c'");
            }
            if (f11411w == null) {
                try {
                    f11411w = Class.forName("android.telephony.cdma.CdmaCellLocation");
                } catch (Exception unused) {
                    f11411w = null;
                    return c4717a;
                }
            }
            Class<?> cls = f11411w;
            if (cls != null && cls.isInstance(cellLocation)) {
                try {
                    int systemId = ((CdmaCellLocation) cellLocation).getSystemId();
                    if (systemId < 0) {
                        systemId = this.f11432o.f11396d;
                    }
                    c4717a.f11396d = systemId;
                    c4717a.f11394b = ((CdmaCellLocation) cellLocation).getBaseStationId();
                    c4717a.f11393a = ((CdmaCellLocation) cellLocation).getNetworkId();
                    int baseStationLatitude = ((CdmaCellLocation) cellLocation).getBaseStationLatitude();
                    if (z12 && InterfaceC4759a.f11469d) {
                        C4770g.m13755h().mo13688a("bslocation lat " + (baseStationLatitude / 14400.0d));
                    }
                    if (baseStationLatitude < Integer.MAX_VALUE) {
                        c4717a.f11397e = baseStationLatitude;
                    }
                    int baseStationLongitude = ((CdmaCellLocation) cellLocation).getBaseStationLongitude();
                    if (z12 && InterfaceC4759a.f11469d) {
                        C4770g.m13755h().mo13688a("bslocation lon" + (baseStationLongitude / 14400.0d));
                    }
                    if (baseStationLongitude < Integer.MAX_VALUE) {
                        c4717a.f11398f = baseStationLongitude;
                    }
                } catch (Exception e12) {
                    if (InterfaceC4759a.f11468c) {
                        e12.printStackTrace();
                    }
                    f11410b = 3;
                    return c4717a;
                }
            }
        }
        m13511g(c4717a);
        return c4717a;
    }

    /* renamed from: b */
    public void m13524b(boolean z11) {
        this.f11427j = z11;
    }

    /* renamed from: a */
    public C4717a m13514a(C4717a c4717a, TelephonyManager telephonyManager) {
        try {
            this.f11421a = telephonyManager.getSimState();
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo == null || allCellInfo.size() <= 0) {
                if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                    C4770g.m13755h().mo13688a("getAllCellInfo=null");
                }
                return null;
            }
            C4717a c4717a2 = null;
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo.isRegistered()) {
                    boolean z11 = c4717a2 != null;
                    C4717a c4717aM13491a = m13491a(cellInfo, c4717a, telephonyManager);
                    if (c4717aM13491a != null) {
                        if (c4717aM13491a.m13484b()) {
                            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                                C4770g.m13755h().mo13688a(" cell res.isValid() = " + m13507f(c4717aM13491a));
                            }
                            if (z11 && c4717a2 != null) {
                                c4717a2.f11406n = m13504e(c4717aM13491a);
                                c4717a2.f11407o = m13507f(c4717aM13491a);
                            }
                        } else {
                            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                                C4770g.m13755h().mo13688a("res.isValid()");
                            }
                            c4717aM13491a = null;
                        }
                        if (c4717a2 == null) {
                            c4717a2 = c4717aM13491a;
                        }
                    }
                }
            }
            return c4717a2;
        } catch (Throwable th2) {
            if (InterfaceC4759a.f11468c) {
                th2.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    public String m13515a(C4717a c4717a) {
        try {
            String strM13500d = m13500d(c4717a);
            if (strM13500d == null || "".equals(strM13500d)) {
                return strM13500d;
            }
            "&nc=".equals(strM13500d);
            return strM13500d;
        } catch (Throwable th2) {
            th2.printStackTrace();
            if ("&nc=".equals("")) {
                return null;
            }
            return "";
        }
    }

    /* renamed from: a */
    public void m13516a(int i11) {
        this.f11423f = i11;
    }

    /* renamed from: a */
    public void m13517a(Context context) {
        d dVar;
        if (this.f11441y) {
            return;
        }
        this.f11440x = context;
        this.f11428k = (TelephonyManager) context.getSystemService("phone");
        this.f11434q = new LinkedList();
        if (Looper.myLooper() != null) {
            this.f11436s = new d();
        }
        if (this.f11417F == null) {
            this.f11417F = new Handler(Looper.getMainLooper());
        }
        if (this.f11427j) {
            m13510g();
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= this.f11422e) {
            if (this.f11435r == null) {
                this.f11435r = this.f11440x.getMainExecutor();
            }
            this.f11442z = C4760b.m13595a("android.telephony.TelephonyManager$CellInfoCallback");
            if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("isCellinfoCallbackExist = " + this.f11442z);
            }
        }
        TelephonyManager telephonyManager = this.f11428k;
        if (telephonyManager == null || (dVar = this.f11436s) == null) {
            return;
        }
        if (i11 < this.f11422e || !this.f11442z) {
            try {
                telephonyManager.listen(dVar, 1280);
            } catch (Exception unused) {
            }
        }
        if (InterfaceC4759a.f11468c && InterfaceC4759a.f11469d) {
            C4770g.m13755h().mo13688a("cell manager start...");
        }
        this.f11441y = true;
    }

    /* renamed from: a */
    public void m13518a(boolean z11) {
        this.f11426i = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m13519a(C4717a c4717a, C4717a c4717a2) {
        boolean z11;
        if (c4717a == null && c4717a2 == null) {
            return false;
        }
        if (c4717a != null && c4717a2 != null) {
            float fAbs = Math.abs(c4717a.f11400h - c4717a2.f11400h);
            int i11 = c4717a.f11400h;
            if (i11 == 0) {
                i11 = -1;
            }
            float f11 = fAbs / i11;
            boolean z12 = InterfaceC4759a.f11468c;
            if (z12 && InterfaceC4759a.f11469d) {
                C4770g.m13755h().mo13688a("cl-cache, str, old:" + c4717a.f11400h + " new:" + c4717a2.f11400h);
                C4766e c4766eM13755h = C4770g.m13755h();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("cl-cache, str, diffRate:");
                sb2.append(f11);
                c4766eM13755h.mo13688a(sb2.toString());
            }
            String str = c4717a.f11406n;
            if (str == null || c4717a2.f11406n == null) {
                z11 = false;
                if (z12 && InterfaceC4759a.f11469d) {
                    C4770g.m13755h().mo13688a("cl-cache, isStrengthChange2:" + z11);
                }
                if (f11 > this.f11425h && !z11) {
                    return false;
                }
            } else {
                if (Math.abs(Math.abs(r9 - m13489a(c4717a2.f11406n)) / (m13489a(str) != 0 ? r9 : -1)) > this.f11425h) {
                    z11 = true;
                }
                if (z12) {
                    C4770g.m13755h().mo13688a("cl-cache, isStrengthChange2:" + z11);
                }
                if (f11 > this.f11425h) {
                }
            }
        }
        return true;
    }
}
