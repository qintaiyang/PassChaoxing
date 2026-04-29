package org.apache.commons.httpclient;

import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Date;
import org.apache.commons.httpclient.cookie.CookiePolicy;
import org.apache.commons.httpclient.cookie.CookieSpec;
import org.apache.commons.httpclient.util.LangUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Cookie extends NameValuePair implements Serializable, Comparator {
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$Cookie;
    private String cookieComment;
    private String cookieDomain;
    private Date cookieExpiryDate;
    private String cookiePath;
    private int cookieVersion;
    private boolean hasDomainAttribute;
    private boolean hasPathAttribute;
    private boolean isSecure;

    public Cookie() {
        this((String) null, "noname", (String) null, (String) null, (Date) null, false);
    }

    @Override // org.apache.commons.httpclient.NameValuePair, java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Cookie) {
            Cookie cookie = (Cookie) obj;
            if (LangUtils.equals(getName(), cookie.getName()) && LangUtils.equals(this.cookieDomain, cookie.cookieDomain) && LangUtils.equals(this.cookiePath, cookie.cookiePath)) {
                return true;
            }
        }
        return false;
    }

    public boolean isExpired() {
        Date date = this.cookieExpiryDate;
        return date != null && date.getTime() <= System.currentTimeMillis();
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$Cookie;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.Cookie");
            class$org$apache$commons$httpclient$Cookie = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public Cookie(String str, String str2, String str3) {
        this(str, str2, str3, (String) null, (Date) null, false);
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        LOG.trace("enter Cookie.compare(Object, Object)");
        if (!(obj instanceof Cookie)) {
            throw new ClassCastException(obj.getClass().getName());
        }
        if (!(obj2 instanceof Cookie)) {
            throw new ClassCastException(obj2.getClass().getName());
        }
        Cookie cookie = (Cookie) obj;
        Cookie cookie2 = (Cookie) obj2;
        if (cookie.getPath() == null && cookie2.getPath() == null) {
            return 0;
        }
        return cookie.getPath() == null ? cookie2.getPath().equals("/") ? 0 : -1 : cookie2.getPath() == null ? cookie.getPath().equals("/") ? 0 : 1 : cookie.getPath().compareTo(cookie2.getPath());
    }

    public String getComment() {
        return this.cookieComment;
    }

    public String getDomain() {
        return this.cookieDomain;
    }

    public Date getExpiryDate() {
        return this.cookieExpiryDate;
    }

    public String getPath() {
        return this.cookiePath;
    }

    public boolean getSecure() {
        return this.isSecure;
    }

    public int getVersion() {
        return this.cookieVersion;
    }

    @Override // org.apache.commons.httpclient.NameValuePair
    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(17, getName()), this.cookieDomain), this.cookiePath);
    }

    public boolean isDomainAttributeSpecified() {
        return this.hasDomainAttribute;
    }

    public boolean isExpired(Date date) {
        Date date2 = this.cookieExpiryDate;
        return date2 != null && date2.getTime() <= date.getTime();
    }

    public boolean isPathAttributeSpecified() {
        return this.hasPathAttribute;
    }

    public boolean isPersistent() {
        return this.cookieExpiryDate != null;
    }

    public void setComment(String str) {
        this.cookieComment = str;
    }

    public void setDomain(String str) {
        if (str != null) {
            int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR);
            if (iIndexOf != -1) {
                str = str.substring(0, iIndexOf);
            }
            this.cookieDomain = str.toLowerCase();
        }
    }

    public void setDomainAttributeSpecified(boolean z11) {
        this.hasDomainAttribute = z11;
    }

    public void setExpiryDate(Date date) {
        this.cookieExpiryDate = date;
    }

    public void setPath(String str) {
        this.cookiePath = str;
    }

    public void setPathAttributeSpecified(boolean z11) {
        this.hasPathAttribute = z11;
    }

    public void setSecure(boolean z11) {
        this.isSecure = z11;
    }

    public void setVersion(int i11) {
        this.cookieVersion = i11;
    }

    public Cookie(String str, String str2, String str3, String str4, Date date, boolean z11) {
        super(str2, str3);
        this.hasPathAttribute = false;
        this.hasDomainAttribute = false;
        this.cookieVersion = 0;
        LOG.trace("enter Cookie(String, String, String, String, Date, boolean)");
        if (str2 != null) {
            if (!str2.trim().equals("")) {
                setPath(str4);
                setDomain(str);
                setExpiryDate(date);
                setSecure(z11);
                return;
            }
            throw new IllegalArgumentException("Cookie name may not be blank");
        }
        throw new IllegalArgumentException("Cookie name may not be null");
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public String toExternalForm() throws IllegalStateException {
        CookieSpec cookieSpec;
        if (getVersion() > 0) {
            cookieSpec = CookiePolicy.getDefaultSpec();
        } else {
            cookieSpec = CookiePolicy.getCookieSpec(CookiePolicy.NETSCAPE);
        }
        return cookieSpec.formatCookie(this);
    }

    @Override // org.apache.commons.httpclient.NameValuePair
    public String toString() {
        return toExternalForm();
    }

    public Cookie(String str, String str2, String str3, String str4, int i11, boolean z11) {
        this(str, str2, str3, str4, (Date) null, z11);
        if (i11 >= -1) {
            if (i11 >= 0) {
                setExpiryDate(new Date(System.currentTimeMillis() + (i11 * 1000)));
            }
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid max age:  ");
            stringBuffer.append(Integer.toString(i11));
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }
}
