package com.networkbench.agent.impl.okhttp3;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NBSTransactionStateUtil;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.C29680ae;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import okio.AbstractC38244v;
import okio.BufferedSource;
import okio.C38223l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.okhttp3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29541a extends AbstractC38244v {

    /* renamed from: c */
    private static final InterfaceC29242e f111511c = C29243f.m117462a();

    /* renamed from: d */
    private static ScheduledExecutorService f111512d = Executors.newScheduledThreadPool(1);

    /* renamed from: a */
    long f111513a;

    /* renamed from: b */
    boolean f111514b;

    /* renamed from: e */
    private NBSTransactionState f111515e;

    /* renamed from: f */
    private boolean f111516f;

    /* renamed from: g */
    private long f111517g;

    /* renamed from: a */
    private void m118827a() {
        try {
            this.f111515e.setBytesReceived(this.f111513a);
            this.f111515e.setEndTime(System.currentTimeMillis());
            this.f111515e.setEndState();
            m118828a(this.f111515e);
            this.f111515e = null;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private void m118829b() {
        try {
            NBSTransactionState nBSTransactionState = this.f111515e;
            if (nBSTransactionState != null) {
                if (this.f111516f) {
                    nBSTransactionState.setStatusCode(200);
                    this.f111515e.setErrorCode(905, "ClientAbortException Content-Range");
                }
                m118827a();
            }
        } catch (Throwable th2) {
            f111511c.mo117455a("addDataIfEndSuddenly", th2);
        }
    }

    public C29541a(NBSTransactionState nBSTransactionState, BufferedSource bufferedSource, boolean z11, long j11) {
        super(bufferedSource);
        this.f111513a = 0L;
        this.f111514b = false;
        this.f111515e = nBSTransactionState;
        this.f111516f = z11;
        this.f111517g = j11;
    }

    /* renamed from: c */
    private boolean m118830c() throws IOException {
        return ((BufferedSource) delegate()).mo157153d0();
    }

    @Override // okio.AbstractC38244v, okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m118829b();
        super.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[Catch: IOException -> 0x0034, TryCatch #0 {IOException -> 0x0034, blocks: (B:12:0x0025, B:14:0x002d, B:19:0x0036, B:21:0x003a), top: B:33:0x0025 }] */
    @Override // okio.AbstractC38244v, okio.InterfaceC38198g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long read(C38223l c38223l, long j11) throws IOException {
        long j12;
        NBSTransactionState nBSTransactionState;
        long j13 = super.read(c38223l, j11);
        long j14 = this.f111513a;
        if (j13 != -1) {
            j12 = j13;
        } else {
            j12 = 0;
        }
        this.f111513a = j14 + j12;
        if (!this.f111514b && (nBSTransactionState = this.f111515e) != null) {
            C29680ae.f112135f.remove(nBSTransactionState);
            this.f111514b = true;
        }
        if (j13 != -1) {
            try {
                if (this.f111513a == this.f111517g || m118830c()) {
                    if (this.f111515e != null) {
                        f111511c.mo117454a("complete totalBytesRead: " + this.f111513a + ", bytesRead:" + j13);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("intercept  read  :  ");
                        sb2.append(this.f111515e.toString());
                        C29245h.m117495v(sb2.toString());
                        m118827a();
                    }
                }
            } catch (IOException e11) {
                NBSTransactionState nBSTransactionState2 = this.f111515e;
                if (nBSTransactionState2 != null) {
                    nBSTransactionState2.setStatusCode(200);
                    NBSTransactionStateUtil.setErrorCodeFromException(this.f111515e, e11);
                    if (this.f111515e.getErrorCode() != -1) {
                        if (this.f111515e.getStatusCode() != 200) {
                            this.f111515e.setErrorDataInfo(e11.toString(), new HashMap(), e11.getMessage());
                        }
                    } else {
                        this.f111515e.setStatusCode(200);
                        this.f111515e.setErrorCode(905, e11.getMessage());
                    }
                    m118827a();
                }
                throw e11;
            }
        }
        return j13;
    }

    /* renamed from: a */
    private void m118828a(final NBSTransactionState nBSTransactionState) {
        if (nBSTransactionState == null) {
            return;
        }
        f111512d.schedule(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.okhttp3.a.1
            @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
            public void tryCatchRun() {
                try {
                    nBSTransactionState.end();
                    C29680ae.m119551a(new C29318c(nBSTransactionState));
                } catch (Throwable th2) {
                    C29245h.m117490q("NBSBufferedSource transactionEnd   has an error : " + th2.getMessage());
                }
            }
        }, 5L, TimeUnit.SECONDS);
    }
}
