package p224h2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import anet.channel.request.Request;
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
import p180d2.C5692a;
import p284n2.C6271d;
import p284n2.C6273f;
import p310p3.C6595j;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: h2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5978a {

    /* renamed from: a */
    public static final String f18652a = "msp";

    /* renamed from: b */
    public static final String f18653b = "application/octet-stream;binary/octet-stream";

    /* renamed from: c */
    public static final CookieManager f18654c = new CookieManager();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h2.a$a */
    public static final class a {

        /* renamed from: a */
        public final String f18655a;

        /* renamed from: b */
        public final byte[] f18656b;

        /* renamed from: c */
        public final Map<String, String> f18657c;

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.f18655a, this.f18657c);
        }

        public a(String str, Map<String, String> map, byte[] bArr) {
            this.f18655a = str;
            this.f18656b = bArr;
            this.f18657c = map;
        }
    }

    /* renamed from: a */
    public static NetworkInfo m20100a(Context context) {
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
        public final Map<String, List<String>> f18658a;

        /* renamed from: b */
        public final String f18659b;

        /* renamed from: c */
        public final byte[] f18660c;

        public b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.f18658a = map;
            this.f18659b = str;
            this.f18660c = bArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b m20101b(Context context, a aVar) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Throwable th2;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        URL url;
        if (context == null) {
            return null;
        }
        try {
            C6271d.m20882i(C5692a.f17686x, "conn config: " + aVar);
            url = new URL(aVar.f18655a);
            Proxy proxyM20104e = m20104e(context);
            C6271d.m20882i(C5692a.f17686x, "conn proxy: " + proxyM20104e);
            httpURLConnection = proxyM20104e != null ? (HttpURLConnection) NBSInstrumentation.openConnectionWithProxy(url.openConnection(proxyM20104e)) : (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            try {
                System.setProperty("http.keepAlive", C7227a.f22671k);
                CookieManager cookieManager = f18654c;
                if (cookieManager.getCookieStore().getCookies().size() > 0) {
                    httpURLConnection.setRequestProperty(HttpConstant.COOKIE, TextUtils.join(C6273f.f19308b, cookieManager.getCookieStore().getCookies()));
                }
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setReadTimeout(30000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty(C6595j.a.f19922d, f18652a);
                byte[] bArr = aVar.f18656b;
                if (bArr == null || bArr.length <= 0) {
                    httpURLConnection.setRequestMethod(Request.Method.GET);
                } else {
                    httpURLConnection.setRequestMethod(Request.Method.POST);
                    httpURLConnection.setRequestProperty("Content-Type", f18653b);
                    httpURLConnection.setRequestProperty("Accept-Charset", "UTF-8");
                    httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                    httpURLConnection.setRequestProperty("Keep-Alive", "timeout=180, max=100");
                }
                Map<String, String> map = aVar.f18657c;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (entry.getKey() != null) {
                            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                }
                httpURLConnection.setDoInput(true);
                if (Request.Method.POST.equals(httpURLConnection.getRequestMethod())) {
                    httpURLConnection.setDoOutput(true);
                }
                if (Request.Method.POST.equals(httpURLConnection.getRequestMethod())) {
                    bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                    try {
                        bufferedOutputStream.write(aVar.f18656b);
                        bufferedOutputStream.flush();
                    } catch (Throwable th3) {
                        th2 = th3;
                        bufferedInputStream = null;
                        try {
                            C6271d.m20878e(th2);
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
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                bufferedInputStream = null;
                bufferedOutputStream = null;
                C6271d.m20878e(th2);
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
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
        try {
            byte[] bArrM20102c = m20102c(bufferedInputStream);
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            String strJoin = (headerFields == null || headerFields.get(null) == null) ? null : TextUtils.join(",", headerFields.get(null));
            List<String> list = headerFields.get(HttpConstant.SET_COOKIE);
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    List<HttpCookie> list2 = HttpCookie.parse(it.next());
                    if (list2 != null && !list2.isEmpty()) {
                        f18654c.getCookieStore().add(url.toURI(), list2.get(0));
                    }
                }
            }
            b bVar = new b(headerFields, strJoin, bArrM20102c);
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
        } catch (Throwable th6) {
            th2 = th6;
            C6271d.m20878e(th2);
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
    public static byte[] m20102c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i9 = inputStream.read(bArr, 0, 1024);
            if (i9 == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i9);
        }
    }

    /* renamed from: d */
    public static String m20103d(Context context) {
        try {
            NetworkInfo networkInfoM20100a = m20100a(context);
            if (networkInfoM20100a != null && networkInfoM20100a.isAvailable()) {
                return networkInfoM20100a.getType() == 1 ? "wifi" : networkInfoM20100a.getExtraInfo().toLowerCase();
            }
        } catch (Exception unused) {
        }
        return "none";
    }

    /* renamed from: e */
    public static Proxy m20104e(Context context) {
        String strM20103d = m20103d(context);
        if (strM20103d != null && !strM20103d.contains("wap")) {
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
