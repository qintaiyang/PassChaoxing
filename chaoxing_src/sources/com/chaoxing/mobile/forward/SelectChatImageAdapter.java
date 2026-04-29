package com.chaoxing.mobile.forward;

import af.C0138e;
import af.C0139f;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.C9861b3;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.settings.C22002o;
import com.fanzhou.C25727R;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectChatImageAdapter extends RecyclerView.Adapter<C13420a> {

    /* renamed from: a */
    public List<ConversationInfo> f46104a;

    /* renamed from: b */
    public C8768q1 f46105b = C8768q1.m33732N0();

    /* renamed from: c */
    public Context f46106c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.SelectChatImageAdapter$a */
    public static class C13420a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ConversationAvatar2 f46107a;

        /* renamed from: b */
        public ImageView f46108b;

        public C13420a(@NonNull View itemView) {
            super(itemView);
            this.f46107a = (ConversationAvatar2) itemView.findViewById(C8207R.id.iv_icon);
            this.f46108b = (ImageView) itemView.findViewById(C8207R.id.iv_icon2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ConversationInfo> list = this.f46104a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public void m51712n(@NonNull C13420a holder, int position) {
        EMConversation conversation;
        ConversationInfo conversationInfo = this.f46104a.get(position);
        holder.f46107a.setVisibility(0);
        holder.f46108b.setVisibility(8);
        C0138e emConversation = conversationInfo.getEmConversation();
        if (emConversation == null && (conversation = EMClient.getInstance().chatManager().getConversation(conversationInfo.getId())) != null) {
            emConversation = new C0138e(conversation);
        }
        if (emConversation == null) {
            holder.f46107a.setImage(conversationInfo.getPic());
            return;
        }
        if (!emConversation.m687g()) {
            holder.f46107a.setImage(conversationInfo.getPic());
            return;
        }
        C0139f c0139fM33295m0 = C8717g0.m33295m0(conversationInfo.getId());
        if (c0139fM33295m0 == null) {
            return;
        }
        if (conversationInfo.isGroupGroup()) {
            holder.f46107a.setImageResource(C8207R.drawable.icon_chat_group_group);
            return;
        }
        if (conversationInfo.getType() != 11) {
            if (conversationInfo.getType() == 2) {
                holder.f46107a.setImage(this.f46105b.m33813I0(c0139fM33295m0, new ArrayList()));
                if (C22002o.m87784a().m87790f(this.f46106c)) {
                    holder.f46107a.setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
                    return;
                } else {
                    holder.f46107a.setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
                    return;
                }
            }
            return;
        }
        if (C8768q1.m33755k1(c0139fM33295m0)) {
            holder.f46107a.setImageResource(C8207R.drawable.icon_class_chat);
            return;
        }
        String title = conversationInfo.getTitle();
        if (!TextUtils.isEmpty(title) && title.length() > 4) {
            title = title.substring(0, 4);
        }
        holder.f46107a.setImageDrawable(new C9861b3(this.f46106c, title));
    }

    public SelectChatImageAdapter(Context context, List<ConversationInfo> mitemdata) {
        this.f46106c = context;
        this.f46104a = mitemdata;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C13420a onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C13420a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_select_chat_image, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m51712n((C13420a) holder, position);
    }
}
