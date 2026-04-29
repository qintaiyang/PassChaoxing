package anet.channel.util;

import android.text.TextUtils;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.utils.C2708d;
import com.xiaomi.mipush.sdk.Constants;
import java.net.MalformedURLException;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class HttpUrl {
    private String host;
    private volatile boolean isSchemeLocked;
    private String path;
    private int port;
    private String scheme;
    private String simpleUrl;
    private String url;

    private HttpUrl() {
        this.isSchemeLocked = false;
    }

    public void downgradeSchemeAndLock() {
        this.isSchemeLocked = true;
        if ("http".equals(this.scheme)) {
            return;
        }
        this.scheme = "http";
        String str = this.url;
        this.url = StringUtils.concatString("http", Constants.COLON_SEPARATOR, str.substring(str.indexOf("//")));
    }

    public void lockScheme() {
        this.isSchemeLocked = true;
    }

    public boolean containsNonDefaultPort() {
        if (this.port == 0) {
            return false;
        }
        if (!"http".equals(this.scheme) || this.port == 80) {
            return "https".equals(this.scheme) && this.port != 443;
        }
        return true;
    }

    public int getPort() {
        return this.port;
    }

    public String host() {
        return this.host;
    }

    public boolean isSchemeLocked() {
        return this.isSchemeLocked;
    }

    public String path() {
        return this.path;
    }

    public void replaceIpAndPort(String str, int i11) {
        if (str != null) {
            int iIndexOf = this.url.indexOf("//") + 2;
            while (iIndexOf < this.url.length() && this.url.charAt(iIndexOf) != '/') {
                iIndexOf++;
            }
            boolean zM2647b = C2708d.m2647b(str);
            StringBuilder sb2 = new StringBuilder(this.url.length() + str.length());
            sb2.append(this.scheme);
            sb2.append(HttpConstant.SCHEME_SPLIT);
            if (zM2647b) {
                sb2.append('[');
            }
            sb2.append(str);
            if (zM2647b) {
                sb2.append(']');
            }
            if (i11 != 0) {
                sb2.append(':');
                sb2.append(i11);
            } else if (this.port != 0) {
                sb2.append(':');
                sb2.append(this.port);
            }
            sb2.append(this.url.substring(iIndexOf));
            this.url = sb2.toString();
        }
    }

    public String scheme() {
        return this.scheme;
    }

    public void setScheme(String str) {
        if (this.isSchemeLocked || str.equalsIgnoreCase(this.scheme)) {
            return;
        }
        this.scheme = str;
        String str2 = this.url;
        String strConcatString = StringUtils.concatString(str, Constants.COLON_SEPARATOR, str2.substring(str2.indexOf("//")));
        this.url = strConcatString;
        this.simpleUrl = StringUtils.concatString(str, Constants.COLON_SEPARATOR, this.simpleUrl.substring(strConcatString.indexOf("//")));
    }

    public String simpleUrlString() {
        return this.simpleUrl;
    }

    public String toString() {
        return this.url;
    }

    public URL toURL() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public String urlString() {
        return this.url;
    }

    public HttpUrl(HttpUrl httpUrl) {
        this.isSchemeLocked = false;
        this.scheme = httpUrl.scheme;
        this.host = httpUrl.host;
        this.path = httpUrl.path;
        this.url = httpUrl.url;
        this.simpleUrl = httpUrl.simpleUrl;
        this.isSchemeLocked = httpUrl.isSchemeLocked;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b0, code lost:
    
        if (r4 <= 65535) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HttpUrl parse(String str) {
        int i11;
        int i12;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strTrim = str.trim();
        HttpUrl httpUrl = new HttpUrl();
        httpUrl.url = strTrim;
        int i13 = 0;
        if (strTrim.startsWith("//")) {
            httpUrl.scheme = null;
        } else if (strTrim.regionMatches(true, 0, "https:", 0, 6)) {
            httpUrl.scheme = "https";
            i13 = 6;
        } else {
            if (strTrim.regionMatches(true, 0, "http:", 0, 5)) {
                httpUrl.scheme = "http";
                i13 = 5;
            }
            return null;
        }
        int length = strTrim.length();
        int i14 = i13 + 2;
        int i15 = 0;
        int i16 = i14;
        boolean z11 = false;
        while (i16 < length) {
            char cCharAt = strTrim.charAt(i16);
            if (cCharAt == '[') {
                z11 = true;
            } else if (cCharAt == ']') {
                z11 = false;
            } else if (cCharAt == '/' || cCharAt == '?' || cCharAt == '#' || (cCharAt == ':' && !z11)) {
                httpUrl.host = strTrim.substring(i14, i16);
                break;
            }
            i16++;
        }
        if (i16 == length) {
            httpUrl.host = strTrim.substring(i14);
        }
        int i17 = 0;
        while (i16 < length) {
            char cCharAt2 = strTrim.charAt(i16);
            if (cCharAt2 == ':' && i17 == 0) {
                i17 = i16 + 1;
            } else if (cCharAt2 == '/' || cCharAt2 == '#' || cCharAt2 == '?') {
                i11 = i16;
                break;
            }
            i16++;
        }
        i11 = length;
        if (i17 != 0) {
            try {
                int i18 = Integer.parseInt(strTrim.substring(i17, i11));
                httpUrl.port = i18;
                if (i18 > 0) {
                }
            } catch (NumberFormatException unused) {
            }
            return null;
        }
        while (i16 < length) {
            char cCharAt3 = strTrim.charAt(i16);
            if (cCharAt3 == '/' && i15 == 0) {
                i15 = i16;
            } else if (cCharAt3 == '?' || cCharAt3 == '#') {
                if (i15 != 0) {
                    i12 = i16;
                } else {
                    i12 = length;
                }
                if (i15 == 0) {
                    httpUrl.path = strTrim.substring(i15, i12);
                } else {
                    httpUrl.path = null;
                }
                if (httpUrl.scheme == null) {
                    int i19 = httpUrl.port;
                    if (i19 == 80) {
                        httpUrl.scheme = "http";
                    } else if (i19 == 443) {
                        httpUrl.scheme = "https";
                    } else {
                        httpUrl.scheme = StrategyCenter.getInstance().getSchemeByHost(httpUrl.host, null);
                    }
                }
                if (!TextUtils.isEmpty(httpUrl.scheme) && !TextUtils.isEmpty(httpUrl.host)) {
                    StringBuilder sb2 = new StringBuilder(httpUrl.scheme);
                    sb2.append(HttpConstant.SCHEME_SPLIT);
                    sb2.append(httpUrl.host);
                    if (httpUrl.containsNonDefaultPort()) {
                        sb2.append(Constants.COLON_SEPARATOR);
                        sb2.append(httpUrl.port);
                    }
                    str2 = httpUrl.path;
                    if (str2 == null) {
                        sb2.append(str2);
                    } else if (i16 != length) {
                        sb2.append("/");
                    }
                    httpUrl.simpleUrl = sb2.toString();
                    sb2.append(strTrim.substring(i16));
                    httpUrl.url = sb2.toString();
                    return httpUrl;
                }
                return null;
            }
            i16++;
        }
        i12 = length;
        if (i15 == 0) {
        }
        if (httpUrl.scheme == null) {
        }
        if (!TextUtils.isEmpty(httpUrl.scheme)) {
            StringBuilder sb22 = new StringBuilder(httpUrl.scheme);
            sb22.append(HttpConstant.SCHEME_SPLIT);
            sb22.append(httpUrl.host);
            if (httpUrl.containsNonDefaultPort()) {
            }
            str2 = httpUrl.path;
            if (str2 == null) {
            }
            httpUrl.simpleUrl = sb22.toString();
            sb22.append(strTrim.substring(i16));
            httpUrl.url = sb22.toString();
            return httpUrl;
        }
        return null;
    }
}
