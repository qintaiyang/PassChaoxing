package org.jsoup.helper;

import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import kotlin.text.C36700v0;
import org.jsoup.Connection;
import org.jsoup.internal.StringUtil;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class UrlBuilder {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* renamed from: q */
    @Nullable
    StringBuilder f141336q;

    /* renamed from: u */
    URL f141337u;

    private static void appendToAscii(String str, boolean z11, StringBuilder sb2) throws UnsupportedEncodingException {
        for (int i11 = 0; i11 < str.length(); i11++) {
            int iCodePointAt = str.codePointAt(i11);
            if (iCodePointAt == 32) {
                sb2.append(z11 ? '+' : "%20");
            } else if (iCodePointAt > 127) {
                sb2.append(URLEncoder.encode(new String(Character.toChars(iCodePointAt)), DataUtil.UTF_8.name()));
            } else {
                sb2.append((char) iCodePointAt);
            }
        }
    }

    private static String decodePart(String str) {
        try {
            return URLDecoder.decode(str, DataUtil.UTF_8.name());
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException(e11);
        }
    }

    public void appendKeyVal(Connection.KeyVal keyVal) throws UnsupportedEncodingException {
        StringBuilder sb2 = this.f141336q;
        if (sb2 == null) {
            this.f141336q = StringUtil.borrowBuilder();
        } else {
            sb2.append(C36700v0.f136560d);
        }
        StringBuilder sb3 = this.f141336q;
        String strKey = keyVal.key();
        Charset charset = DataUtil.UTF_8;
        sb3.append(URLEncoder.encode(strKey, charset.name()));
        sb3.append(C32947a.f126952h);
        sb3.append(URLEncoder.encode(keyVal.value(), charset.name()));
    }

    public URL build() {
        try {
            String aSCIIString = new URI(this.f141337u.getProtocol(), this.f141337u.getUserInfo(), IDN.toASCII(decodePart(this.f141337u.getHost())), this.f141337u.getPort(), decodePart(this.f141337u.getPath()), null, null).toASCIIString();
            if (this.f141336q != null || this.f141337u.getRef() != null) {
                StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
                sbBorrowBuilder.append(aSCIIString);
                if (this.f141336q != null) {
                    sbBorrowBuilder.append('?');
                    appendToAscii(StringUtil.releaseBuilder(this.f141336q), true, sbBorrowBuilder);
                }
                if (this.f141337u.getRef() != null) {
                    sbBorrowBuilder.append('#');
                    appendToAscii(this.f141337u.getRef(), false, sbBorrowBuilder);
                }
                aSCIIString = StringUtil.releaseBuilder(sbBorrowBuilder);
            }
            URL url = new URL(aSCIIString);
            this.f141337u = url;
            return url;
        } catch (UnsupportedEncodingException | MalformedURLException | URISyntaxException unused) {
            return this.f141337u;
        }
    }

    public UrlBuilder(URL url) {
        this.f141337u = url;
        if (url.getQuery() != null) {
            StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
            sbBorrowBuilder.append(this.f141337u.getQuery());
            this.f141336q = sbBorrowBuilder;
        }
    }
}
