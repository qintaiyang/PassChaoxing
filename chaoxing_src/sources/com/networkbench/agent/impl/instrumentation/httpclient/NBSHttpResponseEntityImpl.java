package com.networkbench.agent.impl.instrumentation.httpclient;

import com.networkbench.agent.impl.instrumentation.NBSHttpClientUtil;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.p411io.NBSCountingInputStream;
import com.networkbench.agent.impl.instrumentation.p411io.NBSCountingOutputStream;
import com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteEvent;
import com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener;
import com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListenerSource;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29709t;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.entity.HttpEntityWrapper;
import org.apache.http.message.AbstractHttpMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class NBSHttpResponseEntityImpl implements NBSStreamCompleteListener, HttpEntity {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private NBSCountingInputStream contentStream;
    private final HttpEntity impl;
    private HttpResponse response;
    private final NBSTransactionState transactionState;

    @Override // org.apache.http.HttpEntity
    public void consumeContent() throws IOException {
        try {
            this.impl.consumeContent();
        } catch (IOException e11) {
            NBSHttpClientUtil.setErrorCodeFromException(this.transactionState, e11);
            if (!this.transactionState.isComplete()) {
                this.transactionState.end();
                if (this.transactionState.isError()) {
                    this.transactionState.setErrorDataInfo("", new HashMap(), this.transactionState.getException() != null ? this.transactionState.getException() : "");
                }
                C29680ae.m119551a(new C29318c(this.transactionState));
            }
            throw e11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IllegalStateException, IOException {
        NBSCountingInputStream nBSCountingInputStream = this.contentStream;
        if (nBSCountingInputStream != null) {
            return nBSCountingInputStream;
        }
        try {
            HttpEntity httpEntity = this.impl;
            boolean zIsChunked = true;
            if (httpEntity instanceof AbstractHttpMessage) {
                Header lastHeader = ((AbstractHttpMessage) httpEntity).getLastHeader("Transfer-Encoding");
                if (lastHeader != null && "chunked".equalsIgnoreCase(lastHeader.getValue())) {
                    zIsChunked = false;
                }
            } else if (httpEntity instanceof HttpEntityWrapper) {
                zIsChunked = true ^ httpEntity.isChunked();
            }
            NBSCountingInputStream nBSCountingInputStream2 = new NBSCountingInputStream(this.impl.getContent(), zIsChunked);
            this.contentStream = nBSCountingInputStream2;
            nBSCountingInputStream2.addStreamCompleteListener(this);
            return this.contentStream;
        } catch (IOException e11) {
            NBSHttpClientUtil.setErrorCodeFromException(this.transactionState, e11);
            if (!this.transactionState.isComplete()) {
                C29709t.m120034a(new C29316a(this.transactionState.end()));
            }
            throw e11;
        }
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentEncoding() {
        return this.impl.getContentEncoding();
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.impl.getContentLength();
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return this.impl.getContentType();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isChunked() {
        return this.impl.isChunked();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return this.impl.isRepeatable();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return this.impl.isStreaming();
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        if (this.transactionState.isComplete()) {
            this.impl.writeTo(outputStream);
            return;
        }
        NBSCountingOutputStream nBSCountingOutputStream = new NBSCountingOutputStream(outputStream);
        try {
            this.impl.writeTo(nBSCountingOutputStream);
            if (this.transactionState.isComplete()) {
                return;
            }
            this.transactionState.setBytesReceived(nBSCountingOutputStream.getCount());
            m118560a(this.transactionState);
        } catch (IOException e11) {
            NBSHttpClientUtil.setErrorCodeFromException(this.transactionState, e11);
            if (!this.transactionState.isComplete()) {
                this.transactionState.setBytesReceived(nBSCountingOutputStream.getCount());
                C29709t.m120034a(new C29316a(this.transactionState.end()));
            }
            e11.printStackTrace();
            throw e11;
        }
    }

    public NBSHttpResponseEntityImpl(HttpResponse httpResponse, NBSTransactionState nBSTransactionState, long j11) {
        this.response = httpResponse;
        this.impl = httpResponse.getEntity();
        this.transactionState = nBSTransactionState;
    }

    /* renamed from: a */
    private void m118560a(NBSTransactionState nBSTransactionState) {
        try {
            if (nBSTransactionState.end() == null) {
                log.mo117461e("HttpResponseEntityWrapperImpl transactionData is null!");
                return;
            }
            if (nBSTransactionState.isError()) {
                StringBuilder sb2 = new StringBuilder();
                try {
                    InputStream content = getContent();
                    if (content instanceof NBSCountingInputStream) {
                        sb2.append(((NBSCountingInputStream) content).getBufferAsString());
                    }
                } catch (Exception e11) {
                    log.mo117460d(e11.toString());
                }
                Map<String, Object> mapResolvingResponseHeader = NBSHttpClientUtil.resolvingResponseHeader(this.response);
                mapResolvingResponseHeader.put("Content-Length", Long.valueOf(nBSTransactionState.getBytesReceived()));
                String exception = "";
                if (nBSTransactionState.getException() != null) {
                    exception = nBSTransactionState.getException();
                }
                log.mo117460d("error message:" + exception);
                nBSTransactionState.setErrorDataInfo(sb2.toString(), mapResolvingResponseHeader, exception);
            }
            C29680ae.m119551a(new C29318c(nBSTransactionState));
        } catch (Exception e12) {
            log.mo117455a("addTransactionAndErrorData", e12);
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener
    public void streamComplete(NBSStreamCompleteEvent nBSStreamCompleteEvent) {
        ((NBSStreamCompleteListenerSource) nBSStreamCompleteEvent.getSource()).removeStreamCompleteListener(this);
        InterfaceC29242e interfaceC29242e = log;
        interfaceC29242e.mo117459c("streamComplete");
        if (!this.transactionState.isComplete()) {
            interfaceC29242e.mo117459c("transaction not complete");
            this.transactionState.setBytesReceived(nBSStreamCompleteEvent.getBytes());
            m118560a(this.transactionState);
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener
    public void streamError(NBSStreamCompleteEvent nBSStreamCompleteEvent) {
        ((NBSStreamCompleteListenerSource) nBSStreamCompleteEvent.getSource()).removeStreamCompleteListener(this);
        NBSHttpClientUtil.setErrorCodeFromException(this.transactionState, nBSStreamCompleteEvent.getException());
        if (!this.transactionState.isComplete()) {
            this.transactionState.setBytesReceived(nBSStreamCompleteEvent.getBytes());
        }
    }
}
