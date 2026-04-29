package com.meizu.p367t;

import com.meizu.p371x.C29044g;
import com.meizu.p371x.InterfaceC29040c;
import com.meizu.p371x.InterfaceC29050m;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.t.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC29028j {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.t.j$a */
    public class a extends AbstractC29028j {

        /* renamed from: a */
        final /* synthetic */ C29025g f109324a;

        /* renamed from: b */
        final /* synthetic */ int f109325b;

        /* renamed from: c */
        final /* synthetic */ byte[] f109326c;

        /* renamed from: d */
        final /* synthetic */ int f109327d;

        @Override // com.meizu.p367t.AbstractC29028j
        /* renamed from: a */
        public long mo116273a() {
            return this.f109325b;
        }

        public a(C29025g c29025g, int i11, byte[] bArr, int i12) {
            this.f109324a = c29025g;
            this.f109325b = i11;
            this.f109326c = bArr;
            this.f109327d = i12;
        }

        @Override // com.meizu.p367t.AbstractC29028j
        /* renamed from: a */
        public void mo116274a(InterfaceC29040c interfaceC29040c) throws IOException {
            interfaceC29040c.write(this.f109326c, this.f109327d, this.f109325b);
        }

        @Override // com.meizu.p367t.AbstractC29028j
        /* renamed from: b */
        public C29025g mo116275b() {
            return this.f109324a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.t.j$b */
    public class b extends AbstractC29028j {

        /* renamed from: a */
        final /* synthetic */ C29025g f109328a;

        /* renamed from: b */
        final /* synthetic */ File f109329b;

        @Override // com.meizu.p367t.AbstractC29028j
        /* renamed from: a */
        public long mo116273a() {
            return this.f109329b.length();
        }

        public b(C29025g c29025g, File file) {
            this.f109328a = c29025g;
            this.f109329b = file;
        }

        @Override // com.meizu.p367t.AbstractC29028j
        /* renamed from: a */
        public void mo116274a(InterfaceC29040c interfaceC29040c) throws IOException {
            InterfaceC29050m interfaceC29050mM116467a = null;
            try {
                interfaceC29050mM116467a = C29044g.m116467a(this.f109329b);
                interfaceC29040c.mo116422a(interfaceC29050mM116467a);
            } finally {
                C29031m.m116406a(interfaceC29050mM116467a);
            }
        }

        @Override // com.meizu.p367t.AbstractC29028j
        /* renamed from: b */
        public C29025g mo116275b() {
            return this.f109328a;
        }
    }

    /* renamed from: a */
    public static AbstractC29028j m116380a(C29025g c29025g, File file) {
        if (file != null) {
            return new b(c29025g, file);
        }
        throw new NullPointerException("content == null");
    }

    /* renamed from: a */
    public abstract long mo116273a() throws IOException;

    /* renamed from: a */
    public abstract void mo116274a(InterfaceC29040c interfaceC29040c) throws IOException;

    /* renamed from: b */
    public abstract C29025g mo116275b();

    /* renamed from: a */
    public static AbstractC29028j m116381a(C29025g c29025g, String str) {
        Charset charset = C29031m.f109348c;
        if (c29025g != null) {
            Charset charsetM116347a = c29025g.m116347a();
            if (charsetM116347a == null) {
                c29025g = C29025g.m116346a(c29025g + "; charset=utf-8");
            } else {
                charset = charsetM116347a;
            }
        }
        return m116382a(c29025g, str.getBytes(charset));
    }

    /* renamed from: a */
    public static AbstractC29028j m116382a(C29025g c29025g, byte[] bArr) {
        return m116383a(c29025g, bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static AbstractC29028j m116383a(C29025g c29025g, byte[] bArr, int i11, int i12) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        C29031m.m116405a(bArr.length, i11, i12);
        return new a(c29025g, i12, bArr, i11);
    }
}
