package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.os.Bundle;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.NoteListCooperateFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_COOPERATE_NOTE_FOLDER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23121o extends AbstractC22898a {
    public C23121o(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        Bundle bundle = new Bundle();
        NoteBook noteBook = new NoteBook();
        noteBook.setName(this.f84530a.getString(C8207R.string.comment_cooperate_note));
        noteBook.setOpenedState(0);
        noteBook.setCid("-4");
        bundle.putParcelable("noteBook", noteBook);
        C8107h.m31046a(this.f84530a, NoteListCooperateFragment.class, bundle);
    }
}
