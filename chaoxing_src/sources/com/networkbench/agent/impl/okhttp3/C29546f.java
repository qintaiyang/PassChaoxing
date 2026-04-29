package com.networkbench.agent.impl.okhttp3;

import com.RNFetchBlob.Response.RNFetchBlobFileResp;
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
/* renamed from: com.networkbench.agent.impl.okhttp3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29546f extends RNFetchBlobFileResp {

    /* renamed from: e */
    private static final InterfaceC29242e f111534e = C29243f.m117462a();

    /* renamed from: a */
    private boolean f111535a;

    /* renamed from: b */
    private final ResponseBody f111536b;

    /* renamed from: c */
    private BufferedSource f111537c;

    /* renamed from: d */
    private NBSTransactionState f111538d;

    /* renamed from: a */
    private InterfaceC38198g1 m118852a(BufferedSource bufferedSource) {
        return new C29541a(this.f111538d, bufferedSource, this.f111535a, this.f111536b.contentLength());
    }

    public void close() throws IOException {
        this.f111536b.close();
    }

    public long contentLength() {
        ResponseBody responseBody = this.f111536b;
        if (responseBody != null) {
            return responseBody.contentLength();
        }
        return 0L;
    }

    public MediaType contentType() {
        return this.f111536b.contentType();
    }

    public BufferedSource source() {
        if (this.f111537c == null) {
            this.f111537c = C38239s0.m157770e(m118852a(this.f111536b.source()));
        }
        return this.f111537c;
    }

    public C29546f(ResponseBody responseBody, NBSTransactionState nBSTransactionState, boolean z11) {
        this.f111536b = responseBody;
        this.f111538d = nBSTransactionState;
        this.f111535a = z11;
    }
}
