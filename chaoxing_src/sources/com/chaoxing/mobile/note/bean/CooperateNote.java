package com.chaoxing.mobile.note.bean;

import com.chaoxing.mobile.note.NoteInfo;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CooperateNote implements Serializable {
    public UserInfo currentUser;
    public NoteInfo note;

    public UserInfo getCurrentUser() {
        return this.currentUser;
    }

    public NoteInfo getNote() {
        return this.note;
    }

    public void setCurrentUser(UserInfo currentUser) {
        this.currentUser = currentUser;
    }

    public void setNote(NoteInfo note) {
        this.note = note;
    }
}
