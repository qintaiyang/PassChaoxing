package com.networkbench.agent.impl.socket;

import com.networkbench.agent.impl.data.C29291l;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.C29709t;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PlainSocketImpl;
import java.net.SocketAddress;
import java.net.SocketException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29637f extends PlainSocketImpl implements InterfaceC29644m {

    /* renamed from: c */
    private static final InterfaceC29242e f111971c = C29243f.m117462a();

    /* renamed from: a */
    private int f111972a;

    /* renamed from: b */
    private boolean f111973b;

    /* renamed from: d */
    private C29641j f111974d = new C29641j();

    public final void connect(String str, int i11) throws IOException {
        if (C29706q.m119983a(i11)) {
            f111971c.mo117454a("connect(String host, int port) port:" + i11 + ", is not http/https");
            super.connect(str, i11);
            return;
        }
        C29291l c29291l = new C29291l();
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                c29291l.m117862b(str);
                c29291l.m117861b(i11);
                super.connect(str, i11);
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                this.f111972a = iCurrentTimeMillis;
                c29291l.m117865c(iCurrentTimeMillis);
            } catch (IOException e11) {
                c29291l.m117857a(-1);
                c29291l.mo117691d(e11.getMessage());
                throw e11;
            }
        } finally {
            if (c29291l.m117868d() != null && !C29709t.m120051d(c29291l.m117868d())) {
                Harvest.addSocketDatasInfo(c29291l);
            }
        }
    }

    @Override // com.networkbench.agent.impl.socket.InterfaceC29644m
    /* renamed from: a */
    public void mo119154a(NBSTransactionState nBSTransactionState) {
        this.f111974d.m119172a(nBSTransactionState);
    }

    public final void close() throws IOException {
        super.close();
    }

    public final InputStream getInputStream() throws IOException {
        try {
            InputStream inputStream = super.getInputStream();
            if (inputStream == null) {
                return null;
            }
            f111971c.mo117454a("CustomPlainSocketImpl getInputStream time:" + System.currentTimeMillis());
            if (inputStream instanceof C29640i) {
                return inputStream;
            }
            this.f111974d.m119174a(false);
            return new C29640i(this.f111974d, inputStream);
        } catch (Throwable th2) {
            f111971c.mo117454a("getInputStream error:" + th2.getMessage());
            return super.getInputStream();
        }
    }

    public final Object getOption(int i11) throws SocketException {
        return super.getOption(i11);
    }

    public final OutputStream getOutputStream() throws IOException {
        try {
            OutputStream outputStream = super.getOutputStream();
            if (outputStream == null) {
                return null;
            }
            f111971c.mo117454a("customplainSocketImpl getOutputStream time:" + System.currentTimeMillis());
            if (outputStream instanceof C29639h) {
                return outputStream;
            }
            return new C29639h(this.f111974d, outputStream);
        } catch (IOException e11) {
            f111971c.mo117454a("getOutputStream error:" + e11.getMessage());
            return super.getOutputStream();
        }
    }

    public final void setOption(int i11, Object obj) throws SocketException {
        super.setOption(i11, obj);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [byte[], java.io.Serializable] */
    public final void connect(InetAddress inetAddress, int i11) throws IOException {
        if (!Harvest.isHttp_network_enabled()) {
            super.connect(inetAddress, i11);
            return;
        }
        if (C29706q.m119983a(i11)) {
            f111971c.mo117454a("connect(InetAddress ipAddr, int port) port:" + i11 + ", is not http/https");
            super.connect(inetAddress, i11);
            return;
        }
        C29291l c29291l = new C29291l();
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                c29291l.m117858a(C29706q.m119979a(inetAddress));
                c29291l.m117862b(C29706q.m119984b(inetAddress.getAddress()));
                c29291l.m117861b(i11);
                super.connect(inetAddress, i11);
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                this.f111972a = iCurrentTimeMillis;
                c29291l.m117865c(iCurrentTimeMillis);
            } catch (IOException e11) {
                c29291l.m117857a(-1);
                c29291l.mo117691d(e11.getMessage());
                throw e11;
            }
        } finally {
            if (c29291l.m117868d() != null && !C29709t.m120051d(c29291l.m117868d())) {
                Harvest.addSocketDatasInfo(c29291l);
            }
        }
    }

    public final void connect(SocketAddress socketAddress, int i11) throws IOException {
        String strM119979a;
        String strM119984b = "";
        if (!Harvest.isHttp_network_enabled()) {
            super.connect(socketAddress, i11);
            return;
        }
        try {
            if (!(socketAddress instanceof InetSocketAddress)) {
                strM119979a = "";
            } else {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
                strM119979a = C29706q.m119979a(inetSocketAddress);
                try {
                    strM119984b = C29706q.m119984b(inetSocketAddress.getAddress());
                } catch (IOException e11) {
                    e = e11;
                    C29709t.m120036a(strM119984b, this.f111973b, strM119979a, e);
                    return;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            super.connect(socketAddress, i11);
            f111971c.mo117454a("connect end time: " + System.currentTimeMillis());
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            this.f111972a = iCurrentTimeMillis;
            this.f111974d.m119170a(iCurrentTimeMillis);
            C29709t.m120035a(strM119984b, strM119979a, this.f111972a, this.port, false);
            this.f111974d.m119173a(strM119979a);
        } catch (IOException e12) {
            e = e12;
            strM119979a = "";
        }
    }
}
