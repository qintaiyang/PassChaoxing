package com.fanzhou.glide;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.AbstractC38244v;
import okio.BufferedSource;
import okio.C38223l;
import okio.C38239s0;
import okio.InterfaceC38198g1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.glide.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25834j extends ResponseBody {

    /* renamed from: i */
    public static final Handler f98869i = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    public ResponseBody f98870f;

    /* renamed from: g */
    public InterfaceC25833i f98871g;

    /* renamed from: h */
    public BufferedSource f98872h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.glide.j$a */
    public class a extends AbstractC38244v {

        /* renamed from: h */
        public long f98873h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.glide.j$a$a, reason: collision with other inner class name */
        public class RunnableC42199a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ long val$byteRead;

            public RunnableC42199a(final long val$byteRead) {
                this.val$byteRead = val$byteRead;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z11;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C25834j.this.f98871g != null) {
                    InterfaceC25833i interfaceC25833i = C25834j.this.f98871g;
                    a aVar = a.this;
                    long j11 = aVar.f98873h;
                    long jContentLength = C25834j.this.f98870f.contentLength();
                    if (this.val$byteRead == -1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    interfaceC25833i.mo60356a(j11, jContentLength, z11);
                    if (this.val$byteRead == -1 && C25834j.this.f98871g != null) {
                        C25834j.this.f98871g = null;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(InterfaceC38198g1 delegate) {
            super(delegate);
            this.f98873h = 0L;
        }

        @Override // okio.AbstractC38244v, okio.InterfaceC38198g1
        public long read(C38223l sink, long byteCount) throws IOException {
            long j11;
            long j12 = super.read(sink, byteCount);
            long j13 = this.f98873h;
            if (j12 == -1) {
                j11 = 0;
            } else {
                j11 = j12;
            }
            this.f98873h = j13 + j11;
            if (C25834j.this.f98871g != null) {
                C25834j.f98869i.post(new RunnableC42199a(j12));
            }
            return j12;
        }
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        try {
            return this.f98870f.contentLength();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    @Override // okhttp3.ResponseBody
    @Nullable
    public MediaType contentType() {
        return this.f98870f.contentType();
    }

    /* renamed from: i */
    public final InterfaceC38198g1 m105592i(BufferedSource source) {
        return new a(source);
    }

    @Override // okhttp3.ResponseBody
    public BufferedSource source() {
        if (this.f98872h == null) {
            try {
                this.f98872h = C38239s0.m157770e(m105592i(this.f98870f.source()));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return this.f98872h;
    }

    public C25834j(String url, ResponseBody body) {
        this.f98870f = body;
        this.f98871g = C25832h.f98868a.get(url);
    }
}
