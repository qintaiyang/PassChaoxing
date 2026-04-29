package com.chaoxing.mobile.login.personalInfo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.contacts.C24133R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class GroupListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f59703a;

    /* renamed from: b */
    public List<Group> f59704b;

    /* renamed from: c */
    public LayoutInflater f59705c;

    /* renamed from: d */
    public InterfaceC16788c f59706d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f59707a;

        /* renamed from: b */
        public ImageView f59708b;

        /* renamed from: c */
        public TextView f59709c;

        /* renamed from: d */
        public TextView f59710d;

        /* renamed from: e */
        public TextView f59711e;

        public ViewHolder(View itemView) {
            super(itemView);
            this.f59707a = itemView;
            this.f59708b = (ImageView) itemView.findViewById(C8207R.id.ga_avatar);
            this.f59709c = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f59710d = (TextView) itemView.findViewById(C8207R.id.tv_content);
            this.f59711e = (TextView) itemView.findViewById(C24133R.id.tv_addedStatus);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.personalInfo.GroupListAdapter$a */
    public class ViewOnClickListenerC16786a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f59713a;

        public ViewOnClickListenerC16786a(final Group val$group) {
            this.f59713a = val$group;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (GroupListAdapter.this.f59706d == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (this.f59713a.getStatus_join() == 0) {
                GroupListAdapter.this.f59706d.mo65053b(this.f59713a);
            } else {
                this.f59713a.getStatus_join();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.personalInfo.GroupListAdapter$b */
    public class ViewOnClickListenerC16787b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f59715a;

        public ViewOnClickListenerC16787b(final Group val$group) {
            this.f59715a = val$group;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC16788c interfaceC16788c = GroupListAdapter.this.f59706d;
            if (interfaceC16788c != null) {
                interfaceC16788c.mo65052a(this.f59715a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.GroupListAdapter$c */
    public interface InterfaceC16788c {
        /* renamed from: a */
        void mo65052a(Group group);

        /* renamed from: b */
        void mo65053b(Group group);

        /* renamed from: c */
        void mo65054c(Group group);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Group> list = this.f59704b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public void m65055n(InterfaceC16788c onItemClickListener) {
        this.f59706d = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.f59705c.inflate(C24133R.layout.item_person_group_list, (ViewGroup) null));
    }

    public GroupListAdapter(Context context, List<Group> groupList) {
        this.f59703a = context;
        this.f59704b = groupList;
        this.f59705c = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ViewHolder viewHolder = (ViewHolder) holder;
        Group group = this.f59704b.get(position);
        if (group.getLogo_img() != null) {
            C26119y.m106942q(this.f59703a, group.getLogo_img().getLitimg(), viewHolder.f59708b, C25727R.drawable.ic_group_head_item);
        } else {
            viewHolder.f59708b.setImageResource(C25727R.drawable.ic_group_head_item);
        }
        viewHolder.f59709c.setText(group.getName());
        viewHolder.f59710d.setText(this.f59703a.getString(C8207R.string.grouplist_shared_with, Integer.valueOf(group.getMem_count())));
        if (group.getStatus_join() != 0 && group.getStatus_join() == 1) {
            viewHolder.f59711e.setTextColor(-3355444);
            viewHolder.f59711e.setText(this.f59703a.getString(C8207R.string.grouplist_joined));
            viewHolder.f59711e.setBackgroundResource(C8207R.drawable.border_radius_gray);
        } else {
            viewHolder.f59711e.setText(this.f59703a.getString(C8207R.string.grouplist_join));
            viewHolder.f59711e.setTextColor(-16737793);
            viewHolder.f59711e.setBackgroundResource(C8207R.drawable.border_radius_blue);
        }
        viewHolder.f59711e.setOnClickListener(new ViewOnClickListenerC16786a(group));
        viewHolder.f59707a.setOnClickListener(new ViewOnClickListenerC16787b(group));
    }
}
