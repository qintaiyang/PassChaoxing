package org.apache.commons.httpclient.protocol;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import org.apache.commons.httpclient.params.HttpConnectionParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface ProtocolSocketFactory {
    Socket createSocket(String str, int i11) throws IOException;

    Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) throws IOException;

    Socket createSocket(String str, int i11, InetAddress inetAddress, int i12, HttpConnectionParams httpConnectionParams) throws IOException;
}
