package com.chaoxing.mobile.clouddisk.upload;

import android.content.ContentResolver;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.library.app.C8104e;
import ie.C33960f;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.C38223l;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import p878q9.C39260c;
import p878q9.C39262e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.upload.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10818m extends RequestBody {

    /* renamed from: f */
    public static final int f36483f = 2048;

    /* renamed from: a */
    public final InterfaceC10812g f36484a;

    /* renamed from: b */
    public final UriFile f36485b;

    /* renamed from: c */
    public final ContentResolver f36486c;

    /* renamed from: d */
    public Handler f36487d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public final long f36488e;

    /* renamed from: a */
    public static /* synthetic */ void m41187a(C10818m c10818m, long j11, long j12) {
        InterfaceC10812g interfaceC10812g = c10818m.f36484a;
        if (interfaceC10812g != null) {
            try {
                interfaceC10812g.mo39433a(j11, j12, j11 == j12);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return this.f36488e;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        String mimeType = this.f36485b.getMimeType();
        if (C33960f.m137127c(mimeType)) {
            mimeType = C39262e.m159743e(C39260c.m159710c(this.f36485b.getName()));
            if (C33960f.m137127c(mimeType)) {
                mimeType = "application/octet-stream";
            }
        }
        return MediaType.parse(mimeType);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC38226m sink) throws IOException {
        InterfaceC38198g1 interfaceC38198g1M157786u = C38239s0.m157786u(this.f36486c.openInputStream(this.f36485b.getUri()));
        try {
            C38223l c38223l = new C38223l();
            final long jContentLength = contentLength();
            long j11 = 0;
            while (true) {
                long j12 = interfaceC38198g1M157786u.read(c38223l, 2048L);
                if (j12 == -1) {
                    interfaceC38198g1M157786u.close();
                    return;
                }
                sink.write(c38223l, j12);
                final long j13 = j12 + j11;
                this.f36487d.post(new Runnable() { // from class: com.chaoxing.mobile.clouddisk.upload.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        C10818m.m41187a(this.f36480a, j13, jContentLength);
                    }
                });
                j11 = j13;
            }
        } catch (Throwable th2) {
            if (interfaceC38198g1M157786u == null) {
                throw th2;
            }
            try {
                interfaceC38198g1M157786u.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    public C10818m(UriFile file, final InterfaceC10812g listener) throws Exception {
        this.f36485b = file;
        ContentResolver contentResolver = C8104e.m30969l().m30979m().getContentResolver();
        this.f36486c = contentResolver;
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(file.getUri());
        Objects.requireNonNull(inputStreamOpenInputStream);
        this.f36488e = inputStreamOpenInputStream.available();
        inputStreamOpenInputStream.close();
        this.f36484a = listener;
    }
}
