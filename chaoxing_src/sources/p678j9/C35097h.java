package p678j9;

import okhttp3.FormBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j9.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35097h {

    /* renamed from: a */
    public final FormBody.Builder f132648a;

    public C35097h() {
        this(new FormBody.Builder());
    }

    public C35097h(FormBody.Builder builder) {
        this.f132648a = builder;
    }

    /* renamed from: a */
    public C35097h m139256a(String str, String str2) {
        if (str != null && !str.trim().isEmpty() && str2 != null) {
            this.f132648a.add(str.trim(), str2);
        }
        return this;
    }

    /* renamed from: b */
    public C35097h m139257b(String str, String str2) {
        if (str != null && !str.trim().isEmpty() && str2 != null) {
            this.f132648a.addEncoded(str.trim(), str2);
        }
        return this;
    }

    /* renamed from: c */
    public FormBody m139258c() {
        return this.f132648a.build();
    }
}
