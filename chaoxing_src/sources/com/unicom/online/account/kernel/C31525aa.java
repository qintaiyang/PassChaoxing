package com.unicom.online.account.kernel;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import org.apache.commons.httpclient.util.HttpURLConnection;
import org.json.JSONObject;
import p584ft.C33144d;

@NBSInstrumented
/* renamed from: com.unicom.online.account.kernel.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31525aa {

    /* renamed from: a */
    public static boolean f120967a;

    /* renamed from: b */
    public static boolean f120968b;

    /* renamed from: com.unicom.online.account.kernel.aa$a */
    public class a implements HostnameVerifier {
        public a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            if (!TextUtils.isEmpty(str) && sSLSession != null) {
                try {
                    if (!C31535ak.m127366a(str, ((X509Certificate) sSLSession.getPeerCertificates()[0]).getSubjectDN().getName())) {
                        return false;
                    }
                    return true;
                } catch (SSLPeerUnverifiedException e11) {
                    C31534aj.m127356a(e11);
                }
            }
            return false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:187:0x0440
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* renamed from: a */
    public final java.lang.String m127316a(android.content.Context r25, java.lang.String r26, java.util.HashMap<java.lang.String, java.lang.String> r27, java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 1381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unicom.online.account.kernel.C31525aa.m127316a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0046 A[Catch: Exception -> 0x0049, TRY_LEAVE, TryCatch #3 {Exception -> 0x0049, blocks: (B:27:0x0041, B:29:0x0046), top: B:37:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m127312a(InputStream inputStream) throws Throwable {
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i11 = inputStream.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i11);
                    }
                    String str = new String(byteArrayOutputStream.toByteArray());
                    try {
                        byteArrayOutputStream.close();
                        inputStream.close();
                    } catch (Exception unused) {
                    }
                    return str;
                } catch (Exception e11) {
                    e = e11;
                    C31534aj.m127356a(e);
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused2) {
                            return null;
                        }
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (0 != 0) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused3) {
                        throw th2;
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th2;
            }
        } catch (Exception e12) {
            e = e12;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (0 != 0) {
            }
            if (inputStream != null) {
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a9  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m127315b(Context context, String str, HashMap<String, String> map, Object obj) throws Throwable {
        String host;
        HttpURLConnection httpURLConnection;
        java.net.HttpURLConnection httpURLConnection2;
        String strReplaceFirst = str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            host = new URL(strReplaceFirst).getHost();
        } catch (MalformedURLException e11) {
            C31534aj.m127356a(e11);
            host = strReplaceFirst;
        }
        if (host.contains(C31547i.m127446d()) && f120968b && f120967a) {
            if (!TextUtils.isEmpty(C31535ak.f121012a)) {
                strReplaceFirst = strReplaceFirst.replaceFirst(C31547i.m127446d(), m127313a(C31535ak.f121012a));
            }
            f120968b = false;
        }
        if (strReplaceFirst.contains("nisportal")) {
            C31543e.m127429a().f121050a = 1;
        }
        C31534aj.m127357a("\n*********************\nrequestGetHttp() requestUrl - >" + strReplaceFirst.substring(0, 30) + "...\n ...\n \n*********************\n");
        try {
            try {
                URL url = new URL(strReplaceFirst);
                httpURLConnection2 = (java.net.HttpURLConnection) (obj != null ? ((Network) obj).openConnection(url) : NBSInstrumentation.openConnection(url.openConnection()));
                try {
                    httpURLConnection2.setDoInput(true);
                    httpURLConnection2.setDoOutput(false);
                    httpURLConnection2.setUseCaches(false);
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    httpURLConnection2.setReadTimeout(10000);
                    httpURLConnection2.setConnectTimeout(10000);
                    httpURLConnection2.setRequestMethod("GET");
                    boolean zM127325c = C31527ac.m127325c();
                    httpURLConnection2.setInstanceFollowRedirects(zM127325c);
                    java.net.HttpURLConnection.setFollowRedirects(zM127325c);
                    if (map != null) {
                        for (String str2 : map.keySet()) {
                            httpURLConnection2.setRequestProperty(str2, map.get(str2));
                        }
                    }
                    httpURLConnection2.addRequestProperty("Connection", "close");
                    C31534aj.m127357a("TAG\thttpsURLConnection.connect();\n");
                    C31545g c31545g = new C31545g();
                    c31545g.f121072a = strReplaceFirst.substring(0, strReplaceFirst.indexOf("?"));
                    c31545g.f121073b = System.currentTimeMillis();
                    httpURLConnection2.connect();
                    c31545g.f121074c = System.currentTimeMillis();
                    c31545g.f121075d = 1L;
                    C31543e.m127429a().m127428a(c31545g);
                    C31534aj.m127357a("connect cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    int responseCode = httpURLConnection2.getResponseCode();
                    C31534aj.m127357a("\n*********************\nrequestGetHttp() statusCode - >" + responseCode + "\n*********************\n");
                    StringBuilder sb2 = new StringBuilder("response cost:");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                    C31534aj.m127357a(sb2.toString());
                    if (responseCode == 200) {
                        InputStream inputStream = httpURLConnection2.getInputStream();
                        String strM127312a = m127312a(inputStream);
                        httpURLConnection2.getInputStream().close();
                        httpURLConnection2.disconnect();
                        inputStream.close();
                        if (!TextUtils.isEmpty(strM127312a)) {
                            httpURLConnection2.disconnect();
                            return strM127312a;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", 410012);
                        jSONObject.put("msg", "返回数据体为空");
                        jSONObject.put("data", "requestUrl:".concat(strReplaceFirst));
                        String string = jSONObject.toString();
                        httpURLConnection2.disconnect();
                        return string;
                    }
                    if (responseCode != 302) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("code", 410010);
                        jSONObject2.put("msg", "Https状态码错误".concat(String.valueOf(responseCode)));
                        jSONObject2.put("data", "requestUrl:".concat(strReplaceFirst));
                        String string2 = jSONObject2.toString();
                        httpURLConnection2.disconnect();
                        return string2;
                    }
                    String headerField = httpURLConnection2.getHeaderField("Location");
                    C31534aj.m127357a("redirectUrl is \n".concat(String.valueOf(headerField)));
                    C31534aj.m127357a("System.currentTimeMillis() is  \n" + System.currentTimeMillis());
                    if (TextUtils.isEmpty(headerField)) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("code", 410013);
                        jSONObject3.put("msg", "无跳转地址");
                        jSONObject3.put("data", host);
                        String string3 = jSONObject3.toString();
                        httpURLConnection2.disconnect();
                        return string3;
                    }
                    if (headerField.startsWith("https")) {
                        String strM127316a = m127316a(context, headerField, null, obj);
                        httpURLConnection2.disconnect();
                        return strM127316a;
                    }
                    C31534aj.m127357a("warning http redirectUrl \n" + System.currentTimeMillis());
                    String strM127315b = m127315b(context, headerField, null, obj);
                    httpURLConnection2.disconnect();
                    return strM127315b;
                } catch (Exception e12) {
                    e = e12;
                    C31534aj.m127356a(e);
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("code", 410024);
                        jSONObject4.put("msg", "http异常" + e.getMessage());
                        jSONObject4.put("data", "requestUrl->".concat(strReplaceFirst));
                        String string4 = jSONObject4.toString();
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return string4;
                    } catch (Exception unused) {
                        if (httpURLConnection2 == null) {
                            return null;
                        }
                        httpURLConnection2.disconnect();
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = "...\n ...\n \n*********************\n";
                if (httpURLConnection != 0) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            httpURLConnection2 = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = 0;
            if (httpURLConnection != 0) {
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static String m127313a(String str) {
        if (!str.contains(Constants.COLON_SEPARATOR)) {
            return str;
        }
        return "[" + str + "]";
    }

    /* renamed from: a */
    public static String m127314a(String str, String str2) throws IOException {
        String strM127312a = "";
        OutputStream outputStream = null;
        try {
            try {
                URL url = new URL(str);
                java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                String protocol = url.getProtocol();
                if (C31538an.m127419b(protocol).booleanValue()) {
                    "https".equals(protocol.toLowerCase(Locale.getDefault()));
                }
                httpURLConnection.setConnectTimeout(C33144d.f127404d);
                httpURLConnection.setReadTimeout(C33144d.f127404d);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("user-agent", "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko) Version/4.0 %sSafari/533.1");
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                httpURLConnection.setRequestProperty("connection", "keep-alive");
                httpURLConnection.setRequestProperty("api-protocol", "1.1");
                httpURLConnection.connect();
                outputStream = httpURLConnection.getOutputStream();
                outputStream.write(str2.getBytes("utf-8"));
                outputStream.flush();
                outputStream.close();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    strM127312a = m127312a(inputStream);
                    httpURLConnection.disconnect();
                    inputStream.close();
                }
                C31534aj.m127357a("responseCode = " + responseCode + "\nresult = " + strM127312a);
                try {
                    outputStream.close();
                    return strM127312a;
                } catch (IOException e11) {
                    C31534aj.m127356a(e11);
                    return strM127312a;
                }
            } catch (Throwable th2) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (IOException e12) {
                        C31534aj.m127356a(e12);
                    }
                }
                throw th2;
            }
        } catch (Exception e13) {
            C31534aj.m127356a(e13);
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e14) {
                    C31534aj.m127356a(e14);
                }
            }
            return strM127312a;
        }
    }
}
