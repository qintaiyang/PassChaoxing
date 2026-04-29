package com.chaoxing.aivoiceui.p176ui.chat.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7372a;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatAdapter extends RecyclerView.Adapter<AiBaseViewHolder> {

    /* renamed from: a */
    public final List<AbstractC7384m> f16142a = new ArrayList();

    /* renamed from: b */
    @DrawableRes
    public int f16143b = C5421R.drawable.cxai_ic_chat_robot_avatar;

    /* renamed from: c */
    public String f16144c;

    /* renamed from: d */
    public boolean f16145d;

    /* renamed from: e */
    public boolean f16146e;

    /* renamed from: f */
    public InterfaceC6246f f16147f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        ai_tip,
        ai_ask,
        ai_answer
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        m17640s((AiBaseViewHolder) viewHolder, i9);
    }

    /* renamed from: B */
    public void m17634B(List<AbstractC7384m> list, DiffUtil.DiffResult diffResult) {
        this.f16142a.clear();
        this.f16142a.addAll(list);
        diffResult.dispatchUpdatesTo(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16142a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i9) {
        AbstractC7384m abstractC7384m = this.f16142a.get(i9);
        return abstractC7384m instanceof AbstractC7375d ? ItemType.ai_ask.ordinal() : abstractC7384m instanceof AbstractC7372a ? ItemType.ai_answer.ordinal() : abstractC7384m instanceof AiTipMessage ? ItemType.ai_tip.ordinal() : ItemType.ai_answer.ordinal();
    }

    /* renamed from: n */
    public void m17635n() {
        this.f16142a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public List<AbstractC7384m> m17636o() {
        return this.f16142a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9, @NonNull List list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        m17641t((AiBaseViewHolder) viewHolder, i9, list);
    }

    /* renamed from: p */
    public AbstractC7384m m17637p(int i9) {
        if (i9 < 0 || i9 >= this.f16142a.size()) {
            return null;
        }
        return this.f16142a.get(i9);
    }

    /* renamed from: q */
    public List<AbstractC7384m> m17638q() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC7384m abstractC7384m : this.f16142a) {
            if (abstractC7384m.m24665G()) {
                arrayList.add(abstractC7384m);
            }
        }
        return arrayList;
    }

    /* renamed from: r */
    public int m17639r(AbstractC7384m abstractC7384m) {
        return this.f16142a.indexOf(abstractC7384m);
    }

    /* renamed from: s */
    public void m17640s(@NonNull AiBaseViewHolder aiBaseViewHolder, int i9) {
        AbstractC7384m abstractC7384m = this.f16142a.get(i9);
        abstractC7384m.m24720t0();
        aiBaseViewHolder.mo17622r(this.f16143b, this.f16145d);
        if (!TextUtils.isEmpty(this.f16144c)) {
            aiBaseViewHolder.mo17623s(this.f16144c, this.f16145d);
        }
        aiBaseViewHolder.m17632q(this.f16147f);
        aiBaseViewHolder.m17631p(this.f16146e);
        aiBaseViewHolder.mo17616j(abstractC7384m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public AiBaseViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return i9 == ItemType.ai_ask.ordinal() ? new AiAskViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_chat_ask, viewGroup, false)) : i9 == ItemType.ai_tip.ordinal() ? new AiTipViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_chat_tip, viewGroup, false)) : new AiAnswerViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_chat_answer, viewGroup, false), viewGroup.getMeasuredHeight());
    }

    /* renamed from: w */
    public void m17644w(InterfaceC6246f interfaceC6246f) {
        this.f16147f = interfaceC6246f;
    }

    /* renamed from: x */
    public void m17645x(boolean z9) {
        this.f16146e = z9;
        if (!z9) {
            Iterator<AbstractC7384m> it = this.f16142a.iterator();
            while (it.hasNext()) {
                it.next().m24695g0(false);
            }
        }
        notifyDataSetChanged();
    }

    /* renamed from: y */
    public void m17646y(List<AbstractC7384m> list, boolean z9) {
        if (!z9) {
            this.f16142a.clear();
            this.f16142a.addAll(list);
            notifyDataSetChanged();
        } else {
            if (list.isEmpty()) {
                return;
            }
            this.f16142a.addAll(list);
            notifyItemRangeInserted(this.f16142a.size() - list.size(), list.size());
        }
    }

    /* renamed from: z */
    public void m17647z(@DrawableRes int i9, boolean z9) {
        this.f16143b = i9;
        this.f16145d = z9;
    }

    /* renamed from: A */
    public void m17633A(String str, boolean z9) {
        if (!TextUtils.isEmpty(str)) {
            this.f16144c = str;
        }
        this.f16145d = z9;
    }

    /* renamed from: t */
    public void m17641t(@NonNull AiBaseViewHolder aiBaseViewHolder, int i9, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(aiBaseViewHolder, i9, list);
            return;
        }
        AbstractC7384m abstractC7384m = this.f16142a.get(i9);
        abstractC7384m.m24720t0();
        aiBaseViewHolder.mo17621o(abstractC7384m, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(@NonNull AiBaseViewHolder aiBaseViewHolder) {
        super.onViewRecycled(aiBaseViewHolder);
        aiBaseViewHolder.mo17620n();
    }
}
