package com.baidu.location.indoor;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import com.baidu.location.p102b.C4149c;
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
import p284n2.C6273f;

/* renamed from: com.baidu.location.indoor.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4286f {

    /* renamed from: a */
    private static final char[] f10295a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b */
    private Context f10296b;

    /* renamed from: e */
    private BluetoothAdapter f10299e;

    /* renamed from: f */
    private boolean f10300f;

    /* renamed from: g */
    private c f10301g;

    /* renamed from: c */
    private boolean f10297c = false;

    /* renamed from: d */
    private boolean f10298d = false;

    /* renamed from: h */
    private boolean f10302h = false;

    /* renamed from: i */
    private String f10303i = null;

    /* renamed from: j */
    private String f10304j = null;

    /* renamed from: k */
    private int f10305k = -1;

    /* renamed from: l */
    private int f10306l = -1;

    /* renamed from: m */
    private long f10307m = -1;

    /* renamed from: n */
    private ConcurrentMap<String, ScanResult> f10308n = new ConcurrentHashMap();

    /* renamed from: o */
    private Object f10309o = null;

    /* renamed from: p */
    private long f10310p = 0;

    /* renamed from: q */
    private boolean f10311q = false;

    /* renamed from: r */
    private long f10312r = -1;

    /* renamed from: com.baidu.location.indoor.f$a */
    public class a {

        /* renamed from: a */
        public String f10313a;

        /* renamed from: b */
        public int f10314b;

        /* renamed from: c */
        public long f10315c;

        public a(String str, int i9, long j9) {
            this.f10313a = str;
            this.f10314b = i9;
            this.f10315c = j9 / 1000000;
        }

        public String toString() {
            return this.f10313a.toUpperCase() + C6273f.f19308b + this.f10314b + C6273f.f19308b + this.f10315c;
        }
    }

    /* renamed from: com.baidu.location.indoor.f$b */
    public class b {

        /* renamed from: a */
        public String f10317a;

        /* renamed from: b */
        public String f10318b;

        /* renamed from: c */
        public int f10319c;

        /* renamed from: d */
        public String f10320d;

        /* renamed from: e */
        public String f10321e;

        public b(String str, int i9, int i10, int i11, String str2) {
            this.f10317a = Integer.toHexString(i9);
            this.f10318b = Integer.toHexString(i10);
            this.f10319c = i11;
            this.f10320d = str;
            this.f10321e = str2;
        }

        public String toString() {
            return this.f10320d + "," + this.f10317a + "," + this.f10318b + "," + this.f10319c;
        }
    }

    /* renamed from: com.baidu.location.indoor.f$c */
    public interface c {
        /* renamed from: a */
        void mo10710a(boolean z9, String str, String str2, String str3);
    }

    /* renamed from: com.baidu.location.indoor.f$d */
    public class d implements Comparator<b> {
        public d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar.f10319c - bVar2.f10319c;
        }
    }

    /* renamed from: com.baidu.location.indoor.f$e */
    public class e implements Comparator<a> {
        public e() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return aVar2.f10314b - aVar.f10314b;
        }
    }

    /* renamed from: a */
    private b m10691a(String str, int i9, int i10, int i11, String str2, C4282b c4282b) throws NumberFormatException {
        String str3;
        int i12;
        int i13;
        String str4;
        String[] strArrM10644b;
        if (c4282b == null) {
            return null;
        }
        if (C4149c.m9617a().f9049dr != 1 || (strArrM10644b = c4282b.m10644b()) == null || strArrM10644b.length <= 0) {
            str3 = str;
            i12 = i9;
            i13 = i10;
            str4 = str2;
        } else {
            int i14 = i9;
            int i15 = i10;
            String upperCase = str2;
            for (String str5 : strArrM10644b) {
                if (str.equalsIgnoreCase(str5)) {
                    String[] strArrM10718a = C4287g.m10718a(i14, i15, upperCase);
                    try {
                        if (strArrM10718a.length >= 3) {
                            i14 = Integer.parseInt(strArrM10718a[0]);
                            i15 = Integer.parseInt(strArrM10718a[1]);
                            upperCase = strArrM10718a[2].toUpperCase();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            str3 = str;
            i12 = i14;
            i13 = i15;
            str4 = upperCase;
        }
        return new b(str3, i12, i13, i11, str4);
    }

    /* renamed from: b */
    private String m10695b(List<b> list, int i9) {
        if (list == null || list.size() <= 0) {
            this.f10306l = 0;
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Collections.sort(list, new d());
        sb.append(list.get(0).toString());
        for (int i10 = 1; i10 < list.size() && i10 < i9; i10++) {
            sb.append("|");
            sb.append(list.get(i10).toString());
        }
        this.f10306l = list.size();
        return sb.toString();
    }

    /* renamed from: j */
    private void m10699j() {
        this.f10303i = "";
        this.f10304j = "";
        this.f10306l = -1;
        this.f10305k = -1;
        this.f10307m = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[RETURN] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m10700k() throws IOException {
        Exception e10;
        String line;
        File file = new File(this.f10296b.getCacheDir(), "ibct");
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
                } catch (Exception e11) {
                    e10 = e11;
                    e10.printStackTrace();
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
        } catch (Exception e12) {
            String str2 = str;
            e10 = e12;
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
    private void m10701l() throws IOException {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f10296b.getCacheDir(), "ibct"));
            fileWriter.write(System.currentTimeMillis() + "");
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public b m10702a(byte[] bArr, int i9, String str) {
        C4282b c4282bM10663b;
        int i10 = -i9;
        if (str == null || i10 < 0 || (c4282bM10663b = C4283c.m10655a().m10663b()) == null) {
            return null;
        }
        for (int i11 = 2; i11 <= 5; i11++) {
            byte b2 = bArr[i11 + 2];
            if ((b2 & 255) == 2 && (bArr[i11 + 3] & 255) == 21) {
                String strM10693a = m10693a(Arrays.copyOfRange(bArr, 9, 25));
                String[] strArrM10645c = c4282bM10663b.m10645c();
                if (strArrM10645c != null && strArrM10645c.length > 0) {
                    for (String str2 : strArrM10645c) {
                        if (strM10693a.equalsIgnoreCase(str2)) {
                            return m10691a(strM10693a, (bArr[i11 + 21] & 255) + ((bArr[i11 + 20] & 255) * 256), ((bArr[i11 + 22] & 255) * 256) + (bArr[i11 + 23] & 255), i10, str, c4282bM10663b);
                        }
                    }
                }
                return null;
            }
            byte b10 = bArr[i11];
            if (((b10 & 255) != 45 || (bArr[i11 + 1] & 255) != 36 || (b2 & 255) != 191 || (bArr[i11 + 3] & 255) != 22) && (b10 & 255) == 173 && (bArr[i11 + 1] & 255) == 119 && (b2 & 255) == 0) {
                byte b11 = bArr[i11 + 3];
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m10705b() {
        this.f10298d = false;
        this.f10297c = false;
        this.f10311q = false;
        this.f10312r = -1L;
    }

    @TargetApi(21)
    /* renamed from: c */
    public void m10706c() {
        if (this.f10302h) {
            try {
                BluetoothLeScanner bluetoothLeScanner = this.f10299e.getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan((ScanCallback) this.f10309o);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.f10302h = false;
            this.f10311q = false;
            this.f10312r = -1L;
            m10699j();
        }
    }

    /* renamed from: d */
    public String m10707d() {
        m10694a(this.f10308n);
        return this.f10303i;
    }

    /* renamed from: e */
    public long m10708e() {
        return this.f10307m;
    }

    @TargetApi(21)
    public C4286f(Context context) {
        this.f10300f = false;
        this.f10296b = context;
        if (this.f10299e == null) {
            try {
                this.f10299e = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
                this.f10300f = this.f10296b.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private String m10692a(List<a> list, int i9) {
        StringBuilder sb = new StringBuilder();
        Collections.sort(list, new e());
        sb.append(list.get(0).toString());
        for (int i10 = 1; i10 < list.size() && i10 < i9; i10++) {
            sb.append("|");
            sb.append(list.get(i10).toString());
        }
        this.f10305k = list.size();
        return sb.toString();
    }

    /* renamed from: g */
    private void m10696g() {
        m10703a();
    }

    /* renamed from: h */
    private boolean m10697h() {
        if (System.currentTimeMillis() - this.f10307m > 5000) {
            return true;
        }
        return false;
    }

    /* renamed from: i */
    private boolean m10698i() {
        if (System.currentTimeMillis() - this.f10312r > 5000) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public boolean m10709f() {
        if (System.currentTimeMillis() - this.f10307m <= 20000) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static String m10693a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i9 = 0; i9 < bArr.length; i9++) {
            byte b2 = bArr[i9];
            int i10 = i9 * 2;
            char[] cArr2 = f10295a;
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

    @TargetApi(21)
    /* renamed from: a */
    private void m10694a(ConcurrentMap<String, ScanResult> concurrentMap) {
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
                b bVarM10702a = m10702a(bytes, scanResult.getRssi(), scanResult.getDevice().getAddress().replaceAll(":", ""));
                if (bVarM10702a != null) {
                    arrayList4.add(bVarM10702a);
                    bArr = bytes;
                    arrayList3.add(new a(bVarM10702a.f10321e, scanResult.getRssi(), scanResult.getTimestampNanos()));
                } else {
                    bArr = bytes;
                }
                String strM10693a = m10693a(Arrays.copyOfRange(bArr, 9, 25));
                arrayList2.add(strM10693a);
                map.put(strM10693a, scanResult.getDevice().getName());
                map2.put(strM10693a, m10693a(Arrays.copyOfRange(bArr, 0, 9)));
                if (map3.get(strM10693a) == null) {
                    map3.put(strM10693a, 0);
                }
                map3.put(strM10693a, Integer.valueOf(((Integer) map3.get(strM10693a)).intValue() + 1));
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
        boolean z9 = iIntValue > 3;
        c cVar = this.f10301g;
        if (cVar != null && this.f10297c) {
            cVar.mo10710a(z9, str, (String) map.get(str), (String) map2.get(str));
            this.f10297c = false;
        }
        if (arrayList3.size() > 2) {
            this.f10303i = m10692a(arrayList3, 32);
            this.f10304j = m10695b(arrayList4, 32);
        } else {
            this.f10303i = "";
            this.f10304j = "";
        }
        if (this.f10302h && C4283c.m10655a().m10663b() != null && m10697h() && !this.f10311q && m10698i()) {
            m10696g();
        }
    }

    /* renamed from: a */
    public boolean m10703a() {
        BluetoothAdapter bluetoothAdapter = this.f10299e;
        if (bluetoothAdapter != null && this.f10300f) {
            try {
                return bluetoothAdapter.isEnabled();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m10704a(c cVar) {
        if (this.f10297c || this.f10298d) {
            return false;
        }
        this.f10298d = true;
        if (!m10703a() || m10700k()) {
            return false;
        }
        m10701l();
        this.f10301g = cVar;
        return true;
    }
}
