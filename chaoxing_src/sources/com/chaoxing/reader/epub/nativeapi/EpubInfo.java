package com.chaoxing.reader.epub.nativeapi;

import com.fort.andjni.JniLib;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubInfo {
    public String contributor;
    public byte[] coverData;
    public String coverPath;
    public String creator;
    public String description;
    public String identifier;
    public String language;
    public String publisher;
    public String subject;
    public String title;

    public EpubInfo() {
        JniLib.m107279cV(EpubInfo.class, this, 123);
    }

    public String toString() {
        Object objM107277cL = JniLib.m107277cL(EpubInfo.class, this, 122);
        if (objM107277cL == null) {
            return null;
        }
        return (String) objM107277cL;
    }
}
