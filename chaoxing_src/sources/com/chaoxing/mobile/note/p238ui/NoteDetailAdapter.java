package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.os.Parcelable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.NoteDetailHeader;
import com.chaoxing.mobile.note.NoteHeJiControlHeader;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.NoteText;
import com.chaoxing.mobile.note.bean.AttachmentList;
import com.chaoxing.mobile.note.bean.NoteReplyMoreBean;
import com.chaoxing.mobile.note.p238ui.C18553q0;
import com.chaoxing.mobile.note.widget.ViewNoteBody;
import com.chaoxing.mobile.study.home.mainpage.bean.Banner;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendNote;
import com.chaychan.adapter.MultipleItemRvAdapter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteDetailAdapter extends MultipleItemRvAdapter<Parcelable, BaseViewHolder> {

    /* renamed from: d1 */
    public static final int f64399d1 = 100;

    /* renamed from: e1 */
    public static final int f64400e1 = 200;

    /* renamed from: f1 */
    public static final int f64401f1 = 300;

    /* renamed from: g1 */
    public static final int f64402g1 = 400;

    /* renamed from: h1 */
    public static final int f64403h1 = 450;

    /* renamed from: i1 */
    public static final int f64404i1 = 500;

    /* renamed from: j1 */
    public static final int f64405j1 = 600;

    /* renamed from: k1 */
    public static final int f64406k1 = 700;

    /* renamed from: l1 */
    public static final int f64407l1 = 800;

    /* renamed from: m1 */
    public static final int f64408m1 = 900;

    /* renamed from: n1 */
    public static final int f64409n1 = 1000;

    /* renamed from: o1 */
    public static final int f64410o1 = 1100;

    /* renamed from: C0 */
    public C18566u0 f64411C0;

    /* renamed from: P0 */
    public C18506e1 f64412P0;

    /* renamed from: V0 */
    public C18522i1 f64413V0;

    /* renamed from: W0 */
    public C18553q0 f64414W0;

    /* renamed from: X */
    public Context f64415X;

    /* renamed from: X0 */
    public C18533l0 f64416X0;

    /* renamed from: Y */
    public boolean f64417Y;

    /* renamed from: Y0 */
    public C18494b1 f64418Y0;

    /* renamed from: Z */
    public InterfaceC17917a f64419Z;

    /* renamed from: Z0 */
    public C18498c1 f64420Z0;

    /* renamed from: a0 */
    public List<Parcelable> f64421a0;

    /* renamed from: a1 */
    public C18496c f64422a1;

    /* renamed from: b0 */
    public C18526j1 f64423b0;

    /* renamed from: b1 */
    public C18514g1 f64424b1;

    /* renamed from: c0 */
    public C18518h1 f64425c0;

    /* renamed from: c1 */
    public C18502d1 f64426c1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteDetailAdapter$a */
    public interface InterfaceC17917a {
        /* renamed from: g9 */
        void mo70101g9(TopicReply reply);
    }

    @Override // com.chaychan.adapter.MultipleItemRvAdapter
    /* renamed from: Z1 */
    public void mo60377Z1() {
        C18526j1 c18526j1 = new C18526j1();
        this.f64423b0 = c18526j1;
        this.f95652W.m167900b(c18526j1);
        C18518h1 c18518h1 = new C18518h1();
        this.f64425c0 = c18518h1;
        this.f95652W.m167900b(c18518h1);
        C18566u0 c18566u0 = new C18566u0();
        this.f64411C0 = c18566u0;
        this.f95652W.m167900b(c18566u0);
        C18496c c18496c = new C18496c();
        this.f64422a1 = c18496c;
        this.f95652W.m167900b(c18496c);
        C18522i1 c18522i1 = new C18522i1();
        this.f64413V0 = c18522i1;
        this.f95652W.m167900b(c18522i1);
        C18506e1 c18506e1 = new C18506e1();
        this.f64412P0 = c18506e1;
        this.f95652W.m167900b(c18506e1);
        C18533l0 c18533l0 = new C18533l0();
        this.f64416X0 = c18533l0;
        this.f95652W.m167900b(c18533l0);
        C18494b1 c18494b1 = new C18494b1();
        this.f64418Y0 = c18494b1;
        this.f95652W.m167900b(c18494b1);
        C18498c1 c18498c1 = new C18498c1();
        this.f64420Z0 = c18498c1;
        this.f95652W.m167900b(c18498c1);
        C18514g1 c18514g1 = new C18514g1();
        this.f64424b1 = c18514g1;
        this.f95652W.m167900b(c18514g1);
        C18502d1 c18502d1 = new C18502d1();
        this.f64426c1 = c18502d1;
        this.f95652W.m167900b(c18502d1);
        C18553q0 c18553q0 = new C18553q0();
        this.f64414W0 = c18553q0;
        this.f95652W.m167900b(c18553q0);
    }

    @Override // com.chaychan.adapter.MultipleItemRvAdapter
    /* renamed from: a2, reason: merged with bridge method [inline-methods] */
    public int mo60376Y1(Parcelable parcelable) {
        if (parcelable instanceof NoteDetailHeader) {
            NoteDetailHeader noteDetailHeader = (NoteDetailHeader) parcelable;
            if (noteDetailHeader.getNumber() == 0) {
                return 500;
            }
            return noteDetailHeader.getNumber() == 2 ? 900 : 600;
        }
        if (parcelable instanceof NoteText) {
            return 100;
        }
        if (parcelable instanceof NoteImage) {
            return 200;
        }
        if (parcelable instanceof AttachmentList) {
            return 300;
        }
        if (parcelable instanceof Banner) {
            return 800;
        }
        if (parcelable instanceof RecommendNote) {
            return 700;
        }
        if (parcelable instanceof NoteReplyMoreBean) {
            return 1000;
        }
        return parcelable instanceof TopicReply ? ((TopicReply) parcelable).getParent_id() == -1 ? 400 : 450 : parcelable instanceof NoteHeJiControlHeader ? 1100 : 400;
    }

    /* renamed from: c2 */
    public void m70082c2(C17328d contentItemListener) {
        this.f64425c0.m72727p(contentItemListener);
        this.f64411C0.m72974l(contentItemListener);
        this.f64418Y0.m72535h(contentItemListener);
    }

    /* renamed from: d2 */
    public void m70083d2(int from) {
        this.f64423b0.m72751t(from);
        this.f64412P0.m72628k(from);
    }

    /* renamed from: e2 */
    public void m70084e2(int visibility) {
        this.f64412P0.m72629l(visibility);
    }

    /* renamed from: f2 */
    public void m70085f2(boolean local) {
        this.f64411C0.m72975m(local);
    }

    /* renamed from: g2 */
    public void m70086g2(NoteInfo mNote) {
        this.f64411C0.m72976n(mNote);
        this.f64422a1.m72538g(mNote);
        this.f64420Z0.m72580t(mNote);
    }

    /* renamed from: h2 */
    public void m70087h2(ViewNoteBody.InterfaceC18969u noteBodyListener) {
        this.f64423b0.m72752u(noteBodyListener);
        this.f64412P0.m72630m(noteBodyListener);
    }

    /* renamed from: i2 */
    public void m70088i2(C18553q0.c onHeJiControlListener) {
        this.f64414W0.m72839i(onHeJiControlListener);
    }

    /* renamed from: j2 */
    public void m70089j2(int visibility) {
        this.f64412P0.m72631n(visibility);
    }

    /* renamed from: k2 */
    public void m70090k2(int count) {
        this.f64412P0.m72633p(count);
    }

    /* renamed from: l2 */
    public void m70091l2(InterfaceC14165e replyListener) {
        this.f64420Z0.m72581w(replyListener);
        this.f64424b1.m72680o(replyListener);
        this.f64426c1.m72606h(replyListener);
    }

    /* renamed from: m2 */
    public void m70092m2(long replyMeId) {
        this.f64420Z0.m72582x(replyMeId);
        this.f64424b1.m72681p(replyMeId);
    }

    /* renamed from: n2 */
    public void m70093n2(int replyOrder) {
        this.f64412P0.m72634q(replyOrder);
    }

    /* renamed from: o2 */
    public void m70094o2(boolean enable) {
        this.f64412P0.m72635r(enable);
    }

    /* renamed from: p2 */
    public void m70095p2(String personText, int personcount) {
        this.f64412P0.m72636s(personText, personcount);
    }

    /* renamed from: q2 */
    public void m70096q2(boolean showSign) {
        this.f64423b0.m72754w(showSign);
    }

    /* renamed from: r2 */
    public void m70097r2(InterfaceC17917a topOrNotListener) {
        this.f64419Z = topOrNotListener;
    }

    /* renamed from: s2 */
    public void m70098s2(UserAuth userAuth) {
        this.f64420Z0.m72571E(userAuth);
        this.f64424b1.m72683u(userAuth);
    }

    /* renamed from: t2 */
    public void m70099t2(OperationAuth mOperationAuth) {
        this.f64420Z0.m72572G(mOperationAuth);
        this.f64424b1.m72684v(mOperationAuth);
    }

    /* renamed from: u2 */
    public void m70100u2(boolean show) {
        this.f64412P0.m72638u(show);
    }

    public NoteDetailAdapter(@Nullable List<Parcelable> data) {
        super(data);
        m102893X1();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: W0 */
    public void onViewAttachedToWindow(BaseViewHolder holder) {
        int adapterPosition;
        super.onViewAttachedToWindow(holder);
        if (holder.getItemViewType() == 100) {
            TextView textView = (TextView) holder.m18688t(C8207R.id.tv_item);
            textView.setEnabled(false);
            textView.setEnabled(true);
        } else if (holder.getItemViewType() == 700 && (adapterPosition = holder.getAdapterPosition() - m18604k0()) >= 0 && adapterPosition < this.f16714A.size() && (this.f16714A.get(adapterPosition) instanceof RecommendNote)) {
            RecommendNote recommendNote = (RecommendNote) this.f16714A.get(adapterPosition);
            recommendNote.setTimeTag(System.currentTimeMillis());
            if (!ShowNoteFragmentNew2.f66044c4.contains(recommendNote)) {
                ShowNoteFragmentNew2.f66044c4.add(recommendNote);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b2, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(@NonNull BaseViewHolder holder) {
        int adapterPosition;
        super.onViewDetachedFromWindow(holder);
        if (holder.getItemViewType() == 700 && (adapterPosition = holder.getAdapterPosition() - m18604k0()) >= 0 && adapterPosition < this.f16714A.size()) {
            Object obj = this.f16714A.get(adapterPosition);
            if (obj instanceof RecommendNote) {
                RecommendNote recommendNote = (RecommendNote) obj;
                if (System.currentTimeMillis() - recommendNote.getTimeTag() < 1000) {
                    recommendNote.setTimeTag(0L);
                    if (ShowNoteFragmentNew2.f66044c4.contains(recommendNote)) {
                        ShowNoteFragmentNew2.f66044c4.remove(recommendNote);
                    }
                }
            }
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }
}
