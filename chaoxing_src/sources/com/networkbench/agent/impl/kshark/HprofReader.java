package com.networkbench.agent.impl.kshark;

import java.util.Set;
import kotlin.InterfaceC35700o;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35700o(message = "Replaced by HprofStreamingReader.readerFor or HprofRandomAccessReader.openReaderFor")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HprofReader {
    private final Hprof hprof;

    public HprofReader(@NotNull Hprof hprof) {
        C35645f0.m144277q(hprof, "hprof");
        this.hprof = hprof;
    }

    public final int getIdentifierByteSize() {
        return this.hprof.getHeader().getIdentifierByteSize();
    }

    public final long getStartPosition() {
        return this.hprof.getHeader().getRecordsPosition();
    }

    public final void readHprofRecords(@NotNull Set<? extends InterfaceC35725d<? extends HprofRecord>> recordTypes, @NotNull OnHprofRecordListener listener) {
        C35645f0.m144277q(recordTypes, "recordTypes");
        C35645f0.m144277q(listener, "listener");
        StreamingRecordReaderAdapter.Companion.asStreamingRecordReader(StreamingHprofReader.Companion.readerFor(this.hprof.getFile(), this.hprof.getHeader())).readRecords(recordTypes, listener);
    }
}
