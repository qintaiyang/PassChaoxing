package cn.com.chinatelecom.account.api.p070c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.p069b.C3233c;
import cn.com.chinatelecom.account.api.p071d.C3249d;
import cn.com.chinatelecom.account.api.p071d.C3252g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.HttpHeaders;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.api.c.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractC3242f implements InterfaceC3241e {

    /* renamed from: b */
    private static final String f4107b = "f";

    /* renamed from: a */
    protected Context f4108a;

    /* renamed from: a */
    public static void m5738a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                int iM5713a = C3233c.m5713a(C3233c.m5716b(str));
                Class<?> cls = Class.forName("android.net.ConnectivityManager");
                Class<?> cls2 = Integer.TYPE;
                ((Boolean) cls.getMethod("requestRouteToHost", cls2, cls2).invoke(connectivityManager, 5, Integer.valueOf(iM5713a))).getClass();
            }
        } catch (Throwable th2) {
            C3225a.m5673a(f4107b, "http doPost > requestUrlToRoute error", th2);
        }
    }

    /* renamed from: b */
    public HttpURLConnection m5743b(String str, String str2, int i11, C3243g c3243g) throws IOException {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((c3243g.f4109a == null || !m5740a()) ? NBSInstrumentation.openConnection(url.openConnection()) : c3243g.f4109a.openConnection(url));
        httpURLConnection.setRequestProperty("accept", "*/*");
        if (i11 == 0) {
            httpURLConnection.setRequestMethod("GET");
        } else {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
        }
        httpURLConnection.setConnectTimeout(c3243g.m5745a());
        httpURLConnection.setReadTimeout(c3243g.m5746b());
        httpURLConnection.setUseCaches(false);
        if (!m5739b() && !m5740a()) {
            httpURLConnection.setInstanceFollowRedirects(false);
        }
        httpURLConnection.addRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
        httpURLConnection.addRequestProperty("reqId", c3243g.f4112d);
        httpURLConnection.addRequestProperty("deviceId", C3249d.m5788a(this.f4108a));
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
    private boolean m5739b() {
        return C3252g.m5838c(this.f4108a);
    }

    /* renamed from: a */
    public boolean m5740a() {
        return true;
    }

    /* renamed from: c */
    public HttpsURLConnection m5744c(String str, String str2, int i11, C3243g c3243g) throws IOException {
        URL url = new URL(str);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) ((c3243g.f4109a == null || !m5740a()) ? NBSInstrumentation.openConnection(url.openConnection()) : c3243g.f4109a.openConnection(url));
        httpsURLConnection.setRequestProperty("accept", "*/*");
        if (i11 == 0) {
            httpsURLConnection.setRequestMethod("GET");
        } else {
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setDoInput(true);
        }
        httpsURLConnection.setConnectTimeout(c3243g.m5745a());
        httpsURLConnection.setReadTimeout(c3243g.m5746b());
        httpsURLConnection.setUseCaches(false);
        if (!m5739b() && !m5740a()) {
            httpsURLConnection.setInstanceFollowRedirects(false);
        }
        httpsURLConnection.addRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
        httpsURLConnection.addRequestProperty("reqId", c3243g.f4112d);
        httpsURLConnection.addRequestProperty("deviceId", C3249d.m5788a(this.f4108a));
        Map<String, String> map = c3243g.f4117i;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : c3243g.f4117i.entrySet()) {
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

    public AbstractC3242f(Context context) {
        this.f4108a = context;
    }

    /* renamed from: a */
    public boolean m5741a(String str) {
        return str.startsWith("https");
    }

    /* renamed from: a */
    public boolean m5742a(boolean z11, String str) {
        return z11 && str != null;
    }
}
