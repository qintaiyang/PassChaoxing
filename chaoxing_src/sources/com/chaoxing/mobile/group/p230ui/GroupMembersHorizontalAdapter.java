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
import com.chaoxing.mobile.group.GroupMember;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMembersHorizontalAdapter extends BaseArrayRecyclerViewAdapter {

    /* renamed from: f */
    public Context f51991f;

    /* renamed from: g */
    public boolean f51992g;

    /* renamed from: h */
    public List<GroupMember> f51993h;

    /* renamed from: i */
    public int f51994i;

    /* renamed from: j */
    public InterfaceC14907a f51995j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f51996a;

        /* renamed from: b */
        public TextView f51997b;

        /* renamed from: c */
        public RoundedImageView f51998c;

        /* renamed from: d */
        public LinearLayout f51999d;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.f51999d = (LinearLayout) itemView.findViewById(C8207R.id.itemContainer);
            this.f51996a = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f51997b = (TextView) itemView.findViewById(C8207R.id.tv_role);
            this.f51998c = (RoundedImageView) itemView.findViewById(C8207R.id.ivAvatar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMembersHorizontalAdapter$a */
    public interface InterfaceC14907a {
        /* renamed from: a */
        void mo57754a(View view, int position, GroupMember item);
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: u */
    public int mo26339u(int position) {
        return 0;
    }

    /* renamed from: B */
    public GroupMember m57747B(int position) {
        List<GroupMember> list = this.f51993h;
        if (list == null || position >= list.size()) {
            return null;
        }
        return this.f51993h.get(position);
    }

    /* renamed from: C */
    public void m57748C(List<GroupMember> data, boolean showAddMember) {
        this.f51993h = data;
        this.f51992g = showAddMember;
        notifyDataSetChanged();
    }

    /* renamed from: D */
    public void m57749D(InterfaceC14907a mOnItemViewClickListener) {
        this.f51995j = mOnItemViewClickListener;
    }

    /* renamed from: E */
    public void m57750E(int spanCount) {
        this.f51994i = spanCount;
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: r */
    public int mo26338r() {
        boolean z11 = this.f51992g;
        List<GroupMember> list = this.f51993h;
        if (list == null) {
            return 1;
        }
        return list.size() + (z11 ? 1 : 0);
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: x */
    public void mo26340x(@NonNull RecyclerView.ViewHolder holder, final int position) {
        ViewHolder viewHolder = (ViewHolder) holder;
        viewHolder.f51997b.setVisibility(8);
        viewHolder.f51998c.setScaleType(ImageView.ScaleType.CENTER_CROP);
        final GroupMember groupMemberM57747B = m57747B(position);
        if (groupMemberM57747B != null) {
            C26119y.m106942q(this.f51991f, groupMemberM57747B.getPic(), viewHolder.f51998c, C25727R.drawable.icon_user_head_portrait);
            if (groupMemberM57747B.getManager() == 5) {
                viewHolder.f51997b.setText(this.f51991f.getString(C8207R.string.topiclist_code_Owner));
                viewHolder.f51997b.setBackgroundResource(C8207R.drawable.radius_0099ff_bl_br_3dp);
                viewHolder.f51997b.setVisibility(0);
            } else if (groupMemberM57747B.getManager() == 1) {
                viewHolder.f51997b.setText(this.f51991f.getString(C8207R.string.topiclist_code_Admin));
                viewHolder.f51997b.setBackgroundResource(C8207R.drawable.radius_ff9500_bl_br_3dp);
                viewHolder.f51997b.setVisibility(0);
            }
            C6784m.m24777m(viewHolder.f51996a, groupMemberM57747B.getName());
        } else {
            viewHolder.f51998c.setImageResource(C25727R.drawable.ic_group_manager_add_member);
            viewHolder.f51998c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            C6784m.m24777m(viewHolder.f51996a, this.f51991f.getString(C8207R.string.add_group_merber));
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupMembersHorizontalAdapter.m57746A(this.f56592a, position, groupMemberM57747B, view);
            }
        });
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: y */
    public RecyclerView.ViewHolder mo26341y(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(this.f51991f).inflate(C8207R.layout.item_group_member_grid, parent, false));
    }

    public GroupMembersHorizontalAdapter(Context context) {
        this.f51991f = context;
    }

    /* renamed from: A */
    public static /* synthetic */ void m57746A(GroupMembersHorizontalAdapter groupMembersHorizontalAdapter, int i11, GroupMember groupMember, View view) {
        groupMembersHorizontalAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC14907a interfaceC14907a = groupMembersHorizontalAdapter.f51995j;
        if (interfaceC14907a != null) {
            interfaceC14907a.mo57754a(view, i11, groupMember);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
