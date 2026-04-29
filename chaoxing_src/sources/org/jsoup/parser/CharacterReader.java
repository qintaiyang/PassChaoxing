package org.jsoup.parser;

import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import javax.annotation.Nullable;
import org.jsoup.UncheckedIOException;
import org.jsoup.helper.Validate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CharacterReader {
    static final char EOF = 65535;
    static final int maxBufferLen = 32768;
    private static final int maxStringCacheLen = 12;
    private static final int minReadAheadLen = 1024;
    static final int readAheadLimit = 24576;
    private static final int stringCacheSize = 512;
    private int bufLength;
    private int bufMark;
    private int bufPos;
    private int bufSplitPoint;
    private char[] charBuf;
    private int lastIcIndex;

    @Nullable
    private String lastIcSeq;
    private int lineNumberOffset;

    @Nullable
    private ArrayList<Integer> newlinePositions;
    private boolean readFully;
    private Reader reader;
    private int readerPos;
    private String[] stringCache;

    public CharacterReader(Reader reader, int i11) throws IOException {
        this.bufMark = -1;
        this.stringCache = new String[512];
        this.newlinePositions = null;
        this.lineNumberOffset = 1;
        Validate.notNull(reader);
        Validate.isTrue(reader.markSupported());
        this.reader = reader;
        this.charBuf = new char[Math.min(i11, 32768)];
        bufferUp();
    }

    public static boolean rangeEquals(char[] cArr, int i11, int i12, String str) {
        if (i12 != str.length()) {
            return false;
        }
        int i13 = 0;
        while (true) {
            int i14 = i12 - 1;
            if (i12 == 0) {
                return true;
            }
            int i15 = i11 + 1;
            int i16 = i13 + 1;
            if (cArr[i11] != str.charAt(i13)) {
                return false;
            }
            i11 = i15;
            i12 = i14;
            i13 = i16;
        }
    }

    public int columnNumber() {
        return columnNumber(pos());
    }

    public String consumeTo(char c11) throws IOException {
        int iNextIndexOf = nextIndexOf(c11);
        if (iNextIndexOf == -1) {
            return consumeToEnd();
        }
        String strCacheString = cacheString(this.charBuf, this.stringCache, this.bufPos, iNextIndexOf);
        this.bufPos += iNextIndexOf;
        return strCacheString;
    }

    public int lineNumber() {
        return lineNumber(pos());
    }

    public boolean matches(char c11) {
        return !isEmpty() && this.charBuf[this.bufPos] == c11;
    }

    public int nextIndexOf(char c11) throws IOException {
        bufferUp();
        for (int i11 = this.bufPos; i11 < this.bufLength; i11++) {
            if (c11 == this.charBuf[i11]) {
                return i11 - this.bufPos;
            }
        }
        return -1;
    }

    public void unmark() {
        this.bufMark = -1;
    }

    private void bufferUp() throws IOException {
        int i11;
        int i12;
        boolean z11;
        if (this.readFully || (i11 = this.bufPos) < this.bufSplitPoint) {
            return;
        }
        int i13 = this.bufMark;
        if (i13 != -1) {
            i12 = i11 - i13;
            i11 = i13;
        } else {
            i12 = 0;
        }
        try {
            long j11 = i11;
            long jSkip = this.reader.skip(j11);
            this.reader.mark(32768);
            int i14 = 0;
            while (true) {
                z11 = true;
                if (i14 > 1024) {
                    break;
                }
                Reader reader = this.reader;
                char[] cArr = this.charBuf;
                int i15 = reader.read(cArr, i14, cArr.length - i14);
                if (i15 == -1) {
                    this.readFully = true;
                }
                if (i15 <= 0) {
                    break;
                } else {
                    i14 += i15;
                }
            }
            this.reader.reset();
            if (i14 > 0) {
                if (jSkip != j11) {
                    z11 = false;
                }
                Validate.isTrue(z11);
                this.bufLength = i14;
                this.readerPos += i11;
                this.bufPos = i12;
                if (this.bufMark != -1) {
                    this.bufMark = 0;
                }
                this.bufSplitPoint = Math.min(i14, 24576);
            }
            scanBufferForNewlines();
            this.lastIcSeq = null;
        } catch (IOException e11) {
            throw new UncheckedIOException(e11);
        }
    }

    private static String cacheString(char[] cArr, String[] strArr, int i11, int i12) {
        if (i12 > 12) {
            return new String(cArr, i11, i12);
        }
        if (i12 < 1) {
            return "";
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            i13 = (i13 * 31) + cArr[i11 + i14];
        }
        int i15 = i13 & 511;
        String str = strArr[i15];
        if (str != null && rangeEquals(cArr, i11, i12, str)) {
            return str;
        }
        String str2 = new String(cArr, i11, i12);
        strArr[i15] = str2;
        return str2;
    }

    private boolean isEmptyNoBufferUp() {
        return this.bufPos >= this.bufLength;
    }

    public void advance() {
        this.bufPos++;
    }

    public void close() {
        Reader reader = this.reader;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } catch (IOException unused) {
        } catch (Throwable th2) {
            this.reader = null;
            this.charBuf = null;
            this.stringCache = null;
            throw th2;
        }
        this.reader = null;
        this.charBuf = null;
        this.stringCache = null;
    }

    public int columnNumber(int i11) {
        int iLineNumIndex;
        if (isTrackNewlines() && (iLineNumIndex = lineNumIndex(i11)) != -1) {
            return (i11 - this.newlinePositions.get(iLineNumIndex).intValue()) + 1;
        }
        return i11 + 1;
    }

    public String consumeAttributeQuoted(boolean z11) {
        int i11 = this.bufPos;
        int i12 = this.bufLength;
        char[] cArr = this.charBuf;
        int i13 = i11;
        while (i13 < i12) {
            char c11 = cArr[i13];
            if (c11 == 0) {
                break;
            }
            if (c11 != '\"') {
                if (c11 == '&') {
                    break;
                }
                if (c11 == '\'') {
                    if (!z11) {
                        break;
                        break;
                    }
                    break;
                }
                continue;
                i13++;
            }
            if (!z11) {
                break;
            }
            i13++;
        }
        this.bufPos = i13;
        return i13 > i11 ? cacheString(this.charBuf, this.stringCache, i11, i13 - i11) : "";
    }

    public String consumeData() {
        int i11 = this.bufPos;
        int i12 = this.bufLength;
        char[] cArr = this.charBuf;
        int i13 = i11;
        while (i13 < i12) {
            char c11 = cArr[i13];
            if (c11 == 0 || c11 == '&' || c11 == '<') {
                break;
            }
            i13++;
        }
        this.bufPos = i13;
        return i13 > i11 ? cacheString(this.charBuf, this.stringCache, i11, i13 - i11) : "";
    }

    public String consumeRawData() {
        int i11 = this.bufPos;
        int i12 = this.bufLength;
        char[] cArr = this.charBuf;
        int i13 = i11;
        while (i13 < i12) {
            char c11 = cArr[i13];
            if (c11 == 0 || c11 == '<') {
                break;
            }
            i13++;
        }
        this.bufPos = i13;
        return i13 > i11 ? cacheString(this.charBuf, this.stringCache, i11, i13 - i11) : "";
    }

    public boolean containsIgnoreCase(String str) throws IOException {
        if (str.equals(this.lastIcSeq)) {
            int i11 = this.lastIcIndex;
            if (i11 == -1) {
                return false;
            }
            if (i11 >= this.bufPos) {
                return true;
            }
        }
        this.lastIcSeq = str;
        Locale locale = Locale.ENGLISH;
        int iNextIndexOf = nextIndexOf(str.toLowerCase(locale));
        if (iNextIndexOf > -1) {
            this.lastIcIndex = this.bufPos + iNextIndexOf;
            return true;
        }
        int iNextIndexOf2 = nextIndexOf(str.toUpperCase(locale));
        boolean z11 = iNextIndexOf2 > -1;
        this.lastIcIndex = z11 ? this.bufPos + iNextIndexOf2 : -1;
        return z11;
    }

    public String cursorPos() {
        return lineNumber() + Constants.COLON_SEPARATOR + columnNumber();
    }

    public boolean isTrackNewlines() {
        return this.newlinePositions != null;
    }

    public int lineNumber(int i11) {
        if (!isTrackNewlines()) {
            return 1;
        }
        int iLineNumIndex = lineNumIndex(i11);
        return iLineNumIndex == -1 ? this.lineNumberOffset : iLineNumIndex + this.lineNumberOffset + 1;
    }

    public void mark() throws IOException {
        if (this.bufLength - this.bufPos < 1024) {
            this.bufSplitPoint = 0;
        }
        bufferUp();
        this.bufMark = this.bufPos;
    }

    public boolean matches(String str) throws IOException {
        bufferUp();
        int length = str.length();
        if (length > this.bufLength - this.bufPos) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != this.charBuf[this.bufPos + i11]) {
                return false;
            }
        }
        return true;
    }

    public int pos() {
        return this.readerPos + this.bufPos;
    }

    public boolean readFully() {
        return this.readFully;
    }

    public void rewindToMark() {
        int i11 = this.bufMark;
        if (i11 == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.bufPos = i11;
        unmark();
    }

    public String toString() {
        int i11 = this.bufLength;
        int i12 = this.bufPos;
        return i11 - i12 < 0 ? "" : new String(this.charBuf, i12, i11 - i12);
    }

    public void trackNewlines(boolean z11) {
        if (z11 && this.newlinePositions == null) {
            this.newlinePositions = new ArrayList<>(409);
            scanBufferForNewlines();
        } else {
            if (z11) {
                return;
            }
            this.newlinePositions = null;
        }
    }

    public void unconsume() {
        int i11 = this.bufPos;
        if (i11 < 1) {
            throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
        }
        this.bufPos = i11 - 1;
    }

    private int lineNumIndex(int i11) {
        if (!isTrackNewlines()) {
            return 0;
        }
        int iBinarySearch = Collections.binarySearch(this.newlinePositions, Integer.valueOf(i11));
        if (iBinarySearch < -1) {
            return Math.abs(iBinarySearch) - 2;
        }
        return iBinarySearch;
    }

    private void scanBufferForNewlines() {
        if (isTrackNewlines()) {
            if (this.newlinePositions.size() > 0) {
                int iLineNumIndex = lineNumIndex(this.readerPos);
                if (iLineNumIndex == -1) {
                    iLineNumIndex = 0;
                }
                Integer num = this.newlinePositions.get(iLineNumIndex);
                num.intValue();
                this.lineNumberOffset += iLineNumIndex;
                this.newlinePositions.clear();
                this.newlinePositions.add(num);
            }
            for (int i11 = this.bufPos; i11 < this.bufLength; i11++) {
                if (this.charBuf[i11] == '\n') {
                    this.newlinePositions.add(Integer.valueOf(this.readerPos + 1 + i11));
                }
            }
        }
    }

    public char consume() throws IOException {
        char c11;
        bufferUp();
        if (isEmptyNoBufferUp()) {
            c11 = 65535;
        } else {
            c11 = this.charBuf[this.bufPos];
        }
        this.bufPos++;
        return c11;
    }

    public String consumeDigitSequence() throws IOException {
        int i11;
        char c11;
        bufferUp();
        int i12 = this.bufPos;
        while (true) {
            i11 = this.bufPos;
            if (i11 >= this.bufLength || (c11 = this.charBuf[i11]) < '0' || c11 > '9') {
                break;
            }
            this.bufPos = i11 + 1;
        }
        return cacheString(this.charBuf, this.stringCache, i12, i11 - i12);
    }

    public String consumeHexSequence() throws IOException {
        int i11;
        char c11;
        bufferUp();
        int i12 = this.bufPos;
        while (true) {
            i11 = this.bufPos;
            if (i11 >= this.bufLength || (((c11 = this.charBuf[i11]) < '0' || c11 > '9') && ((c11 < 'A' || c11 > 'F') && (c11 < 'a' || c11 > 'f')))) {
                break;
            }
            this.bufPos = i11 + 1;
        }
        return cacheString(this.charBuf, this.stringCache, i12, i11 - i12);
    }

    public String consumeLetterSequence() throws IOException {
        char c11;
        bufferUp();
        int i11 = this.bufPos;
        while (true) {
            int i12 = this.bufPos;
            if (i12 >= this.bufLength || (((c11 = this.charBuf[i12]) < 'A' || c11 > 'Z') && ((c11 < 'a' || c11 > 'z') && !Character.isLetter(c11)))) {
                break;
            }
            this.bufPos++;
        }
        return cacheString(this.charBuf, this.stringCache, i11, this.bufPos - i11);
    }

    public String consumeLetterThenDigitSequence() throws IOException {
        char c11;
        bufferUp();
        int i11 = this.bufPos;
        while (true) {
            int i12 = this.bufPos;
            if (i12 >= this.bufLength || (((c11 = this.charBuf[i12]) < 'A' || c11 > 'Z') && ((c11 < 'a' || c11 > 'z') && !Character.isLetter(c11)))) {
                break;
            }
            this.bufPos++;
        }
        while (!isEmptyNoBufferUp()) {
            char[] cArr = this.charBuf;
            int i13 = this.bufPos;
            char c12 = cArr[i13];
            if (c12 < '0' || c12 > '9') {
                break;
            }
            this.bufPos = i13 + 1;
        }
        return cacheString(this.charBuf, this.stringCache, i11, this.bufPos - i11);
    }

    public String consumeTagName() throws IOException {
        bufferUp();
        int i11 = this.bufPos;
        int i12 = this.bufLength;
        char[] cArr = this.charBuf;
        int i13 = i11;
        while (i13 < i12) {
            char c11 = cArr[i13];
            if (c11 == '\t' || c11 == '\n' || c11 == '\f' || c11 == '\r' || c11 == ' ' || c11 == '/' || c11 == '<' || c11 == '>') {
                break;
            }
            i13++;
        }
        this.bufPos = i13;
        if (i13 > i11) {
            return cacheString(this.charBuf, this.stringCache, i11, i13 - i11);
        }
        return "";
    }

    public String consumeToAny(char... cArr) throws IOException {
        bufferUp();
        int i11 = this.bufPos;
        int i12 = this.bufLength;
        char[] cArr2 = this.charBuf;
        int i13 = i11;
        loop0: while (i13 < i12) {
            for (char c11 : cArr) {
                if (cArr2[i13] == c11) {
                    break loop0;
                }
            }
            i13++;
        }
        this.bufPos = i13;
        if (i13 > i11) {
            return cacheString(this.charBuf, this.stringCache, i11, i13 - i11);
        }
        return "";
    }

    public String consumeToAnySorted(char... cArr) throws IOException {
        bufferUp();
        int i11 = this.bufPos;
        int i12 = this.bufLength;
        char[] cArr2 = this.charBuf;
        int i13 = i11;
        while (i13 < i12 && Arrays.binarySearch(cArr, cArr2[i13]) < 0) {
            i13++;
        }
        this.bufPos = i13;
        if (i13 > i11) {
            return cacheString(this.charBuf, this.stringCache, i11, i13 - i11);
        }
        return "";
    }

    public String consumeToEnd() throws IOException {
        bufferUp();
        char[] cArr = this.charBuf;
        String[] strArr = this.stringCache;
        int i11 = this.bufPos;
        String strCacheString = cacheString(cArr, strArr, i11, this.bufLength - i11);
        this.bufPos = this.bufLength;
        return strCacheString;
    }

    public char current() throws IOException {
        bufferUp();
        if (isEmptyNoBufferUp()) {
            return (char) 65535;
        }
        return this.charBuf[this.bufPos];
    }

    public boolean isEmpty() throws IOException {
        bufferUp();
        if (this.bufPos >= this.bufLength) {
            return true;
        }
        return false;
    }

    public boolean matchConsume(String str) throws IOException {
        bufferUp();
        if (matches(str)) {
            this.bufPos += str.length();
            return true;
        }
        return false;
    }

    public boolean matchConsumeIgnoreCase(String str) {
        if (matchesIgnoreCase(str)) {
            this.bufPos += str.length();
            return true;
        }
        return false;
    }

    public boolean matchesAny(char... cArr) throws IOException {
        if (isEmpty()) {
            return false;
        }
        bufferUp();
        char c11 = this.charBuf[this.bufPos];
        for (char c12 : cArr) {
            if (c12 == c11) {
                return true;
            }
        }
        return false;
    }

    public boolean matchesAnySorted(char[] cArr) throws IOException {
        bufferUp();
        if (!isEmpty() && Arrays.binarySearch(cArr, this.charBuf[this.bufPos]) >= 0) {
            return true;
        }
        return false;
    }

    public boolean matchesAsciiAlpha() {
        if (isEmpty()) {
            return false;
        }
        char c11 = this.charBuf[this.bufPos];
        if (c11 < 'A' || c11 > 'Z') {
            if (c11 < 'a' || c11 > 'z') {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean matchesDigit() {
        char c11;
        if (isEmpty() || (c11 = this.charBuf[this.bufPos]) < '0' || c11 > '9') {
            return false;
        }
        return true;
    }

    public boolean matchesIgnoreCase(String str) throws IOException {
        bufferUp();
        int length = str.length();
        if (length > this.bufLength - this.bufPos) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (Character.toUpperCase(str.charAt(i11)) != Character.toUpperCase(this.charBuf[this.bufPos + i11])) {
                return false;
            }
        }
        return true;
    }

    public boolean matchesLetter() {
        if (isEmpty()) {
            return false;
        }
        char c11 = this.charBuf[this.bufPos];
        if (c11 < 'A' || c11 > 'Z') {
            if ((c11 < 'a' || c11 > 'z') && !Character.isLetter(c11)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean rangeEquals(int i11, int i12, String str) {
        return rangeEquals(this.charBuf, i11, i12, str);
    }

    public String consumeTo(String str) throws IOException {
        int iNextIndexOf = nextIndexOf(str);
        if (iNextIndexOf != -1) {
            String strCacheString = cacheString(this.charBuf, this.stringCache, this.bufPos, iNextIndexOf);
            this.bufPos += iNextIndexOf;
            return strCacheString;
        }
        if (this.bufLength - this.bufPos < str.length()) {
            return consumeToEnd();
        }
        int length = (this.bufLength - str.length()) + 1;
        char[] cArr = this.charBuf;
        String[] strArr = this.stringCache;
        int i11 = this.bufPos;
        String strCacheString2 = cacheString(cArr, strArr, i11, length - i11);
        this.bufPos = length;
        return strCacheString2;
    }

    public int nextIndexOf(CharSequence charSequence) throws IOException {
        bufferUp();
        char cCharAt = charSequence.charAt(0);
        int i11 = this.bufPos;
        while (i11 < this.bufLength) {
            if (cCharAt != this.charBuf[i11]) {
                do {
                    i11++;
                    if (i11 >= this.bufLength) {
                        break;
                    }
                } while (cCharAt != this.charBuf[i11]);
            }
            int i12 = i11 + 1;
            int length = (charSequence.length() + i12) - 1;
            int i13 = this.bufLength;
            if (i11 < i13 && length <= i13) {
                int i14 = i12;
                for (int i15 = 1; i14 < length && charSequence.charAt(i15) == this.charBuf[i14]; i15++) {
                    i14++;
                }
                if (i14 == length) {
                    return i11 - this.bufPos;
                }
            }
            i11 = i12;
        }
        return -1;
    }

    public CharacterReader(Reader reader) {
        this(reader, 32768);
    }

    public CharacterReader(String str) {
        this(new StringReader(str), str.length());
    }
}
