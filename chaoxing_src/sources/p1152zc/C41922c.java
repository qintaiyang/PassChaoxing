package p1152zc;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zc.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41922c {

    /* renamed from: a */
    public final Map<String, Drawable> f152224a = new ConcurrentHashMap();

    /* renamed from: a */
    public void m169611a() {
        this.f152224a.clear();
    }

    /* renamed from: b */
    public Drawable m169612b(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Drawable drawableM169614b = this.f152224a.get(str);
        if (drawableM169614b == null) {
            drawableM169614b = C41923d.m169614b(str);
        }
        if (drawableM169614b != null) {
            this.f152224a.put(str, drawableM169614b);
        }
        return drawableM169614b;
    }
}
