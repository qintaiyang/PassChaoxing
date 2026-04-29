package com.baidu.mapsdkplatform.comapi.commonutils.p119c;

import anet.channel.request.Request;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.commonutils.p119c.C4456c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC4455b implements Runnable {

    /* renamed from: a */
    private String f12227a;

    /* renamed from: b */
    private File f12228b;

    /* renamed from: c */
    private C4454a f12229c;

    /* renamed from: d */
    private C4456c.c f12230d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: e */
    private volatile boolean f12231e = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.b$a */
    public static class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public RunnableC4455b(String str, File file, C4454a c4454a, C4456c.c cVar) {
        this.f12227a = str;
        this.f12228b = file;
        this.f12229c = c4454a;
        this.f12230d = cVar;
    }

    /* renamed from: a */
    public boolean m11584a() {
        return this.f12231e;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ea A[Catch: IOException -> 0x00e6, TRY_LEAVE, TryCatch #3 {IOException -> 0x00e6, blocks: (B:44:0x00e2, B:48:0x00ea), top: B:56:0x00e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        RandomAccessFile randomAccessFile;
        HttpURLConnection httpURLConnection;
        NBSRunnableInstrumentation.preRunMethod(this);
        InputStream inputStream = null;
        try {
            URL url = new URL(this.f12227a);
            if (HttpClient.isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setHostnameVerifier(new a());
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            }
            httpURLConnection.setRequestMethod(Request.Method.GET);
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setRequestProperty("Range", "bytes=" + this.f12229c.m11583b() + "-" + this.f12229c.m11581a());
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            randomAccessFile = new RandomAccessFile(this.f12228b, "rw");
            try {
                try {
                    randomAccessFile.seek(this.f12229c.m11583b());
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200 || responseCode == 206) {
                        byte[] bArr = new byte[1048576];
                        inputStream = httpURLConnection.getInputStream();
                        while (true) {
                            int i9 = inputStream.read(bArr);
                            if (i9 == -1) {
                                break;
                            } else {
                                randomAccessFile.write(bArr, 0, i9);
                            }
                        }
                    }
                    this.f12231e = true;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    randomAccessFile.close();
                } catch (Exception unused) {
                    this.f12231e = false;
                    this.f12230d.mo11592b(this);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    this.f12230d.mo11591a(this);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th;
                    }
                }
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th;
            }
        } catch (Exception unused2) {
            randomAccessFile = null;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
            if (inputStream != null) {
            }
            if (randomAccessFile != null) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th;
        }
        this.f12230d.mo11591a(this);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
