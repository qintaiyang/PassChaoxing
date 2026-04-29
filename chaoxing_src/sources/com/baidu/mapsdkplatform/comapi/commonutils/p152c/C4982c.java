package com.baidu.mapsdkplatform.comapi.commonutils.p152c;

import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4982c {

    /* renamed from: d */
    private d f13962d;

    /* renamed from: b */
    private int f13960b = 1;

    /* renamed from: c */
    private List<RunnableC4981b> f13961c = new LinkedList();

    /* renamed from: a */
    private ExecutorService f13959a = Executors.newCachedThreadPool();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.c$b */
    public class b implements c {

        /* renamed from: a */
        private File f13963a;

        private b(File file) {
            this.f13963a = file;
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p152c.C4982c.c
        /* renamed from: a */
        public void mo14872a(RunnableC4981b runnableC4981b) {
            if (C4982c.this.f13961c == null || C4982c.this.f13961c.size() == 0 || runnableC4981b == null || !runnableC4981b.m14865a() || C4982c.this.f13961c == null) {
                return;
            }
            C4982c.this.f13961c.remove(runnableC4981b);
            if (C4982c.this.f13961c.size() == 0) {
                C4982c.this.f13962d.mo14875a(this.f13963a);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p152c.C4982c.c
        /* renamed from: b */
        public void mo14873b(RunnableC4981b runnableC4981b) {
            if (C4982c.this.f13961c == null || C4982c.this.f13961c.size() == 0 || runnableC4981b == null) {
                return;
            }
            C4982c.this.f13961c.clear();
            if (C4982c.this.f13962d != null) {
                C4982c.this.f13962d.mo14874a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.c$c */
    public interface c {
        /* renamed from: a */
        void mo14872a(RunnableC4981b runnableC4981b);

        /* renamed from: b */
        void mo14873b(RunnableC4981b runnableC4981b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.c$d */
    public interface d {
        /* renamed from: a */
        void mo14874a();

        /* renamed from: a */
        void mo14875a(File file);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.c$e */
    public static class e implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    /* renamed from: a */
    public void m14871a(String str, String str2, String str3, int i11, d dVar) throws IOException {
        if (i11 <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        this.f13960b = i11;
        this.f13962d = dVar;
        m14869a(str, str2, str3);
    }

    /* renamed from: a */
    private void m14869a(String str, String str2, String str3) throws IOException {
        String headerField;
        File file = new File(str2);
        if (file.exists() || file.mkdirs()) {
            HttpURLConnection httpURLConnectionM14866a = m14866a(str);
            if (httpURLConnectionM14866a != null) {
                try {
                    if (httpURLConnectionM14866a.getResponseCode() == 200) {
                        int contentLength = httpURLConnectionM14866a.getContentLength();
                        if (contentLength > 0) {
                            if (str3 != null || ((headerField = httpURLConnectionM14866a.getHeaderField("Content-Disposition")) != null && headerField.length() != 0 && (str3 = URLDecoder.decode(headerField.substring(headerField.indexOf("filename=") + 9), "UTF-8")) != null && str3.length() != 0)) {
                                File file2 = new File(file, str3);
                                RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                                randomAccessFile.setLength(contentLength);
                                randomAccessFile.close();
                                httpURLConnectionM14866a.disconnect();
                                int i11 = this.f13960b;
                                int i12 = contentLength % i11;
                                int i13 = contentLength / i11;
                                if (i12 != 0) {
                                    i13++;
                                }
                                m14868a(str, file2, i13, contentLength);
                                return;
                            }
                            return;
                        }
                        throw new RuntimeException("unKnow file length");
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            throw new RuntimeException("server no response.");
        }
    }

    /* renamed from: a */
    private void m14868a(String str, File file, int i11, int i12) {
        if (TextUtils.isEmpty(str) || file == null || i11 <= 0 || i12 <= 0) {
            return;
        }
        int i13 = 0;
        while (i13 < this.f13960b) {
            int i14 = i13 + 1;
            C4980a c4980a = new C4980a(i13, i13 * i11, (i14 * i11) - 1);
            if (i13 == this.f13960b - 1) {
                c4980a.m14863a(i12);
            }
            RunnableC4981b runnableC4981b = new RunnableC4981b(str, file, c4980a, new b(file));
            List<RunnableC4981b> list = this.f13961c;
            if (list != null) {
                list.add(runnableC4981b);
            }
            ExecutorService executorService = this.f13959a;
            if (executorService != null && !executorService.isShutdown()) {
                this.f13959a.submit(runnableC4981b);
            }
            i13 = i14;
        }
    }

    /* renamed from: a */
    private HttpURLConnection m14866a(String str) throws IOException {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(str);
            if (HttpClient.isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setHostnameVerifier(new e());
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            }
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            return httpURLConnection;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
