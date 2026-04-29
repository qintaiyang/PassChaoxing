package com.huawei.secure.android.common.webview;

import android.util.Log;
import android.webkit.WebView;
import com.huawei.secure.android.common.util.C27887b;
import com.huawei.secure.android.common.util.C27888c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SafeGetUrl {

    /* renamed from: c */
    private static final String f105479c = "SafeGetUrl";

    /* renamed from: d */
    private static final long f105480d = 200;

    /* renamed from: a */
    private String f105481a;

    /* renamed from: b */
    private WebView f105482b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.secure.android.common.webview.SafeGetUrl$a */
    public class RunnableC27893a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ CountDownLatch f105483a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27893a(CountDownLatch countDownLatch) {
            this.f105483a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SafeGetUrl safeGetUrl = SafeGetUrl.this;
            safeGetUrl.setUrl(safeGetUrl.f105482b.getUrl());
            this.f105483a.countDown();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public SafeGetUrl() {
    }

    public SafeGetUrl(WebView webView) {
        this.f105482b = webView;
    }

    public String getUrlMethod() throws InterruptedException {
        if (this.f105482b == null) {
            return "";
        }
        if (C27887b.m112891a()) {
            return this.f105482b.getUrl();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        C27888c.m112892a(new RunnableC27893a(countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            Log.e(f105479c, "getUrlMethod: InterruptedException " + e11.getMessage(), e11);
        }
        return this.f105481a;
    }

    public WebView getWebView() {
        return this.f105482b;
    }

    public void setUrl(String str) {
        this.f105481a = str;
    }

    public void setWebView(WebView webView) {
        this.f105482b = webView;
    }
}
