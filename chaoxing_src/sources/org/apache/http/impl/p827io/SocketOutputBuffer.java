package org.apache.http.impl.p827io;

import java.io.IOException;
import java.net.Socket;
import org.apache.http.params.HttpParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SocketOutputBuffer extends AbstractSessionOutputBuffer {
    public SocketOutputBuffer(Socket socket, int i11, HttpParams httpParams) throws IOException {
        if (socket != null) {
            i11 = i11 < 0 ? socket.getSendBufferSize() : i11;
            init(socket.getOutputStream(), i11 < 1024 ? 1024 : i11, httpParams);
            return;
        }
        throw new IllegalArgumentException("Socket may not be null");
    }
}
