package com.chaoxing.reader.epub.nativeapi;

import com.fort.andjni.JniLib;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TextLineInfo {
    public int height;
    public int index;
    public int length;
    public int width;
    public WordInfo[] wordArr;

    /* renamed from: x */
    public int f88096x;

    /* renamed from: y */
    public int f88097y;

    public TextLineInfo() {
        JniLib.m107279cV(TextLineInfo.class, this, 130);
    }

    public WordInfo firstWordInfo() {
        WordInfo wordInfo = null;
        if (this.wordArr == null) {
            return null;
        }
        int i11 = 0;
        while (true) {
            WordInfo[] wordInfoArr = this.wordArr;
            if (i11 >= wordInfoArr.length || i11 == 1) {
                break;
            }
            wordInfo = wordInfoArr[i11];
            i11++;
        }
        return wordInfo;
    }

    public WordInfo lastWordInfo() {
        WordInfo[] wordInfoArr = this.wordArr;
        WordInfo wordInfo = null;
        if (wordInfoArr == null) {
            return null;
        }
        for (int length = wordInfoArr.length - 1; length >= 0; length--) {
            WordInfo[] wordInfoArr2 = this.wordArr;
            if (length == wordInfoArr2.length - 2) {
                break;
            }
            wordInfo = wordInfoArr2[length];
        }
        return wordInfo;
    }

    public String toString() {
        String str = "index:" + this.index + ", x:" + this.f88096x + ", y:" + this.f88097y + ", Width:" + this.width + ", Height:" + this.height + ", ";
        if (this.wordArr == null) {
            return str;
        }
        String str2 = "";
        int i11 = 0;
        while (true) {
            if (i11 >= this.wordArr.length) {
                return str2;
            }
            if (i11 == r3.length - 1) {
                str2 = str2 + "[" + str + this.wordArr[i11].toString() + "]";
            } else {
                str2 = str2 + "[" + str + this.wordArr[i11].toString() + "],";
            }
            i11++;
        }
    }

    public String toWordTextString() {
        StringBuilder sb2 = new StringBuilder();
        WordInfo[] wordInfoArr = this.wordArr;
        if (wordInfoArr != null) {
            for (WordInfo wordInfo : wordInfoArr) {
                sb2.append(wordInfo.toWord());
            }
        }
        return sb2.toString();
    }
}
