package com.networkbench.agent.impl.kshark;

import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HeapAnalysisException extends RuntimeException {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = -2522323377375290608L;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeapAnalysisException(@NotNull Throwable cause) {
        super(cause);
        C35645f0.m144277q(cause, "cause");
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        StringWriter stringWriter = new StringWriter();
        Throwable cause = getCause();
        if (cause == null) {
            C35645f0.m144253L();
        }
        cause.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        C35645f0.m144268h(string, "stringWriter.toString()");
        return string;
    }
}
