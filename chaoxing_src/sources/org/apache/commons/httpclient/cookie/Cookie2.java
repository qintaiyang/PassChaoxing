package org.apache.commons.httpclient.cookie;

import java.util.Date;
import org.apache.commons.httpclient.Cookie;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Cookie2 extends Cookie {
    public static final String COMMENT = "comment";
    public static final String COMMENTURL = "commenturl";
    public static final String DISCARD = "discard";
    public static final String DOMAIN = "domain";
    public static final String MAXAGE = "max-age";
    public static final String PATH = "path";
    public static final String PORT = "port";
    public static final String SECURE = "secure";
    public static final String VERSION = "version";
    private String cookieCommentURL;
    private int[] cookiePorts;
    private boolean discard;
    private boolean hasPortAttribute;
    private boolean hasVersionAttribute;
    private boolean isPortAttributeBlank;

    public Cookie2() {
        super((String) null, "noname", (String) null, (String) null, (Date) null, false);
        this.discard = false;
        this.hasPortAttribute = false;
        this.isPortAttributeBlank = false;
        this.hasVersionAttribute = false;
    }

    public String getCommentURL() {
        return this.cookieCommentURL;
    }

    public int[] getPorts() {
        return this.cookiePorts;
    }

    public boolean isPortAttributeBlank() {
        return this.isPortAttributeBlank;
    }

    public boolean isPortAttributeSpecified() {
        return this.hasPortAttribute;
    }

    public boolean isVersionAttributeSpecified() {
        return this.hasVersionAttribute;
    }

    public void setCommentURL(String str) {
        this.cookieCommentURL = str;
    }

    public void setDiscard(boolean z11) {
        this.discard = z11;
    }

    public void setPortAttributeBlank(boolean z11) {
        this.isPortAttributeBlank = z11;
    }

    public void setPortAttributeSpecified(boolean z11) {
        this.hasPortAttribute = z11;
    }

    public void setPorts(int[] iArr) {
        this.cookiePorts = iArr;
    }

    public void setVersionAttributeSpecified(boolean z11) {
        this.hasVersionAttribute = z11;
    }

    @Override // org.apache.commons.httpclient.Cookie
    public String toExternalForm() {
        return CookiePolicy.getCookieSpec(CookiePolicy.RFC_2965).formatCookie(this);
    }

    @Override // org.apache.commons.httpclient.Cookie
    public boolean isPersistent() {
        if (getExpiryDate() != null && !this.discard) {
            return true;
        }
        return false;
    }

    public Cookie2(String str, String str2, String str3) {
        super(str, str2, str3);
        this.discard = false;
        this.hasPortAttribute = false;
        this.isPortAttributeBlank = false;
        this.hasVersionAttribute = false;
    }

    public Cookie2(String str, String str2, String str3, String str4, Date date, boolean z11) {
        super(str, str2, str3, str4, date, z11);
        this.discard = false;
        this.hasPortAttribute = false;
        this.isPortAttributeBlank = false;
        this.hasVersionAttribute = false;
    }

    public Cookie2(String str, String str2, String str3, String str4, Date date, boolean z11, int[] iArr) {
        super(str, str2, str3, str4, date, z11);
        this.discard = false;
        this.hasPortAttribute = false;
        this.isPortAttributeBlank = false;
        this.hasVersionAttribute = false;
        setPorts(iArr);
    }
}
