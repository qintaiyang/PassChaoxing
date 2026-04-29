package org.jsoup.parser;

import com.xiaomi.mipush.sdk.Constants;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TokenQueue {
    private static final char ESC = '\\';
    private int pos = 0;
    private String queue;
    private static final String[] ElementSelectorChars = {"*|", "|", "_", Constants.ACCEPT_TIME_SEPARATOR_SERVER};
    private static final String[] CssIdentifierChars = {Constants.ACCEPT_TIME_SEPARATOR_SERVER, "_"};

    /* JADX WARN: Removed duplicated region for block: B:44:0x007f A[LOOP:0: B:3:0x0009->B:44:0x007f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0055 A[EDGE_INSN: B:46:0x0055->B:38:0x0055 BREAK  A[LOOP:0: B:3:0x0009->B:44:0x007f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String chompBalanced(char c11, char c12) {
        char c13 = 0;
        boolean z11 = false;
        boolean z12 = false;
        int i11 = -1;
        int i12 = -1;
        int i13 = 0;
        boolean z13 = false;
        while (!isEmpty()) {
            char cConsume = consume();
            if (c13 != '\\') {
                if (cConsume == '\'' && cConsume != c11 && !z11) {
                    z12 = !z12;
                } else if (cConsume == '\"' && cConsume != c11 && !z12) {
                    z11 = !z11;
                }
                if (!z12 && !z11 && !z13) {
                    if (cConsume == c11) {
                        i13++;
                        if (i11 == -1) {
                            i11 = this.pos;
                        }
                    } else if (cConsume == c12) {
                        i13--;
                    }
                }
                if (i13 > 0) {
                    break;
                }
                c13 = cConsume;
            } else if (cConsume == 'Q') {
                z13 = true;
            } else if (cConsume == 'E') {
                z13 = false;
            }
            if (i13 > 0 && c13 != 0) {
                i12 = this.pos;
            }
            if (i13 > 0) {
            }
        }
        String strSubstring = i12 >= 0 ? this.queue.substring(i11, i12) : "";
        if (i13 > 0) {
            Validate.fail("Did not find balanced marker at '" + strSubstring + "'");
        }
        return strSubstring;
    }

    public char consume() {
        String str = this.queue;
        int i11 = this.pos;
        this.pos = i11 + 1;
        return str.charAt(i11);
    }

    public boolean consumeWhitespace() {
        boolean z11 = false;
        while (matchesWhitespace()) {
            this.pos++;
            z11 = true;
        }
        return z11;
    }

    public boolean matchesAny(String... strArr) {
        for (String str : strArr) {
            if (matches(str)) {
                return true;
            }
        }
        return false;
    }

    private String consumeEscapedCssIdentifier(String... strArr) {
        int i11 = this.pos;
        boolean z11 = false;
        while (!isEmpty()) {
            if (this.queue.charAt(this.pos) == '\\' && remainingLength() > 1) {
                this.pos += 2;
                z11 = true;
            } else {
                if (!matchesCssIdentifier(strArr)) {
                    break;
                }
                this.pos++;
            }
        }
        String strSubstring = this.queue.substring(i11, this.pos);
        return z11 ? unescape(strSubstring) : strSubstring;
    }

    private int remainingLength() {
        return this.queue.length() - this.pos;
    }

    public void addFirst(String str) {
        this.queue = str + this.queue.substring(this.pos);
        this.pos = 0;
    }

    public void consume(String str) {
        if (!matches(str)) {
            throw new IllegalStateException("Queue did not match expected sequence");
        }
        int length = str.length();
        if (length > remainingLength()) {
            throw new IllegalStateException("Queue not long enough to consume sequence");
        }
        this.pos += length;
    }

    public String consumeCssIdentifier() {
        return consumeEscapedCssIdentifier(CssIdentifierChars);
    }

    public String consumeElementSelector() {
        return consumeEscapedCssIdentifier(ElementSelectorChars);
    }

    public String consumeTo(String str) {
        int iIndexOf = this.queue.indexOf(str, this.pos);
        if (iIndexOf == -1) {
            return remainder();
        }
        String strSubstring = this.queue.substring(this.pos, iIndexOf);
        this.pos += strSubstring.length();
        return strSubstring;
    }

    public String consumeToAny(String... strArr) {
        int i11 = this.pos;
        while (!isEmpty() && !matchesAny(strArr)) {
            this.pos++;
        }
        return this.queue.substring(i11, this.pos);
    }

    public String consumeToIgnoreCase(String str) {
        int i11 = this.pos;
        String strSubstring = str.substring(0, 1);
        boolean zEquals = strSubstring.toLowerCase().equals(strSubstring.toUpperCase());
        while (!isEmpty() && !matches(str)) {
            if (zEquals) {
                int iIndexOf = this.queue.indexOf(strSubstring, this.pos);
                int i12 = this.pos;
                int i13 = iIndexOf - i12;
                if (i13 == 0) {
                    this.pos = i12 + 1;
                } else if (i13 < 0) {
                    this.pos = this.queue.length();
                } else {
                    this.pos = i12 + i13;
                }
            } else {
                this.pos++;
            }
        }
        return this.queue.substring(i11, this.pos);
    }

    public String consumeWord() {
        int i11 = this.pos;
        while (matchesWord()) {
            this.pos++;
        }
        return this.queue.substring(i11, this.pos);
    }

    public boolean matches(String str) {
        return this.queue.regionMatches(true, this.pos, str, 0, str.length());
    }

    public String remainder() {
        String strSubstring = this.queue.substring(this.pos);
        this.pos = this.queue.length();
        return strSubstring;
    }

    public String toString() {
        return this.queue.substring(this.pos);
    }

    public TokenQueue(String str) {
        Validate.notNull(str);
        this.queue = str;
    }

    public static String escapeCssIdentifier(String str) {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        TokenQueue tokenQueue = new TokenQueue(str);
        while (!tokenQueue.isEmpty()) {
            if (tokenQueue.matchesCssIdentifier(ElementSelectorChars)) {
                sbBorrowBuilder.append(tokenQueue.consume());
            } else {
                sbBorrowBuilder.append(ESC);
                sbBorrowBuilder.append(tokenQueue.consume());
            }
        }
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    private boolean matchesCssIdentifier(String... strArr) {
        if (!matchesWord() && !matchesAny(strArr)) {
            return false;
        }
        return true;
    }

    public static String unescape(String str) {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        char c11 = 0;
        for (char c12 : str.toCharArray()) {
            if (c12 == '\\') {
                if (c11 == '\\') {
                    sbBorrowBuilder.append(c12);
                    c11 = 0;
                }
            } else {
                sbBorrowBuilder.append(c12);
            }
            c11 = c12;
        }
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    public void advance() {
        if (!isEmpty()) {
            this.pos++;
        }
    }

    public String chompTo(String str) {
        String strConsumeTo = consumeTo(str);
        matchChomp(str);
        return strConsumeTo;
    }

    public String chompToIgnoreCase(String str) {
        String strConsumeToIgnoreCase = consumeToIgnoreCase(str);
        matchChomp(str);
        return strConsumeToIgnoreCase;
    }

    public boolean isEmpty() {
        if (remainingLength() == 0) {
            return true;
        }
        return false;
    }

    public boolean matchChomp(String str) {
        if (matches(str)) {
            this.pos += str.length();
            return true;
        }
        return false;
    }

    public boolean matchesAny(char... cArr) {
        if (isEmpty()) {
            return false;
        }
        for (char c11 : cArr) {
            if (this.queue.charAt(this.pos) == c11) {
                return true;
            }
        }
        return false;
    }

    public boolean matchesWhitespace() {
        if (!isEmpty() && StringUtil.isWhitespace(this.queue.charAt(this.pos))) {
            return true;
        }
        return false;
    }

    public boolean matchesWord() {
        if (!isEmpty() && Character.isLetterOrDigit(this.queue.charAt(this.pos))) {
            return true;
        }
        return false;
    }
}
