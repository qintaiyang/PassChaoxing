package com.chaoxing.mobile.note.p238ui;

import android.os.Parcelable;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteDetailHeader;
import com.chaoxing.mobile.note.NoteInfo;
import com.fanzhou.util.C26117w;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18522i1 extends AbstractC41484a<Parcelable, BaseViewHolder> {
    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.view_note_body_tip;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 900;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        m72733g(((NoteDetailHeader) parcelable).getmNote(), baseViewHolder);
    }

    /* renamed from: g */
    public void m72733g(final NoteInfo note, BaseViewHolder baseViewHolder) {
        if (note == null) {
            return;
        }
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.TvTopicEditTip);
        if (C26117w.m106865q(note.getUpdateText())) {
            textView.setVisibility(8);
        } else {
            textView.setText(note.getUpdateText());
            textView.setVisibility(0);
        }
    }
}
