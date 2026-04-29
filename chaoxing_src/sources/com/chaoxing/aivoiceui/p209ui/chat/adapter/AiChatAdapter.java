package com.chaoxing.aivoiceui.p209ui.chat.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40442a;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatAdapter extends RecyclerView.Adapter<AiBaseViewHolder> {

    /* renamed from: a */
    public final List<AbstractC40454m> f17869a = new ArrayList();

    /* renamed from: b */
    @DrawableRes
    public int f17870b = C5947R.drawable.cxai_ic_chat_robot_avatar;

    /* renamed from: c */
    public String f17871c;

    /* renamed from: d */
    public boolean f17872d;

    /* renamed from: e */
    public boolean f17873e;

    /* renamed from: f */
    public InterfaceC37685f f17874f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        ai_tip,
        ai_ask,
        ai_answer
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m20899s((AiBaseViewHolder) viewHolder, i11);
    }

    /* renamed from: B */
    public void m20893B(List<AbstractC40454m> list, DiffUtil.DiffResult diffResult) {
        this.f17869a.clear();
        this.f17869a.addAll(list);
        diffResult.dispatchUpdatesTo(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f17869a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        AbstractC40454m abstractC40454m = this.f17869a.get(i11);
        return abstractC40454m instanceof AbstractC40445d ? ItemType.ai_ask.ordinal() : abstractC40454m instanceof AbstractC40442a ? ItemType.ai_answer.ordinal() : abstractC40454m instanceof AiTipMessage ? ItemType.ai_tip.ordinal() : ItemType.ai_answer.ordinal();
    }

    /* renamed from: n */
    public void m20894n() {
        this.f17869a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public List<AbstractC40454m> m20895o() {
        return this.f17869a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11, @NonNull List list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m20900t((AiBaseViewHolder) viewHolder, i11, list);
    }

    /* renamed from: p */
    public AbstractC40454m m20896p(int i11) {
        if (i11 < 0 || i11 >= this.f17869a.size()) {
            return null;
        }
        return this.f17869a.get(i11);
    }

    /* renamed from: q */
    public List<AbstractC40454m> m20897q() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC40454m abstractC40454m : this.f17869a) {
            if (abstractC40454m.m164443G()) {
                arrayList.add(abstractC40454m);
            }
        }
        return arrayList;
    }

    /* renamed from: r */
    public int m20898r(AbstractC40454m abstractC40454m) {
        return this.f17869a.indexOf(abstractC40454m);
    }

    /* renamed from: s */
    public void m20899s(@NonNull AiBaseViewHolder aiBaseViewHolder, int i11) {
        AbstractC40454m abstractC40454m = this.f17869a.get(i11);
        abstractC40454m.m164498t0();
        aiBaseViewHolder.mo20881r(this.f17870b, this.f17872d);
        if (!TextUtils.isEmpty(this.f17871c)) {
            aiBaseViewHolder.mo20882s(this.f17871c, this.f17872d);
        }
        aiBaseViewHolder.m20891q(this.f17874f);
        aiBaseViewHolder.m20890p(this.f17873e);
        aiBaseViewHolder.mo20875j(abstractC40454m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public AiBaseViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == ItemType.ai_ask.ordinal() ? new AiAskViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_chat_ask, viewGroup, false)) : i11 == ItemType.ai_tip.ordinal() ? new AiTipViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_chat_tip, viewGroup, false)) : new AiAnswerViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_chat_answer, viewGroup, false), viewGroup.getMeasuredHeight());
    }

    /* renamed from: w */
    public void m20903w(InterfaceC37685f interfaceC37685f) {
        this.f17874f = interfaceC37685f;
    }

    /* renamed from: x */
    public void m20904x(boolean z11) {
        this.f17873e = z11;
        if (!z11) {
            Iterator<AbstractC40454m> it = this.f17869a.iterator();
            while (it.hasNext()) {
                it.next().m164473g0(false);
            }
        }
        notifyDataSetChanged();
    }

    /* renamed from: y */
    public void m20905y(List<AbstractC40454m> list, boolean z11) {
        if (!z11) {
            this.f17869a.clear();
            this.f17869a.addAll(list);
            notifyDataSetChanged();
        } else {
            if (list.isEmpty()) {
                return;
            }
            this.f17869a.addAll(list);
            notifyItemRangeInserted(this.f17869a.size() - list.size(), list.size());
        }
    }

    /* renamed from: z */
    public void m20906z(@DrawableRes int i11, boolean z11) {
        this.f17870b = i11;
        this.f17872d = z11;
    }

    /* renamed from: A */
    public void m20892A(String str, boolean z11) {
        if (!TextUtils.isEmpty(str)) {
            this.f17871c = str;
        }
        this.f17872d = z11;
    }

    /* renamed from: t */
    public void m20900t(@NonNull AiBaseViewHolder aiBaseViewHolder, int i11, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(aiBaseViewHolder, i11, list);
            return;
        }
        AbstractC40454m abstractC40454m = this.f17869a.get(i11);
        abstractC40454m.m164498t0();
        aiBaseViewHolder.mo20880o(abstractC40454m, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(@NonNull AiBaseViewHolder aiBaseViewHolder) {
        super.onViewRecycled(aiBaseViewHolder);
        aiBaseViewHolder.mo20879n();
    }
}
