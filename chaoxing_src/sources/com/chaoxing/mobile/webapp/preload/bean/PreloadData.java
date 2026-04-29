package com.chaoxing.mobile.webapp.preload.bean;

import com.chaoxing.mobile.note.NoteInfo;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PreloadData implements Serializable {
    private NoteInfo noteInfo;
    private String result;

    public PreloadData() {
    }

    public PreloadData(String result, NoteInfo noteInfo) {
        this.result = result;
        this.noteInfo = noteInfo;
    }

    public NoteInfo getNoteInfo() {
        return this.noteInfo;
    }

    public String getResult() {
        return this.result;
    }

    public void setNoteInfo(NoteInfo noteInfo) {
        this.noteInfo = noteInfo;
    }

    public void setResult(String result) {
        this.result = result;
    }
}
