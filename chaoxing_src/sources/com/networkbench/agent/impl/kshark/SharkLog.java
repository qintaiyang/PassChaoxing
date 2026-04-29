package com.networkbench.agent.impl.kshark;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class SharkLog {

    @NotNull
    public static final SharkLog INSTANCE = new SharkLog();

    @Nullable
    private static volatile Logger logger;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Logger {
        /* renamed from: d */
        void mo118655d(@NotNull String str);

        /* renamed from: d */
        void mo118656d(@NotNull Throwable th2, @NotNull String str);
    }

    /* renamed from: d */
    public final void m118654d(@NotNull InterfaceC39199a<String> message) {
        C35645f0.m144277q(message, "message");
        Logger logger2 = getLogger();
        if (logger2 != null) {
            logger2.mo118655d(message.invoke());
        }
    }

    @Nullable
    public final Logger getLogger() {
        return logger;
    }

    public final void setLogger(@Nullable Logger logger2) {
        logger = logger2;
    }

    private SharkLog() {
    }

    /* renamed from: d */
    public final void m118653d(@NotNull Throwable throwable, @NotNull InterfaceC39199a<String> message) {
        C35645f0.m144277q(throwable, "throwable");
        C35645f0.m144277q(message, "message");
        Logger logger2 = getLogger();
        if (logger2 != null) {
            logger2.mo118656d(throwable, message.invoke());
        }
    }
}
