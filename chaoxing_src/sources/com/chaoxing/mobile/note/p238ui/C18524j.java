package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18524j extends BaseAdapter {

    /* renamed from: a */
    public List<Group> f66884a;

    /* renamed from: b */
    public Context f66885b;

    /* renamed from: c */
    public b f66886c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.j$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f66887a;

        public a(final Group val$group) {
            this.f66887a = val$group;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18524j.this.f66886c != null) {
                C18524j.this.f66886c.mo69091T5(this.f66887a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.j$b */
    public interface b {
        /* renamed from: T5 */
        void mo69091T5(Group group);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.j$c */
    public class c {

        /* renamed from: a */
        public GroupAvatar f66889a;

        /* renamed from: b */
        public TextView f66890b;

        /* renamed from: c */
        public TextView f66891c;

        public c() {
        }
    }

    /* renamed from: b */
    public final void m72735b(Group group, GroupAvatar ga_avatar) {
        if (group == null) {
            ga_avatar.setImage(new ArrayList());
        }
        if (group.getLogo_img() != null) {
            ga_avatar.setImage(group.getLogo_img().getLitimg());
        } else {
            ga_avatar.setImage(group.getPhotoList());
        }
    }

    /* renamed from: c */
    public void m72736c(b cancelShieldListener) {
        this.f66886c = cancelShieldListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Group> list = this.f66884a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<Group> list = this.f66884a;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        c cVar;
        if (convertView == null) {
            cVar = new c();
            viewInflate = LayoutInflater.from(this.f66885b).inflate(C8207R.layout.item_dynamic_shield, (ViewGroup) null);
            cVar.f66889a = (GroupAvatar) viewInflate.findViewById(C8207R.id.ga_avatar);
            cVar.f66890b = (TextView) viewInflate.findViewById(C8207R.id.tv_GroupName);
            cVar.f66891c = (TextView) viewInflate.findViewById(C8207R.id.tv_attention);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        Group group = this.f66884a.get(position);
        m72735b(group, cVar.f66889a);
        cVar.f66890b.setText(group.getName());
        cVar.f66891c.setOnClickListener(new a(group));
        return viewInflate;
    }

    public C18524j(List<Group> list_group, Context context) {
        this.f66884a = list_group;
        this.f66885b = context;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
