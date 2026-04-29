package com.networkbench.agent.impl.socket;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl;
import org.apache.harmony.xnet.provider.jsse.SSLParametersImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29634c extends OpenSSLSocketImpl implements InterfaceC29644m {

    /* renamed from: a */
    private int f111962a;

    /* renamed from: b */
    private String f111963b;

    /* renamed from: c */
    private C29641j f111964c;

    public C29634c(SSLParametersImpl sSLParametersImpl) {
        super(sSLParametersImpl);
        this.f111964c = new C29641j();
    }

    @Override // com.networkbench.agent.impl.socket.InterfaceC29644m
    /* renamed from: a */
    public void mo119154a(NBSTransactionState nBSTransactionState) {
        this.f111964c.m119172a(nBSTransactionState);
    }

    public C29634c(String str, int i11, SSLParametersImpl sSLParametersImpl) {
        super(str, i11, sSLParametersImpl);
        this.f111964c = new C29641j();
        this.f111963b = str;
    }

    public final InputStream getInputStream() throws IOException {
        try {
            InputStream inputStream = super.getInputStream();
            if (inputStream == null) {
                return null;
            }
            C29705p.f112214B.mo117454a("CustomOpenSSLSocketImplOld getInputStream time:" + System.currentTimeMillis());
            if (inputStream instanceof C29640i) {
                return inputStream;
            }
            this.f111964c.m119174a(false);
            return new C29640i(this.f111964c, inputStream);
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
            C29705p.f112214B.mo117454a("CustomOpenSSLSocketImplOld getOutputStream time:" + System.currentTimeMillis());
            if (outputStream instanceof C29639h) {
                return outputStream;
            }
            return new C29639h(this.f111964c, outputStream);
        } catch (IOException e11) {
            C29705p.f112214B.mo117454a("getOutputStream error:" + e11.getMessage());
            return super.getOutputStream();
        }
    }

    public final void startHandshake() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.startHandshake();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
        this.f111962a = iCurrentTimeMillis;
        C29649r.m119219a(this.f111963b, iCurrentTimeMillis);
        this.f111964c.m119173a(this.f111963b);
    }

    public C29634c(InetAddress inetAddress, int i11, SSLParametersImpl sSLParametersImpl) {
        super(inetAddress, i11, sSLParametersImpl);
        this.f111964c = new C29641j();
        this.f111963b = C29706q.m119979a(inetAddress);
    }

    public C29634c(String str, int i11, InetAddress inetAddress, int i12, SSLParametersImpl sSLParametersImpl) {
        super(str, i11, inetAddress, i12, sSLParametersImpl);
        this.f111964c = new C29641j();
        this.f111963b = str;
    }

    public C29634c(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12, SSLParametersImpl sSLParametersImpl) {
        super(inetAddress, i11, inetAddress2, i12, sSLParametersImpl);
        this.f111964c = new C29641j();
        this.f111963b = C29706q.m119979a(inetAddress);
    }
}
