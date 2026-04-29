package p1043w9;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.AbstractC38242u;
import okio.C38223l;
import okio.C38239s0;
import okio.InterfaceC38192e1;
import okio.InterfaceC38226m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w9.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41170c extends RequestBody {

    /* renamed from: a */
    public final RequestBody f149486a;

    /* renamed from: b */
    public final C41169b f149487b;

    /* renamed from: c */
    public boolean f149488c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w9.c$a */
    public class a extends AbstractC38242u {
        public a(InterfaceC38192e1 delegate) {
            super(delegate);
        }

        @Override // okio.AbstractC38242u, okio.InterfaceC38192e1
        public void write(C38223l source, long byteCount) throws IOException {
            super.write(source, byteCount);
            C41170c.this.f149487b.m166561e(C41170c.this, byteCount);
        }
    }

    /* renamed from: c */
    public void m166566c() {
        this.f149488c = true;
    }

    /* renamed from: b */
    public boolean m166565b() {
        return this.f149488c;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return this.f149486a.contentLength();
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.f149486a.contentType();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC38226m sink) throws IOException {
        this.f149487b.m166560d();
        this.f149486a.writeTo(C38239s0.m157769d(new a(sink)));
    }

    public C41170c(RequestBody delegate, C41169b helper) {
        this.f149486a = delegate;
        this.f149487b = helper;
        helper.m166559c(this);
    }
}
