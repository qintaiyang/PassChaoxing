package org.apache.commons.httpclient;

import org.apache.commons.httpclient.protocol.Protocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ProxyHost extends HttpHost {
    public ProxyHost(ProxyHost proxyHost) {
        super(proxyHost);
    }

    public ProxyHost(String str, int i11) {
        super(str, i11, Protocol.getProtocol("http"));
    }

    public ProxyHost(String str) {
        this(str, -1);
    }

    @Override // org.apache.commons.httpclient.HttpHost
    public Object clone() throws CloneNotSupportedException {
        return (ProxyHost) super.clone();
    }
}
