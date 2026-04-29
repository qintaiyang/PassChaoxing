package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/BuildersKt__BuildersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
/* renamed from: kotlinx.coroutines.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class C37022i {
    /* renamed from: b */
    public static /* synthetic */ Object m152384b(InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) throws InterruptedException {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return C37017h.m152348f(interfaceC35450i, interfaceC39214p);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> T m152383a(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) throws InterruptedException {
        AbstractC37091k1 abstractC37091k1;
        AbstractC37091k1 abstractC37091k1M151749a;
        InterfaceC35450i interfaceC35450iM151012e;
        Thread threadCurrentThread = Thread.currentThread();
        InterfaceC35447f interfaceC35447f = (InterfaceC35447f) interfaceC35450i.get(InterfaceC35447f.f133496v0);
        if (interfaceC35447f == null) {
            abstractC37091k1M151749a = C36855e3.f136889a.m151750b();
            interfaceC35450iM151012e = CoroutineContextKt.m151012e(C37223u1.f137569a, interfaceC35450i.plus(abstractC37091k1M151749a));
        } else {
            AbstractC37091k1 abstractC37091k12 = null;
            if (interfaceC35447f instanceof AbstractC37091k1) {
                abstractC37091k1 = (AbstractC37091k1) interfaceC35447f;
            } else {
                abstractC37091k1 = null;
            }
            if (abstractC37091k1 != null) {
                if (abstractC37091k1.shouldBeProcessedFromContext()) {
                    abstractC37091k12 = abstractC37091k1;
                }
                if (abstractC37091k12 != null) {
                    abstractC37091k1M151749a = abstractC37091k12;
                }
                interfaceC35450iM151012e = CoroutineContextKt.m151012e(C37223u1.f137569a, interfaceC35450i);
            } else {
                abstractC37091k1M151749a = C36855e3.f136889a.m151749a();
                interfaceC35450iM151012e = CoroutineContextKt.m151012e(C37223u1.f137569a, interfaceC35450i);
            }
        }
        C36856f c36856f = new C36856f(interfaceC35450iM151012e, threadCurrentThread, abstractC37091k1M151749a);
        c36856f.start(CoroutineStart.DEFAULT, c36856f, interfaceC39214p);
        return (T) c36856f.m151753k0();
    }
}
