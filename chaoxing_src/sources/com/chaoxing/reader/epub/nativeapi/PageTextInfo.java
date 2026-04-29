package com.chaoxing.reader.epub.nativeapi;

import com.fort.andjni.JniLib;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PageTextInfo {
    public int fileId;
    public TextLineInfo[] lineArr;

    public PageTextInfo() {
        JniLib.m107279cV(PageTextInfo.class, this, 128);
    }

    public String toString() {
        String str = "fileID:" + this.fileId + ", ";
        TextLineInfo[] textLineInfoArr = this.lineArr;
        if (textLineInfoArr == null || textLineInfoArr.length <= 0) {
            return "{" + str + C37850f.f139769d;
        }
        int i11 = 0;
        String str2 = "{";
        while (true) {
            if (i11 >= this.lineArr.length) {
                return str2 + C37850f.f139769d;
            }
            if (i11 == r5.length - 1) {
                str2 = str2 + "{" + str + this.lineArr[i11].toString() + C37850f.f139769d;
            } else {
                str2 = str2 + "{" + str + this.lineArr[i11].toString() + "},";
            }
            i11++;
        }
    }
}
