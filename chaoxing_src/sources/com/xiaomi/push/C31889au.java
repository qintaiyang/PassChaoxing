package com.xiaomi.push;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30836f;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.apache.http.protocol.HTTP;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.xiaomi.push.au */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31889au {

    /* renamed from: a */
    private static final AtomicReference<a<C31890av>> f121995a = new AtomicReference<>(m128664a());

    /* renamed from: a */
    public static final Pattern f121996a = Pattern.compile("([^\\s;]+)(.*)");

    /* renamed from: b */
    public static final Pattern f121997b = Pattern.compile("(.*?charset\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);

    /* renamed from: c */
    public static final Pattern f121998c = Pattern.compile("(\\<\\?xml\\s+.*?encoding\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.au$b */
    public static final class b extends FilterInputStream {

        /* renamed from: a */
        private boolean f122000a;

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) {
            int i13;
            if (!this.f122000a && (i13 = super.read(bArr, i11, i12)) != -1) {
                return i13;
            }
            this.f122000a = true;
            return -1;
        }

        public b(InputStream inputStream) {
            super(inputStream);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.au$c */
    public static class c {

        /* renamed from: a */
        public int f122001a;

        /* renamed from: a */
        public Map<String, String> f122002a;

        public String toString() {
            return String.format("resCode = %1$d, headers = %2$s", Integer.valueOf(this.f122001a), this.f122002a.toString());
        }
    }

    /* renamed from: a */
    public static InputStream m128667a(Context context, URL url, boolean z11, String str, String str2) {
        return m128668a(context, url, z11, str, str2, null, null);
    }

    /* renamed from: b */
    public static void m128681b() {
        f121995a.set(m128664a());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.au$a */
    public static class a<T> extends FutureTask<T> {

        /* renamed from: a */
        private long f121999a;

        public a(Callable<T> callable) {
            super(callable);
        }

        /* renamed from: a */
        public boolean m128690a() {
            if (!C32097j.m130562a(C32106r.m130596a())) {
                if (!isDone() || Math.abs(SystemClock.elapsedRealtime() - this.f121999a) <= 1800000) {
                    return false;
                }
                return true;
            }
            return true;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            this.f121999a = SystemClock.elapsedRealtime();
            super.run();
        }
    }

    /* renamed from: a */
    public static void m128678a() {
        m128681b();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m128682b(Context context) {
        boolean zHasCapability;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            zHasCapability = false;
        } else if (Build.VERSION.SDK_INT >= 23) {
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities != null) {
                    zHasCapability = networkCapabilities.hasCapability(16);
                }
            } catch (Exception unused) {
            }
        } else {
            zHasCapability = m128680a(context);
        }
        return zHasCapability && m128683c(context);
    }

    /* renamed from: a */
    public static Object m128669a(Context context) {
        if (context == null) {
            context = C32106r.m130596a();
        }
        ConnectivityManager.NetworkCallback networkCallback = null;
        if (context != null && !C32097j.m130562a(context)) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().build();
                ConnectivityManager.NetworkCallback networkCallback2 = new ConnectivityManager.NetworkCallback() { // from class: com.xiaomi.push.au.1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onAvailable(Network network) {
                        super.onAvailable(network);
                        C31889au.m128681b();
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLost(Network network) {
                        super.onLost(network);
                        C31889au.m128681b();
                    }
                };
                try {
                    connectivityManager.registerNetworkCallback(networkRequestBuild, networkCallback2);
                    return networkCallback2;
                } catch (Throwable th2) {
                    th = th2;
                    networkCallback = networkCallback2;
                    AbstractC31818b.m128227a("exception occurred in adding network callback :" + th);
                    return networkCallback;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return networkCallback;
    }

    /* renamed from: c */
    public static boolean m128683c(Context context) {
        C31890av c31890avM128665a = m128665a();
        if (c31890avM128665a != null && c31890avM128665a.m128696a()) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m128684d(Context context) {
        C31890av c31890avM128665a = m128665a();
        if (c31890avM128665a == null || 1 != c31890avM128665a.m128692a()) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m128685e(Context context) {
        C31890av c31890avM128666a = m128666a(context);
        if (c31890avM128666a == null || c31890avM128666a.m128692a() != 0 || 20 != c31890avM128666a.m128697b()) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public static boolean m128686f(Context context) {
        C31890av c31890avM128666a = m128666a(context);
        if (c31890avM128666a == null || c31890avM128666a.m128692a() != 0 || 13 != c31890avM128666a.m128697b()) {
            return false;
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m128687g(Context context) {
        C31890av c31890avM128666a = m128666a(context);
        if (c31890avM128666a == null || c31890avM128666a.m128692a() != 0) {
            return false;
        }
        String strM128698b = c31890avM128666a.m128698b();
        if (!"TD-SCDMA".equalsIgnoreCase(strM128698b) && !"CDMA2000".equalsIgnoreCase(strM128698b) && !"WCDMA".equalsIgnoreCase(strM128698b)) {
            switch (c31890avM128666a.m128697b()) {
            }
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public static boolean m128688h(Context context) {
        C31890av c31890avM128666a = m128666a(context);
        if (c31890avM128666a == null || c31890avM128666a.m128692a() != 0) {
            return false;
        }
        int iM128697b = c31890avM128666a.m128697b();
        if (iM128697b != 1 && iM128697b != 2 && iM128697b != 4 && iM128697b != 7 && iM128697b != 11) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public static void m128679a(Context context, Object obj) {
        if (context == null || obj == null) {
            return;
        }
        try {
            if (obj instanceof ConnectivityManager.NetworkCallback) {
                ((ConnectivityManager) context.getSystemService("connectivity")).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) obj);
            }
        } catch (Throwable th2) {
            AbstractC31818b.m128227a("exception occurred in removing network callback :" + th2);
        }
    }

    /* renamed from: a */
    private static a<C31890av> m128664a() {
        return new a<>(new Callable<C31890av>() { // from class: com.xiaomi.push.au.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* renamed from: a */
            public C31890av m128689a() {
                NetworkInfo activeNetworkInfo;
                Context contextM130596a = C32106r.m130596a();
                if (contextM130596a != null) {
                    try {
                        ConnectivityManager connectivityManager = (ConnectivityManager) contextM130596a.getSystemService("connectivity");
                        if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                            return new C31890av(activeNetworkInfo);
                        }
                        return null;
                    } catch (Exception unused) {
                        return null;
                    }
                }
                return null;
            }

            @Override // java.util.concurrent.Callable
            public /* synthetic */ C31890av call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C31890av c31890avM128689a = m128689a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return c31890avM128689a;
            }
        });
    }

    /* renamed from: a */
    public static C31890av m128665a() {
        AtomicReference<a<C31890av>> atomicReference = f121995a;
        a<C31890av> aVarM128664a = atomicReference.get();
        if (aVarM128664a == null) {
            return null;
        }
        try {
            if (aVarM128664a.m128690a()) {
                aVarM128664a = m128664a();
                atomicReference.set(aVarM128664a);
            }
            if (!aVarM128664a.isDone()) {
                aVarM128664a.run();
            }
            return aVarM128664a.get();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static InputStream m128668a(Context context, URL url, boolean z11, String str, String str2, Map<String, String> map, c cVar) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException(C30836f.f118331X);
        }
        if (url != null) {
            URL url2 = !z11 ? new URL(m128673a(url.toString())) : url;
            try {
                HttpURLConnection.setFollowRedirects(true);
                HttpURLConnection httpURLConnectionM128676a = m128676a(context, url2);
                httpURLConnectionM128676a.setConnectTimeout(10000);
                httpURLConnectionM128676a.setReadTimeout(15000);
                if (!TextUtils.isEmpty(str)) {
                    httpURLConnectionM128676a.setRequestProperty("User-Agent", str);
                }
                if (str2 != null) {
                    httpURLConnectionM128676a.setRequestProperty(HttpConstant.COOKIE, str2);
                }
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        httpURLConnectionM128676a.setRequestProperty(str3, map.get(str3));
                    }
                }
                if (cVar != null && (url.getProtocol().equals("http") || url.getProtocol().equals("https"))) {
                    cVar.f122001a = httpURLConnectionM128676a.getResponseCode();
                    if (cVar.f122002a == null) {
                        cVar.f122002a = new HashMap();
                    }
                    int i11 = 0;
                    while (true) {
                        String headerFieldKey = httpURLConnectionM128676a.getHeaderFieldKey(i11);
                        String headerField = httpURLConnectionM128676a.getHeaderField(i11);
                        if (headerFieldKey == null && headerField == null) {
                            break;
                        }
                        if (!TextUtils.isEmpty(headerFieldKey) && !TextUtils.isEmpty(headerField)) {
                            cVar.f122002a.put(headerFieldKey, headerField);
                        }
                        i11++;
                    }
                }
                return new b(httpURLConnectionM128676a.getInputStream());
            } catch (IOException e11) {
                throw new IOException("IOException:" + e11.getClass().getSimpleName());
            } catch (Throwable th2) {
                throw new IOException(th2.getMessage());
            }
        }
        throw new IllegalArgumentException("url");
    }

    /* renamed from: a */
    public static String m128671a(Context context, URL url) {
        return m128672a(context, url, false, null, "UTF-8", null);
    }

    /* renamed from: a */
    public static String m128672a(Context context, URL url, boolean z11, String str, String str2, String str3) throws Throwable {
        InputStream inputStreamM128667a;
        try {
            inputStreamM128667a = m128667a(context, url, z11, str, str3);
            try {
                StringBuilder sb2 = new StringBuilder(1024);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamM128667a, str2));
                char[] cArr = new char[4096];
                while (true) {
                    int i11 = bufferedReader.read(cArr);
                    if (-1 != i11) {
                        sb2.append(cArr, 0, i11);
                    } else {
                        C32217w.m131249a((Closeable) inputStreamM128667a);
                        return sb2.toString();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                C32217w.m131249a((Closeable) inputStreamM128667a);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamM128667a = null;
        }
    }

    /* renamed from: a */
    public static String m128673a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        new String();
        return String.format("%s&key=%s", str, C31896ba.m128756a(String.format("%sbe988a6134bc8254465424e5a70ef037", str)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static String m128674a(String str, Map<String, String> map, File file, String str2) throws IOException {
        if (!file.exists()) {
            return null;
        }
        String name = file.getName();
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Connection", HTTP.CONN_KEEP_ALIVE);
                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.setFixedLengthStreamingMode(name.length() + 77 + ((int) file.length()) + str2.length());
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.writeBytes("--*****\r\n");
                dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + str2 + "\";filename=\"" + file.getName() + "\"\r\n");
                dataOutputStream.writeBytes("\r\n");
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        dataOutputStream.write(bArr, 0, i11);
                        dataOutputStream.flush();
                    }
                    dataOutputStream.writeBytes("\r\n");
                    dataOutputStream.writeBytes(C33144d.f127409i);
                    dataOutputStream.writeBytes(C33144d.f127407g);
                    dataOutputStream.writeBytes(C33144d.f127409i);
                    dataOutputStream.writeBytes("\r\n");
                    dataOutputStream.flush();
                    StringBuffer stringBuffer = new StringBuffer();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new b(httpURLConnection.getInputStream())));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                stringBuffer.append(line);
                            } else {
                                String string = stringBuffer.toString();
                                C32217w.m131249a((Closeable) fileInputStream);
                                C32217w.m131249a(bufferedReader);
                                return string;
                            }
                        } catch (IOException e11) {
                            e = e11;
                            throw new IOException("IOException:" + e.getClass().getSimpleName());
                        } catch (Throwable th2) {
                            th = th2;
                            throw new IOException(th.getMessage());
                        }
                    }
                } catch (IOException e12) {
                    e = e12;
                } catch (Throwable th3) {
                    th = th3;
                }
            } finally {
                C32217w.m131249a((Closeable) null);
                C32217w.m131249a((Closeable) file);
            }
        } catch (IOException e13) {
            e = e13;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a */
    public static int m128661a(Context context) {
        C31890av c31890avM128665a = m128665a();
        if (c31890avM128665a == null) {
            return -1;
        }
        return c31890avM128665a.m128692a();
    }

    /* renamed from: a */
    public static HttpURLConnection m128676a(Context context, URL url) {
        return (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
    }

    /* renamed from: a */
    public static boolean m128680a(Context context) {
        return m128661a(context) >= 0;
    }

    /* renamed from: a */
    public static C31890av m128666a(Context context) {
        return m128665a();
    }

    /* renamed from: a */
    public static String m128670a(Context context) {
        if (m128684d(context)) {
            return "wifi";
        }
        C31890av c31890avM128665a = m128665a();
        if (c31890avM128665a == null) {
            return "";
        }
        return (c31890avM128665a.m128695a() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c31890avM128665a.m128698b()).toLowerCase();
    }

    /* renamed from: a */
    public static C31887as m128663a(Context context, String str, Map<String, String> map) {
        return m128662a(context, str, "POST", (Map<String, String>) null, m128675a(map));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static C31887as m128662a(Context context, String str, String str2, Map<String, String> map, String str3) throws IOException {
        boolean zEqualsIgnoreCase;
        BufferedReader bufferedReader;
        OutputStream outputStream;
        C31887as c31887as = new C31887as();
        try {
            try {
                try {
                    HttpURLConnection httpURLConnectionM128676a = m128676a(context, m128677a(str));
                    httpURLConnectionM128676a.setConnectTimeout(10000);
                    httpURLConnectionM128676a.setReadTimeout(15000);
                    String str4 = str2;
                    if (str2 == 0) {
                        str4 = "GET";
                    }
                    httpURLConnectionM128676a.setRequestMethod(str4);
                    int i11 = 0;
                    if (map != null) {
                        zEqualsIgnoreCase = "gzip".equalsIgnoreCase(map.get("Content-Encoding"));
                        for (String str5 : map.keySet()) {
                            httpURLConnectionM128676a.setRequestProperty(str5, map.get(str5));
                        }
                    } else {
                        zEqualsIgnoreCase = false;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        httpURLConnectionM128676a.setDoOutput(true);
                        byte[] bytes = str3.getBytes();
                        if (zEqualsIgnoreCase) {
                            outputStream = new GZIPOutputStream(httpURLConnectionM128676a.getOutputStream());
                        } else {
                            outputStream = httpURLConnectionM128676a.getOutputStream();
                        }
                        try {
                            outputStream.write(bytes, 0, bytes.length);
                            outputStream.flush();
                            outputStream.close();
                        } catch (IOException e11) {
                            e = e11;
                            throw new IOException("err while request " + str + Constants.COLON_SEPARATOR + e.getClass().getSimpleName());
                        } catch (Throwable th2) {
                            th = th2;
                            throw new IOException(th.getMessage());
                        }
                    }
                    c31887as.f121992a = httpURLConnectionM128676a.getResponseCode();
                    AbstractC31818b.m128227a("Http POST Response Code: " + c31887as.f121992a);
                    while (true) {
                        String headerFieldKey = httpURLConnectionM128676a.getHeaderFieldKey(i11);
                        String headerField = httpURLConnectionM128676a.getHeaderField(i11);
                        if (headerFieldKey == null && headerField == null) {
                            try {
                                break;
                            } catch (IOException unused) {
                                bufferedReader = new BufferedReader(new InputStreamReader(new b(httpURLConnectionM128676a.getErrorStream())));
                            }
                        } else {
                            c31887as.f121994a.put(headerFieldKey, headerField);
                            i11 += 2;
                        }
                    }
                    bufferedReader = new BufferedReader(new InputStreamReader(new b(httpURLConnectionM128676a.getInputStream())));
                } finally {
                    C32217w.m131249a((Closeable) null);
                    C32217w.m131249a((Closeable) str2);
                }
            } catch (IOException e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            String property = System.getProperty("line.separator");
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                stringBuffer.append(line);
                stringBuffer.append(property);
            }
            c31887as.f121993a = stringBuffer.toString();
            bufferedReader.close();
            C32217w.m131249a((Closeable) null);
            C32217w.m131249a((Closeable) null);
            return c31887as;
        } catch (IOException e13) {
            e = e13;
            throw new IOException("err while request " + str + Constants.COLON_SEPARATOR + e.getClass().getSimpleName());
        } catch (Throwable th4) {
            th = th4;
            throw new IOException(th.getMessage());
        }
    }

    /* renamed from: a */
    public static String m128675a(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                try {
                    stringBuffer.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                    stringBuffer.append("=");
                    stringBuffer.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
                    stringBuffer.append("&");
                } catch (UnsupportedEncodingException e11) {
                    AbstractC31818b.m128227a("Failed to convert from params map to string: " + e11);
                    AbstractC31818b.m128227a("map: " + map.toString());
                    return null;
                }
            }
        }
        if (stringBuffer.length() > 0) {
            stringBuffer = stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static URL m128677a(String str) {
        return new URL(str);
    }
}
