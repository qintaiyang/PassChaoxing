package com.networkbench.agent.impl.instrumentation.httpclient;

import com.networkbench.agent.impl.instrumentation.p411io.NBSCountingInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSContentBufferingResponseEntityImpl implements HttpEntity {

    /* renamed from: a */
    final HttpEntity f111243a;
    private NBSCountingInputStream contentStream;

    @Override // org.apache.http.HttpEntity
    public void consumeContent() throws IOException {
        this.f111243a.consumeContent();
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IllegalStateException, IOException {
        NBSCountingInputStream nBSCountingInputStream = this.contentStream;
        if (nBSCountingInputStream != null) {
            return nBSCountingInputStream;
        }
        NBSCountingInputStream nBSCountingInputStream2 = new NBSCountingInputStream(this.f111243a.getContent(), true);
        this.contentStream = nBSCountingInputStream2;
        return nBSCountingInputStream2;
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentEncoding() {
        return this.f111243a.getContentEncoding();
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f111243a.getContentLength();
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return this.f111243a.getContentType();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isChunked() {
        return this.f111243a.isChunked();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return this.f111243a.isRepeatable();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return this.f111243a.isStreaming();
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        this.f111243a.writeTo(outputStream);
    }

    public NBSContentBufferingResponseEntityImpl(HttpEntity httpEntity) {
        if (httpEntity != null) {
            this.f111243a = httpEntity;
            return;
        }
        throw new IllegalArgumentException("Missing wrapped entity");
    }
}
