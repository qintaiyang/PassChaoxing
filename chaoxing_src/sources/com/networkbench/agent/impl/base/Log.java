package com.networkbench.agent.impl.base;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface Log {
    /* renamed from: d */
    int mo117037d(@NotNull String str, @NotNull String str2);

    /* renamed from: e */
    int mo117038e(@NotNull String str, @NotNull String str2);

    /* renamed from: i */
    int mo117039i(@NotNull String str, @NotNull String str2);

    /* renamed from: v */
    int mo117040v(@NotNull String str, @NotNull String str2);

    /* renamed from: w */
    int mo117041w(@NotNull String str, @NotNull String str2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DefaultImpls {
        /* renamed from: d */
        public static int m117042d(@NotNull Log log, @NotNull String tag, @NotNull String msg) {
            C35645f0.m144276p(tag, "tag");
            C35645f0.m144276p(msg, "msg");
            return MonitorLogKt.runIfDebugReal(tag, msg, 3);
        }

        /* renamed from: e */
        public static int m117043e(@NotNull Log log, @NotNull String tag, @NotNull String msg) {
            C35645f0.m144276p(tag, "tag");
            C35645f0.m144276p(msg, "msg");
            return MonitorLogKt.runIfDebugReal(tag, msg, 5);
        }

        /* renamed from: i */
        public static int m117044i(@NotNull Log log, @NotNull String tag, @NotNull String msg) {
            C35645f0.m144276p(tag, "tag");
            C35645f0.m144276p(msg, "msg");
            return MonitorLogKt.runIfDebugReal(tag, msg, 2);
        }

        /* renamed from: v */
        public static int m117045v(@NotNull Log log, @NotNull String tag, @NotNull String msg) {
            C35645f0.m144276p(tag, "tag");
            C35645f0.m144276p(msg, "msg");
            return MonitorLogKt.runIfDebugReal(tag, msg, 1);
        }

        /* renamed from: w */
        public static int m117046w(@NotNull Log log, @NotNull String tag, @NotNull String msg) {
            C35645f0.m144276p(tag, "tag");
            C35645f0.m144276p(msg, "msg");
            return MonitorLogKt.runIfDebugReal(tag, msg, 4);
        }
    }
}
