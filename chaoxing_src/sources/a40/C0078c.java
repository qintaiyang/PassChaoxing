package a40;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0078c {

    /* renamed from: a */
    public String f247a;

    /* renamed from: b */
    public String f248b;

    @NonNull
    /* renamed from: a */
    public String m279a() {
        return this.f247a;
    }

    @NonNull
    /* renamed from: b */
    public C0078c m280b() {
        C0078c c0078c = new C0078c();
        c0078c.m281c(this.f247a, this.f248b);
        return c0078c;
    }

    /* renamed from: c */
    public void m281c(@NonNull String str, @NonNull String str2) {
        this.f247a = str;
        this.f248b = str2;
    }

    @NonNull
    /* renamed from: d */
    public String m282d() {
        return this.f248b;
    }

    public String toString() {
        return "CssProperty{key='" + this.f247a + "', value='" + this.f248b + "'}";
    }
}
