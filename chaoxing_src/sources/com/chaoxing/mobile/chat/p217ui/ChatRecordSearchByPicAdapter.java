package com.chaoxing.mobile.chat.p217ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.ChatRecordSearchByPicItemBean;
import com.chaoxing.mobile.chat.widget.ChatRecordSearchDateHeader;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordSearchByPicAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public InterfaceC8861a f29852a;

    /* renamed from: b */
    public List<ChatRecordSearchByPicItemBean> f29853b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class MyLabelHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f29854a;

        public MyLabelHolder(TextView itemView) {
            super(itemView);
            this.f29854a = itemView;
        }

        /* renamed from: j */
        public void m34656j(ChatRecordSearchByPicItemBean itemBean) {
            this.f29854a.setText(itemBean.m32378e());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a */
        public ImageView f29856a;

        /* renamed from: b */
        public ImageView f29857b;

        /* renamed from: c */
        public InterfaceC8861a f29858c;

        /* renamed from: d */
        public ChatRecordSearchByPicItemBean f29859d;

        public MyViewHolder(View view, InterfaceC8861a listener) {
            super(view);
            this.f29856a = (ImageView) view.findViewById(C8207R.id.ivPicture);
            this.f29857b = (ImageView) view.findViewById(C8207R.id.ivVideo);
            this.f29858c = listener;
            view.setOnClickListener(this);
        }

        /* renamed from: j */
        public void m34657j(ChatRecordSearchByPicItemBean itemBean) {
            this.f29859d = itemBean;
            if (itemBean.m32380i() == null) {
                C26119y.m106942q(this.itemView.getContext(), itemBean.m32376c().getLitimg(), this.f29856a, C8207R.drawable.ic_default_image);
                this.f29857b.setVisibility(8);
            } else {
                C26119y.m106942q(this.itemView.getContext(), itemBean.m32380i().getAtt_video().getCoverUrl(), this.f29856a, C8207R.drawable.ic_default_image);
                this.f29857b.setVisibility(0);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC8861a interfaceC8861a = this.f29858c;
            if (interfaceC8861a != null) {
                interfaceC8861a.mo34658E6(view, this.f29859d);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByPicAdapter$a */
    public interface InterfaceC8861a {
        /* renamed from: E6 */
        void mo34658E6(View view, ChatRecordSearchByPicItemBean itemBean);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ChatRecordSearchByPicItemBean> list = this.f29853b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f29853b.get(position).m32377d().ordinal();
    }

    /* renamed from: n */
    public void m34655n(InterfaceC8861a itemClickListener) {
        this.f29852a = itemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == ChatRecordSearchByPicItemBean.ItemType.TYPE_LABEL.ordinal() ? new MyLabelHolder(new ChatRecordSearchDateHeader(parent.getContext())) : new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_chat_record_search_by_pic, (ViewGroup) null), this.f29852a);
    }

    public ChatRecordSearchByPicAdapter(List<ChatRecordSearchByPicItemBean> list, InterfaceC8861a itemClickListener) {
        this.f29852a = itemClickListener;
        this.f29853b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ChatRecordSearchByPicItemBean chatRecordSearchByPicItemBean = this.f29853b.get(position);
        if (chatRecordSearchByPicItemBean.m32377d() == ChatRecordSearchByPicItemBean.ItemType.TYPE_LABEL) {
            ((MyLabelHolder) holder).m34656j(chatRecordSearchByPicItemBean);
        } else {
            ((MyViewHolder) holder).m34657j(chatRecordSearchByPicItemBean);
        }
    }
}
