package com.networkbench.agent.impl.kshark;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface OnHprofRecordListener {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public final OnHprofRecordListener invoke(@NotNull final InterfaceC39214p<? super Long, ? super HprofRecord, C35487h2> block) {
            C35645f0.m144277q(block, "block");
            return new OnHprofRecordListener() { // from class: com.networkbench.agent.impl.kshark.OnHprofRecordListener$Companion$invoke$1
                @Override // com.networkbench.agent.impl.kshark.OnHprofRecordListener
                public void onHprofRecord(long j11, @NotNull HprofRecord record) {
                    C35645f0.m144277q(record, "record");
                    block.invoke(Long.valueOf(j11), record);
                }
            };
        }

        private Companion() {
        }
    }

    void onHprofRecord(long j11, @NotNull HprofRecord hprofRecord);
}
