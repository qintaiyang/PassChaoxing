package f40;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32963b extends AbstractC32962a {

    /* renamed from: c */
    public static final String f127057c = "https://android.asset/";

    /* renamed from: d */
    public static final String f127058d = "file:///android_asset/";

    /* renamed from: a */
    public final C32964c f127059a;

    /* renamed from: b */
    public final AbstractC32962a f127060b;

    public C32963b() {
        this(null);
    }

    public C32963b(@Nullable AbstractC32962a abstractC32962a) {
        this.f127059a = new C32964c(f127057c);
        this.f127060b = abstractC32962a;
    }

    @NonNull
    /* renamed from: c */
    public static C32963b m134003c(@Nullable AbstractC32962a abstractC32962a) {
        return new C32963b(abstractC32962a);
    }

    @Override // f40.AbstractC32962a
    @NonNull
    /* renamed from: b */
    public String mo134002b(@NonNull String str) {
        if (TextUtils.isEmpty(Uri.parse(str).getScheme())) {
            return this.f127059a.mo134002b(str).replace(f127057c, "file:///android_asset/");
        }
        AbstractC32962a abstractC32962a = this.f127060b;
        if (abstractC32962a != null) {
            return abstractC32962a.mo134002b(str);
        }
        return str;
    }
}
