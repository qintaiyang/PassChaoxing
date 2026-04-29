package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMembersAddAdapter extends BaseArrayRecyclerViewAdapter {

    /* renamed from: f */
    public Context f51982f;

    /* renamed from: g */
    public boolean f51983g;

    /* renamed from: h */
    public List<ContactPersonInfo> f51984h;

    /* renamed from: i */
    public InterfaceC14906a f51985i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f51986a;

        /* renamed from: b */
        public TextView f51987b;

        /* renamed from: c */
        public RoundedImageView f51988c;

        /* renamed from: d */
        public LinearLayout f51989d;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.f51989d = (LinearLayout) itemView.findViewById(C8207R.id.itemContainer);
            this.f51986a = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f51986a = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f51987b = (TextView) itemView.findViewById(C8207R.id.tv_role);
            this.f51988c = (RoundedImageView) itemView.findViewById(C8207R.id.ivAvatar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMembersAddAdapter$a */
    public interface InterfaceC14906a {
        /* renamed from: a */
        void mo57745a(View view, int position, ContactPersonInfo item);
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: u */
    public int mo26339u(int position) {
        return 0;
    }

    /* renamed from: B */
    public ContactPersonInfo m57739B(int position) {
        List<ContactPersonInfo> list = this.f51984h;
        if (list == null || position >= list.size()) {
            return null;
        }
        return this.f51984h.get(position);
    }

    /* renamed from: C */
    public void m57740C(List<ContactPersonInfo> data, boolean showAddMember) {
        this.f51984h = data;
        this.f51983g = showAddMember;
        notifyDataSetChanged();
    }

    /* renamed from: D */
    public void m57741D(InterfaceC14906a mOnItemViewClickListener) {
        this.f51985i = mOnItemViewClickListener;
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: r */
    public int mo26338r() {
        boolean z11 = this.f51983g;
        List<ContactPersonInfo> list = this.f51984h;
        if (list == null) {
            return 1;
        }
        return list.size() + (z11 ? 1 : 0);
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: x */
    public void mo26340x(@NonNull RecyclerView.ViewHolder holder, final int position) {
        ViewHolder viewHolder = (ViewHolder) holder;
        viewHolder.f51987b.setVisibility(8);
        viewHolder.f51988c.setScaleType(ImageView.ScaleType.CENTER_CROP);
        final ContactPersonInfo contactPersonInfoM57739B = m57739B(position);
        if (contactPersonInfoM57739B != null) {
            C26119y.m106942q(this.f51982f, contactPersonInfoM57739B.getPic(), viewHolder.f51988c, C25727R.drawable.icon_user_head_portrait);
            if (C26117w.m106852d(contactPersonInfoM57739B.getPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                viewHolder.f51987b.setText(this.f51982f.getString(C8207R.string.topiclist_code_Owner));
                viewHolder.f51987b.setBackgroundResource(C8207R.drawable.radius_0099ff_bl_br_3dp);
                viewHolder.f51987b.setVisibility(0);
            }
            C6784m.m24777m(viewHolder.f51986a, contactPersonInfoM57739B.getName());
        } else {
            viewHolder.f51988c.setImageResource(C25727R.drawable.ic_group_manager_add_member);
            viewHolder.f51988c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            C6784m.m24777m(viewHolder.f51986a, this.f51982f.getString(C8207R.string.add_group_merber));
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupMembersAddAdapter.m57738A(this.f56571a, position, contactPersonInfoM57739B, view);
            }
        });
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: y */
    public RecyclerView.ViewHolder mo26341y(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(this.f51982f).inflate(C8207R.layout.item_group_member_add, parent, false));
    }

    public GroupMembersAddAdapter(Context context) {
        this.f51982f = context;
    }

    /* renamed from: A */
    public static /* synthetic */ void m57738A(GroupMembersAddAdapter groupMembersAddAdapter, int i11, ContactPersonInfo contactPersonInfo, View view) {
        groupMembersAddAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC14906a interfaceC14906a = groupMembersAddAdapter.f51985i;
        if (interfaceC14906a != null) {
            interfaceC14906a.mo57745a(view, i11, contactPersonInfo);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
