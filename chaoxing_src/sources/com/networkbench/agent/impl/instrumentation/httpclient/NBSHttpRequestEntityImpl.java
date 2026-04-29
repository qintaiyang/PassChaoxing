package com.networkbench.agent.impl.instrumentation.httpclient;

import com.networkbench.agent.impl.instrumentation.NBSHttpClientUtil;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.p411io.NBSCountingInputStream;
import com.networkbench.agent.impl.instrumentation.p411io.NBSCountingOutputStream;
import com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteEvent;
import com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener;
import com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListenerSource;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.util.C29709t;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class NBSHttpRequestEntityImpl implements NBSStreamCompleteListener, HttpEntity {
    private final HttpEntity impl;
    private final NBSTransactionState transactionState;

    @Override // org.apache.http.HttpEntity
    public void consumeContent() throws IOException {
        try {
            this.impl.consumeContent();
        } catch (IOException e11) {
            NBSHttpClientUtil.setErrorCodeFromException(this.transactionState, e11);
            if (!this.transactionState.isComplete()) {
                C29709t.m120034a(new C29316a(this.transactionState.end()));
            }
            throw e11;
        }
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IllegalStateException, IOException {
        try {
            if (this.transactionState.isSent()) {
                return this.impl.getContent();
            }
            NBSCountingInputStream nBSCountingInputStream = new NBSCountingInputStream(this.impl.getContent());
            nBSCountingInputStream.addStreamCompleteListener(this);
            return nBSCountingInputStream;
        } catch (IOException e11) {
            NBSHttpClientUtil.setErrorCodeFromException(this.transactionState, e11);
            if (!this.transactionState.isComplete()) {
                C29709t.m120034a(new C29316a(this.transactionState.end()));
            }
            throw e11;
        } catch (IllegalStateException e12) {
            NBSHttpClientUtil.setErrorCodeFromException(this.transactionState, e12);
            if (!this.transactionState.isComplete()) {
                C29709t.m120034a(new C29316a(this.transactionState.end()));
            }
            throw e12;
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
        try {
            if (this.transactionState.isSent()) {
                this.impl.writeTo(outputStream);
                return;
            }
            NBSCountingOutputStream nBSCountingOutputStream = new NBSCountingOutputStream(outputStream);
            this.impl.writeTo(nBSCountingOutputStream);
            this.transactionState.setBytesSent(nBSCountingOutputStream.getCount());
        } catch (IOException e11) {
            NBSHttpClientUtil.setErrorCodeFromException(this.transactionState, e11);
            if (!this.transactionState.isComplete()) {
                C29709t.m120034a(new C29316a(this.transactionState.end()));
            }
            throw e11;
        }
    }

    public NBSHttpRequestEntityImpl(HttpEntity httpEntity, NBSTransactionState nBSTransactionState) {
        this.impl = httpEntity;
        this.transactionState = nBSTransactionState;
    }

    @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener
    public void streamComplete(NBSStreamCompleteEvent nBSStreamCompleteEvent) {
        ((NBSStreamCompleteListenerSource) nBSStreamCompleteEvent.getSource()).removeStreamCompleteListener(this);
        this.transactionState.setBytesSent(nBSStreamCompleteEvent.getBytes());
    }

    @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener
    public void streamError(NBSStreamCompleteEvent nBSStreamCompleteEvent) {
        ((NBSStreamCompleteListenerSource) nBSStreamCompleteEvent.getSource()).removeStreamCompleteListener(this);
        NBSHttpClientUtil.setErrorCodeFromException(this.transactionState, nBSStreamCompleteEvent.getException());
        if (!this.transactionState.isComplete()) {
            this.transactionState.setBytesSent(nBSStreamCompleteEvent.getBytes());
            C29709t.m120034a(new C29316a(this.transactionState.end()));
        }
    }
}
