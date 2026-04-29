package com.meizu.p371x;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C29044g {

    /* renamed from: a */
    private static final Logger f109373a = Logger.getLogger(C29044g.class.getName());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.x.g$a */
    public class a implements InterfaceC29049l {

        /* renamed from: a */
        final /* synthetic */ C29051n f109374a;

        /* renamed from: b */
        final /* synthetic */ OutputStream f109375b;

        public a(C29051n c29051n, OutputStream outputStream) {
            this.f109374a = c29051n;
            this.f109375b = outputStream;
        }

        @Override // com.meizu.p371x.InterfaceC29049l
        /* renamed from: a */
        public void mo116416a(C29039b c29039b, long j11) throws IOException {
            C29052o.m116482a(c29039b.f109365b, 0L, j11);
            while (j11 > 0) {
                this.f109374a.mo116481a();
                C29047j c29047j = c29039b.f109364a;
                int iMin = (int) Math.min(j11, c29047j.f109387c - c29047j.f109386b);
                this.f109375b.write(c29047j.f109385a, c29047j.f109386b, iMin);
                int i11 = c29047j.f109386b + iMin;
                c29047j.f109386b = i11;
                long j12 = iMin;
                j11 -= j12;
                c29039b.f109365b -= j12;
                if (i11 == c29047j.f109387c) {
                    c29039b.f109364a = c29047j.m116478b();
                    C29048k.m116480a(c29047j);
                }
            }
        }

        @Override // com.meizu.p371x.InterfaceC29049l, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f109375b.close();
        }

        @Override // com.meizu.p371x.InterfaceC29049l, java.io.Flushable
        public void flush() throws IOException {
            this.f109375b.flush();
        }

        public String toString() {
            return "sink(" + this.f109375b + ")";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.x.g$b */
    public class b implements InterfaceC29050m {

        /* renamed from: a */
        final /* synthetic */ C29051n f109376a;

        /* renamed from: b */
        final /* synthetic */ InputStream f109377b;

        public b(C29051n c29051n, InputStream inputStream) {
            this.f109376a = c29051n;
            this.f109377b = inputStream;
        }

        @Override // com.meizu.p371x.InterfaceC29050m
        /* renamed from: b */
        public long mo116432b(C29039b c29039b, long j11) throws IOException {
            if (j11 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j11);
            }
            if (j11 == 0) {
                return 0L;
            }
            this.f109376a.mo116481a();
            C29047j c29047jM116429a = c29039b.m116429a(1);
            int i11 = this.f109377b.read(c29047jM116429a.f109385a, c29047jM116429a.f109387c, (int) Math.min(j11, 2048 - c29047jM116429a.f109387c));
            if (i11 == -1) {
                return -1L;
            }
            c29047jM116429a.f109387c += i11;
            long j12 = i11;
            c29039b.f109365b += j12;
            return j12;
        }

        @Override // com.meizu.p371x.InterfaceC29050m, java.io.Closeable, java.lang.AutoCloseable, com.meizu.p371x.InterfaceC29049l
        public void close() throws IOException {
            this.f109377b.close();
        }

        public String toString() {
            return "source(" + this.f109377b + ")";
        }
    }

    /* renamed from: a */
    public static InterfaceC29040c m116463a(InterfaceC29049l interfaceC29049l) {
        if (interfaceC29049l != null) {
            return new C29045h(interfaceC29049l);
        }
        throw new IllegalArgumentException("sink == null");
    }

    /* renamed from: a */
    public static InterfaceC29041d m116464a(InterfaceC29050m interfaceC29050m) {
        if (interfaceC29050m != null) {
            return new C29046i(interfaceC29050m);
        }
        throw new IllegalArgumentException("source == null");
    }

    private C29044g() {
    }

    /* renamed from: a */
    public static InterfaceC29049l m116465a(OutputStream outputStream) {
        return m116466a(outputStream, new C29051n());
    }

    /* renamed from: a */
    private static InterfaceC29049l m116466a(OutputStream outputStream, C29051n c29051n) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (c29051n != null) {
            return new a(c29051n, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    /* renamed from: a */
    public static InterfaceC29050m m116467a(File file) throws FileNotFoundException {
        if (file != null) {
            return m116468a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: a */
    public static InterfaceC29050m m116468a(InputStream inputStream) {
        return m116469a(inputStream, new C29051n());
    }

    /* renamed from: a */
    private static InterfaceC29050m m116469a(InputStream inputStream, C29051n c29051n) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (c29051n != null) {
            return new b(c29051n, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }
}
