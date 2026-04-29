package com.baidu.location.indoor.mapversion.p114b;

import android.content.Context;
import android.location.Location;
import anet.channel.request.Request;
import anet.channel.util.HttpConstant;
import com.baidu.location.p110h.C4275d;
import com.baidu.location.p110h.C4280i;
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
public class C4296a {

    /* renamed from: a */
    private static C4296a f10522a;

    /* renamed from: b */
    private c f10523b;

    /* renamed from: c */
    private String f10524c;

    /* renamed from: e */
    private String f10526e;

    /* renamed from: f */
    private b f10527f;

    /* renamed from: d */
    private boolean f10525d = false;

    /* renamed from: g */
    private String f10528g = "gcj02";

    /* renamed from: h */
    private boolean f10529h = false;

    /* renamed from: k */
    private d f10532k = null;

    /* renamed from: i */
    private HashMap<String, d> f10530i = new HashMap<>();

    /* renamed from: j */
    private HashMap<String, double[][]> f10531j = new HashMap<>();

    @NBSInstrumented
    /* renamed from: com.baidu.location.indoor.mapversion.b.a$b */
    public class b extends Thread {

        /* renamed from: b */
        private String f10544b;

        /* renamed from: c */
        private String f10545c;

        /* JADX WARN: Removed duplicated region for block: B:34:0x0142 A[Catch: Exception -> 0x0019, TRY_LEAVE, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0001, B:5:0x0012, B:11:0x001f, B:14:0x0076, B:16:0x008c, B:17:0x00ad, B:19:0x00b3, B:20:0x00b7, B:22:0x00c7, B:32:0x013a, B:34:0x0142, B:23:0x00e1, B:26:0x00ec, B:29:0x011d, B:10:0x001c), top: B:39:0x0001 }] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws IOException {
            String str;
            boolean zM10905d;
            try {
                File file = new File(C4296a.this.f10526e);
                if (!file.exists() || !file.isDirectory()) {
                    file.mkdirs();
                }
                HttpsURLConnection.setDefaultSSLSocketFactory(C4280i.m10625k());
                URL url = new URL(C4275d.f10009f);
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod(Request.Method.POST);
                httpsURLConnection.setHostnameVerifier(new e(url));
                httpsURLConnection.addRequestProperty("Accept-encoding", HttpConstant.GZIP);
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                StringBuilder sb = new StringBuilder();
                sb.append("bldg=");
                sb.append(this.f10544b);
                sb.append("&md5=");
                String str2 = this.f10545c;
                if (str2 == null) {
                    str2 = "null";
                }
                sb.append(str2);
                outputStream.write(sb.toString().getBytes());
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    String headerField = httpsURLConnection.getHeaderField("Hash");
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    File file2 = new File(file, C4296a.this.m10896a(this.f10544b, headerField));
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i9 = inputStream.read(bArr);
                        if (i9 < 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i9);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    if (C4296a.m10895a(file2).equalsIgnoreCase(headerField)) {
                        C4296a.this.m10900b(this.f10544b, this.f10545c);
                        C4296a.this.f10524c = this.f10544b;
                        zM10905d = C4296a.this.m10905d();
                        str = "OK";
                        if (C4296a.this.f10523b != null) {
                            C4296a.this.f10523b.mo10796a(zM10905d, str);
                        }
                    } else {
                        str = "Download failed";
                        file2.delete();
                        zM10905d = false;
                        if (C4296a.this.f10523b != null) {
                        }
                    }
                } else if (responseCode == 304) {
                    C4296a.this.f10524c = this.f10544b;
                    zM10905d = C4296a.this.m10905d();
                    str = "No roadnet update for " + this.f10544b + "," + this.f10545c;
                    if (C4296a.this.f10523b != null) {
                    }
                } else {
                    if (responseCode == 204) {
                        str = "Not found bldg " + this.f10544b;
                        C4296a.this.f10529h = true;
                    } else {
                        str = null;
                    }
                    zM10905d = false;
                    if (C4296a.this.f10523b != null) {
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            C4296a.this.f10525d = false;
        }

        public b(String str, String str2) {
            this.f10544b = str;
            this.f10545c = str2;
        }
    }

    /* renamed from: com.baidu.location.indoor.mapversion.b.a$c */
    public interface c {
        /* renamed from: a */
        void mo10796a(boolean z9, String str);
    }

    /* renamed from: com.baidu.location.indoor.mapversion.b.a$d */
    public static class d implements Serializable {

        /* renamed from: a */
        public String f10546a;

        /* renamed from: b */
        public String f10547b;

        /* renamed from: d */
        public a f10549d;

        /* renamed from: f */
        public a f10551f;

        /* renamed from: h */
        public short[][] f10553h;

        /* renamed from: c */
        public String f10548c = "0|3";

        /* renamed from: e */
        public a f10550e;

        /* renamed from: g */
        public a f10552g = this.f10550e;

        /* renamed from: i */
        private String f10554i = "gcj02";

        /* renamed from: a */
        public double m10921a(double d10) {
            a aVar = this.f10552g;
            return (d10 + aVar.f10538d) * aVar.f10537c;
        }

