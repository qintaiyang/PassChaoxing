package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.widget.NoticeBaseItem;
import com.chaoxing.mobile.notify.widget.NoticeBodySecondItem;
import com.chaoxing.mobile.notify.widget.ViewNoticeBody;
import com.fanzhou.util.C26117w;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShowNoticeAdapter extends C19623l0 {

    /* renamed from: t */
    public NoticeBodySecondItem f71614t;

    /* renamed from: u */
    public TopicReplyOrder f71615u;

    /* renamed from: v */
    public ViewNoticeBody.InterfaceC19698n f71616v;

    /* renamed from: w */
    public InterfaceC19521a f71617w;

    /* renamed from: x */
    public boolean f71618x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        TYPE_NOTICE,
        TYPE_SORT_BAR,
        TYPE_REPLY
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ShowNoticeAdapter$a */
    public interface InterfaceC19521a {
        /* renamed from: a */
        void m77047a(boolean state);
    }

    /* renamed from: g0 */
    public final void m77033g0() {
        NoticeInfo noticeInfo = this.f71949s;
        if (noticeInfo == null || noticeInfo.getSourceType() != 1000 || this.f71618x) {
            this.f71614t.setReplyBarVisible(0);
        } else {
            this.f71614t.setReplyBarVisible(8);
        }
        NoticeInfo noticeInfo2 = this.f71949s;
        if (noticeInfo2 == null || !(noticeInfo2.getSourceType() == 4000 || this.f71949s.getSourceType() == 4001 || this.f71949s.getSourceType() == 4002)) {
            NoticeInfo noticeInfo3 = this.f71949s;
            if ((noticeInfo3 == null || !m77035i0(noticeInfo3.getS_praisecount())) && (!this.f71618x || super.getCount() <= 1)) {
                m77044r0(8);
            } else {
                m77044r0(0);
            }
        } else {
            m77044r0(8);
        }
        m77036j0();
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15885i3, android.widget.Adapter
    public int getCount() {
        NoticeInfo noticeInfo = this.f71949s;
        if (noticeInfo != null && noticeInfo.getIsRtf() == 1) {
            return (this.f71618x ? super.getCount() : 0) + 1;
        }
        NoticeInfo noticeInfo2 = this.f71949s;
        return ((noticeInfo2 == null || noticeInfo2.getReply() == null) ? 0 : this.f71949s.getReply().size()) + 1 + (this.f71618x ? super.getCount() : 0);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15885i3, android.widget.Adapter
    public Object getItem(int position) {
        NoticeInfo noticeInfo = this.f71949s;
        int size = (noticeInfo == null || noticeInfo.getReply() == null) ? 0 : this.f71949s.getReply().size();
        NoticeInfo noticeInfo2 = this.f71949s;
        int i11 = (noticeInfo2 == null || noticeInfo2.getIsRtf() != 1) ? size : 0;
        return position < i11 ? this.f71949s.getReply().get(position) : position == i11 ? "" : super.getItem((position - i11) - 1);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        NoticeInfo noticeInfo = this.f71949s;
        int size = (noticeInfo == null || noticeInfo.getReply() == null) ? 0 : this.f71949s.getReply().size();
        NoticeInfo noticeInfo2 = this.f71949s;
        int i11 = (noticeInfo2 == null || noticeInfo2.getIsRtf() != 1) ? size : 0;
        return position < i11 ? ItemType.TYPE_NOTICE.ordinal() : position == i11 ? ItemType.TYPE_SORT_BAR.ordinal() : ItemType.TYPE_REPLY.ordinal();
    }

    /* renamed from: h0 */
    public View m77034h0(int position, View convertView) throws Resources.NotFoundException {
        NoticeBaseItem noticeBaseItem = convertView instanceof NoticeBaseItem ? (NoticeBaseItem) convertView : new NoticeBaseItem(this.f56135c);
        NoticeInfo noticeInfo = (NoticeInfo) getItem(position);
        if (noticeInfo != null) {
            noticeBaseItem.setData(noticeInfo);
        }
        return noticeBaseItem;
    }

    /* renamed from: j0 */
    public final void m77036j0() {
        InterfaceC19521a interfaceC19521a = this.f71617w;
        if (interfaceC19521a != null) {
            NoticeInfo noticeInfo = this.f71949s;
            interfaceC19521a.m77047a((noticeInfo != null && m77035i0(noticeInfo.getS_praisecount())) || (this.f71618x && super.getCount() > 0));
        }
    }

    /* renamed from: k0 */
    public void m77037k0(InterfaceC19521a itemStateListener) {
        this.f71617w = itemStateListener;
    }

    /* renamed from: l0 */
    public void m77038l0(int visibility) {
        NoticeBodySecondItem noticeBodySecondItem = this.f71614t;
        if (noticeBodySecondItem != null) {
            noticeBodySecondItem.setLoadAllVisibility(visibility);
        }
    }

    /* renamed from: m0 */
    public void m77039m0(ViewNoticeBody.InterfaceC19698n noticeBodyListener) {
        this.f71616v = noticeBodyListener;
    }

    /* renamed from: n0 */
    public void m77040n0(int visibility) {
        NoticeBodySecondItem noticeBodySecondItem = this.f71614t;
        if (noticeBodySecondItem != null) {
            noticeBodySecondItem.setPraisePanelVisiable(visibility);
            m77033g0();
        }
    }

    /* renamed from: o0 */
    public void m77041o0(int order) {
        NoticeBodySecondItem noticeBodySecondItem = this.f71614t;
        if (noticeBodySecondItem != null) {
            noticeBodySecondItem.setReplyOrder(order);
        }
    }

    /* renamed from: p0 */
    public void m77042p0(boolean enable) {
        NoticeBodySecondItem noticeBodySecondItem = this.f71614t;
        if (noticeBodySecondItem != null) {
            noticeBodySecondItem.setReplyOrderEnable(enable);
        }
    }

    /* renamed from: q0 */
    public void m77043q0(int visibility) {
        NoticeBodySecondItem noticeBodySecondItem = this.f71614t;
        if (noticeBodySecondItem != null) {
            noticeBodySecondItem.setReplyOrderVisiable(visibility);
            m77033g0();
        }
    }

    /* renamed from: r0 */
    public void m77044r0(int visibility) {
        NoticeBodySecondItem noticeBodySecondItem = this.f71614t;
        if (noticeBodySecondItem != null) {
            noticeBodySecondItem.setRlPraiseUserVisibility(visibility);
        }
    }

    /* renamed from: s0 */
    public void m77045s0(boolean showComment) {
        this.f71618x = showComment;
    }

    /* renamed from: t0 */
    public void m77046t0(TopicReplyOrder mTopicReplyOrder) {
        this.f71615u = mTopicReplyOrder;
    }

    public ShowNoticeAdapter(Context context, List<TopicReply> replyList, OperationAuth operationAuth) {
        super(context, replyList, operationAuth);
        this.f71618x = true;
    }

    @Override // com.chaoxing.mobile.notify.p239ui.C19623l0
    /* renamed from: f0 */
    public void mo77032f0(NoticeInfo noticeInfo) {
        super.mo77032f0(noticeInfo);
        NoticeBodySecondItem noticeBodySecondItem = this.f71614t;
        if (noticeBodySecondItem != null) {
            noticeBodySecondItem.setData(noticeInfo);
            m77033g0();
        }
    }

    @Override // com.chaoxing.mobile.notify.p239ui.C19623l0, com.chaoxing.mobile.group.p230ui.C15885i3, android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        int itemViewType = getItemViewType(i11);
        if (itemViewType == ItemType.TYPE_NOTICE.ordinal()) {
            return m77034h0(i11, view);
        }
        View view2 = view;
        if (itemViewType == ItemType.TYPE_SORT_BAR.ordinal()) {
            if (view == null) {
                NoticeBodySecondItem noticeBodySecondItem = new NoticeBodySecondItem(viewGroup.getContext());
                this.f71614t = noticeBodySecondItem;
                view2 = noticeBodySecondItem;
            }
            this.f71614t.setData(this.f71949s);
            this.f71614t.setReplyOrder(this.f71615u.getOrders());
            this.f71614t.setNoticeBodyListener(this.f71616v);
            if (this.f71618x && super.getCount() > 1) {
                m77042p0(true);
                m77043q0(0);
            } else {
                m77043q0(8);
            }
            m77033g0();
            return view2;
        }
        if (itemViewType == ItemType.TYPE_REPLY.ordinal()) {
            return super.getView(i11, view, viewGroup);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ItemType.values().length;
    }

    /* renamed from: i0 */
    public final boolean m77035i0(String sPraiseCount) {
        if (!C26117w.m106865q(sPraiseCount) && !"0".equals(sPraiseCount.trim())) {
            return true;
        }
        return false;
    }
}
