package org.apache.http.util;

import java.io.Serializable;
import org.apache.http.protocol.HTTP;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CharArrayBuffer implements Serializable {
    private static final long serialVersionUID = -6208952725094867135L;
    private char[] buffer;
    private int len;

    public void append(char[] cArr, int i11, int i12) {
        int i13;
        if (cArr == null) {
            return;
        }
        if (i11 < 0 || i11 > cArr.length || i12 < 0 || (i13 = i11 + i12) < 0 || i13 > cArr.length) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("off: ");
            stringBuffer.append(i11);
            stringBuffer.append(" len: ");
            stringBuffer.append(i12);
            stringBuffer.append(" b.length: ");
            stringBuffer.append(cArr.length);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        if (i12 == 0) {
            return;
        }
        int i14 = this.len + i12;
        if (i14 > this.buffer.length) {
            expand(i14);
        }
        System.arraycopy(cArr, i11, this.buffer, this.len, i12);
        this.len = i14;
    }

    public void clear() {
        this.len = 0;
    }

    public int indexOf(int i11, int i12, int i13) {
        if (i12 < 0) {
            i12 = 0;
        }
        int i14 = this.len;
        if (i13 > i14) {
            i13 = i14;
        }
        if (i12 > i13) {
            return -1;
        }
        while (i12 < i13) {
            if (this.buffer[i12] == i11) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    private void expand(int i11) {
        char[] cArr = new char[Math.max(this.buffer.length << 1, i11)];
        System.arraycopy(this.buffer, 0, cArr, 0, this.len);
        this.buffer = cArr;
    }

    public char[] buffer() {
        return this.buffer;
    }

    public int capacity() {
        return this.buffer.length;
    }

    public char charAt(int i11) {
        return this.buffer[i11];
    }

    public void ensureCapacity(int i11) {
        if (i11 <= 0) {
            return;
        }
        int length = this.buffer.length;
        int i12 = this.len;
        if (i11 > length - i12) {
            expand(i12 + i11);
        }
    }

    public boolean isEmpty() {
        return this.len == 0;
    }

    public boolean isFull() {
        return this.len == this.buffer.length;
    }

    public int length() {
        return this.len;
    }

    public void setLength(int i11) {
        if (i11 >= 0 && i11 <= this.buffer.length) {
            this.len = i11;
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("len: ");
        stringBuffer.append(i11);
        stringBuffer.append(" < 0 or > buffer len: ");
        stringBuffer.append(this.buffer.length);
        throw new IndexOutOfBoundsException(stringBuffer.toString());
    }

    public String substring(int i11, int i12) {
        return new String(this.buffer, i11, i12 - i11);
    }

    public String substringTrimmed(int i11, int i12) {
        if (i11 < 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Negative beginIndex: ");
            stringBuffer.append(i11);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        if (i12 > this.len) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("endIndex: ");
            stringBuffer2.append(i12);
            stringBuffer2.append(" > length: ");
            stringBuffer2.append(this.len);
            throw new IndexOutOfBoundsException(stringBuffer2.toString());
        }
        if (i11 > i12) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("beginIndex: ");
            stringBuffer3.append(i11);
            stringBuffer3.append(" > endIndex: ");
            stringBuffer3.append(i12);
            throw new IndexOutOfBoundsException(stringBuffer3.toString());
        }
        while (i11 < i12 && HTTP.isWhitespace(this.buffer[i11])) {
            i11++;
        }
        while (i12 > i11 && HTTP.isWhitespace(this.buffer[i12 - 1])) {
            i12--;
        }
        return new String(this.buffer, i11, i12 - i11);
    }

    public char[] toCharArray() {
        int i11 = this.len;
        char[] cArr = new char[i11];
        if (i11 > 0) {
            System.arraycopy(this.buffer, 0, cArr, 0, i11);
        }
        return cArr;
    }

    public String toString() {
        return new String(this.buffer, 0, this.len);
    }

    public CharArrayBuffer(int i11) {
        if (i11 >= 0) {
            this.buffer = new char[i11];
            return;
        }
        throw new IllegalArgumentException("Buffer capacity may not be negative");
    }

    public int indexOf(int i11) {
        return indexOf(i11, 0, this.len);
    }

    public void append(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i11 = this.len + length;
        if (i11 > this.buffer.length) {
            expand(i11);
        }
        str.getChars(0, length, this.buffer, this.len);
        this.len = i11;
    }

    public void append(CharArrayBuffer charArrayBuffer, int i11, int i12) {
        if (charArrayBuffer == null) {
            return;
        }
        append(charArrayBuffer.buffer, i11, i12);
    }

    public void append(CharArrayBuffer charArrayBuffer) {
        if (charArrayBuffer == null) {
            return;
        }
        append(charArrayBuffer.buffer, 0, charArrayBuffer.len);
    }

    public void append(char c11) {
        int i11 = this.len + 1;
        if (i11 > this.buffer.length) {
            expand(i11);
        }
        this.buffer[this.len] = c11;
        this.len = i11;
    }

    public void append(byte[] bArr, int i11, int i12) {
        int i13;
        if (bArr == null) {
            return;
        }
        if (i11 < 0 || i11 > bArr.length || i12 < 0 || (i13 = i11 + i12) < 0 || i13 > bArr.length) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("off: ");
            stringBuffer.append(i11);
            stringBuffer.append(" len: ");
            stringBuffer.append(i12);
            stringBuffer.append(" b.length: ");
            stringBuffer.append(bArr.length);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        if (i12 == 0) {
            return;
        }
        int i14 = this.len;
        int i15 = i12 + i14;
        if (i15 > this.buffer.length) {
            expand(i15);
        }
        while (i14 < i15) {
            this.buffer[i14] = (char) (bArr[i11] & 255);
            i11++;
            i14++;
        }
        this.len = i15;
    }

    public void append(ByteArrayBuffer byteArrayBuffer, int i11, int i12) {
        if (byteArrayBuffer == null) {
            return;
        }
        append(byteArrayBuffer.buffer(), i11, i12);
    }

    public void append(Object obj) {
        append(String.valueOf(obj));
    }
}
