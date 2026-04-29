package com.chaoxing.reader.epub.nativeapi;

import com.fort.andjni.JniLib;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Bookmark {
    public int contentId;
    public int fileId;
    public int offset;
    public int pageNumber;

    public Bookmark() {
        JniLib.m107279cV(Bookmark.class, this, 118);
    }

    public Bookmark copy() {
        Object objM107277cL = JniLib.m107277cL(Bookmark.class, this, 114);
        if (objM107277cL == null) {
            return null;
        }
        return (Bookmark) objM107277cL;
    }

    public boolean location(Bookmark bookmark) {
        return JniLib.m107280cZ(Bookmark.class, this, bookmark, 115);
    }

    public void reset() {
        JniLib.m107279cV(Bookmark.class, this, 116);
    }

    public String toString() {
        Object objM107277cL = JniLib.m107277cL(Bookmark.class, this, 117);
        if (objM107277cL == null) {
            return null;
        }
        return (String) objM107277cL;
    }
}
