package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.fanya.aphone.ui.course.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7375n extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f23444a;

    /* renamed from: b */
    public List<Knowledge> f23445b;

    /* renamed from: c */
    public LayoutInflater f23446c;

    /* renamed from: d */
    public b f23447d;

    /* renamed from: e */
    public String f23448e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.n$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f23449a;

        public a(final Knowledge val$knowledge) {
            this.f23449a = val$knowledge;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C7375n.this.f23447d != null) {
                C7375n.this.f23447d.mo26104a(this.f23449a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.n$b */
    public interface b {
        /* renamed from: a */
        void mo26104a(Knowledge knowledge);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.n$c */
    public class c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f23451a;

        /* renamed from: b */
        public TextView f23452b;

        /* renamed from: c */
        public TextView f23453c;

        public c(View itemView) {
            super(itemView);
            this.f23451a = itemView;
            this.f23452b = (TextView) itemView.findViewById(C8207R.id.tv_label);
            this.f23453c = (TextView) itemView.findViewById(C8207R.id.tv_content);
        }
    }

    /* renamed from: o */
    private SpannableString m27408o(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            ArrayList<Integer> arrayList = new ArrayList();
            m27409p(text, lightText, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + lightText.length(), 33);
            }
        }
        return span;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f23445b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new c(this.f23446c.inflate(C8207R.layout.item_search_knowledge, parent, false));
    }

    /* renamed from: q */
    public void m27410q(String key) {
        this.f23448e = key;
    }

    /* renamed from: r */
    public void m27411r(b onItemClickListener) {
        this.f23447d = onItemClickListener;
    }

    /* renamed from: s */
    public final void m27412s(c holder, Knowledge knowledge) {
        String str = knowledge.name;
        SpannableString spannableString = new SpannableString(str);
        holder.f23452b.setText(knowledge.label);
        holder.f23452b.setVisibility(0);
        if (C26117w.m106865q(this.f23448e)) {
            return;
        }
        if (!knowledge.name.toLowerCase().contains(this.f23448e.toLowerCase())) {
            holder.f23453c.setText(str);
        } else {
            holder.f23453c.setText(m27408o(str, this.f23448e, spannableString));
        }
    }

    public C7375n(Context context, List<Knowledge> list) {
        this.f23444a = context;
        this.f23445b = list;
        this.f23446c = LayoutInflater.from(context);
    }

    /* renamed from: p */
    private static List<Integer> m27409p(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        if (iIndexOf >= 0 && iIndexOf != text.length() - 1) {
            return m27409p(upperCase2, upperCase, iIndexOf + 1, result);
        }
        return result;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof c) {
            c cVar = (c) holder;
            Knowledge knowledge = this.f23445b.get(position);
            cVar.f23451a.setOnClickListener(new a(knowledge));
            m27412s(cVar, knowledge);
        }
    }
}
