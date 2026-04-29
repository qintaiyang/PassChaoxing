package com.baidu.location.p106f.p107a;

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
import cn.fly.verify.util.C3111p;
import com.baidu.location.p106f.C4191a;
import com.baidu.location.p106f.C4240e;
import com.baidu.location.p106f.C4244g;
import com.baidu.location.p106f.p108b.C4234b;
import com.baidu.location.p106f.p108b.InterfaceC4233a;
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
import p284n2.C6273f;

/* renamed from: com.baidu.location.f.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4192a implements InterfaceC4233a {

    /* renamed from: b */
    public static int f9683b;

    /* renamed from: w */
    private static Class<?> f9684w;

    /* renamed from: t */
    private a f9710t;

    /* renamed from: u */
    private b f9711u;

    /* renamed from: v */
    private c f9712v;

    /* renamed from: x */
    private Context f9713x;

    /* renamed from: e */
    private int f9695e = 30;

    /* renamed from: f */
    private int f9696f = 100;

    /* renamed from: g */
    private int f9697g = -1;

    /* renamed from: h */
    private float f9698h = 0.2f;

    /* renamed from: i */
    private boolean f9699i = true;

    /* renamed from: j */
    private boolean f9700j = false;

    /* renamed from: k */
    private TelephonyManager f9701k = null;

    /* renamed from: l */
    private TelephonyManager f9702l = null;

    /* renamed from: m */
    private TelephonyManager f9703m = null;

    /* renamed from: n */
    private SubscriptionManager f9704n = null;

    /* renamed from: o */
    private C4191a f9705o = new C4191a();

    /* renamed from: p */
    private C4191a f9706p = null;

    /* renamed from: q */
    private List<C4191a> f9707q = null;

    /* renamed from: r */
    private Executor f9708r = null;

    /* renamed from: s */
    private d f9709s = null;

    /* renamed from: y */
    private boolean f9714y = false;

    /* renamed from: a */
    public int f9694a = 0;

    /* renamed from: z */
    private boolean f9715z = false;

    /* renamed from: A */
    private long f9685A = 0;

    /* renamed from: B */
    private long f9686B = 0;

    /* renamed from: C */
    private boolean f9687C = false;

    /* renamed from: D */
    private boolean f9688D = true;

    /* renamed from: E */
    private boolean f9689E = false;

    /* renamed from: F */
    private Handler f9690F = null;

    /* renamed from: G */
    private int f9691G = -1;

    /* renamed from: H */
    private int f9692H = -1;

    /* renamed from: I */
    private final Object f9693I = new Object();

    /* renamed from: com.baidu.location.f.a.a$a */
    public class a extends TelephonyManager.CellInfoCallback {
        private a() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            if (!InterfaceC4233a.f9742d || C4244g.m10474h().mo10409a(list)) {
                C4192a.this.m10232i();
            }
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onError(int i9, Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("cell onError = " + i9);
            }
        }
    }

    /* renamed from: com.baidu.location.f.a.a$b */
    public class b extends TelephonyManager.CellInfoCallback {
        private b() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            boolean z9 = InterfaceC4233a.f9741c;
            if (z9 && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("onCellInfo");
            }
            if (list == null) {
                return;
            }
            boolean z10 = InterfaceC4233a.f9742d;
            if (!z10 || C4244g.m10474h().mo10409a(list)) {
                if (z9 && z10) {
                    C4244g.m10474h().mo10407a("request sim1 cellInfo");
                }
                if (C4192a.this.f9687C) {
                    C4192a.this.f9688D = !r4.f9688D;
                }
                if (!C4192a.this.f9687C || C4192a.this.f9688D) {
                    C4192a.this.m10232i();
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
            boolean z9 = InterfaceC4233a.f9742d;
            if (!z9 || C4244g.m10474h().mo10409a(list)) {
                if (InterfaceC4233a.f9741c && z9) {
                    C4244g.m10474h().mo10407a("request sim2 cellInfo");
                }
                if (C4192a.this.f9687C) {
                    C4192a.this.f9688D = !r3.f9688D;
                }
                if (!C4192a.this.f9687C || C4192a.this.f9688D) {
                    C4192a.this.m10232i();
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
            C4192a.this.f9690F.post(new Runnable() { // from class: com.baidu.location.f.a.a.d.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                            C4244g.m10474h().mo10407a("cell received cellinfo change");
                        }
                        C4192a.this.m10227f();
                    } catch (Exception e10) {
                        if (InterfaceC4233a.f9741c) {
                            e10.printStackTrace();
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            C4191a c4191a;
            int cdmaDbm;
            if (C4192a.this.f9705o != null) {
                if (C4192a.this.f9705o.f9674i != 'g') {
                    if (C4192a.this.f9705o.f9674i == 'c') {
                        c4191a = C4192a.this.f9705o;
                        cdmaDbm = signalStrength.getCdmaDbm();
                    }
                    if (InterfaceC4233a.f9741c || !InterfaceC4233a.f9742d) {
                    }
                    C4244g.m10474h().mo10407a("cell strength===== cell singal strength changed : " + C4192a.this.f9705o.f9673h);
                    return;
                }
                c4191a = C4192a.this.f9705o;
                cdmaDbm = signalStrength.getGsmSignalStrength();
                c4191a.f9673h = cdmaDbm;
                if (InterfaceC4233a.f9741c) {
                }
            }
        }
    }

    /* renamed from: com.baidu.location.f.a.a$e */
    public static class e {

        /* renamed from: a */
        private static C4192a f9722a = new C4192a();
    }

    /* renamed from: a */
    private static int m10207a(CellIdentityNr cellIdentityNr) {
        try {
            int iM10312a = C4234b.m10312a(cellIdentityNr, "getHwTac");
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a(" get hw tac = " + iM10312a);
            }
            return iM10312a;
        } catch (Throwable th) {
            if (!InterfaceC4233a.f9741c || !InterfaceC4233a.f9742d) {
                return -1;
            }
            C4244g.m10474h().mo10407a(" get hw tac exception !" + th);
            return -1;
        }
    }

    /* renamed from: b */
    private static int m10215b(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i9 = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    String strGroup = matcher.group(1);
                    if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                        C4244g.m10474h().mo10407a(" pasrse mnrtac = " + strGroup);
                    }
                    try {
                        i9 = Integer.parseInt(strGroup);
                    } catch (Throwable th) {
                        if (InterfaceC4233a.f9741c) {
                            th.printStackTrace();
                        }
                    }
                }
            }
            return i9;
        }
    }

    /* renamed from: d */
    private static int m10218d(int i9) {
        if (i9 == Integer.MAX_VALUE) {
            return -1;
        }
        return i9;
    }

    /* renamed from: c */
    public C4191a m10244c(int i9) {
        C4240e c4240eM10474h;
        String str;
        C4191a c4191a;
        if (this.f9701k != null) {
            try {
                m10227f();
                boolean z9 = InterfaceC4233a.f9741c;
                if (z9 && InterfaceC4233a.f9742d) {
                    C4244g.m10474h().mo10407a(" lastDiffTime = " + this.f9686B + ", diffTime = " + i9);
                }
                if (Build.VERSION.SDK_INT >= 29 && this.f9715z) {
                    if (i9 < Integer.MAX_VALUE) {
                        long j9 = i9;
                        if (j9 != this.f9686B) {
                            if (z9 && InterfaceC4233a.f9742d) {
                                c4240eM10474h = C4244g.m10474h();
                                str = "diff time is changed";
                                c4240eM10474h.mo10407a(str);
                            }
                            m10220d();
                        } else if (System.currentTimeMillis() - this.f9685A > j9) {
                            if (z9 && InterfaceC4233a.f9742d) {
                                c4240eM10474h = C4244g.m10474h();
                                str = " over diff time";
                                c4240eM10474h.mo10407a(str);
                            }
                            m10220d();
                        }
                    }
                    this.f9686B = i9;
                }
            } catch (Exception e10) {
                if (InterfaceC4233a.f9741c) {
                    e10.printStackTrace();
                }
            }
        }
        C4191a c4191a2 = this.f9705o;
        if (c4191a2 != null && c4191a2.m10206e()) {
            this.f9706p = null;
            this.f9706p = new C4191a(this.f9705o);
        }
        C4191a c4191a3 = this.f9705o;
        if (c4191a3 != null && c4191a3.m10205d() && (c4191a = this.f9706p) != null) {
            C4191a c4191a4 = this.f9705o;
            if (c4191a4.f9674i == 'g') {
                c4191a4.f9669d = c4191a.f9669d;
                c4191a4.f9668c = c4191a.f9668c;
            }
        }
        return this.f9705o;
    }

    /* renamed from: a */
    private int m10208a(String str) {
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
        } catch (Exception e10) {
            e10.printStackTrace();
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
    private String m10219d(C4191a c4191a) {
        C4191a c4191aM10210a;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = null;
        try {
            List<CellInfo> allCellInfo = this.f9701k.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                sb.append("&nc=");
                HashSet hashSet = new HashSet();
                long j9 = c4191a != null ? c4191a.f9672g : 0L;
                for (CellInfo cellInfo : allCellInfo) {
                    if (!cellInfo.isRegistered() && (c4191aM10210a = m10210a(cellInfo, this.f9705o, this.f9701k)) != null) {
                        if (c4191aM10210a.f9666a != -1 && c4191aM10210a.f9667b != -1) {
                            String str = c4191aM10210a.f9666a + "|" + c4191aM10210a.f9667b;
                            if (!hashSet.contains(str)) {
                                hashSet.add(str);
                                sb.append(c4191aM10210a.f9668c);
                                sb.append("|");
                                sb.append(c4191aM10210a.f9669d);
                                sb.append("|");
                                sb.append(c4191aM10210a.f9666a);
                                sb.append("|");
                                sb.append(c4191aM10210a.f9667b);
                                sb.append("|");
                                sb.append(c4191aM10210a.f9673h);
                                sb.append("|");
                                sb.append(c4191aM10210a.f9672g - j9);
                                sb.append(C6273f.f19308b);
                            }
                        }
                        if (Build.VERSION.SDK_INT > 28 && c4191aM10210a.f9677l == 6 && c4191aM10210a.f9681p != null && c4191aM10210a.m10203b()) {
                            if (sb2 == null) {
                                StringBuilder sb3 = new StringBuilder();
                                try {
                                    sb3.append("&ncnr=");
                                    sb2 = sb3;
                                } catch (Throwable th) {
                                    th = th;
                                    sb2 = sb3;
                                    if (InterfaceC4233a.f9741c) {
                                        th.printStackTrace();
                                    }
                                    if (sb2 != null) {
                                    }
                                }
                            }
                            sb2.append(m10226f(c4191aM10210a));
                            sb2.append("_");
                            sb2.append(c4191aM10210a.f9681p);
                            sb2.append(C6273f.f19308b);
                        }
                    }
                }
            } else if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("getAllCellInfo = null");
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (sb2 != null) {
            return sb.toString();
        }
        return sb.toString() + sb2.toString();
    }

    /* renamed from: e */
    private String m10223e(C4191a c4191a) {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw2=");
        stringBuffer.append(c4191a.f9674i);
        stringBuffer.append(String.format(Locale.CHINA, "&cl2=%d|%d|%d|%d&cl_s2=%d&clp2=%d&cl_t2=%d", Integer.valueOf(c4191a.f9668c), Integer.valueOf(c4191a.f9669d), Integer.valueOf(c4191a.f9666a), Long.valueOf(c4191a.f9667b), Integer.valueOf(c4191a.f9673h), Integer.valueOf(c4191a.f9677l), Long.valueOf(c4191a.f9672g)));
        if (c4191a.f9675j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs2=");
            stringBuffer.append(c4191a.f9675j);
        }
        if (c4191a.f9681p != null) {
            stringBuffer.append("&clnrs2=");
            stringBuffer.append(c4191a.f9681p);
        }
        return stringBuffer.toString();
    }

    /* renamed from: f */
    private String m10226f(C4191a c4191a) {
        return String.format(Locale.CHINA, "%d|%d|%d|%d", Integer.valueOf(c4191a.f9668c), Integer.valueOf(c4191a.f9669d), Integer.valueOf(c4191a.f9666a), Long.valueOf(c4191a.f9667b));
    }

    /* renamed from: g */
    private void m10229g() throws IOException {
        long j9;
        C4240e c4240eM10474h;
        String str;
        String strM10313a = C4234b.m10313a(this.f9713x);
        if (strM10313a == null) {
            return;
        }
        File file = new File(strM10313a + File.separator + "lcvif2.dat");
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                long j10 = 0;
                randomAccessFile.seek(0L);
                long j11 = randomAccessFile.readLong();
                if (System.currentTimeMillis() - j11 > 60000) {
                    if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                        C4244g.m10474h().mo10407a("cellbuffer System.currentTimeMillis() - time > 1 *60 *1000" + j11);
                    }
                    randomAccessFile.close();
                    file.delete();
                    return;
                }
                randomAccessFile.readInt();
                int i9 = 0;
                while (i9 < 3) {
                    long j12 = randomAccessFile.readLong();
                    int i10 = randomAccessFile.readInt();
                    int i11 = randomAccessFile.readInt();
                    int i12 = randomAccessFile.readInt();
                    long j13 = randomAccessFile.readLong();
                    int i13 = randomAccessFile.readInt();
                    boolean z9 = InterfaceC4233a.f9741c;
                    if (z9 && InterfaceC4233a.f9742d) {
                        j9 = j10;
                        C4244g.m10474h().mo10407a("cellbuffer cell info = " + j12 + " " + i10 + " " + i11 + " " + i12 + " " + j13 + " " + i13);
                    } else {
                        j9 = j10;
                    }
                    char c10 = i13 == 2 ? 'c' : i13 == 1 ? 'g' : (char) 0;
                    if (j12 != j9) {
                        C4191a c4191a = new C4191a(i12, j13, i10, i11, 0, c10, -1);
                        c4191a.f9672g = j12;
                        if (c4191a.m10203b()) {
                            this.f9689E = true;
                            this.f9707q.add(c4191a);
                        }
                        if (z9 && InterfaceC4233a.f9742d) {
                            c4240eM10474h = C4244g.m10474h();
                            str = "loc cell " + m10240b(c4191a);
                            c4240eM10474h.mo10407a(str);
                        }
                    } else if (z9 && InterfaceC4233a.f9742d) {
                        c4240eM10474h = C4244g.m10474h();
                        str = "loc cell time1 == 0";
                        c4240eM10474h.mo10407a(str);
                    }
                    i9++;
                    j10 = j9;
                }
                randomAccessFile.close();
            } catch (Exception e10) {
                if (InterfaceC4233a.f9741c) {
                    e10.printStackTrace();
                }
                file.delete();
            }
        }
    }

    /* renamed from: h */
    private void m10231h() throws IOException {
        List<C4191a> list = this.f9707q;
        if (list == null && this.f9706p == null) {
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("cellbuffer mTrackList == null");
                return;
            }
            return;
        }
        if (list == null && this.f9706p != null) {
            LinkedList linkedList = new LinkedList();
            this.f9707q = linkedList;
            linkedList.add(this.f9706p);
        }
        String strM10313a = C4234b.m10313a(this.f9713x);
        if (strM10313a == null || this.f9707q == null) {
            return;
        }
        File file = new File(strM10313a + File.separator + "lcvif2.dat");
        int size = this.f9707q.size();
        try {
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeLong(this.f9707q.get(size - 1).f9672g);
            randomAccessFile.writeInt(size);
            for (int i9 = 0; i9 < 3 - size; i9++) {
                randomAccessFile.writeLong(0L);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeLong(-1L);
                randomAccessFile.writeInt(2);
            }
            for (int i10 = 0; i10 < size; i10++) {
                randomAccessFile.writeLong(this.f9707q.get(i10).f9672g);
                randomAccessFile.writeInt(this.f9707q.get(i10).f9668c);
                randomAccessFile.writeInt(this.f9707q.get(i10).f9669d);
                randomAccessFile.writeInt(this.f9707q.get(i10).f9666a);
                randomAccessFile.writeLong(this.f9707q.get(i10).f9667b);
                if (this.f9707q.get(i10).f9674i == 'g') {
                    randomAccessFile.writeInt(1);
                } else if (this.f9707q.get(i10).f9674i == 'c') {
                    randomAccessFile.writeInt(2);
                } else {
                    randomAccessFile.writeInt(3);
                }
            }
            randomAccessFile.close();
        } catch (Exception e10) {
            if (InterfaceC4233a.f9741c) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m10232i() {
        this.f9690F.post(new Runnable() { // from class: com.baidu.location.f.a.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C4192a.this.m10227f();
                    synchronized (C4192a.this.f9693I) {
                        try {
                            C4192a.this.f9693I.notifyAll();
                            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                                C4244g.m10474h().mo10407a("update mCellInfo completed");
                            }
                        } finally {
                        }
                    }
                } catch (Exception e10) {
                    if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                        C4244g.m10474h().mo10407a("handleCellInfo error = " + e10);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: b */
    public C4191a m10239b(C4191a c4191a, TelephonyManager telephonyManager) {
        CellLocation cellLocation;
        C4191a c4191aM10233a = m10233a(c4191a, telephonyManager);
        if (Build.VERSION.SDK_INT <= 28 && (c4191aM10233a == null || !c4191aM10233a.m10203b())) {
            try {
                cellLocation = telephonyManager.getCellLocation();
            } catch (Throwable unused) {
                cellLocation = null;
            }
            if (cellLocation != null) {
                c4191aM10233a = m10211a(cellLocation);
            }
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d && c4191aM10233a != null) {
                C4244g.m10474h().mo10407a("main process: old cell api = " + m10226f(c4191aM10233a));
            }
        }
        return c4191aM10233a;
    }

    /* renamed from: c */
    public HashSet<String> m10245c(C4191a c4191a) {
        C4191a c4191aM10210a;
        StringBuilder sb;
        HashSet<String> hashSet = new HashSet<>();
        try {
            List<CellInfo> allCellInfo = this.f9701k.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                for (CellInfo cellInfo : allCellInfo) {
                    if (!cellInfo.isRegistered() && (c4191aM10210a = m10210a(cellInfo, this.f9705o, this.f9701k)) != null) {
                        int i9 = c4191aM10210a.f9666a;
                        String string = "";
                        if (i9 != -1 && c4191aM10210a.f9667b != -1) {
                            if (c4191a.f9666a != i9) {
                                sb = new StringBuilder();
                                sb.append(c4191aM10210a.f9666a);
                                sb.append("|");
                                sb.append(c4191aM10210a.f9667b);
                            } else {
                                sb = new StringBuilder();
                                sb.append(c4191aM10210a.f9667b);
                                sb.append("");
                            }
                            string = sb.toString();
                        }
                        hashSet.add(string);
                    }
                }
            } else if (InterfaceC4233a.f9741c) {
                Log.d("getAllCellInfo", "=null");
            }
            return hashSet;
        } catch (Exception e10) {
            e = e10;
            e.printStackTrace();
            return hashSet;
        } catch (NoSuchMethodError e11) {
            e = e11;
            e.printStackTrace();
            return hashSet;
        }
    }

    /* renamed from: a */
    public static C4192a m10209a() {
        return e.f9722a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8 A[Catch: Exception -> 0x0024, TryCatch #1 {Exception -> 0x0024, blocks: (B:6:0x0010, B:8:0x0014, B:11:0x0027, B:13:0x0037, B:15:0x003a, B:18:0x0040, B:20:0x0043, B:21:0x0045, B:23:0x004b, B:25:0x0051, B:27:0x0056, B:29:0x005a, B:31:0x005e, B:32:0x0096, B:34:0x009d, B:36:0x00a1, B:41:0x00af, B:37:0x00a4, B:42:0x00b4, B:44:0x00b8, B:45:0x00bf, B:47:0x00c3, B:49:0x00c7, B:51:0x00d0, B:53:0x00d6, B:55:0x00da, B:56:0x00dc, B:60:0x00ea, B:61:0x00ec, B:63:0x00f0, B:64:0x00f7, B:66:0x00fb, B:68:0x00ff, B:70:0x0108, B:57:0x00e1, B:59:0x00e5, B:69:0x0106, B:38:0x00a7, B:40:0x00ab, B:50:0x00ce, B:26:0x0054), top: B:101:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f0 A[Catch: Exception -> 0x0024, TryCatch #1 {Exception -> 0x0024, blocks: (B:6:0x0010, B:8:0x0014, B:11:0x0027, B:13:0x0037, B:15:0x003a, B:18:0x0040, B:20:0x0043, B:21:0x0045, B:23:0x004b, B:25:0x0051, B:27:0x0056, B:29:0x005a, B:31:0x005e, B:32:0x0096, B:34:0x009d, B:36:0x00a1, B:41:0x00af, B:37:0x00a4, B:42:0x00b4, B:44:0x00b8, B:45:0x00bf, B:47:0x00c3, B:49:0x00c7, B:51:0x00d0, B:53:0x00d6, B:55:0x00da, B:56:0x00dc, B:60:0x00ea, B:61:0x00ec, B:63:0x00f0, B:64:0x00f7, B:66:0x00fb, B:68:0x00ff, B:70:0x0108, B:57:0x00e1, B:59:0x00e5, B:69:0x0106, B:38:0x00a7, B:40:0x00ab, B:50:0x00ce, B:26:0x0054), top: B:101:0x0010 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m10220d() {
        TelephonyManager telephonyManager;
        TelephonyManager telephonyManager2;
        Executor executor;
        TelephonyManager telephonyManager3;
        TelephonyManager telephonyManager4;
        Executor executor2;
        this.f9685A = System.currentTimeMillis();
        if (this.f9699i) {
            boolean z9 = false;
            try {
                if (this.f9704n == null) {
                    this.f9704n = C3111p.m5848a(this.f9713x.getSystemService("telephony_subscription_service"));
                }
                int[] subscriptionIds = this.f9704n.getSubscriptionIds(0);
                int[] subscriptionIds2 = this.f9704n.getSubscriptionIds(1);
                int i9 = -1;
                int i10 = (subscriptionIds == null || subscriptionIds.length <= 0) ? -1 : subscriptionIds[0];
                if (subscriptionIds2 != null && subscriptionIds2.length > 0) {
                    i9 = subscriptionIds2[0];
                }
                if (SubscriptionManager.isValidSubscriptionId(i10) && SubscriptionManager.isValidSubscriptionId(i9)) {
                    this.f9687C = true;
                } else {
                    this.f9687C = false;
                }
                if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                    C4244g.m10474h().mo10407a("getCellInfo: subId0 = " + i10 + ", subId1 = " + i9 + ", mLastSubId0 = " + this.f9691G + ", mLastSubId1 = " + this.f9692H);
                }
                if (SubscriptionManager.isValidSubscriptionId(i10)) {
                    if (this.f9702l == null) {
                        telephonyManager3 = this.f9701k;
                    } else {
                        if (this.f9691G != i10) {
                            this.f9702l = null;
                            telephonyManager3 = this.f9701k;
                        }
                        if (this.f9711u == null) {
                            this.f9711u = new b();
                        }
                        telephonyManager4 = this.f9702l;
                        if (telephonyManager4 != null && (executor2 = this.f9708r) != null) {
                            telephonyManager4.requestCellInfoUpdate(executor2, this.f9711u);
                            z9 = true;
                        }
                    }
                    this.f9702l = telephonyManager3.createForSubscriptionId(i10);
                    if (this.f9711u == null) {
                    }
                    telephonyManager4 = this.f9702l;
                    if (telephonyManager4 != null) {
                        telephonyManager4.requestCellInfoUpdate(executor2, this.f9711u);
                        z9 = true;
                    }
                } else {
                    this.f9702l = null;
                }
                if (SubscriptionManager.isValidSubscriptionId(i9)) {
                    if (this.f9703m == null) {
                        telephonyManager = this.f9701k;
                    } else {
                        if (this.f9692H != i9) {
                            this.f9703m = null;
                            telephonyManager = this.f9701k;
                        }
                        if (this.f9712v == null) {
                            this.f9712v = new c();
                        }
                        telephonyManager2 = this.f9703m;
                        if (telephonyManager2 != null && (executor = this.f9708r) != null) {
                            telephonyManager2.requestCellInfoUpdate(executor, this.f9712v);
                            z9 = true;
                        }
                    }
                    this.f9703m = telephonyManager.createForSubscriptionId(i9);
                    if (this.f9712v == null) {
                    }
                    telephonyManager2 = this.f9703m;
                    if (telephonyManager2 != null) {
                        telephonyManager2.requestCellInfoUpdate(executor, this.f9712v);
                        z9 = true;
                    }
                } else {
                    this.f9703m = null;
                }
                this.f9691G = i10;
                this.f9692H = i9;
            } catch (Exception e10) {
                if (InterfaceC4233a.f9741c) {
                    e10.printStackTrace();
                }
            }
            if (!z9) {
            }
        } else {
            m10224e();
        }
        synchronized (this.f9693I) {
            try {
                try {
                    if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                        C4244g.m10474h().mo10407a("start waiting update to finish");
                    }
                    int i11 = this.f9696f;
                    if (i11 != 0) {
                        this.f9693I.wait(i11);
                    }
                } catch (InterruptedException e11) {
                    if (InterfaceC4233a.f9741c) {
                        e11.printStackTrace();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    private void m10224e() {
        if (this.f9710t == null) {
            this.f9710t = new a();
        }
        Executor executor = this.f9708r;
        if (executor != null) {
            this.f9701k.requestCellInfoUpdate(executor, this.f9710t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public synchronized void m10227f() {
        CellLocation cellLocation;
        try {
            C4191a c4191aM10233a = m10233a(this.f9705o, this.f9701k);
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d && c4191aM10233a != null) {
                C4244g.m10474h().mo10407a("new cell api = " + m10226f(c4191aM10233a));
            }
            if (c4191aM10233a != null) {
                m10230g(c4191aM10233a);
            }
            int i9 = this.f9697g;
            if (i9 < 0 || Build.VERSION.SDK_INT <= i9) {
                if (c4191aM10233a == null || !c4191aM10233a.m10203b()) {
                    try {
                        cellLocation = this.f9701k.getCellLocation();
                    } catch (Throwable unused) {
                        cellLocation = null;
                    }
                    C4191a c4191aM10211a = cellLocation != null ? m10211a(cellLocation) : null;
                    if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d && c4191aM10211a != null) {
                        C4244g.m10474h().mo10407a(" old cell api = " + m10226f(c4191aM10211a));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: g */
    private void m10230g(C4191a c4191a) throws IOException {
        C4191a c4191a2;
        C4191a c4191a3 = this.f9705o;
        if (c4191a.m10203b() && ((c4191a2 = this.f9705o) == null || !c4191a2.m10202a(c4191a) || m10238a(this.f9705o, c4191a))) {
            this.f9705o = c4191a;
        }
        if (c4191a.m10203b()) {
            if (c4191a3 == null || !c4191a3.m10202a(c4191a)) {
                if (!c4191a.m10203b()) {
                    List<C4191a> list = this.f9707q;
                    if (list != null) {
                        list.clear();
                        return;
                    }
                    return;
                }
                int size = this.f9707q.size();
                C4191a c4191a4 = size == 0 ? null : this.f9707q.get(size - 1);
                if (c4191a4 != null) {
                    long j9 = c4191a4.f9667b;
                    C4191a c4191a5 = this.f9705o;
                    if (j9 == c4191a5.f9667b && c4191a4.f9666a == c4191a5.f9666a) {
                        return;
                    }
                }
                this.f9707q.add(this.f9705o);
                if (this.f9707q.size() > 3) {
                    this.f9707q.remove(0);
                }
                if (this.f9700j) {
                    m10231h();
                }
                this.f9689E = false;
            }
        }
    }

    /* renamed from: b */
    public String m10240b(C4191a c4191a) {
        int i9;
        if (c4191a == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw=");
        stringBuffer.append(c4191a.f9674i);
        Locale locale = Locale.CHINA;
        stringBuffer.append(String.format(locale, "&cl=%d|%d|%d|%d&cl_s=%d", Integer.valueOf(c4191a.f9668c), Integer.valueOf(c4191a.f9669d), Integer.valueOf(c4191a.f9666a), Long.valueOf(c4191a.f9667b), Integer.valueOf(c4191a.f9673h)));
        if (c4191a.f9670e < Integer.MAX_VALUE && (i9 = c4191a.f9671f) < Integer.MAX_VALUE) {
            stringBuffer.append(String.format(locale, "&cdmall=%.6f|%.6f", Double.valueOf(i9 / 14400.0d), Double.valueOf(c4191a.f9670e / 14400.0d)));
        }
        stringBuffer.append("&cl_t=");
        stringBuffer.append(c4191a.f9672g);
        stringBuffer.append("&cl_api=");
        stringBuffer.append(c4191a.f9678m);
        stringBuffer.append("&clp=");
        stringBuffer.append(c4191a.f9677l);
        if (c4191a.f9681p != null) {
            stringBuffer.append("&clnrs=");
            stringBuffer.append(c4191a.f9681p);
        }
        if (Build.VERSION.SDK_INT >= 28 && c4191a.f9675j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs=");
            stringBuffer.append(c4191a.f9675j);
        }
        try {
            List<C4191a> list = this.f9707q;
            if (list != null && list.size() > 0) {
                int size = this.f9707q.size();
                stringBuffer.append("&clt=");
                for (int i10 = 0; i10 < size; i10++) {
                    C4191a c4191a2 = this.f9707q.get(i10);
                    if (c4191a2 != null) {
                        int i11 = c4191a2.f9668c;
                        if (i11 != c4191a.f9668c) {
                            stringBuffer.append(i11);
                        }
                        stringBuffer.append("|");
                        int i12 = c4191a2.f9669d;
                        if (i12 != c4191a.f9669d) {
                            stringBuffer.append(i12);
                        }
                        stringBuffer.append("|");
                        int i13 = c4191a2.f9666a;
                        if (i13 != c4191a.f9666a) {
                            stringBuffer.append(i13);
                        }
                        stringBuffer.append("|");
                        long j9 = c4191a2.f9667b;
                        if (j9 != c4191a.f9667b) {
                            stringBuffer.append(j9);
                        }
                        stringBuffer.append("|");
                        stringBuffer.append((System.currentTimeMillis() - c4191a2.f9672g) / 1000);
                        stringBuffer.append(C6273f.f19308b);
                    }
                }
            }
        } catch (Exception e10) {
            if (InterfaceC4233a.f9741c) {
                e10.printStackTrace();
            }
        }
        if (this.f9694a > 100) {
            this.f9694a = 0;
        }
        int i14 = this.f9694a + (f9683b << 8);
        boolean z9 = InterfaceC4233a.f9741c;
        if (z9 && InterfaceC4233a.f9742d) {
            C4244g.m10474h().mo10407a("sim state:" + this.f9694a + "," + i14);
        }
        stringBuffer.append("&cs=" + i14);
        String str = c4191a.f9679n;
        if (str != null) {
            stringBuffer.append(str);
        }
        if (z9 && InterfaceC4233a.f9742d) {
            C4244g.m10474h().mo10407a("cell sb.toString() = " + stringBuffer.toString());
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public boolean m10246c() {
        return this.f9689E;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C4191a m10210a(CellInfo cellInfo, C4191a c4191a, TelephonyManager telephonyManager) {
        char c10;
        boolean z9;
        int iIntValue;
        C4240e c4240eM10474h;
        StringBuilder sb;
        String str;
        String networkOperator;
        int i9;
        CellIdentityNr cellIdentityNrM10277a;
        C4240e c4240eM10474h2;
        StringBuilder sb2;
        int i10 = Build.VERSION.SDK_INT;
        C4191a c4191a2 = new C4191a();
        if (cellInfo instanceof CellInfoGsm) {
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("CellInfoGsm");
            }
            c4191a2.f9668c = m10218d(cellIdentity.getMcc());
            c4191a2.f9669d = m10218d(cellIdentity.getMnc());
            c4191a2.f9666a = m10218d(cellIdentity.getLac());
            c4191a2.f9667b = m10218d(cellIdentity.getCid());
            c4191a2.f9674i = 'g';
            c4191a2.f9673h = cellInfoGsm.getCellSignalStrength().getAsuLevel();
            c4191a2.f9677l = 2;
            if (i10 >= 28) {
                c4191a2.f9675j = cellInfo.getCellConnectionStatus();
            }
            z9 = true;
            c10 = 2;
        } else {
            if (cellInfo instanceof CellInfoCdma) {
                CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                boolean z10 = InterfaceC4233a.f9741c;
                if (z10 && InterfaceC4233a.f9742d) {
                    C4244g.m10474h().mo10407a("CellInfoCdma");
                    C4240e c4240eM10474h3 = C4244g.m10474h();
                    StringBuilder sb3 = new StringBuilder();
                    c10 = 2;
                    sb3.append("lat = ");
                    sb3.append(cellIdentity2.getLatitude());
                    c4240eM10474h3.mo10407a(sb3.toString());
                    C4244g.m10474h().mo10407a("lon = " + cellIdentity2.getLongitude());
                } else {
                    c10 = 2;
                }
                c4191a2.f9670e = cellIdentity2.getLatitude();
                c4191a2.f9671f = cellIdentity2.getLongitude();
                c4191a2.f9669d = m10218d(cellIdentity2.getSystemId());
                c4191a2.f9666a = m10218d(cellIdentity2.getNetworkId());
                c4191a2.f9667b = m10218d(cellIdentity2.getBasestationId());
                c4191a2.f9674i = 'c';
                c4191a2.f9673h = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                c4191a2.f9677l = 1;
                if (i10 >= 28) {
                    c4191a2.f9675j = cellInfo.getCellConnectionStatus();
                }
                if (c4191a == null || (i9 = c4191a.f9668c) <= 0) {
                    try {
                        networkOperator = telephonyManager.getNetworkOperator();
                    } catch (Exception e10) {
                        if (InterfaceC4233a.f9741c) {
                            e10.printStackTrace();
                        }
                    }
                    if (networkOperator == null || networkOperator.length() <= 0 || networkOperator.length() < 3) {
                        iIntValue = -1;
                        if (iIntValue > 0) {
                            c4191a2.f9668c = iIntValue;
                            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                                c4240eM10474h = C4244g.m10474h();
                                sb = new StringBuilder();
                                str = "cdma set old mcc = ";
                                sb.append(str);
                                sb.append(c4191a2.f9668c);
                                c4240eM10474h.mo10407a(sb.toString());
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
                    c4191a2.f9668c = i9;
                    if (z10 && InterfaceC4233a.f9742d) {
                        c4240eM10474h = C4244g.m10474h();
                        sb = new StringBuilder();
                        str = "cdma set old cellinfo mcc = ";
                        sb.append(str);
                        sb.append(c4191a2.f9668c);
                        c4240eM10474h.mo10407a(sb.toString());
                    }
                }
            } else {
                c10 = 2;
                if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                    if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                        C4244g.m10474h().mo10407a("CellInfoLte");
                    }
                    c4191a2.f9668c = m10218d(cellIdentity3.getMcc());
                    c4191a2.f9669d = m10218d(cellIdentity3.getMnc());
                    c4191a2.f9666a = m10218d(cellIdentity3.getTac());
                    c4191a2.f9667b = m10218d(cellIdentity3.getCi());
                    c4191a2.f9674i = 'g';
                    c4191a2.f9673h = cellInfoLte.getCellSignalStrength().getAsuLevel();
                    c4191a2.f9677l = 3;
                    if (i10 >= 28) {
                        c4191a2.f9675j = cellInfo.getCellConnectionStatus();
                    }
                } else {
                    z9 = false;
                }
            }
            z9 = true;
        }
        if (!z9) {
            try {
                if (cellInfo instanceof CellInfoWcdma) {
                    CellIdentityWcdma cellIdentity4 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                    if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                        C4244g.m10474h().mo10407a("CellInfoWcdma");
                    }
                    c4191a2.f9668c = m10218d(cellIdentity4.getMcc());
                    c4191a2.f9669d = m10218d(cellIdentity4.getMnc());
                    c4191a2.f9666a = m10218d(cellIdentity4.getLac());
                    c4191a2.f9667b = m10218d(cellIdentity4.getCid());
                    c4191a2.f9674i = 'g';
                    c4191a2.f9673h = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getAsuLevel();
                    c4191a2.f9677l = 4;
                    if (Build.VERSION.SDK_INT >= 28) {
                        c4191a2.f9675j = cellInfo.getCellConnectionStatus();
                    }
                } else if (Build.VERSION.SDK_INT >= 29) {
                    if (C4227w.m10306a(cellInfo)) {
                        CellIdentityTdscdma cellIdentity5 = C4205g0.m10284a(cellInfo).getCellIdentity();
                        if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                            C4244g.m10474h().mo10407a("CellInfoTdscdma");
                        }
                        if (cellIdentity5.getMccString() != null) {
                            try {
                                c4191a2.f9668c = Integer.valueOf(cellIdentity5.getMccString()).intValue();
                            } catch (Throwable th) {
                                if (InterfaceC4233a.f9741c) {
                                    th.printStackTrace();
                                }
                            }
                        }
                        if (cellIdentity5.getMncString() != null) {
                            try {
                                c4191a2.f9669d = Integer.valueOf(cellIdentity5.getMncString()).intValue();
                            } catch (Throwable th2) {
                                if (InterfaceC4233a.f9741c) {
                                    th2.printStackTrace();
                                }
                            }
                        }
                        c4191a2.f9666a = m10218d(cellIdentity5.getLac());
                        c4191a2.f9667b = m10218d(cellIdentity5.getCid());
                        c4191a2.f9674i = 'g';
                        c4191a2.f9673h = C4205g0.m10284a(cellInfo).getCellSignalStrength().getAsuLevel();
                        c4191a2.f9677l = 5;
                        if (Build.VERSION.SDK_INT >= 28) {
                            c4191a2.f9675j = cellInfo.getCellConnectionStatus();
                        }
                    } else if (C4211j0.m10290a(cellInfo)) {
                        try {
                            cellIdentityNrM10277a = C4198d.m10277a(C4213k0.m10292a(cellInfo).getCellIdentity());
                            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                                C4244g.m10474h().mo10407a(" get cell nr = " + cellIdentityNrM10277a.toString());
                            }
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                            cellIdentityNrM10277a = null;
                        }
                        CellIdentityNr cellIdentityNr = cellIdentityNrM10277a;
                        if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                            C4244g.m10474h().mo10407a("CellInfoNr");
                        }
                        if (cellIdentityNr != null) {
                            if (cellIdentityNr.getMccString() != null) {
                                try {
                                    c4191a2.f9668c = Integer.valueOf(cellIdentityNr.getMccString()).intValue();
                                } catch (Throwable th4) {
                                    if (InterfaceC4233a.f9741c) {
                                        th4.printStackTrace();
                                    }
                                }
                            }
                            if (cellIdentityNr.getMncString() != null) {
                                try {
                                    c4191a2.f9669d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                } catch (Throwable th5) {
                                    if (InterfaceC4233a.f9741c) {
                                        th5.printStackTrace();
                                    }
                                }
                            }
                            int iM10218d = m10218d(cellIdentityNr.getTac());
                            c4191a2.f9666a = iM10218d;
                            if (iM10218d == -1) {
                                try {
                                    int iM10207a = m10207a(cellIdentityNr);
                                    if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                                        C4244g.m10474h().mo10407a(" get nrtac for huawei = " + iM10207a);
                                    }
                                    c4191a2.f9666a = m10218d(iM10207a);
                                } catch (Throwable th6) {
                                    if (InterfaceC4233a.f9741c) {
                                        th6.printStackTrace();
                                    }
                                }
                            }
                            if (c4191a2.f9666a == -1) {
                                try {
                                    int iM10215b = m10215b(cellIdentityNr.toString());
                                    if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                                        C4244g.m10474h().mo10407a(" get nrtac for samsung = " + iM10215b);
                                    }
                                    c4191a2.f9666a = m10218d(iM10215b);
                                } catch (Throwable th7) {
                                    if (InterfaceC4233a.f9741c) {
                                        th7.printStackTrace();
                                    }
                                }
                            }
                            int tac = cellIdentityNr.getTac();
                            if (c4191a2.f9666a == -1 && tac != Integer.MAX_VALUE) {
                                c4191a2.f9666a = tac;
                            }
                            if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                c4191a2.f9667b = cellIdentityNr.getNci();
                            }
                            c4191a2.f9674i = 'g';
                            c4191a2.f9677l = 6;
                            if (Build.VERSION.SDK_INT >= 28) {
                                c4191a2.f9675j = cellInfo.getCellConnectionStatus();
                            }
                            CellSignalStrengthNr cellSignalStrengthNrM10291a = C4212k.m10291a(C4213k0.m10292a(cellInfo).getCellSignalStrength());
                            c4191a2.f9673h = cellSignalStrengthNrM10291a.getAsuLevel();
                            if (c4191a2.m10203b()) {
                                Locale locale = Locale.US;
                                Integer numValueOf = Integer.valueOf(cellSignalStrengthNrM10291a.getCsiRsrp());
                                Integer numValueOf2 = Integer.valueOf(cellSignalStrengthNrM10291a.getCsiRsrq());
                                Integer numValueOf3 = Integer.valueOf(cellSignalStrengthNrM10291a.getCsiSinr());
                                Integer numValueOf4 = Integer.valueOf(cellSignalStrengthNrM10291a.getDbm());
                                Integer numValueOf5 = Integer.valueOf(cellSignalStrengthNrM10291a.getLevel());
                                Integer numValueOf6 = Integer.valueOf(cellSignalStrengthNrM10291a.getSsRsrp());
                                Integer numValueOf7 = Integer.valueOf(cellSignalStrengthNrM10291a.getSsRsrq());
                                Integer numValueOf8 = Integer.valueOf(cellSignalStrengthNrM10291a.getSsSinr());
                                Object[] objArr = new Object[8];
                                objArr[0] = numValueOf;
                                objArr[1] = numValueOf2;
                                objArr[c10] = numValueOf3;
                                objArr[3] = numValueOf4;
                                objArr[4] = numValueOf5;
                                objArr[5] = numValueOf6;
                                objArr[6] = numValueOf7;
                                objArr[7] = numValueOf8;
                                c4191a2.f9681p = String.format(locale, "%d|%d|%d|%d|%d|%d|%d|%d", objArr);
                            }
                        }
                    }
                }
            } catch (Exception e11) {
                if (InterfaceC4233a.f9741c) {
                    e11.printStackTrace();
                }
            }
        }
        if (cellInfo.isRegistered()) {
            c4191a2.f9676k = true;
        }
        try {
            if (i10 >= 30) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                boolean z11 = InterfaceC4233a.f9741c;
                if (z11 && InterfaceC4233a.f9742d) {
                    C4244g.m10474h().mo10407a("new cell delta1 time(ms) = " + SystemClock.elapsedRealtime());
                    C4244g.m10474h().mo10407a("new cell delta2 time(ms) = " + cellInfo.getTimestampMillis());
                    C4244g.m10474h().mo10407a("new cell delta3 time(ms) = " + jElapsedRealtime);
                }
                c4191a2.f9672g = System.currentTimeMillis() - jElapsedRealtime;
                if (z11) {
                    c4240eM10474h2 = C4244g.m10474h();
                    sb2 = new StringBuilder();
                    sb2.append("new cell time apilevel up 30 (ms) = ");
                    sb2.append(c4191a2.f9672g);
                    c4240eM10474h2.mo10407a(sb2.toString());
                }
            } else {
                long jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                boolean z12 = InterfaceC4233a.f9741c;
                if (z12 && InterfaceC4233a.f9742d) {
                    C4244g.m10474h().mo10407a("new cell delta1 time(ns) = " + SystemClock.elapsedRealtimeNanos());
                    C4244g.m10474h().mo10407a("new cell delta2 time(ns) = " + cellInfo.getTimeStamp());
                    C4244g.m10474h().mo10407a("new cell delta3 time(ms) = " + jElapsedRealtimeNanos);
                }
                c4191a2.f9672g = System.currentTimeMillis() - jElapsedRealtimeNanos;
                if (z12 && InterfaceC4233a.f9742d) {
                    c4240eM10474h2 = C4244g.m10474h();
                    sb2 = new StringBuilder();
                    sb2.append("new cell time(ms) = ");
                    sb2.append(c4191a2.f9672g);
                    c4240eM10474h2.mo10407a(sb2.toString());
                }
            }
        } catch (Error e12) {
            if (InterfaceC4233a.f9741c) {
                e12.printStackTrace();
            }
            c4191a2.f9672g = System.currentTimeMillis();
        }
        if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
            C4244g.m10474h().mo10407a("mcc = " + c4191a2.f9668c);
            C4244g.m10474h().mo10407a("mnc = " + c4191a2.f9669d);
            C4244g.m10474h().mo10407a("lac = " + c4191a2.f9666a);
            C4244g.m10474h().mo10407a("cid = " + c4191a2.f9667b);
            C4244g.m10474h().mo10407a("cs = " + c4191a2.f9675j);
        }
        return c4191a2;
    }

    /* renamed from: b */
    public void m10241b() {
        TelephonyManager telephonyManager;
        if (this.f9714y) {
            try {
                d dVar = this.f9709s;
                if (dVar != null && (telephonyManager = this.f9701k) != null) {
                    telephonyManager.listen(dVar, 0);
                }
                this.f9709s = null;
                this.f9701k = null;
                this.f9702l = null;
                this.f9703m = null;
                List<C4191a> list = this.f9707q;
                if (list != null) {
                    list.clear();
                    this.f9707q = null;
                }
                if (this.f9700j) {
                    m10231h();
                }
            } catch (Exception e10) {
                if (InterfaceC4233a.f9741c) {
                    e10.printStackTrace();
                }
            }
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("cell manager stop ...");
            }
            this.f9714y = false;
        }
    }

    /* renamed from: a */
    private C4191a m10211a(CellLocation cellLocation) {
        return m10212a(cellLocation, false);
    }

    /* renamed from: b */
    public void m10242b(int i9) {
        this.f9695e = i9;
    }

    /* renamed from: a */
    private C4191a m10212a(CellLocation cellLocation, boolean z9) throws IOException {
        int iIntValue;
        if (cellLocation == null || this.f9701k == null) {
            return null;
        }
        if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
            C4244g.m10474h().mo10407a("set cell info..");
        }
        C4191a c4191a = new C4191a();
        c4191a.f9678m = 1;
        if (z9) {
            c4191a.f9682q = true;
        }
        c4191a.f9672g = System.currentTimeMillis();
        try {
            String networkOperator = this.f9701k.getNetworkOperator();
            if (networkOperator != null && networkOperator.length() > 0) {
                if (networkOperator.length() >= 3) {
                    iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue();
                    c4191a.f9668c = iIntValue < 0 ? this.f9705o.f9668c : iIntValue;
                } else {
                    iIntValue = -1;
                }
                String strSubstring = networkOperator.substring(3);
                if (strSubstring != null) {
                    char[] charArray = strSubstring.toCharArray();
                    int i9 = 0;
                    while (i9 < charArray.length && Character.isDigit(charArray[i9])) {
                        i9++;
                    }
                    iIntValue = Integer.valueOf(strSubstring.substring(0, i9)).intValue();
                }
                if (iIntValue < 0) {
                    iIntValue = this.f9705o.f9669d;
                }
                c4191a.f9669d = iIntValue;
            }
            this.f9694a = this.f9701k.getSimState();
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("sim state:" + this.f9694a);
            }
        } catch (Exception e10) {
            if (InterfaceC4233a.f9741c) {
                e10.printStackTrace();
            }
            f9683b = 1;
        }
        if (cellLocation instanceof GsmCellLocation) {
            c4191a.f9666a = ((GsmCellLocation) cellLocation).getLac();
            c4191a.f9667b = r10.getCid();
            c4191a.f9674i = 'g';
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("bslocation mNetworkType = 'g'");
            }
        } else if (cellLocation instanceof CdmaCellLocation) {
            c4191a.f9674i = 'c';
            boolean z10 = InterfaceC4233a.f9741c;
            if (z10 && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("bslocation mNetworkType = 'c'");
            }
            if (f9684w == null) {
                try {
                    f9684w = Class.forName("android.telephony.cdma.CdmaCellLocation");
                } catch (Exception unused) {
                    f9684w = null;
                    return c4191a;
                }
            }
            Class<?> cls = f9684w;
            if (cls != null && cls.isInstance(cellLocation)) {
                try {
                    int systemId = ((CdmaCellLocation) cellLocation).getSystemId();
                    if (systemId < 0) {
                        systemId = this.f9705o.f9669d;
                    }
                    c4191a.f9669d = systemId;
                    c4191a.f9667b = ((CdmaCellLocation) cellLocation).getBaseStationId();
                    c4191a.f9666a = ((CdmaCellLocation) cellLocation).getNetworkId();
                    int baseStationLatitude = ((CdmaCellLocation) cellLocation).getBaseStationLatitude();
                    if (z10 && InterfaceC4233a.f9742d) {
                        C4244g.m10474h().mo10407a("bslocation lat " + (baseStationLatitude / 14400.0d));
                    }
                    if (baseStationLatitude < Integer.MAX_VALUE) {
                        c4191a.f9670e = baseStationLatitude;
                    }
                    int baseStationLongitude = ((CdmaCellLocation) cellLocation).getBaseStationLongitude();
                    if (z10 && InterfaceC4233a.f9742d) {
                        C4244g.m10474h().mo10407a("bslocation lon" + (baseStationLongitude / 14400.0d));
                    }
                    if (baseStationLongitude < Integer.MAX_VALUE) {
                        c4191a.f9671f = baseStationLongitude;
                    }
                } catch (Exception e11) {
                    if (InterfaceC4233a.f9741c) {
                        e11.printStackTrace();
                    }
                    f9683b = 3;
                    return c4191a;
                }
            }
        }
        m10230g(c4191a);
        return c4191a;
    }

    /* renamed from: b */
    public void m10243b(boolean z9) {
        this.f9700j = z9;
    }

    /* renamed from: a */
    public C4191a m10233a(C4191a c4191a, TelephonyManager telephonyManager) {
        try {
            this.f9694a = telephonyManager.getSimState();
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo == null || allCellInfo.size() <= 0) {
                if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                    C4244g.m10474h().mo10407a("getAllCellInfo=null");
                }
                return null;
            }
            C4191a c4191a2 = null;
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo.isRegistered()) {
                    boolean z9 = c4191a2 != null;
                    C4191a c4191aM10210a = m10210a(cellInfo, c4191a, telephonyManager);
                    if (c4191aM10210a != null) {
                        if (c4191aM10210a.m10203b()) {
                            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                                C4244g.m10474h().mo10407a(" cell res.isValid() = " + m10226f(c4191aM10210a));
                            }
                            if (z9 && c4191a2 != null) {
                                c4191a2.f9679n = m10223e(c4191aM10210a);
                                c4191a2.f9680o = m10226f(c4191aM10210a);
                            }
                        } else {
                            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                                C4244g.m10474h().mo10407a("res.isValid()");
                            }
                            c4191aM10210a = null;
                        }
                        if (c4191a2 == null) {
                            c4191a2 = c4191aM10210a;
                        }
                    }
                }
            }
            return c4191a2;
        } catch (Throwable th) {
            if (InterfaceC4233a.f9741c) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    public String m10234a(C4191a c4191a) {
        try {
            String strM10219d = m10219d(c4191a);
            if (strM10219d == null || "".equals(strM10219d)) {
                return strM10219d;
            }
            "&nc=".equals(strM10219d);
            return strM10219d;
        } catch (Throwable th) {
            th.printStackTrace();
            if ("&nc=".equals("")) {
                return null;
            }
            return "";
        }
    }

    /* renamed from: a */
    public void m10235a(int i9) {
        this.f9696f = i9;
    }

    /* renamed from: a */
    public void m10236a(Context context) {
        d dVar;
        if (this.f9714y) {
            return;
        }
        this.f9713x = context;
        this.f9701k = (TelephonyManager) context.getSystemService("phone");
        this.f9707q = new LinkedList();
        if (Looper.myLooper() != null) {
            this.f9709s = new d();
        }
        if (this.f9690F == null) {
            this.f9690F = new Handler(Looper.getMainLooper());
        }
        if (this.f9700j) {
            m10229g();
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= this.f9695e) {
            if (this.f9708r == null) {
                this.f9708r = this.f9713x.getMainExecutor();
            }
            this.f9715z = C4234b.m10314a("android.telephony.TelephonyManager$CellInfoCallback");
            if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("isCellinfoCallbackExist = " + this.f9715z);
            }
        }
        TelephonyManager telephonyManager = this.f9701k;
        if (telephonyManager == null || (dVar = this.f9709s) == null) {
            return;
        }
        if (i9 < this.f9695e || !this.f9715z) {
            try {
                telephonyManager.listen(dVar, 1280);
            } catch (Exception unused) {
            }
        }
        if (InterfaceC4233a.f9741c && InterfaceC4233a.f9742d) {
            C4244g.m10474h().mo10407a("cell manager start...");
        }
        this.f9714y = true;
    }

    /* renamed from: a */
    public void m10237a(boolean z9) {
        this.f9699i = z9;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m10238a(C4191a c4191a, C4191a c4191a2) {
        boolean z9;
        if (c4191a == null && c4191a2 == null) {
            return false;
        }
        if (c4191a != null && c4191a2 != null) {
            float fAbs = Math.abs(c4191a.f9673h - c4191a2.f9673h);
            int i9 = c4191a.f9673h;
            if (i9 == 0) {
                i9 = -1;
            }
            float f10 = fAbs / i9;
            boolean z10 = InterfaceC4233a.f9741c;
            if (z10 && InterfaceC4233a.f9742d) {
                C4244g.m10474h().mo10407a("cl-cache, str, old:" + c4191a.f9673h + " new:" + c4191a2.f9673h);
                C4240e c4240eM10474h = C4244g.m10474h();
                StringBuilder sb = new StringBuilder();
                sb.append("cl-cache, str, diffRate:");
                sb.append(f10);
                c4240eM10474h.mo10407a(sb.toString());
            }
            String str = c4191a.f9679n;
            if (str == null || c4191a2.f9679n == null) {
                z9 = false;
                if (z10 && InterfaceC4233a.f9742d) {
                    C4244g.m10474h().mo10407a("cl-cache, isStrengthChange2:" + z9);
                }
                if (f10 > this.f9698h && !z9) {
                    return false;
                }
            } else {
                if (Math.abs(Math.abs(r9 - m10208a(c4191a2.f9679n)) / (m10208a(str) != 0 ? r9 : -1)) > this.f9698h) {
                    z9 = true;
                }
                if (z10) {
                    C4244g.m10474h().mo10407a("cl-cache, isStrengthChange2:" + z9);
                }
                if (f10 > this.f9698h) {
                }
            }
        }
        return true;
    }
}
