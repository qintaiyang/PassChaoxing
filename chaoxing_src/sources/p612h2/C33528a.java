package p612h2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.CookieManager;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpHeaders;
import org.apache.http.protocol.HTTP;
import p502d2.C32376a;
import p774n2.C37848d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: h2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C33528a {

    /* renamed from: a */
    public static final String f128332a = "msp";

    /* renamed from: b */
    public static final String f128333b = "application/octet-stream;binary/octet-stream";

    /* renamed from: c */
    public static final CookieManager f128334c = new CookieManager();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h2.a$a */
    public static final class a {

        /* renamed from: a */
        public final String f128335a;

        /* renamed from: b */
        public final byte[] f128336b;

        /* renamed from: c */
        public final Map<String, String> f128337c;

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.f128335a, this.f128337c);
        }

        public a(String str, Map<String, String> map, byte[] bArr) {
            this.f128335a = str;
            this.f128336b = bArr;
            this.f128337c = map;
        }
    }

    /* renamed from: a */
    public static NetworkInfo m135714a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h2.a$b */
    public static final class b {

        /* renamed from: a */
        public final Map<String, List<String>> f128338a;

        /* renamed from: b */
        public final String f128339b;

        /* renamed from: c */
        public final byte[] f128340c;

        public b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.f128338a = map;
            this.f128339b = str;
            this.f128340c = bArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b m135715b(Context context, a aVar) {
        Throwable th2;
        HttpURLConnection httpURLConnection;
        Throwable th3;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        URL url;
        if (context == null) {
            return null;
        }
        try {
            C37848d.m155694i(C32376a.f125344x, "conn config: " + aVar);
            url = new URL(aVar.f128335a);
            Proxy proxyM135718e = m135718e(context);
            C37848d.m155694i(C32376a.f125344x, "conn proxy: " + proxyM135718e);
            httpURLConnection = proxyM135718e != null ? (HttpURLConnection) NBSInstrumentation.openConnectionWithProxy(url.openConnection(proxyM135718e)) : (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            try {
                System.setProperty("http.keepAlive", "false");
                CookieManager cookieManager = f128334c;
                if (cookieManager.getCookieStore().getCookies().size() > 0) {
                    httpURLConnection.setRequestProperty(HttpConstant.COOKIE, TextUtils.join(";", cookieManager.getCookieStore().getCookies()));
                }
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setReadTimeout(30000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("User-Agent", f128332a);
                byte[] bArr = aVar.f128336b;
                if (bArr == null || bArr.length <= 0) {
                    httpURLConnection.setRequestMethod("GET");
                } else {
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", f128333b);
                    httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                    httpURLConnection.setRequestProperty("Connection", HTTP.CONN_KEEP_ALIVE);
                    httpURLConnection.setRequestProperty(HTTP.CONN_KEEP_ALIVE, "timeout=180, max=100");
                }
                Map<String, String> map = aVar.f128337c;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (entry.getKey() != null) {
                            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                }
                httpURLConnection.setDoInput(true);
                if ("POST".equals(httpURLConnection.getRequestMethod())) {
                    httpURLConnection.setDoOutput(true);
                }
                if ("POST".equals(httpURLConnection.getRequestMethod())) {
                    bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                    try {
                        bufferedOutputStream.write(aVar.f128336b);
                        bufferedOutputStream.flush();
                    } catch (Throwable th4) {
                        th3 = th4;
                        bufferedInputStream = null;
                        try {
                            C37848d.m155690e(th3);
                            if (httpURLConnection != null) {
                            }
                            if (bufferedInputStream != null) {
                            }
                            if (bufferedOutputStream != null) {
                            }
                            return null;
                        } finally {
                        }
                    }
                } else {
                    bufferedOutputStream = null;
                }
                bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
            } catch (Throwable th5) {
                th2 = th5;
                th3 = th2;
                bufferedInputStream = null;
                bufferedOutputStream = null;
                C37848d.m155690e(th3);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused) {
                    }
                }
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable unused2) {
                    }
                }
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                return null;
            }
        } catch (Throwable th6) {
            th2 = th6;
            httpURLConnection = null;
        }
        try {
            byte[] bArrM135716c = m135716c(bufferedInputStream);
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            String strJoin = (headerFields == null || headerFields.get(null) == null) ? null : TextUtils.join(",", headerFields.get(null));
            List<String> list = headerFields.get(HttpConstant.SET_COOKIE);
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    List<HttpCookie> list2 = HttpCookie.parse(it.next());
                    if (list2 != null && !list2.isEmpty()) {
                        f128334c.getCookieStore().add(url.toURI(), list2.get(0));
                    }
                }
            }
            b bVar = new b(headerFields, strJoin, bArrM135716c);
            try {
                httpURLConnection.disconnect();
            } catch (Throwable unused4) {
            }
            try {
                bufferedInputStream.close();
            } catch (Throwable unused5) {
            }
            if (bufferedOutputStream != null) {
                try {
                    bufferedOutputStream.close();
                } catch (Throwable unused6) {
                }
            }
            return bVar;
        } catch (Throwable th7) {
            th3 = th7;
            C37848d.m155690e(th3);
            if (httpURLConnection != null) {
            }
            if (bufferedInputStream != null) {
            }
            if (bufferedOutputStream != null) {
            }
            return null;
        }
    }

    /* renamed from: c */
    public static byte[] m135716c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i11 = inputStream.read(bArr, 0, 1024);
            if (i11 == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    /* renamed from: d */
    public static String m135717d(Context context) {
        try {
            NetworkInfo networkInfoM135714a = m135714a(context);
            if (networkInfoM135714a != null && networkInfoM135714a.isAvailable()) {
                return networkInfoM135714a.getType() == 1 ? "wifi" : networkInfoM135714a.getExtraInfo().toLowerCase();
            }
        } catch (Exception unused) {
        }
        return "none";
    }

    /* renamed from: e */
    public static Proxy m135718e(Context context) {
        String strM135717d = m135717d(context);
        if (strM135717d != null && !strM135717d.contains("wap")) {
            return null;
        }
        try {
            String property = System.getProperty("https.proxyHost");
            String property2 = System.getProperty("https.proxyPort");
            if (!TextUtils.isEmpty(property)) {
                return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(property, Integer.parseInt(property2)));
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
