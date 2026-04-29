package com.unicom.xiaowo.account.shield.p478d;

import android.net.Network;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.unicom.xiaowo.account.shield.p479e.C31588g;
import com.unicom.xiaowo.account.shield.p479e.C31589h;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import org.apache.http.protocol.HTTP;
import org.json.JSONObject;
import p886qi.C39290b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.unicom.xiaowo.account.shield.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31580b {
    /* renamed from: a */
    public String m127538a(String str, HashMap<String, String> map, Network network) {
        String str2;
        C31588g.m127560a("url:" + str);
        try {
            str2 = "https://" + new URL(str).getHost();
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
            str2 = "";
        }
        C31589h.m127570c(str);
        try {
            try {
                URL url = new URL(str);
                HttpsURLConnection httpsURLConnection = network != null ? (HttpsURLConnection) network.openConnection(url) : (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(false);
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.setInstanceFollowRedirects(false);
                httpsURLConnection.setReadTimeout(30000);
                httpsURLConnection.setConnectTimeout(30000);
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.unicom.xiaowo.account.shield.d.b.1
                    @Override // javax.net.ssl.HostnameVerifier
                    public boolean verify(String str3, SSLSession sSLSession) {
                        if (!TextUtils.isEmpty(str3)) {
                            if (str3.endsWith(".wostore.cn") || str3.endsWith(".10010.com")) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                });
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        httpsURLConnection.setRequestProperty(str3, map.get(str3));
                    }
                }
                if (str.startsWith("https://opencloud.wostore.cn/openapi/netauth/precheck/wp?")) {
                    httpsURLConnection.addRequestProperty("Connection", HTTP.CONN_KEEP_ALIVE);
                } else {
                    httpsURLConnection.addRequestProperty("Connection", "close");
                }
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 200) {
                    String strM127536a = m127536a(httpsURLConnection.getInputStream());
                    if (!TextUtils.isEmpty(strM127536a)) {
                        return strM127536a;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 10012);
                    jSONObject.put("msg", "10012");
                    jSONObject.put("data", str2);
                    return jSONObject.toString();
                }
                if (httpsURLConnection.getResponseCode() == 302) {
                    String headerField = httpsURLConnection.getHeaderField("Location");
                    if (!TextUtils.isEmpty(headerField)) {
                        return headerField.startsWith("https") ? m127538a(headerField, null, network) : m127539b(headerField, null, network);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 10013);
                    jSONObject2.put("msg", "无跳转地址");
                    jSONObject2.put("data", str2);
                    return jSONObject2.toString();
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 10010);
                jSONObject3.put("msg", "https状态码" + httpsURLConnection.getResponseCode());
                jSONObject3.put("data", str2);
                return jSONObject3.toString();
            } finally {
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            try {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("code", 10011);
                jSONObject4.put("msg", "https异常" + e12.getMessage());
                jSONObject4.put("data", str2);
                return jSONObject4.toString();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x018e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m127539b(String str, HashMap<String, String> map, Network network) throws Throwable {
        String str2;
        HttpURLConnection httpURLConnection;
        try {
            str2 = "http://" + new URL(str).getHost();
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
            str2 = str;
        }
        C31589h.m127570c(str);
        C31588g.m127560a(str);
        HttpURLConnection httpURLConnection2 = null;
        try {
            URL url = new URL(str);
            HttpURLConnection httpURLConnection3 = network != null ? (HttpURLConnection) network.openConnection(url) : (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            try {
                httpURLConnection3.setDoInput(true);
                httpURLConnection3.setDoOutput(false);
                httpURLConnection3.setUseCaches(false);
                httpURLConnection3.setInstanceFollowRedirects(false);
                httpURLConnection3.setReadTimeout(30000);
                httpURLConnection3.setConnectTimeout(30000);
                httpURLConnection3.setRequestMethod("GET");
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        httpURLConnection3.setRequestProperty(str3, map.get(str3));
                    }
                }
                httpURLConnection3.addRequestProperty("Connection", "close");
                httpURLConnection3.connect();
                if (httpURLConnection3.getResponseCode() == 200) {
                    String strM127536a = m127536a(httpURLConnection3.getInputStream());
                    if (!TextUtils.isEmpty(strM127536a)) {
                        httpURLConnection3.disconnect();
                        return strM127536a;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 10012);
                    jSONObject.put("msg", "10012");
                    jSONObject.put("data", str2);
                    String string = jSONObject.toString();
                    httpURLConnection3.disconnect();
                    return string;
                }
                if (httpURLConnection3.getResponseCode() != 302) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 10010);
                    jSONObject2.put("msg", "https状态码" + httpURLConnection3.getResponseCode());
                    jSONObject2.put("data", str2);
                    String string2 = jSONObject2.toString();
                    httpURLConnection3.disconnect();
                    return string2;
                }
                String headerField = httpURLConnection3.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("code", 10013);
                    jSONObject3.put("msg", "无跳转地址");
                    jSONObject3.put("data", str2);
                    String string3 = jSONObject3.toString();
                    httpURLConnection3.disconnect();
                    return string3;
                }
                if (headerField.startsWith("https")) {
                    String strM127538a = m127538a(headerField, null, network);
                    httpURLConnection3.disconnect();
                    return strM127538a;
                }
                String strM127539b = m127539b(headerField, null, network);
                httpURLConnection3.disconnect();
                return strM127539b;
            } catch (Exception e12) {
                httpURLConnection = httpURLConnection3;
                e = e12;
                try {
                    e.printStackTrace();
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("code", C39290b.f142841B);
                        jSONObject4.put("msg", "http异常" + e.getMessage());
                        jSONObject4.put("data", str2);
                        String string4 = jSONObject4.toString();
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return string4;
                    } catch (Exception unused) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection2 = httpURLConnection;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                httpURLConnection2 = httpURLConnection3;
                th = th3;
                if (httpURLConnection2 != null) {
                }
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: c */
    public String m127540c(String str, HashMap<String, String> map, Network network) {
        String str2;
        C31588g.m127560a("url:" + str);
        try {
            str2 = "https://" + new URL(str).getHost();
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
            str2 = "";
        }
        C31589h.m127570c(str);
        try {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, new SecureRandom());
                C31581c c31581c = new C31581c(sSLContext.getSocketFactory());
                URL url = new URL(str);
                HttpsURLConnection httpsURLConnection = network != null ? (HttpsURLConnection) network.openConnection(url) : (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(false);
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.setInstanceFollowRedirects(false);
                httpsURLConnection.setReadTimeout(30000);
                httpsURLConnection.setConnectTimeout(30000);
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setSSLSocketFactory(c31581c);
                httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.unicom.xiaowo.account.shield.d.b.2
                    @Override // javax.net.ssl.HostnameVerifier
                    public boolean verify(String str3, SSLSession sSLSession) {
                        if (!TextUtils.isEmpty(str3)) {
                            if (str3.endsWith(".wostore.cn") || str3.endsWith(".10010.com")) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                });
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        httpsURLConnection.setRequestProperty(str3, map.get(str3));
                    }
                }
                if (str.startsWith("https://opencloud.wostore.cn/openapi/netauth/precheck/wp?")) {
                    httpsURLConnection.addRequestProperty("Connection", HTTP.CONN_KEEP_ALIVE);
                } else {
                    httpsURLConnection.addRequestProperty("Connection", "close");
                }
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 200) {
                    String strM127536a = m127536a(httpsURLConnection.getInputStream());
                    if (!TextUtils.isEmpty(strM127536a)) {
                        return strM127536a;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 10012);
                    jSONObject.put("msg", "10012");
                    jSONObject.put("data", str2);
                    return jSONObject.toString();
                }
                if (httpsURLConnection.getResponseCode() == 302) {
                    String headerField = httpsURLConnection.getHeaderField("Location");
                    if (!TextUtils.isEmpty(headerField)) {
                        return headerField.startsWith("https") ? m127538a(headerField, null, network) : m127539b(headerField, null, network);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 10013);
                    jSONObject2.put("msg", "无跳转地址");
                    jSONObject2.put("data", str2);
                    return jSONObject2.toString();
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 10010);
                jSONObject3.put("msg", "https状态码" + httpsURLConnection.getResponseCode());
                jSONObject3.put("data", str2);
                return jSONObject3.toString();
            } catch (Exception e12) {
                e12.printStackTrace();
                try {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("code", 10011);
                    jSONObject4.put("msg", "https异常" + e12.getMessage());
                    jSONObject4.put("data", str2);
                    return jSONObject4.toString();
                } catch (Exception unused) {
                    return null;
                }
            }
        } finally {
        }
    }

    /* renamed from: a */
    public String m127537a(String str, String str2) throws Throwable {
        HttpsURLConnection httpsURLConnection;
        String strM127536a = "";
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
        }
        try {
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setInstanceFollowRedirects(true);
            httpsURLConnection.setReadTimeout(30000);
            httpsURLConnection.setConnectTimeout(30000);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.unicom.xiaowo.account.shield.d.b.3
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str3, SSLSession sSLSession) {
                    if (!TextUtils.isEmpty(str3)) {
                        if (str3.endsWith(".wostore.cn") || str3.endsWith(".10010.com")) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            });
            httpsURLConnection.addRequestProperty("Connection", "close");
            httpsURLConnection.addRequestProperty("Content-Type", "application/json;charset=UTF-8");
            httpsURLConnection.connect();
            DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
            if (str2 != null) {
                dataOutputStream.write(str2.getBytes("UTF-8"));
            }
            dataOutputStream.flush();
            dataOutputStream.close();
            if (httpsURLConnection.getResponseCode() == 200) {
                strM127536a = m127536a(httpsURLConnection.getInputStream());
            }
            httpsURLConnection.disconnect();
            return strM127536a;
        } catch (Exception e12) {
            e = e12;
            httpsURLConnection2 = httpsURLConnection;
            e.printStackTrace();
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
            return "";
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection2 = httpsURLConnection;
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
            throw th;
        }
    }

    /* renamed from: a */
    private String m127536a(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th2;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Exception unused) {
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            byteArrayOutputStream = null;
            th2 = th3;
        }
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
            } catch (Exception unused2) {
            }
            return str;
        } catch (Exception unused3) {
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused4) {
                    return null;
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
            return null;
        } catch (Throwable th4) {
            th2 = th4;
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused5) {
                    throw th2;
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
            throw th2;
        }
    }
}
