package pl.droidsonroids.relinker;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.relinker.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6660d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.d$a */
    public interface a {
        /* renamed from: a */
        void mo21968a(Context context, String[] strArr, String str, File file, C6661e c6661e);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.d$b */
    public interface b {
        /* renamed from: a */
        String mo21981a(String str);

        /* renamed from: b */
        String[] mo21982b();

        /* renamed from: c */
        void mo21983c(String str);

        /* renamed from: d */
        String mo21984d(String str);

        void loadLibrary(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.d$c */
    public interface c {
        /* renamed from: a */
        void m21985a();

        /* renamed from: b */
        void m21986b(Throwable th);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.d$d */
    public interface d {
        void log(String str);
    }

    /* renamed from: b */
    public static void m21975b(Context context, String str) throws IOException {
        m21977d(context, str, null, null);
    }

    /* renamed from: c */
    public static void m21976c(Context context, String str, String str2) throws IOException {
        m21977d(context, str, str2, null);
    }

    /* renamed from: e */
    public static void m21978e(Context context, String str, c cVar) throws IOException {
        m21977d(context, str, null, cVar);
    }

    /* renamed from: a */
    public static C6661e m21974a() {
        return new C6661e().m21989c();
    }

    /* renamed from: d */
    public static void m21977d(Context context, String str, String str2, c cVar) throws IOException {
        new C6661e().m21994h(context, str, str2, cVar);
    }

    /* renamed from: f */
    public static C6661e m21979f(d dVar) {
        return new C6661e().m21997k(dVar);
    }

    /* renamed from: g */
    public static C6661e m21980g() {
        return new C6661e().m22000n();
    }
}
