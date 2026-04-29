package p1023vp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40784c {
    /* renamed from: a */
    public static Intent m165658a(Context context, String title, String url) {
        Uri uri;
        try {
            uri = Uri.parse(url);
        } catch (Exception e11) {
            e11.printStackTrace();
            uri = null;
        }
        if (uri != null && uri.getScheme() == null) {
            url = "http://" + url;
        }
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        return intent;
    }
}
