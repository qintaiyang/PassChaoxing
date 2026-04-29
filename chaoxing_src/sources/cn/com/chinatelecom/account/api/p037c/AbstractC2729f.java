package cn.com.chinatelecom.account.api.p037c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import anet.channel.request.Request;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.p036b.C2720c;
import cn.com.chinatelecom.account.api.p038d.C2736d;
import cn.com.chinatelecom.account.api.p038d.C2739g;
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
public abstract class AbstractC2729f implements InterfaceC2728e {

    /* renamed from: b */
    private static final String f2406b = "f";

    /* renamed from: a */
    protected Context f2407a;

    /* renamed from: a */
    public static void m2447a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                int iM2422a = C2720c.m2422a(C2720c.m2425b(str));
                Class<?> cls = Class.forName("android.net.ConnectivityManager");
                Class<?> cls2 = Integer.TYPE;
                ((Boolean) cls.getMethod("requestRouteToHost", cls2, cls2).invoke(connectivityManager, 5, Integer.valueOf(iM2422a))).getClass();
            }
        } catch (Throwable th) {
            C2712a.m2382a(f2406b, "http doPost > requestUrlToRoute error", th);
        }
    }

    /* renamed from: b */
    public HttpURLConnection m2452b(String str, String str2, int i9, C2730g c2730g) throws IOException {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((c2730g.f2408a == null || !m2449a()) ? NBSInstrumentation.openConnection(url.openConnection()) : c2730g.f2408a.openConnection(url));
        httpURLConnection.setRequestProperty("accept", "*/*");
        if (i9 == 0) {
            httpURLConnection.setRequestMethod(Request.Method.GET);
        } else {
            httpURLConnection.setRequestMethod(Request.Method.POST);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
        }
        httpURLConnection.setConnectTimeout(c2730g.m2454a());
        httpURLConnection.setReadTimeout(c2730g.m2455b());
        httpURLConnection.setUseCaches(false);
        if (!m2448b() && !m2449a()) {
            httpURLConnection.setInstanceFollowRedirects(false);
        }
        httpURLConnection.addRequestProperty("Accept-Charset", "UTF-8");
        httpURLConnection.addRequestProperty("reqId", c2730g.f2411d);
        httpURLConnection.addRequestProperty(DispatchConstants.DEVICEID, C2736d.m2497a(this.f2407a));
        if (TextUtils.isEmpty(str2)) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(httpURLConnection.getOutputStream()));
        dataOutputStream.write(str2.getBytes("UTF-8"));
        dataOutputStream.flush();
        dataOutputStream.close();
        return httpURLConnection;
    }

    /* renamed from: b */
    private boolean m2448b() {
        return C2739g.m2547c(this.f2407a);
    }

    /* renamed from: a */
    public boolean m2449a() {
        return true;
    }

    /* renamed from: c */
    public HttpsURLConnection m2453c(String str, String str2, int i9, C2730g c2730g) throws IOException {
        URL url = new URL(str);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) ((c2730g.f2408a == null || !m2449a()) ? NBSInstrumentation.openConnection(url.openConnection()) : c2730g.f2408a.openConnection(url));
        httpsURLConnection.setRequestProperty("accept", "*/*");
        if (i9 == 0) {
            httpsURLConnection.setRequestMethod(Request.Method.GET);
        } else {
            httpsURLConnection.setRequestMethod(Request.Method.POST);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setDoInput(true);
        }
        httpsURLConnection.setConnectTimeout(c2730g.m2454a());
        httpsURLConnection.setReadTimeout(c2730g.m2455b());
        httpsURLConnection.setUseCaches(false);
        if (!m2448b() && !m2449a()) {
            httpsURLConnection.setInstanceFollowRedirects(false);
        }
        httpsURLConnection.addRequestProperty("Accept-Charset", "UTF-8");
        httpsURLConnection.addRequestProperty("reqId", c2730g.f2411d);
        httpsURLConnection.addRequestProperty(DispatchConstants.DEVICEID, C2736d.m2497a(this.f2407a));
        Map<String, String> map = c2730g.f2416i;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : c2730g.f2416i.entrySet()) {
                httpsURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        if (TextUtils.isEmpty(str2)) {
            httpsURLConnection.connect();
            return httpsURLConnection;
        }
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(httpsURLConnection.getOutputStream()));
        dataOutputStream.write(str2.getBytes("UTF-8"));
        dataOutputStream.flush();
        dataOutputStream.close();
        return httpsURLConnection;
    }

    public AbstractC2729f(Context context) {
        this.f2407a = context;
    }

    /* renamed from: a */
    public boolean m2450a(String str) {
        return str.startsWith("https");
    }

    /* renamed from: a */
    public boolean m2451a(boolean z9, String str) {
        return z9 && str != null;
    }
}
