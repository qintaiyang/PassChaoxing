package com.chaoxing.mobile.group.zhi;

import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.p230ui.C15895k3;
import com.chaoxing.mobile.group.zhi.bean.ReplyCountHeader;
import com.chaoxing.mobile.group.zhi.bean.ReplyInfoBean;
import com.chaoxing.mobile.note.bean.NoteReplyMoreBean;
import com.chaychan.adapter.MultipleItemRvAdapter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ZhiVideoReplyAdapter extends MultipleItemRvAdapter<Parcelable, BaseViewHolder> {

    /* renamed from: C0 */
    public static final int f57394C0 = 2;

    /* renamed from: P0 */
    public static final int f57395P0 = 3;

    /* renamed from: b0 */
    public static final int f57396b0 = 0;

    /* renamed from: c0 */
    public static final int f57397c0 = 1;

    /* renamed from: X */
    public C16057b f57398X;

    /* renamed from: Y */
    public C16061d f57399Y;

    /* renamed from: Z */
    public C16060c f57400Z;

    /* renamed from: a0 */
    public C15895k3 f57401a0;

    @Override // com.chaychan.adapter.MultipleItemRvAdapter
    /* renamed from: Z1 */
    public void mo60377Z1() {
        C16057b c16057b = new C16057b();
        this.f57398X = c16057b;
        this.f95652W.m167900b(c16057b);
        C16061d c16061d = new C16061d();
        this.f57399Y = c16061d;
        this.f95652W.m167900b(c16061d);
        C16060c c16060c = new C16060c();
        this.f57400Z = c16060c;
        this.f95652W.m167900b(c16060c);
        C15895k3 c15895k3 = new C15895k3();
        this.f57401a0 = c15895k3;
        this.f95652W.m167900b(c15895k3);
    }

    @Override // com.chaychan.adapter.MultipleItemRvAdapter
    /* renamed from: a2, reason: merged with bridge method [inline-methods] */
    public int mo60376Y1(Parcelable parcelable) {
        if (parcelable instanceof ReplyCountHeader) {
            return 0;
        }
        return parcelable instanceof ReplyInfoBean ? ((ReplyInfoBean) parcelable).getParent_id() == 0 ? 1 : 2 : parcelable instanceof NoteReplyMoreBean ? 3 : 1;
    }

    /* renamed from: b2 */
    public long m62151b2() {
        return this.f57398X.m62168j();
    }

    /* renamed from: c2 */
    public void m62152c2(int from) {
        this.f57400Z.m62190i(from);
    }

    /* renamed from: d2 */
    public void m62153d2(int count) {
        this.f57400Z.m62188g(count);
    }

    /* renamed from: e2 */
    public void m62154e2(int replyId) {
        this.f57399Y.m62196i(replyId);
    }

    /* renamed from: f2 */
    public void m62155f2(InterfaceC16056a replyListener) {
        this.f57398X.m62164A(replyListener);
        this.f57399Y.m62199l(replyListener);
    }

    /* renamed from: g2 */
    public void m62156g2(int replyOrder) {
        this.f57400Z.m62191j(replyOrder);
    }

    /* renamed from: h2 */
    public void m62157h2(long replyId, boolean check) {
        this.f57398X.m62179w(replyId, check);
    }

    /* renamed from: i2 */
    public void m62158i2(String kw2) {
        this.f57398X.m62180x(kw2);
        this.f57399Y.m62197j(kw2);
    }

    /* renamed from: j2 */
    public void m62159j2(UserAuth userAuth) {
        this.f57398X.m62165B(userAuth);
        this.f57399Y.m62200m(userAuth);
    }

    public ZhiVideoReplyAdapter(@Nullable List<Parcelable> data) {
        super(data);
        m102893X1();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return super.getItemId(position);
    }
}
