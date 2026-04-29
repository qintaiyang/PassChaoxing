package org.apache.http.message;

import kotlin.text.C36700v0;
import org.apache.http.util.CharArrayBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ParserCursor {
    private final int lowerBound;
    private int pos;
    private final int upperBound;

    public boolean atEnd() {
        return this.pos >= this.upperBound;
    }

    public int getLowerBound() {
        return this.lowerBound;
    }

    public int getPos() {
        return this.pos;
    }

    public int getUpperBound() {
        return this.upperBound;
    }

    public String toString() {
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(16);
        charArrayBuffer.append('[');
        charArrayBuffer.append(Integer.toString(this.lowerBound));
        charArrayBuffer.append(C36700v0.f136562f);
        charArrayBuffer.append(Integer.toString(this.pos));
        charArrayBuffer.append(C36700v0.f136562f);
        charArrayBuffer.append(Integer.toString(this.upperBound));
        charArrayBuffer.append(']');
        return charArrayBuffer.toString();
    }

    public void updatePos(int i11) {
        if (i11 < this.lowerBound) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("pos: ");
            stringBuffer.append(i11);
            stringBuffer.append(" < lowerBound: ");
            stringBuffer.append(this.lowerBound);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        if (i11 <= this.upperBound) {
            this.pos = i11;
            return;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("pos: ");
        stringBuffer2.append(i11);
        stringBuffer2.append(" > upperBound: ");
        stringBuffer2.append(this.upperBound);
        throw new IndexOutOfBoundsException(stringBuffer2.toString());
    }

    public ParserCursor(int i11, int i12) {
        if (i11 >= 0) {
            if (i11 <= i12) {
                this.lowerBound = i11;
                this.upperBound = i12;
                this.pos = i11;
                return;
            }
            throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
        }
        throw new IndexOutOfBoundsException("Lower bound cannot be negative");
    }
}
