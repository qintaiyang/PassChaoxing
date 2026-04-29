package com.chaoxing.reader.document;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LineInfo {
    public WordInfo wordInfo;
    public WordInfo[] words;
    public int index = 0;

    /* renamed from: x */
    public int f87553x = 0;

    /* renamed from: y */
    public int f87554y = 0;
    public int Width = 0;
    public int Height = 0;
    public int RealwordNum = 0;

    private void printArray(String tag, String[] array) {
        for (int i11 = 0; i11 < array.length; i11++) {
            if (tag == null || tag == "") {
                Log.d("PageWordInfo", array[i11]);
            } else {
                Log.d(tag, array[i11]);
            }
        }
    }

    public WordInfo getWordInfo(int offset) {
        int i11 = 0;
        while (true) {
            WordInfo[] wordInfoArr = this.words;
            if (i11 >= wordInfoArr.length) {
                break;
            }
            WordInfo wordInfo = wordInfoArr[i11];
            if (wordInfo.offset == offset) {
                this.wordInfo = wordInfo;
                break;
            }
            i11++;
        }
        return this.wordInfo;
    }

    public int allWordsWidth() {
        WordInfo[] wordInfoArr = this.words;
        if (wordInfoArr == null) {
            return this.Width;
        }
        int i11 = wordInfoArr[0].f87555x;
        WordInfo wordInfo = wordInfoArr[wordInfoArr.length - 1];
        return (wordInfo.f87555x + wordInfo.width) - i11;
    }

    public String firstWord() {
        String str = "";
        if (this.words == null) {
            return "";
        }
        for (int i11 = 0; i11 < this.words.length && i11 != 1; i11++) {
            str = str + String.valueOf((char) this.words[i11].WordUnicod);
        }
        return str;
    }

    public WordInfo firstWordInfo() {
        WordInfo wordInfo = null;
        if (this.words == null) {
            return null;
        }
        int i11 = 0;
        while (true) {
            WordInfo[] wordInfoArr = this.words;
            if (i11 >= wordInfoArr.length || i11 == 1) {
                break;
            }
            wordInfo = wordInfoArr[i11];
            i11++;
        }
        return wordInfo;
    }

    public WordInfo getLastWordInfo() {
        WordInfo[] wordInfoArr = this.words;
        if (wordInfoArr == null) {
            return null;
        }
        return wordInfoArr[wordInfoArr.length - 1];
    }

    public String getLineSubString(int sOffset, int eOffset) {
        String str = "";
        if (this.words == null) {
            return "";
        }
        int i11 = 0;
        while (true) {
            WordInfo[] wordInfoArr = this.words;
            if (i11 >= wordInfoArr.length) {
                return str;
            }
            int i12 = wordInfoArr[i11].offset;
            if (i12 >= sOffset && i12 <= eOffset) {
                str = str + String.valueOf((char) this.words[i11].WordUnicod);
            }
            i11++;
        }
    }

    public String lastWord() {
        WordInfo[] wordInfoArr = this.words;
        String str = "";
        if (wordInfoArr == null) {
            return "";
        }
        for (int length = wordInfoArr.length - 1; length >= 0 && length != this.words.length - 2; length--) {
            str = str + String.valueOf((char) this.words[length].WordUnicod);
        }
        return str;
    }

    public WordInfo lastWordInfo() {
        WordInfo[] wordInfoArr = this.words;
        WordInfo wordInfo = null;
        if (wordInfoArr == null) {
            return null;
        }
        for (int length = wordInfoArr.length - 1; length >= 0; length--) {
            WordInfo[] wordInfoArr2 = this.words;
            if (length == wordInfoArr2.length - 2) {
                break;
            }
            wordInfo = wordInfoArr2[length];
        }
        return wordInfo;
    }

    public String toLineWord() {
        String str = "";
        if (this.words == null) {
            return "";
        }
        for (int i11 = 0; i11 < this.words.length; i11++) {
            str = str + String.valueOf((char) this.words[i11].WordUnicod);
        }
        return str;
    }

    public String toString() {
        String str = "index:" + this.index + ", x:" + this.f87553x + ", y:" + this.f87554y + ", Width:" + this.Width + ", Height:" + this.Height + ", RealwordNum:" + this.RealwordNum + ", ";
        if (this.words == null) {
            return str;
        }
        String str2 = "";
        int i11 = 0;
        while (true) {
            if (i11 >= this.words.length) {
                return str2;
            }
            if (i11 == r3.length - 1) {
                str2 = str2 + "[" + str + this.words[i11].toString() + "]";
            } else {
                str2 = str2 + "[" + str + this.words[i11].toString() + "],";
            }
            i11++;
        }
    }

    public String toWord() {
        String str = "";
        if (this.words != null) {
            for (int i11 = 0; i11 < this.words.length; i11++) {
                str = str + this.words[i11].toWord();
            }
        }
        return str;
    }

    public String firstWordToRecord() {
        return firstWordInfo().toRecord();
    }

    public String lastWordToRecord() {
        return lastWordInfo().toRecord();
    }

    public void printLog(String tag) {
        printArray(tag, toString().split("],"));
    }

    public WordInfo getWordInfo(int offset, long contentID) {
        int i11 = 0;
        while (true) {
            WordInfo[] wordInfoArr = this.words;
            if (i11 >= wordInfoArr.length) {
                break;
            }
            WordInfo wordInfo = wordInfoArr[i11];
            if (wordInfo.offset == offset) {
                this.wordInfo = wordInfo;
                break;
            }
            i11++;
        }
        return this.wordInfo;
    }
}
