package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25670p {

    /* renamed from: a */
    static final Logger f98171a = Logger.getLogger(C25670p.class.getName());

    /* renamed from: a */
    public static InterfaceC25668n m105022a(InterfaceC25676v interfaceC25676v) {
        return new C25671q(interfaceC25676v);
    }

    /* renamed from: a */
    public static InterfaceC25676v m105023a(InputStream inputStream) {
        return m105024a(inputStream, new C25677w());
    }

    private C25670p() {
    }

    /* renamed from: a */
    private static InterfaceC25676v m105024a(final InputStream inputStream, final C25677w c25677w) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (c25677w != null) {
            return new InterfaceC25676v() { // from class: com.efs.sdk.memleaksdk.monitor.internal.p.1
                @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25676v
                /* renamed from: b */
                public long mo104998b(C25666l c25666l, long j11) throws IOException {
                    if (j11 < 0) {
                        throw new IllegalArgumentException("byteCount < 0: " + j11);
                    }
                    if (j11 == 0) {
                        return 0L;
                    }
                    try {
                        c25677w.mo105039a();
                        C25672r c25672rM104993a = c25666l.m104993a(1);
                        int i11 = inputStream.read(c25672rM104993a.f98177a, c25672rM104993a.f98179c, (int) Math.min(j11, 8192 - c25672rM104993a.f98179c));
                        if (i11 == -1) {
                            return -1L;
                        }
                        c25672rM104993a.f98179c += i11;
                        long j12 = i11;
                        c25666l.f98165b += j12;
                        return j12;
                    } catch (AssertionError e11) {
                        if (C25670p.m105025a(e11)) {
                            throw new IOException(e11);
                        }
                        throw e11;
                    }
                }

                @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25676v, java.lang.AutoCloseable, java.nio.channels.Channel
                public void close() throws IOException {
                    inputStream.close();
                }

                public String toString() {
                    return "source(" + inputStream + ")";
                }
            };
        }
        throw new IllegalArgumentException("timeout == null");
    }

    /* renamed from: a */
    public static boolean m105025a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
