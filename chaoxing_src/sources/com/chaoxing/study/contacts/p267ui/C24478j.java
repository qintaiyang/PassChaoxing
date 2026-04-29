package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ChooseMember;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24478j extends ArrayAdapter<ChooseMember> {

    /* renamed from: a */
    public C25836a f92930a;

    /* renamed from: b */
    public LayoutInflater f92931b;

    /* renamed from: c */
    public b f92932c;

    /* renamed from: d */
    public Context f92933d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.j$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ChooseMember f92934a;

        public a(final ChooseMember val$member) {
            this.f92934a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C24478j.this.f92932c.mo98909a(this.f92934a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.j$b */
    public interface b {
        /* renamed from: a */
        void mo98909a(ChooseMember item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.j$c */
    public static class c {

        /* renamed from: a */
        public RelativeLayout f92936a;

        /* renamed from: b */
        public CircleImageView f92937b;

        /* renamed from: c */
        public GroupAvatar f92938c;

        /* renamed from: d */
        public ImageView f92939d;

        /* renamed from: e */
        public ImageView f92940e;

        /* renamed from: f */
        public TextView f92941f;

        /* renamed from: g */
        public TextView f92942g;

        /* renamed from: h */
        public TextView f92943h;
    }

    public C24478j(Context context, List<ChooseMember> memberList) {
        super(context, C24133R.layout.item_choose_member, memberList);
        this.f92930a = C25836a.m105597h();
        this.f92933d = context;
        this.f92931b = LayoutInflater.from(context);
    }

    /* renamed from: b */
    public void m100096b(b onItemOptionListener) {
        this.f92932c = onItemOptionListener;
    }

    /* renamed from: c */
    public final void m100097c(c holder, ChooseMember member) {
        holder.f92936a.setVisibility(8);
        holder.f92938c.setVisibility(8);
        holder.f92937b.setVisibility(8);
        holder.f92940e.setVisibility(8);
        holder.f92939d.setVisibility(8);
        holder.f92941f.setText(member.getDepartment().getName());
        holder.f92942g.setText("（部门）");
        holder.f92942g.setVisibility(0);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = this.f92931b.inflate(C24133R.layout.item_choose_member, parent, false);
            cVar = new c();
            cVar.f92936a = (RelativeLayout) convertView.findViewById(C24133R.id.rlAvatar);
            cVar.f92937b = (CircleImageView) convertView.findViewById(C24133R.id.ivAvatar);
            cVar.f92938c = (GroupAvatar) convertView.findViewById(C24133R.id.ivGroupAvatar);
            cVar.f92939d = (ImageView) convertView.findViewById(C24133R.id.ivEmail);
            cVar.f92940e = (ImageView) convertView.findViewById(C24133R.id.ivPhone);
            cVar.f92941f = (TextView) convertView.findViewById(C24133R.id.tvName);
            cVar.f92942g = (TextView) convertView.findViewById(C24133R.id.tvTag);
            cVar.f92943h = (TextView) convertView.findViewById(C24133R.id.tvDelete);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        ChooseMember chooseMember = (ChooseMember) getItem(position);
        if (chooseMember.getMemberType() == ChooseMember.MEMBER_TYPE.PERSONAL.ordinal()) {
            m100099e(cVar, chooseMember);
        } else if (chooseMember.getMemberType() == ChooseMember.MEMBER_TYPE.DEPARTMENT.ordinal()) {
            m100097c(cVar, chooseMember);
        } else if (chooseMember.getMemberType() == ChooseMember.MEMBER_TYPE.GROUP.ordinal()) {
            m100098d(cVar, chooseMember);
        }
        cVar.f92943h.setOnClickListener(new a(chooseMember));
        return convertView;
    }

    /* renamed from: d */
    public final void m100098d(c holder, ChooseMember member) {
        Group group = member.getGroup();
        holder.f92936a.setVisibility(0);
        holder.f92937b.setVisibility(8);
        holder.f92940e.setVisibility(8);
        holder.f92939d.setVisibility(8);
        if (group.getLogo_img() != null) {
            holder.f92938c.setImage(group.getLogo_img().getLitimg());
        } else {
            holder.f92938c.setImage(group.getPhotoList());
        }
        holder.f92938c.setVisibility(0);
        holder.f92941f.setText(group.getName());
        holder.f92942g.setText("（小组）");
        holder.f92942g.setVisibility(0);
    }

    /* renamed from: e */
    public final void m100099e(c holder, ChooseMember member) {
        ContactPersonInfo personal = member.getPersonal();
        holder.f92936a.setVisibility(0);
        holder.f92938c.setVisibility(8);
        holder.f92942g.setVisibility(8);
        if (personal.getType() == 2) {
            holder.f92937b.setVisibility(8);
            holder.f92939d.setVisibility(8);
            holder.f92940e.setVisibility(0);
            holder.f92941f.setText(personal.getPhone());
            return;
        }
        if (personal.getType() == 3) {
            holder.f92937b.setVisibility(8);
            holder.f92940e.setVisibility(8);
            holder.f92939d.setVisibility(0);
            holder.f92941f.setText(personal.getEmail());
            return;
        }
        holder.f92939d.setVisibility(8);
        holder.f92940e.setVisibility(8);
        C26119y.m106942q(this.f92933d, personal.getPic(), holder.f92937b, C25727R.drawable.icon_user_head_portrait);
        holder.f92937b.setVisibility(0);
        holder.f92941f.setText(personal.getName());
    }
}
