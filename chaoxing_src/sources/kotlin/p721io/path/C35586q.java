package kotlin.p721io.path;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.path.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35586q {

    /* renamed from: a */
    public final int f133595a;

    /* renamed from: b */
    public int f133596b;

    /* renamed from: c */
    @NotNull
    public final List<Exception> f133597c;

    /* renamed from: d */
    @Nullable
    public Path f133598d;

    public C35586q() {
        this(0, 1, null);
    }

    public C35586q(int i11) {
        this.f133595a = i11;
        this.f133597c = new ArrayList();
    }

    /* renamed from: a */
    public final void m144101a(@NotNull Exception exception) {
        C35645f0.m144276p(exception, "exception");
        this.f133596b++;
        if (this.f133597c.size() < this.f133595a) {
            if (this.f133598d != null) {
                C35582p.m144097a();
                Throwable thInitCause = C35578o.m144093a(String.valueOf(this.f133598d)).initCause(exception);
                C35645f0.m144274n(thInitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exception = C35574n.m144089a(thInitCause);
            }
            this.f133597c.add(exception);
        }
    }

    /* renamed from: b */
    public final void m144102b(@NotNull Path name) {
        C35645f0.m144276p(name, "name");
        Path path = this.f133598d;
        this.f133598d = path != null ? path.resolve(name) : null;
    }

    /* renamed from: c */
    public final void m144103c(@NotNull Path name) {
        C35645f0.m144276p(name, "name");
        Path path = this.f133598d;
        if (!C35645f0.m144267g(name, path != null ? path.getFileName() : null)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Path path2 = this.f133598d;
        this.f133598d = path2 != null ? path2.getParent() : null;
    }

    @NotNull
    /* renamed from: d */
    public final List<Exception> m144104d() {
        return this.f133597c;
    }

    @Nullable
    /* renamed from: e */
    public final Path m144105e() {
        return this.f133598d;
    }

    /* renamed from: f */
    public final int m144106f() {
        return this.f133596b;
    }

    /* renamed from: g */
    public final void m144107g(@Nullable Path path) {
        this.f133598d = path;
    }

    public /* synthetic */ C35586q(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 64 : i11);
    }
}
