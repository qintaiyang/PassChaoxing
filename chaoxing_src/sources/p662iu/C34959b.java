package p662iu;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.chaoxing.webview.ppt.PptPage;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33964j;
import ie.C33968n;
import ie.InterfaceC33966l;
import java.net.URL;
import java.util.Map;
import java.util.Objects;
import p624he.C33630f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iu.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34959b {

    /* renamed from: a */
    public static final String f132304a = "/p/imagehandler.ashx";

    /* renamed from: b */
    public static final String f132305b = "z";

    /* renamed from: c */
    public static final String f132306c = "usid";

    /* renamed from: d */
    public static final String f132307d = "Rid";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iu.b$a */
    public class a implements InterfaceC33966l<PptPage> {

        /* renamed from: a */
        public final /* synthetic */ URL f132308a;

        public a(final URL val$url) {
            this.f132308a = val$url;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PptPage run() throws Throwable {
            Map<String, String> mapM135970b = C33630f.m135970b(this.f132308a);
            if (!mapM135970b.containsKey("z") || !mapM135970b.containsKey("usid") || !mapM135970b.containsKey(C34959b.f132307d)) {
                return null;
            }
            PptPage pptPage = new PptPage();
            pptPage.setId(mapM135970b.get(C34959b.f132307d));
            mapM135970b.remove("z");
            mapM135970b.remove("usid");
            mapM135970b.remove(C34959b.f132307d);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f132308a.getProtocol());
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.f132308a.getHost());
            sb2.append(this.f132308a.getPort() == this.f132308a.getDefaultPort() ? "" : Constants.COLON_SEPARATOR + this.f132308a.getPort());
            sb2.append(this.f132308a.getPath());
            sb2.append("?");
            for (Map.Entry<String, String> entry : mapM135970b.entrySet()) {
                sb2.append(entry.getKey());
                sb2.append("=");
                sb2.append(entry.getValue() == null ? "" : entry.getValue());
            }
            pptPage.setPptId(C33964j.m137169c(sb2.toString()));
            return pptPage;
        }
    }

    /* renamed from: d */
    public static WebResourceResponse m138854d(Context context, Uri uri) {
        URL urlM138856f;
        PptPage pptPageM138853c;
        if (context == null || (urlM138856f = m138856f(uri)) == null || (pptPageM138853c = m138853c(urlM138856f)) == null) {
            return null;
        }
        return C34960c.m138859b().m138863f(context.getApplicationContext(), pptPageM138853c, urlM138856f.toString());
    }

    /* renamed from: f */
    public static URL m138856f(Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            return new URL(uri.toString());
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m138852b(String url) {
        Uri uri;
        if (url != null) {
            try {
                uri = Uri.parse(url);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } else {
            uri = null;
        }
        return m138851a(uri);
    }

    /* renamed from: c */
    public static PptPage m138853c(final URL url) {
        return (PptPage) C33968n.m137220a(null, new a(url));
    }

    /* renamed from: e */
    public static WebResourceResponse m138855e(Context context, String url) {
        Uri uri;
        if (url != null) {
            try {
                uri = Uri.parse(url);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } else {
            uri = null;
        }
        return m138854d(context, uri);
    }

    /* renamed from: a */
    public static boolean m138851a(final Uri uri) {
        URL urlM138856f = m138856f(uri);
        if (urlM138856f == null || !Objects.equals(urlM138856f.getPath(), f132304a) || m138853c(urlM138856f) == null) {
            return false;
        }
        return true;
    }
}
