package com.baidu.location.indoor;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import com.baidu.location.p135b.C4675c;
import com.iflytek.cloud.SpeechConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.baidu.location.indoor.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4812f {

    /* renamed from: a */
    private static final char[] f12022a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b */
    private Context f12023b;

    /* renamed from: e */
    private BluetoothAdapter f12026e;

    /* renamed from: f */
    private boolean f12027f;

    /* renamed from: g */
    private c f12028g;

    /* renamed from: c */
    private boolean f12024c = false;

    /* renamed from: d */
    private boolean f12025d = false;

    /* renamed from: h */
    private boolean f12029h = false;

    /* renamed from: i */
    private String f12030i = null;

    /* renamed from: j */
    private String f12031j = null;

    /* renamed from: k */
    private int f12032k = -1;

    /* renamed from: l */
    private int f12033l = -1;

    /* renamed from: m */
    private long f12034m = -1;

    /* renamed from: n */
    private ConcurrentMap<String, ScanResult> f12035n = new ConcurrentHashMap();

    /* renamed from: o */
    private Object f12036o = null;

    /* renamed from: p */
    private long f12037p = 0;

    /* renamed from: q */
    private boolean f12038q = false;

    /* renamed from: r */
    private long f12039r = -1;

    /* renamed from: com.baidu.location.indoor.f$a */
    public class a {

        /* renamed from: a */
        public String f12040a;

        /* renamed from: b */
        public int f12041b;

        /* renamed from: c */
        public long f12042c;

        public a(String str, int i11, long j11) {
            this.f12040a = str;
            this.f12041b = i11;
            this.f12042c = j11 / 1000000;
        }

        public String toString() {
            return this.f12040a.toUpperCase() + ";" + this.f12041b + ";" + this.f12042c;
        }
    }

    /* renamed from: com.baidu.location.indoor.f$b */
    public class b {

        /* renamed from: a */
        public String f12044a;

        /* renamed from: b */
        public String f12045b;

        /* renamed from: c */
        public int f12046c;

        /* renamed from: d */
        public String f12047d;

        /* renamed from: e */
        public String f12048e;

        public b(String str, int i11, int i12, int i13, String str2) {
            this.f12044a = Integer.toHexString(i11);
            this.f12045b = Integer.toHexString(i12);
            this.f12046c = i13;
            this.f12047d = str;
            this.f12048e = str2;
        }

        public String toString() {
            return this.f12047d + "," + this.f12044a + "," + this.f12045b + "," + this.f12046c;
        }
    }

    /* renamed from: com.baidu.location.indoor.f$c */
    public interface c {
        /* renamed from: a */
        void mo13991a(boolean z11, String str, String str2, String str3);
    }

    /* renamed from: com.baidu.location.indoor.f$d */
    public class d implements Comparator<b> {
        public d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar.f12046c - bVar2.f12046c;
        }
    }

    /* renamed from: com.baidu.location.indoor.f$e */
    public class e implements Comparator<a> {
        public e() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return aVar2.f12041b - aVar.f12041b;
        }
    }

    /* renamed from: a */
    private b m13972a(String str, int i11, int i12, int i13, String str2, C4808b c4808b) throws NumberFormatException {
        String str3;
        int i14;
        int i15;
        String str4;
        String[] strArrM13925b;
        if (c4808b == null) {
            return null;
        }
        if (C4675c.m12898a().f10776dr != 1 || (strArrM13925b = c4808b.m13925b()) == null || strArrM13925b.length <= 0) {
            str3 = str;
            i14 = i11;
            i15 = i12;
            str4 = str2;
        } else {
            int i16 = i11;
            int i17 = i12;
            String upperCase = str2;
            for (String str5 : strArrM13925b) {
                if (str.equalsIgnoreCase(str5)) {
                    String[] strArrM13999a = C4813g.m13999a(i16, i17, upperCase);
                    try {
                        if (strArrM13999a.length >= 3) {
                            i16 = Integer.parseInt(strArrM13999a[0]);
                            i17 = Integer.parseInt(strArrM13999a[1]);
                            upperCase = strArrM13999a[2].toUpperCase();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            str3 = str;
            i14 = i16;
            i15 = i17;
            str4 = upperCase;
        }
        return new b(str3, i14, i15, i13, str4);
    }

    /* renamed from: b */
    private String m13976b(List<b> list, int i11) {
        if (list == null || list.size() <= 0) {
            this.f12033l = 0;
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Collections.sort(list, new d());
        sb2.append(list.get(0).toString());
        for (int i12 = 1; i12 < list.size() && i12 < i11; i12++) {
            sb2.append("|");
            sb2.append(list.get(i12).toString());
        }
        this.f12033l = list.size();
        return sb2.toString();
    }

    /* renamed from: j */
    private void m13980j() {
        this.f12030i = "";
        this.f12031j = "";
        this.f12033l = -1;
        this.f12032k = -1;
        this.f12034m = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[RETURN] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m13981k() throws IOException {
        Exception e11;
        String line;
        File file = new File(this.f12023b.getCacheDir(), "ibct");
        if (!file.exists()) {
            return false;
        }
        String str = null;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            line = null;
            str = "";
            while (true) {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    str = str + line;
                } catch (Exception e12) {
                    e11 = e12;
                    e11.printStackTrace();
                    str = line;
                    if (str != null) {
                        try {
                            if (System.currentTimeMillis() - Long.valueOf(str).longValue() >= 259200) {
                            }
                        } catch (Exception unused) {
                        }
                    }
                    return false;
                }
            }
            bufferedReader.close();
        } catch (Exception e13) {
            String str2 = str;
            e11 = e13;
            line = str2;
        }
        if (str != null && !str.trim().equals("")) {
            if (System.currentTimeMillis() - Long.valueOf(str).longValue() >= 259200) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    private void m13982l() throws IOException {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f12023b.getCacheDir(), "ibct"));
            fileWriter.write(System.currentTimeMillis() + "");
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public b m13983a(byte[] bArr, int i11, String str) {
        C4808b c4808bM13944b;
        int i12 = -i11;
        if (str == null || i12 < 0 || (c4808bM13944b = C4809c.m13936a().m13944b()) == null) {
            return null;
        }
        for (int i13 = 2; i13 <= 5; i13++) {
            byte b11 = bArr[i13 + 2];
            if ((b11 & 255) == 2 && (bArr[i13 + 3] & 255) == 21) {
                String strM13974a = m13974a(Arrays.copyOfRange(bArr, 9, 25));
                String[] strArrM13926c = c4808bM13944b.m13926c();
                if (strArrM13926c != null && strArrM13926c.length > 0) {
                    for (String str2 : strArrM13926c) {
                        if (strM13974a.equalsIgnoreCase(str2)) {
                            return m13972a(strM13974a, (bArr[i13 + 21] & 255) + ((bArr[i13 + 20] & 255) * 256), ((bArr[i13 + 22] & 255) * 256) + (bArr[i13 + 23] & 255), i12, str, c4808bM13944b);
                        }
                    }
                }
                return null;
            }
            byte b12 = bArr[i13];
            if (((b12 & 255) != 45 || (bArr[i13 + 1] & 255) != 36 || (b11 & 255) != 191 || (bArr[i13 + 3] & 255) != 22) && (b12 & 255) == 173 && (bArr[i13 + 1] & 255) == 119 && (b11 & 255) == 0) {
                byte b13 = bArr[i13 + 3];
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m13986b() {
        this.f12025d = false;
        this.f12024c = false;
        this.f12038q = false;
        this.f12039r = -1L;
    }

    @TargetApi(21)
    /* renamed from: c */
    public void m13987c() {
        if (this.f12029h) {
            try {
                BluetoothLeScanner bluetoothLeScanner = this.f12026e.getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan((ScanCallback) this.f12036o);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.f12029h = false;
            this.f12038q = false;
            this.f12039r = -1L;
            m13980j();
        }
    }

    /* renamed from: d */
    public String m13988d() {
        m13975a(this.f12035n);
        return this.f12030i;
    }

    /* renamed from: e */
    public long m13989e() {
        return this.f12034m;
    }

    @TargetApi(21)
    public C4812f(Context context) {
        this.f12027f = false;
        this.f12023b = context;
        if (this.f12026e == null) {
            try {
                this.f12026e = ((BluetoothManager) context.getSystemService(SpeechConstant.BLUETOOTH)).getAdapter();
                this.f12027f = this.f12023b.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private String m13973a(List<a> list, int i11) {
        StringBuilder sb2 = new StringBuilder();
        Collections.sort(list, new e());
        sb2.append(list.get(0).toString());
        for (int i12 = 1; i12 < list.size() && i12 < i11; i12++) {
            sb2.append("|");
            sb2.append(list.get(i12).toString());
        }
        this.f12032k = list.size();
        return sb2.toString();
    }

    /* renamed from: g */
    private void m13977g() {
        m13984a();
    }

    /* renamed from: h */
    private boolean m13978h() {
        if (System.currentTimeMillis() - this.f12034m > 5000) {
            return true;
        }
        return false;
    }

    /* renamed from: i */
    private boolean m13979i() {
        if (System.currentTimeMillis() - this.f12039r > 5000) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public boolean m13990f() {
        if (System.currentTimeMillis() - this.f12034m <= 20000) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static String m13974a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            int i12 = i11 * 2;
            char[] cArr2 = f12022a;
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

    @TargetApi(21)
    /* renamed from: a */
    private void m13975a(ConcurrentMap<String, ScanResult> concurrentMap) {
        byte[] bArr;
        ArrayList<ScanResult> arrayList = new ArrayList(concurrentMap.values());
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ScanResult scanResult : arrayList) {
            byte[] bytes = scanResult.getScanRecord().getBytes();
            if (bytes.length >= 26) {
                b bVarM13983a = m13983a(bytes, scanResult.getRssi(), scanResult.getDevice().getAddress().replaceAll(Constants.COLON_SEPARATOR, ""));
                if (bVarM13983a != null) {
                    arrayList4.add(bVarM13983a);
                    bArr = bytes;
                    arrayList3.add(new a(bVarM13983a.f12048e, scanResult.getRssi(), scanResult.getTimestampNanos()));
                } else {
                    bArr = bytes;
                }
                String strM13974a = m13974a(Arrays.copyOfRange(bArr, 9, 25));
                arrayList2.add(strM13974a);
                map.put(strM13974a, scanResult.getDevice().getName());
                map2.put(strM13974a, m13974a(Arrays.copyOfRange(bArr, 0, 9)));
                if (map3.get(strM13974a) == null) {
                    map3.put(strM13974a, 0);
                }
                map3.put(strM13974a, Integer.valueOf(((Integer) map3.get(strM13974a)).intValue() + 1));
            }
        }
        String str = null;
        int iIntValue = 0;
        for (String str2 : map3.keySet()) {
            if (((Integer) map3.get(str2)).intValue() > iIntValue) {
                iIntValue = ((Integer) map3.get(str2)).intValue();
                str = str2;
            }
        }
        boolean z11 = iIntValue > 3;
        c cVar = this.f12028g;
        if (cVar != null && this.f12024c) {
            cVar.mo13991a(z11, str, (String) map.get(str), (String) map2.get(str));
            this.f12024c = false;
        }
        if (arrayList3.size() > 2) {
            this.f12030i = m13973a(arrayList3, 32);
            this.f12031j = m13976b(arrayList4, 32);
        } else {
            this.f12030i = "";
            this.f12031j = "";
        }
        if (this.f12029h && C4809c.m13936a().m13944b() != null && m13978h() && !this.f12038q && m13979i()) {
            m13977g();
        }
    }

    /* renamed from: a */
    public boolean m13984a() {
        BluetoothAdapter bluetoothAdapter = this.f12026e;
        if (bluetoothAdapter != null && this.f12027f) {
            try {
                return bluetoothAdapter.isEnabled();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m13985a(c cVar) {
        if (this.f12024c || this.f12025d) {
            return false;
        }
        this.f12025d = true;
        if (!m13984a() || m13981k()) {
            return false;
        }
        m13982l();
        this.f12028g = cVar;
        return true;
    }
}
