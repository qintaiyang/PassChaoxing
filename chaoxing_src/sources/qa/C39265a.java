package qa;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qa.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39265a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qa.a$a */
    public static class a {

        /* renamed from: a */
        public Context f142731a;

        /* renamed from: b */
        public String f142732b;

        /* renamed from: c */
        public String f142733c;

        /* renamed from: a */
        public Intent m159746a() {
            Intent intent = new Intent(this.f142731a, (Class<?>) WebAppViewerActivity.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(1);
            webViewerParams.setToolbarType(2);
            webViewerParams.setTitle(this.f142732b);
            webViewerParams.setUrl(this.f142733c);
            intent.putExtra("webViewerParams", webViewerParams);
            return intent;
        }

        /* renamed from: b */
        public a m159747b(String url) {
            this.f142733c = url;
            return this;
        }

        /* renamed from: g */
        public a m159752g(@StringRes int resId) {
            this.f142732b = this.f142731a.getString(resId);
            return this;
        }

        /* renamed from: h */
        public a m159753h(String title) {
            this.f142732b = title;
            return this;
        }

        public a(Context context) {
            this.f142731a = context;
        }

        /* renamed from: c */
        public a m159748c(URL url) {
            this.f142733c = url.toString();
            return this;
        }

        /* renamed from: d */
        public void m159749d() {
            Intent intentM159746a = m159746a();
            if (!(this.f142731a instanceof Activity)) {
                intentM159746a.addFlags(268435456);
            }
            this.f142731a.startActivity(intentM159746a);
        }

        /* renamed from: e */
        public void m159750e(Activity activity, int requestCode) {
            activity.startActivityForResult(m159746a(), requestCode);
        }

        /* renamed from: f */
        public void m159751f(Fragment fragment, int requestCode) {
            fragment.startActivityForResult(m159746a(), requestCode);
        }
    }

    /* renamed from: a */
    public static a m159745a(Context context) {
        return new a(context);
    }
}
