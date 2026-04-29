package p892qo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.webkit.Page;
import com.chaoxing.webkit.WebLink;
import ie.C33960f;
import java.util.UUID;
import p051bu.C3018a;
import p720ko.C35322a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qo.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39307b extends C3018a {
    @Override // p051bu.C3018a, cu.InterfaceC32301b
    /* renamed from: c */
    public void mo4597c(Context context, Page page, String text) {
        if (C33960f.m137134j(1000L) || page == null || C33960f.m137127c(page.getUrl())) {
            return;
        }
        C35322a.m140667c(context, page, text);
    }

    @Override // p051bu.C3018a, cu.InterfaceC32301b
    /* renamed from: a */
    public String mo4595a(Context context, WebLink link) {
        String string = UUID.randomUUID().toString();
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(link.getToolbarType());
        webViewerParams.setToolbarType(link.getToolbarType());
        if (link.getToolbarType() == 0) {
            webViewerParams.setToolbarType(0);
        }
        webViewerParams.setTitle(link.getTitle());
        webViewerParams.setUrl(link.getUrl());
        webViewerParams.setPostFields(link.getPostFields());
        intent.putExtra("webViewerParams", webViewerParams);
        intent.putExtra(WebAppViewerFragment.f86021C0, string);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        return string;
    }

    @Override // p051bu.C3018a, cu.InterfaceC32301b
    /* renamed from: b */
    public boolean mo4596b(String pageId, String jsBridgeName, String message) {
        try {
            WebAppViewerFragment webAppViewerFragmentM93662d = C23365x.m93659c().m93662d(pageId);
            if (webAppViewerFragmentM93662d != null && webAppViewerFragmentM93662d.isAdded()) {
                webAppViewerFragmentM93662d.m93507Ha(jsBridgeName, message);
                return true;
            }
            return false;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    @Override // p051bu.C3018a, cu.InterfaceC32301b
    /* renamed from: d */
    public boolean mo4598d(String pageId, String message) {
        try {
            WebAppViewerFragment webAppViewerFragmentM93662d = C23365x.m93659c().m93662d(pageId);
            if (webAppViewerFragmentM93662d != null && webAppViewerFragmentM93662d.isAdded()) {
                webAppViewerFragmentM93662d.m93506Ga(message);
                return true;
            }
            return false;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }
}
