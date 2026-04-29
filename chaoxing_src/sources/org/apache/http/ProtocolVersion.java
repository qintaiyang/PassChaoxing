package org.apache.http;

import java.io.Serializable;
import org.apache.http.util.CharArrayBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ProtocolVersion implements Serializable, Cloneable {
    private static final long serialVersionUID = 8950662842175091068L;
    protected final int major;
    protected final int minor;
    protected final String protocol;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProtocolVersion)) {
            return false;
        }
        ProtocolVersion protocolVersion = (ProtocolVersion) obj;
        return this.protocol.equals(protocolVersion.protocol) && this.major == protocolVersion.major && this.minor == protocolVersion.minor;
    }

    public int compareToVersion(ProtocolVersion protocolVersion) {
        if (protocolVersion == null) {
            throw new IllegalArgumentException("Protocol version must not be null.");
        }
        if (this.protocol.equals(protocolVersion.protocol)) {
            int major = getMajor() - protocolVersion.getMajor();
            return major == 0 ? getMinor() - protocolVersion.getMinor() : major;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Versions for different protocols cannot be compared. ");
        stringBuffer.append(this);
        stringBuffer.append(" ");
        stringBuffer.append(protocolVersion);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public ProtocolVersion forVersion(int i11, int i12) {
        return (i11 == this.major && i12 == this.minor) ? this : new ProtocolVersion(this.protocol, i11, i12);
    }

    public final int getMajor() {
        return this.major;
    }

    public final int getMinor() {
        return this.minor;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final int hashCode() {
        return (this.protocol.hashCode() ^ (this.major * 100000)) ^ this.minor;
    }

    public boolean isComparable(ProtocolVersion protocolVersion) {
        return protocolVersion != null && this.protocol.equals(protocolVersion.protocol);
    }

    public String toString() {
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(16);
        charArrayBuffer.append(this.protocol);
        charArrayBuffer.append('/');
        charArrayBuffer.append(Integer.toString(this.major));
        charArrayBuffer.append('.');
        charArrayBuffer.append(Integer.toString(this.minor));
        return charArrayBuffer.toString();
    }

    public ProtocolVersion(String str, int i11, int i12) {
        if (str != null) {
            if (i11 >= 0) {
                if (i12 >= 0) {
                    this.protocol = str;
                    this.major = i11;
                    this.minor = i12;
                    return;
                }
                throw new IllegalArgumentException("Protocol minor version number may not be negative");
            }
            throw new IllegalArgumentException("Protocol major version number must not be negative.");
        }
        throw new IllegalArgumentException("Protocol name must not be null.");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public final boolean greaterEquals(ProtocolVersion protocolVersion) {
        if (isComparable(protocolVersion) && compareToVersion(protocolVersion) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean lessEquals(ProtocolVersion protocolVersion) {
        if (isComparable(protocolVersion) && compareToVersion(protocolVersion) <= 0) {
            return true;
        }
        return false;
    }
}
