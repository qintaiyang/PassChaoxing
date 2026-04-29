package kotlin.p721io.path;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.path.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35614x {

    /* renamed from: a */
    @NotNull
    public static final C35614x f133616a = new C35614x();

    /* renamed from: b */
    @NotNull
    public static final LinkOption[] f133617b = {LinkOption.NOFOLLOW_LINKS};

    /* renamed from: c */
    @NotNull
    public static final LinkOption[] f133618c = new LinkOption[0];

    /* renamed from: d */
    @NotNull
    public static final Set<FileVisitOption> f133619d = C35424v1.m143436k();

    /* renamed from: e */
    @NotNull
    public static final Set<FileVisitOption> f133620e = C35421u1.m143431f(FileVisitOption.FOLLOW_LINKS);

    @NotNull
    /* renamed from: a */
    public final LinkOption[] m144171a(boolean z11) {
        return z11 ? f133618c : f133617b;
    }

    @NotNull
    /* renamed from: b */
    public final Set<FileVisitOption> m144172b(boolean z11) {
        return z11 ? f133620e : f133619d;
    }
}
