package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.SharePerson;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SharePersonAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: e */
    public static final int f36153e = 0;

    /* renamed from: f */
    public static final int f36154f = 1;

    /* renamed from: a */
    public List<SharePerson> f36155a;

    /* renamed from: b */
    public Context f36156b;

    /* renamed from: c */
    public C24207u f36157c;

    /* renamed from: d */
    public InterfaceC10722a f36158d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.SharePersonAdapter$a */
    public interface InterfaceC10722a {
        /* renamed from: a */
        void m40900a(SharePerson person);

        /* renamed from: b */
        void m40901b(SharePerson person);

        /* renamed from: c */
        UserFlower m40902c(SharePerson person);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.SharePersonAdapter$b */
    public class C10723b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f36159a;

        /* renamed from: b */
        public TextView f36160b;

        /* renamed from: c */
        public TextView f36161c;

        /* renamed from: d */
        public StatisUserDataView f36162d;

        /* renamed from: e */
        public TextView f36163e;

        public C10723b(View view) {
            super(view);
            this.f36159a = (RoundedImageView) view.findViewById(C8207R.id.ivLogo);
            this.f36160b = (TextView) view.findViewById(C8207R.id.tvName);
            this.f36161c = (TextView) view.findViewById(C8207R.id.tvContent);
            this.f36163e = (TextView) view.findViewById(C8207R.id.tv_attention);
            this.f36162d = (StatisUserDataView) view.findViewById(C8207R.id.flower);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f36155a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f36155a.get(position).getPuid()) ? 1 : 0;
    }

    /* renamed from: n */
    public final void m40896n(C10723b holder, SharePerson person, int position) {
        holder.f36163e.setVisibility(8);
    }

    /* renamed from: o */
    public final void m40897o(C10723b holder, SharePerson person, int position) {
        holder.f36162d.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 0 || viewType == 1) {
            return new C10723b(LayoutInflater.from(this.f36156b).inflate(C8207R.layout.item_rv_share_person, parent, false));
        }
        return null;
    }

    /* renamed from: p */
    public void m40898p(InterfaceC10722a onOptionListener) {
        this.f36158d = onOptionListener;
    }

    /* renamed from: q */
    public final void m40899q(C10723b holder, SharePerson person, int position) {
        Context context = this.f36156b;
        String photo = person.getUserInfo().getPhoto();
        RoundedImageView roundedImageView = holder.f36159a;
        int i11 = C25727R.drawable.icon_user_head_portrait;
        C26119y.m106944r(context, photo, roundedImageView, i11, i11);
        holder.f36160b.setText(person.getUserInfo().getRealname());
        if (C26117w.m106867s(person.getUserInfo().getSchoolname())) {
            holder.f36161c.setVisibility(8);
        } else {
            holder.f36161c.setVisibility(0);
            holder.f36161c.setText(person.getUserInfo().getSchoolname());
        }
        m40896n(holder, person, position);
        m40897o(holder, person, position);
    }

    public SharePersonAdapter(Context context, List<SharePerson> list) {
        this.f36156b = context;
        this.f36155a = list;
        this.f36157c = C24207u.m98746M(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        SharePerson sharePerson = this.f36155a.get(position);
        if (holder instanceof C10723b) {
            m40899q((C10723b) holder, sharePerson, position);
        }
    }
}
