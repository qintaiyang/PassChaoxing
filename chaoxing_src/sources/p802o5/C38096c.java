package p802o5;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38096c {

    /* renamed from: a */
    public String f140684a;

    /* renamed from: b */
    public String f140685b;

    /* renamed from: c */
    public String f140686c;

    /* renamed from: a */
    public String m156837a() {
        return this.f140685b;
    }

    /* renamed from: b */
    public String m156838b() {
        return this.f140686c;
    }

    /* renamed from: c */
    public String m156839c() {
        return this.f140684a;
    }

    /* renamed from: d */
    public void m156840d(String dir) {
        this.f140685b = dir;
    }

    /* renamed from: e */
    public void m156841e(String name) {
        this.f140686c = name;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C38096c) {
            return TextUtils.equals(((C38096c) obj).f140684a, this.f140684a);
        }
        return false;
    }

    /* renamed from: f */
    public void m156842f(String url) {
        this.f140684a = url;
    }

    public C38096c(String url) {
        this.f140684a = url;
    }
}
