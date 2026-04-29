package com.networkbench.agent.impl.kshark;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface OnHprofRecordTagListener {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public final OnHprofRecordTagListener invoke(@NotNull final InterfaceC39215q<? super HprofRecordTag, ? super Long, ? super HprofRecordReader, C35487h2> block) {
            C35645f0.m144277q(block, "block");
            return new OnHprofRecordTagListener() { // from class: com.networkbench.agent.impl.kshark.OnHprofRecordTagListener$Companion$invoke$1
                @Override // com.networkbench.agent.impl.kshark.OnHprofRecordTagListener
                public void onHprofRecord(@NotNull HprofRecordTag tag, long j11, @NotNull HprofRecordReader reader) {
                    C35645f0.m144277q(tag, "tag");
                    C35645f0.m144277q(reader, "reader");
                    block.invoke(tag, Long.valueOf(j11), reader);
                }
            };
        }

        private Companion() {
        }
    }

    void onHprofRecord(@NotNull HprofRecordTag hprofRecordTag, long j11, @NotNull HprofRecordReader hprofRecordReader);
}
