package com.tencent.open;

import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.tencent.open.log.SLog;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30388b {

    /* renamed from: a */
    protected HashMap<String, b> f115666a = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.open.b$b */
    public static class b {
        public boolean customCallback() {
            return false;
        }

        public void call(String str, List<String> list, a aVar) throws SecurityException {
            Method method;
            NBSRunnableInstrumentation.preRunMethod(this);
            Method[] declaredMethods = getClass().getDeclaredMethods();
            int length = declaredMethods.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i11];
                if (method.getName().equals(str) && method.getParameterTypes().length == list.size()) {
                    break;
                } else {
                    i11++;
                }
            }
            if (method == null) {
                if (aVar != null) {
                    aVar.mo123054a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            try {
                int size = list.size();
                Object objInvoke = size != 0 ? size != 1 ? size != 2 ? size != 3 ? size != 4 ? size != 5 ? method.invoke(this, list.get(0), list.get(1), list.get(2), list.get(3), list.get(4), list.get(5)) : method.invoke(this, list.get(0), list.get(1), list.get(2), list.get(3), list.get(4)) : method.invoke(this, list.get(0), list.get(1), list.get(2), list.get(3)) : method.invoke(this, list.get(0), list.get(1), list.get(2)) : method.invoke(this, list.get(0), list.get(1)) : method.invoke(this, list.get(0)) : method.invoke(this, null);
                Class<?> returnType = method.getReturnType();
                SLog.m123114d("openSDK_LOG.JsBridge", "-->call, result: " + objInvoke + " | ReturnType: " + returnType.getName());
                if ("void".equals(returnType.getName()) || returnType == Void.class) {
                    if (aVar != null) {
                        aVar.mo123055a((Object) null);
                    }
                } else if (aVar != null && customCallback()) {
                    aVar.mo123056a(objInvoke != null ? objInvoke.toString() : null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Exception e11) {
                SLog.m123117e("openSDK_LOG.JsBridge", "-->handler call mehtod ex. targetMethod: " + method, e11);
                if (aVar != null) {
                    aVar.mo123054a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* renamed from: a */
    public void m123049a(b bVar, String str) {
        this.f115666a.put(str, bVar);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.open.b$a */
    public static class a {

        /* renamed from: a */
        protected WeakReference<WebView> f115668a;

        /* renamed from: b */
        protected long f115669b;

        /* renamed from: c */
        protected String f115670c;

        /* renamed from: a */
        public void mo123055a(Object obj) {
            String string;
            WebView webView = this.f115668a.get();
            if (webView == null) {
                return;
            }
            if (obj instanceof String) {
                string = "'" + ((Object) ((String) obj).replace("\\", "\\\\").replace("'", "\\'")) + "'";
            } else {
                string = ((obj instanceof Number) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Boolean)) ? obj.toString() : "'undefined'";
            }
            NBSWebLoadInstrument.loadUrl((View) webView, "javascript:window.JsBridge&&JsBridge.callback(" + this.f115669b + ",{'r':0,'result':" + string + "});");
        }

        public a(WebView webView, long j11, String str) {
            this.f115668a = new WeakReference<>(webView);
            this.f115669b = j11;
            this.f115670c = str;
        }

        /* renamed from: a */
        public void mo123054a() {
            WebView webView = this.f115668a.get();
            if (webView == null) {
                return;
            }
            NBSWebLoadInstrument.loadUrl((View) webView, "javascript:window.JsBridge&&JsBridge.callback(" + this.f115669b + ",{'r':1,'result':'no such method'})");
        }

        /* renamed from: a */
        public void mo123056a(String str) {
            WebView webView = this.f115668a.get();
            if (webView != null) {
                NBSWebLoadInstrument.loadUrl((View) webView, "javascript:" + str);
            }
        }
    }

    /* renamed from: a */
    public void mo123050a(String str, String str2, List<String> list, a aVar) throws SecurityException {
        SLog.m123122v("openSDK_LOG.JsBridge", "getResult---objName = " + str + " methodName = " + str2);
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            try {
                list.set(i11, URLDecoder.decode(list.get(i11), "UTF-8"));
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        b bVar = this.f115666a.get(str);
        if (bVar != null) {
            SLog.m123114d("openSDK_LOG.JsBridge", "call----");
            bVar.call(str2, list, aVar);
        } else {
            SLog.m123114d("openSDK_LOG.JsBridge", "not call----objName NOT FIND");
            if (aVar != null) {
                aVar.mo123054a();
            }
        }
    }

    /* renamed from: a */
    public boolean mo123051a(WebView webView, String str) throws SecurityException {
        SLog.m123122v("openSDK_LOG.JsBridge", "-->canHandleUrl---url = " + str);
        if (str == null || !Uri.parse(str).getScheme().equals("jsbridge")) {
            return false;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList((str + MqttTopic.MULTI_LEVEL_WILDCARD_PATTERN).split("/")));
        if (arrayList.size() < 6) {
            return false;
        }
        mo123050a((String) arrayList.get(2), (String) arrayList.get(3), arrayList.subList(4, arrayList.size() - 1), new a(webView, 4L, str));
        return true;
    }
}
