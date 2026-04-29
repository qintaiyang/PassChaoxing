package org.apache.commons.httpclient.util;

import io.noties.markwon.ext.latex.C34207e;
import kotlin.text.C36700v0;
import org.apache.commons.httpclient.NameValuePair;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ParameterFormatter {
    private static final char[] SEPARATORS = {'(', ')', C36700v0.f136561e, C36700v0.f136562f, '@', ',', ';', ':', '\\', C36700v0.f136558b, '/', '[', ']', '?', C32947a.f126952h, '{', '}', C34207e.f129636e, '\t'};
    private static final char[] UNSAFE_CHARS = {C36700v0.f136558b, '\\'};
    private boolean alwaysUseQuotes = true;

    private static boolean isOneOf(char[] cArr, char c11) {
        for (char c12 : cArr) {
            if (c11 == c12) {
                return true;
            }
        }
        return false;
    }

    public void format(StringBuffer stringBuffer, NameValuePair nameValuePair) {
        if (stringBuffer == null) {
            throw new IllegalArgumentException("String buffer may not be null");
        }
        if (nameValuePair == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        }
        stringBuffer.append(nameValuePair.getName());
        String value = nameValuePair.getValue();
        if (value != null) {
            stringBuffer.append("=");
            formatValue(stringBuffer, value, this.alwaysUseQuotes);
        }
    }

    public static void formatValue(StringBuffer stringBuffer, String str, boolean z11) {
        if (stringBuffer == null) {
            throw new IllegalArgumentException("String buffer may not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("Value buffer may not be null");
        }
        int i11 = 0;
        if (z11) {
            stringBuffer.append(C36700v0.f136558b);
            while (i11 < str.length()) {
                char cCharAt = str.charAt(i11);
                if (isUnsafeChar(cCharAt)) {
                    stringBuffer.append('\\');
                }
                stringBuffer.append(cCharAt);
                i11++;
            }
            stringBuffer.append(C36700v0.f136558b);
            return;
        }
        int length = stringBuffer.length();
        boolean z12 = false;
        while (i11 < str.length()) {
            char cCharAt2 = str.charAt(i11);
            if (isSeparator(cCharAt2)) {
                z12 = true;
            }
            if (isUnsafeChar(cCharAt2)) {
                stringBuffer.append('\\');
            }
            stringBuffer.append(cCharAt2);
            i11++;
        }
        if (z12) {
            stringBuffer.insert(length, C36700v0.f136558b);
            stringBuffer.append(C36700v0.f136558b);
        }
    }

    private static boolean isSeparator(char c11) {
        return isOneOf(SEPARATORS, c11);
    }

    private static boolean isUnsafeChar(char c11) {
        return isOneOf(UNSAFE_CHARS, c11);
    }

    public boolean isAlwaysUseQuotes() {
        return this.alwaysUseQuotes;
    }

    public void setAlwaysUseQuotes(boolean z11) {
        this.alwaysUseQuotes = z11;
    }

    public String format(NameValuePair nameValuePair) {
        StringBuffer stringBuffer = new StringBuffer();
        format(stringBuffer, nameValuePair);
        return stringBuffer.toString();
    }
}
