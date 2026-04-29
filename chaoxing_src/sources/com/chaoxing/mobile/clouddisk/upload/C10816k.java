package com.chaoxing.mobile.clouddisk.upload;

import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.InterfaceC38226m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.upload.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10816k extends RequestBody {

    /* renamed from: e */
    public static final int f36475e = 2048;

    /* renamed from: a */
    public final RequestBody f36476a;

    /* renamed from: b */
    public final InterfaceC10812g f36477b;

    /* renamed from: c */
    public final File f36478c;

    /* renamed from: d */
    public Handler f36479d = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.k$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ long val$fileLength;
        final /* synthetic */ long val$finalUploaded;

        public a(final long val$finalUploaded, final long val$fileLength) {
            this.val$finalUploaded = val$finalUploaded;
            this.val$fileLength = val$fileLength;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC10812g interfaceC10812g = C10816k.this.f36477b;
            long j11 = this.val$finalUploaded;
            long j12 = this.val$fileLength;
            if (j11 == j12) {
                z11 = true;
            } else {
                z11 = false;
            }
            interfaceC10812g.mo39433a(j11, j12, z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return this.f36478c.length();
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.f36476a.contentType();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC38226m sink) throws IOException {
        long length = this.f36478c.length();
        byte[] bArr = new byte[2048];
        FileInputStream fileInputStream = new FileInputStream(this.f36478c);
        long j11 = 0;
        while (true) {
            try {
                int i11 = fileInputStream.read(bArr);
                if (i11 == -1) {
                    return;
                }
                long j12 = j11 + i11;
                sink.write(bArr, 0, i11);
                this.f36479d.post(new a(j12, length));
                j11 = j12;
            } finally {
                fileInputStream.close();
            }
        }
    }

    public C10816k(File file, final InterfaceC10812g listener) {
        this.f36478c = file;
        this.f36476a = RequestBody.create(MediaType.parse("application/octet-stream"), file);
        this.f36477b = listener;
    }
}
