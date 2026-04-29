package org.apache.commons.httpclient.util;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.httpclient.NameValuePair;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ParameterParser {
    private char[] chars = null;
    private int pos = 0;
    private int len = 0;

    /* renamed from: i1 */
    private int f141279i1 = 0;

    /* renamed from: i2 */
    private int f141280i2 = 0;

    private boolean isOneOf(char c11, char[] cArr) {
        for (char c12 : cArr) {
            if (c11 == c12) {
                return true;
            }
        }
        return false;
    }

    public List parse(String str, char c11) {
        return str == null ? new ArrayList() : parse(str.toCharArray(), c11);
    }

    private String getToken(boolean z11) {
        while (true) {
            int i11 = this.f141279i1;
            if (i11 >= this.f141280i2 || !Character.isWhitespace(this.chars[i11])) {
                break;
            }
            this.f141279i1++;
        }
        while (true) {
            int i12 = this.f141280i2;
            if (i12 <= this.f141279i1 || !Character.isWhitespace(this.chars[i12 - 1])) {
                break;
            }
            this.f141280i2--;
        }
        if (z11) {
            int i13 = this.f141280i2;
            int i14 = this.f141279i1;
            if (i13 - i14 >= 2) {
                char[] cArr = this.chars;
                if (cArr[i14] == '\"' && cArr[i13 - 1] == '\"') {
                    this.f141279i1 = i14 + 1;
                    this.f141280i2 = i13 - 1;
                }
            }
        }
        int i15 = this.f141280i2;
        int i16 = this.f141279i1;
        if (i15 >= i16) {
            return new String(this.chars, i16, i15 - i16);
        }
        return null;
    }

    private boolean hasChar() {
        return this.pos < this.len;
    }

    private String parseQuotedToken(char[] cArr) {
        int i11 = this.pos;
        this.f141279i1 = i11;
        this.f141280i2 = i11;
        boolean z11 = false;
        boolean z12 = false;
        while (hasChar()) {
            char c11 = this.chars[this.pos];
            if (!z11 && isOneOf(c11, cArr)) {
                break;
            }
            if (!z12 && c11 == '\"') {
                z11 = !z11;
            }
            z12 = !z12 && c11 == '\\';
            this.f141280i2++;
            this.pos++;
        }
        return getToken(true);
    }

    private String parseToken(char[] cArr) {
        int i11 = this.pos;
        this.f141279i1 = i11;
        this.f141280i2 = i11;
        while (hasChar() && !isOneOf(this.chars[this.pos], cArr)) {
            this.f141280i2++;
            this.pos++;
        }
        return getToken(false);
    }

    public List parse(char[] cArr, char c11) {
        if (cArr == null) {
            return new ArrayList();
        }
        return parse(cArr, 0, cArr.length, c11);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List parse(char[] cArr, int i11, int i12, char c11) {
        String quotedToken;
        if (cArr == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        this.chars = cArr;
        this.pos = i11;
        this.len = i12;
        while (hasChar()) {
            String token = parseToken(new char[]{C32947a.f126952h, c11});
            if (hasChar()) {
                int i13 = this.pos;
                if (cArr[i13] == '=') {
                    this.pos = i13 + 1;
                    quotedToken = parseQuotedToken(new char[]{c11});
                } else {
                    quotedToken = null;
                }
            }
            if (hasChar()) {
                int i14 = this.pos;
                if (cArr[i14] == c11) {
                    this.pos = i14 + 1;
                }
            }
            if (token != null && (!token.equals("") || quotedToken != null)) {
                arrayList.add(new NameValuePair(token, quotedToken));
            }
        }
        return arrayList;
    }
}
