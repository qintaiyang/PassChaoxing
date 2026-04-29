package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import q50.InterfaceC39210l;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class SequencesKt___SequencesKt$flatMapIndexed$2<R> extends FunctionReferenceImpl implements InterfaceC39210l<InterfaceC36625m<? extends R>, Iterator<? extends R>> {
    public static final SequencesKt___SequencesKt$flatMapIndexed$2 INSTANCE = new SequencesKt___SequencesKt$flatMapIndexed$2();

    public SequencesKt___SequencesKt$flatMapIndexed$2() {
        super(1, InterfaceC36625m.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
    }

    @Override // q50.InterfaceC39210l
    public final Iterator<R> invoke(InterfaceC36625m<? extends R> p02) {
        C35645f0.m144276p(p02, "p0");
        return p02.iterator();
    }
}
