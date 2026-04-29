package com.alibaba.sdk.android.httpdns.p069k;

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
import p310p3.C6595j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alibaba.sdk.android.httpdns.k.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3827d<T> {

    /* renamed from: a */
    private C3828e f7504a;

    /* renamed from: a */
    private InterfaceC3833j<T> f7505a;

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

    public C3827d() {
    }

    /* renamed from: a */
    public C3828e mo8270a() {
        return this.f7504a;
    }

    public C3827d(C3828e c3828e, InterfaceC3833j<T> interfaceC3833j) {
        this.f7504a = c3828e;
        this.f7505a = interfaceC3833j;
    }

    /* renamed from: a */
    public T mo8194a() throws IOException {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Throwable th;
        InputStream errorStream;
        BufferedReader bufferedReader;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM8273a = this.f7504a.m8273a();
        String strM8287e = this.f7504a.m8287e();
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("request url " + strM8287e);
        }
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(strM8287e).openConnection());
            try {
                httpURLConnection.setReadTimeout(this.f7504a.m8279b());
                httpURLConnection.setConnectTimeout(this.f7504a.m8279b());
                httpURLConnection.setRequestProperty(C6595j.a.f19922d, this.f7504a.m8286d());
                if (httpURLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new a());
                }
                if (httpURLConnection.getResponseCode() != 200) {
                    errorStream = httpURLConnection.getErrorStream();
                    try {
                        if (errorStream == null) {
                            throw C3826c.m8263a(httpURLConnection.getResponseCode(), "");
                        }
                        bufferedReader = new BufferedReader(new InputStreamReader(errorStream, "UTF-8"));
                        try {
                            throw C3826c.m8263a(httpURLConnection.getResponseCode(), m8269a(bufferedReader).toString());
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        inputStream = errorStream;
                        th = th3;
                        th = th;
                        errorStream = inputStream;
                        bufferedReader = null;
                        HttpDnsLog.m8386b("request " + strM8287e + " fail, cost " + (System.currentTimeMillis() - jCurrentTimeMillis), th);
                        throw th;
                    }
                } else {
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                        try {
                            String string = m8269a(bufferedReader2).toString();
                            if (HttpDnsLog.m8384a()) {
                                HttpDnsLog.m8381a("request success " + string);
                            }
                            T tMo8218a = this.f7505a.mo8218a(strM8273a, string);
                            httpURLConnection.disconnect();
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            bufferedReader2.close();
                            return tMo8218a;
                        } catch (Throwable th4) {
                            th = th4;
                            errorStream = inputStream;
                            bufferedReader = bufferedReader2;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        th = th;
                        errorStream = inputStream;
                        bufferedReader = null;
                        HttpDnsLog.m8386b("request " + strM8287e + " fail, cost " + (System.currentTimeMillis() - jCurrentTimeMillis), th);
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
            inputStream = null;
        }
        try {
            HttpDnsLog.m8386b("request " + strM8287e + " fail, cost " + (System.currentTimeMillis() - jCurrentTimeMillis), th);
            throw th;
        } catch (Throwable th8) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            if (errorStream != null) {
                try {
                    errorStream.close();
                } catch (IOException unused2) {
                    throw th8;
                }
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            throw th8;
        }
    }

    /* renamed from: a */
    public static StringBuilder m8269a(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return sb;
            }
            sb.append(line);
        }
    }
}
