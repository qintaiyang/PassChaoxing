package com.chaoxing.mobile.study.home.invitecode.p251ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCodeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<InviteCode> f81725a;

    /* renamed from: b */
    public boolean f81726b;

    /* renamed from: c */
    public boolean f81727c;

    /* renamed from: d */
    public boolean f81728d;

    /* renamed from: e */
    public InviteCode f81729e;

    /* renamed from: f */
    public InterfaceC22176b f81730f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.ui.InviteCodeAdapter$a */
    public class ViewOnClickListenerC22175a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InviteCode f81731a;

        public ViewOnClickListenerC22175a(final InviteCode val$code) {
            this.f81731a = val$code;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (InviteCodeAdapter.this.f81730f != null && !CommonUtils.isFastClick()) {
                InviteCodeAdapter.this.f81730f.mo88212a(this.f81731a.getDwcode());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.ui.InviteCodeAdapter$b */
    public interface InterfaceC22176b {
        /* renamed from: a */
        void mo88212a(String inviteCode);
    }

    public InviteCodeAdapter() {
        this(false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.ui.InviteCodeAdapter$c */
    public static class C22177c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f81733a;

        /* renamed from: b */
        public TextView f81734b;

        /* renamed from: c */
        public TextView f81735c;

        public C22177c(View itemView) {
            super(itemView);
            this.f81733a = (ImageView) itemView.findViewById(C8207R.id.iv_delete);
            this.f81734b = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f81735c = (TextView) itemView.findViewById(C8207R.id.tv_code);
        }
    }

    public InviteCodeAdapter(boolean isRestore) {
        this.f81725a = new ArrayList();
        this.f81728d = true;
        this.f81726b = isRestore;
    }

    /* renamed from: A */
    public void m88297A(InviteCode inviteCode) {
        this.f81729e = inviteCode;
    }

    /* renamed from: B */
    public void m88298B(boolean selectedMode) {
        this.f81728d = selectedMode;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f81725a.size();
    }

    /* renamed from: o */
    public InviteCode m88299o() {
        for (InviteCode inviteCode : this.f81725a) {
            if (inviteCode.getIsActive() == 1) {
                return inviteCode;
            }
        }
        return null;
    }

    /* renamed from: p */
    public List<InviteCode> m88300p() {
        return this.f81725a;
    }

    /* renamed from: q */
    public List<InviteCode> m88301q() {
        return this.f81725a;
    }

    /* renamed from: r */
    public InviteCode m88302r(int position) {
        if (position < 0 || position >= this.f81725a.size()) {
            return null;
        }
        return this.f81725a.get(position);
    }

    /* renamed from: s */
    public boolean m88303s() {
        return this.f81727c;
    }

    /* renamed from: v */
    public void m88306v(String code) {
        Iterator<InviteCode> it = this.f81725a.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(code, it.next().getDwcode())) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: w */
    public void m88307w(List<InviteCode> inviteCodeList) {
        this.f81725a.clear();
        if (inviteCodeList != null) {
            this.f81725a.addAll(inviteCodeList);
        }
        notifyDataSetChanged();
    }

    /* renamed from: x */
    public void m88308x(boolean editMode) {
        this.f81727c = editMode;
    }

    /* renamed from: y */
    public void m88309y(InterfaceC22176b inviteCodeCallback) {
        this.f81730f = inviteCodeCallback;
    }

    /* renamed from: z */
    public final void m88310z(RecyclerView.ViewHolder holder, int position) {
        if (position != this.f81725a.size() - 1) {
            holder.itemView.setPadding(0, 0, 0, 0);
        } else {
            holder.itemView.setPadding(0, 0, 0, (int) C6514d.m23592a(C8104e.m30969l().m30979m(), 5.0f));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (this.f81726b) {
            m88305u((C22177c) holder, position);
        } else {
            m88304t((C22177c) holder, position);
        }
        m88310z(holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22177c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_pw_intive_code_list, parent, false));
    }

    /* renamed from: t */
    public final void m88304t(@NonNull C22177c viewHolder, int position) {
        InviteCode inviteCodeM88302r = m88302r(position);
        if (this.f81727c && inviteCodeM88302r.getCanDel() == 1) {
            viewHolder.f81733a.setVisibility(0);
            viewHolder.f81733a.setOnClickListener(new ViewOnClickListenerC22175a(inviteCodeM88302r));
        } else {
            viewHolder.f81733a.setVisibility(8);
            viewHolder.f81733a.setOnClickListener(null);
        }
        viewHolder.f81734b.setText(inviteCodeM88302r.getDisplayname());
        viewHolder.f81735c.setText(inviteCodeM88302r.getDwcode());
        if (this.f81729e == null) {
            if (this.f81728d && inviteCodeM88302r.getIsActive() == 1) {
                viewHolder.f81734b.setTextColor(-16737793);
                viewHolder.f81735c.setTextColor(-16737793);
            } else {
                viewHolder.f81734b.setTextColor(-13421773);
                viewHolder.f81735c.setTextColor(-6710887);
            }
        } else if (this.f81728d && Objects.equals(inviteCodeM88302r.getDwcode(), this.f81729e.getDwcode())) {
            viewHolder.f81734b.setTextColor(-16737793);
            viewHolder.f81735c.setTextColor(-16737793);
        } else {
            viewHolder.f81734b.setTextColor(-13421773);
            viewHolder.f81735c.setTextColor(-6710887);
        }
        if (!this.f81728d && Objects.equals(inviteCodeM88302r.getDwcode(), "000000")) {
            viewHolder.f81734b.setTextColor(-16737793);
            viewHolder.f81735c.setTextColor(-16737793);
        }
        if (inviteCodeM88302r.getIsshowcode() == 1) {
            viewHolder.f81735c.setVisibility(0);
        } else {
            viewHolder.f81735c.setVisibility(8);
        }
    }

    /* renamed from: u */
    public final void m88305u(@NonNull C22177c viewHolder, int position) {
        int i11;
        InviteCode inviteCodeM88302r = m88302r(position);
        viewHolder.f81734b.setText(inviteCodeM88302r.getDisplayname());
        viewHolder.f81735c.setText(inviteCodeM88302r.getDwcode());
        viewHolder.f81734b.setTextColor(-13421773);
        viewHolder.f81735c.setTextColor(-6710887);
        TextView textView = viewHolder.f81735c;
        if (inviteCodeM88302r.getIsshowcode() == 1) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
        viewHolder.f81733a.setVisibility(8);
    }
}
