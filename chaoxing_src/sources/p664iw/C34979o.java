package p664iw;

import android.os.Build;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import com.umeng.analytics.MobclickAgent;
import java.util.HashMap;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: iw.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34979o extends NBSWebViewClient {
    /* renamed from: b */
    public static void m138920b() {
        if (C0112b.m561b()) {
            try {
                HashMap map = new HashMap();
                map.put("puid", AccountManager.m97946E().m97969F().getPuid());
                MobclickAgent.onEventObject(C8104e.m30969l().m30979m(), "onDebug", map);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        m138920b();
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        try {
            super.onRenderProcessGone(view, detail);
            if (view != null) {
                C6335d.m22919d().mo22935D("onRenderProcessGone: " + view.getContext().toString());
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
                view.destroy();
                return true;
            }
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return true;
        }
    }
}
