package com.chaoxing.mobile.note.p238ui;

import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteHeJiControlHeader;
import com.chaoxing.mobile.note.NoteInfo;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18553q0 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public c f67056c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.q0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f67057a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f67058b;

        public a(final int val$finalPosition, final ArrayList val$noteInfos) {
            this.f67057a = val$finalPosition;
            this.f67058b = val$noteInfos;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f67057a + 1 > this.f67058b.size() - 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (C18553q0.this.f67056c != null) {
                C18553q0.this.f67056c.mo72379b((NoteInfo) this.f67058b.get(this.f67057a + 1));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.q0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f67060a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f67061b;

        public b(final int val$finalPosition, final ArrayList val$noteInfos) {
            this.f67060a = val$finalPosition;
            this.f67061b = val$noteInfos;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f67060a - 1 < 0) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (C18553q0.this.f67056c != null) {
                C18553q0.this.f67056c.mo72378a((NoteInfo) this.f67061b.get(this.f67060a - 1));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.q0$c */
    public interface c {
        /* renamed from: a */
        void mo72378a(NoteInfo noteInfo);

        /* renamed from: b */
        void mo72379b(NoteInfo noteInfo);
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.view_note_heji_control;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 1100;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        m72838h((NoteHeJiControlHeader) parcelable, baseViewHolder);
    }

    /* renamed from: h */
    public void m72838h(NoteHeJiControlHeader note, BaseViewHolder baseViewHolder) {
        if (note == null) {
            return;
        }
        ImageView imageView = (ImageView) baseViewHolder.m18688t(C8207R.id.ivNext);
        ImageView imageView2 = (ImageView) baseViewHolder.m18688t(C8207R.id.ivPre);
        NoteInfo currentNote = note.getCurrentNote();
        ArrayList<NoteInfo> hejiNotes = note.getHejiNotes();
        if (currentNote == null || hejiNotes.isEmpty()) {
            imageView.setImageResource(C8207R.drawable.icon_note_heji_next_unable);
            imageView.setClickable(false);
            imageView2.setImageResource(C8207R.drawable.icon_note_heji_pre_unable);
            imageView2.setClickable(false);
            return;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= hejiNotes.size()) {
                i11 = 0;
                break;
            }
            NoteInfo noteInfo = hejiNotes.get(i11);
            if (noteInfo != null && C26117w.m106852d(noteInfo.getCid(), currentNote.getCid())) {
                break;
            } else {
                i11++;
            }
        }
        imageView.setImageResource(C8207R.drawable.icon_note_heji_next_able);
        imageView.setClickable(true);
        imageView.setOnClickListener(new a(i11, hejiNotes));
        imageView2.setImageResource(C8207R.drawable.icon_note_heji_pre_able);
        imageView2.setClickable(true);
        imageView2.setOnClickListener(new b(i11, hejiNotes));
        if (i11 <= 0) {
            imageView2.setImageResource(C8207R.drawable.icon_note_heji_pre_unable);
            imageView2.setClickable(false);
            imageView2.setOnClickListener(null);
        }
        if (i11 >= hejiNotes.size() - 1) {
            imageView.setImageResource(C8207R.drawable.icon_note_heji_next_unable);
            imageView.setClickable(false);
            imageView.setOnClickListener(null);
        }
    }

    /* renamed from: i */
    public void m72839i(c onHeJiControlListener) {
        this.f67056c = onHeJiControlListener;
    }
}
