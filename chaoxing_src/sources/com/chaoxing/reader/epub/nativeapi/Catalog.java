package com.chaoxing.reader.epub.nativeapi;

import com.fort.andjni.JniLib;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Catalog {
    public Bookmark bookmark;
    public int endPage;
    public int index;
    public int level;
    public int startPage;
    public String title;

    public Catalog() {
        JniLib.m107279cV(Catalog.class, this, 120);
    }

    public Catalog copy() {
        Object objM107277cL = JniLib.m107277cL(Catalog.class, this, 119);
        if (objM107277cL == null) {
            return null;
        }
        return (Catalog) objM107277cL;
    }
}
