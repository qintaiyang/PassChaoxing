package kotlin.sequences;

import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.InterfaceC35332b1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36633q {

    /* renamed from: a */
    public static final int f136408a = 0;

    /* renamed from: b */
    public static final int f136409b = 1;

    /* renamed from: c */
    public static final int f136410c = 2;

    /* renamed from: d */
    public static final int f136411d = 3;

    /* renamed from: e */
    public static final int f136412e = 4;

    /* renamed from: f */
    public static final int f136413f = 5;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 SequenceBuilder.kt\nkotlin/sequences/SequencesKt__SequenceBuilderKt\n*L\n1#1,731:1\n26#2:732\n*E\n"})
    /* renamed from: kotlin.sequences.q$a */
    public static final class a<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39214p f136414a;

        public a(InterfaceC39214p interfaceC39214p) {
            this.f136414a = interfaceC39214p;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            return C36633q.m149598a(this.f136414a);
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: a */
    public static <T> Iterator<T> m149598a(@InterfaceC35330b @NotNull InterfaceC39214p<? super AbstractC36629o<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> block) {
        C35645f0.m144276p(block, "block");
        C36627n c36627n = new C36627n();
        c36627n.m149574l(IntrinsicsKt__IntrinsicsJvmKt.m143535c(block, c36627n, c36627n));
        return c36627n;
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: b */
    public static <T> InterfaceC36625m<T> m149599b(@InterfaceC35330b @NotNull InterfaceC39214p<? super AbstractC36629o<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> block) {
        C35645f0.m144276p(block, "block");
        return new a(block);
    }
}
