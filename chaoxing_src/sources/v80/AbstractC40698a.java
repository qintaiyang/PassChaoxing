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
public abstract class AbstractC40698a {

    /* renamed from: a */
    public static final String f148303a = "org/scilab/forge/jlatexmath/";

    /* renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f148304b;

    /* renamed from: a */
    public static Context m165538a() {
        Context context = f148304b;
        if (context != null) {
            return context;
        }
        throw new NullPointerException("Please call `#init(Context)` method to initialize jLatexMath");
    }

    /* renamed from: b */
    public static InputStream m165539b(String str) {
        try {
            return m165538a().getAssets().open(f148303a + str);
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: c */
    public static void m165540c(Context context) {
        f148304b = context.getApplicationContext();
    }

    @NonNull
    /* renamed from: d */
    public static Typeface m165541d(@NonNull String str) {
        return Typeface.createFromAsset(m165538a().getAssets(), f148303a + str);
    }
}
