package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bt */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25618bt implements Closeable {

    /* renamed from: a */
    @NotNull
    public static final a f97890a = new a(0);

    /* renamed from: b */
    private final C25666l f97891b;

    /* renamed from: c */
    private final C25600bb f97892c;

    /* renamed from: d */
    private final InterfaceC25619bu f97893d;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bt$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C25618bt m104753a(@NotNull InterfaceC25620bv hprofSourceProvider, @NotNull C25595ax hprofHeader) {
            C35645f0.m144276p(hprofSourceProvider, "hprofSourceProvider");
            C35645f0.m144276p(hprofHeader, "hprofHeader");
            return new C25618bt(hprofSourceProvider.mo104553b(), hprofHeader, (byte) 0);
        }
    }

    private C25618bt(InterfaceC25619bu interfaceC25619bu, C25595ax c25595ax) {
        this.f97893d = interfaceC25619bu;
        C25666l c25666l = new C25666l();
        this.f97891b = c25666l;
        this.f97892c = new C25600bb(c25595ax, c25666l);
    }

    /* renamed from: a */
    public final <T> T m104752a(long j11, long j12, @NotNull InterfaceC39210l<? super C25600bb, ? extends T> withRecordReader) throws IOException {
        C35645f0.m144276p(withRecordReader, "withRecordReader");
        if (j12 <= 0) {
            throw new IllegalArgumentException(("recordSize " + j12 + " must be > 0").toString());
        }
        long j13 = j11;
        long j14 = j12;
        while (j14 > 0) {
            long jMo104554a = this.f97893d.mo104554a(this.f97891b, j13, j14);
            if (jMo104554a <= 0) {
                throw new IllegalStateException(("Requested " + j14 + " bytes after reading " + (j13 - j11) + ", got 0 bytes instead.").toString());
            }
            j13 += jMo104554a;
            j14 -= jMo104554a;
        }
        T tInvoke = withRecordReader.invoke(this.f97892c);
        if (this.f97891b.m104990a() == 0) {
            return tInvoke;
        }
        throw new IllegalStateException(("Buffer not fully consumed: " + this.f97891b.m104990a() + " bytes left").toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f97893d.close();
    }

    public /* synthetic */ C25618bt(InterfaceC25619bu interfaceC25619bu, C25595ax c25595ax, byte b11) {
        this(interfaceC25619bu, c25595ax);
    }
}
