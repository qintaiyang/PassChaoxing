package kotlin;

import j50.InterfaceC35063f;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35470e1 extends C35466d1 {
    @InterfaceC35063f
    /* renamed from: l */
    public static final <R> R m143628l(Object lock, InterfaceC39199a<? extends R> block) {
        R rInvoke;
        C35645f0.m144276p(lock, "lock");
        C35645f0.m144276p(block, "block");
        synchronized (lock) {
            try {
                rInvoke = block.invoke();
                C35639c0.m144233d(1);
            } catch (Throwable th2) {
                C35639c0.m144233d(1);
                C35639c0.m144232c(1);
                throw th2;
            }
        }
        C35639c0.m144232c(1);
        return rInvoke;
    }
}