        /* renamed from: b */
        public double m10924b(double d10) {
            a aVar = this.f10552g;
            return (d10 + aVar.f10540f) * aVar.f10539e;
        }

        /* renamed from: a */
        public a m10922a() {
            return this.f10552g;
        }

        /* renamed from: b */
        public void m10925b(String str) {
            String[] strArrSplit = str.split("\\t");
            this.f10547b = strArrSplit[1];
            this.f10549d = new a(strArrSplit[2]);
            this.f10551f = new a(strArrSplit[3]);
            a aVar = new a(strArrSplit[4]);
            this.f10550e = aVar;
            this.f10552g = aVar;
            this.f10553h = (short[][]) Array.newInstance((Class<?>) Short.TYPE, (int) aVar.f10541g, (int) aVar.f10542h);
            for (int i9 = 0; i9 < this.f10552g.f10541g; i9++) {
                int i10 = 0;
                while (true) {
                    if (i10 < this.f10552g.f10542h) {
                        this.f10553h[i9][i10] = (short) (strArrSplit[5].charAt((((int) r5) * i9) + i10) - '0');
                        i10++;
                    }
                }
            }
            if (strArrSplit.length >= 7) {
                this.f10548c = strArrSplit[6];
            }
        }

        /* renamed from: c */
        public double m10926c(double d10) {
            a aVar = this.f10552g;
            return (d10 / aVar.f10537c) - aVar.f10538d;
        }

        /* renamed from: d */
        public double m10927d(double d10) {
            a aVar = this.f10552g;
            return (d10 / aVar.f10539e) - aVar.f10540f;
        }

        public d(String str) {
            this.f10546a = str;
        }

        /* renamed from: a */
        public void m10923a(String str) {
            a aVar;
            if (str != null) {
                String lowerCase = str.toLowerCase();
                this.f10554i = lowerCase;
                if (lowerCase.startsWith("wgs84")) {
                    aVar = this.f10549d;
                } else if (this.f10554i.startsWith("bd09")) {
                    aVar = this.f10551f;
                } else if (!this.f10554i.startsWith("gcj02")) {
                    return;
                } else {
                    aVar = this.f10550e;
                }
                this.f10552g = aVar;
            }
        }
    }

    /* renamed from: com.baidu.location.indoor.mapversion.b.a$e */
    public static class e implements HostnameVerifier {

        /* renamed from: a */
        private URL f10555a;

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f10555a.getHost().equals(str);
        }

        public e(URL url) {
            this.f10555a = url;
        }
    }

