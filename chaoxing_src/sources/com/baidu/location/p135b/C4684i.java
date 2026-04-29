package com.baidu.location.p135b;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p136c.C4704c;
import com.baidu.location.p139f.C4758b;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4805h;
import com.baidu.location.p143h.C4806i;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import kotlinx.coroutines.C37120q0;
import org.json.JSONException;
import org.json.JSONObject;
import p056c2.C3087b;
import p584ft.C33144d;

@NBSInstrumented
/* renamed from: com.baidu.location.b.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4684i {

    /* renamed from: f */
    public static String f10870f = "0";

    /* renamed from: j */
    private static C4684i f10871j;

    /* renamed from: I */
    private Handler f10880I;

    /* renamed from: k */
    private int f10894k = 1;

    /* renamed from: l */
    private double f10895l = 0.699999988079071d;

    /* renamed from: m */
    private String f10896m = "3G|4G";

    /* renamed from: n */
    private int f10897n = 1;

    /* renamed from: o */
    private int f10898o = 307200;

    /* renamed from: p */
    private int f10899p = 15;

    /* renamed from: q */
    private int f10900q = 1;

    /* renamed from: r */
    private double f10901r = 3.5d;

    /* renamed from: s */
    private double f10902s = 3.0d;

    /* renamed from: t */
    private double f10903t = 0.5d;

    /* renamed from: u */
    private int f10904u = 300;

    /* renamed from: v */
    private int f10905v = 60;

    /* renamed from: w */
    private int f10906w = 0;

    /* renamed from: x */
    private int f10907x = 60;

    /* renamed from: y */
    private int f10908y = 0;

    /* renamed from: z */
    private long f10909z = 0;

    /* renamed from: A */
    private b f10872A = null;

    /* renamed from: B */
    private boolean f10873B = false;

    /* renamed from: C */
    private boolean f10874C = false;

    /* renamed from: D */
    private int f10875D = 0;

    /* renamed from: E */
    private float f10876E = 0.0f;

    /* renamed from: F */
    private float f10877F = 0.0f;

    /* renamed from: G */
    private long f10878G = 0;

    /* renamed from: H */
    private int f10879H = 500;

    /* renamed from: a */
    long f10886a = 0;

    /* renamed from: b */
    Location f10887b = null;

    /* renamed from: c */
    Location f10888c = null;

    /* renamed from: d */
    StringBuilder f10889d = null;

    /* renamed from: e */
    long f10890e = 0;

    /* renamed from: J */
    private byte[] f10881J = new byte[4];

    /* renamed from: K */
    private byte[] f10882K = null;

    /* renamed from: L */
    private int f10883L = 0;

    /* renamed from: M */
    private List<Byte> f10884M = null;

    /* renamed from: N */
    private boolean f10885N = false;

    /* renamed from: g */
    int f10891g = 0;

    /* renamed from: h */
    double f10892h = 116.22345545d;

    /* renamed from: i */
    double f10893i = 40.245667323d;

    /* renamed from: com.baidu.location.b.i$a */
    public static class a implements HostnameVerifier {

        /* renamed from: a */
        private URL f10913a;

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f10913a.getHost().equals(str);
        }

        public a(URL url) {
            this.f10913a = url;
        }
    }

    /* renamed from: com.baidu.location.b.i$b */
    public class b extends AbstractC4804g {

        /* renamed from: a */
        String f10914a = null;

        /* renamed from: a */
        public void m13005a(String str) {
            this.f10914a = str;
            m13863e("https://loc.map.baidu.com/cc.php");
        }

        public b() {
            this.f11769dR = new HashMap();
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) {
            String str;
            if (z11 && (str = this.f11767dP) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put("prod", C4797b.f11690e);
                    jSONObject.put("uptime", System.currentTimeMillis());
                    C4684i.this.m12995e(jSONObject.toString());
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            this.f11765dN = "https://loc.map.baidu.com/cc.php";
            String strEncode = Jni.encode(this.f10914a);
            this.f10914a = null;
            this.f11769dR.put("q", strEncode);
        }
    }

    /* renamed from: a */
    public static C4684i m12976a() {
        if (f10871j == null) {
            f10871j = new C4684i();
        }
        return f10871j;
    }

    /* renamed from: b */
    private String m12984b(String str) {
        Calendar calendar = Calendar.getInstance();
        return String.format(str, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
    }

    /* renamed from: c */
    private void m12987c() throws IOException {
        if (this.f10885N) {
            return;
        }
        this.f10885N = true;
        m12993d(C4797b.f11690e);
        m13001j();
        m12991d();
    }

    /* renamed from: d */
    private void m12991d() {
        String[] strArrSplit = "9.5.7.1".split("\\.");
        int length = strArrSplit.length;
        byte[] bArr = this.f10881J;
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 0;
        if (length >= 4) {
            length = 4;
        }
        for (int i11 = 0; i11 < length; i11++) {
            try {
                this.f10881J[i11] = (byte) (Integer.valueOf(strArrSplit[i11]).intValue() & 255);
            } catch (Exception unused) {
            }
        }
        this.f10882K = m12983a(C4797b.f11690e + Constants.COLON_SEPARATOR + C4797b.m13822a().f11700c);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0103 A[PHI: r2
  0x0103: PHI (r2v26 byte) = (r2v18 byte), (r2v30 byte) binds: [B:36:0x0123, B:30:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m12994e(Location location) {
        byte bearing;
        if (location == null) {
            return;
        }
        int longitude = (int) ((location.getLongitude() - this.f10887b.getLongitude()) * 1000000.0d);
        int latitude = (int) ((location.getLatitude() - this.f10887b.getLatitude()) * 1000000.0d);
        int i11 = !location.hasBearing() ? 1 : 0;
        int i12 = !location.hasSpeed() ? 1 : 0;
        char c11 = longitude > 0 ? (char) 0 : (char) 1;
        int iAbs = Math.abs(longitude);
        char c12 = latitude > 0 ? (char) 0 : (char) 1;
        int iAbs2 = Math.abs(latitude);
        if (this.f10883L > 1) {
            this.f10888c = this.f10887b;
        }
        this.f10887b = location;
        if (this.f10888c != null && location.getTime() > this.f10888c.getTime() && this.f10887b.getTime() - this.f10888c.getTime() < 5000) {
            long time = this.f10887b.getTime() - this.f10888c.getTime();
            float[] fArr = new float[2];
            Location.distanceBetween(this.f10887b.getAltitude(), this.f10887b.getLongitude(), this.f10888c.getLatitude(), this.f10888c.getLongitude(), fArr);
            double speed = ((fArr[0] - (this.f10888c.getSpeed() * time)) * 2.0f) / (time * time);
            if (speed > this.f10877F) {
                this.f10877F = (float) speed;
            }
        }
        this.f10884M.add(Byte.valueOf((byte) (iAbs & 255)));
        this.f10884M.add(Byte.valueOf((byte) ((iAbs & 65280) >> 8)));
        this.f10884M.add(Byte.valueOf((byte) (iAbs2 & 255)));
        this.f10884M.add(Byte.valueOf((byte) ((iAbs2 & 65280) >> 8)));
        if (i11 > 0) {
            bearing = c12 > 0 ? (byte) 96 : ISO7816.INS_VERIFY_20;
            if (c11 > 0) {
                bearing = (byte) (bearing | Byte.MIN_VALUE);
            }
        } else {
            bearing = (byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & 31);
            if (c12 > 0) {
                bearing = (byte) (bearing | InterfaceC3877j.a.f7832g0);
            }
            if (c11 > 0) {
            }
        }
        this.f10884M.add(Byte.valueOf(bearing));
        if (i12 > 0) {
            this.f10884M.add(Byte.MIN_VALUE);
        } else {
            this.f10884M.add(Byte.valueOf((byte) (((byte) (((int) ((location.getSpeed() * 3.6d) / 4.0d)) & 255)) & Byte.MAX_VALUE)));
        }
    }

    /* renamed from: g */
    private void m12998g() {
        this.f10884M = null;
        this.f10890e = 0L;
        this.f10883L = 0;
        this.f10887b = null;
        this.f10888c = null;
        this.f10876E = 0.0f;
        this.f10877F = 0.0f;
    }

    /* renamed from: i */
    private void m13000i() {
        List<Byte> list;
        byte b11;
        this.f10884M.add((byte) 0);
        this.f10884M.add((byte) 0);
        if (f10870f.equals("0")) {
            list = this.f10884M;
            b11 = InterfaceC3877j.a.f7855s;
        } else {
            list = this.f10884M;
            b11 = InterfaceC3877j.a.f7801I;
        }
        list.add(Byte.valueOf(b11));
        this.f10884M.add((byte) 0);
        this.f10884M.add(Byte.valueOf(this.f10881J[0]));
        this.f10884M.add(Byte.valueOf(this.f10881J[1]));
        this.f10884M.add(Byte.valueOf(this.f10881J[2]));
        this.f10884M.add(Byte.valueOf(this.f10881J[3]));
        int length = this.f10882K.length;
        this.f10884M.add(Byte.valueOf((byte) ((length + 1) & 255)));
        for (int i11 = 0; i11 < length; i11++) {
            this.f10884M.add(Byte.valueOf(this.f10882K[i11]));
        }
    }

    /* renamed from: c */
    private void m12988c(int i11) throws IOException {
        if (i11 == 0) {
            return;
        }
        try {
            File file = new File(C4805h.f11797a + "/grtcf.dat");
            if (!file.exists()) {
                File file2 = new File(C4805h.f11797a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                randomAccessFile.writeInt(0);
                randomAccessFile.seek(8L);
                byte[] bytes = "1980_01_01:0".getBytes();
                randomAccessFile.writeInt(bytes.length);
                randomAccessFile.write(bytes);
                randomAccessFile.seek(200L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.seek(800L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(8L);
            byte[] bytes2 = (m12984b("%d_%02d_%02d") + Constants.COLON_SEPARATOR + i11).getBytes();
            randomAccessFile2.writeInt(bytes2.length);
            randomAccessFile2.write(bytes2);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    private void m12992d(Location location) {
        this.f10890e = System.currentTimeMillis();
        m12985b((int) (location.getTime() / 1000));
        m12985b((int) (location.getLongitude() * 1000000.0d));
        m12985b((int) (location.getLatitude() * 1000000.0d));
        int i11 = !location.hasBearing() ? 1 : 0;
        int i12 = !location.hasSpeed() ? 1 : 0;
        if (i11 > 0) {
            this.f10884M.add(Byte.valueOf(ISO7816.INS_VERIFY_20));
        } else {
            this.f10884M.add(Byte.valueOf((byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & (-33))));
        }
        if (i12 > 0) {
            this.f10884M.add(Byte.MIN_VALUE);
        } else {
            this.f10884M.add(Byte.valueOf((byte) (((byte) (((int) ((location.getSpeed() * 3.6d) / 4.0d)) & 255)) & Byte.MAX_VALUE)));
        }
        this.f10887b = location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m12995e(String str) throws IOException {
        try {
            File file = new File(C4805h.f11797a + "/grtcf.dat");
            if (!file.exists()) {
                File file2 = new File(C4805h.f11797a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                randomAccessFile.writeInt(0);
                randomAccessFile.seek(8L);
                byte[] bytes = "1980_01_01:0".getBytes();
                randomAccessFile.writeInt(bytes.length);
                randomAccessFile.write(bytes);
                randomAccessFile.seek(200L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.seek(800L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(2L);
            int i11 = randomAccessFile2.readInt();
            int i12 = 1;
            while (i12 <= i11) {
                randomAccessFile2.seek(i12 * 2048);
                int i13 = randomAccessFile2.readInt();
                byte[] bArr = new byte[i13];
                randomAccessFile2.read(bArr, 0, i13);
                if (new String(bArr).contains(C4797b.f11690e)) {
                    break;
                } else {
                    i12++;
                }
            }
            if (i12 >= i11) {
                randomAccessFile2.seek(2L);
                randomAccessFile2.writeInt(i12);
            }
            randomAccessFile2.seek(i12 * 2048);
            byte[] bytes2 = str.getBytes();
            randomAccessFile2.writeInt(bytes2.length);
            randomAccessFile2.write(bytes2);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    private boolean m12997f() {
        if (this.f10873B) {
            if (!this.f10874C) {
                if (this.f10876E < this.f10903t) {
                    this.f10874C = true;
                    this.f10875D = this.f10899p;
                }
                return true;
            }
            if (this.f10876E >= this.f10903t) {
                this.f10875D = 0;
                this.f10874C = false;
                return true;
            }
            int i11 = this.f10875D + this.f10899p;
            this.f10875D = i11;
            if (i11 <= this.f10904u || System.currentTimeMillis() - this.f10878G > this.f10905v * 1000) {
                return true;
            }
        } else {
            if (this.f10876E >= this.f10901r || this.f10877F >= this.f10902s) {
                this.f10873B = true;
                return true;
            }
            if (this.f10906w == 1 && System.currentTimeMillis() - this.f10878G > this.f10907x * 1000) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private void m12999h() throws IOException {
        if (this.f10890e == 0 || System.currentTimeMillis() - this.f10890e < this.f10899p * 1000) {
            return;
        }
        if (ServiceC4716f.getServiceContext().getSharedPreferences("loc_navi_mode", 4).getBoolean("is_navi_on", false)) {
            m12998g();
            return;
        }
        if (this.f10897n == 1 && !m12997f()) {
            m12998g();
            return;
        }
        if (C4797b.f11690e.equals("com.ubercab.driver")) {
            if (m12996e()) {
                m12998g();
                return;
            }
        } else if (!m12981a(C4797b.f11690e, ServiceC4716f.getServiceContext())) {
            m12998g();
            return;
        }
        List<Byte> list = this.f10884M;
        if (list != null) {
            try {
                int size = list.size();
                this.f10884M.set(0, Byte.valueOf((byte) (size & 255)));
                this.f10884M.set(1, Byte.valueOf((byte) ((65280 & size) >> 8)));
                this.f10884M.set(3, Byte.valueOf((byte) (this.f10883L & 255)));
                byte[] bArr = new byte[size];
                for (int i11 = 0; i11 < size; i11++) {
                    bArr[i11] = this.f10884M.get(i11).byteValue();
                }
                File file = new File(C4806i.m13902h(), "baidu/tempdata");
                if (!file.exists()) {
                    file.mkdirs();
                }
                if (file.exists()) {
                    File file2 = new File(file, "intime.dat");
                    if (file2.exists()) {
                        file2.delete();
                    }
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                        bufferedOutputStream.write(bArr);
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        new Thread() { // from class: com.baidu.location.b.i.2
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() throws IOException {
                                C4684i.this.m12978a(new File(C4806i.m13902h() + "/baidu/tempdata", "intime.dat"), "https://itsdata.map.baidu.com/long-conn-gps/sdk.php");
                            }
                        }.start();
                    } catch (Exception unused) {
                    }
                }
                m12998g();
                this.f10878G = System.currentTimeMillis();
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: b */
    public void m13004b() {
        if (this.f10885N) {
            this.f10885N = false;
            m12998g();
        }
    }

    private C4684i() {
        this.f10880I = null;
        this.f10880I = new Handler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m12978a(File file, String str) throws IOException {
        String string = UUID.randomUUID().toString();
        try {
            HttpsURLConnection.setDefaultSSLSocketFactory(C4806i.m13906k());
            URL url = new URL(str);
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            httpsURLConnection.setReadTimeout(10000);
            httpsURLConnection.setConnectTimeout(10000);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty("Charset", "utf-8");
            httpsURLConnection.setHostnameVerifier(new a(url));
            httpsURLConnection.setRequestProperty("connection", "close");
            httpsURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + string);
            if (file == null || !file.exists()) {
                return "0";
            }
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(C33144d.f127409i);
            stringBuffer.append(string);
            stringBuffer.append("\r\n");
            stringBuffer.append("Content-Disposition: form-data; name=\"location_dat\"; filename=\"" + file.getName() + "\"\r\n");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Content-Type: application/octet-stream; charset=utf-8");
            sb2.append("\r\n");
            stringBuffer.append(sb2.toString());
            stringBuffer.append("\r\n");
            dataOutputStream.write(stringBuffer.toString().getBytes());
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                dataOutputStream.write(bArr, 0, i11);
            }
            fileInputStream.close();
            dataOutputStream.write("\r\n".getBytes());
            dataOutputStream.write((C33144d.f127409i + string + C33144d.f127409i + "\r\n").getBytes());
            dataOutputStream.flush();
            dataOutputStream.close();
            int responseCode = httpsURLConnection.getResponseCode();
            outputStream.close();
            httpsURLConnection.disconnect();
            int i12 = this.f10908y + 400;
            this.f10908y = i12;
            m12988c(i12);
            return responseCode == 200 ? "1" : "0";
        } catch (MalformedURLException | IOException unused) {
            return "0";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "0";
        }
    }

    /* renamed from: b */
    private void m12985b(int i11) {
        byte[] bArrM12982a = m12982a(i11);
        for (int i12 = 0; i12 < 4; i12++) {
            this.f10884M.add(Byte.valueOf(bArrM12982a[i12]));
        }
    }

    /* renamed from: c */
    private void m12989c(Location location) {
        if (System.currentTimeMillis() - this.f10886a < this.f10879H || location == null) {
            return;
        }
        if (location.hasSpeed() && location.getSpeed() > this.f10876E) {
            this.f10876E = location.getSpeed();
        }
        try {
            if (this.f10884M == null) {
                this.f10884M = new ArrayList();
                m13000i();
                m12992d(location);
            } else {
                m12994e(location);
            }
        } catch (Exception unused) {
        }
        this.f10883L++;
    }

    /* renamed from: d */
    private void m12993d(String str) throws IOException {
        try {
            File file = new File(C4805h.f11797a + "/grtcf.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                int i11 = randomAccessFile.readInt();
                randomAccessFile.seek(8L);
                int i12 = randomAccessFile.readInt();
                int i13 = 1;
                if (i12 < 4096) {
                    byte[] bArr = new byte[i12];
                    randomAccessFile.read(bArr, 0, i12);
                    String str2 = new String(bArr);
                    if (str2.contains(m12984b("%d_%02d_%02d")) && str2.contains(Constants.COLON_SEPARATOR)) {
                        try {
                            String[] strArrSplit = str2.split(Constants.COLON_SEPARATOR);
                            if (strArrSplit.length > 1) {
                                this.f10908y = Integer.valueOf(strArrSplit[1]).intValue();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                while (true) {
                    if (i13 > i11) {
                        break;
                    }
                    randomAccessFile.seek(i13 * 2048);
                    int i14 = randomAccessFile.readInt();
                    if (i14 <= 4096) {
                        byte[] bArr2 = new byte[i14];
                        randomAccessFile.read(bArr2, 0, i14);
                        String str3 = new String(bArr2);
                        if (str != null && str3.contains(str)) {
                            m12990c(str3);
                            break;
                        }
                    }
                    i13++;
                }
                randomAccessFile.close();
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: e */
    private boolean m12996e() throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        FileLock fileLockTryLock = null;
        fileChannel = null;
        RandomAccessFile randomAccessFile2 = null;
        boolean z11 = false;
        try {
            try {
                File file = new File(C4806i.m13897f() + File.separator + "gflk.dat");
                if (!file.exists()) {
                    file.createNewFile();
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                fileLockTryLock = channel.tryLock();
            } catch (Exception unused3) {
                z11 = true;
            } catch (Throwable th3) {
                th = th3;
                fileChannel = channel;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (Exception unused4) {
                        throw th;
                    }
                }
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
            if (fileLockTryLock != null) {
                fileLockTryLock.release();
            }
            if (channel != null) {
                channel.close();
            }
            randomAccessFile.close();
        } catch (Exception unused5) {
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            return z11;
        } catch (Throwable th4) {
            th = th4;
        }
        return z11;
    }

    /* renamed from: j */
    private void m13001j() {
        if (System.currentTimeMillis() - this.f10909z > 86400000) {
            if (this.f10872A == null) {
                this.f10872A = new b();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(C4797b.m13822a().m13824a(false));
            stringBuffer.append(C4673b.m12860a().m12878d());
            this.f10872A.m13005a(stringBuffer.toString());
        }
        m13002k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12986b(Location location) throws IOException {
        m12989c(location);
        m12999h();
    }

    /* renamed from: c */
    private void m12990c(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(C37120q0.f137321d)) {
                    this.f10894k = jSONObject.getInt(C37120q0.f137321d);
                }
                if (jSONObject.has("bash")) {
                    this.f10895l = jSONObject.getDouble("bash");
                }
                if (jSONObject.has(C3087b.f3580k)) {
                    this.f10896m = jSONObject.getString(C3087b.f3580k);
                }
                if (jSONObject.has("tcon")) {
                    this.f10897n = jSONObject.getInt("tcon");
                }
                if (jSONObject.has("tcsh")) {
                    this.f10898o = jSONObject.getInt("tcsh");
                }
                if (jSONObject.has("per")) {
                    this.f10899p = jSONObject.getInt("per");
                }
                if (jSONObject.has("chdron")) {
                    this.f10900q = jSONObject.getInt("chdron");
                }
                if (jSONObject.has("spsh")) {
                    this.f10901r = jSONObject.getDouble("spsh");
                }
                if (jSONObject.has("acsh")) {
                    this.f10902s = jSONObject.getDouble("acsh");
                }
                if (jSONObject.has("stspsh")) {
                    this.f10903t = jSONObject.getDouble("stspsh");
                }
                if (jSONObject.has("drstsh")) {
                    this.f10904u = jSONObject.getInt("drstsh");
                }
                if (jSONObject.has("stper")) {
                    this.f10905v = jSONObject.getInt("stper");
                }
                if (jSONObject.has("nondron")) {
                    this.f10906w = jSONObject.getInt("nondron");
                }
                if (jSONObject.has("nondrper")) {
                    this.f10907x = jSONObject.getInt("nondrper");
                }
                if (jSONObject.has("uptime")) {
                    this.f10909z = jSONObject.getLong("uptime");
                }
                m13002k();
            } catch (JSONException unused) {
            }
        }
    }

    /* renamed from: a */
    public void m13003a(final Location location) {
        if (!this.f10885N) {
            m12987c();
        }
        boolean z11 = ((double) C4704c.m13235a().m13243f()) < this.f10895l * 100.0d;
        if (this.f10894k == 1 && z11 && this.f10896m.contains(C4758b.m13592a(C4768f.m13694a().m13735g()))) {
            if (this.f10897n != 1 || this.f10908y <= this.f10898o) {
                this.f10880I.post(new Runnable() { // from class: com.baidu.location.b.i.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() throws IOException {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4684i.this.m12986b(location);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    private boolean m12981a(String str, Context context) {
        return true;
    }

    /* renamed from: a */
    private byte[] m12982a(int i11) {
        return new byte[]{(byte) (i11 & 255), (byte) ((65280 & i11) >> 8), (byte) ((16711680 & i11) >> 16), (byte) ((i11 & (-16777216)) >> 24)};
    }

    /* renamed from: a */
    private byte[] m12983a(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes();
        byte bNextInt = (byte) new SecureRandom().nextInt(255);
        byte bNextInt2 = (byte) new SecureRandom().nextInt(255);
        byte[] bArr = new byte[bytes.length + 2];
        int length = bytes.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            bArr[i12] = (byte) (bytes[i11] ^ bNextInt);
            i11++;
            i12++;
        }
        bArr[i12] = bNextInt;
        bArr[i12 + 1] = bNextInt2;
        return bArr;
    }

    /* renamed from: k */
    private void m13002k() {
    }
}
