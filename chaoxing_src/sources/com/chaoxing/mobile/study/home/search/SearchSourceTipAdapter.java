package com.chaoxing.mobile.study.home.search;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SearchSourceTipAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f83680a;

    /* renamed from: b */
    public List<String> f83681b = new ArrayList();

    /* renamed from: c */
    public String f83682c;

    /* renamed from: d */
    public InterfaceC22643b f83683d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchSourceTipAdapter$a */
    public class ViewOnClickListenerC22642a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f83684a;

        public ViewOnClickListenerC22642a(final String val$word) {
            this.f83684a = val$word;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SearchSourceTipAdapter.this.f83683d != null) {
                SearchSourceTipAdapter.this.f83683d.mo90694a(this.f83684a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchSourceTipAdapter$b */
    public interface InterfaceC22643b {
        /* renamed from: a */
        void mo90694a(String word);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchSourceTipAdapter$c */
    public class C22644c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f83686a;

        public C22644c(View itemView) {
            super(itemView);
            this.f83686a = (TextView) itemView.findViewById(C8207R.id.tvWord);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.f83681b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m90691o(List<String> list) {
        this.f83681b.clear();
        if (list != null && !list.isEmpty()) {
            this.f83681b.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22644c(LayoutInflater.from(this.f83680a).inflate(C8207R.layout.item_source_search_word_tip, parent, false));
    }

    /* renamed from: p */
    public void m90692p(InterfaceC22643b onItemClickListener) {
        this.f83683d = onItemClickListener;
    }

    /* renamed from: q */
    public void m90693q(String searchWord) {
        this.f83682c = searchWord;
    }

    public SearchSourceTipAdapter(Context context) {
        this.f83680a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C22644c c22644c = (C22644c) holder;
        String str = this.f83681b.get(position);
        int iIndexOf = str.indexOf(this.f83682c);
        SpannableString spannableString = new SpannableString(str);
        if (iIndexOf >= 0) {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), iIndexOf, this.f83682c.length() + iIndexOf, 33);
        }
        c22644c.f83686a.setText(spannableString);
        c22644c.itemView.setOnClickListener(new ViewOnClickListenerC22642a(str));
    }
}
