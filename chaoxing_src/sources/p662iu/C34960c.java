package p662iu;

import android.content.Context;
import android.webkit.WebResourceResponse;
import com.chaoxing.webview.ppt.PptPage;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33966l;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iu.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34960c {

    /* renamed from: a */
    public static final String f132309a = "https://office.superlib.com/";

    /* renamed from: b */
    public static final String f132310b = "ppt";

    /* renamed from: c */
    public static final String f132311c = "image/png";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iu.c$a */
    public class a implements InterfaceC33966l<WebResourceResponse> {

        /* renamed from: a */
        public final /* synthetic */ Context f132312a;

        /* renamed from: b */
        public final /* synthetic */ PptPage f132313b;

        /* renamed from: c */
        public final /* synthetic */ String f132314c;

        public a(final Context val$context, final PptPage val$page, final String val$url) {
            this.f132312a = val$context;
            this.f132313b = val$page;
            this.f132314c = val$url;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WebResourceResponse run() throws Throwable {
            File fileM138860c = C34960c.m138860c(this.f132312a, this.f132313b);
            if (!fileM138860c.exists()) {
                fileM138860c = new C34958a().m138849c(this.f132312a, this.f132313b, this.f132314c);
            }
            if (fileM138860c == null || !fileM138860c.exists()) {
                return null;
            }
            return C34960c.this.m138862e(fileM138860c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iu.c$b */
    public class b implements InterfaceC33966l<WebResourceResponse> {

        /* renamed from: a */
        public final /* synthetic */ File f132316a;

        public b(final File val$pageFile) {
            this.f132316a = val$pageFile;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WebResourceResponse run() throws Throwable {
            return new WebResourceResponse("image/png", StandardCharsets.UTF_8.name(), new FileInputStream(this.f132316a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iu.c$c */
    public static final class c {

        /* renamed from: a */
        public static final C34960c f132318a = new C34960c(null);
    }

    public /* synthetic */ C34960c(a aVar) {
        this();
    }

    /* renamed from: e */
    public final WebResourceResponse m138862e(final File pageFile) {
        if (pageFile != null && pageFile.exists() && pageFile.isFile()) {
            return (WebResourceResponse) C33968n.m137220a(null, new b(pageFile));
        }
        return null;
    }

    /* renamed from: f */
    public WebResourceResponse m138863f(final Context context, final PptPage page, final String url) {
        if (context == null || page == null || C33960f.m137127c(url)) {
            return null;
        }
        return (WebResourceResponse) C33968n.m137220a(null, new a(context, page, url));
    }

    public C34960c() {
    }

    /* renamed from: b */
    public static C34960c m138859b() {
        return c.f132318a;
    }

    /* renamed from: c */
    public static File m138860c(Context context, PptPage page) {
        File file = new File(C39258a.m159704f(context).getDirectory(), "ppt");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file.getAbsolutePath() + File.separator + page.getPptId() + "_" + page.getId());
    }

    /* renamed from: d */
    public static File m138861d(Context context, PptPage page) {
        File file = new File(C39258a.m159704f(context).getDirectory(), "ppt");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file.getAbsolutePath() + File.separator + page.getPptId() + "_" + page.getId() + ".tmp");
    }
}
