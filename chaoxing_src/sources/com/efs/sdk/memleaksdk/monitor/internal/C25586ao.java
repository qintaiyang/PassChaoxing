package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ao */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25586ao implements InterfaceC25585an {

    /* renamed from: a */
    private final File f97563a;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ao$a */
    public static final class a implements InterfaceC25619bu {

        /* renamed from: a */
        final /* synthetic */ FileChannel f97564a;

        public a(FileChannel fileChannel) {
            this.f97564a = fileChannel;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25619bu
        /* renamed from: a */
        public long mo104554a(@NotNull C25666l sink, long j11, long j12) {
            C35645f0.m144276p(sink, "sink");
            return this.f97564a.transferTo(j11, j12, sink);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f97564a.close();
        }
    }

    public C25586ao(@NotNull File file) {
        C35645f0.m144276p(file, "file");
        this.f97563a = file;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25626ca
    @NotNull
    /* renamed from: a */
    public InterfaceC25668n mo104552a() {
        InterfaceC25668n interfaceC25668nM105022a = C25670p.m105022a(C25670p.m105023a(new FileInputStream(this.f97563a)));
        C35645f0.m144275o(interfaceC25668nM105022a, "Okio.buffer(\n    Okio.source(file.inputStream()))");
        return interfaceC25668nM105022a;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25620bv
    @NotNull
    /* renamed from: b */
    public InterfaceC25619bu mo104553b() {
        return new a(new FileInputStream(this.f97563a).getChannel());
    }
}
