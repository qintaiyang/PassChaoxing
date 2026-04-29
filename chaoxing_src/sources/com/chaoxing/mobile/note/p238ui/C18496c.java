package com.chaoxing.mobile.note.p238ui;

import android.content.res.Resources;
import android.os.Parcelable;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.AttachmentList;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18496c extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public NoteInfo f66575c;

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.view_note_body_attachment;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 300;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) throws Resources.NotFoundException {
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) baseViewHolder.m18688t(C8207R.id.attachmentLayout);
        attachmentViewLayout.setShowProgress(true);
        attachmentViewLayout.setAttachmentList(((AttachmentList) parcelable).getAttachmentList());
        C17351f.m67375k(attachmentViewLayout, !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f66575c.getCreaterPuid()));
        attachmentViewLayout.setShowTailView(false);
        attachmentViewLayout.setVideoAttachmentExpend(true);
        NoteInfo noteInfo = this.f66575c;
        if (noteInfo != null) {
            attachmentViewLayout.setCurrentId(noteInfo.getCid());
        }
        attachmentViewLayout.setFrom(C10883e.f36851e);
    }

    /* renamed from: g */
    public void m72538g(NoteInfo mNote) {
        this.f66575c = mNote;
    }
}
