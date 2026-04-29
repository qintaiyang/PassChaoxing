package com.chaoxing.mobile.group.branch;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.branch.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14124u extends ArrayAdapter<Group> {

    /* renamed from: a */
    public final GroupManager f48474a;

    /* renamed from: b */
    public Context f48475b;

    /* renamed from: c */
    public d f48476c;

    /* renamed from: d */
    public boolean f48477d;

    /* renamed from: e */
    public int f48478e;

    /* renamed from: f */
    public boolean f48479f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.u$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Group f48480a;

        public a(final Group val$folder) {
            this.f48480a = val$folder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            C14124u.this.f48476c.mo53229E(this.f48480a, checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.u$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f48482a;

        public b(final Group val$folder) {
            this.f48482a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C14124u.this.f48476c.mo53228D(this.f48482a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.u$c */
    public class c implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Group f48484a;

        public c(final Group val$group) {
            this.f48484a = val$group;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            C14124u.this.f48476c.mo53229E(this.f48484a, checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.u$d */
    public interface d {
        /* renamed from: D */
        void mo53228D(Group item);

        /* renamed from: E */
        void mo53229E(Group item, boolean checked);

        /* renamed from: a */
        boolean mo53230a(Group item);

        /* renamed from: b */
        int mo53231b();

        /* renamed from: c */
        boolean mo53232c(Group item);

        /* renamed from: z */
        boolean mo53233z(Group item);
    }

    public C14124u(Context context, List<Group> groupList, GroupManager groupManager) {
        super(context, C8207R.layout.item_group_selector2, groupList);
        this.f48479f = false;
        this.f48475b = context;
        this.f48474a = groupManager;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.u$e */
    public static class e {

        /* renamed from: a */
        public TextView f48486a;

        /* renamed from: b */
        public CheckBox f48487b;

        /* renamed from: c */
        public RoundedImageView f48488c;

        /* renamed from: d */
        public TextView f48489d;

        /* renamed from: e */
        public TextView f48490e;

        /* renamed from: f */
        public TextView f48491f;

        /* renamed from: g */
        public TextView f48492g;

        /* renamed from: h */
        public TextView f48493h;

        public e(View convertView) {
            this.f48487b = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f48488c = (RoundedImageView) convertView.findViewById(C8207R.id.ga_icon);
            this.f48489d = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f48490e = (TextView) convertView.findViewById(C8207R.id.tv_count);
            this.f48491f = (TextView) convertView.findViewById(C8207R.id.tv_self);
            this.f48492g = (TextView) convertView.findViewById(C8207R.id.tv_top);
            this.f48493h = (TextView) convertView.findViewById(C8207R.id.tvEnterFolder);
            this.f48486a = (TextView) convertView.findViewById(C8207R.id.tvContent);
        }
    }

    /* renamed from: b */
    public final void m54279b(e holder) {
        holder.f48490e.setVisibility(0);
        holder.f48493h.setVisibility(8);
        holder.f48493h.setOnClickListener(null);
        holder.f48488c.setVisibility(0);
        holder.f48489d.setVisibility(0);
        holder.f48489d.setTextColor(Color.parseColor("#FF333333"));
    }

    /* renamed from: d */
    public final void m54281d(e holder, final Group folder) {
        holder.f48486a.setVisibility(8);
        if (this.f48476c.mo53231b() == 1) {
            holder.f48487b.setVisibility(8);
            holder.f48487b.setEnabled(false);
        } else {
            if (this.f48479f) {
                holder.f48487b.setVisibility(8);
            } else {
                holder.f48487b.setVisibility(0);
            }
            holder.f48487b.setEnabled(false);
        }
        holder.f48487b.setOnCheckedChangeListener(null);
        holder.f48487b.setChecked(this.f48476c.mo53233z(folder));
        if (holder.f48487b.isEnabled()) {
            holder.f48487b.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f48487b.setOnCheckedChangeListener(new a(folder));
        } else {
            holder.f48487b.setButtonDrawable(C8207R.drawable.checkbox_unnable);
        }
        if (this.f48476c.mo53232c(folder)) {
            holder.f48493h.setVisibility(0);
            holder.f48490e.setVisibility(8);
            holder.f48493h.setOnClickListener(new b(folder));
        } else {
            holder.f48490e.setVisibility(0);
            holder.f48493h.setVisibility(8);
        }
        holder.f48488c.setImageResource(C8207R.drawable.ic_folder_course_group_42dp);
        holder.f48489d.setText(folder.getName());
        GroupManager groupManager = this.f48474a;
        if (groupManager == null) {
            holder.f48490e.setVisibility(8);
            return;
        }
        int iM53114H = groupManager.m53114H(folder);
        TextView textView = holder.f48490e;
        String str = "";
        if (iM53114H != 0) {
            str = iM53114H + "";
        }
        textView.setText(str);
    }

    /* renamed from: e */
    public void m54282e(int pFrom3) {
        this.f48478e = pFrom3;
    }

    /* renamed from: f */
    public final void m54283f(final e holder, final Group group) {
        if (this.f48476c.mo53231b() == 1) {
            holder.f48487b.setVisibility(8);
            holder.f48487b.setEnabled(false);
        } else {
            if (this.f48479f) {
                holder.f48487b.setVisibility(8);
            } else {
                holder.f48487b.setVisibility(0);
            }
            holder.f48487b.setEnabled(true);
        }
        holder.f48487b.setOnCheckedChangeListener(null);
        if (this.f48476c.mo53230a(group)) {
            holder.f48487b.setChecked(true);
            holder.f48487b.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
        } else {
            holder.f48487b.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f48487b.setChecked(this.f48476c.mo53233z(group));
            holder.f48487b.setOnCheckedChangeListener(new c(group));
        }
        if (group.getLogo_img() != null) {
            m54280c(holder.f48488c, group.getLogo_img().getLitimg(), C25727R.drawable.ic_group_head_item);
        }
        holder.f48489d.setText(group.getName());
        if (this.f48477d || this.f48478e == C10883e.f36889x) {
            holder.f48490e.setVisibility(0);
        } else {
            holder.f48490e.setVisibility(8);
        }
        if (this.f48478e == C10883e.f36889x) {
            holder.f48486a.setVisibility(8);
            if (group.isShowMemberCount()) {
                holder.f48490e.setText(group.getS_memCount2());
                return;
            } else {
                holder.f48490e.setText("");
                return;
            }
        }
        holder.f48490e.setText("");
        if (!group.isShowMemberCount()) {
            holder.f48486a.setVisibility(8);
            return;
        }
        holder.f48486a.setText(this.f48475b.getString(C8207R.string.grouplist_Sharedwith) + group.getS_memCount2() + this.f48475b.getString(C8207R.string.grouplist_people) + " ");
        holder.f48486a.setVisibility(0);
    }

    /* renamed from: g */
    public void m54284g(boolean onlyChoiceGroup) {
        this.f48477d = onlyChoiceGroup;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @NonNull
    public View getView(int position, View convertView, ViewGroup parent) {
        e eVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f48475b).inflate(C8207R.layout.item_group_selector2, (ViewGroup) null);
            eVar = new e(convertView);
            convertView.setTag(eVar);
        } else {
            eVar = (e) convertView.getTag();
        }
        if (eVar == null) {
            return convertView;
        }
        m54279b(eVar);
        Group group = (Group) getItem(position);
        if (group.getIsFolder() == 1) {
            m54281d(eVar, group);
        } else {
            m54283f(eVar, group);
        }
        if (group.getIsCreater() != 1 || this.f48478e == C10883e.f36889x) {
            eVar.f48491f.setVisibility(8);
        } else {
            eVar.f48491f.setVisibility(0);
        }
        if (group.getTop() == 0) {
            eVar.f48492g.setVisibility(8);
            return convertView;
        }
        eVar.f48492g.setText(this.f48475b.getString(C8207R.string.grouplist_Top));
        if (this.f48478e == C10883e.f36889x) {
            eVar.f48492g.setVisibility(8);
            return convertView;
        }
        eVar.f48492g.setVisibility(0);
        return convertView;
    }

    /* renamed from: h */
    public void m54285h(d selectorCallbacks) {
        this.f48476c = selectorCallbacks;
    }

    /* renamed from: c */
    public final void m54280c(ImageView ivAvatar, String avatarUrl, int placeholder) {
        C26119y.m106942q(ivAvatar.getContext(), ImageUrlBuilder.m98169l(avatarUrl).m98180k(120).m98171b(), ivAvatar, placeholder);
    }

    public C14124u(Context context, List<Group> groupList, GroupManager groupManager, boolean isCheckBoxShow) {
        super(context, C8207R.layout.item_group_selector2, groupList);
        this.f48475b = context;
        this.f48474a = groupManager;
        this.f48479f = isCheckBoxShow;
    }
}
