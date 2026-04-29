package com.alibaba.sdk.android.httpdns.p066h;

import android.text.TextUtils;
import anet.channel.request.Request;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p069k.C3827d;
import com.alibaba.sdk.android.httpdns.p069k.C3831h;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3833j;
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
public class C3809b<T> extends C3831h<T> {

    /* renamed from: a */
    private String f7451a;

    /* renamed from: a */
    private Map<String, String> f7452a;

    /* renamed from: b */
    private InterfaceC3833j<T> f7453b;

    /* renamed from: b */
    private String f7454b;

    public C3809b(String str, InterfaceC3833j<T> interfaceC3833j, Map<String, String> map, String str2) {
        super(null);
        this.f7451a = str;
        this.f7453b = interfaceC3833j;
        this.f7452a = map;
        this.f7454b = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00f5 A[Catch: all -> 0x00fd, TRY_LEAVE, TryCatch #4 {all -> 0x00fd, blocks: (B:41:0x00ef, B:43:0x00f5), top: B:72:0x00ef }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0101 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b A[Catch: IOException -> 0x010e, DONT_GENERATE, TRY_LEAVE, TryCatch #3 {IOException -> 0x010e, blocks: (B:50:0x0106, B:52:0x010b), top: B:70:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.alibaba.sdk.android.httpdns.p069k.C3831h, com.alibaba.sdk.android.httpdns.p069k.C3827d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T mo8194a() throws IOException {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Throwable th;
        BufferedReader bufferedReader;
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("request url " + this.f7451a);
        }
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(this.f7451a).openConnection());
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                Map<String, String> map = this.f7452a;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                if (!TextUtils.isEmpty(this.f7454b)) {
                    httpURLConnection.setRequestMethod(Request.Method.POST);
                    httpURLConnection.setDoOutput(true);
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8"));
                    bufferedWriter.write(this.f7454b);
                    bufferedWriter.close();
                }
                httpURLConnection.connect();
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            inputStream = null;
        }
        if (httpURLConnection.getResponseCode() == 200) {
            InputStream inputStream2 = httpURLConnection.getInputStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                try {
                    String string = C3827d.m8269a(bufferedReader).toString();
                    if (HttpDnsLog.m8384a()) {
                        HttpDnsLog.m8381a("request success " + string);
                    }
                    T tMo8218a = this.f7453b.mo8218a(null, string);
                    httpURLConnection.disconnect();
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException unused) {
                        }
                    }
                    bufferedReader.close();
                    return tMo8218a;
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        if (HttpDnsLog.m8384a()) {
                            HttpDnsLog.m8381a(th.getMessage());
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
            } catch (Throwable th5) {
                inputStream = inputStream2;
                th = th5;
                InputStream inputStream3 = inputStream;
                th = th;
                inputStream2 = inputStream3;
                bufferedReader = null;
                if (HttpDnsLog.m8384a()) {
                }
                return null;
            }
        }
        httpURLConnection.disconnect();
        return null;
    }
}
