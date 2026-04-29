package com.tencent.open.p450a;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.tencent.open.log.SLog;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.text.C36700v0;
import org.apache.http.HttpHeaders;
import org.apache.http.protocol.HTTP;
import p563f2.C32947a;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.tencent.open.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30381b implements InterfaceC30380a {

    /* renamed from: a */
    private int f115643a = 15000;

    /* renamed from: b */
    private int f115644b = 30000;

    /* renamed from: c */
    private final String f115645c;

    @Override // com.tencent.open.p450a.InterfaceC30380a
    /* renamed from: a */
    public void mo123023a(long j11, long j12) {
        if (j11 <= 0 || j12 <= 0) {
            return;
        }
        this.f115643a = (int) j11;
        this.f115644b = (int) j12;
    }

    /* renamed from: b */
    private static void m123028b(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            httpURLConnection.disconnect();
        } catch (Exception unused) {
        }
    }

    public C30381b(String str) {
        this.f115645c = str;
    }

    @Override // com.tencent.open.p450a.InterfaceC30380a
    /* renamed from: a */
    public InterfaceC30386g mo123020a(String str, String str2) throws IOException {
        SLog.m123118i("DefaultHttpServiceImpl", "get. ");
        if (!TextUtils.isEmpty(str2)) {
            int iIndexOf = str2.indexOf("?");
            if (iIndexOf == -1) {
                str = str + "?";
            } else if (iIndexOf != str.length() - 1) {
                str = str + "&";
            }
            str = str + str2;
        }
        return m123024a(str, str2.length());
    }

    @Override // com.tencent.open.p450a.InterfaceC30380a
    /* renamed from: a */
    public InterfaceC30386g mo123021a(String str, Map<String, String> map) throws IOException {
        SLog.m123118i("DefaultHttpServiceImpl", "post. ");
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (z11) {
                z11 = false;
            } else {
                sb2.append(C36700v0.f136560d);
            }
            sb2.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
            sb2.append(C32947a.f126952h);
            sb2.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
        }
        String string = sb2.toString();
        return m123025a(str, string.length(), string);
    }

    @Override // com.tencent.open.p450a.InterfaceC30380a
    /* renamed from: a */
    public InterfaceC30386g mo123022a(String str, Map<String, String> map, Map<String, byte[]> map2) throws IOException {
        if (map2 != null && map2.size() > 0) {
            Iterator<Map.Entry<String, byte[]>> it = map2.entrySet().iterator();
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<String, byte[]> next = it.next();
            return m123029a(str, map, next.getKey(), next.getValue());
        }
        return mo123021a(str, map);
    }

    /* renamed from: a */
    private void m123027a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        httpURLConnection.setRequestProperty("User-Agent", this.f115645c);
        httpURLConnection.setConnectTimeout(this.f115643a);
        httpURLConnection.setReadTimeout(this.f115644b);
        httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, "zh-CN");
        httpURLConnection.setRequestProperty("Connection", HTTP.CONN_KEEP_ALIVE);
        httpURLConnection.setRequestProperty("Charset", "UTF-8");
    }

    /* renamed from: a */
    private InterfaceC30386g m123024a(String str, int i11) throws Throwable {
        Throwable th2;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        C30382c c30382c;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            try {
                httpURLConnection.setRequestMethod("GET");
                m123027a(httpURLConnection);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 200) {
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i12 = inputStream.read(bArr);
                                if (i12 == -1) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr, 0, i12);
                            }
                            c30382c = new C30382c(httpURLConnection, byteArrayOutputStream2.toString(), httpURLConnection.getContentLength(), i11, httpURLConnection.getResponseCode(), "");
                            m123026a(byteArrayOutputStream2);
                            m123026a(inputStream);
                        } catch (Throwable th3) {
                            th2 = th3;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            m123026a(byteArrayOutputStream);
                            m123026a(inputStream);
                            m123028b(httpURLConnection);
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } else {
                    String responseMessage = httpURLConnection.getResponseMessage();
                    if (responseMessage == null) {
                        responseMessage = "请求失败 code:" + httpURLConnection.getResponseCode();
                    }
                    c30382c = new C30382c(httpURLConnection, "", httpURLConnection.getContentLength(), i11, httpURLConnection.getResponseCode(), responseMessage);
                    m123026a((Closeable) null);
                    m123026a((Closeable) null);
                }
                m123028b(httpURLConnection);
                return c30382c;
            } catch (Throwable th5) {
                th2 = th5;
                inputStream = null;
            }
        } catch (Throwable th6) {
            th2 = th6;
            httpURLConnection = null;
            inputStream = null;
        }
    }

    /* renamed from: a */
    private InterfaceC30386g m123025a(String str, int i11, String str2) throws Throwable {
        Throwable th2;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        C30382c c30382c;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            try {
                httpURLConnection.setRequestMethod("POST");
                m123027a(httpURLConnection);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
                outputStreamWriter.write(str2);
                outputStreamWriter.flush();
                httpURLConnection.connect();
                int contentLength = httpURLConnection.getContentLength();
                if (httpURLConnection.getResponseCode() == 200) {
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i12 = inputStream.read(bArr);
                            if (i12 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i12);
                        }
                        c30382c = new C30382c(httpURLConnection, byteArrayOutputStream.toString(), contentLength, i11, httpURLConnection.getResponseCode(), "");
                        m123026a(byteArrayOutputStream);
                        m123026a(inputStream);
                    } catch (Throwable th4) {
                        th2 = th4;
                        byteArrayOutputStream2 = byteArrayOutputStream;
                        m123026a(byteArrayOutputStream2);
                        m123026a(inputStream);
                        m123028b(httpURLConnection);
                        throw th2;
                    }
                } else {
                    String responseMessage = httpURLConnection.getResponseMessage();
                    if (responseMessage == null) {
                        responseMessage = "Unknown fail: " + httpURLConnection.getResponseCode();
                    }
                    c30382c = new C30382c(httpURLConnection, "", 0, i11, httpURLConnection.getResponseCode(), responseMessage);
                    m123026a((Closeable) null);
                    m123026a((Closeable) null);
                }
                m123028b(httpURLConnection);
                return c30382c;
            } catch (Throwable th5) {
                th2 = th5;
                inputStream = null;
            }
        } catch (Throwable th6) {
            th2 = th6;
            inputStream = null;
            httpURLConnection = null;
        }
    }

    /* renamed from: a */
    public InterfaceC30386g m123029a(String str, Map<String, String> map, String str2, byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        DataOutputStream dataOutputStream2;
        int i11;
        String string;
        InputStream inputStream2;
        ByteArrayOutputStream byteArrayOutputStream2;
        Map<String, String> map2 = map;
        SLog.m123118i("DefaultHttpServiceImpl", "文件上传");
        String string2 = UUID.randomUUID().toString();
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            try {
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + string2);
                try {
                    m123027a(httpURLConnection);
                    httpURLConnection.connect();
                    dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                    if (map2 != null) {
                        try {
                            if (map2.size() > 0) {
                                Iterator<String> it = map2.keySet().iterator();
                                while (it.hasNext()) {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    String strEncode = URLEncoder.encode(it.next(), "UTF-8");
                                    String strEncode2 = URLEncoder.encode(map2.get(strEncode), "UTF-8");
                                    stringBuffer.append(C33144d.f127409i);
                                    stringBuffer.append(string2);
                                    stringBuffer.append("\r\n");
                                    stringBuffer.append("Content-Disposition: form-data; name=\"");
                                    stringBuffer.append(strEncode);
                                    stringBuffer.append("\"");
                                    stringBuffer.append("\r\n");
                                    stringBuffer.append("\r\n");
                                    stringBuffer.append(strEncode2);
                                    stringBuffer.append("\r\n");
                                    String string3 = stringBuffer.toString();
                                    SLog.m123118i("DefaultHttpServiceImpl", strEncode + "=" + string3 + "##");
                                    dataOutputStream2.write(string3.getBytes());
                                    map2 = map;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream = dataOutputStream2;
                            byteArrayOutputStream = null;
                            inputStream = null;
                            m123026a(dataOutputStream);
                            m123026a(inputStream);
                            m123026a(byteArrayOutputStream);
                            m123028b(httpURLConnection);
                            throw th;
                        }
                    }
                    if (bArr == null || bArr.length <= 0) {
                        i11 = 0;
                    } else {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append(C33144d.f127409i);
                        stringBuffer2.append(string2);
                        stringBuffer2.append("\r\n");
                        stringBuffer2.append("Content-Disposition: form-data; name=\"" + str2 + "\"; filename=\"" + str2 + "\"\r\n");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Content-Type: application/octet-stream; charset=UTF-8");
                        sb2.append("\r\n");
                        stringBuffer2.append(sb2.toString());
                        stringBuffer2.append("\r\n");
                        dataOutputStream2.write(stringBuffer2.toString().getBytes());
                        dataOutputStream2.write(bArr, 0, bArr.length);
                        dataOutputStream2.write("\r\n".getBytes());
                        byte[] bytes = (C33144d.f127409i + string2 + C33144d.f127409i + "\r\n").getBytes();
                        dataOutputStream2.write(bytes);
                        int length = bytes.length;
                        dataOutputStream2.flush();
                        i11 = length;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                    dataOutputStream = null;
                    inputStream = null;
                    m123026a(dataOutputStream);
                    m123026a(inputStream);
                    m123026a(byteArrayOutputStream);
                    m123028b(httpURLConnection);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = null;
            dataOutputStream = null;
            httpURLConnection = null;
        }
        try {
            int responseCode = httpURLConnection.getResponseCode();
            SLog.m123118i("DefaultHttpServiceImpl", responseCode + "");
            if (responseCode == 200) {
                InputStream inputStream3 = httpURLConnection.getInputStream();
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i12 = inputStream3.read(bArr2);
                            if (i12 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i12);
                        }
                        string = byteArrayOutputStream.toString();
                        inputStream2 = inputStream3;
                        byteArrayOutputStream2 = byteArrayOutputStream;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = inputStream3;
                        dataOutputStream = dataOutputStream2;
                        m123026a(dataOutputStream);
                        m123026a(inputStream);
                        m123026a(byteArrayOutputStream);
                        m123028b(httpURLConnection);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    inputStream = inputStream3;
                    dataOutputStream = dataOutputStream2;
                    byteArrayOutputStream = null;
                }
            } else {
                string = httpURLConnection.getResponseCode() + "";
                inputStream2 = null;
                byteArrayOutputStream2 = null;
            }
            try {
                C30382c c30382c = new C30382c(httpURLConnection, string, httpURLConnection.getContentLength(), i11, httpURLConnection.getResponseCode(), "");
                m123026a(dataOutputStream2);
                m123026a(inputStream2);
                m123026a(byteArrayOutputStream2);
                m123028b(httpURLConnection);
                return c30382c;
            } catch (Throwable th8) {
                th = th8;
                byteArrayOutputStream = byteArrayOutputStream2;
                inputStream = inputStream2;
                dataOutputStream = dataOutputStream2;
                m123026a(dataOutputStream);
                m123026a(inputStream);
                m123026a(byteArrayOutputStream);
                m123028b(httpURLConnection);
                throw th;
            }
        } catch (Throwable th9) {
            th = th9;
            dataOutputStream = dataOutputStream2;
            byteArrayOutputStream = null;
            inputStream = null;
            m123026a(dataOutputStream);
            m123026a(inputStream);
            m123026a(byteArrayOutputStream);
            m123028b(httpURLConnection);
            throw th;
        }
    }

    /* renamed from: a */
    private static void m123026a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
