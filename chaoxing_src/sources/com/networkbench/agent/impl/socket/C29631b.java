package com.networkbench.agent.impl.socket;

import com.android.org.conscrypt.OpenSSLSocketImpl;
import com.android.org.conscrypt.SSLParametersImpl;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29631b extends OpenSSLSocketImpl implements InterfaceC29644m {

    /* renamed from: a */
    private int f111923a;

    /* renamed from: b */
    private String f111924b;

    /* renamed from: c */
    private C29641j f111925c;

    public C29631b(SSLParametersImpl sSLParametersImpl) {
        super(sSLParametersImpl);
        this.f111925c = new C29641j();
    }

    @Override // com.networkbench.agent.impl.socket.InterfaceC29644m
    /* renamed from: a */
    public void mo119154a(NBSTransactionState nBSTransactionState) {
        this.f111925c.m119172a(nBSTransactionState);
    }

    public C29631b(String str, int i11, SSLParametersImpl sSLParametersImpl) {
        super(str, i11, sSLParametersImpl);
        this.f111925c = new C29641j();
        this.f111924b = str;
    }

    public final InputStream getInputStream() throws IOException {
        try {
            InputStream inputStream = super.getInputStream();
            if (inputStream == null) {
                return null;
            }
            C29705p.f112214B.mo117454a("CustomOpenSSLSocketImpl getInputStream time:" + System.currentTimeMillis());
            if (inputStream instanceof C29640i) {
                return inputStream;
            }
            this.f111925c.m119174a(false);
            return new C29640i(this.f111925c, inputStream);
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
            C29705p.f112214B.mo117454a("CustomOpenSSLSocketImpl getOutputStream time:" + System.currentTimeMillis());
            if (outputStream instanceof C29639h) {
                return outputStream;
            }
            return new C29639h(this.f111925c, outputStream);
        } catch (IOException e11) {
            C29705p.f112214B.mo117454a("getOutputStream error:" + e11.getMessage());
            return super.getOutputStream();
        }
    }

    public final void startHandshake() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.startHandshake();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
        this.f111923a = iCurrentTimeMillis;
        C29649r.m119219a(this.f111924b, iCurrentTimeMillis);
        this.f111925c.m119173a(this.f111924b);
    }

    public C29631b(InetAddress inetAddress, int i11, SSLParametersImpl sSLParametersImpl) {
        super(inetAddress, i11, sSLParametersImpl);
        this.f111925c = new C29641j();
        this.f111924b = C29706q.m119979a(inetAddress);
    }

    public C29631b(String str, int i11, InetAddress inetAddress, int i12, SSLParametersImpl sSLParametersImpl) {
        super(str, i11, inetAddress, i12, sSLParametersImpl);
        this.f111925c = new C29641j();
        this.f111924b = str;
    }

    public C29631b(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12, SSLParametersImpl sSLParametersImpl) {
        super(inetAddress, i11, inetAddress2, i12, sSLParametersImpl);
        this.f111925c = new C29641j();
        this.f111924b = C29706q.m119979a(inetAddress);
    }
}
