package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.os.Bundle;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.notify.p239ui.SummaryDraftListFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_SUMMARY_DRAFT_LIST")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23112f extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        Bundle bundle = new Bundle();
        NoteBook noteBook = new NoteBook();
        noteBook.setName(this.f84530a.getString(C8207R.string.comment_draftbox));
        noteBook.setOpenedState(0);
        noteBook.setCid("-2");
        bundle.putParcelable("noteBook", noteBook);
        bundle.putInt(C10883e.f36843a, C10883e.f36870n0);
        C8107h.m31046a(this.f84530a, SummaryDraftListFragment.class, bundle);
    }

    public C23112f(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
