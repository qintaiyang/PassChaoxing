package com.baidu.location.indoor;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.location.p102b.C4149c;
import com.baidu.location.p109g.ServiceC4266a;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p284n2.C6273f;

/* renamed from: com.baidu.location.indoor.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4284d {

    /* renamed from: c */
    private static final char[] f10260c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: d */
    private static C4284d f10261d = null;

    /* renamed from: g */
    private Context f10266g;

    /* renamed from: h */
    private BluetoothAdapter f10267h;

    /* renamed from: k */
    private String f10270k;

    /* renamed from: o */
    private String f10274o;

    /* renamed from: p */
    private int f10275p;

    /* renamed from: q */
    private int f10276q;

    /* renamed from: r */
    private String f10277r;

    /* renamed from: e */
    private ConcurrentMap<String, ScanResult> f10264e = new ConcurrentHashMap();

    /* renamed from: f */
    private ConcurrentMap<String, List<ScanResult>> f10265f = new ConcurrentHashMap();

    /* renamed from: i */
    private volatile int f10268i = 0;

    /* renamed from: a */
    public volatile boolean f10262a = false;

    /* renamed from: j */
    private volatile boolean f10269j = false;

    /* renamed from: l */
    private long f10271l = -1;

    /* renamed from: m */
    private long f10272m = -1;

    /* renamed from: n */
    private Object f10273n = null;

    /* renamed from: b */
    public long f10263b = -1;

    /* renamed from: s */
    private long f10278s = 0;

    /* renamed from: t */
    private long f10279t = -1;

    /* renamed from: u */
    private long f10280u = 0;

    /* renamed from: com.baidu.location.indoor.d$a */
    public class a {

        /* renamed from: b */
        private String f10286b;

        /* renamed from: c */
        private String f10287c;

        /* renamed from: d */
        private String f10288d;

        /* renamed from: e */
        private int f10289e;

        /* renamed from: f */
        private int f10290f;

        /* renamed from: g */
        private int f10291g;

        /* renamed from: h */
        private long f10292h;

        /* renamed from: a */
        public String m10684a() {
            return this.f10286b.toUpperCase() + C6273f.f19308b + this.f10291g + C6273f.f19308b + this.f10292h;
        }

        public a(String str, String str2, int i9, long j9) {
            this.f10286b = str;
            this.f10287c = str2;
            this.f10291g = -i9;
            this.f10292h = j9 / 1000000;
        }

        /* renamed from: b */
        public String m10687b() {
            return this.f10289e + "," + this.f10290f + "," + this.f10291g;
        }

        public String toString() {
            return this.f10287c + C6273f.f19308b + this.f10286b + C6273f.f19308b + this.f10288d + C6273f.f19308b + this.f10289e + C6273f.f19308b + this.f10290f + C6273f.f19308b + this.f10291g + C6273f.f19308b + this.f10292h;
        }

        /* renamed from: a */
        public void m10685a(int i9) {
            this.f10289e = i9;
        }

        /* renamed from: b */
        public void m10688b(int i9) {
            this.f10290f = i9;
        }

        /* renamed from: a */
        public void m10686a(String str) {
            this.f10288d = str;
        }

        /* renamed from: b */
        public void m10689b(String str) {
            this.f10286b = str;
        }
    }

    /* renamed from: com.baidu.location.indoor.d$b */
    public class b implements Comparator<a> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return aVar.f10291g - aVar2.f10291g;
        }
    }

    /* renamed from: f */
    private boolean m10672f() {
        boolean z9;
        BluetoothAdapter bluetoothAdapter;
        try {
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (!this.f10266g.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            if (!this.f10266g.getPackageManager().hasSystemFeature("android.hardware.bluetooth")) {
                z9 = false;
            }
            bluetoothAdapter = this.f10267h;
            if (bluetoothAdapter != null && z9) {
                try {
                    return bluetoothAdapter.isEnabled();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return false;
        }
        z9 = true;
        bluetoothAdapter = this.f10267h;
        if (bluetoothAdapter != null) {
            return bluetoothAdapter.isEnabled();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034 A[Catch: all -> 0x001f, TryCatch #1 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:11:0x0011, B:17:0x0025, B:19:0x0034, B:20:0x004a, B:16:0x0022), top: B:27:0x0001, inners: #0 }] */
    @TargetApi(21)
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m10679c() {
        Context context;
        BluetoothAdapter bluetoothAdapter;
        if (this.f10262a) {
            try {
                bluetoothAdapter = this.f10267h;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (bluetoothAdapter != null && bluetoothAdapter.getBluetoothLeScanner() != null) {
                this.f10267h.getBluetoothLeScanner().stopScan((ScanCallback) this.f10273n);
                this.f10268i = 0;
                this.f10262a = false;
                this.f10279t = System.currentTimeMillis();
                context = this.f10266g;
                if (context != null) {
                }
                m10674h();
                return;
            }
            this.f10268i = 0;
            this.f10262a = false;
            this.f10279t = System.currentTimeMillis();
            context = this.f10266g;
            if (context != null) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("BluetoothManager", 0).edit();
                editorEdit.putLong("lastStopScanBluetoothTime", this.f10279t);
                editorEdit.apply();
            }
            m10674h();
            return;
        }
    }

    /* renamed from: e */
    public synchronized String m10681e() {
        if (!m10677k() || TextUtils.isEmpty(this.f10277r)) {
            return null;
        }
        return this.f10277r;
    }

    @TargetApi(21)
    /* renamed from: a */
    private a m10665a(ScanResult scanResult) throws NumberFormatException {
        if (TextUtils.isEmpty(scanResult.getDevice().getAddress()) || scanResult.getRssi() > 0) {
            return null;
        }
        String strReplaceAll = scanResult.getDevice().getAddress().replaceAll(":", "");
        a aVar = new a(strReplaceAll, scanResult.getDevice().getName(), scanResult.getRssi(), scanResult.getTimestampNanos());
        if (scanResult.getScanRecord() != null) {
            byte[] bytes = scanResult.getScanRecord().getBytes();
            int i9 = 2;
            while (true) {
                if (i9 > 5) {
                    break;
                }
                byte b2 = bytes[i9 + 2];
                if ((b2 & 255) == 2 && (bytes[i9 + 3] & 255) == 21) {
                    int i10 = ((bytes[i9 + 20] & 255) * 256) + (bytes[i9 + 21] & 255);
                    int i11 = ((bytes[i9 + 22] & 255) * 256) + (bytes[i9 + 23] & 255);
                    if (bytes.length > 26) {
                        m10666a(aVar, m10668a(Arrays.copyOfRange(bytes, 9, 25)), i10, i11, strReplaceAll);
                        return aVar;
                    }
                } else {
                    byte b10 = bytes[i9];
                    if (((b10 & 255) != 45 || (bytes[i9 + 1] & 255) != 36 || (b2 & 255) != 191 || (bytes[i9 + 3] & 255) != 22) && (b10 & 255) == 173 && (bytes[i9 + 1] & 255) == 119 && (b2 & 255) == 0) {
                        byte b11 = bytes[i9 + 3];
                    }
                    i9++;
                }
            }
        }
        return aVar;
    }

    @TargetApi(21)
    /* renamed from: g */
    private void m10673g() {
        if (this.f10267h == null) {
            return;
        }
        try {
            this.f10273n = new ScanCallback() { // from class: com.baidu.location.indoor.d.1
                @Override // android.bluetooth.le.ScanCallback
                public void onScanResult(int i9, ScanResult scanResult) {
                    long jElapsedRealtimeNanos;
                    boolean z9;
                    if (C4284d.this.f10264e == null || scanResult.getDevice() == null || TextUtils.isEmpty(scanResult.getDevice().getAddress())) {
                        return;
                    }
                    C4284d.this.f10263b = System.currentTimeMillis();
                    C4284d.this.f10264e.put(scanResult.getDevice().getAddress(), scanResult);
                    long jCurrentTimeMillis = System.currentTimeMillis() - C4284d.this.f10278s;
                    if (jCurrentTimeMillis > 800 || jCurrentTimeMillis < -100) {
                        C4284d.this.f10264e.values().size();
                        C4284d.this.f10278s = System.currentTimeMillis();
                        long timestampNanos = scanResult.getTimestampNanos() / 1000000;
                        try {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000000;
                        } catch (Error unused) {
                            jElapsedRealtimeNanos = 0;
                        }
                        Iterator it = C4284d.this.f10264e.entrySet().iterator();
                        while (it.hasNext()) {
                            ScanResult scanResult2 = (ScanResult) ((Map.Entry) it.next()).getValue();
                            if (timestampNanos - (scanResult2.getTimestampNanos() / 1000000) > 2500) {
                                it.remove();
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (jElapsedRealtimeNanos != 0 && !z9 && jElapsedRealtimeNanos - (scanResult2.getTimestampNanos() / 1000000) > 2500) {
                                it.remove();
                            }
                        }
                        C4284d.this.f10264e.values().size();
                        C4284d.this.m10676j();
                    }
                }
            };
            this.f10267h.getBluetoothLeScanner().startScan((List<ScanFilter>) null, new ScanSettings.Builder().setScanMode(2).build(), (ScanCallback) this.f10273n);
            this.f10262a = true;
            if (C4283c.m10655a().m10663b() != null || ServiceC4266a.m10523a() == null) {
                return;
            }
            ServiceC4266a.m10523a().postDelayed(new Runnable() { // from class: com.baidu.location.indoor.d.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C4284d.this.m10679c();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, C4280i.f10116aR * 1000);
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private void m10674h() {
        this.f10264e.clear();
        this.f10274o = "";
        this.f10275p = -1;
        this.f10276q = -1;
        this.f10277r = "";
        this.f10270k = "";
        this.f10263b = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m10676j() {
        ConcurrentMap<String, ScanResult> concurrentMap = this.f10264e;
        if (concurrentMap == null || concurrentMap.values().size() <= 0) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList(this.f10264e.values());
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            C4282b c4282bM10663b = C4283c.m10655a().m10663b();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVarM10665a = m10665a((ScanResult) it.next());
                if (aVarM10665a != null) {
                    arrayList2.add(aVarM10665a);
                }
            }
            if (arrayList2.size() > 0) {
                Collections.sort(arrayList2, new b());
                sb.append(((a) arrayList2.get(0)).toString());
                for (int i9 = 1; i9 < arrayList2.size(); i9++) {
                    sb.append("|");
                    sb.append(((a) arrayList2.get(i9)).toString());
                }
                if (c4282bM10663b != null) {
                    int size = arrayList2.size();
                    if (size > c4282bM10663b.m10643a()) {
                        size = c4282bM10663b.m10643a();
                    }
                    this.f10275p = size;
                    for (int i10 = 0; i10 < size; i10++) {
                        a aVar = (a) arrayList2.get(i10);
                        String[] strArrM10645c = c4282bM10663b.m10645c();
                        if (!TextUtils.isEmpty(aVar.f10288d) && strArrM10645c != null) {
                            for (String str : strArrM10645c) {
                                if (aVar.f10288d.equalsIgnoreCase(str)) {
                                    sb2.append(((a) arrayList2.get(i10)).m10684a());
                                    sb2.append("|");
                                    sb3.append(((a) arrayList2.get(i10)).m10687b());
                                    sb3.append("|");
                                }
                            }
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(sb2) || TextUtils.isEmpty(sb2.toString())) {
                this.f10274o = "";
            } else {
                this.f10274o = sb2.toString();
            }
            if (TextUtils.isEmpty(sb3) || TextUtils.isEmpty(sb3.toString())) {
                this.f10277r = "";
            } else {
                this.f10277r = sb3.toString();
            }
            this.f10270k = sb.toString();
            this.f10271l = System.currentTimeMillis();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public synchronized void m10678b() {
        if (m10672f()) {
            if (!this.f10262a) {
                m10673g();
            }
        }
    }

    /* renamed from: d */
    public int m10680d() {
        return this.f10276q;
    }

    private C4284d() {
    }

    /* renamed from: a */
    private a m10666a(a aVar, String str, int i9, int i10, String str2) throws NumberFormatException {
        String[] strArrM10644b;
        C4282b c4282bM10663b = C4283c.m10655a().m10663b();
        if (C4149c.m9617a().f9049dr == 1 && c4282bM10663b != null && (strArrM10644b = c4282bM10663b.m10644b()) != null && strArrM10644b.length > 0) {
            for (String str3 : strArrM10644b) {
                if (str.equalsIgnoreCase(str3)) {
                    String[] strArrM10718a = C4287g.m10718a(i9, i10, str2);
                    try {
                        if (strArrM10718a.length >= 3) {
                            i9 = Integer.parseInt(strArrM10718a[0]);
                            i10 = Integer.parseInt(strArrM10718a[1]);
                            str2 = strArrM10718a[2].toUpperCase();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        aVar.m10686a(str);
        aVar.m10685a(i9);
        aVar.m10688b(i10);
        aVar.m10689b(str2);
        return aVar;
    }

    /* renamed from: i */
    private void m10675i() {
        if (System.currentTimeMillis() - this.f10280u > 10000 && C4283c.m10655a().m10663b() != null) {
            this.f10280u = System.currentTimeMillis();
            Handler handlerM10523a = ServiceC4266a.m10523a();
            if (handlerM10523a != null) {
                handlerM10523a.postDelayed(new Runnable() { // from class: com.baidu.location.indoor.d.3
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4284d.this.m10679c();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 1000L);
                handlerM10523a.postDelayed(new Runnable() { // from class: com.baidu.location.indoor.d.4
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4284d.this.m10678b();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 2000L);
            }
        }
    }

    /* renamed from: k */
    private boolean m10677k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j9 = this.f10263b;
        long j10 = jCurrentTimeMillis - j9;
        if (j10 > 10000 && j9 > 100000 && this.f10262a) {
            m10675i();
        }
        long j11 = jCurrentTimeMillis - this.f10271l;
        if (Math.abs(j10) <= 5000 && Math.abs(j11) <= 5000) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static synchronized C4284d m10667a() {
        try {
            if (f10261d == null) {
                f10261d = new C4284d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10261d;
    }

    /* renamed from: a */
    private static String m10668a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i9 = 0; i9 < bArr.length; i9++) {
            byte b2 = bArr[i9];
            int i10 = i9 * 2;
            char[] cArr2 = f10260c;
            cArr[i10] = cArr2[(b2 & 255) >>> 4];
            cArr[i10 + 1] = cArr2[b2 & 15];
        }
        String str = new String(cArr);
        try {
            return str.toUpperCase();
        } catch (Exception unused) {
            return str;
        }
    }
}
