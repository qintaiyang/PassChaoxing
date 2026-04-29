package com.chaoxing.mobile.study.home.invitecode.search;

import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment;
import com.chaoxing.mobile.study.home.invitecode.search.InviteCodeSearchBar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class BaseInviteSearchFragment extends BaseFragment {

    /* renamed from: e */
    public InviteCodeSearchBar f81699e;

    /* renamed from: f */
    public TextView f81700f;

    /* renamed from: g */
    public View f81701g;

    /* renamed from: h */
    public RecyclerView f81702h;

    /* renamed from: i */
    public C22172c f81703i;

    /* renamed from: j */
    public final List<InviteCode> f81704j = new ArrayList();

    /* renamed from: k */
    public final C22172c.a f81705k = new C22170a();

    /* renamed from: l */
    public final InviteCodeSearchBar.InterfaceC22174a f81706l = new C22171b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment$a */
    public class C22170a implements C22172c.a {
        public C22170a() {
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment.C22172c.a
        /* renamed from: f0 */
        public void mo88277f0(InviteCode code, int position) {
            BaseInviteSearchFragment.this.mo88270p9(code);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment$b */
    public class C22171b implements InviteCodeSearchBar.InterfaceC22174a {
        public C22171b() {
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.search.InviteCodeSearchBar.InterfaceC22174a
        /* renamed from: a */
        public void mo88278a(String kw2) {
            BaseInviteSearchFragment.this.m88276s9(kw2);
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.search.InviteCodeSearchBar.InterfaceC22174a
        public void onCancel() {
            BaseInviteSearchFragment.this.f81699e.m88290b();
            BaseInviteSearchFragment.this.mo88267k9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment$c */
    public static class C22172c extends RecyclerView.Adapter<b> {

        /* renamed from: a */
        public final List<InviteCode> f81709a = new ArrayList();

        /* renamed from: b */
        public String f81710b;

        /* renamed from: c */
        public a f81711c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment$c$a */
        public interface a {
            /* renamed from: f0 */
            void mo88277f0(InviteCode code, int position);
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.invitecode.search.BaseInviteSearchFragment$c$b */
        public static class b extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f81712a;

            /* renamed from: b */
            public TextView f81713b;

            public b(@NonNull View itemView) {
                super(itemView);
                this.f81712a = (TextView) itemView.findViewById(C8207R.id.tv_title);
                this.f81713b = (TextView) itemView.findViewById(C8207R.id.tv_code);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f81709a.size();
        }

        /* renamed from: o */
        public final SpannableString m88281o(String name) {
            SpannableString spannableString = new SpannableString(name);
            if (!TextUtils.isEmpty(this.f81710b)) {
                ArrayList<Integer> arrayList = new ArrayList();
                m88280p(name, this.f81710b, 0, arrayList);
                for (Integer num : arrayList) {
                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#ff0099ff")), num.intValue(), num.intValue() + this.f81710b.length(), 33);
                }
            }
            return spannableString;
        }

        /* renamed from: q */
        public void m88282q(@NonNull b holder, final int position) {
            final InviteCode inviteCode = this.f81709a.get(position);
            holder.f81712a.setText(m88281o(inviteCode.getDisplayname()));
            holder.f81713b.setText(inviteCode.getDwcode());
            holder.f81713b.setVisibility(inviteCode.getIsshowcode() == 1 ? 0 : 8);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: tm.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseInviteSearchFragment.C22172c.m88279n(this.f146907a, inviteCode, position, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public b onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_micro_app_center_unit, parent, false));
        }

        /* renamed from: s */
        public void m88284s(List<InviteCode> dataList, String keyword) {
            this.f81710b = keyword;
            this.f81709a.clear();
            if (dataList != null) {
                this.f81709a.addAll(dataList);
            }
            notifyDataSetChanged();
        }

        /* renamed from: t */
        public void m88285t(a onItemClickListener) {
            this.f81711c = onItemClickListener;
        }

        /* renamed from: n */
        public static /* synthetic */ void m88279n(C22172c c22172c, InviteCode inviteCode, int i11, View view) {
            c22172c.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            a aVar = c22172c.f81711c;
            if (aVar != null) {
                aVar.mo88277f0(inviteCode, i11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        /* renamed from: p */
        public static void m88280p(String name, String key, int fromIndex, List<Integer> result) {
            String upperCase = key.toUpperCase();
            String upperCase2 = name.toUpperCase();
            int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
            if (iIndexOf >= 0) {
                result.add(Integer.valueOf(iIndexOf));
            }
            if (iIndexOf >= 0 && iIndexOf != upperCase2.length() - 1) {
                m88280p(upperCase2, upperCase, iIndexOf + 1, result);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            m88282q((b) holder, position);
        }
    }

    /* renamed from: k9 */
    public abstract void mo88267k9();

    /* renamed from: n9 */
    public abstract void mo88268n9();

    /* renamed from: o9 */
    public abstract void mo88269o9();

    /* renamed from: p9 */
    public abstract void mo88270p9(InviteCode inviteCode);

    /* renamed from: m9 */
    private void m88272m9() {
        this.f81702h.setLayoutManager(new LinearLayoutManager(getContext()));
        C22172c c22172c = new C22172c();
        this.f81703i = c22172c;
        this.f81702h.setAdapter(c22172c);
        this.f81703i.m88285t(this.f81705k);
        m88273l9();
        this.f81700f.setVisibility(8);
        this.f81699e.m88293e("");
        mo88269o9();
        mo88268n9();
    }

    /* renamed from: l9 */
    public void m88273l9() {
        this.f81701g.setVisibility(8);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f81699e = (InviteCodeSearchBar) view.findViewById(C8207R.id.view_search_header);
        this.f81702h = (RecyclerView) view.findViewById(C8207R.id.rv_invite);
        this.f81700f = (TextView) view.findViewById(C8207R.id.tv_empty);
        this.f81701g = view.findViewById(C8207R.id.loading_transparent);
        this.f81699e.setOnSearchCallback(this.f81706l);
        m88272m9();
    }

    /* renamed from: q9 */
    public void m88274q9() {
        this.f81699e.m88290b();
    }

    /* renamed from: r9 */
    public void m88275r9() {
        this.f81701g.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_invite_code_search, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: s9 */
    public final void m88276s9(String keyword) {
        int i11 = 8;
        if (TextUtils.isEmpty(keyword)) {
            this.f81703i.m88284s(new ArrayList(), "");
            this.f81700f.setVisibility(8);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (InviteCode inviteCode : this.f81704j) {
            if (inviteCode.getDisplayname().contains(keyword)) {
                arrayList.add(inviteCode);
            }
        }
        this.f81703i.m88284s(arrayList, keyword);
        TextView textView = this.f81700f;
        if (arrayList.isEmpty()) {
            i11 = 0;
        }
        textView.setVisibility(i11);
    }
}