    /* renamed from: a */
    public static C4296a m10890a() {
        return f10522a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public String m10904d(String str) {
        return str;
    }

    /* renamed from: b */
    public d m10916b(String str) {
        return this.f10530i.get(str.toLowerCase());
    }

    /* renamed from: com.baidu.location.indoor.mapversion.b.a$a */
    public static class a {

        /* renamed from: a */
        public double f10535a;

        /* renamed from: b */
        public double f10536b;

        /* renamed from: c */
        public double f10537c;

        /* renamed from: d */
        public double f10538d;

        /* renamed from: e */
        public double f10539e;

        /* renamed from: f */
        public double f10540f;

        /* renamed from: g */
        public double f10541g;

        /* renamed from: h */
        public double f10542h;

        public a(String str) {
            m10920a(str);
        }

        /* renamed from: a */
        public void m10920a(String str) {
            String[] strArrSplit = str.trim().split("\\|");
            this.f10535a = Double.valueOf(strArrSplit[0]).doubleValue();
            this.f10536b = Double.valueOf(strArrSplit[1]).doubleValue();
            this.f10537c = Double.valueOf(strArrSplit[2]).doubleValue();
            this.f10538d = Double.valueOf(strArrSplit[3]).doubleValue();
            this.f10539e = Double.valueOf(strArrSplit[4]).doubleValue();
            this.f10540f = Double.valueOf(strArrSplit[5]).doubleValue();
            this.f10541g = Double.valueOf(strArrSplit[6]).doubleValue();
            this.f10542h = Double.valueOf(strArrSplit[7]).doubleValue();
        }
    }

    /* renamed from: a */
    public static C4296a m10891a(Context context) {
        if (f10522a == null) {
            f10522a = new C4296a(context);
        }
        return f10522a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m10905d() throws IOException {
        String str = this.f10524c;
        if (str == null) {
            return false;
        }
        File fileM10907f = m10907f(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (!C4298c.m10933a(fileM10907f, byteArrayOutputStream)) {
            return false;
        }
        this.f10530i.clear();
        this.f10531j.clear();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.split("\\t")[1].split("_")[0].equals(MapBundleKey.MapObjKey.OBJ_GEO)) {
                    m10911j(line);
                } else {
                    d dVar = new d(this.f10524c);
                    dVar.m10925b(line);
                    dVar.m10923a(this.f10528g);
                    this.f10530i.put(dVar.f10547b.toLowerCase(), dVar);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        bufferedReader.close();
        return true;
    }

    /* renamed from: e */
    private String m10906e(final String str) {
        File file = new File(this.f10526e);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.baidu.location.indoor.mapversion.b.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(C4296a.this.m10904d(str));
                    sb.append("_");
                    return str2.startsWith(sb.toString());
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length == 1) {
                String[] strArrSplit = fileArrListFiles[0].getName().split("_");
                if (strArrSplit.length < 2) {
                    return null;
                }
                return strArrSplit[1];
            }
            for (int i9 = 0; fileArrListFiles != null && i9 < fileArrListFiles.length; i9++) {
                fileArrListFiles[i9].delete();
            }
        }
        return null;
    }

    /* renamed from: i */
    private ArrayList<Double> m10910i(String str) {
        double dDoubleValue;
        ArrayList<Double> arrayList = new ArrayList<>();
        int i9 = 0;
        while (i9 < str.length()) {
            if (str.charAt(i9) == ',') {
                int i10 = i9 + 1;
                i9 += 2;
                dDoubleValue = Integer.valueOf(str.substring(i10, i9)).intValue();
            } else if (str.charAt(i9) == '.') {
                int i11 = i9 + 1;
                i9 += 4;
                dDoubleValue = Double.valueOf(str.substring(i11, i9)).doubleValue();
            } else {
                int i12 = i9 + 2;
                double dIntValue = Integer.valueOf(str.substring(i9, i12)).intValue();
                i9 = i12;
                dDoubleValue = dIntValue;
            }
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    /* renamed from: j */
    private void m10911j(String str) {
        String[] strArrSplit = str.split("\\t");
        String lowerCase = strArrSplit[1].split("_")[1].toLowerCase();
        try {
            if (this.f10530i.containsKey(lowerCase)) {
                ArrayList<Double> arrayListM10910i = m10910i(strArrSplit[5]);
                int length = this.f10530i.get(lowerCase).f10553h.length;
                int length2 = this.f10530i.get(lowerCase).f10553h[0].length;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length2);
                int i9 = 0;
                for (int i10 = 0; i10 < length; i10++) {
                    for (int i11 = 0; i11 < length2; i11++) {
                        if (this.f10530i.get(lowerCase).f10553h[i10][i11] <= 0 || this.f10530i.get(lowerCase).f10553h[i10][i11] == 9) {
                            dArr[i10][i11] = 0.0d;
                        } else {
                            dArr[i10][i11] = arrayListM10910i.get(i9).doubleValue();
                            i9++;
                        }
                    }
                }
                this.f10531j.put(lowerCase.toLowerCase(), dArr);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: k */
    private void m10912k(String str) {
        if (this.f10525d) {
            return;
        }
        this.f10525d = true;
        b bVar = new b(str, m10906e(str));
        this.f10527f = bVar;
        bVar.start();
    }

    /* renamed from: c */
    public d m10918c() {
        return this.f10532k;
    }

    private C4296a(Context context) {
        this.f10526e = "rn";
        this.f10526e = new File(context.getCacheDir(), this.f10526e).getAbsolutePath();
    }

    /* renamed from: f */
    private File m10907f(String str) {
        return new File(this.f10526e + "/" + m10896a(str, m10906e(str)));
    }

    /* renamed from: g */
    private boolean m10908g(String str) {
        File fileM10907f = m10907f(str);
        if (fileM10907f.exists() && fileM10907f.length() > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    private boolean m10909h(String str) {
        if (System.currentTimeMillis() - m10907f(str).lastModified() > 1296000000) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public void m10917b() {
        this.f10530i.clear();
        this.f10531j.clear();
        this.f10524c = null;
        this.f10525d = false;
    }

    /* renamed from: c */
    public double[][] m10919c(String str) {
        return this.f10531j.get(str.toLowerCase());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10900b(String str, String str2) {
        try {
            File file = new File(this.f10526e + "/" + m10896a(str, str2));
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m10895a(File file) throws NoSuchAlgorithmException, IOException {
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
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m10896a(String str, String str2) {
        return m10904d(str) + "_" + str2;
    }

    /* renamed from: a */
    public void m10913a(double d10, double d11) {
        if (this.f10532k == null) {
            Location.distanceBetween(d11, d10, d11, d10 + 0.01d, new float[2]);
            Location.distanceBetween(d11, d10, d11 + 0.01d, d10, new float[2]);
            d dVar = new d("outdoor");
            this.f10532k = dVar;
            dVar.f10547b = "out";
            dVar.f10552g = new a("0|1.0|" + (r9[0] / 0.01d) + "|" + (-d10) + "|" + (r10[0] / 0.01d) + "|" + (-d11) + "|0|0");
        }
    }

    /* renamed from: a */
    public void m10914a(String str) {
        this.f10528g = str;
    }

    /* renamed from: a */
    public void m10915a(String str, c cVar) throws IOException {
        String str2 = this.f10524c;
        if ((str2 == null || !str.equals(str2)) && !this.f10529h) {
            this.f10523b = cVar;
            if (!m10908g(str) || m10909h(str)) {
                m10912k(str);
                return;
            }
            this.f10524c = str;
            m10905d();
            c cVar2 = this.f10523b;
            if (cVar2 != null) {
                cVar2.mo10796a(true, "OK");
            }
        }
    }
}
