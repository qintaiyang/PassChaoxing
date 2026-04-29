package com.chaoxing.fanya.aphone.p212ui.course;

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
/* renamed from: com.chaoxing.fanya.aphone.ui.course.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7329m extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f23340a;

    /* renamed from: b */
    public List<Clazz> f23341b;

    /* renamed from: c */
    public LayoutInflater f23342c;

    /* renamed from: d */
    public d f23343d;

    /* renamed from: e */
    public String f23344e;

    /* renamed from: f */
    public CourseAuthority f23345f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.m$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f23346a;

        public a(final Clazz val$clazz) {
            this.f23346a = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C7329m.this.f23343d != null) {
                C7329m.this.f23343d.m27254d(this.f23346a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.m$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f23348a;

        public b(final Clazz val$clazz) {
            this.f23348a = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C7329m.this.f23343d != null) {
                C7329m.this.f23343d.m27253c(this.f23348a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.m$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f23350a;

        public c(final Clazz val$clazz) {
            this.f23350a = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C7329m.this.f23343d != null) {
                C7329m.this.f23343d.m27255e(this.f23350a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.m$d */
    public interface d {
        /* renamed from: c */
        void m27253c(Clazz clazz);

        /* renamed from: d */
        void m27254d(Clazz clazz);

        /* renamed from: e */
        void m27255e(Clazz clazz);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.m$e */
    public class e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f23352a;

        /* renamed from: b */
        public TextView f23353b;

        /* renamed from: c */
        public TextView f23354c;

        /* renamed from: d */
        public ImageView f23355d;

        /* renamed from: e */
        public ImageView f23356e;

        /* renamed from: f */
        public ImageView f23357f;

        public e(View itemView) {
            super(itemView);
            this.f23352a = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f23353b = (TextView) itemView.findViewById(C8207R.id.tv_member_count);
            this.f23354c = (TextView) itemView.findViewById(C8207R.id.invite_code);
            this.f23355d = (ImageView) itemView.findViewById(C8207R.id.iv_chat);
            this.f23356e = (ImageView) itemView.findViewById(C8207R.id.iv_discuss);
            this.f23357f = (ImageView) itemView.findViewById(C8207R.id.iv_statistic);
        }
    }

    /* renamed from: p */
    private static List<Integer> m27247p(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m27247p(upperCase2, upperCase, iIndexOf + 1, result);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f23341b.size();
    }

    /* renamed from: o */
    public final SpannableString m27248o(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            ArrayList<Integer> arrayList = new ArrayList();
            m27247p(text, lightText, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + lightText.length(), 33);
            }
        }
        return span;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new e(this.f23342c.inflate(C8207R.layout.item_search_clazz, parent, false));
    }

    /* renamed from: q */
    public void m27249q(CourseAuthority courseAuthority) {
        this.f23345f = courseAuthority;
    }

    /* renamed from: r */
    public void m27250r(String key) {
        this.f23344e = key;
    }

    /* renamed from: s */
    public void m27251s(d onItemClickListener) {
        this.f23343d = onItemClickListener;
    }

    /* renamed from: t */
    public final void m27252t(e holder, Clazz clazz) {
        String str = clazz.name;
        holder.f23353b.setText(this.f23340a.getResources().getString(C8207R.string.course_teacher_tag_student) + clazz.studentcount);
        holder.f23353b.setVisibility(0);
        SpannableString spannableString = new SpannableString(str);
        if (!C26117w.m106865q(this.f23344e)) {
            if (str.contains(this.f23344e)) {
                holder.f23352a.setText(m27248o(str, this.f23344e, spannableString));
            } else {
                holder.f23352a.setText(str);
            }
        }
        holder.f23355d.setVisibility(8);
        holder.f23355d.setOnClickListener(new a(clazz));
        holder.f23356e.setOnClickListener(new b(clazz));
        CourseAuthority courseAuthority = this.f23345f;
        if (courseAuthority == null || courseAuthority.getDiscuss() == 0) {
            holder.f23356e.setVisibility(8);
        } else {
            holder.f23356e.setVisibility(8);
        }
        holder.f23357f.setOnClickListener(new c(clazz));
        CourseAuthority courseAuthority2 = this.f23345f;
        if (courseAuthority2 == null || courseAuthority2.getStatistics() == 0) {
            holder.f23357f.setVisibility(8);
        } else {
            holder.f23357f.setVisibility(8);
        }
        holder.f23354c.setVisibility(0);
    }

    public C7329m(Context context, List<Clazz> list) {
        this.f23340a = context;
        this.f23341b = list;
        this.f23342c = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof e) {
            m27252t((e) holder, this.f23341b.get(position));
        }
    }
}
