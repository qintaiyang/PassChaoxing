package com.chaoxing.reader.epub.nativeapi;

import com.fort.andjni.JniLib;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PageInfo {
    public Bookmark bookmark;
    public PageMediaInfo[] mediaInfo;
    public PageTextInfo textInfo;

    public PageInfo() {
        JniLib.m107279cV(PageInfo.class, this, 125);
    }

    public Bookmark getBookmark() {
        Object objM107277cL = JniLib.m107277cL(PageInfo.class, this, Integer.valueOf(InterfaceC32369r.f125218l0));
        if (objM107277cL == null) {
            return null;
        }
        return (Bookmark) objM107277cL;
    }

    public PageMediaInfo getPageMediaInfo(int x11, int y11) {
        PageMediaInfo[] pageMediaInfoArr = this.mediaInfo;
        if (pageMediaInfoArr == null) {
            return null;
        }
        for (PageMediaInfo pageMediaInfo : pageMediaInfoArr) {
            if (x11 >= pageMediaInfo.getLeft() && x11 <= pageMediaInfo.getRight() && y11 >= pageMediaInfo.getTop() && y11 <= pageMediaInfo.getBottom()) {
                return pageMediaInfo;
            }
        }
        return null;
    }

    public PageTextInfo getTextInfo() {
        return this.textInfo;
    }

    public void setBookmark(Bookmark bookmark) {
        this.bookmark = bookmark;
    }

    public void setTextInfo(PageTextInfo textInfo) {
        this.textInfo = textInfo;
    }
}
