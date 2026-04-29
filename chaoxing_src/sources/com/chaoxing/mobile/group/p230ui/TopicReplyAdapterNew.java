package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.group.C14176h0;
import com.chaoxing.mobile.group.C14178i0;
import com.chaoxing.mobile.group.C14180j0;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.group.InterfaceC16019z;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.bean.IaskInfo;
import com.chaoxing.mobile.group.bean.TopicRewardHeader;
import com.chaoxing.mobile.note.bean.NoteReplyMoreBean;
import com.chaychan.adapter.MultipleItemRvAdapter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReplyAdapterNew extends MultipleItemRvAdapter<Parcelable, BaseViewHolder> {

    /* renamed from: C0 */
    public static final int f54733C0 = 0;

    /* renamed from: P0 */
    public static final int f54734P0 = 1;

    /* renamed from: V0 */
    public static final int f54735V0 = 2;

    /* renamed from: W0 */
    public static final int f54736W0 = 3;

    /* renamed from: X */
    public Context f54737X;

    /* renamed from: Y */
    public List<TopicReply> f54738Y;

    /* renamed from: Z */
    public C14176h0 f54739Z;

    /* renamed from: a0 */
    public C14180j0 f54740a0;

    /* renamed from: b0 */
    public C14178i0 f54741b0;

    /* renamed from: c0 */
    public C15895k3 f54742c0;

    /* renamed from: A2 */
    public void m60375A2(boolean show) {
        this.f54741b0.m54717G(show);
    }

    @Override // com.chaychan.adapter.MultipleItemRvAdapter
    /* renamed from: Z1 */
    public void mo60377Z1() {
        C14176h0 c14176h0 = new C14176h0();
        this.f54739Z = c14176h0;
        this.f95652W.m167900b(c14176h0);
        C14180j0 c14180j0 = new C14180j0();
        this.f54740a0 = c14180j0;
        this.f95652W.m167900b(c14180j0);
        C14178i0 c14178i0 = new C14178i0();
        this.f54741b0 = c14178i0;
        this.f95652W.m167900b(c14178i0);
        C15895k3 c15895k3 = new C15895k3();
        this.f54742c0 = c15895k3;
        this.f95652W.m167900b(c15895k3);
    }

    /* renamed from: a2 */
    public View m60378a2() {
        return this.f54741b0.m54720k();
    }

    @Override // com.chaychan.adapter.MultipleItemRvAdapter
    /* renamed from: b2, reason: merged with bridge method [inline-methods] */
    public int mo60376Y1(Parcelable parcelable) {
        if (parcelable instanceof TopicRewardHeader) {
            return 0;
        }
        return parcelable instanceof TopicReply ? ((TopicReply) parcelable).getParent_id() == -1 ? 1 : 2 : parcelable instanceof NoteReplyMoreBean ? 3 : 1;
    }

    /* renamed from: c2 */
    public int m60380c2() {
        return this.f54739Z.m54683p();
    }

    /* renamed from: d2 */
    public void m60381d2(boolean showFlag) {
        this.f54741b0.m54717G(showFlag);
    }

    /* renamed from: e2 */
    public void m60382e2(int visibility) {
        this.f54741b0.m54721l(visibility);
    }

    /* renamed from: f2 */
    public void m60383f2(String clazzInfo) {
        this.f54741b0.m54722m(clazzInfo);
    }

    /* renamed from: g2 */
    public void m60384g2(int from) {
        this.f54741b0.m54724o(from);
    }

    /* renamed from: h2 */
    public void m60385h2(Group pGroupInfo) {
        this.f54739Z.m54692y(pGroupInfo);
    }

    /* renamed from: i2 */
    public void m60386i2(IaskInfo pIaskInfo) {
        this.f54741b0.m54725p(pIaskInfo);
    }

    /* renamed from: j2 */
    public void m60387j2(boolean isReplyContent) {
        this.f54741b0.m54731v(isReplyContent);
    }

    /* renamed from: k2 */
    public void m60388k2(int visibility) {
        this.f54741b0.m54727r(visibility);
    }

    /* renamed from: l2 */
    public void m60389l2(double score) {
        this.f54741b0.m54728s(score);
    }

    /* renamed from: m2 */
    public void m60390m2(int visibility) {
        this.f54741b0.m54729t(visibility);
    }

    /* renamed from: n2 */
    public void m60391n2(int count) {
        this.f54741b0.m54732w(count);
    }

    /* renamed from: o2 */
    public void m60392o2(long replyId) {
        this.f54740a0.m54753q(replyId);
    }

    /* renamed from: p2 */
    public void m60393p2(InterfaceC14165e replyListener) {
        this.f54739Z.m54671R(replyListener);
        this.f54740a0.m54758w(replyListener);
        this.f54742c0.m61404h(replyListener);
    }

    /* renamed from: q2 */
    public void m60394q2(int replyOrder) {
        this.f54741b0.m54733x(replyOrder);
    }

    /* renamed from: r2 */
    public void m60395r2(boolean enable) {
        this.f54741b0.m54734y(enable);
    }

    /* renamed from: s2 */
    public void m60396s2(String personText, int personcount) {
        this.f54741b0.m54735z(personText, personcount);
    }

    /* renamed from: t2 */
    public void m60397t2(int visibility) {
        this.f54741b0.m54711A(visibility);
    }

    /* renamed from: u2 */
    public void m60398u2(boolean screenShowOrHide) {
        this.f54739Z.m54662I(screenShowOrHide);
    }

    /* renamed from: v2 */
    public void m60399v2(long replyId, boolean check) {
        this.f54739Z.m54663J(replyId, check);
    }

    /* renamed from: w2 */
    public void m60400w2(String kw2) {
        this.f54739Z.m54665L(kw2);
        this.f54740a0.m54754s(kw2);
    }

    /* renamed from: x2 */
    public void m60401x2(Topic topic) {
        this.f54739Z.m54669P(topic);
        this.f54741b0.m54713C(topic);
    }

    /* renamed from: y2 */
    public void m60402y2(InterfaceC16019z topicBodyListener) {
        this.f54741b0.m54714D(topicBodyListener);
    }

    /* renamed from: z2 */
    public void m60403z2(UserAuth userAuth) {
        this.f54740a0.m54759x(userAuth);
    }

    public TopicReplyAdapterNew(@Nullable List<Parcelable> data) {
        super(data);
        m102893X1();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return super.getItemId(position);
    }
}
