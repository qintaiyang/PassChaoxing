package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.util.CharArrayBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BasicRequestLine implements RequestLine, Cloneable, Serializable {
    private static final long serialVersionUID = 2810581718468737193L;
    private final String method;
    private final ProtocolVersion protoversion;
    private final String uri;

    @Override // org.apache.http.RequestLine
    public String getMethod() {
        return this.method;
    }

    @Override // org.apache.http.RequestLine
    public ProtocolVersion getProtocolVersion() {
        return this.protoversion;
    }

    @Override // org.apache.http.RequestLine
    public String getUri() {
        return this.uri;
    }

    public String toString() {
        return BasicLineFormatter.DEFAULT.formatRequestLine((CharArrayBuffer) null, this).toString();
    }

    public BasicRequestLine(String str, String str2, ProtocolVersion protocolVersion) {
        if (str != null) {
            if (str2 != null) {
                if (protocolVersion != null) {
                    this.method = str;
                    this.uri = str2;
                    this.protoversion = protocolVersion;
                    return;
                }
                throw new IllegalArgumentException("Protocol version must not be null.");
            }
            throw new IllegalArgumentException("URI must not be null.");
        }
        throw new IllegalArgumentException("Method must not be null.");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
