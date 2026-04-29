package com.networkbench.agent.impl.socket;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.util.C29705p;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImplWrapper;
import org.apache.harmony.xnet.provider.jsse.SSLParametersImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29635d extends OpenSSLSocketImplWrapper implements InterfaceC29644m {

    /* renamed from: a */
    private int f111965a;

    /* renamed from: b */
    private String f111966b;

    /* renamed from: c */
    private C29641j f111967c;

    public final synchronized void close() throws IOException {
        super.close();
    }

    @Override // com.networkbench.agent.impl.socket.InterfaceC29644m
    /* renamed from: a */
    public void mo119154a(NBSTransactionState nBSTransactionState) {
        this.f111967c.m119172a(nBSTransactionState);
    }

    public C29635d(Socket socket, String str, int i11, boolean z11, SSLParametersImpl sSLParametersImpl) throws IOException {
        super(socket, str, i11, z11, sSLParametersImpl);
        this.f111967c = new C29641j();
        this.f111965a = 0;
        this.f111966b = str;
    }

    public final InputStream getInputStream() throws IOException {
        try {
            InputStream inputStream = super.getInputStream();
            if (inputStream == null) {
                return null;
            }
            C29705p.f112214B.mo117454a("CustomOpenSSLSocketImplOldWrapper getInputStream time:" + System.currentTimeMillis());
            if (inputStream instanceof C29640i) {
                return inputStream;
            }
            this.f111967c.m119174a(false);
            return new C29640i(this.f111967c, inputStream);
        } catch (Throwable th2) {
            C29705p.f112214B.mo117454a("getInputStream error:" + th2.getMessage());
            return super.getInputStream();
        }
    }

    public final OutputStream getOutputStream() throws IOException {
        try {
            OutputStream outputStream = super.getOutputStream();
            if (outputStream == null) {
                return null;
            }
            C29705p.f112214B.mo117454a("CustomOpenSSLSocketImplOldWrapper getOutputStream time:" + System.currentTimeMillis());
            if (outputStream instanceof C29639h) {
                return outputStream;
            }
            return new C29639h(this.f111967c, outputStream);
        } catch (IOException e11) {
            C29705p.f112214B.mo117454a("getOutputStream error:" + e11.getMessage());
            return super.getOutputStream();
        }
    }

    public final void startHandshake() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.startHandshake();
        int iCurrentTimeMillis = this.f111965a + ((int) (System.currentTimeMillis() - jCurrentTimeMillis));
        this.f111965a = iCurrentTimeMillis;
        C29649r.m119219a(this.f111966b, iCurrentTimeMillis);
        this.f111967c.m119173a(this.f111966b);
    }
}
