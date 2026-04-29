package kotlin.p721io.path;

import java.nio.file.Path;
import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.path.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35618y {

    /* renamed from: a */
    @NotNull
    public final Path f133627a;

    /* renamed from: b */
    @Nullable
    public final Object f133628b;

    /* renamed from: c */
    @Nullable
    public final C35618y f133629c;

    /* renamed from: d */
    @Nullable
    public Iterator<C35618y> f133630d;

    public C35618y(@NotNull Path path, @Nullable Object obj, @Nullable C35618y c35618y) {
        C35645f0.m144276p(path, "path");
        this.f133627a = path;
        this.f133628b = obj;
        this.f133629c = c35618y;
    }

    @Nullable
    /* renamed from: a */
    public final Iterator<C35618y> m144175a() {
        return this.f133630d;
    }

    @Nullable
    /* renamed from: b */
    public final Object m144176b() {
        return this.f133628b;
    }

    @Nullable
    /* renamed from: c */
    public final C35618y m144177c() {
        return this.f133629c;
    }

    @NotNull
    /* renamed from: d */
    public final Path m144178d() {
        return this.f133627a;
    }

    /* renamed from: e */
    public final void m144179e(@Nullable Iterator<C35618y> it) {
        this.f133630d = it;
    }
}
