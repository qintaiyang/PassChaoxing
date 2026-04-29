package com.rongkecloud.android.http.mime;

import com.rongkecloud.android.http.mime.content.ContentBody;
import org.apache.http.protocol.HTTP;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FormBodyPart {
    private final ContentBody body;
    private final Header header;
    private final String name;

    public void addField(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Field name may not be null");
        }
        this.header.addField(new MinimalField(str, str2));
    }

    public void generateContentDisp(ContentBody contentBody) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("form-data; name=\"");
        sb2.append(getName());
        sb2.append("\"");
        if (contentBody.getFilename() != null) {
            sb2.append("; filename=\"");
            sb2.append(contentBody.getFilename());
            sb2.append("\"");
        }
        addField("Content-Disposition", sb2.toString());
    }

    public void generateContentType(ContentBody contentBody) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(contentBody.getMimeType());
        if (contentBody.getCharset() != null) {
            sb2.append(HTTP.CHARSET_PARAM);
            sb2.append(contentBody.getCharset());
        }
        addField("Content-Type", sb2.toString());
    }

    public void generateTransferEncoding(ContentBody contentBody) {
        addField("Content-Transfer-Encoding", contentBody.getTransferEncoding());
    }

    public ContentBody getBody() {
        return this.body;
    }

    public Header getHeader() {
        return this.header;
    }

    public String getName() {
        return this.name;
    }

    public FormBodyPart(String str, ContentBody contentBody) {
        if (str != null) {
            if (contentBody != null) {
                this.name = str;
                this.body = contentBody;
                this.header = new Header();
                generateContentDisp(contentBody);
                generateContentType(contentBody);
                generateTransferEncoding(contentBody);
                return;
            }
            throw new IllegalArgumentException("Body may not be null");
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
