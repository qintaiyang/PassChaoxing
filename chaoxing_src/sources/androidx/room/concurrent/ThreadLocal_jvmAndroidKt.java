package androidx.room.concurrent;

import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.C36831d3;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ThreadLocal_jvmAndroidKt {
    @NotNull
    public static final <T> InterfaceC35450i.b asContextElement(@NotNull ThreadLocal<T> threadLocal, T t11) {
        C35645f0.m144276p(threadLocal, "<this>");
        return C36831d3.m151628a(threadLocal, t11);
    }

    public static final long currentThreadId() {
        return Thread.currentThread().getId();
    }

    public static /* synthetic */ void ThreadLocal$annotations() {
    }
}
