package org.apache.http;

import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface HttpResponse extends HttpMessage {
    HttpEntity getEntity();

    Locale getLocale();

    StatusLine getStatusLine();

    void setEntity(HttpEntity httpEntity);

    void setLocale(Locale locale);

    void setReasonPhrase(String str) throws IllegalStateException;

    void setStatusCode(int i11) throws IllegalStateException;

    void setStatusLine(ProtocolVersion protocolVersion, int i11);

    void setStatusLine(ProtocolVersion protocolVersion, int i11, String str);

    void setStatusLine(StatusLine statusLine);
}
