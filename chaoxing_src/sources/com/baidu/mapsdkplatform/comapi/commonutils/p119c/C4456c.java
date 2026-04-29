package com.baidu.mapsdkplatform.comapi.commonutils.p119c;

import android.text.TextUtils;
import anet.channel.request.Request;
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
public class C4456c {

    /* renamed from: d */
    private d f12235d;

    /* renamed from: b */
    private int f12233b = 1;

    /* renamed from: c */
    private List<RunnableC4455b> f12234c = new LinkedList();

    /* renamed from: a */
    private ExecutorService f12232a = Executors.newCachedThreadPool();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.c$b */
    public class b implements c {

        /* renamed from: a */
        private File f12236a;

        private b(File file) {
            this.f12236a = file;
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p119c.C4456c.c
        /* renamed from: a */
        public void mo11591a(RunnableC4455b runnableC4455b) {
            if (C4456c.this.f12234c == null || C4456c.this.f12234c.size() == 0 || runnableC4455b == null || !runnableC4455b.m11584a() || C4456c.this.f12234c == null) {
                return;
            }
            C4456c.this.f12234c.remove(runnableC4455b);
            if (C4456c.this.f12234c.size() == 0) {
                C4456c.this.f12235d.mo11594a(this.f12236a);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p119c.C4456c.c
        /* renamed from: b */
        public void mo11592b(RunnableC4455b runnableC4455b) {
            if (C4456c.this.f12234c == null || C4456c.this.f12234c.size() == 0 || runnableC4455b == null) {
                return;
            }
            C4456c.this.f12234c.clear();
            if (C4456c.this.f12235d != null) {
                C4456c.this.f12235d.mo11593a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.c$c */
    public interface c {
        /* renamed from: a */
        void mo11591a(RunnableC4455b runnableC4455b);

        /* renamed from: b */
        void mo11592b(RunnableC4455b runnableC4455b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.c$d */
    public interface d {
        /* renamed from: a */
        void mo11593a();

        /* renamed from: a */
        void mo11594a(File file);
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
    public void m11590a(String str, String str2, String str3, int i9, d dVar) throws IOException {
        if (i9 <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        this.f12233b = i9;
        this.f12235d = dVar;
        m11588a(str, str2, str3);
    }

    /* renamed from: a */
    private void m11588a(String str, String str2, String str3) throws IOException {
        String headerField;
        File file = new File(str2);
        if (file.exists() || file.mkdirs()) {
            HttpURLConnection httpURLConnectionM11585a = m11585a(str);
            if (httpURLConnectionM11585a != null) {
                try {
                    if (httpURLConnectionM11585a.getResponseCode() == 200) {
                        int contentLength = httpURLConnectionM11585a.getContentLength();
                        if (contentLength > 0) {
                            if (str3 != null || ((headerField = httpURLConnectionM11585a.getHeaderField("Content-Disposition")) != null && headerField.length() != 0 && (str3 = URLDecoder.decode(headerField.substring(headerField.indexOf("filename=") + 9), "UTF-8")) != null && str3.length() != 0)) {
                                File file2 = new File(file, str3);
                                RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                                randomAccessFile.setLength(contentLength);
                                randomAccessFile.close();
                                httpURLConnectionM11585a.disconnect();
                                int i9 = this.f12233b;
                                int i10 = contentLength % i9;
                                int i11 = contentLength / i9;
                                if (i10 != 0) {
                                    i11++;
                                }
                                m11587a(str, file2, i11, contentLength);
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
    private void m11587a(String str, File file, int i9, int i10) {
        if (TextUtils.isEmpty(str) || file == null || i9 <= 0 || i10 <= 0) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f12233b) {
            int i12 = i11 + 1;
            C4454a c4454a = new C4454a(i11, i11 * i9, (i12 * i9) - 1);
            if (i11 == this.f12233b - 1) {
                c4454a.m11582a(i10);
            }
            RunnableC4455b runnableC4455b = new RunnableC4455b(str, file, c4454a, new b(file));
            List<RunnableC4455b> list = this.f12234c;
            if (list != null) {
                list.add(runnableC4455b);
            }
            ExecutorService executorService = this.f12232a;
            if (executorService != null && !executorService.isShutdown()) {
                this.f12232a.submit(runnableC4455b);
            }
            i11 = i12;
        }
    }

    /* renamed from: a */
    private HttpURLConnection m11585a(String str) throws IOException {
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
            httpURLConnection.setRequestMethod(Request.Method.GET);
            httpURLConnection.connect();
            return httpURLConnection;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
