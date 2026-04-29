package com.networkbench.agent.impl.kshark;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35700o(message = "Replaced by HprofStreamingReader.readerFor or HprofRandomAccessReader.openReaderFor")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Hprof implements Closeable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final List<Closeable> closeables;

    @NotNull
    private final File file;

    @NotNull
    private final HprofHeader header;

    @NotNull
    private final HprofReader reader;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @InterfaceC35700o(message = "Replaced by HprofStreamingReader.readerFor or HprofRandomAccessReader.openReaderFor")
        @NotNull
        public final Hprof open(@NotNull File hprofFile) {
            C35645f0.m144277q(hprofFile, "hprofFile");
            return new Hprof(hprofFile, HprofHeader.Companion.parseHeaderOf(hprofFile), null);
        }
    }

    private Hprof(File file, HprofHeader hprofHeader) {
        this.file = file;
        this.header = hprofHeader;
        this.reader = new HprofReader(this);
        this.closeables = new ArrayList();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35700o(message = "Moved to top level class", replaceWith = @InterfaceC36765z0(expression = "shark.HprofVersion", imports = {}))
    public enum HprofVersion {
        JDK1_2_BETA3,
        JDK1_2_BETA4,
        JDK_6,
        ANDROID;

        @NotNull
        public final String getVersionString() {
            return valueOf(name()).getVersionString();
        }
    }

    public final void attachClosable(@NotNull Closeable closeable) {
        C35645f0.m144277q(closeable, "closeable");
        this.closeables.add(closeable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Iterator<T> it = this.closeables.iterator();
        while (it.hasNext()) {
            ((Closeable) it.next()).close();
        }
    }

    @NotNull
    public final File getFile() {
        return this.file;
    }

    public final long getFileLength() {
        return this.file.length();
    }

    @NotNull
    public final HprofHeader getHeader() {
        return this.header;
    }

    public final long getHeapDumpTimestamp() {
        return this.header.getHeapDumpTimestamp();
    }

    @NotNull
    public final HprofVersion getHprofVersion() {
        return HprofVersion.valueOf(this.header.getVersion().name());
    }

    @NotNull
    public final HprofReader getReader() {
        return this.reader;
    }

    public /* synthetic */ Hprof(File file, HprofHeader hprofHeader, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, hprofHeader);
    }
}
