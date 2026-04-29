package kotlin.p721io;

import java.io.File;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35500g {

    /* renamed from: a */
    @NotNull
    public final File f133547a;

    /* renamed from: b */
    @NotNull
    public final List<File> f133548b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C35500g)) {
            return false;
        }
        C35500g c35500g = (C35500g) obj;
        return C35645f0.m144267g(this.f133547a, c35500g.f133547a) && C35645f0.m144267g(this.f133548b, c35500g.f133548b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C35500g(@NotNull File root, @NotNull List<? extends File> segments) {
        C35645f0.m144276p(root, "root");
        C35645f0.m144276p(segments, "segments");
        this.f133547a = root;
        this.f133548b = segments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ C35500g m143792d(C35500g c35500g, File file, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            file = c35500g.f133547a;
        }
        if ((i11 & 2) != 0) {
            list = c35500g.f133548b;
        }
        return c35500g.m143795c(file, list);
    }

    @NotNull
    /* renamed from: a */
    public final File m143793a() {
        return this.f133547a;
    }

    @NotNull
    /* renamed from: b */
    public final List<File> m143794b() {
        return this.f133548b;
    }

    @NotNull
    /* renamed from: c */
    public final C35500g m143795c(@NotNull File root, @NotNull List<? extends File> segments) {
        C35645f0.m144276p(root, "root");
        C35645f0.m144276p(segments, "segments");
        return new C35500g(root, segments);
    }

    @NotNull
    /* renamed from: e */
    public final File m143796e() {
        return this.f133547a;
    }

    @NotNull
    /* renamed from: f */
    public final String m143797f() {
        String path = this.f133547a.getPath();
        C35645f0.m144275o(path, "getPath(...)");
        return path;
    }

    @NotNull
    /* renamed from: g */
    public final List<File> m143798g() {
        return this.f133548b;
    }

    /* renamed from: h */
    public final int m143799h() {
        return this.f133548b.size();
    }

    public int hashCode() {
        return (this.f133547a.hashCode() * 31) + this.f133548b.hashCode();
    }

    /* renamed from: i */
    public final boolean m143800i() {
        String path = this.f133547a.getPath();
        C35645f0.m144275o(path, "getPath(...)");
        return path.length() > 0;
    }

    @NotNull
    /* renamed from: j */
    public final File m143801j(int i11, int i12) {
        if (i11 < 0 || i11 > i12 || i12 > m143799h()) {
            throw new IllegalArgumentException();
        }
        List<File> listSubList = this.f133548b.subList(i11, i12);
        String separator = File.separator;
        C35645f0.m144275o(separator, "separator");
        return new File(C35411r0.m143370r3(listSubList, separator, null, null, 0, null, null, 62, null));
    }

    @NotNull
    public String toString() {
        return "FilePathComponents(root=" + this.f133547a + ", segments=" + this.f133548b + ')';
    }
}
