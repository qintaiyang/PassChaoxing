package com.networkbench.agent.impl.instrumentation;

import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p379c.RunnableC29159b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class NBSInstrumentation {
    private static final InterfaceC29242e log = C29243f.m117462a();

    @NBSWrapReturn(className = "java/net/URL", methodDesc = "()Ljava/net/URLConnection;", methodName = "openConnection")
    public static URLConnection openConnection(URLConnection uRLConnection) {
        if (uRLConnection == null) {
            return uRLConnection;
        }
        try {
            if (Harvest.isHttp_network_enabled()) {
                C29245h.m117485l("URLConnection openConnection gather  begin !!");
                if (uRLConnection instanceof HttpsURLConnection) {
                    return new NBSHttpsURLConnectionExtension((HttpsURLConnection) uRLConnection);
                }
                if (uRLConnection instanceof HttpURLConnection) {
                    return new NBSHttpURLConnectionExtension((HttpURLConnection) uRLConnection);
                }
            }
            return uRLConnection;
        } catch (Throwable th2) {
            log.mo117460d("NBSInstrumentation openConnection() has an error : " + th2);
            return uRLConnection;
        }
    }

    @NBSWrapReturn(className = "java.net.URL", methodDesc = "(Ljava/net/Proxy;)Ljava/net/URLConnection;", methodName = "openConnection")
    public static URLConnection openConnectionWithProxy(URLConnection uRLConnection) {
        if (uRLConnection == null) {
            return uRLConnection;
        }
        try {
            if (Harvest.isHttp_network_enabled()) {
                C29245h.m117485l("URLConnection openConnectionWithProxy gather  begin !!");
                if (uRLConnection instanceof HttpsURLConnection) {
                    return new NBSHttpsURLConnectionExtension((HttpsURLConnection) uRLConnection);
                }
                if (uRLConnection instanceof HttpURLConnection) {
                    return new NBSHttpURLConnectionExtension((HttpURLConnection) uRLConnection);
                }
            }
            return uRLConnection;
        } catch (Throwable th2) {
            log.mo117460d("NBSInstrumentation openConnectionWithProxy() has an error : " + th2);
            return uRLConnection;
        }
    }

    private static URLConnection controllerDispatchConnection(String str, URL url, URLConnection uRLConnection) {
        String strM117073a = RunnableC29159b.m117065a().m117073a(str);
        if (!TextUtils.isEmpty(strM117073a)) {
            try {
                return new URL(url.getProtocol() + HttpConstant.SCHEME_SPLIT + strM117073a + url.getFile()).openConnection();
            } catch (IOException e11) {
                log.mo117460d("NBSInstrumentation---urlConnection " + e11.getMessage());
            }
        }
        return uRLConnection;
    }
}
