package com.chaoxing.mobile.group.p230ui;

import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.note.bean.NoteReplyMoreBean;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.k3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15895k3 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public InterfaceC14165e f56389c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.k3$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteReplyMoreBean f56390a;

        public a(final NoteReplyMoreBean val$moreBean) {
            this.f56390a = val$moreBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C15895k3.this.f56389c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54576j(this.f56390a.getTopicReply());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 3;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_note_reply_more;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        m61403g((NoteReplyMoreBean) parcelable, baseViewHolder, i11);
    }

    /* renamed from: g */
    public void m61403g(NoteReplyMoreBean moreBean, BaseViewHolder baseViewHolder, int position) {
        ((TextView) baseViewHolder.m18688t(C8207R.id.tvReplyMore)).setOnClickListener(new a(moreBean));
        baseViewHolder.m18679a0(C8207R.id.bottomline, false);
        List<T> list = this.f150821b;
        if (list == 0 || list.isEmpty()) {
            return;
        }
        List<T> list2 = this.f150821b;
        if (((Parcelable) list2.get(list2.size() - 1)) == moreBean) {
            baseViewHolder.m18679a0(C8207R.id.bottomline, true);
        } else {
            baseViewHolder.m18679a0(C8207R.id.bottomline, false);
        }
    }

    /* renamed from: h */
    public void m61404h(InterfaceC14165e replyListener) {
        this.f56389c = replyListener;
    }
}
