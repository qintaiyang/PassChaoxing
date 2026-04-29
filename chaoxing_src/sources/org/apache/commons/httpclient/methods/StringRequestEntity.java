package org.apache.commons.httpclient.methods;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import org.apache.commons.httpclient.HeaderElement;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.http.protocol.HTTP;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class StringRequestEntity implements RequestEntity {
    private String charset;
    private byte[] content;
    private String contentType;

    public StringRequestEntity(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The content cannot be null");
        }
        this.contentType = null;
        this.charset = null;
        this.content = str.getBytes();
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public boolean isRepeatable() {
        return true;
    }

    public String getCharset() {
        return this.charset;
    }

    public String getContent() {
        String str = this.charset;
        if (str == null) {
            return new String(this.content);
        }
        try {
            return new String(this.content, str);
        } catch (UnsupportedEncodingException unused) {
            return new String(this.content);
        }
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public long getContentLength() {
        return this.content.length;
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public String getContentType() {
        return this.contentType;
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public void writeRequest(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("Output stream may not be null");
        }
        outputStream.write(this.content);
        outputStream.flush();
    }

    public StringRequestEntity(String str, String str2, String str3) throws UnsupportedEncodingException {
        if (str != null) {
            this.contentType = str2;
            this.charset = str3;
            if (str2 != null) {
                HeaderElement[] elements = HeaderElement.parseElements(str2);
                NameValuePair parameterByName = null;
                for (int i11 = 0; i11 < elements.length && (parameterByName = elements[i11].getParameterByName("charset")) == null; i11++) {
                }
                if (str3 == null && parameterByName != null) {
                    this.charset = parameterByName.getValue();
                } else if (str3 != null && parameterByName == null) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(str2);
                    stringBuffer.append(HTTP.CHARSET_PARAM);
                    stringBuffer.append(str3);
                    this.contentType = stringBuffer.toString();
                }
            }
            String str4 = this.charset;
            if (str4 != null) {
                this.content = str.getBytes(str4);
                return;
            } else {
                this.content = str.getBytes();
                return;
            }
        }
        throw new IllegalArgumentException("The content cannot be null");
    }
}
