package com.networkbench.agent.impl.okhttp3;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.C38239s0;
import okio.InterfaceC38198g1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.okhttp3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29545e extends ResponseBody {

    /* renamed from: e */
    private static final InterfaceC29242e f111529e = C29243f.m117462a();

    /* renamed from: a */
    private boolean f111530a;

    /* renamed from: b */
    private final ResponseBody f111531b;

    /* renamed from: c */
    private BufferedSource f111532c;

    /* renamed from: d */
    private NBSTransactionState f111533d;

    /* renamed from: a */
    private InterfaceC38198g1 m118851a(BufferedSource bufferedSource) {
        return new C29541a(this.f111533d, bufferedSource, this.f111530a, this.f111531b.contentLength());
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f111531b.close();
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        ResponseBody responseBody = this.f111531b;
        if (responseBody != null) {
            return responseBody.contentLength();
        }
        return 0L;
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        return this.f111531b.contentType();
    }

    @Override // okhttp3.ResponseBody
    public BufferedSource source() {
        if (this.f111532c == null) {
            this.f111532c = C38239s0.m157770e(m118851a(this.f111531b.source()));
        }
        return this.f111532c;
    }

    public C29545e(ResponseBody responseBody, NBSTransactionState nBSTransactionState, boolean z11) {
        this.f111531b = responseBody;
        this.f111533d = nBSTransactionState;
        this.f111530a = z11;
    }
}
