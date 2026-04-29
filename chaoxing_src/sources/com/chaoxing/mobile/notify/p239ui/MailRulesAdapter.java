package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.bean.NoticeFilter;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MailRulesAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f70246a;

    /* renamed from: b */
    public final List<NoticeFilter> f70247b;

    /* renamed from: c */
    public InterfaceC19202a f70248c;

    /* renamed from: d */
    public boolean f70249d;

    /* renamed from: e */
    public int f70250e = 3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.MailRulesAdapter$a */
    public interface InterfaceC19202a {
        /* renamed from: a */
        void mo75647a(NoticeFilter info);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.MailRulesAdapter$b */
    public class C19203b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f70251a;

        /* renamed from: b */
        public TextView f70252b;

        /* renamed from: c */
        public ImageView f70253c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.MailRulesAdapter$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeFilter f70255a;

            public a(final NoticeFilter val$info) {
                this.f70255a = val$info;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (MailRulesAdapter.this.f70248c != null) {
                    MailRulesAdapter.this.f70248c.mo75647a(this.f70255a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C19203b(View itemView) {
            super(itemView);
            this.f70251a = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f70252b = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f70253c = (ImageView) itemView.findViewById(C8207R.id.iv_delete);
        }

        /* renamed from: j */
        public void m75648j(NoticeFilter info) {
            this.f70252b.setText(info.getName());
            if (info.getType() == 1) {
                C26119y.m106942q(MailRulesAdapter.this.f70246a, info.getPic(), this.f70251a, C25727R.drawable.icon_user_head_portrait);
            } else if (info.getType() == 3) {
                if (info.isFuncDept()) {
                    this.f70251a.setImageResource(C8207R.drawable.icon_functional_department);
                } else {
                    this.f70251a.setImageResource(C8207R.drawable.icon_search_result_dept);
                }
            }
            this.f70253c.setOnClickListener(new a(info));
        }
    }

    /* renamed from: r */
    public void m75646r(boolean isShowOnlyThree) {
        m75645q(isShowOnlyThree, 3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<NoticeFilter> list = this.f70247b;
        if (list == null) {
            return 0;
        }
        boolean z11 = this.f70249d;
        int size = list.size();
        return z11 ? Math.min(size, this.f70250e) : size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19203b(LayoutInflater.from(this.f70246a).inflate(C8207R.layout.item_notice_mail_rule, parent, false));
    }

    /* renamed from: p */
    public void m75644p(InterfaceC19202a itemClickListener) {
        this.f70248c = itemClickListener;
    }

    /* renamed from: q */
    public void m75645q(boolean isShowOnlyThree, int count) {
        this.f70249d = isShowOnlyThree;
        this.f70250e = count;
    }

    public MailRulesAdapter(Context context, List<NoticeFilter> dataList) {
        this.f70246a = context;
        this.f70247b = dataList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ((C19203b) holder).m75648j(this.f70247b.get(position));
    }
}
