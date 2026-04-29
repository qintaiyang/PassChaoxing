package kotlin.p721io.path;

import h50.C33553k;
import h50.InterfaceC33546d;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35395m;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.AbstractC36629o;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,180:1\n44#2,19:181\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n101#1:181,19\n*E\n"})
@InterfaceC33546d(m135785c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", m135786f = "PathTreeWalk.kt", m135787i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, m135788l = {InterfaceC32369r.f125228o1, 197}, m135789m = "invokeSuspend", m135790n = {"$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "$this$yieldIfNeeded$iv", "path$iv", "$i$f$yieldIfNeeded", "$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "$this$yieldIfNeeded$iv", "path$iv", "$i$f$yieldIfNeeded"}, m135791s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PathTreeWalk$bfsIterator$1 extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super Path>, InterfaceC35446e<? super C35487h2>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ PathTreeWalk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathTreeWalk$bfsIterator$1(PathTreeWalk pathTreeWalk, InterfaceC35446e<? super PathTreeWalk$bfsIterator$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = pathTreeWalk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        PathTreeWalk$bfsIterator$1 pathTreeWalk$bfsIterator$1 = new PathTreeWalk$bfsIterator$1(this.this$0, interfaceC35446e);
        pathTreeWalk$bfsIterator$1.L$0 = obj;
        return pathTreeWalk$bfsIterator$1;
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(AbstractC36629o<? super Path> abstractC36629o, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((PathTreeWalk$bfsIterator$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0109 -> B:11:0x008a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x010b -> B:11:0x008a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C35558j c35558j;
        C35395m c35395m;
        PathTreeWalk pathTreeWalk;
        Path pathM144178d;
        C35618y c35618y;
        LinkOption[] linkOptionArr;
        C35395m c35395m2;
        C35558j c35558j2;
        PathTreeWalk pathTreeWalk2;
        Path pathM143972a;
        AbstractC36629o abstractC36629o = (AbstractC36629o) this.L$0;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 == 0) {
            C35328a1.m140697n(obj);
            C35395m c35395m3 = new C35395m();
            c35558j = new C35558j(this.this$0.m143904i());
            c35395m3.addLast(new C35618y(this.this$0.f133582a, C35559j0.m144075d(this.this$0.f133582a, this.this$0.m143906k()), null));
            c35395m = c35395m3;
        } else if (i11 == 1) {
            pathM143972a = C35543g.m143972a(this.L$6);
            pathTreeWalk2 = (PathTreeWalk) this.L$4;
            c35618y = (C35618y) this.L$3;
            c35558j2 = (C35558j) this.L$2;
            c35395m2 = (C35395m) this.L$1;
            C35328a1.m140697n(obj);
            C35558j c35558j3 = c35558j2;
            pathM144178d = pathM143972a;
            c35558j = c35558j3;
            pathTreeWalk = pathTreeWalk2;
            c35395m = c35395m2;
            LinkOption[] linkOptionArrM143906k = pathTreeWalk.m143906k();
            linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrM143906k, linkOptionArrM143906k.length);
            if (Files.isDirectory(pathM144178d, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                c35395m.addAll(c35558j.m144070c(c35618y));
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35543g.m143972a(this.L$6);
            c35558j = (C35558j) this.L$2;
            c35395m = (C35395m) this.L$1;
            C35328a1.m140697n(obj);
        }
        while (!c35395m.isEmpty()) {
            c35618y = (C35618y) c35395m.removeFirst();
            pathTreeWalk = this.this$0;
            pathM144178d = c35618y.m144178d();
            if (c35618y.m144177c() != null) {
                PathsKt__PathRecursiveFunctionsKt.m143916O(pathM144178d);
            }
            LinkOption[] linkOptionArrM143906k2 = pathTreeWalk.m143906k();
            LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArrM143906k2, linkOptionArrM143906k2.length);
            if (Files.isDirectory(pathM144178d, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length))) {
                if (C35559j0.m144074c(c35618y)) {
                    C35549h0.m143978a();
                    throw C35544g0.m143973a(pathM144178d.toString());
                }
                if (pathTreeWalk.m143905j()) {
                    this.L$0 = abstractC36629o;
                    this.L$1 = c35395m;
                    this.L$2 = c35558j;
                    this.L$3 = c35618y;
                    this.L$4 = pathTreeWalk;
                    this.L$5 = C33553k.m135813a(abstractC36629o);
                    this.L$6 = pathM144178d;
                    this.I$0 = 0;
                    this.label = 1;
                    if (abstractC36629o.mo149569a(pathM144178d, this) != objM143544l) {
                        c35558j2 = c35558j;
                        pathM143972a = pathM144178d;
                        c35395m2 = c35395m;
                        pathTreeWalk2 = pathTreeWalk;
                        C35558j c35558j32 = c35558j2;
                        pathM144178d = pathM143972a;
                        c35558j = c35558j32;
                        pathTreeWalk = pathTreeWalk2;
                        c35395m = c35395m2;
                    }
                }
                LinkOption[] linkOptionArrM143906k3 = pathTreeWalk.m143906k();
                linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrM143906k3, linkOptionArrM143906k3.length);
                if (Files.isDirectory(pathM144178d, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                }
                while (!c35395m.isEmpty()) {
                }
            } else if (Files.exists(pathM144178d, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                this.L$0 = abstractC36629o;
                this.L$1 = c35395m;
                this.L$2 = c35558j;
                this.L$3 = C33553k.m135813a(c35618y);
                this.L$4 = C33553k.m135813a(pathTreeWalk);
                this.L$5 = C33553k.m135813a(abstractC36629o);
                this.L$6 = C33553k.m135813a(pathM144178d);
                this.I$0 = 0;
                this.label = 2;
                if (abstractC36629o.mo149569a(pathM144178d, this) == objM143544l) {
                }
            }
            return objM143544l;
        }
        return C35487h2.f133515a;
    }
}
