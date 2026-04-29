package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.fanya.ui.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13195l1 extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f45228a;

    /* renamed from: b */
    public List<Clazz> f45229b;

    /* renamed from: c */
    public LayoutInflater f45230c;

    /* renamed from: d */
    public e f45231d;

    /* renamed from: e */
    public String f45232e;

    /* renamed from: f */
    public CourseAuthority f45233f;

    /* renamed from: g */
    public int f45234g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.l1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f45235a;

        public a(final Clazz val$clazz) {
            this.f45235a = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13195l1.this.f45231d != null) {
                C13195l1.this.f45231d.mo50521d(this.f45235a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.l1$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f45237a;

        public b(final Clazz val$clazz) {
            this.f45237a = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13195l1.this.f45231d != null) {
                C13195l1.this.f45231d.mo50520c(this.f45237a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.l1$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f45239a;

        public c(final Clazz val$clazz) {
            this.f45239a = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13195l1.this.f45231d != null) {
                C13195l1.this.f45231d.mo50522e(this.f45239a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.l1$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f45241a;

        public d(final Clazz val$clazz) {
            this.f45241a = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13195l1.this.f45231d != null) {
                C13195l1.this.f45231d.mo50518a(this.f45241a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.l1$e */
    public interface e {
        /* renamed from: a */
        void mo50518a(Clazz clazz);

        /* renamed from: b */
        boolean mo50519b();

        /* renamed from: c */
        void mo50520c(Clazz clazz);

        /* renamed from: d */
        void mo50521d(Clazz clazz);

        /* renamed from: e */
        void mo50522e(Clazz clazz);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.l1$f */
    public class f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f45243a;

        /* renamed from: b */
        public TextView f45244b;

        /* renamed from: c */
        public TextView f45245c;

        /* renamed from: d */
        public ImageView f45246d;

        /* renamed from: e */
        public ImageView f45247e;

        /* renamed from: f */
        public ImageView f45248f;

        public f(View itemView) {
            super(itemView);
            this.f45243a = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f45244b = (TextView) itemView.findViewById(C8207R.id.tv_member_count);
            this.f45245c = (TextView) itemView.findViewById(C8207R.id.invite_code);
            this.f45246d = (ImageView) itemView.findViewById(C8207R.id.iv_chat);
            this.f45247e = (ImageView) itemView.findViewById(C8207R.id.iv_discuss);
            this.f45248f = (ImageView) itemView.findViewById(C8207R.id.iv_statistic);
        }
    }

    /* renamed from: o */
    private SpannableString m50818o(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            ArrayList<Integer> arrayList = new ArrayList();
            m50819p(text, lightText, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + lightText.length(), 33);
            }
        }
        return span;
    }

    /* renamed from: p */
    private static List<Integer> m50819p(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m50819p(upperCase2, upperCase, iIndexOf + 1, result);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f45229b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new f(this.f45230c.inflate(C8207R.layout.item_teacher_clazz, parent, false));
    }

    /* renamed from: q */
    public void m50820q(CourseAuthority courseAuthority) {
        this.f45233f = courseAuthority;
    }

    /* renamed from: r */
    public void m50821r(int isMirror) {
        this.f45234g = isMirror;
    }

    /* renamed from: s */
    public void m50822s(e onItemOperationClickListener) {
        this.f45231d = onItemOperationClickListener;
    }

    /* renamed from: t */
    public void m50823t(String key) {
        this.f45232e = key;
    }

    /* renamed from: u */
    public final void m50824u(f holder, Clazz clazz) {
        String str = clazz.name;
        holder.f45244b.setText(this.f45228a.getResources().getString(C8207R.string.course_teacher_tag_student) + clazz.studentcount);
        holder.f45244b.setVisibility(0);
        SpannableString spannableString = new SpannableString(str);
        if (C26117w.m106865q(this.f45232e) || !str.contains(this.f45232e)) {
            holder.f45243a.setText(str);
        } else {
            holder.f45243a.setText(m50818o(str, this.f45232e, spannableString));
        }
        holder.f45246d.setVisibility(8);
        holder.f45246d.setOnClickListener(new a(clazz));
        holder.f45247e.setOnClickListener(new b(clazz));
        CourseAuthority courseAuthority = this.f45233f;
        if (courseAuthority == null || courseAuthority.getDiscuss() == 0) {
            holder.f45247e.setVisibility(8);
        } else {
            holder.f45247e.setVisibility(8);
        }
        holder.f45248f.setOnClickListener(new c(clazz));
        CourseAuthority courseAuthority2 = this.f45233f;
        if (courseAuthority2 == null || courseAuthority2.getStatistics() == 0) {
            holder.f45248f.setVisibility(8);
        } else {
            holder.f45248f.setVisibility(8);
        }
        e eVar = this.f45231d;
        if (eVar == null || !eVar.mo50519b()) {
            holder.f45245c.setVisibility(0);
        } else {
            holder.f45245c.setVisibility(8);
        }
        holder.f45245c.setOnClickListener(new d(clazz));
    }

    public C13195l1(Context context, List<Clazz> list) {
        this.f45228a = context;
        this.f45229b = list;
        this.f45230c = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof f) {
            m50824u((f) holder, this.f45229b.get(position));
        }
    }
}
