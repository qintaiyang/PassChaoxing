package org.apache.commons.httpclient.protocol;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.Socket;
import org.apache.commons.httpclient.params.HttpConnectionParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DefaultProtocolSocketFactory implements ProtocolSocketFactory {
    private static final DefaultProtocolSocketFactory factory = new DefaultProtocolSocketFactory();

    @Override // org.apache.commons.httpclient.protocol.ProtocolSocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) throws IOException {
        return new Socket(str, i11, inetAddress, i12);
    }

    public static DefaultProtocolSocketFactory getSocketFactory() {
        return factory;
    }

    @Override // org.apache.commons.httpclient.protocol.ProtocolSocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12, HttpConnectionParams httpConnectionParams) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IOException, IllegalArgumentException, InvocationTargetException {
        if (httpConnectionParams == null) {
            throw new IllegalArgumentException("Parameters may not be null");
        }
        int connectionTimeout = httpConnectionParams.getConnectionTimeout();
        if (connectionTimeout == 0) {
            return createSocket(str, i11, inetAddress, i12);
        }
        Socket socketCreateSocket = ReflectionSocketFactory.createSocket("javax.net.SocketFactory", str, i11, inetAddress, i12, connectionTimeout);
        return socketCreateSocket == null ? ControllerThreadSocketFactory.createSocket(this, str, i11, inetAddress, i12, connectionTimeout) : socketCreateSocket;
    }

    public boolean equals(Object obj) {
        return obj != null && obj.getClass().equals(getClass());
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    @Override // org.apache.commons.httpclient.protocol.ProtocolSocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        return new Socket(str, i11);
    }
}
