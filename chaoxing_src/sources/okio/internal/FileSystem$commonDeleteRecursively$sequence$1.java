package okio.internal;

import h50.InterfaceC33546d;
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
@InterfaceC33546d(m135785c = "okio.internal.-FileSystem$commonDeleteRecursively$sequence$1", m135786f = "FileSystem.kt", m135787i = {}, m135788l = {75}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* renamed from: okio.internal.-FileSystem$commonDeleteRecursively$sequence$1, reason: invalid class name */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FileSystem$commonDeleteRecursively$sequence$1 extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super C38249x0>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ C38249x0 $fileOrDirectory;
    final /* synthetic */ AbstractC38240t $this_commonDeleteRecursively;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystem$commonDeleteRecursively$sequence$1(AbstractC38240t abstractC38240t, C38249x0 c38249x0, InterfaceC35446e<? super FileSystem$commonDeleteRecursively$sequence$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_commonDeleteRecursively = abstractC38240t;
        this.$fileOrDirectory = c38249x0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FileSystem$commonDeleteRecursively$sequence$1 fileSystem$commonDeleteRecursively$sequence$1 = new FileSystem$commonDeleteRecursively$sequence$1(this.$this_commonDeleteRecursively, this.$fileOrDirectory, interfaceC35446e);
        fileSystem$commonDeleteRecursively$sequence$1.L$0 = obj;
        return fileSystem$commonDeleteRecursively$sequence$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull AbstractC36629o<? super C38249x0> abstractC36629o, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FileSystem$commonDeleteRecursively$sequence$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            AbstractC36629o abstractC36629o = (AbstractC36629o) this.L$0;
            AbstractC38240t abstractC38240t = this.$this_commonDeleteRecursively;
            C35395m c35395m = new C35395m();
            C38249x0 c38249x0 = this.$fileOrDirectory;
            this.label = 1;
            if (FileSystem.m157335a(abstractC36629o, abstractC38240t, c35395m, c38249x0, false, true, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
