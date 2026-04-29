package com.chaoxing.mobile.group.zhi;

import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.zhi.bean.ReplyInfoBean;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.zhi.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16061d extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public InterfaceC16056a f57484c;

    /* renamed from: d */
    public String f57485d;

    /* renamed from: e */
    public UserAuth f57486e;

    /* renamed from: f */
    public LayoutInflater f57487f;

    /* renamed from: g */
    public OperationAuth f57488g;

    /* renamed from: h */
    public int f57489h;

    /* renamed from: i */
    public SubReplyItemAdapter f57490i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.d$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57491a;

        /* renamed from: b */
        public final /* synthetic */ List f57492b;

        public a(final ReplyInfoBean val$reply, final List val$beanList) {
            this.f57491a = val$reply;
            this.f57492b = val$beanList;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC16056a interfaceC16056a = C16061d.this.f57484c;
            if (interfaceC16056a != null) {
                interfaceC16056a.mo62141m(this.f57491a, this.f57492b.size());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 2;
    }

    /* renamed from: g */
    public final ReplyInfoBean m62194g(int parent_id) {
        ReplyInfoBean replyInfoBean = null;
        if (parent_id < 0) {
            return null;
        }
        List<T> list = this.f150821b;
        if (list != 0 && !list.isEmpty()) {
            for (T t11 : this.f150821b) {
                if (t11 instanceof ReplyInfoBean) {
                    ReplyInfoBean replyInfoBean2 = (ReplyInfoBean) t11;
                    if (replyInfoBean2.getId() == parent_id) {
                        replyInfoBean = replyInfoBean2;
                    }
                }
            }
        }
        return replyInfoBean;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_reply_sub_list;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        this.f57487f = LayoutInflater.from(this.f150820a);
        m62198k((ReplyInfoBean) parcelable, baseViewHolder, i11);
    }

    /* renamed from: h */
    public final void m62195h(SwipeRecyclerView rvSubReply, List<ReplyInfoBean> beanList, ReplyInfoBean parentReply, int count) {
        SubReplyItemAdapter subReplyItemAdapter = new SubReplyItemAdapter(this.f150820a, beanList);
        this.f57490i = subReplyItemAdapter;
        subReplyItemAdapter.m62037E(this.f57484c);
        this.f57490i.m62039G(parentReply);
        this.f57490i.m62038F(this.f57486e);
        this.f57490i.m62046y(count);
        rvSubReply.setAdapter(this.f57490i);
    }

    /* renamed from: i */
    public void m62196i(int replyMeId) {
        this.f57489h = replyMeId;
    }

    /* renamed from: j */
    public void m62197j(String searchContent) {
        this.f57485d = searchContent;
    }

    /* renamed from: k */
    public final void m62198k(final ReplyInfoBean reply, BaseViewHolder baseViewHolder, int position) {
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) baseViewHolder.m18688t(C8207R.id.rv_reply_view);
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this.f150820a));
        ReplyInfoBean replyInfoBeanM62194g = m62194g(reply.getParent_id());
        if (replyInfoBeanM62194g != null) {
            List<ReplyInfoBean> secondComment = replyInfoBeanM62194g.getSecondComment();
            ArrayList arrayList = new ArrayList();
            if (secondComment == null || secondComment.isEmpty()) {
                return;
            }
            Iterator<ReplyInfoBean> it = secondComment.iterator();
            while (it.hasNext()) {
                it.next().setParent_id(replyInfoBeanM62194g.getId());
            }
            if (secondComment.size() > 4) {
                for (int i11 = 0; i11 < secondComment.size() && i11 != 4; i11++) {
                    arrayList.add(secondComment.get(i11));
                }
                m62195h(swipeRecyclerView, arrayList, replyInfoBeanM62194g, secondComment.size());
            } else {
                m62195h(swipeRecyclerView, secondComment, replyInfoBeanM62194g, secondComment.size());
            }
            TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyEditTip);
            textView.setText(String.format("共%s条回复", "" + secondComment.size()));
            textView.setOnClickListener(new a(reply, secondComment));
        }
    }

    /* renamed from: l */
    public void m62199l(InterfaceC16056a replyListener) {
        this.f57484c = replyListener;
    }

    /* renamed from: m */
    public void m62200m(UserAuth userAuth) {
        this.f57486e = userAuth;
    }

    /* renamed from: n */
    public void m62201n(OperationAuth mOperationAuth) {
        this.f57488g = mOperationAuth;
    }
}
