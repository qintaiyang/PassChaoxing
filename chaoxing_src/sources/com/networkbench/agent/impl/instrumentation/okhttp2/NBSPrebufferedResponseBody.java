package com.networkbench.agent.impl.instrumentation.okhttp2;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.ResponseBody;
import java.io.IOException;
import okio.BufferedSource;
import okio.C38239s0;
import okio.InterfaceC38198g1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSPrebufferedResponseBody extends ResponseBody {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private final ResponseBody impl;
    private boolean isContentRange;
    private BufferedSource source;
    private NBSTransactionState transactionState;

    /* renamed from: a */
    private InterfaceC38198g1 m118616a(BufferedSource bufferedSource) {
        long jContentLength;
        try {
            jContentLength = this.impl.contentLength();
        } catch (Throwable th2) {
            log.mo117461e("ok2 getContentLength error:" + th2);
            jContentLength = 0;
        }
        return new NBSOk2BufferedSource(this.transactionState, bufferedSource, this.isContentRange, jContentLength);
    }

    public void close() throws IOException {
        this.impl.close();
    }

    public long contentLength() throws IOException {
        return this.impl.contentLength();
    }

    public MediaType contentType() {
        return this.impl.contentType();
    }

    public BufferedSource source() throws IOException {
        if (this.source == null) {
            this.source = C38239s0.m157770e(m118616a(this.impl.source()));
        }
        return this.source;
    }

    public NBSPrebufferedResponseBody(ResponseBody responseBody, NBSTransactionState nBSTransactionState, boolean z11) {
        this.impl = responseBody;
        this.transactionState = nBSTransactionState;
        this.isContentRange = z11;
    }
}
