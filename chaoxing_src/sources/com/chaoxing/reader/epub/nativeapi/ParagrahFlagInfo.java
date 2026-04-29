package com.chaoxing.reader.epub.nativeapi;

import com.fort.andjni.JniLib;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ParagrahFlagInfo {
    public Bookmark paragrahEnd;
    public Bookmark paragrahStart;

    public ParagrahFlagInfo() {
        JniLib.m107279cV(ParagrahFlagInfo.class, this, Integer.valueOf(InterfaceC32369r.f125233q0));
    }

    public Bookmark getParagrahEnd() {
        return this.paragrahEnd;
    }

    public Bookmark getParagrahStart() {
        return this.paragrahStart;
    }

    public void setParagrahEnd(Bookmark paragrahEnd) {
        this.paragrahEnd = paragrahEnd;
    }

    public void setParagrahStart(Bookmark paragrahStart) {
        this.paragrahStart = paragrahStart;
    }
}
