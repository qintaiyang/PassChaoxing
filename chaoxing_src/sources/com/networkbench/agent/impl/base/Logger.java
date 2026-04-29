package com.networkbench.agent.impl.base;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z40.InterfaceC41872c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface Logger {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DefaultImpls {
        public static void addCustomStatEvent(@NotNull Logger logger, @NotNull String key, @Nullable String str, boolean z11) {
            C35645f0.m144276p(key, "key");
        }

        public static /* synthetic */ void addCustomStatEvent$default(Logger logger, String str, String str2, boolean z11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCustomStatEvent");
            }
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            logger.addCustomStatEvent(str, str2, z11);
        }

        public static void addExceptionEvent(@NotNull Logger logger, @NotNull String message, int i11) {
            C35645f0.m144276p(message, "message");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC41872c(AnnotationRetention.SOURCE)
    @Retention(RetentionPolicy.SOURCE)
    public @interface ExceptionType {

        @NotNull
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int NATIVE_LEAK = 3;
        public static final int OOM = 1;
        public static final int OOM_STACKS = 2;
        public static final int THREAD_STACKS = 4;
        public static final int UNKNOWN_TYPE = 0;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int NATIVE_LEAK = 3;
            public static final int OOM = 1;
            public static final int OOM_STACKS = 2;
            public static final int THREAD_STACKS = 4;
            public static final int UNKNOWN_TYPE = 0;

            private Companion() {
            }
        }
    }

    void addCustomStatEvent(@NotNull String str, @Nullable String str2, boolean z11);

    void addExceptionEvent(@NotNull String str, int i11);
}
