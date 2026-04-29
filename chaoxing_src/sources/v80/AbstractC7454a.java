package v80;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC7454a {

    /* renamed from: a */
    public static final String f23156a = "org/scilab/forge/jlatexmath/";

    /* renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f23157b;

    /* renamed from: a */
    public static Context m24922a() {
        Context context = f23157b;
        if (context != null) {
            return context;
        }
        throw new NullPointerException("Please call `#init(Context)` method to initialize jLatexMath");
    }

    /* renamed from: b */
    public static InputStream m24923b(String str) {
        try {
            return m24922a().getAssets().open(f23156a + str);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* renamed from: c */
    public static void m24924c(Context context) {
        f23157b = context.getApplicationContext();
    }

    @NonNull
    /* renamed from: d */
    public static Typeface m24925d(@NonNull String str) {
        return Typeface.createFromAsset(m24922a().getAssets(), f23156a + str);
    }
}
