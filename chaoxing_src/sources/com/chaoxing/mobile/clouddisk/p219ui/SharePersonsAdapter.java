package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SharePersonsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<ContactPersonInfo> f36165a;

    /* renamed from: b */
    public Context f36166b;

    /* renamed from: c */
    public C24207u f36167c;

    /* renamed from: d */
    public InterfaceC10724a f36168d;

    /* renamed from: e */
    public int f36169e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.SharePersonsAdapter$a */
    public interface InterfaceC10724a {
        /* renamed from: a */
        void mo40846a(ContactPersonInfo person);

        /* renamed from: b */
        void mo40847b(ContactPersonInfo person);

        /* renamed from: c */
        UserFlower mo40848c(ContactPersonInfo person);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.SharePersonsAdapter$b */
    public class C10725b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f36170a;

        /* renamed from: b */
        public TextView f36171b;

        /* renamed from: c */
        public TextView f36172c;

        public C10725b(View view) {
            super(view);
            this.f36170a = (RoundedImageView) view.findViewById(C8207R.id.ivLogo);
            this.f36171b = (TextView) view.findViewById(C8207R.id.tvName);
            this.f36172c = (TextView) view.findViewById(C8207R.id.tag);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f36165a.size();
    }

    /* renamed from: n */
    public void m40903n(InterfaceC10724a onOptionListener) {
        this.f36168d = onOptionListener;
    }

    /* renamed from: o */
    public final void m40904o(C10725b holder, ContactPersonInfo person, int position) {
        Context context = this.f36166b;
        String pic = person.getPic();
        RoundedImageView roundedImageView = holder.f36170a;
        int i11 = C25727R.drawable.icon_user_head_portrait;
        C26119y.m106944r(context, pic, roundedImageView, i11, i11);
        holder.f36171b.setText(person.getName());
        if (person.getManager() == 2) {
            holder.f36172c.setVisibility(0);
            holder.f36172c.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff56);
            holder.f36172c.setText(this.f36166b.getResources().getString(C8207R.string.cloud_creator));
        } else {
            if (person.getManager() != 1) {
                holder.f36172c.setVisibility(8);
                return;
            }
            holder.f36172c.setVisibility(0);
            holder.f36172c.setBackgroundResource(C8207R.drawable.bg_circular_bead_fffe9900);
            holder.f36172c.setText(this.f36166b.getResources().getString(C8207R.string.cloud_management));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View viewInflate = LayoutInflater.from(this.f36166b).inflate(C8207R.layout.item_rv_share_person, parent, false);
        if (this.f36169e == 1) {
            viewInflate = LayoutInflater.from(this.f36166b).inflate(C8207R.layout.item_rv_cloud_share_person, parent, false);
        }
        return new C10725b(viewInflate);
    }

    public SharePersonsAdapter(Context context, List<ContactPersonInfo> list, int type) {
        this.f36166b = context;
        this.f36165a = list;
        this.f36169e = type;
        this.f36167c = C24207u.m98746M(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ContactPersonInfo contactPersonInfo = this.f36165a.get(position);
        if (holder instanceof C10725b) {
            m40904o((C10725b) holder, contactPersonInfo, position);
        }
    }
}
