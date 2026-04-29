package cn.fly.tools.network;

import cn.fly.commons.C3387n;
import cn.fly.commons.C3390q;
import cn.fly.commons.C3391r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.EverythingKeeper;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ReflectHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import kotlin.text.C36700v0;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.X509HostnameVerifier;
import org.apache.http.protocol.HTTP;
import p563f2.C32947a;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NetworkHelper implements EverythingKeeper {
    private static final String CONTENT_TYPE_FORM = C3387n.m6897a("033bhheNbg8abg,bgbiBcjFcgfidededeficdbibhbdfibebhRedcaVbiba(dHba");
    private static final String CONTENT_TYPE_JSON = "application/json";
    public static int connectionTimeout = 0;
    private static boolean followRedirects = true;
    public static int readTimout;
    public boolean instanceFollowRedirects = followRedirects;

    public static class NetworkTimeOut implements PublicMemberKeeper {
        public int connectionTimeout;
        public int readTimout;
    }

    /* renamed from: cn.fly.tools.network.NetworkHelper$a */
    public static class C3470a implements InvocationHandler {

        /* renamed from: a */
        private Object f5831a;

        /* renamed from: b */
        private String f5832b;

        private C3470a(String str) throws IllegalAccessException, NoSuchMethodException, NoSuchAlgorithmException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            try {
                this.f5832b = str;
                Method declaredMethod = Class.forName(C3387n.m6897a("0335feCb]bbKbKcgbj,cdg@bjdgdgCeLbjdabhbedg$gMfaNbcb@ch%d3bhea@bagLbibhca")).getDeclaredMethod(C3387n.m6897a("0113ch3dg[cc9cBdgNgbcad"), String.class);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, C3387n.m6897a("0041eefgdffh"));
                Method method = objInvoke.getClass().getMethod(C3387n.m6897a("0042bgQc7bgKg"), Class.forName(C3387n.m6897a("022*fe1bWbb7b4bjdgBda:bebhbg8g5cabjga,dLcacjOgEbibhMd")));
                method.setAccessible(true);
                method.invoke(objInvoke, null);
                Method method2 = objInvoke.getClass().getMethod(C3387n.m6897a("0164ch$dgFdabhbedg6gTfa(bcbJchXd.bhdg"), null);
                method2.setAccessible(true);
                Object[] objArr = (Object[]) method2.invoke(objInvoke, null);
                if (objArr == null || objArr.length == 0) {
                    throw new NoSuchAlgorithmException("no trust manager found.");
                }
                this.f5831a = objArr[0];
            } catch (Exception e11) {
                FlyLog.getInstance().m7919d("failed to initialize the standard trust manager: " + e11.getMessage(), new Object[0]);
                this.f5831a = null;
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            if (!name.equals("checkClientTrusted")) {
                if (name.equals("checkServerTrusted")) {
                    Object[] objArr2 = (Object[]) objArr[0];
                    String str = (String) objArr[1];
                    if (objArr2 != null) {
                        if (objArr2.length != 0) {
                            if (this.f5831a != null) {
                                for (Object obj2 : objArr2) {
                                    Method declaredMethod = obj2.getClass().getDeclaredMethod("checkValidity", null);
                                    declaredMethod.setAccessible(true);
                                    declaredMethod.invoke(obj2, null);
                                }
                                if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 17) {
                                    Object objNewInstance = Class.forName("android.net.http.X509TrustManagerExtensions").getConstructor(Class.forName(C3387n.m6897a("030:fe.bTbb0b.cgbjPcdg>bjdgdg$e'bjeefgdffhdabhbedgJg)faJbcbJch]d(bh"))).newInstance(this.f5831a);
                                    Method declaredMethod2 = objNewInstance.getClass().getDeclaredMethod("checkServerTrusted", Array.newInstance(Class.forName(C3387n.m6897a("034KfeYb?bb6b$bjdg%daVbebhbgLgPcabj,ad+bh_g=bjeefgdffhcbZd*bh g.bgcdbgXabgd")), 0).getClass(), String.class, String.class);
                                    declaredMethod2.setAccessible(true);
                                    declaredMethod2.invoke(objNewInstance, objArr2, str, this.f5832b);
                                } else {
                                    Method declaredMethod3 = this.f5831a.getClass().getDeclaredMethod("checkServerTrusted", Array.newInstance(Class.forName(C3387n.m6897a("0349fe-b:bb*b9bjdg[da*bebhbgUg%cabjVadIbhIg%bjeefgdffhcb)dYbh'g7bgcdbg abgd")), 0).getClass(), String.class);
                                    declaredMethod3.setAccessible(true);
                                    declaredMethod3.invoke(this.f5831a, objArr2, str);
                                }
                            } else {
                                throw new CertificateException("there were one more certificates but no trust manager found.");
                            }
                        } else {
                            throw new IllegalArgumentException("certificates is empty.");
                        }
                    } else {
                        throw new IllegalArgumentException("there were no certificates.");
                    }
                } else {
                    if (name.equals(C3387n.m6897a("018,ch dg[db<aadhgdDbaccdgdgbe_dPbhdg"))) {
                        return Array.newInstance(Class.forName(C3387n.m6897a("034JfeRbZbbWbRbjdg8daWbebhbgBg$cabjOad6bh[gTbjeefgdffhcbIdFbhUg)bgcdbg<abgd")), 0);
                    }
                    if (name.equals(C3387n.m6897a("008fb!dgQf*cbbiba=d"))) {
                        return Integer.valueOf(hashCode());
                    }
                    if (name.equals("toString")) {
                        return toString();
                    }
                }
            }
            return null;
        }
    }

    public static boolean isRedirects(HttpURLConnection httpURLConnection) {
        try {
            if (httpURLConnection.getResponseCode() == 301 || httpURLConnection.getResponseCode() == 302 || httpURLConnection.getResponseCode() == 304 || httpURLConnection.getResponseCode() == 307) {
                return true;
            }
            return httpURLConnection.getResponseCode() == 308;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return false;
        }
    }

    private String postRequest(String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkTimeOut networkTimeOut, String str2, HttpResponseCallback httpResponseCallback) throws Throwable {
        Throwable th2;
        OutputStream outputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FlyLog.getInstance().m7919d("postRequest: " + str + "\nhd: " + map2, new Object[0]);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        connection.setRequestProperty(C3387n.m6897a("010?cbbiZccdag;bgbiVc"), HTTP.CONN_KEEP_ALIVE);
        connection.setRequestProperty("Content-Type", str2);
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                connection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        StringPart stringPart = new StringPart();
        if (map != null) {
            if ("application/json".equals(str2)) {
                stringPart.append(HashonHelper.fromHashMap(map));
            } else {
                stringPart.append(requestParamsToUrl(map));
            }
        }
        if ("application/json".equals(str2)) {
            connection.setChunkedStreamingMode(0);
        } else if (CONTENT_TYPE_FORM.equals(str2)) {
            connection.setFixedLengthStreamingMode((int) stringPart.length());
        }
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        InputStream inputStream = null;
        try {
            outputStream = connection.getOutputStream();
        } catch (Throwable th3) {
            th2 = th3;
            outputStream = null;
        }
        try {
            inputStream = stringPart.toInputStream();
            transferData(inputStream, outputStream);
            C3391r.m6924a(inputStream, outputStream);
            return handleResponse(connection, connection.getResponseCode(), httpResponseCallback, jCurrentTimeMillis);
        } catch (Throwable th4) {
            th2 = th4;
            C3391r.m6924a(inputStream, outputStream);
            throw th2;
        }
    }

    public String jsonPost(String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkTimeOut networkTimeOut) throws Throwable {
        final HashMap map3 = new HashMap();
        postRequest(str, map, map2, networkTimeOut, "application/json", new HttpResponseCallback() { // from class: cn.fly.tools.network.NetworkHelper.2
            @Override // cn.fly.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStreamReader inputStreamReader;
                InputStreamReader inputStreamReader2;
                BufferedReader bufferedReader;
                int responseCode = httpConnection.getResponseCode();
                StringBuilder sb2 = new StringBuilder();
                BufferedReader bufferedReader2 = null;
                if (responseCode != 200 && responseCode != 201) {
                    try {
                        inputStreamReader2 = new InputStreamReader(httpConnection.getErrorStream(), Charset.forName("utf-8"));
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader2);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader2 = null;
                    }
                    try {
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            if (sb2.length() > 0) {
                                sb2.append('\n');
                            }
                            sb2.append(line);
                        }
                        C3391r.m6924a(bufferedReader, inputStreamReader2);
                        HashMap map4 = new HashMap();
                        map4.put(C3387n.m6897a("005dGbhbhbibh"), sb2.toString());
                        map4.put(C3387n.m6897a("0060dg<gbgJbedg"), Integer.valueOf(responseCode));
                        new HashonHelper();
                        throw new Throwable(HashonHelper.fromHashMap(map4));
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader2 = bufferedReader;
                        C3391r.m6924a(bufferedReader2, inputStreamReader2);
                        throw th;
                    }
                }
                try {
                    inputStreamReader = new InputStreamReader(httpConnection.getInputStream(), Charset.forName("utf-8"));
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader);
                        try {
                            for (String line2 = bufferedReader3.readLine(); line2 != null; line2 = bufferedReader3.readLine()) {
                                if (sb2.length() > 0) {
                                    sb2.append('\n');
                                }
                                sb2.append(line2);
                            }
                            C3391r.m6924a(bufferedReader3, inputStreamReader);
                            map3.put(C3387n.m6897a("003Ubh4dBdg"), sb2.toString());
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedReader2 = bufferedReader3;
                            C3391r.m6924a(bufferedReader2, inputStreamReader);
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    inputStreamReader = null;
                }
            }
        });
        if (map3.containsKey(C3387n.m6897a("003CbhSdSdg"))) {
            return (String) map3.get(C3387n.m6897a("003XbhDd-dg"));
        }
        return null;
    }

    public void rawGet(String str, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawGet(str, new HashMap<>(), rawNetworkCallback, networkTimeOut);
    }

    public static Object getTrustManager(String str) throws Throwable {
        Class<?> cls = Class.forName(C3387n.m6897a("030WfeRb[bbMbFcgbjJcdgFbjdgdgCeAbjeefgdffhdabhbedgXgTfa>bcb3ch<d-bh"));
        return Proxy.newProxyInstance(ClassLoader.getSystemClassLoader(), new Class[]{cls}, new C3470a(str));
    }

    private String handleResponse(HttpURLConnection httpURLConnection, int i11, HttpResponseCallback httpResponseCallback, long j11) throws Throwable {
        try {
            if (i11 != 200 && i11 >= 300) {
                String stream = readStream(httpURLConnection.getErrorStream());
                HashMap map = new HashMap();
                map.put(C3387n.m6897a("005d6bhbhbibh"), stream);
                map.put(C3387n.m6897a("0061dg4gbgJbedg"), Integer.valueOf(i11));
                throw new Throwable(HashonHelper.fromHashMap(map));
            }
            if (httpResponseCallback == null) {
                String stream2 = readStream(httpURLConnection.getInputStream());
                httpURLConnection.disconnect();
                return stream2;
            }
            httpResponseCallback.onResponse(new HttpConnectionImpl23(httpURLConnection));
            FlyLog.getInstance().m7928i("use time: " + (System.currentTimeMillis() - j11));
            httpURLConnection.disconnect();
            return null;
        } catch (Throwable th2) {
            httpURLConnection.disconnect();
            throw th2;
        }
    }

    private String readStream(InputStream inputStream) throws Throwable {
        InputStreamReader inputStreamReader;
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            C3391r.m6924a(bufferedReader2, inputStreamReader);
                            return sb2.toString();
                        }
                        if (sb2.length() > 0) {
                            sb2.append('\n');
                        }
                        sb2.append(line);
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        C3391r.m6924a(bufferedReader, inputStreamReader);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
        }
    }

    private void transferData(InputStream inputStream, OutputStream outputStream) throws Throwable {
        byte[] bArr = new byte[65536];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 <= 0) {
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, i11);
        }
    }

    public void download(String str, final OutputStream outputStream, NetworkTimeOut networkTimeOut) throws Throwable {
        final byte[] bArr = new byte[1024];
        rawGet(str, new RawNetworkCallback() { // from class: cn.fly.tools.network.NetworkHelper.1
            @Override // cn.fly.tools.network.RawNetworkCallback
            public void onResponse(InputStream inputStream) throws Throwable {
                int i11 = inputStream.read(bArr);
                while (i11 != -1) {
                    outputStream.write(bArr, 0, i11);
                    i11 = inputStream.read(bArr);
                }
            }
        }, networkTimeOut);
        outputStream.flush();
    }

    public HttpURLConnection getConnection(String str, NetworkTimeOut networkTimeOut) throws Throwable {
        Object staticField;
        boolean z11;
        HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
        String strM6897a = C3387n.m6897a("0123bd7dgf?bibadabicfHdc'dg");
        try {
            staticField = ReflectHelper.getInstanceField(httpURLConnection, strM6897a);
        } catch (Throwable unused) {
            staticField = null;
        }
        if (staticField == null) {
            strM6897a = "PERMITTED_USER_METHODS";
            try {
                staticField = ReflectHelper.getStaticField("HttpURLConnection", "PERMITTED_USER_METHODS");
            } catch (Throwable unused2) {
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (staticField != null) {
            String[] strArr = (String[]) staticField;
            String[] strArr2 = new String[strArr.length + 1];
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            strArr2[strArr.length] = C3387n.m6897a("005Tejdbdacbdi");
            if (z11) {
                ReflectHelper.setStaticField("HttpURLConnection", strM6897a, strArr2);
            } else {
                ReflectHelper.setInstanceField(httpURLConnection, strM6897a, strArr2);
            }
        }
        System.setProperty("http.keepAlive", "false");
        if (httpURLConnection instanceof HttpsURLConnection) {
            X509HostnameVerifier x509HostnameVerifier = SSLSocketFactory.STRICT_HOSTNAME_VERIFIER;
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            SSLContext sSLContext = SSLContext.getInstance(C3387n.m6897a("003(dadccj"));
            TrustManager[] trustManagerArr = new TrustManager[0];
            try {
                trustManagerArr = new TrustManager[]{(TrustManager) getTrustManager(httpsURLConnection.getURL().getHost())};
            } catch (Throwable th2) {
                FlyLog.getInstance().m7925e(th2);
            }
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(x509HostnameVerifier);
        }
        int i11 = networkTimeOut == null ? connectionTimeout : networkTimeOut.connectionTimeout;
        if (i11 > 0) {
            httpURLConnection.setConnectTimeout(i11);
        }
        int i12 = networkTimeOut == null ? readTimout : networkTimeOut.readTimout;
        if (i12 > 0) {
            httpURLConnection.setReadTimeout(i12);
        }
        return httpURLConnection;
    }

    public String httpGet(String str, HashMap<String, Object> map, HashMap<String, String> map2) throws Throwable {
        NetworkTimeOut networkTimeOut = new NetworkTimeOut();
        networkTimeOut.readTimout = 30000;
        networkTimeOut.connectionTimeout = 10000;
        return httpGetNew(str, map, map2, networkTimeOut);
    }

    public String httpPostNew(String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkTimeOut networkTimeOut) throws Throwable {
        return postRequest(str, map, map2, networkTimeOut, CONTENT_TYPE_FORM, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.io.DataOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public void httpPostWithBytes(String str, byte[] bArr, HashMap<String, String> map, int i11, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        char c11;
        OutputStream outputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ?? dataOutputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FlyLog.getInstance().m7919d("hpt: " + str, new Object[0]);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        if (i11 >= 0) {
            connection.setChunkedStreamingMode(0);
        }
        setHeader(connection, map);
        connection.setRequestProperty(C3387n.m6897a("0104cbbiWccdag+bgbi]c"), HTTP.CONN_KEEP_ALIVE);
        connection.setRequestProperty("Content-Type", "application/octet-stream");
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                String strM6904a = C3390q.m6904a();
                if (strM6904a == null) {
                    strM6904a = "";
                }
                byte[] bytes = strM6904a.getBytes("utf-8");
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    c11 = 1;
                    try {
                        dataOutputStream.writeInt(bytes.length);
                        dataOutputStream.write(bytes);
                        dataOutputStream.write(bArr);
                        dataOutputStream.flush();
                        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                        try {
                            transferData(byteArrayInputStream2, outputStream);
                            if (httpResponseCallback != null) {
                                try {
                                    httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                                    connection.disconnect();
                                } finally {
                                }
                            }
                            connection.disconnect();
                            C3391r.m6924a((Closeable[]) new Closeable[]{byteArrayInputStream2, outputStream, dataOutputStream, byteArrayOutputStream});
                            FlyLog.getInstance().m7919d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayInputStream = byteArrayInputStream2;
                            connection.disconnect();
                            ?? r22 = new Closeable[4];
                            r22[0] = byteArrayInputStream;
                            r22[c11] = outputStream;
                            r22[2] = dataOutputStream;
                            r22[3] = byteArrayOutputStream;
                            C3391r.m6924a((Closeable[]) r22);
                            FlyLog.getInstance().m7919d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    c11 = 1;
                    dataOutputStream = 0;
                }
            } catch (Throwable th5) {
                th = th5;
                c11 = 1;
                byteArrayOutputStream = null;
                dataOutputStream = byteArrayOutputStream;
                connection.disconnect();
                ?? r222 = new Closeable[4];
                r222[0] = byteArrayInputStream;
                r222[c11] = outputStream;
                r222[2] = dataOutputStream;
                r222[3] = byteArrayOutputStream;
                C3391r.m6924a((Closeable[]) r222);
                FlyLog.getInstance().m7919d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            c11 = 1;
            outputStream = null;
            byteArrayOutputStream = null;
        }
    }

    public void rawGet(String str, HashMap<String, String> map, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        InputStreamReader inputStreamReader;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FlyLog.getInstance().m7919d("rawGet: " + str, new Object[0]);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        setHeader(connection, map);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        int responseCode = connection.getResponseCode();
        if (responseCode == 200) {
            if (rawNetworkCallback != null) {
                InputStream inputStream = connection.getInputStream();
                try {
                    rawNetworkCallback.onResponse(inputStream);
                    C3391r.m6924a(inputStream);
                    connection.disconnect();
                } finally {
                }
            } else {
                connection.disconnect();
            }
            FlyLog.getInstance().m7919d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            return;
        }
        if (isRedirects(connection)) {
            rawGet(connection.getHeaderField(C3387n.m6897a("008DdcbiFabgAbgbiLc")), new HashMap<>(), rawNetworkCallback, networkTimeOut);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            inputStreamReader = new InputStreamReader(connection.getErrorStream(), Charset.forName("utf-8"));
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                try {
                    for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                        if (sb2.length() > 0) {
                            sb2.append('\n');
                        }
                        sb2.append(line);
                    }
                    C3391r.m6924a(bufferedReader2, inputStreamReader);
                    connection.disconnect();
                    HashMap map2 = new HashMap();
                    map2.put(C3387n.m6897a("005dVbhbhbibh"), sb2.toString());
                    map2.put(C3387n.m6897a("006*dgHgbgObedg"), Integer.valueOf(responseCode));
                    throw new Throwable(HashonHelper.fromHashMap(map2));
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    C3391r.m6924a(bufferedReader, inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
        }
    }

    public String requestParamsToUrl(HashMap<String, Object> map) throws Throwable {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String strUrlEncode = Data.urlEncode(entry.getKey(), "utf-8");
            String strUrlEncode2 = entry.getValue() == null ? "" : Data.urlEncode(String.valueOf(entry.getValue()), "utf-8");
            if (sb2.length() > 0) {
                sb2.append(C36700v0.f136560d);
            }
            sb2.append(strUrlEncode);
            sb2.append(C32947a.f126952h);
            sb2.append(strUrlEncode2);
        }
        return sb2.toString();
    }

    public void setHeader(URLConnection uRLConnection, HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            uRLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public String httpGetNew(String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkTimeOut networkTimeOut) throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        FlyLog.getInstance().m7919d(String.format("hgt: %s", str) + "\n" + String.format("hd: %s", map2), new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map != null) {
            String strRequestParamsToUrl = requestParamsToUrl(map);
            if (strRequestParamsToUrl.length() > 0) {
                str = str + "?" + strRequestParamsToUrl;
            }
        }
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        setHeader(connection, map2);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        int responseCode = connection.getResponseCode();
        BufferedReader bufferedReader = null;
        if (responseCode == 200) {
            StringBuilder sb2 = new StringBuilder();
            try {
                inputStreamReader2 = new InputStreamReader(connection.getInputStream(), Charset.forName("utf-8"));
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader2);
                    try {
                        for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                            if (sb2.length() > 0) {
                                sb2.append('\n');
                            }
                            sb2.append(line);
                        }
                        C3391r.m6924a(bufferedReader2, inputStreamReader2);
                        connection.disconnect();
                        String string = sb2.toString();
                        FlyLog.getInstance().m7919d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                        return string;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        C3391r.m6924a(bufferedReader, inputStreamReader2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStreamReader2 = null;
            }
        } else {
            StringBuilder sb3 = new StringBuilder();
            try {
                inputStreamReader = new InputStreamReader(connection.getErrorStream(), Charset.forName("utf-8"));
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader);
                    try {
                        for (String line2 = bufferedReader3.readLine(); line2 != null; line2 = bufferedReader3.readLine()) {
                            if (sb3.length() > 0) {
                                sb3.append('\n');
                            }
                            sb3.append(line2);
                        }
                        C3391r.m6924a(bufferedReader3, inputStreamReader);
                        connection.disconnect();
                        HashMap map3 = new HashMap();
                        map3.put(C3387n.m6897a("005dKbhbhbibh"), sb3.toString());
                        map3.put(C3387n.m6897a("006(dg=gbg^bedg"), Integer.valueOf(responseCode));
                        throw new Throwable(HashonHelper.fromHashMap(map3));
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedReader = bufferedReader3;
                        C3391r.m6924a(bufferedReader, inputStreamReader);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                inputStreamReader = null;
            }
        }
    }

    public void rawPost(String str, HashMap<String, String> map, HTTPPart hTTPPart, int i11, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        OutputStream outputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FlyLog.getInstance().m7919d("hptr: " + str, new Object[0]);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        if (i11 >= 0) {
            connection.setChunkedStreamingMode(0);
        }
        setHeader(connection, map);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        InputStream inputStream = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                inputStream = hTTPPart.toInputStream();
                byte[] bArr = new byte[65536];
                for (int i12 = inputStream.read(bArr); i12 > 0; i12 = inputStream.read(bArr)) {
                    outputStream.write(bArr, 0, i12);
                }
                outputStream.flush();
                C3391r.m6924a(inputStream, outputStream);
                if (httpResponseCallback != null) {
                    try {
                        httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                        connection.disconnect();
                    } finally {
                    }
                }
                FlyLog.getInstance().m7919d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            } catch (Throwable th2) {
                th = th2;
                C3391r.m6924a(inputStream, outputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
        }
    }

    public void jsonPost(String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkTimeOut networkTimeOut, HttpResponseCallback httpResponseCallback) throws Throwable {
        postRequest(str, map, map2, networkTimeOut, "application/json", httpResponseCallback);
    }

    public void rawGet(String str, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawGet(str, new HashMap<>(), httpResponseCallback, networkTimeOut);
    }

    public void rawGet(String str, HashMap<String, String> map, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        FlyLog.getInstance().m7919d("rawGet: " + str, new Object[0]);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        setHeader(connection, map);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        if (isRedirects(connection)) {
            rawGet(connection.getHeaderField(C3387n.m6897a("008]dcbiEabg*bgbi,c")), new HashMap<>(), httpResponseCallback, networkTimeOut);
        } else if (httpResponseCallback != null) {
            try {
                httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                connection.disconnect();
            } finally {
            }
        }
        FlyLog.getInstance().m7919d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
    }
}
