package pl.droidsonroids.gif;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import java.io.IOException;
import pl.droidsonroids.relinker.C6660d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6652n {

    /* renamed from: a */
    public static final String f20080a = "pl_droidsonroids_gif";

    /* renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f20081b;

    /* renamed from: a */
    public static Context m21963a() {
        if (f20081b == null) {
            try {
                f20081b = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", null).invoke(null, null);
            } catch (Exception e10) {
                throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e10);
            }
        }
        return f20081b;
    }

    /* renamed from: c */
    public static void m21965c() throws IOException {
        try {
            System.loadLibrary(f20080a);
        } catch (UnsatisfiedLinkError unused) {
            C6660d.m21975b(m21963a(), f20080a);
        }
    }

    /* renamed from: b */
    public static void m21964b(@NonNull Context context) {
        f20081b = context.getApplicationContext();
    }
}
