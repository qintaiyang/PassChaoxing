package k40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k40.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C35259j implements C35258i.d {

    /* renamed from: a */
    public final String f133165a;

    /* renamed from: b */
    public final List<? extends C35258i.b> f133166b;

    /* renamed from: c */
    public final String f133167c;

    /* renamed from: d */
    public final String f133168d;

    /* renamed from: e */
    public final boolean f133169e;

    /* renamed from: f */
    public final boolean f133170f;

    @Override // k40.C35258i.b
    /* renamed from: e */
    public final boolean mo140321e() {
        return true;
    }

    @Override // k40.C35258i.d
    @Nullable
    /* renamed from: a */
    public String mo140322a() {
        return this.f133167c;
    }

    @Override // k40.C35258i.d
    @NonNull
    /* renamed from: b */
    public List<? extends C35258i.b> mo140323b() {
        return this.f133166b;
    }

    @Override // k40.C35258i.d
    /* renamed from: c */
    public boolean mo140324c() {
        return this.f133169e;
    }

    @Override // k40.C35258i.b
    /* renamed from: d */
    public int mo140320d() {
        return this.f133168d.length();
    }

    @Override // k40.C35258i.d
    /* renamed from: g */
    public boolean mo140325g() {
        return this.f133170f;
    }

    @Override // k40.C35258i.d
    @NonNull
    /* renamed from: h */
    public String mo140326h() {
        return this.f133168d;
    }

    public String toString() {
        return "SyntaxImpl{type='" + this.f133165a + "', children=" + this.f133166b + ", alias='" + this.f133167c + "', matchedString='" + this.f133168d + "', greedy=" + this.f133169e + ", tokenized=" + this.f133170f + '}';
    }

    @Override // k40.C35258i.d
    @NonNull
    public String type() {
        return this.f133165a;
    }

    public C35259j(@NonNull String str, @NonNull List<? extends C35258i.b> list, @Nullable String str2, @NonNull String str3, boolean z11, boolean z12) {
        this.f133165a = str;
        this.f133166b = list;
        this.f133167c = str2;
        this.f133168d = str3;
        this.f133169e = z11;
        this.f133170f = z12;
    }
}
