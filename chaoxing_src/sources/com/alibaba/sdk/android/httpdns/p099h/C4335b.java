package com.alibaba.sdk.android.httpdns.p099h;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p102k.C4353d;
import com.alibaba.sdk.android.httpdns.p102k.C4357h;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4359j;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alibaba.sdk.android.httpdns.h.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4335b<T> extends C4357h<T> {

    /* renamed from: a */
    private String f9178a;

    /* renamed from: a */
    private Map<String, String> f9179a;

    /* renamed from: b */
    private InterfaceC4359j<T> f9180b;

    /* renamed from: b */
    private String f9181b;

    public C4335b(String str, InterfaceC4359j<T> interfaceC4359j, Map<String, String> map, String str2) {
        super(null);
        this.f9178a = str;
        this.f9180b = interfaceC4359j;
        this.f9179a = map;
        this.f9181b = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00f5 A[Catch: all -> 0x00fd, TRY_LEAVE, TryCatch #4 {all -> 0x00fd, blocks: (B:41:0x00ef, B:43:0x00f5), top: B:72:0x00ef }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0101 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b A[Catch: IOException -> 0x010e, DONT_GENERATE, TRY_LEAVE, TryCatch #3 {IOException -> 0x010e, blocks: (B:50:0x0106, B:52:0x010b), top: B:70:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.alibaba.sdk.android.httpdns.p102k.C4357h, com.alibaba.sdk.android.httpdns.p102k.C4353d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T mo11476a() throws IOException {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Throwable th2;
        BufferedReader bufferedReader;
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("request url " + this.f9178a);
        }
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(this.f9178a).openConnection());
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                Map<String, String> map = this.f9179a;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                if (!TextUtils.isEmpty(this.f9181b)) {
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8"));
                    bufferedWriter.write(this.f9181b);
                    bufferedWriter.close();
                }
                httpURLConnection.connect();
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
            inputStream = null;
        }
        if (httpURLConnection.getResponseCode() == 200) {
            InputStream inputStream2 = httpURLConnection.getInputStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                try {
                    String string = C4353d.m11551a(bufferedReader).toString();
                    if (HttpDnsLog.m11666a()) {
                        HttpDnsLog.m11663a("request success " + string);
                    }
                    T tMo11500a = this.f9180b.mo11500a(null, string);
                    httpURLConnection.disconnect();
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException unused) {
                        }
                    }
                    bufferedReader.close();
                    return tMo11500a;
                } catch (Throwable th5) {
                    th2 = th5;
                    try {
                        if (HttpDnsLog.m11666a()) {
                            HttpDnsLog.m11663a(th2.getMessage());
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException unused2) {
                            }
                        }
                        return null;
                    } finally {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                    }
                }
            } catch (Throwable th6) {
                inputStream = inputStream2;
                th = th6;
                InputStream inputStream3 = inputStream;
                th2 = th;
                inputStream2 = inputStream3;
                bufferedReader = null;
                if (HttpDnsLog.m11666a()) {
                }
                return null;
            }
        }
        httpURLConnection.disconnect();
        return null;
    }
}
