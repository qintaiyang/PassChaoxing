package okio.internal;

import h50.InterfaceC33546d;
import java.util.Iterator;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35395m;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.sequences.AbstractC36629o;
import okio.AbstractC38240t;
import okio.C38249x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "okio.internal.-FileSystem$commonListRecursively$1", m135786f = "FileSystem.kt", m135787i = {0, 0}, m135788l = {96}, m135789m = "invokeSuspend", m135790n = {"$this$sequence", "stack"}, m135791s = {"L$0", "L$1"})
/* renamed from: okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FileSystem$commonListRecursively$1 extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super C38249x0>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ C38249x0 $dir;
    final /* synthetic */ boolean $followSymlinks;
    final /* synthetic */ AbstractC38240t $this_commonListRecursively;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystem$commonListRecursively$1(C38249x0 c38249x0, AbstractC38240t abstractC38240t, boolean z11, InterfaceC35446e<? super FileSystem$commonListRecursively$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$dir = c38249x0;
        this.$this_commonListRecursively = abstractC38240t;
        this.$followSymlinks = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FileSystem$commonListRecursively$1 fileSystem$commonListRecursively$1 = new FileSystem$commonListRecursively$1(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, interfaceC35446e);
        fileSystem$commonListRecursively$1.L$0 = obj;
        return fileSystem$commonListRecursively$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull AbstractC36629o<? super C38249x0> abstractC36629o, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FileSystem$commonListRecursively$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        AbstractC36629o abstractC36629o;
        C35395m c35395m;
        Iterator<C38249x0> it;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                it = (Iterator) this.L$2;
                C35395m c35395m2 = (C35395m) this.L$1;
                abstractC36629o = (AbstractC36629o) this.L$0;
                C35328a1.m140697n(obj);
                c35395m = c35395m2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            AbstractC36629o abstractC36629o2 = (AbstractC36629o) this.L$0;
            C35395m c35395m3 = new C35395m();
            c35395m3.addLast(this.$dir);
            abstractC36629o = abstractC36629o2;
            c35395m = c35395m3;
            it = this.$this_commonListRecursively.mo157203y(this.$dir).iterator();
        }
        while (it.hasNext()) {
            C38249x0 next = it.next();
            AbstractC38240t abstractC38240t = this.$this_commonListRecursively;
            boolean z11 = this.$followSymlinks;
            this.L$0 = abstractC36629o;
            this.L$1 = c35395m;
            this.L$2 = it;
            this.label = 1;
            if (FileSystem.m157335a(abstractC36629o, abstractC38240t, c35395m, next, z11, false, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
