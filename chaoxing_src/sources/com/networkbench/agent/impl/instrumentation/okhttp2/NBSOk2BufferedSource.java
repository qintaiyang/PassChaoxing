package com.networkbench.agent.impl.instrumentation.okhttp2;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NBSTransactionStateUtil;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.util.C29680ae;
import java.io.IOException;
import java.util.HashMap;
import okio.AbstractC38244v;
import okio.BufferedSource;
import okio.C38223l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSOk2BufferedSource extends AbstractC38244v {
    private static final InterfaceC29242e log = C29243f.m117462a();

    /* renamed from: a */
    long f111249a;

    /* renamed from: b */
    boolean f111250b;
    private long contentLength;
    private boolean isContentRange;
    private NBSTransactionState transactionState;

    /* renamed from: a */
    private void m118604a() {
        try {
            this.transactionState.setBytesReceived(this.f111249a);
            this.transactionState.setEndTime(System.currentTimeMillis());
            this.transactionState.end();
            if (this.transactionState == null) {
                return;
            }
            C29680ae.m119551a(new C29318c(this.transactionState));
            this.transactionState = null;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private void m118605b() {
        try {
            NBSTransactionState nBSTransactionState = this.transactionState;
            if (nBSTransactionState != null) {
                if (this.isContentRange) {
                    nBSTransactionState.setStatusCode(200);
                    this.transactionState.setErrorCode(905, "ClientAbortException Content-Range");
                }
                m118604a();
            }
        } catch (Throwable th2) {
            log.mo117455a("addDataIfEndSuddenly", th2);
        }
    }

    public NBSOk2BufferedSource(NBSTransactionState nBSTransactionState, BufferedSource bufferedSource, boolean z11, long j11) {
        super(bufferedSource);
        this.f111249a = 0L;
        this.f111250b = false;
        this.transactionState = nBSTransactionState;
        this.isContentRange = z11;
        this.contentLength = j11;
    }

    /* renamed from: c */
    private boolean m118606c() throws IOException {
        return ((BufferedSource) delegate()).mo157153d0();
    }

    @Override // okio.AbstractC38244v, okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m118605b();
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
        long j14 = this.f111249a;
        if (j13 != -1) {
            j12 = j13;
        } else {
            j12 = 0;
        }
        this.f111249a = j14 + j12;
        if (!this.f111250b && (nBSTransactionState = this.transactionState) != null) {
            C29680ae.f112135f.remove(nBSTransactionState);
            this.f111250b = true;
        }
        if (j13 != -1) {
            try {
                if (this.f111249a == this.contentLength || m118606c()) {
                    if (this.transactionState != null) {
                        log.mo117454a("complete totalBytesRead: " + this.f111249a + ", bytesRead:" + j13);
                        m118604a();
                    }
                }
            } catch (IOException e11) {
                NBSTransactionState nBSTransactionState2 = this.transactionState;
                if (nBSTransactionState2 != null) {
                    nBSTransactionState2.setStatusCode(200);
                    NBSTransactionStateUtil.setErrorCodeFromException(this.transactionState, e11);
                    if (this.transactionState.getErrorCode() != -1) {
                        if (this.transactionState.getStatusCode() != 200) {
                            this.transactionState.setErrorDataInfo(e11.toString(), new HashMap(), e11.getMessage());
                        }
                    } else {
                        this.transactionState.setStatusCode(200);
                        this.transactionState.setErrorCode(905, e11.getMessage());
                    }
                    m118604a();
                }
                throw e11;
            }
        }
        return j13;
    }
}
