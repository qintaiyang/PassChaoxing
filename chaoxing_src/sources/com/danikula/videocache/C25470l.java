package com.danikula.videocache;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25470l extends ProxySelector {

    /* renamed from: d */
    public static final List<Proxy> f97059d = Collections.singletonList(Proxy.NO_PROXY);

    /* renamed from: a */
    public final ProxySelector f97060a;

    /* renamed from: b */
    public final String f97061b;

    /* renamed from: c */
    public final int f97062c;

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f97060a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return (this.f97061b.equals(uri.getHost()) && this.f97062c == uri.getPort()) ? f97059d : this.f97060a.select(uri);
    }

    public C25470l(ProxySelector proxySelector, String str, int i11) {
        this.f97060a = (ProxySelector) C25472n.m104208d(proxySelector);
        this.f97061b = (String) C25472n.m104208d(str);
        this.f97062c = i11;
    }

    /* renamed from: a */
    public static void m104197a(String str, int i11) {
        ProxySelector.setDefault(new C25470l(ProxySelector.getDefault(), str, i11));
    }
}
