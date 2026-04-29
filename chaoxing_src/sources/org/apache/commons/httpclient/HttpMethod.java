package org.apache.commons.httpclient;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.httpclient.auth.AuthState;
import org.apache.commons.httpclient.params.HttpMethodParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface HttpMethod {
    void abort();

    void addRequestHeader(String str, String str2);

    void addRequestHeader(Header header);

    void addResponseFooter(Header header);

    int execute(HttpState httpState, HttpConnection httpConnection) throws IOException;

    boolean getDoAuthentication();

    boolean getFollowRedirects();

    AuthState getHostAuthState();

    HostConfiguration getHostConfiguration();

    String getName();

    HttpMethodParams getParams();

    String getPath();

    AuthState getProxyAuthState();

    String getQueryString();

    Header getRequestHeader(String str);

    Header[] getRequestHeaders();

    Header[] getRequestHeaders(String str);

    byte[] getResponseBody() throws IOException;

    InputStream getResponseBodyAsStream() throws IOException;

    String getResponseBodyAsString() throws IOException;

    Header getResponseFooter(String str);

    Header[] getResponseFooters();

    Header getResponseHeader(String str);

    Header[] getResponseHeaders();

    Header[] getResponseHeaders(String str);

    int getStatusCode();

    StatusLine getStatusLine();

    String getStatusText();

    URI getURI() throws URIException;

    boolean hasBeenUsed();

    boolean isRequestSent();

    boolean isStrictMode();

    void recycle();

    void releaseConnection();

    void removeRequestHeader(String str);

    void removeRequestHeader(Header header);

    void setDoAuthentication(boolean z11);

    void setFollowRedirects(boolean z11);

    void setParams(HttpMethodParams httpMethodParams);

    void setPath(String str);

    void setQueryString(String str);

    void setQueryString(NameValuePair[] nameValuePairArr);

    void setRequestHeader(String str, String str2);

    void setRequestHeader(Header header);

    void setStrictMode(boolean z11);

    void setURI(URI uri) throws URIException;

    boolean validate();
}
