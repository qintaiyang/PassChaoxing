package k40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.regex.Pattern;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k40.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C35257h implements C35258i.c {

    /* renamed from: a */
    public final Pattern f133159a;

    /* renamed from: b */
    public final boolean f133160b;

    /* renamed from: c */
    public final boolean f133161c;

    /* renamed from: d */
    public final String f133162d;

    /* renamed from: e */
    public final C35258i.a f133163e;

    @Override // k40.C35258i.c
    @Nullable
    /* renamed from: a */
    public String mo140301a() {
        return this.f133162d;
    }

    @Override // k40.C35258i.c
    /* renamed from: c */
    public boolean mo140302c() {
        return this.f133161c;
    }

    @Override // k40.C35258i.c
    @Nullable
    /* renamed from: d */
    public C35258i.a mo140303d() {
        return this.f133163e;
    }

    @Override // k40.C35258i.c
    @NonNull
    /* renamed from: e */
    public Pattern mo140304e() {
        return this.f133159a;
    }

    @Override // k40.C35258i.c
    /* renamed from: f */
    public boolean mo140305f() {
        return this.f133160b;
    }

    public C35257h(@NonNull Pattern pattern, boolean z11, boolean z12, @Nullable String str, @Nullable C35258i.a aVar) {
        this.f133159a = pattern;
        this.f133160b = z11;
        this.f133161c = z12;
        this.f133162d = str;
        this.f133163e = aVar;
    }

    public String toString() {
        return AbstractC35261l.m140330b(this);
    }
}
