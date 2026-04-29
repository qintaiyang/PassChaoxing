package f40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.MalformedURLException;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f40.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32964c extends AbstractC32962a {

    /* renamed from: a */
    public final URL f127061a;

    public C32964c(@NonNull String str) {
        this.f127061a = m134006e(str);
    }

    @NonNull
    /* renamed from: c */
    public static C32964c m134004c(@NonNull String str) {
        return new C32964c(str);
    }

    /* renamed from: d */
    public static C32964c m134005d(@NonNull URL url) {
        return new C32964c(url);
    }

    @Nullable
    /* renamed from: e */
    public static URL m134006e(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // f40.AbstractC32962a
    @NonNull
    /* renamed from: b */
    public String mo134002b(@NonNull String str) {
        if (this.f127061a != null) {
            try {
                return new URL(this.f127061a, str).toString();
            } catch (MalformedURLException e11) {
                e11.printStackTrace();
            }
        }
        return str;
    }

    public C32964c(@NonNull URL url) {
        this.f127061a = url;
    }
}
