package com.cmic.gen.sdk.p273c.p274a;

import android.annotation.TargetApi;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.alibaba.android.arouter.utils.C3734b;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.C25211b;
import com.cmic.gen.sdk.p273c.C25229c;
import com.cmic.gen.sdk.p273c.C25234d;
import com.cmic.gen.sdk.p273c.p275b.AbstractC25227h;
import com.cmic.gen.sdk.p273c.p275b.C25224e;
import com.cmic.gen.sdk.p273c.p275b.C25228i;
import com.cmic.gen.sdk.p273c.p276c.C25231b;
import com.cmic.gen.sdk.p273c.p276c.C25232c;
import com.cmic.gen.sdk.p273c.p277d.C25235a;
import com.cmic.gen.sdk.p273c.p277d.C25236b;
import com.cmic.gen.sdk.p273c.p277d.InterfaceC25237c;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25259r;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.cmic.gen.sdk.c.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25215a implements InterfaceC25216b {

    /* renamed from: a */
    private static C25229c f95771a;

    /* JADX WARN: Removed duplicated region for block: B:121:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c6 A[Catch: all -> 0x02d7, TryCatch #14 {all -> 0x02d7, blocks: (B:119:0x028c, B:123:0x02c2, B:125:0x02c6, B:127:0x02ce, B:132:0x02d9), top: B:160:0x028c }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0088  */
    @Override // com.cmic.gen.sdk.p273c.p274a.InterfaceC25216b
    @TargetApi(21)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo103027a(C25232c c25232c, InterfaceC25237c interfaceC25237c, C25198a c25198a) throws Throwable {
        String str;
        OutputStream outputStream;
        HttpsURLConnection httpsURLConnection;
        String str2;
        InputStream inputStream;
        int responseCode;
        boolean z11;
        boolean z12;
        HttpsURLConnection httpsURLConnection2;
        String str3 = "remote_ip";
        String str4 = "";
        C25244c.m103188b("ConnectionInterceptor", "请求地址: " + c25232c.m103115a());
        c25232c.m103116a(SystemClock.elapsedRealtime());
        StringBuilder sb2 = new StringBuilder();
        try {
            String strM103115a = c25232c.m103115a();
            URL url = new URL(strM103115a);
            final String host = url.getHost();
            AbstractC25227h abstractC25227hM103129k = c25232c.m103129k();
            if ((abstractC25227hM103129k instanceof C25228i) || (abstractC25227hM103129k instanceof C25224e)) {
                String strM102907b = c25198a.m102907b("remote_ip");
                if (TextUtils.isEmpty(strM102907b)) {
                    z11 = false;
                } else {
                    url = new URL(strM103115a.replaceFirst(host, strM102907b));
                    c25232c.m103118a("dnsParseResult", "0");
                    z11 = true;
                }
                if (c25232c.m103126h() != null) {
                    C25244c.m103188b("ConnectionInterceptor", "开始wifi下取号" + url);
                    httpsURLConnection = (HttpsURLConnection) c25232c.m103126h().openConnection(url);
                } else {
                    C25244c.m103188b("ConnectionInterceptor", "使用当前网络环境发送请求" + url);
                    httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                }
                try {
                    Map<String, String> mapM103121c = c25232c.m103121c();
                    if (mapM103121c != null) {
                        try {
                            for (String str5 : mapM103121c.keySet()) {
                                boolean z13 = z11;
                                str = str4;
                                try {
                                    httpsURLConnection.addRequestProperty(str5, mapM103121c.get(str5));
                                    z11 = z13;
                                    str4 = str;
                                } catch (Exception e11) {
                                    e = e11;
                                    str2 = "remote_ip";
                                    outputStream = null;
                                    inputStream = null;
                                    responseCode = -1;
                                    try {
                                        e.printStackTrace();
                                        C25244c.m103186a("ConnectionInterceptor", "请求失败: " + c25232c.m103115a());
                                        c25198a.m102895a().f95890a.add(e);
                                        if (e instanceof EOFException) {
                                        }
                                        if (e instanceof UnknownHostException) {
                                        }
                                        m103025a(outputStream);
                                        m103025a(inputStream);
                                        if (httpsURLConnection != null) {
                                        }
                                        C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append("responseResult: ");
                                        sb3.append(TextUtils.isEmpty(sb2) ? str : sb2.toString());
                                        C25244c.m103188b("ConnectionInterceptor", sb3.toString());
                                        m103024a(c25232c, c25198a);
                                        interfaceC25237c.mo103031a(C25235a.m103130a(responseCode));
                                        return;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    outputStream = null;
                                    inputStream = null;
                                    responseCode = -1;
                                    m103025a(outputStream);
                                    m103025a(inputStream);
                                    if (httpsURLConnection != null) {
                                    }
                                    C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("responseResult: ");
                                    sb4.append(!TextUtils.isEmpty(sb2) ? str : sb2.toString());
                                    C25244c.m103188b("ConnectionInterceptor", sb4.toString());
                                    if (responseCode != 200) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Exception e12) {
                            e = e12;
                            str = str4;
                            str2 = "remote_ip";
                            outputStream = null;
                            inputStream = null;
                            responseCode = -1;
                            e.printStackTrace();
                            C25244c.m103186a("ConnectionInterceptor", "请求失败: " + c25232c.m103115a());
                            c25198a.m102895a().f95890a.add(e);
                            if (e instanceof EOFException) {
                            }
                            if (e instanceof UnknownHostException) {
                            }
                            m103025a(outputStream);
                            m103025a(inputStream);
                            if (httpsURLConnection != null) {
                            }
                            C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                            StringBuilder sb32 = new StringBuilder();
                            sb32.append("responseResult: ");
                            sb32.append(TextUtils.isEmpty(sb2) ? str : sb2.toString());
                            C25244c.m103188b("ConnectionInterceptor", sb32.toString());
                            m103024a(c25232c, c25198a);
                            interfaceC25237c.mo103031a(C25235a.m103130a(responseCode));
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            str = str4;
                            outputStream = null;
                            inputStream = null;
                            responseCode = -1;
                            m103025a(outputStream);
                            m103025a(inputStream);
                            if (httpsURLConnection != null) {
                            }
                            C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                            StringBuilder sb42 = new StringBuilder();
                            sb42.append("responseResult: ");
                            sb42.append(!TextUtils.isEmpty(sb2) ? str : sb2.toString());
                            C25244c.m103188b("ConnectionInterceptor", sb42.toString());
                            if (responseCode != 200) {
                            }
                            throw th;
                        }
                    }
                    z12 = z11;
                    str = str4;
                } catch (Exception e13) {
                    e = e13;
                    str2 = "remote_ip";
                    str = "";
                } catch (Throwable th5) {
                    th = th5;
                    str = "";
                }
                try {
                    if (C0264s.m968a(httpsURLConnection) && ((abstractC25227hM103129k instanceof C25228i) || (abstractC25227hM103129k instanceof C25224e))) {
                        if (z12) {
                            C25244c.m103188b("ConnectionInterceptor", "host = " + host);
                            httpsURLConnection.setRequestProperty("Host", host);
                            C25244c.m103188b("ConnectionInterceptor", "need sni handle");
                            httpsURLConnection.setSSLSocketFactory(new C25234d(httpsURLConnection, c25232c.m103126h(), c25198a));
                            httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.cmic.gen.sdk.c.a.a.1
                                @Override // javax.net.ssl.HostnameVerifier
                                public boolean verify(String str6, SSLSession sSLSession) {
                                    return HttpsURLConnection.getDefaultHostnameVerifier().verify(host, sSLSession);
                                }
                            });
                        } else {
                            httpsURLConnection.setSSLSocketFactory(m103026a(abstractC25227hM103129k, c25198a));
                        }
                    }
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setInstanceFollowRedirects(false);
                    httpsURLConnection.setConnectTimeout(5000);
                    httpsURLConnection.setReadTimeout(5000);
                    httpsURLConnection.setDefaultUseCaches(false);
                    String strM103123e = c25232c.m103123e();
                    httpsURLConnection.setRequestMethod(strM103123e);
                    httpsURLConnection.setDoOutput(true);
                    if (c25232c instanceof C25231b) {
                        httpsURLConnection.connect();
                        ((C25231b) c25232c).m103113a(c25198a);
                    }
                    if (strM103123e.endsWith("POST")) {
                        outputStream = httpsURLConnection.getOutputStream();
                        try {
                            outputStream.write(c25232c.m103122d().getBytes("utf-8"));
                            outputStream.flush();
                        } catch (Exception e14) {
                            e = e14;
                            str2 = "remote_ip";
                            inputStream = null;
                            responseCode = -1;
                            e.printStackTrace();
                            C25244c.m103186a("ConnectionInterceptor", "请求失败: " + c25232c.m103115a());
                            c25198a.m102895a().f95890a.add(e);
                            if (e instanceof EOFException) {
                            }
                            if (e instanceof UnknownHostException) {
                            }
                            m103025a(outputStream);
                            m103025a(inputStream);
                            if (httpsURLConnection != null) {
                            }
                            C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                            StringBuilder sb322 = new StringBuilder();
                            sb322.append("responseResult: ");
                            sb322.append(TextUtils.isEmpty(sb2) ? str : sb2.toString());
                            C25244c.m103188b("ConnectionInterceptor", sb322.toString());
                            m103024a(c25232c, c25198a);
                            interfaceC25237c.mo103031a(C25235a.m103130a(responseCode));
                            return;
                        } catch (Throwable th6) {
                            th = th6;
                            inputStream = null;
                            responseCode = -1;
                            m103025a(outputStream);
                            m103025a(inputStream);
                            if (httpsURLConnection != null) {
                            }
                            C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                            StringBuilder sb422 = new StringBuilder();
                            sb422.append("responseResult: ");
                            sb422.append(!TextUtils.isEmpty(sb2) ? str : sb2.toString());
                            C25244c.m103188b("ConnectionInterceptor", sb422.toString());
                            if (responseCode != 200) {
                            }
                            throw th;
                        }
                    } else {
                        outputStream = null;
                    }
                    try {
                        responseCode = httpsURLConnection.getResponseCode();
                        try {
                            inputStream = httpsURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int i11 = inputStream.read(bArr);
                                    if (i11 <= 0) {
                                        break;
                                    }
                                    httpsURLConnection2 = httpsURLConnection;
                                    try {
                                        try {
                                            str2 = str3;
                                            try {
                                                sb2.append(new String(bArr, 0, i11, "utf-8"));
                                                httpsURLConnection = httpsURLConnection2;
                                                str3 = str2;
                                            } catch (Exception e15) {
                                                e = e15;
                                                httpsURLConnection = httpsURLConnection2;
                                                e.printStackTrace();
                                                C25244c.m103186a("ConnectionInterceptor", "请求失败: " + c25232c.m103115a());
                                                c25198a.m102895a().f95890a.add(e);
                                                responseCode = e instanceof EOFException ? 200050 : 102102;
                                                if ((e instanceof UnknownHostException) && ((c25232c.m103129k() instanceof C25228i) || (c25232c.m103129k() instanceof C25224e))) {
                                                    c25198a.m102900a(str2, m103023a());
                                                }
                                                m103025a(outputStream);
                                                m103025a(inputStream);
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                                                StringBuilder sb3222 = new StringBuilder();
                                                sb3222.append("responseResult: ");
                                                sb3222.append(TextUtils.isEmpty(sb2) ? str : sb2.toString());
                                                C25244c.m103188b("ConnectionInterceptor", sb3222.toString());
                                                m103024a(c25232c, c25198a);
                                                interfaceC25237c.mo103031a(C25235a.m103130a(responseCode));
                                                return;
                                            }
                                        } catch (Exception e16) {
                                            e = e16;
                                            str2 = str3;
                                            httpsURLConnection = httpsURLConnection2;
                                            e.printStackTrace();
                                            C25244c.m103186a("ConnectionInterceptor", "请求失败: " + c25232c.m103115a());
                                            c25198a.m102895a().f95890a.add(e);
                                            if (e instanceof EOFException) {
                                            }
                                            if (e instanceof UnknownHostException) {
                                                c25198a.m102900a(str2, m103023a());
                                            }
                                            m103025a(outputStream);
                                            m103025a(inputStream);
                                            if (httpsURLConnection != null) {
                                            }
                                            C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                                            StringBuilder sb32222 = new StringBuilder();
                                            sb32222.append("responseResult: ");
                                            sb32222.append(TextUtils.isEmpty(sb2) ? str : sb2.toString());
                                            C25244c.m103188b("ConnectionInterceptor", sb32222.toString());
                                            m103024a(c25232c, c25198a);
                                            interfaceC25237c.mo103031a(C25235a.m103130a(responseCode));
                                            return;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        httpsURLConnection = httpsURLConnection2;
                                    }
                                }
                                str2 = str3;
                                httpsURLConnection2 = httpsURLConnection;
                                C25236b c25236b = new C25236b(responseCode, httpsURLConnection2.getHeaderFields(), sb2.toString());
                                m103025a(outputStream);
                                m103025a(inputStream);
                                httpsURLConnection2.disconnect();
                                C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("responseResult: ");
                                sb5.append(TextUtils.isEmpty(sb2) ? str : sb2.toString());
                                C25244c.m103188b("ConnectionInterceptor", sb5.toString());
                                if (responseCode == 200 || responseCode == 301 || responseCode == 302) {
                                    m103024a(c25232c, c25198a);
                                    interfaceC25237c.mo103032a(c25236b);
                                    return;
                                } else {
                                    m103024a(c25232c, c25198a);
                                    interfaceC25237c.mo103031a(C25235a.m103130a(responseCode));
                                    return;
                                }
                            } catch (Exception e17) {
                                e = e17;
                                str2 = str3;
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        } catch (Exception e18) {
                            e = e18;
                            str2 = "remote_ip";
                            inputStream = null;
                        } catch (Throwable th9) {
                            th = th9;
                            inputStream = null;
                        }
                    } catch (Exception e19) {
                        e = e19;
                        str2 = "remote_ip";
                        inputStream = null;
                        responseCode = -1;
                        e.printStackTrace();
                        C25244c.m103186a("ConnectionInterceptor", "请求失败: " + c25232c.m103115a());
                        c25198a.m102895a().f95890a.add(e);
                        if (e instanceof EOFException) {
                        }
                        if (e instanceof UnknownHostException) {
                        }
                        m103025a(outputStream);
                        m103025a(inputStream);
                        if (httpsURLConnection != null) {
                        }
                        C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                        StringBuilder sb322222 = new StringBuilder();
                        sb322222.append("responseResult: ");
                        sb322222.append(TextUtils.isEmpty(sb2) ? str : sb2.toString());
                        C25244c.m103188b("ConnectionInterceptor", sb322222.toString());
                        m103024a(c25232c, c25198a);
                        interfaceC25237c.mo103031a(C25235a.m103130a(responseCode));
                        return;
                    } catch (Throwable th10) {
                        th = th10;
                        inputStream = null;
                        responseCode = -1;
                        m103025a(outputStream);
                        m103025a(inputStream);
                        if (httpsURLConnection != null) {
                        }
                        C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                        StringBuilder sb4222 = new StringBuilder();
                        sb4222.append("responseResult: ");
                        sb4222.append(!TextUtils.isEmpty(sb2) ? str : sb2.toString());
                        C25244c.m103188b("ConnectionInterceptor", sb4222.toString());
                        if (responseCode != 200) {
                            m103024a(c25232c, c25198a);
                            interfaceC25237c.mo103032a((C25236b) null);
                        }
                        throw th;
                    }
                } catch (Exception e21) {
                    e = e21;
                    str2 = "remote_ip";
                    outputStream = null;
                    inputStream = null;
                    responseCode = -1;
                    e.printStackTrace();
                    C25244c.m103186a("ConnectionInterceptor", "请求失败: " + c25232c.m103115a());
                    c25198a.m102895a().f95890a.add(e);
                    if (e instanceof EOFException) {
                    }
                    if (e instanceof UnknownHostException) {
                    }
                    m103025a(outputStream);
                    m103025a(inputStream);
                    if (httpsURLConnection != null) {
                    }
                    C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                    StringBuilder sb3222222 = new StringBuilder();
                    sb3222222.append("responseResult: ");
                    sb3222222.append(TextUtils.isEmpty(sb2) ? str : sb2.toString());
                    C25244c.m103188b("ConnectionInterceptor", sb3222222.toString());
                    m103024a(c25232c, c25198a);
                    interfaceC25237c.mo103031a(C25235a.m103130a(responseCode));
                    return;
                } catch (Throwable th11) {
                    th = th11;
                    outputStream = null;
                    inputStream = null;
                    responseCode = -1;
                    m103025a(outputStream);
                    m103025a(inputStream);
                    if (httpsURLConnection != null) {
                    }
                    C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
                    StringBuilder sb42222 = new StringBuilder();
                    sb42222.append("responseResult: ");
                    sb42222.append(!TextUtils.isEmpty(sb2) ? str : sb2.toString());
                    C25244c.m103188b("ConnectionInterceptor", sb42222.toString());
                    if (responseCode != 200) {
                    }
                    throw th;
                }
            }
        } catch (Exception e22) {
            e = e22;
            str2 = "remote_ip";
            str = "";
            outputStream = null;
            httpsURLConnection = null;
        } catch (Throwable th12) {
            th = th12;
            str = "";
            outputStream = null;
            httpsURLConnection = null;
        }
        m103025a(outputStream);
        m103025a(inputStream);
        if (httpsURLConnection != null) {
            httpsURLConnection.disconnect();
        }
        C25244c.m103188b("ConnectionInterceptor", "responseCode: " + responseCode);
        StringBuilder sb422222 = new StringBuilder();
        sb422222.append("responseResult: ");
        sb422222.append(!TextUtils.isEmpty(sb2) ? str : sb2.toString());
        C25244c.m103188b("ConnectionInterceptor", sb422222.toString());
        if (responseCode != 200 || responseCode == 301 || responseCode == 302) {
            m103024a(c25232c, c25198a);
            interfaceC25237c.mo103032a((C25236b) null);
        } else {
            m103024a(c25232c, c25198a);
            interfaceC25237c.mo103031a(C25235a.m103130a(responseCode));
        }
        throw th;
    }

    /* renamed from: a */
    private void m103024a(C25232c c25232c, C25198a c25198a) {
        if (c25232c.m103115a().contains("uniConfig")) {
            return;
        }
        C25259r.m103267c(c25198a, String.valueOf(SystemClock.elapsedRealtime() - c25232c.m103127i()));
    }

    /* renamed from: a */
    private void m103025a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private String m103023a() {
        return C25211b.f95755a[0] + C3734b.f7400h + C25211b.f95755a[2] + C3734b.f7400h + C25211b.f95755a[4] + C3734b.f7400h + C25211b.f95755a[6];
    }

    /* renamed from: a */
    public synchronized SSLSocketFactory m103026a(AbstractC25227h abstractC25227h, C25198a c25198a) {
        if (abstractC25227h instanceof C25224e) {
            C25229c c25229c = new C25229c(HttpsURLConnection.getDefaultSSLSocketFactory(), c25198a);
            if (f95771a == null) {
                f95771a = c25229c;
            }
            return c25229c;
        }
        if (f95771a == null) {
            f95771a = new C25229c(HttpsURLConnection.getDefaultSSLSocketFactory(), c25198a);
        }
        return f95771a;
    }
}
