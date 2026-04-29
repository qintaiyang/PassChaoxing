package com.baidu.location.p102b;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import androidx.core.view.MotionEventCompat;
import anet.channel.request.Request;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.p103c.C4178c;
import com.baidu.location.p106f.C4232b;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4279h;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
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
import org.json.JSONException;
import org.json.JSONObject;
import p026c2.C2656b;

@NBSInstrumented
/* renamed from: com.baidu.location.b.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4158i {

    /* renamed from: f */
    public static String f9143f = "0";

    /* renamed from: j */
    private static C4158i f9144j;

    /* renamed from: I */
    private Handler f9153I;

    /* renamed from: k */
    private int f9167k = 1;

    /* renamed from: l */
    private double f9168l = 0.699999988079071d;

    /* renamed from: m */
    private String f9169m = "3G|4G";

    /* renamed from: n */
    private int f9170n = 1;

    /* renamed from: o */
    private int f9171o = 307200;

    /* renamed from: p */
    private int f9172p = 15;

    /* renamed from: q */
    private int f9173q = 1;

    /* renamed from: r */
    private double f9174r = 3.5d;

    /* renamed from: s */
    private double f9175s = 3.0d;

    /* renamed from: t */
    private double f9176t = 0.5d;

    /* renamed from: u */
    private int f9177u = 300;

    /* renamed from: v */
    private int f9178v = 60;

    /* renamed from: w */
    private int f9179w = 0;

    /* renamed from: x */
    private int f9180x = 60;

    /* renamed from: y */
    private int f9181y = 0;

    /* renamed from: z */
    private long f9182z = 0;

    /* renamed from: A */
    private b f9145A = null;

    /* renamed from: B */
    private boolean f9146B = false;

    /* renamed from: C */
    private boolean f9147C = false;

    /* renamed from: D */
    private int f9148D = 0;

    /* renamed from: E */
    private float f9149E = 0.0f;

    /* renamed from: F */
    private float f9150F = 0.0f;

    /* renamed from: G */
    private long f9151G = 0;

    /* renamed from: H */
    private int f9152H = 500;

    /* renamed from: a */
    long f9159a = 0;

    /* renamed from: b */
    Location f9160b = null;

    /* renamed from: c */
    Location f9161c = null;

    /* renamed from: d */
    StringBuilder f9162d = null;

    /* renamed from: e */
    long f9163e = 0;

    /* renamed from: J */
    private byte[] f9154J = new byte[4];

    /* renamed from: K */
    private byte[] f9155K = null;

    /* renamed from: L */
    private int f9156L = 0;

    /* renamed from: M */
    private List<Byte> f9157M = null;

    /* renamed from: N */
    private boolean f9158N = false;

    /* renamed from: g */
    int f9164g = 0;

    /* renamed from: h */
    double f9165h = 116.22345545d;

    /* renamed from: i */
    double f9166i = 40.245667323d;

    /* renamed from: com.baidu.location.b.i$a */
    public static class a implements HostnameVerifier {

        /* renamed from: a */
        private URL f9186a;

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f9186a.getHost().equals(str);
        }

        public a(URL url) {
            this.f9186a = url;
        }
    }

    /* renamed from: com.baidu.location.b.i$b */
    public class b extends AbstractC4278g {

        /* renamed from: a */
        String f9187a = null;

        /* renamed from: a */
        public void m9724a(String str) {
            this.f9187a = str;
            m10582e("https://loc.map.baidu.com/cc.php");
        }

        public b() {
            this.f10042dR = new HashMap();
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) throws JSONException {
            String str;
            if (z9 && (str = this.f10040dP) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put("prod", C4271b.f9963e);
                    jSONObject.put("uptime", System.currentTimeMillis());
                    C4158i.this.m9714e(jSONObject.toString());
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            this.f10038dN = "https://loc.map.baidu.com/cc.php";
            String strEncode = Jni.encode(this.f9187a);
            this.f9187a = null;
            this.f10042dR.put("q", strEncode);
        }
    }

    /* renamed from: a */
    public static C4158i m9695a() {
        if (f9144j == null) {
            f9144j = new C4158i();
        }
        return f9144j;
    }

    /* renamed from: b */
    private String m9703b(String str) {
        Calendar calendar = Calendar.getInstance();
        return String.format(str, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
    }

    /* renamed from: c */
    private void m9706c() throws IOException {
        if (this.f9158N) {
            return;
        }
        this.f9158N = true;
        m9712d(C4271b.f9963e);
        m9720j();
        m9710d();
    }

    /* renamed from: d */
    private void m9710d() {
        String[] strArrSplit = "9.5.7.1".split("\\.");
        int length = strArrSplit.length;
        byte[] bArr = this.f9154J;
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 0;
        if (length >= 4) {
            length = 4;
        }
        for (int i9 = 0; i9 < length; i9++) {
            try {
                this.f9154J[i9] = (byte) (Integer.valueOf(strArrSplit[i9]).intValue() & 255);
            } catch (Exception unused) {
            }
        }
        this.f9155K = m9702a(C4271b.f9963e + ":" + C4271b.m10541a().f9973c);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0103 A[PHI: r2
  0x0103: PHI (r2v26 byte) = (r2v18 byte), (r2v30 byte) binds: [B:36:0x0123, B:30:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m9713e(Location location) {
        byte bearing;
        if (location == null) {
            return;
        }
        int longitude = (int) ((location.getLongitude() - this.f9160b.getLongitude()) * 1000000.0d);
        int latitude = (int) ((location.getLatitude() - this.f9160b.getLatitude()) * 1000000.0d);
        int i9 = !location.hasBearing() ? 1 : 0;
        int i10 = !location.hasSpeed() ? 1 : 0;
        char c10 = longitude > 0 ? (char) 0 : (char) 1;
        int iAbs = Math.abs(longitude);
        char c11 = latitude > 0 ? (char) 0 : (char) 1;
        int iAbs2 = Math.abs(latitude);
        if (this.f9156L > 1) {
            this.f9161c = this.f9160b;
        }
        this.f9160b = location;
        if (this.f9161c != null && location.getTime() > this.f9161c.getTime() && this.f9160b.getTime() - this.f9161c.getTime() < 5000) {
            long time = this.f9160b.getTime() - this.f9161c.getTime();
            float[] fArr = new float[2];
            Location.distanceBetween(this.f9160b.getAltitude(), this.f9160b.getLongitude(), this.f9161c.getLatitude(), this.f9161c.getLongitude(), fArr);
            double speed = ((fArr[0] - (this.f9161c.getSpeed() * time)) * 2.0f) / (time * time);
            if (speed > this.f9150F) {
                this.f9150F = (float) speed;
            }
        }
        this.f9157M.add(Byte.valueOf((byte) (iAbs & 255)));
        this.f9157M.add(Byte.valueOf((byte) ((iAbs & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8)));
        this.f9157M.add(Byte.valueOf((byte) (iAbs2 & 255)));
        this.f9157M.add(Byte.valueOf((byte) ((iAbs2 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8)));
        if (i9 > 0) {
            bearing = c11 > 0 ? (byte) 96 : (byte) 32;
            if (c10 > 0) {
                bearing = (byte) (bearing | Byte.MIN_VALUE);
            }
        } else {
            bearing = (byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & 31);
            if (c11 > 0) {
                bearing = (byte) (bearing | InterfaceC3351j.a.f6105g0);
            }
            if (c10 > 0) {
            }
        }
        this.f9157M.add(Byte.valueOf(bearing));
        if (i10 > 0) {
            this.f9157M.add(Byte.MIN_VALUE);
        } else {
            this.f9157M.add(Byte.valueOf((byte) (((byte) (((int) ((location.getSpeed() * 3.6d) / 4.0d)) & 255)) & InterfaceC3351j.a.f6069D0)));
        }
    }

    /* renamed from: g */
    private void m9717g() {
        this.f9157M = null;
        this.f9163e = 0L;
        this.f9156L = 0;
        this.f9160b = null;
        this.f9161c = null;
        this.f9149E = 0.0f;
        this.f9150F = 0.0f;
    }

    /* renamed from: i */
    private void m9719i() {
        List<Byte> list;
        byte b2;
        this.f9157M.add((byte) 0);
        this.f9157M.add((byte) 0);
        if (f9143f.equals("0")) {
            list = this.f9157M;
            b2 = InterfaceC3351j.a.f6128s;
        } else {
            list = this.f9157M;
            b2 = InterfaceC3351j.a.f6074I;
        }
        list.add(Byte.valueOf(b2));
        this.f9157M.add((byte) 0);
        this.f9157M.add(Byte.valueOf(this.f9154J[0]));
        this.f9157M.add(Byte.valueOf(this.f9154J[1]));
        this.f9157M.add(Byte.valueOf(this.f9154J[2]));
        this.f9157M.add(Byte.valueOf(this.f9154J[3]));
        int length = this.f9155K.length;
        this.f9157M.add(Byte.valueOf((byte) ((length + 1) & 255)));
        for (int i9 = 0; i9 < length; i9++) {
            this.f9157M.add(Byte.valueOf(this.f9155K[i9]));
        }
    }

    /* renamed from: c */
    private void m9707c(int i9) throws IOException {
        if (i9 == 0) {
            return;
        }
        try {
            File file = new File(C4279h.f10070a + "/grtcf.dat");
            if (!file.exists()) {
                File file2 = new File(C4279h.f10070a);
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
            byte[] bytes2 = (m9703b("%d_%02d_%02d") + ":" + i9).getBytes();
            randomAccessFile2.writeInt(bytes2.length);
            randomAccessFile2.write(bytes2);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    private void m9711d(Location location) {
        this.f9163e = System.currentTimeMillis();
        m9704b((int) (location.getTime() / 1000));
        m9704b((int) (location.getLongitude() * 1000000.0d));
        m9704b((int) (location.getLatitude() * 1000000.0d));
        int i9 = !location.hasBearing() ? 1 : 0;
        int i10 = !location.hasSpeed() ? 1 : 0;
        if (i9 > 0) {
            this.f9157M.add((byte) 32);
        } else {
            this.f9157M.add(Byte.valueOf((byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & (-33))));
        }
        if (i10 > 0) {
            this.f9157M.add(Byte.MIN_VALUE);
        } else {
            this.f9157M.add(Byte.valueOf((byte) (((byte) (((int) ((location.getSpeed() * 3.6d) / 4.0d)) & 255)) & InterfaceC3351j.a.f6069D0)));
        }
        this.f9160b = location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m9714e(String str) throws IOException {
        try {
            File file = new File(C4279h.f10070a + "/grtcf.dat");
            if (!file.exists()) {
                File file2 = new File(C4279h.f10070a);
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
            int i9 = randomAccessFile2.readInt();
            int i10 = 1;
            while (i10 <= i9) {
                randomAccessFile2.seek(i10 * 2048);
                int i11 = randomAccessFile2.readInt();
                byte[] bArr = new byte[i11];
                randomAccessFile2.read(bArr, 0, i11);
                if (new String(bArr).contains(C4271b.f9963e)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 >= i9) {
                randomAccessFile2.seek(2L);
                randomAccessFile2.writeInt(i10);
            }
            randomAccessFile2.seek(i10 * 2048);
            byte[] bytes2 = str.getBytes();
            randomAccessFile2.writeInt(bytes2.length);
            randomAccessFile2.write(bytes2);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    private boolean m9716f() {
        if (this.f9146B) {
            if (!this.f9147C) {
                if (this.f9149E < this.f9176t) {
                    this.f9147C = true;
                    this.f9148D = this.f9172p;
                }
                return true;
            }
            if (this.f9149E >= this.f9176t) {
                this.f9148D = 0;
                this.f9147C = false;
                return true;
            }
            int i9 = this.f9148D + this.f9172p;
            this.f9148D = i9;
            if (i9 <= this.f9177u || System.currentTimeMillis() - this.f9151G > this.f9178v * 1000) {
                return true;
            }
        } else {
            if (this.f9149E >= this.f9174r || this.f9150F >= this.f9175s) {
                this.f9146B = true;
                return true;
            }
            if (this.f9179w == 1 && System.currentTimeMillis() - this.f9151G > this.f9180x * 1000) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private void m9718h() throws IOException {
        if (this.f9163e == 0 || System.currentTimeMillis() - this.f9163e < this.f9172p * 1000) {
            return;
        }
        if (ServiceC4190f.getServiceContext().getSharedPreferences("loc_navi_mode", 4).getBoolean("is_navi_on", false)) {
            m9717g();
            return;
        }
        if (this.f9170n == 1 && !m9716f()) {
            m9717g();
            return;
        }
        if (C4271b.f9963e.equals("com.ubercab.driver")) {
            if (m9715e()) {
                m9717g();
                return;
            }
        } else if (!m9700a(C4271b.f9963e, ServiceC4190f.getServiceContext())) {
            m9717g();
            return;
        }
        List<Byte> list = this.f9157M;
        if (list != null) {
            try {
                int size = list.size();
                this.f9157M.set(0, Byte.valueOf((byte) (size & 255)));
                this.f9157M.set(1, Byte.valueOf((byte) ((65280 & size) >> 8)));
                this.f9157M.set(3, Byte.valueOf((byte) (this.f9156L & 255)));
                byte[] bArr = new byte[size];
                for (int i9 = 0; i9 < size; i9++) {
                    bArr[i9] = this.f9157M.get(i9).byteValue();
                }
                File file = new File(C4280i.m10621h(), "baidu/tempdata");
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
                                C4158i.this.m9697a(new File(C4280i.m10621h() + "/baidu/tempdata", "intime.dat"), "https://itsdata.map.baidu.com/long-conn-gps/sdk.php");
                            }
                        }.start();
                    } catch (Exception unused) {
                    }
                }
                m9717g();
                this.f9151G = System.currentTimeMillis();
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: b */
    public void m9723b() {
        if (this.f9158N) {
            this.f9158N = false;
            m9717g();
        }
    }

    private C4158i() {
        this.f9153I = null;
        this.f9153I = new Handler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m9697a(File file, String str) throws IOException {
        String string = UUID.randomUUID().toString();
        try {
            HttpsURLConnection.setDefaultSSLSocketFactory(C4280i.m10625k());
            URL url = new URL(str);
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            httpsURLConnection.setReadTimeout(10000);
            httpsURLConnection.setConnectTimeout(10000);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setRequestMethod(Request.Method.POST);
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
            stringBuffer.append("--");
            stringBuffer.append(string);
            stringBuffer.append("\r\n");
            stringBuffer.append("Content-Disposition: form-data; name=\"location_dat\"; filename=\"" + file.getName() + "\"\r\n");
            StringBuilder sb = new StringBuilder();
            sb.append("Content-Type: application/octet-stream; charset=utf-8");
            sb.append("\r\n");
            stringBuffer.append(sb.toString());
            stringBuffer.append("\r\n");
            dataOutputStream.write(stringBuffer.toString().getBytes());
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i9 = fileInputStream.read(bArr);
                if (i9 == -1) {
                    break;
                }
                dataOutputStream.write(bArr, 0, i9);
            }
            fileInputStream.close();
            dataOutputStream.write("\r\n".getBytes());
            dataOutputStream.write(("--" + string + "--\r\n").getBytes());
            dataOutputStream.flush();
            dataOutputStream.close();
            int responseCode = httpsURLConnection.getResponseCode();
            outputStream.close();
            httpsURLConnection.disconnect();
            int i10 = this.f9181y + 400;
            this.f9181y = i10;
            m9707c(i10);
            return responseCode == 200 ? "1" : "0";
        } catch (MalformedURLException | IOException unused) {
            return "0";
        } catch (Exception e10) {
            e10.printStackTrace();
            return "0";
        }
    }

    /* renamed from: b */
    private void m9704b(int i9) {
        byte[] bArrM9701a = m9701a(i9);
        for (int i10 = 0; i10 < 4; i10++) {
            this.f9157M.add(Byte.valueOf(bArrM9701a[i10]));
        }
    }

    /* renamed from: c */
    private void m9708c(Location location) {
        if (System.currentTimeMillis() - this.f9159a < this.f9152H || location == null) {
            return;
        }
        if (location.hasSpeed() && location.getSpeed() > this.f9149E) {
            this.f9149E = location.getSpeed();
        }
        try {
            if (this.f9157M == null) {
                this.f9157M = new ArrayList();
                m9719i();
                m9711d(location);
            } else {
                m9713e(location);
            }
        } catch (Exception unused) {
        }
        this.f9156L++;
    }

    /* renamed from: d */
    private void m9712d(String str) throws IOException {
        try {
            File file = new File(C4279h.f10070a + "/grtcf.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                int i9 = randomAccessFile.readInt();
                randomAccessFile.seek(8L);
                int i10 = randomAccessFile.readInt();
                int i11 = 1;
                if (i10 < 4096) {
                    byte[] bArr = new byte[i10];
                    randomAccessFile.read(bArr, 0, i10);
                    String str2 = new String(bArr);
                    if (str2.contains(m9703b("%d_%02d_%02d")) && str2.contains(":")) {
                        try {
                            String[] strArrSplit = str2.split(":");
                            if (strArrSplit.length > 1) {
                                this.f9181y = Integer.valueOf(strArrSplit[1]).intValue();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                while (true) {
                    if (i11 > i9) {
                        break;
                    }
                    randomAccessFile.seek(i11 * 2048);
                    int i12 = randomAccessFile.readInt();
                    if (i12 <= 4096) {
                        byte[] bArr2 = new byte[i12];
                        randomAccessFile.read(bArr2, 0, i12);
                        String str3 = new String(bArr2);
                        if (str != null && str3.contains(str)) {
                            m9709c(str3);
                            break;
                        }
                    }
                    i11++;
                }
                randomAccessFile.close();
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: e */
    private boolean m9715e() throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        FileLock fileLockTryLock = null;
        fileChannel = null;
        RandomAccessFile randomAccessFile2 = null;
        boolean z9 = false;
        try {
            try {
                File file = new File(C4280i.m10616f() + File.separator + "gflk.dat");
                if (!file.exists()) {
                    file.createNewFile();
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        } catch (Throwable th) {
            th = th;
            randomAccessFile = null;
        }
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                fileLockTryLock = channel.tryLock();
            } catch (Exception unused3) {
                z9 = true;
            } catch (Throwable th2) {
                th = th2;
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
            return z9;
        } catch (Throwable th3) {
            th = th3;
        }
        return z9;
    }

    /* renamed from: j */
    private void m9720j() {
        if (System.currentTimeMillis() - this.f9182z > 86400000) {
            if (this.f9145A == null) {
                this.f9145A = new b();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(C4271b.m10541a().m10543a(false));
            stringBuffer.append(C4147b.m9579a().m9597d());
            this.f9145A.m9724a(stringBuffer.toString());
        }
        m9721k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m9705b(Location location) throws IOException {
        m9708c(location);
        m9718h();
    }

    /* renamed from: c */
    private void m9709c(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("on")) {
                    this.f9167k = jSONObject.getInt("on");
                }
                if (jSONObject.has("bash")) {
                    this.f9168l = jSONObject.getDouble("bash");
                }
                if (jSONObject.has(C2656b.f2123k)) {
                    this.f9169m = jSONObject.getString(C2656b.f2123k);
                }
                if (jSONObject.has("tcon")) {
                    this.f9170n = jSONObject.getInt("tcon");
                }
                if (jSONObject.has("tcsh")) {
                    this.f9171o = jSONObject.getInt("tcsh");
                }
                if (jSONObject.has("per")) {
                    this.f9172p = jSONObject.getInt("per");
                }
                if (jSONObject.has("chdron")) {
                    this.f9173q = jSONObject.getInt("chdron");
                }
                if (jSONObject.has("spsh")) {
                    this.f9174r = jSONObject.getDouble("spsh");
                }
                if (jSONObject.has("acsh")) {
                    this.f9175s = jSONObject.getDouble("acsh");
                }
                if (jSONObject.has("stspsh")) {
                    this.f9176t = jSONObject.getDouble("stspsh");
                }
                if (jSONObject.has("drstsh")) {
                    this.f9177u = jSONObject.getInt("drstsh");
                }
                if (jSONObject.has("stper")) {
                    this.f9178v = jSONObject.getInt("stper");
                }
                if (jSONObject.has("nondron")) {
                    this.f9179w = jSONObject.getInt("nondron");
                }
                if (jSONObject.has("nondrper")) {
                    this.f9180x = jSONObject.getInt("nondrper");
                }
                if (jSONObject.has("uptime")) {
                    this.f9182z = jSONObject.getLong("uptime");
                }
                m9721k();
            } catch (JSONException unused) {
            }
        }
    }

    /* renamed from: a */
    public void m9722a(final Location location) {
        if (!this.f9158N) {
            m9706c();
        }
        boolean z9 = ((double) C4178c.m9954a().m9962f()) < this.f9168l * 100.0d;
        if (this.f9167k == 1 && z9 && this.f9169m.contains(C4232b.m10311a(C4242f.m10413a().m10454g()))) {
            if (this.f9170n != 1 || this.f9181y <= this.f9171o) {
                this.f9153I.post(new Runnable() { // from class: com.baidu.location.b.i.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() throws IOException {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4158i.this.m9705b(location);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    private boolean m9700a(String str, Context context) {
        return true;
    }

    /* renamed from: a */
    private byte[] m9701a(int i9) {
        return new byte[]{(byte) (i9 & 255), (byte) ((65280 & i9) >> 8), (byte) ((16711680 & i9) >> 16), (byte) ((i9 & (-16777216)) >> 24)};
    }

    /* renamed from: a */
    private byte[] m9702a(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes();
        byte bNextInt = (byte) new SecureRandom().nextInt(255);
        byte bNextInt2 = (byte) new SecureRandom().nextInt(255);
        byte[] bArr = new byte[bytes.length + 2];
        int length = bytes.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            bArr[i10] = (byte) (bytes[i9] ^ bNextInt);
            i9++;
            i10++;
        }
        bArr[i10] = bNextInt;
        bArr[i10 + 1] = bNextInt2;
        return bArr;
    }

    /* renamed from: k */
    private void m9721k() {
    }
}
