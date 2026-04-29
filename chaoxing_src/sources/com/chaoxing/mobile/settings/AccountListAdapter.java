package com.chaoxing.mobile.settings;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.SwitchAccountActivity;
import com.chaoxing.mobile.settings.account.LocalAccount;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import p915ra.AbstractC39494a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AccountListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public AbstractC39494a f80881a;

    /* renamed from: b */
    public InterfaceC21907e f80882b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.AccountListAdapter$a */
    public class ViewOnClickListenerC21903a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C21906d f80883a;

        public ViewOnClickListenerC21903a(final C21906d val$holder) {
            this.f80883a = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AccountListAdapter.this.f80882b.mo87470f(this.f80883a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.AccountListAdapter$b */
    public class ViewOnClickListenerC21904b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ LocalAccount f80885a;

        public ViewOnClickListenerC21904b(final LocalAccount val$account) {
            this.f80885a = val$account;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
            } else {
                AccountListAdapter.this.f80882b.mo87465a(this.f80885a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.AccountListAdapter$c */
    public class ViewOnClickListenerC21905c implements View.OnClickListener {
        public ViewOnClickListenerC21905c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AccountListAdapter.this.f80882b.mo87472h();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.AccountListAdapter$e */
    public interface InterfaceC21907e {
        /* renamed from: a */
        void mo87465a(LocalAccount account);

        /* renamed from: b */
        boolean mo87466b(@Nullable LocalAccount account);

        /* renamed from: c */
        String mo87467c(LocalAccount account);

        /* renamed from: d */
        boolean mo87468d(@Nullable LocalAccount account);

        /* renamed from: e */
        boolean mo87469e();

        /* renamed from: f */
        void mo87470f(RecyclerView.ViewHolder viewHolder);

        /* renamed from: g */
        boolean mo87471g(LocalAccount account);

        /* renamed from: h */
        void mo87472h();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.AccountListAdapter$d */
    public static class C21906d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f80888a;

        /* renamed from: b */
        public TextView f80889b;

        /* renamed from: c */
        public TextView f80890c;

        /* renamed from: d */
        public TextView f80891d;

        /* renamed from: e */
        public View f80892e;

        /* renamed from: f */
        public TextView f80893f;

        /* renamed from: g */
        public TextView f80894g;

        /* renamed from: h */
        public View f80895h;

        public C21906d(@NonNull View itemView) {
            super(itemView);
            this.f80888a = (ImageView) itemView.findViewById(C8207R.id.iv_avatar);
            this.f80889b = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f80890c = (TextView) itemView.findViewById(C8207R.id.tv_account);
            this.f80891d = (TextView) itemView.findViewById(C8207R.id.tv_current_account);
            this.f80892e = itemView.findViewById(C8207R.id.loading_view);
            this.f80893f = (TextView) itemView.findViewById(C8207R.id.tv_loading_text);
            this.f80894g = (TextView) itemView.findViewById(C8207R.id.tv_delete);
            this.f80895h = itemView.findViewById(C8207R.id.cover_view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f80881a.mo80457b();
    }

    /* renamed from: o */
    public final String m87461o(String account) {
        if (account == null) {
            return account;
        }
        if (account.length() != 11 && !TextUtils.isDigitsOnly(account)) {
            return account;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < account.length(); i11++) {
            char cCharAt = account.charAt(i11);
            if (i11 >= 3 && i11 <= 6) {
                cCharAt = '*';
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        return new C21906d(LayoutInflater.from(viewGroup.getContext()).inflate(C8207R.layout.item_account, viewGroup, false));
    }

    /* renamed from: p */
    public final void m87462p(C21906d holder, final LocalAccount account) {
        C26119y.m106942q(holder.itemView.getContext(), account.getAvatar(), holder.f80888a, C8207R.drawable.ic_avatar_75dp);
        holder.f80889b.setText(account.getName());
        holder.f80890c.setText(m87461o(account.getAccount()));
        holder.f80890c.setVisibility(0);
        holder.f80891d.setVisibility((!this.f80882b.mo87471g(account) || this.f80882b.mo87466b(account) || this.f80882b.mo87468d(account)) ? 8 : 0);
        String strMo87467c = this.f80882b.mo87467c(account);
        holder.f80893f.setText(strMo87467c);
        holder.f80892e.setVisibility(strMo87467c != null ? 0 : 8);
        holder.f80894g.setOnClickListener(new ViewOnClickListenerC21903a(holder));
        holder.f80894g.setVisibility((!this.f80882b.mo87469e() || this.f80882b.mo87471g(account)) ? 8 : 0);
        holder.f80895h.setVisibility((this.f80882b.mo87469e() && this.f80882b.mo87471g(account)) ? 0 : 8);
        holder.itemView.setOnClickListener((this.f80882b.mo87471g(account) || this.f80882b.mo87466b(account) || this.f80882b.mo87468d(account) || this.f80882b.mo87469e()) ? null : new ViewOnClickListenerC21904b(account));
    }

    /* renamed from: q */
    public void m87463q(InterfaceC21907e adapterCallback) {
        this.f80882b = adapterCallback;
    }

    /* renamed from: r */
    public final void m87464r(C21906d holder) {
        ComponentCallbacks2C5403c.m17355F(holder.f80888a).mo17512p(Integer.valueOf(C8207R.drawable.ic_add_50dp)).m17547m1(holder.f80888a);
        holder.f80889b.setText(C8207R.string.settings_add_account);
        ViewOnClickListenerC21905c viewOnClickListenerC21905c = null;
        holder.f80890c.setText((CharSequence) null);
        holder.f80890c.setVisibility(8);
        holder.f80891d.setVisibility(8);
        holder.f80892e.setVisibility(8);
        holder.f80894g.setVisibility(8);
        View view = holder.itemView;
        if (!this.f80882b.mo87466b(null) && !this.f80882b.mo87468d(null)) {
            viewOnClickListenerC21905c = new ViewOnClickListenerC21905c();
        }
        view.setOnClickListener(viewOnClickListenerC21905c);
    }

    public AccountListAdapter(SwitchAccountActivity.C21953j itemHolder) {
        this.f80881a = itemHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        if (this.f80881a.mo80459d(position) == -1) {
            m87462p((C21906d) viewHolder, (LocalAccount) this.f80881a.mo80456a(position));
        } else {
            m87464r((C21906d) viewHolder);
        }
    }
}
