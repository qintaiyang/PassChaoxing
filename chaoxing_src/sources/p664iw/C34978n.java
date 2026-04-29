package p664iw;

import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C19747o;
import ie.C33959e;
import ie.C33964j;
import ie.C33967m;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iw.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34978n {

    /* renamed from: a */
    public static final String f132368a = "webview/image";

    /* renamed from: d */
    public static final String f132371d = "web_view_image_cache";

    /* renamed from: e */
    public static final String f132372e = "last_clean_time";

    /* renamed from: b */
    public static Semaphore f132369b = new Semaphore(1);

    /* renamed from: c */
    public static final long f132370c = TimeUnit.DAYS.toMillis(30);

    /* renamed from: f */
    public static boolean f132373f = false;

    /* renamed from: e */
    public static String m138913e(String url) {
        if (url == null) {
            return null;
        }
        String lowerCase = url.toLowerCase();
        if (lowerCase.indexOf(C19747o.f72588d) > 0) {
            return C19747o.f72588d;
        }
        if (lowerCase.indexOf(".png") > 0) {
            return ".png";
        }
        if (lowerCase.indexOf(".webp") > 0) {
            return ".webp";
        }
        return null;
    }

    /* renamed from: c */
    public static String m138911c(String url) {
        return C33964j.m137169c(url) + m138913e(url);
    }

    /* renamed from: d */
    public static File m138912d(Context context) {
        File file = new File(C39258a.m159704f(context).getDirectory(), f132368a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: f */
    public static long m138914f(Context context) {
        return C33967m.m137206m(context, f132371d, f132372e, 0L);
    }

    /* renamed from: g */
    public static InputStream m138915g(File file) throws Exception {
        if (file != null && file.exists() && file.isFile()) {
            return new FileInputStream(file);
        }
        return null;
    }

    /* renamed from: h */
    public static boolean m138916h(Context context) {
        return f132373f || System.currentTimeMillis() - m138914f(context) < f132370c;
    }

    /* renamed from: k */
    public static void m138919k(Context context) {
        C33967m.m137218y(context, f132371d, f132372e, System.currentTimeMillis());
    }

    /* renamed from: a */
    public static void m138909a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (f132369b.tryAcquire() && !m138916h(applicationContext)) {
            try {
                for (File file : m138912d(applicationContext).listFiles()) {
                    try {
                        if (file.isFile() && System.currentTimeMillis() - file.lastModified() > f132370c) {
                            file.delete();
                            C6335d.m22919d().mo22952m("clear cache: " + file.getAbsolutePath());
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* renamed from: b */
    public static InputStream m138910b(Fragment fragment, String url) throws Exception {
        File file = new File(m138912d(fragment.getContext().getApplicationContext()), m138911c(url));
        if (file.exists()) {
            return m138915g(file);
        }
        File file2 = ComponentCallbacks2C5403c.m17356G(fragment).mo17594v().load(url).m17520C1().get();
        if (file2 != null && file2.exists() && file2.isFile()) {
            C33959e.m137120a(file2, file);
        }
        return m138915g(file);
    }

    /* renamed from: i */
    public static boolean m138917i(String url) {
        if (m138913e(url) != null) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public static WebResourceResponse m138918j(Fragment fragment, WebView view, WebResourceRequest request) {
        C6335d.m22919d().mo22952m("image url: " + request.getUrl());
        String string = request.getUrl().toString();
        String lowerCase = string.toLowerCase();
        if ((lowerCase.startsWith("http://") || lowerCase.startsWith("https://")) && m138917i(string)) {
            try {
                return new WebResourceResponse("image/*", null, m138910b(fragment, string));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }
}
