package internal.com.getkeepsafe.relinker;

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: internal.com.getkeepsafe.relinker.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33999c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: internal.com.getkeepsafe.relinker.c$a */
    public interface a {
        /* renamed from: a */
        void mo137282a(Context context, String[] strArr, String str, File file, C34000d c34000d);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: internal.com.getkeepsafe.relinker.c$b */
    public interface b {
        /* renamed from: a */
        String mo137295a(String str);

        /* renamed from: b */
        String[] mo137296b();

        /* renamed from: c */
        void mo137297c(String str);

        /* renamed from: d */
        String mo137298d(String str);

        void loadLibrary(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: internal.com.getkeepsafe.relinker.c$c */
    public interface c {
        /* renamed from: a */
        void m137299a();

        /* renamed from: b */
        void m137300b(Throwable th2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: internal.com.getkeepsafe.relinker.c$d */
    public interface d {
        void log(String str);
    }

    /* renamed from: b */
    public static void m137289b(Context context, String str) {
        m137292e(context, str, null, null);
    }

    /* renamed from: c */
    public static void m137290c(Context context, String str, c cVar) {
        m137292e(context, str, null, cVar);
    }

    /* renamed from: d */
    public static void m137291d(Context context, String str, String str2) {
        m137292e(context, str, str2, null);
    }

    /* renamed from: a */
    public static C34000d m137288a() {
        return new C34000d().m137303c();
    }

    /* renamed from: e */
    public static void m137292e(Context context, String str, String str2, c cVar) {
        new C34000d().m137309i(context, str, str2, cVar);
    }

    /* renamed from: f */
    public static C34000d m137293f(d dVar) {
        return new C34000d().m137311k(dVar);
    }

    /* renamed from: g */
    public static C34000d m137294g() {
        return new C34000d().m137314n();
    }
}
