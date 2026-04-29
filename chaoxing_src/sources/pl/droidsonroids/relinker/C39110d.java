package pl.droidsonroids.relinker;

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.relinker.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39110d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.d$a */
    public interface a {
        /* renamed from: a */
        void mo159232a(Context context, String[] strArr, String str, File file, C39111e c39111e);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.d$b */
    public interface b {
        /* renamed from: a */
        String mo159245a(String str);

        /* renamed from: b */
        String[] mo159246b();

        /* renamed from: c */
        void mo159247c(String str);

        /* renamed from: d */
        String mo159248d(String str);

        void loadLibrary(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.d$c */
    public interface c {
        /* renamed from: a */
        void m159249a();

        /* renamed from: b */
        void m159250b(Throwable th2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.d$d */
    public interface d {
        void log(String str);
    }

    /* renamed from: b */
    public static void m159239b(Context context, String str) {
        m159241d(context, str, null, null);
    }

    /* renamed from: c */
    public static void m159240c(Context context, String str, String str2) {
        m159241d(context, str, str2, null);
    }

    /* renamed from: e */
    public static void m159242e(Context context, String str, c cVar) {
        m159241d(context, str, null, cVar);
    }

    /* renamed from: a */
    public static C39111e m159238a() {
        return new C39111e().m159253c();
    }

    /* renamed from: d */
    public static void m159241d(Context context, String str, String str2, c cVar) {
        new C39111e().m159258h(context, str, str2, cVar);
    }

    /* renamed from: f */
    public static C39111e m159243f(d dVar) {
        return new C39111e().m159261k(dVar);
    }

    /* renamed from: g */
    public static C39111e m159244g() {
        return new C39111e().m159264n();
    }
}
