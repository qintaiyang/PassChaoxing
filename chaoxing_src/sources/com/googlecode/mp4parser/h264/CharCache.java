package com.googlecode.mp4parser.h264;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CharCache {
    private char[] cache;
    private int pos;

    public void append(String str) {
        char[] charArray = str.toCharArray();
        char[] cArr = this.cache;
        int length = cArr.length;
        int i11 = this.pos;
        int length2 = length - i11;
        if (charArray.length < length2) {
            length2 = charArray.length;
        }
        System.arraycopy(charArray, 0, cArr, i11, length2);
        this.pos += length2;
    }

    public void clear() {
        this.pos = 0;
    }

    public int length() {
        return this.pos;
    }

    public String toString() {
        return new String(this.cache, 0, this.pos);
    }

    public CharCache(int i11) {
        this.cache = new char[i11];
    }

    public void append(char c11) {
        int i11 = this.pos;
        char[] cArr = this.cache;
        if (i11 < cArr.length - 1) {
            cArr[i11] = c11;
            this.pos = i11 + 1;
        }
    }
}
