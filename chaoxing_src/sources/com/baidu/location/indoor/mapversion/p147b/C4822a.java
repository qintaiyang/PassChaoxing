package com.baidu.location.indoor.mapversion.p147b;

import android.content.Context;
import android.location.Location;
import com.baidu.location.p143h.C4801d;
import com.baidu.location.p143h.C4806i;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.net.URL;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* renamed from: com.baidu.location.indoor.mapversion.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4822a {

    /* renamed from: a */
    private static C4822a f12249a;

    /* renamed from: b */
    private c f12250b;

    /* renamed from: c */
    private String f12251c;

    /* renamed from: e */
    private String f12253e;

    /* renamed from: f */
    private b f12254f;

    /* renamed from: d */
    private boolean f12252d = false;

    /* renamed from: g */
    private String f12255g = "gcj02";

    /* renamed from: h */
    private boolean f12256h = false;

    /* renamed from: k */
    private d f12259k = null;

    /* renamed from: i */
    private HashMap<String, d> f12257i = new HashMap<>();

    /* renamed from: j */
    private HashMap<String, double[][]> f12258j = new HashMap<>();

    @NBSInstrumented
    /* renamed from: com.baidu.location.indoor.mapversion.b.a$b */
    public class b extends Thread {

        /* renamed from: b */
        private String f12271b;

        /* renamed from: c */
        private String f12272c;

        /* JADX WARN: Removed duplicated region for block: B:34:0x0142 A[Catch: Exception -> 0x0019, TRY_LEAVE, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0001, B:5:0x0012, B:11:0x001f, B:14:0x0076, B:16:0x008c, B:17:0x00ad, B:19:0x00b3, B:20:0x00b7, B:22:0x00c7, B:32:0x013a, B:34:0x0142, B:23:0x00e1, B:26:0x00ec, B:29:0x011d, B:10:0x001c), top: B:39:0x0001 }] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws IOException {
            String str;
            boolean zM14186d;
            try {
                File file = new File(C4822a.this.f12253e);
                if (!file.exists() || !file.isDirectory()) {
                    file.mkdirs();
                }
                HttpsURLConnection.setDefaultSSLSocketFactory(C4806i.m13906k());
                URL url = new URL(C4801d.f11736f);
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setHostnameVerifier(new e(url));
                httpsURLConnection.addRequestProperty("Accept-encoding", "gzip");
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("bldg=");
                sb2.append(this.f12271b);
                sb2.append("&md5=");
                String str2 = this.f12272c;
                if (str2 == null) {
                    str2 = "null";
                }
                sb2.append(str2);
                outputStream.write(sb2.toString().getBytes());
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    String headerField = httpsURLConnection.getHeaderField("Hash");
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    File file2 = new File(file, C4822a.this.m14177a(this.f12271b, headerField));
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i11 = inputStream.read(bArr);
                        if (i11 < 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i11);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    if (C4822a.m14176a(file2).equalsIgnoreCase(headerField)) {
                        C4822a.this.m14181b(this.f12271b, this.f12272c);
                        C4822a.this.f12251c = this.f12271b;
                        zM14186d = C4822a.this.m14186d();
                        str = "OK";
                        if (C4822a.this.f12250b != null) {
                            C4822a.this.f12250b.mo14077a(zM14186d, str);
                        }
                    } else {
                        str = "Download failed";
                        file2.delete();
                        zM14186d = false;
                        if (C4822a.this.f12250b != null) {
                        }
                    }
                } else if (responseCode == 304) {
                    C4822a.this.f12251c = this.f12271b;
                    zM14186d = C4822a.this.m14186d();
                    str = "No roadnet update for " + this.f12271b + "," + this.f12272c;
                    if (C4822a.this.f12250b != null) {
                    }
                } else {
                    if (responseCode == 204) {
                        str = "Not found bldg " + this.f12271b;
                        C4822a.this.f12256h = true;
                    } else {
                        str = null;
                    }
                    zM14186d = false;
                    if (C4822a.this.f12250b != null) {
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            C4822a.this.f12252d = false;
        }

        public b(String str, String str2) {
            this.f12271b = str;
            this.f12272c = str2;
        }
    }

    /* renamed from: com.baidu.location.indoor.mapversion.b.a$c */
    public interface c {
        /* renamed from: a */
        void mo14077a(boolean z11, String str);
    }

    /* renamed from: com.baidu.location.indoor.mapversion.b.a$d */
    public static class d implements Serializable {

        /* renamed from: a */
        public String f12273a;

        /* renamed from: b */
        public String f12274b;

        /* renamed from: d */
        public a f12276d;

        /* renamed from: f */
        public a f12278f;

        /* renamed from: h */
        public short[][] f12280h;

        /* renamed from: c */
        public String f12275c = "0|3";

        /* renamed from: e */
        public a f12277e;

        /* renamed from: g */
        public a f12279g = this.f12277e;

        /* renamed from: i */
        private String f12281i = "gcj02";

        /* renamed from: a */
        public double m14202a(double d11) {
            a aVar = this.f12279g;
            return (d11 + aVar.f12265d) * aVar.f12264c;
        }

        /* renamed from: b */
        public double m14205b(double d11) {
            a aVar = this.f12279g;
            return (d11 + aVar.f12267f) * aVar.f12266e;
        }

        /* renamed from: a */
        public a m14203a() {
            return this.f12279g;
        }

        /* renamed from: b */
        public void m14206b(String str) {
            String[] strArrSplit = str.split("\\t");
            this.f12274b = strArrSplit[1];
            this.f12276d = new a(strArrSplit[2]);
            this.f12278f = new a(strArrSplit[3]);
            a aVar = new a(strArrSplit[4]);
            this.f12277e = aVar;
            this.f12279g = aVar;
            this.f12280h = (short[][]) Array.newInstance((Class<?>) Short.TYPE, (int) aVar.f12268g, (int) aVar.f12269h);
            for (int i11 = 0; i11 < this.f12279g.f12268g; i11++) {
                int i12 = 0;
                while (true) {
                    if (i12 < this.f12279g.f12269h) {
                        this.f12280h[i11][i12] = (short) (strArrSplit[5].charAt((((int) r5) * i11) + i12) - '0');
                        i12++;
                    }
                }
            }
            if (strArrSplit.length >= 7) {
                this.f12275c = strArrSplit[6];
            }
        }

        /* renamed from: c */
        public double m14207c(double d11) {
            a aVar = this.f12279g;
            return (d11 / aVar.f12264c) - aVar.f12265d;
        }

        /* renamed from: d */
        public double m14208d(double d11) {
            a aVar = this.f12279g;
            return (d11 / aVar.f12266e) - aVar.f12267f;
        }

        public d(String str) {
            this.f12273a = str;
        }

        /* renamed from: a */
        public void m14204a(String str) {
            a aVar;
            if (str != null) {
                String lowerCase = str.toLowerCase();
                this.f12281i = lowerCase;
                if (lowerCase.startsWith("wgs84")) {
                    aVar = this.f12276d;
                } else if (this.f12281i.startsWith("bd09")) {
                    aVar = this.f12278f;
                } else if (!this.f12281i.startsWith("gcj02")) {
                    return;
                } else {
                    aVar = this.f12277e;
                }
                this.f12279g = aVar;
            }
        }
    }

    /* renamed from: com.baidu.location.indoor.mapversion.b.a$e */
    public static class e implements HostnameVerifier {

        /* renamed from: a */
        private URL f12282a;

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f12282a.getHost().equals(str);
        }

        public e(URL url) {
            this.f12282a = url;
        }
    }

    /* renamed from: a */
    public static C4822a m14171a() {
        return f12249a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public String m14185d(String str) {
        return str;
    }

    /* renamed from: b */
    public d m14197b(String str) {
        return this.f12257i.get(str.toLowerCase());
    }

    /* renamed from: com.baidu.location.indoor.mapversion.b.a$a */
    public static class a {

        /* renamed from: a */
        public double f12262a;

        /* renamed from: b */
        public double f12263b;

        /* renamed from: c */
        public double f12264c;

        /* renamed from: d */
        public double f12265d;

        /* renamed from: e */
        public double f12266e;

        /* renamed from: f */
        public double f12267f;

        /* renamed from: g */
        public double f12268g;

        /* renamed from: h */
        public double f12269h;

        public a(String str) {
            m14201a(str);
        }

        /* renamed from: a */
        public void m14201a(String str) {
            String[] strArrSplit = str.trim().split("\\|");
            this.f12262a = Double.valueOf(strArrSplit[0]).doubleValue();
            this.f12263b = Double.valueOf(strArrSplit[1]).doubleValue();
            this.f12264c = Double.valueOf(strArrSplit[2]).doubleValue();
            this.f12265d = Double.valueOf(strArrSplit[3]).doubleValue();
            this.f12266e = Double.valueOf(strArrSplit[4]).doubleValue();
            this.f12267f = Double.valueOf(strArrSplit[5]).doubleValue();
            this.f12268g = Double.valueOf(strArrSplit[6]).doubleValue();
            this.f12269h = Double.valueOf(strArrSplit[7]).doubleValue();
        }
    }

    /* renamed from: a */
    public static C4822a m14172a(Context context) {
        if (f12249a == null) {
            f12249a = new C4822a(context);
        }
        return f12249a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m14186d() throws IOException {
        String str = this.f12251c;
        if (str == null) {
            return false;
        }
        File fileM14188f = m14188f(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (!C4824c.m14214a(fileM14188f, byteArrayOutputStream)) {
            return false;
        }
        this.f12257i.clear();
        this.f12258j.clear();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.split("\\t")[1].split("_")[0].equals(MapBundleKey.MapObjKey.OBJ_GEO)) {
                    m14192j(line);
                } else {
                    d dVar = new d(this.f12251c);
                    dVar.m14206b(line);
                    dVar.m14204a(this.f12255g);
                    this.f12257i.put(dVar.f12274b.toLowerCase(), dVar);
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        bufferedReader.close();
        return true;
    }

    /* renamed from: e */
    private String m14187e(final String str) {
        File file = new File(this.f12253e);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.baidu.location.indoor.mapversion.b.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str2) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(C4822a.this.m14185d(str));
                    sb2.append("_");
                    return str2.startsWith(sb2.toString());
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length == 1) {
                String[] strArrSplit = fileArrListFiles[0].getName().split("_");
                if (strArrSplit.length < 2) {
                    return null;
                }
                return strArrSplit[1];
            }
            for (int i11 = 0; fileArrListFiles != null && i11 < fileArrListFiles.length; i11++) {
                fileArrListFiles[i11].delete();
            }
        }
        return null;
    }

    /* renamed from: i */
    private ArrayList<Double> m14191i(String str) {
        double dDoubleValue;
        ArrayList<Double> arrayList = new ArrayList<>();
        int i11 = 0;
        while (i11 < str.length()) {
            if (str.charAt(i11) == ',') {
                int i12 = i11 + 1;
                i11 += 2;
                dDoubleValue = Integer.valueOf(str.substring(i12, i11)).intValue();
            } else if (str.charAt(i11) == '.') {
                int i13 = i11 + 1;
                i11 += 4;
                dDoubleValue = Double.valueOf(str.substring(i13, i11)).doubleValue();
            } else {
                int i14 = i11 + 2;
                double dIntValue = Integer.valueOf(str.substring(i11, i14)).intValue();
                i11 = i14;
                dDoubleValue = dIntValue;
            }
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    /* renamed from: j */
    private void m14192j(String str) {
        String[] strArrSplit = str.split("\\t");
        String lowerCase = strArrSplit[1].split("_")[1].toLowerCase();
        try {
            if (this.f12257i.containsKey(lowerCase)) {
                ArrayList<Double> arrayListM14191i = m14191i(strArrSplit[5]);
                int length = this.f12257i.get(lowerCase).f12280h.length;
                int length2 = this.f12257i.get(lowerCase).f12280h[0].length;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length2);
                int i11 = 0;
                for (int i12 = 0; i12 < length; i12++) {
                    for (int i13 = 0; i13 < length2; i13++) {
                        if (this.f12257i.get(lowerCase).f12280h[i12][i13] <= 0 || this.f12257i.get(lowerCase).f12280h[i12][i13] == 9) {
                            dArr[i12][i13] = 0.0d;
                        } else {
                            dArr[i12][i13] = arrayListM14191i.get(i11).doubleValue();
                            i11++;
                        }
                    }
                }
                this.f12258j.put(lowerCase.toLowerCase(), dArr);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: k */
    private void m14193k(String str) {
        if (this.f12252d) {
            return;
        }
        this.f12252d = true;
        b bVar = new b(str, m14187e(str));
        this.f12254f = bVar;
        bVar.start();
    }

    /* renamed from: c */
    public d m14199c() {
        return this.f12259k;
    }

    private C4822a(Context context) {
        this.f12253e = "rn";
        this.f12253e = new File(context.getCacheDir(), this.f12253e).getAbsolutePath();
    }

    /* renamed from: f */
    private File m14188f(String str) {
        return new File(this.f12253e + "/" + m14177a(str, m14187e(str)));
    }

    /* renamed from: g */
    private boolean m14189g(String str) {
        File fileM14188f = m14188f(str);
        if (fileM14188f.exists() && fileM14188f.length() > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    private boolean m14190h(String str) {
        if (System.currentTimeMillis() - m14188f(str).lastModified() > 1296000000) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public void m14198b() {
        this.f12257i.clear();
        this.f12258j.clear();
        this.f12251c = null;
        this.f12252d = false;
    }

    /* renamed from: c */
    public double[][] m14200c(String str) {
        return this.f12258j.get(str.toLowerCase());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14181b(String str, String str2) {
        try {
            File file = new File(this.f12253e + "/" + m14177a(str, str2));
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m14176a(File file) throws NoSuchAlgorithmException, IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(map);
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            fileInputStream.close();
            for (int length = 32 - string.length(); length > 0; length--) {
                string = "0" + string;
            }
            return string;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m14177a(String str, String str2) {
        return m14185d(str) + "_" + str2;
    }

    /* renamed from: a */
    public void m14194a(double d11, double d12) {
        if (this.f12259k == null) {
            Location.distanceBetween(d12, d11, d12, d11 + 0.01d, new float[2]);
            Location.distanceBetween(d12, d11, d12 + 0.01d, d11, new float[2]);
            d dVar = new d("outdoor");
            this.f12259k = dVar;
            dVar.f12274b = "out";
            dVar.f12279g = new a("0|1.0|" + (r9[0] / 0.01d) + "|" + (-d11) + "|" + (r10[0] / 0.01d) + "|" + (-d12) + "|0|0");
        }
    }

    /* renamed from: a */
    public void m14195a(String str) {
        this.f12255g = str;
    }

    /* renamed from: a */
    public void m14196a(String str, c cVar) {
        String str2 = this.f12251c;
        if ((str2 == null || !str.equals(str2)) && !this.f12256h) {
            this.f12250b = cVar;
            if (!m14189g(str) || m14190h(str)) {
                m14193k(str);
                return;
            }
            this.f12251c = str;
            m14186d();
            c cVar2 = this.f12250b;
            if (cVar2 != null) {
                cVar2.mo14077a(true, "OK");
            }
        }
    }
}
