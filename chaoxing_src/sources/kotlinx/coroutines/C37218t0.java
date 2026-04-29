package kotlinx.coroutines;

import kotlin.InterfaceC36762y0;
import kotlinx.coroutines.internal.C37037c0;
import kotlinx.coroutines.internal.C37069s0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37218t0 {

    /* renamed from: a */
    public static final boolean f137566a = C37069s0.m152570f("kotlinx.coroutines.main.delay", false);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC37230w0 f137567b = m153156c();

    @NotNull
    /* renamed from: a */
    public static final InterfaceC37230w0 m153154a() {
        return f137567b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final InterfaceC37230w0 m153156c() {
        if (!f137566a) {
            return RunnableC37169s0.INSTANCE;
        }
        AbstractC37102m2 abstractC37102m2M151623e = C36829d1.m151623e();
        return (C37037c0.m152446d(abstractC37102m2M151623e) || !(abstractC37102m2M151623e instanceof InterfaceC37230w0)) ? RunnableC37169s0.INSTANCE : (InterfaceC37230w0) abstractC37102m2M151623e;
    }

    @InterfaceC36762y0
    /* renamed from: b */
    public static /* synthetic */ void m153155b() {
    }
}
