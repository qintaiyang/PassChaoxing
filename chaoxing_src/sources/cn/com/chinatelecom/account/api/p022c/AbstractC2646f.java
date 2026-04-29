package cn.com.chinatelecom.account.api.p022c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import anet.channel.request.Request;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.p021b.C2637c;
import cn.com.chinatelecom.account.api.p023d.C2653d;
import cn.com.chinatelecom.account.api.p023d.C2656g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.api.c.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractC2646f implements InterfaceC2645e {

    /* renamed from: b */
    private static final String f2164b = "f";

    /* renamed from: a */
    protected Context f2165a;

    /* renamed from: a */
    public static void m2142a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                int iM2117a = C2637c.m2117a(C2637c.m2120b(str));
                Class<?> cls = Class.forName("android.net.ConnectivityManager");
                Class<?> cls2 = Integer.TYPE;
                ((Boolean) cls.getMethod("requestRouteToHost", cls2, cls2).invoke(connectivityManager, 5, Integer.valueOf(iM2117a))).getClass();
            }
        } catch (Throwable th) {
            C2629a.m2077a(f2164b, "http doPost > requestUrlToRoute error", th);
        }
    }

    /* renamed from: b */
    public HttpURLConnection m2147b(String str, String str2, int i2, C2647g c2647g) throws IOException {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((c2647g.f2166a == null || !m2144a()) ? NBSInstrumentation.openConnection(url.openConnection()) : c2647g.f2166a.openConnection(url));
        httpURLConnection.setRequestProperty("accept", "*/*");
        if (i2 == 0) {
            httpURLConnection.setRequestMethod(Request.Method.GET);
        } else {
            httpURLConnection.setRequestMethod(Request.Method.POST);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
        }
        httpURLConnection.setConnectTimeout(c2647g.m2149a());
        httpURLConnection.setReadTimeout(c2647g.m2150b());
        httpURLConnection.setUseCaches(false);
        if (!m2143b() && !m2144a()) {
            httpURLConnection.setInstanceFollowRedirects(false);
        }
        httpURLConnection.addRequestProperty("Accept-Charset", Request.DEFAULT_CHARSET);
        httpURLConnection.addRequestProperty("reqId", c2647g.f2169d);
        httpURLConnection.addRequestProperty(DispatchConstants.DEVICEID, C2653d.m2192a(this.f2165a));
        if (TextUtils.isEmpty(str2)) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(httpURLConnection.getOutputStream()));
        dataOutputStream.write(str2.getBytes(Request.DEFAULT_CHARSET));
        dataOutputStream.flush();
        dataOutputStream.close();
        return httpURLConnection;
    }

    /* renamed from: b */
    private boolean m2143b() {
        return C2656g.m2242c(this.f2165a);
    }

    /* renamed from: a */
    public boolean m2144a() {
        return true;
    }

    /* renamed from: c */
    public HttpsURLConnection m2148c(String str, String str2, int i2, C2647g c2647g) throws IOException {
        URL url = new URL(str);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) ((c2647g.f2166a == null || !m2144a()) ? NBSInstrumentation.openConnection(url.openConnection()) : c2647g.f2166a.openConnection(url));
        httpsURLConnection.setRequestProperty("accept", "*/*");
        if (i2 == 0) {
            httpsURLConnection.setRequestMethod(Request.Method.GET);
        } else {
            httpsURLConnection.setRequestMethod(Request.Method.POST);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setDoInput(true);
        }
        httpsURLConnection.setConnectTimeout(c2647g.m2149a());
        httpsURLConnection.setReadTimeout(c2647g.m2150b());
        httpsURLConnection.setUseCaches(false);
        if (!m2143b() && !m2144a()) {
            httpsURLConnection.setInstanceFollowRedirects(false);
        }
        httpsURLConnection.addRequestProperty("Accept-Charset", Request.DEFAULT_CHARSET);
        httpsURLConnection.addRequestProperty("reqId", c2647g.f2169d);
        httpsURLConnection.addRequestProperty(DispatchConstants.DEVICEID, C2653d.m2192a(this.f2165a));
        Map<String, String> map = c2647g.f2174i;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : c2647g.f2174i.entrySet()) {
                httpsURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        if (TextUtils.isEmpty(str2)) {
            httpsURLConnection.connect();
            return httpsURLConnection;
        }
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(httpsURLConnection.getOutputStream()));
        dataOutputStream.write(str2.getBytes(Request.DEFAULT_CHARSET));
        dataOutputStream.flush();
        dataOutputStream.close();
        return httpsURLConnection;
    }

    public AbstractC2646f(Context context) {
        this.f2165a = context;
    }

    /* renamed from: a */
    public boolean m2145a(String str) {
        return str.startsWith("https");
    }

    /* renamed from: a */
    public boolean m2146a(boolean z, String str) {
        return z && str != null;
    }
}
