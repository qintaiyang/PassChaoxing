package p297o5;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6335c {

    /* renamed from: a */
    public String f19550a;

    /* renamed from: b */
    public String f19551b;

    /* renamed from: c */
    public String f19552c;

    /* renamed from: a */
    public String m21130a() {
        return this.f19551b;
    }

    /* renamed from: b */
    public String m21131b() {
        return this.f19552c;
    }

    /* renamed from: c */
    public String m21132c() {
        return this.f19550a;
    }

    /* renamed from: d */
    public void m21133d(String dir) {
        this.f19551b = dir;
    }

    /* renamed from: e */
    public void m21134e(String name) {
        this.f19552c = name;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6335c) {
            return TextUtils.equals(((C6335c) obj).f19550a, this.f19550a);
        }
        return false;
    }

    /* renamed from: f */
    public void m21135f(String url) {
        this.f19550a = url;
    }

    public C6335c(String url) {
        this.f19550a = url;
    }
}
