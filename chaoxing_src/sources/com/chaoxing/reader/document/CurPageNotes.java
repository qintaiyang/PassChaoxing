package com.chaoxing.reader.document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CurPageNotes {
    public NoteInfo[] Notes;
    public int maxID;

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("maxID:");
        sb2.append(this.maxID);
        sb2.append(", NoteInfo[]:");
        NoteInfo[] noteInfoArr = this.Notes;
        sb2.append(noteInfoArr == null ? "null" : Integer.valueOf(noteInfoArr.length));
        return sb2.toString();
    }
}
