package org.apache.http;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class HttpVersion extends ProtocolVersion implements Serializable {
    public static final String HTTP = "HTTP";
    public static final HttpVersion HTTP_0_9 = new HttpVersion(0, 9);
    public static final HttpVersion HTTP_1_0 = new HttpVersion(1, 0);
    public static final HttpVersion HTTP_1_1 = new HttpVersion(1, 1);
    private static final long serialVersionUID = -5856653513894415344L;

    public HttpVersion(int i11, int i12) {
        super(HTTP, i11, i12);
    }

    @Override // org.apache.http.ProtocolVersion
    public ProtocolVersion forVersion(int i11, int i12) {
        if (i11 == this.major && i12 == this.minor) {
            return this;
        }
        if (i11 == 1) {
            if (i12 == 0) {
                return HTTP_1_0;
            }
            if (i12 == 1) {
                return HTTP_1_1;
            }
        }
        return (i11 == 0 && i12 == 9) ? HTTP_0_9 : new HttpVersion(i11, i12);
    }
}
