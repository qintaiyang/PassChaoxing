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
import com.baidu.location.p135b.C4675c;
import com.baidu.location.p142g.ServiceC4792a;
import com.baidu.location.p143h.C4806i;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.baidu.location.indoor.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4810d {

    /* renamed from: c */
    private static final char[] f11987c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: d */
    private static C4810d f11988d = null;

    /* renamed from: g */
    private Context f11993g;

    /* renamed from: h */
    private BluetoothAdapter f11994h;

    /* renamed from: k */
    private String f11997k;

    /* renamed from: o */
    private String f12001o;

    /* renamed from: p */
    private int f12002p;

    /* renamed from: q */
    private int f12003q;

    /* renamed from: r */
    private String f12004r;

    /* renamed from: e */
    private ConcurrentMap<String, ScanResult> f11991e = new ConcurrentHashMap();

    /* renamed from: f */
    private ConcurrentMap<String, List<ScanResult>> f11992f = new ConcurrentHashMap();

    /* renamed from: i */
    private volatile int f11995i = 0;

    /* renamed from: a */
    public volatile boolean f11989a = false;

    /* renamed from: j */
    private volatile boolean f11996j = false;

    /* renamed from: l */
    private long f11998l = -1;

    /* renamed from: m */
    private long f11999m = -1;

    /* renamed from: n */
    private Object f12000n = null;

    /* renamed from: b */
    public long f11990b = -1;

    /* renamed from: s */
    private long f12005s = 0;

    /* renamed from: t */
    private long f12006t = -1;

    /* renamed from: u */
    private long f12007u = 0;

    /* renamed from: com.baidu.location.indoor.d$a */
    public class a {

        /* renamed from: b */
        private String f12013b;

        /* renamed from: c */
        private String f12014c;

        /* renamed from: d */
        private String f12015d;

        /* renamed from: e */
        private int f12016e;

        /* renamed from: f */
        private int f12017f;

        /* renamed from: g */
        private int f12018g;

        /* renamed from: h */
        private long f12019h;

        /* renamed from: a */
        public String m13965a() {
            return this.f12013b.toUpperCase() + ";" + this.f12018g + ";" + this.f12019h;
        }

        public a(String str, String str2, int i11, long j11) {
            this.f12013b = str;
            this.f12014c = str2;
            this.f12018g = -i11;
            this.f12019h = j11 / 1000000;
        }

        /* renamed from: b */
        public String m13968b() {
            return this.f12016e + "," + this.f12017f + "," + this.f12018g;
        }

        public String toString() {
            return this.f12014c + ";" + this.f12013b + ";" + this.f12015d + ";" + this.f12016e + ";" + this.f12017f + ";" + this.f12018g + ";" + this.f12019h;
        }

        /* renamed from: a */
        public void m13966a(int i11) {
            this.f12016e = i11;
        }

        /* renamed from: b */
        public void m13969b(int i11) {
            this.f12017f = i11;
        }

        /* renamed from: a */
        public void m13967a(String str) {
            this.f12015d = str;
        }

        /* renamed from: b */
        public void m13970b(String str) {
            this.f12013b = str;
        }
    }

    /* renamed from: com.baidu.location.indoor.d$b */
    public class b implements Comparator<a> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return aVar.f12018g - aVar2.f12018g;
        }
    }

    /* renamed from: f */
    private boolean m13953f() {
        boolean z11;
        BluetoothAdapter bluetoothAdapter;
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (!this.f11993g.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            if (!this.f11993g.getPackageManager().hasSystemFeature("android.hardware.bluetooth")) {
                z11 = false;
            }
            bluetoothAdapter = this.f11994h;
            if (bluetoothAdapter != null && z11) {
                try {
                    return bluetoothAdapter.isEnabled();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            return false;
        }
        z11 = true;
        bluetoothAdapter = this.f11994h;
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
    public synchronized void m13960c() {
        Context context;
        BluetoothAdapter bluetoothAdapter;
        if (this.f11989a) {
            try {
                bluetoothAdapter = this.f11994h;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (bluetoothAdapter != null && bluetoothAdapter.getBluetoothLeScanner() != null) {
                this.f11994h.getBluetoothLeScanner().stopScan((ScanCallback) this.f12000n);
                this.f11995i = 0;
                this.f11989a = false;
                this.f12006t = System.currentTimeMillis();
                context = this.f11993g;
                if (context != null) {
                }
                m13955h();
                return;
            }
            this.f11995i = 0;
            this.f11989a = false;
            this.f12006t = System.currentTimeMillis();
            context = this.f11993g;
            if (context != null) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("BluetoothManager", 0).edit();
                editorEdit.putLong("lastStopScanBluetoothTime", this.f12006t);
                editorEdit.apply();
            }
            m13955h();
            return;
        }
    }

    /* renamed from: e */
    public synchronized String m13962e() {
        if (!m13958k() || TextUtils.isEmpty(this.f12004r)) {
            return null;
        }
        return this.f12004r;
    }

    @TargetApi(21)
    /* renamed from: a */
    private a m13946a(ScanResult scanResult) throws NumberFormatException {
        if (TextUtils.isEmpty(scanResult.getDevice().getAddress()) || scanResult.getRssi() > 0) {
            return null;
        }
        String strReplaceAll = scanResult.getDevice().getAddress().replaceAll(Constants.COLON_SEPARATOR, "");
        a aVar = new a(strReplaceAll, scanResult.getDevice().getName(), scanResult.getRssi(), scanResult.getTimestampNanos());
        if (scanResult.getScanRecord() != null) {
            byte[] bytes = scanResult.getScanRecord().getBytes();
            int i11 = 2;
            while (true) {
                if (i11 > 5) {
                    break;
                }
                byte b11 = bytes[i11 + 2];
                if ((b11 & 255) == 2 && (bytes[i11 + 3] & 255) == 21) {
                    int i12 = ((bytes[i11 + 20] & 255) * 256) + (bytes[i11 + 21] & 255);
                    int i13 = ((bytes[i11 + 22] & 255) * 256) + (bytes[i11 + 23] & 255);
                    if (bytes.length > 26) {
                        m13947a(aVar, m13949a(Arrays.copyOfRange(bytes, 9, 25)), i12, i13, strReplaceAll);
                        return aVar;
                    }
                } else {
                    byte b12 = bytes[i11];
                    if (((b12 & 255) != 45 || (bytes[i11 + 1] & 255) != 36 || (b11 & 255) != 191 || (bytes[i11 + 3] & 255) != 22) && (b12 & 255) == 173 && (bytes[i11 + 1] & 255) == 119 && (b11 & 255) == 0) {
                        byte b13 = bytes[i11 + 3];
                    }
                    i11++;
                }
            }
        }
        return aVar;
    }

    @TargetApi(21)
    /* renamed from: g */
    private void m13954g() {
        if (this.f11994h == null) {
            return;
        }
        try {
            this.f12000n = new ScanCallback() { // from class: com.baidu.location.indoor.d.1
                @Override // android.bluetooth.le.ScanCallback
                public void onScanResult(int i11, ScanResult scanResult) {
                    long jElapsedRealtimeNanos;
                    boolean z11;
                    if (C4810d.this.f11991e == null || scanResult.getDevice() == null || TextUtils.isEmpty(scanResult.getDevice().getAddress())) {
                        return;
                    }
                    C4810d.this.f11990b = System.currentTimeMillis();
                    C4810d.this.f11991e.put(scanResult.getDevice().getAddress(), scanResult);
                    long jCurrentTimeMillis = System.currentTimeMillis() - C4810d.this.f12005s;
                    if (jCurrentTimeMillis > 800 || jCurrentTimeMillis < -100) {
                        C4810d.this.f11991e.values().size();
                        C4810d.this.f12005s = System.currentTimeMillis();
                        long timestampNanos = scanResult.getTimestampNanos() / 1000000;
                        try {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000000;
                        } catch (Error unused) {
                            jElapsedRealtimeNanos = 0;
                        }
                        Iterator it = C4810d.this.f11991e.entrySet().iterator();
                        while (it.hasNext()) {
                            ScanResult scanResult2 = (ScanResult) ((Map.Entry) it.next()).getValue();
                            if (timestampNanos - (scanResult2.getTimestampNanos() / 1000000) > 2500) {
                                it.remove();
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (jElapsedRealtimeNanos != 0 && !z11 && jElapsedRealtimeNanos - (scanResult2.getTimestampNanos() / 1000000) > 2500) {
                                it.remove();
                            }
                        }
                        C4810d.this.f11991e.values().size();
                        C4810d.this.m13957j();
                    }
                }
            };
            this.f11994h.getBluetoothLeScanner().startScan((List<ScanFilter>) null, new ScanSettings.Builder().setScanMode(2).build(), (ScanCallback) this.f12000n);
            this.f11989a = true;
            if (C4809c.m13936a().m13944b() != null || ServiceC4792a.m13804a() == null) {
                return;
            }
            ServiceC4792a.m13804a().postDelayed(new Runnable() { // from class: com.baidu.location.indoor.d.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C4810d.this.m13960c();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, C4806i.f11843aR * 1000);
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private void m13955h() {
        this.f11991e.clear();
        this.f12001o = "";
        this.f12002p = -1;
        this.f12003q = -1;
        this.f12004r = "";
        this.f11997k = "";
        this.f11990b = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m13957j() {
        ConcurrentMap<String, ScanResult> concurrentMap = this.f11991e;
        if (concurrentMap == null || concurrentMap.values().size() <= 0) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList(this.f11991e.values());
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder();
            C4808b c4808bM13944b = C4809c.m13936a().m13944b();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVarM13946a = m13946a((ScanResult) it.next());
                if (aVarM13946a != null) {
                    arrayList2.add(aVarM13946a);
                }
            }
            if (arrayList2.size() > 0) {
                Collections.sort(arrayList2, new b());
                sb2.append(((a) arrayList2.get(0)).toString());
                for (int i11 = 1; i11 < arrayList2.size(); i11++) {
                    sb2.append("|");
                    sb2.append(((a) arrayList2.get(i11)).toString());
                }
                if (c4808bM13944b != null) {
                    int size = arrayList2.size();
                    if (size > c4808bM13944b.m13924a()) {
                        size = c4808bM13944b.m13924a();
                    }
                    this.f12002p = size;
                    for (int i12 = 0; i12 < size; i12++) {
                        a aVar = (a) arrayList2.get(i12);
                        String[] strArrM13926c = c4808bM13944b.m13926c();
                        if (!TextUtils.isEmpty(aVar.f12015d) && strArrM13926c != null) {
                            for (String str : strArrM13926c) {
                                if (aVar.f12015d.equalsIgnoreCase(str)) {
                                    sb3.append(((a) arrayList2.get(i12)).m13965a());
                                    sb3.append("|");
                                    sb4.append(((a) arrayList2.get(i12)).m13968b());
                                    sb4.append("|");
                                }
                            }
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(sb3) || TextUtils.isEmpty(sb3.toString())) {
                this.f12001o = "";
            } else {
                this.f12001o = sb3.toString();
            }
            if (TextUtils.isEmpty(sb4) || TextUtils.isEmpty(sb4.toString())) {
                this.f12004r = "";
            } else {
                this.f12004r = sb4.toString();
            }
            this.f11997k = sb2.toString();
            this.f11998l = System.currentTimeMillis();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public synchronized void m13959b() {
        if (m13953f()) {
            if (!this.f11989a) {
                m13954g();
            }
        }
    }

    /* renamed from: d */
    public int m13961d() {
        return this.f12003q;
    }

    private C4810d() {
    }

    /* renamed from: a */
    private a m13947a(a aVar, String str, int i11, int i12, String str2) throws NumberFormatException {
        String[] strArrM13925b;
        C4808b c4808bM13944b = C4809c.m13936a().m13944b();
        if (C4675c.m12898a().f10776dr == 1 && c4808bM13944b != null && (strArrM13925b = c4808bM13944b.m13925b()) != null && strArrM13925b.length > 0) {
            for (String str3 : strArrM13925b) {
                if (str.equalsIgnoreCase(str3)) {
                    String[] strArrM13999a = C4813g.m13999a(i11, i12, str2);
                    try {
                        if (strArrM13999a.length >= 3) {
                            i11 = Integer.parseInt(strArrM13999a[0]);
                            i12 = Integer.parseInt(strArrM13999a[1]);
                            str2 = strArrM13999a[2].toUpperCase();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        aVar.m13967a(str);
        aVar.m13966a(i11);
        aVar.m13969b(i12);
        aVar.m13970b(str2);
        return aVar;
    }

    /* renamed from: i */
    private void m13956i() {
        if (System.currentTimeMillis() - this.f12007u > 10000 && C4809c.m13936a().m13944b() != null) {
            this.f12007u = System.currentTimeMillis();
            Handler handlerM13804a = ServiceC4792a.m13804a();
            if (handlerM13804a != null) {
                handlerM13804a.postDelayed(new Runnable() { // from class: com.baidu.location.indoor.d.3
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4810d.this.m13960c();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 1000L);
                handlerM13804a.postDelayed(new Runnable() { // from class: com.baidu.location.indoor.d.4
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4810d.this.m13959b();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, C23470c.f86893b);
            }
        }
    }

    /* renamed from: k */
    private boolean m13958k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f11990b;
        long j12 = jCurrentTimeMillis - j11;
        if (j12 > 10000 && j11 > 100000 && this.f11989a) {
            m13956i();
        }
        long j13 = jCurrentTimeMillis - this.f11998l;
        if (Math.abs(j12) <= 5000 && Math.abs(j13) <= 5000) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static synchronized C4810d m13948a() {
        try {
            if (f11988d == null) {
                f11988d = new C4810d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11988d;
    }

    /* renamed from: a */
    private static String m13949a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            int i12 = i11 * 2;
            char[] cArr2 = f11987c;
            cArr[i12] = cArr2[(b11 & 255) >>> 4];
            cArr[i12 + 1] = cArr2[b11 & 15];
        }
        String str = new String(cArr);
        try {
            return str.toUpperCase();
        } catch (Exception unused) {
            return str;
        }
    }
}
