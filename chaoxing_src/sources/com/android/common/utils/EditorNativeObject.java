package com.android.common.utils;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EditorNativeObject {
    private static final String JS_NAME = "Native";
    private JsCall caller;
    private Impl impl = new Impl();
    private WebView webView;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Impl {
        public Impl() {
        }

        @JavascriptInterface
        public void doWork(final String s11) {
            EditorNativeObject.this.webView.post(new Runnable() { // from class: com.android.common.utils.EditorNativeObject.Impl.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        EditorNativeObject.this.caller.doWork(new JSONObject(s11), EditorNativeObject.this.webView);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @JavascriptInterface
        public void play(final String s11) {
            if (EditorNativeObject.this.caller != null) {
                EditorNativeObject.this.webView.post(new Runnable() { // from class: com.android.common.utils.EditorNativeObject.Impl.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface JsCall {
        void doWork(JSONObject obj, WebView webView);

        void play(String jsonStr, WebView webView, String comeFrom);
    }

    /* renamed from: on */
    public void m12082on(JsCall caller) {
        this.caller = caller;
    }

    private EditorNativeObject(WebView v11) {
        this.webView = v11;
    }

    public static EditorNativeObject inject(WebView webView) {
        if (webView.getTag(-1968751561) == null) {
            EditorNativeObject editorNativeObject = new EditorNativeObject(webView);
            webView.addJavascriptInterface(editorNativeObject.impl, JS_NAME);
            webView.setTag(-1968751561, editorNativeObject);
            return editorNativeObject;
        }
        return (EditorNativeObject) webView.getTag(-1968751561);
    }
}
