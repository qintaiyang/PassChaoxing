package com.chaoxing.android.log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6346o implements InterfaceC6347p, InterfaceC6351t {

    /* renamed from: a */
    public boolean f19543a;

    /* renamed from: b */
    public String f19544b;

    /* renamed from: c */
    public boolean f19545c;

    /* renamed from: d */
    public int f19546d = -1;

    /* renamed from: e */
    public boolean f19547e;

    /* renamed from: f */
    public InterfaceC6347p f19548f;

    /* renamed from: D */
    public abstract void mo22935D(@Nullable String str);

    /* renamed from: H */
    public abstract void mo22936H(@Nullable String str, @Nullable Throwable th2);

    /* renamed from: L */
    public AbstractC6346o m22986L() {
        this.f19545c = true;
        return this;
    }

    /* renamed from: P */
    public abstract void mo22937P(@Nullable String str);

    /* renamed from: T */
    public abstract void mo22938T(@Nullable String str, @Nullable Throwable th2);

    /* renamed from: X */
    public abstract void mo22939X(@Nullable String str);

    /* renamed from: e0 */
    public abstract void mo22943e0(@Nullable Throwable th2);

    /* renamed from: m */
    public abstract void mo22952m(@Nullable String str);

    /* renamed from: q */
    public abstract void mo22953q(@Nullable String str, @Nullable Throwable th2);

    /* renamed from: u */
    public AbstractC6346o m23008u() {
        this.f19547e = true;
        return this;
    }

    /* renamed from: v */
    public abstract void mo22954v(@Nullable String str);

    /* renamed from: z */
    public abstract void mo22955z(@Nullable String str, @Nullable Throwable th2);

    /* renamed from: A */
    public <T> void m22977A(@Nullable String str, @Nullable Collection<T> collection) {
        this.f19546d = 8;
        mo22942e(str, (String) collection, (InterfaceC6349r<String>) new C6334c());
    }

    /* renamed from: B */
    public <K, V> void m22978B(@Nullable String str, @Nullable Map<K, V> map) {
        this.f19546d = 8;
        mo22942e(str, (String) map, (InterfaceC6349r<String>) new C6348q());
    }

    /* renamed from: C */
    public <T> void m22979C(@Nullable String str, @Nullable T[] tArr) {
        this.f19546d = 8;
        mo22942e(str, (String) tArr, (InterfaceC6349r<String>) new C6333b());
    }

    /* renamed from: E */
    public <T> void m22980E(@NonNull String str, @Nullable String str2, @Nullable Collection<T> collection) {
        this.f19546d = 8;
        mo22940c(str, str2, collection, new C6334c());
    }

    /* renamed from: F */
    public <K, V> void m22981F(@NonNull String str, @Nullable String str2, @Nullable Map<K, V> map) {
        this.f19546d = 8;
        mo22940c(str, str2, map, new C6348q());
    }

    /* renamed from: G */
    public <T> void m22982G(@NonNull String str, @Nullable String str2, @Nullable T[] tArr) {
        this.f19546d = 8;
        mo22940c(str, str2, tArr, new C6333b());
    }

    /* renamed from: I */
    public <T> void m22983I(@Nullable String str, @Nullable Collection<T> collection) {
        this.f19546d = 8;
        mo22944f(str, collection, new C6334c());
    }

    /* renamed from: J */
    public <K, V> void m22984J(@Nullable String str, @Nullable Map<K, V> map) {
        this.f19546d = 8;
        mo22944f(str, map, new C6348q());
    }

    /* renamed from: K */
    public <T> void m22985K(@Nullable String str, @Nullable T[] tArr) {
        this.f19546d = 8;
        mo22944f(str, tArr, new C6333b());
    }

    /* renamed from: M */
    public AbstractC6346o m22987M(boolean z11) {
        this.f19543a = z11;
        return this;
    }

    /* renamed from: N */
    public AbstractC6346o m22988N(boolean z11) {
        this.f19545c = z11;
        return this;
    }

    /* renamed from: O */
    public AbstractC6346o m22989O(@Nullable InterfaceC6347p interfaceC6347p) {
        this.f19548f = interfaceC6347p;
        return this;
    }

    /* renamed from: Q */
    public <T> void m22990Q(@NonNull String str, @Nullable String str2, @Nullable Collection<T> collection) {
        this.f19546d = 8;
        mo22946g(str, str2, collection, new C6334c());
    }

    /* renamed from: R */
    public <K, V> void m22991R(@NonNull String str, @Nullable String str2, @Nullable Map<K, V> map) {
        this.f19546d = 8;
        mo22946g(str, str2, map, new C6348q());
    }

    /* renamed from: S */
    public <T> void m22992S(@NonNull String str, @Nullable String str2, @Nullable T[] tArr) {
        this.f19546d = 8;
        mo22946g(str, str2, tArr, new C6333b());
    }

    /* renamed from: U */
    public <T> void m22993U(@Nullable String str, @Nullable Collection<T> collection) {
        this.f19546d = 8;
        mo22948i(str, collection, new C6334c());
    }

    /* renamed from: V */
    public <K, V> void m22994V(@Nullable String str, @Nullable Map<K, V> map) {
        this.f19546d = 8;
        mo22948i(str, map, new C6348q());
    }

    /* renamed from: W */
    public <T> void m22995W(@Nullable String str, @Nullable T[] tArr) {
        this.f19546d = 8;
        mo22948i(str, tArr, new C6333b());
    }

    /* renamed from: Y */
    public <T> void m22996Y(@NonNull String str, @Nullable String str2, @Nullable Collection<T> collection) {
        this.f19546d = 8;
        mo22947h(str, str2, collection, new C6334c());
    }

    /* renamed from: Z */
    public <K, V> void m22997Z(@NonNull String str, @Nullable String str2, @Nullable Map<K, V> map) {
        this.f19546d = 8;
        mo22947h(str, str2, map, new C6348q());
    }

    /* renamed from: a0 */
    public <T> void m22998a0(@NonNull String str, @Nullable String str2, @Nullable T[] tArr) {
        this.f19546d = 8;
        mo22947h(str, str2, tArr, new C6333b());
    }

    /* renamed from: b0 */
    public <T> void m22999b0(@Nullable String str, @Nullable Collection<T> collection) {
        this.f19546d = 8;
        mo22949j(str, collection, new C6334c());
    }

    /* renamed from: c0 */
    public <K, V> void m23000c0(@Nullable String str, @Nullable Map<K, V> map) {
        this.f19546d = 8;
        mo22949j(str, map, new C6348q());
    }

    /* renamed from: d0 */
    public <T> void m23001d0(@Nullable String str, @Nullable T[] tArr) {
        this.f19546d = 8;
        mo22949j(str, tArr, new C6333b());
    }

    /* renamed from: n */
    public <T> void m23002n(@NonNull String str, @Nullable String str2, @Nullable Collection<T> collection) {
        this.f19546d = 8;
        mo22950k(str, str2, collection, new C6334c());
    }

    /* renamed from: o */
    public <K, V> void m23003o(@NonNull String str, @Nullable String str2, @Nullable Map<K, V> map) {
        this.f19546d = 8;
        mo22950k(str, str2, map, new C6348q());
    }

    /* renamed from: p */
    public <T> void m23004p(@NonNull String str, @Nullable String str2, @Nullable T[] tArr) {
        this.f19546d = 8;
        mo22950k(str, str2, tArr, new C6333b());
    }

    /* renamed from: r */
    public <T> void m23005r(@Nullable String str, @Nullable Collection<T> collection) {
        this.f19546d = 8;
        mo22941d(str, (String) collection, (InterfaceC6349r<String>) new C6334c());
    }

    /* renamed from: s */
    public <K, V> void m23006s(@Nullable String str, @Nullable Map<K, V> map) {
        this.f19546d = 8;
        mo22941d(str, (String) map, (InterfaceC6349r<String>) new C6348q());
    }

    /* renamed from: t */
    public <T> void m23007t(@Nullable String str, @Nullable T[] tArr) {
        this.f19546d = 8;
        mo22941d(str, (String) tArr, (InterfaceC6349r<String>) new C6333b());
    }

    /* renamed from: w */
    public <T> void m23009w(@NonNull String str, @Nullable String str2, @Nullable Collection<T> collection) {
        this.f19546d = 8;
        mo22951l(str, str2, collection, new C6334c());
    }

    /* renamed from: x */
    public <K, V> void m23010x(@NonNull String str, @Nullable String str2, @Nullable Map<K, V> map) {
        this.f19546d = 8;
        mo22951l(str, str2, map, new C6348q());
    }

    /* renamed from: y */
    public <T> void m23011y(@NonNull String str, @Nullable String str2, @Nullable T[] tArr) {
        this.f19546d = 8;
        mo22951l(str, str2, tArr, new C6333b());
    }

    public AbstractC6346o(@NonNull String str) {
        this.f19544b = str;
    }
}
