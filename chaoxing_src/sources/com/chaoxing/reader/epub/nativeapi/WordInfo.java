package com.chaoxing.reader.epub.nativeapi;

import com.fort.andjni.JniLib;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WordInfo {
    public int bold;
    public int contentId;
    public int fontSize;
    public int height;
    public int index;
    public boolean italic;
    public int lineHeight;
    public int lineIndex;
    public int offset;
    public int titleType;
    public int totalWords;
    public int width;
    public int wordUnicode;

    /* renamed from: x */
    public int f88098x;

    /* renamed from: y */
    public int f88099y;

    public WordInfo() {
        JniLib.m107279cV(WordInfo.class, this, 134);
    }

    public String toString() {
        Object objM107277cL = JniLib.m107277cL(WordInfo.class, this, 131);
        if (objM107277cL == null) {
            return null;
        }
        return (String) objM107277cL;
    }

    public String toWord() {
        Object objM107277cL = JniLib.m107277cL(WordInfo.class, this, Integer.valueOf(InterfaceC32369r.f125242t0));
        if (objM107277cL == null) {
            return null;
        }
        return (String) objM107277cL;
    }

    public String unicodeToWord(int unicode) {
        Object objM107277cL = JniLib.m107277cL(WordInfo.class, this, Integer.valueOf(unicode), 133);
        if (objM107277cL == null) {
            return null;
        }
        return (String) objM107277cL;
    }
}
