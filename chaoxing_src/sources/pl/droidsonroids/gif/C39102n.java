package pl.droidsonroids.gif;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import pl.droidsonroids.relinker.C39110d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39102n {

    /* renamed from: a */
    public static final String f142208a = "pl_droidsonroids_gif";

    /* renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f142209b;

    /* renamed from: a */
    public static Context m159227a() {
        if (f142209b == null) {
            try {
                f142209b = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", null).invoke(null, null);
            } catch (Exception e11) {
                throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e11);
            }
        }
        return f142209b;
    }

    /* renamed from: c */
    public static void m159229c() {
        try {
            System.loadLibrary(f142208a);
        } catch (UnsatisfiedLinkError unused) {
            C39110d.m159239b(m159227a(), f142208a);
        }
    }

    /* renamed from: b */
    public static void m159228b(@NonNull Context context) {
        f142209b = context.getApplicationContext();
    }
}
