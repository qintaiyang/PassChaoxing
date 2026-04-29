package com.alibaba.sdk.android.httpdns.p102k;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alibaba.sdk.android.httpdns.k.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4353d<T> {

    /* renamed from: a */
    private C4354e f9231a;

    /* renamed from: a */
    private InterfaceC4359j<T> f9232a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.k.d$a */
    public class a implements HostnameVerifier {
        public a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify("203.107.1.1", sSLSession);
        }
    }

    public C4353d() {
    }

    /* renamed from: a */
    public C4354e mo11552a() {
        return this.f9231a;
    }

    public C4353d(C4354e c4354e, InterfaceC4359j<T> interfaceC4359j) {
        this.f9231a = c4354e;
        this.f9232a = interfaceC4359j;
    }

    /* renamed from: a */
    public T mo11476a() throws IOException {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Throwable th2;
        InputStream errorStream;
        BufferedReader bufferedReader;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM11555a = this.f9231a.m11555a();
        String strM11569e = this.f9231a.m11569e();
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("request url " + strM11569e);
        }
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(strM11569e).openConnection());
            try {
                httpURLConnection.setReadTimeout(this.f9231a.m11561b());
                httpURLConnection.setConnectTimeout(this.f9231a.m11561b());
                httpURLConnection.setRequestProperty("User-Agent", this.f9231a.m11568d());
                if (httpURLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new a());
                }
                if (httpURLConnection.getResponseCode() != 200) {
                    errorStream = httpURLConnection.getErrorStream();
                    try {
                        if (errorStream == null) {
                            throw C4352c.m11545a(httpURLConnection.getResponseCode(), "");
                        }
                        bufferedReader = new BufferedReader(new InputStreamReader(errorStream, "UTF-8"));
                        try {
                            throw C4352c.m11545a(httpURLConnection.getResponseCode(), m11551a(bufferedReader).toString());
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    } catch (Throwable th4) {
                        inputStream = errorStream;
                        th = th4;
                        th2 = th;
                        errorStream = inputStream;
                        bufferedReader = null;
                        HttpDnsLog.m11668b("request " + strM11569e + " fail, cost " + (System.currentTimeMillis() - jCurrentTimeMillis), th2);
                        throw th2;
                    }
                } else {
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                        try {
                            String string = m11551a(bufferedReader2).toString();
                            if (HttpDnsLog.m11666a()) {
                                HttpDnsLog.m11663a("request success " + string);
                            }
                            T tMo11500a = this.f9232a.mo11500a(strM11555a, string);
                            httpURLConnection.disconnect();
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            bufferedReader2.close();
                            return tMo11500a;
                        } catch (Throwable th5) {
                            th2 = th5;
                            errorStream = inputStream;
                            bufferedReader = bufferedReader2;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        th2 = th;
                        errorStream = inputStream;
                        bufferedReader = null;
                        HttpDnsLog.m11668b("request " + strM11569e + " fail, cost " + (System.currentTimeMillis() - jCurrentTimeMillis), th2);
                        throw th2;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                inputStream = null;
            }
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            inputStream = null;
        }
        try {
            HttpDnsLog.m11668b("request " + strM11569e + " fail, cost " + (System.currentTimeMillis() - jCurrentTimeMillis), th2);
            throw th2;
        } catch (Throwable th9) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            if (errorStream != null) {
                try {
                    errorStream.close();
                } catch (IOException unused2) {
                    throw th9;
                }
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            throw th9;
        }
    }

    /* renamed from: a */
    public static StringBuilder m11551a(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return sb2;
            }
            sb2.append(line);
        }
    }
}
