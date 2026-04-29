package kotlin.p721io.path;

import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.collections.C35340a0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.AbstractC36629o;
import kotlin.sequences.C36633q;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PathTreeWalk implements InterfaceC36625m<Path> {

    /* renamed from: a */
    @NotNull
    public final Path f133582a;

    /* renamed from: b */
    @NotNull
    public final PathWalkOption[] f133583b;

    public PathTreeWalk(@NotNull Path start, @NotNull PathWalkOption[] options) {
        C35645f0.m144276p(start, "start");
        C35645f0.m144276p(options, "options");
        this.f133582a = start;
        this.f133583b = options;
    }

    /* renamed from: g */
    public final Iterator<Path> m143902g() {
        return C36633q.m149598a(new PathTreeWalk$bfsIterator$1(this, null));
    }

    /* renamed from: h */
    public final Iterator<Path> m143903h() {
        return C36633q.m149598a(new PathTreeWalk$dfsIterator$1(this, null));
    }

    /* renamed from: i */
    public final boolean m143904i() {
        return C35340a0.m140778B8(this.f133583b, PathWalkOption.FOLLOW_LINKS);
    }

    /* renamed from: j */
    public final boolean m143905j() {
        return C35340a0.m140778B8(this.f133583b, PathWalkOption.INCLUDE_DIRECTORIES);
    }

    /* renamed from: k */
    public final LinkOption[] m143906k() {
        return C35614x.f133616a.m144171a(m143904i());
    }

    /* renamed from: l */
    public final boolean m143907l() {
        return C35340a0.m140778B8(this.f133583b, PathWalkOption.BREADTH_FIRST);
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<Path> iterator() {
        if (m143907l()) {
            return m143902g();
        }
        return m143903h();
    }

    /* renamed from: m */
    public final Object m143908m(AbstractC36629o<? super Path> abstractC36629o, C35618y c35618y, C35558j c35558j, InterfaceC39210l<? super List<C35618y>, C35487h2> interfaceC39210l, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws IllegalFileNameException, FileSystemLoopException {
        Path pathM144178d = c35618y.m144178d();
        if (c35618y.m144177c() != null) {
            PathsKt__PathRecursiveFunctionsKt.m143916O(pathM144178d);
        }
        LinkOption[] linkOptionArrM143906k = m143906k();
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrM143906k, linkOptionArrM143906k.length);
        if (Files.isDirectory(pathM144178d, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            if (!C35559j0.m144074c(c35618y)) {
                if (m143905j()) {
                    C35639c0.m144234e(0);
                    abstractC36629o.mo149569a(pathM144178d, interfaceC35446e);
                    C35639c0.m144234e(1);
                }
                LinkOption[] linkOptionArrM143906k2 = m143906k();
                LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArrM143906k2, linkOptionArrM143906k2.length);
                if (Files.isDirectory(pathM144178d, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length))) {
                    interfaceC39210l.invoke(c35558j.m144070c(c35618y));
                }
            } else {
                C35549h0.m143978a();
                throw C35544g0.m143973a(pathM144178d.toString());
            }
        } else if (Files.exists(pathM144178d, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            C35639c0.m144234e(0);
            abstractC36629o.mo149569a(pathM144178d, interfaceC35446e);
            C35639c0.m144234e(1);
            return C35487h2.f133515a;
        }
        return C35487h2.f133515a;
    }
}
