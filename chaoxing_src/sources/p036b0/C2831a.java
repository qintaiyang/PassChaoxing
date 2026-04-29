package p036b0;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3661c;
import java.util.HashMap;
import java.util.Map;
import p054c0.C3047h;
import p641i0.C33735f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2831a {

    /* renamed from: d */
    public final AssetManager f2791d;

    /* renamed from: e */
    @Nullable
    public C3661c f2792e;

    /* renamed from: a */
    public final C3047h<String> f2788a = new C3047h<>();

    /* renamed from: b */
    public final Map<C3047h<String>, Typeface> f2789b = new HashMap();

    /* renamed from: c */
    public final Map<String, Typeface> f2790c = new HashMap();

    /* renamed from: f */
    public String f2793f = ".ttf";

    /* renamed from: a */
    public final Typeface m3051a(String str) {
        String strM9358b;
        Typeface typeface = this.f2790c.get(str);
        if (typeface != null) {
            return typeface;
        }
        C3661c c3661c = this.f2792e;
        Typeface typefaceM9357a = c3661c != null ? c3661c.m9357a(str) : null;
        C3661c c3661c2 = this.f2792e;
        if (c3661c2 != null && typefaceM9357a == null && (strM9358b = c3661c2.m9358b(str)) != null) {
            typefaceM9357a = Typeface.createFromAsset(this.f2791d, strM9358b);
        }
        if (typefaceM9357a == null) {
            typefaceM9357a = Typeface.createFromAsset(this.f2791d, "fonts/" + str + this.f2793f);
        }
        this.f2790c.put(str, typefaceM9357a);
        return typefaceM9357a;
    }

    /* renamed from: b */
    public Typeface m3052b(String str, String str2) {
        this.f2788a.m4864b(str, str2);
        Typeface typeface = this.f2789b.get(this.f2788a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM3055e = m3055e(m3051a(str), str2);
        this.f2789b.put(this.f2788a, typefaceM3055e);
        return typefaceM3055e;
    }

    /* renamed from: c */
    public void m3053c(String str) {
        this.f2793f = str;
    }

    /* renamed from: d */
    public void m3054d(@Nullable C3661c c3661c) {
        this.f2792e = c3661c;
    }

    /* renamed from: e */
    public final Typeface m3055e(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i11 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i11 ? typeface : Typeface.create(typeface, i11);
    }

    public C2831a(Drawable.Callback callback, @Nullable C3661c c3661c) {
        this.f2792e = c3661c;
        if (!(callback instanceof View)) {
            C33735f.m136628e("LottieDrawable must be inside of a view for images to work.");
            this.f2791d = null;
        } else {
            this.f2791d = ((View) callback).getContext().getAssets();
        }
    }
}
