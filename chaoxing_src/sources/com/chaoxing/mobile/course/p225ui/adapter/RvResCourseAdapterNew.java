package com.chaoxing.mobile.course.p225ui.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.android.material.imageview.ShapeableImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RvResCourseAdapterNew extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f40784a;

    /* renamed from: b */
    public LayoutInflater f40785b;

    /* renamed from: c */
    public InterfaceC11893e f40786c;

    /* renamed from: d */
    public List<Resource> f40787d;

    /* renamed from: e */
    public SparseBooleanArray f40788e = new SparseBooleanArray();

    /* renamed from: f */
    public String f40789f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        FOLDER,
        RESOURCE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$a */
    public class ViewOnLongClickListenerC11889a implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f40790a;

        public ViewOnLongClickListenerC11889a(final int val$position) {
            this.f40790a = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (RvResCourseAdapterNew.this.f40786c != null) {
                RvResCourseAdapterNew.this.f40786c.mo45375d0(this.f40790a);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$b */
    public class ViewOnLongClickListenerC11890b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f40792a;

        public ViewOnLongClickListenerC11890b(final int val$position) {
            this.f40792a = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (RvResCourseAdapterNew.this.f40786c != null) {
                RvResCourseAdapterNew.this.f40786c.mo45375d0(this.f40792a);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$c */
    public class C11891c extends RecyclerView.Adapter {

        /* renamed from: f */
        public static final int f40794f = 0;

        /* renamed from: g */
        public static final int f40795g = 1;

        /* renamed from: a */
        public Resource f40796a;

        /* renamed from: b */
        public Course f40797b;

        /* renamed from: c */
        public List<Clazz> f40798c;

        /* renamed from: d */
        public int f40799d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$c$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ boolean f40801a;

            /* renamed from: b */
            public final /* synthetic */ Course f40802b;

            public a(final boolean val$expand, final Course val$course) {
                this.f40801a = val$expand;
                this.f40802b = val$course;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (this.f40801a) {
                    RvResCourseAdapterNew.this.f40788e.put(C11891c.this.f40799d, false);
                    C11891c.this.f40798c.clear();
                    if (this.f40802b.clazzList.size() > 3) {
                        C11891c.this.f40798c.addAll(this.f40802b.clazzList.subList(0, 3));
                    } else {
                        C11891c.this.f40798c.addAll(this.f40802b.clazzList);
                    }
                    C11891c.this.f40798c.add(RvResCourseAdapterNew.this.m45802s());
                } else {
                    RvResCourseAdapterNew.this.f40788e.put(C11891c.this.f40799d, true);
                    List list = C11891c.this.f40798c;
                    ArrayList<Clazz> arrayList = this.f40802b.clazzList;
                    list.addAll(3, arrayList.subList(3, arrayList.size()));
                }
                C11891c.this.notifyDataSetChanged();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$c$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ Course f40804a;

            /* renamed from: b */
            public final /* synthetic */ Clazz f40805b;

            public b(final Course val$course, final Clazz val$clazz) {
                this.f40804a = val$course;
                this.f40805b = val$clazz;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (RvResCourseAdapterNew.this.f40786c != null) {
                    RvResCourseAdapterNew.this.f40786c.mo45376e0(C11891c.this.f40796a, this.f40804a, this.f40805b);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$c$c */
        public class c implements View.OnLongClickListener {
            public c() {
            }

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View v11) {
                NBSActionInstrumentation.onLongClickEventEnter(v11);
                if (RvResCourseAdapterNew.this.f40786c != null) {
                    RvResCourseAdapterNew.this.f40786c.mo45375d0(C11891c.this.f40799d);
                }
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$c$d */
        public class d extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f40808a;

            /* renamed from: b */
            public TextView f40809b;

            /* renamed from: c */
            public View f40810c;

            public d(View view) {
                super(view);
                this.f40810c = view.findViewById(C8207R.id.contentView);
                this.f40808a = (TextView) view.findViewById(C8207R.id.tv_name);
                this.f40809b = (TextView) view.findViewById(C8207R.id.tv_count);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$c$e */
        public class e extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f40812a;

            public e(View view) {
                super(view);
                this.f40812a = (TextView) view.findViewById(C8207R.id.tv_more);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return viewType == 0 ? new d(LayoutInflater.from(RvResCourseAdapterNew.this.f40784a).inflate(C8207R.layout.course_list_clazz_item, parent, false)) : new e(LayoutInflater.from(RvResCourseAdapterNew.this.f40784a).inflate(C8207R.layout.course_list_clazz_item_footer, parent, false));
        }

        public C11891c(Resource resource, Course course, List<Clazz> clazzList, int position) {
            this.f40796a = resource;
            this.f40797b = course;
            this.f40798c = clazzList;
            this.f40799d = position;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<Clazz> list = this.f40798c;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return "-100".equals(this.f40798c.get(position).f23564id) ? 1 : 0;
        }

        /* renamed from: q */
        public final void m45812q(d holder, Course course, int position) {
            Clazz clazz = this.f40798c.get(position);
            holder.f40810c.setOnClickListener(new b(course, clazz));
            holder.f40810c.setOnLongClickListener(new c());
            if (clazz != null) {
                holder.f40808a.setText(clazz.name);
                holder.f40809b.setText(clazz.studentcount + "人");
            }
        }

        /* renamed from: r */
        public final void m45813r(e holder, Course course, int position) {
            boolean z11 = RvResCourseAdapterNew.this.f40788e.get(this.f40799d);
            if (z11) {
                holder.f40812a.setText(RvResCourseAdapterNew.this.f40784a.getResources().getString(C8207R.string.my_course_list_fold));
                holder.f40812a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_course_more_footer_up, 0);
            } else {
                holder.f40812a.setText(RvResCourseAdapterNew.this.f40784a.getResources().getString(C8207R.string.my_course_list_more));
                holder.f40812a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_course_more_footer_down, 0);
            }
            holder.f40812a.setOnClickListener(new a(z11, course));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            if (holder instanceof d) {
                m45812q((d) holder, this.f40797b, position);
            } else {
                m45813r((e) holder, this.f40797b, position);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$e */
    public interface InterfaceC11893e {
        /* renamed from: c0 */
        int mo45374c0(Resource item);

        /* renamed from: d0 */
        void mo45375d0(int position);

        /* renamed from: e0 */
        void mo45376e0(Resource item, Course course, Clazz clazz);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$f */
    public static class C11894f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public LinearLayout f40815a;

        /* renamed from: b */
        public View f40816b;

        /* renamed from: c */
        public TextView f40817c;

        /* renamed from: d */
        public ImageView f40818d;

        /* renamed from: e */
        public ImageView f40819e;

        /* renamed from: f */
        public TextView f40820f;

        /* renamed from: g */
        public TextView f40821g;

        /* renamed from: h */
        public View f40822h;

        /* renamed from: i */
        public SwipeRecyclerView f40823i;

        /* renamed from: j */
        public View f40824j;

        /* renamed from: k */
        public ImageView f40825k;

        /* renamed from: l */
        public ShapeableImageView f40826l;

        /* renamed from: m */
        public TextView f40827m;

        /* renamed from: n */
        public View f40828n;

        /* renamed from: o */
        public TextView f40829o;

        public C11894f(View convertView) {
            super(convertView);
            this.f40824j = convertView.findViewById(C8207R.id.contentView);
            this.f40815a = (LinearLayout) convertView.findViewById(C8207R.id.ll_item);
            this.f40816b = convertView.findViewById(C8207R.id.rl_item);
            this.f40817c = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f40818d = (ImageView) convertView.findViewById(C8207R.id.iv_top_tag);
            this.f40819e = (ImageView) convertView.findViewById(C8207R.id.iv_wisdom_tag);
            this.f40821g = (TextView) convertView.findViewById(C8207R.id.tv_subtitle);
            this.f40823i = (SwipeRecyclerView) convertView.findViewById(C8207R.id.rv_clazz);
            this.f40822h = convertView.findViewById(C8207R.id.ll_clazz);
            this.f40825k = (ImageView) convertView.findViewById(C8207R.id.ic_teach_tag);
            this.f40826l = (ShapeableImageView) convertView.findViewById(C8207R.id.iv_logo);
            this.f40827m = (TextView) convertView.findViewById(C8207R.id.tv_schools);
            this.f40820f = (TextView) convertView.findViewById(C8207R.id.tv_end_course_tag);
            this.f40828n = convertView.findViewById(C8207R.id.ll_clazz_time);
            this.f40829o = (TextView) convertView.findViewById(C8207R.id.tv_clazz_time);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.RvResCourseAdapterNew$d */
    public static class C11892d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f40814a;

        public C11892d(View convertView) {
            super(convertView);
            this.f40814a = (TextView) convertView.findViewById(C8207R.id.tv_name);
        }
    }

    /* renamed from: u */
    private static List<Integer> m45797u(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m45797u(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* renamed from: A */
    public final void m45798A(C11892d holder, Resource item) {
        holder.f40814a.setVisibility(8);
        Object objM82675A = ResourceClassBridge.m82675A(item);
        if (objM82675A instanceof FolderInfo) {
            m45808z(holder, item, (FolderInfo) objM82675A);
        }
    }

    /* renamed from: B */
    public void m45799B(InterfaceC11893e itemListener) {
        this.f40786c = itemListener;
    }

    /* renamed from: C */
    public void m45800C(String searchContent) {
        this.f40789f = searchContent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f40787d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == ViewType.FOLDER.ordinal()) {
            return new C11892d(this.f40785b.inflate(C8207R.layout.rv_item_course_folder_new, parent, false));
        }
        if (viewType == ViewType.RESOURCE.ordinal()) {
            return new C11894f(this.f40785b.inflate(C8207R.layout.rv_item_course_new, parent, false));
        }
        return null;
    }

    /* renamed from: r */
    public Resource m45801r(int position) {
        return this.f40787d.get(position);
    }

    /* renamed from: s */
    public final Clazz m45802s() {
        Clazz clazz = new Clazz();
        clazz.f23564id = "-100";
        clazz.name = this.f40784a.getResources().getString(C8207R.string.my_course_list_more);
        return clazz;
    }

    /* renamed from: t */
    public final SpannableString m45803t(String text, String lightText) {
        if (text == null) {
            text = "";
        }
        SpannableString spannableString = new SpannableString(text);
        if (!C26117w.m106865q(lightText)) {
            ArrayList<Integer> arrayList = new ArrayList();
            m45797u(text, lightText, 0, arrayList);
            for (Integer num : arrayList) {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + lightText.length(), 33);
            }
        }
        return spannableString;
    }

    /* renamed from: v */
    public final void m45804v(C11894f holder, Resource resource, Clazz clazz, int position) {
        holder.f40825k.setVisibility(8);
        holder.f40822h.setVisibility(8);
        String str = clazz.course.name;
        holder.f40817c.setText(str);
        holder.f40817c.setVisibility(0);
        if (C33960f.m137137m(clazz.course.schools)) {
            holder.f40827m.setText(clazz.course.schools);
            holder.f40827m.setVisibility(0);
        } else {
            holder.f40827m.setVisibility(8);
        }
        String str2 = clazz.course.teacherfactor;
        if (C26117w.m106867s(str2)) {
            holder.f40821g.setVisibility(8);
        } else {
            holder.f40821g.setText(str2);
            holder.f40821g.setVisibility(0);
        }
        String strM98171b = ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b();
        Context context = this.f40784a;
        ShapeableImageView shapeableImageView = holder.f40826l;
        int i11 = C8207R.drawable.ic_default_image;
        C26119y.m106944r(context, strM98171b, shapeableImageView, i11, i11);
        holder.f40824j.setOnLongClickListener(new ViewOnLongClickListenerC11889a(position));
        if (!C26117w.m106865q(this.f40789f)) {
            if (!C26117w.m106867s(str) && str.contains(this.f40789f)) {
                holder.f40817c.setText(m45803t(str, this.f40789f));
            } else if (C26117w.m106867s(str2) || !str2.contains(this.f40789f)) {
                holder.f40817c.setText(str);
                holder.f40821g.setText(str2);
            } else {
                holder.f40821g.setText(m45803t(str2, this.f40789f));
            }
        }
        if (clazz.state == 1 || clazz.course.coursestate == 1) {
            holder.f40820f.setVisibility(0);
            holder.f40820f.setText(this.f40784a.getResources().getString(C8207R.string.already_end_of_course));
            holder.f40817c.setTextColor(this.f40784a.getResources().getColor(C25727R.color.color_999999));
            holder.f40821g.setTextColor(this.f40784a.getResources().getColor(C8207R.color.color_cccccc));
            holder.f40826l.setAlpha(0.5f);
        } else {
            holder.f40817c.setTextColor(this.f40784a.getResources().getColor(C8207R.color.color_34455e));
            holder.f40821g.setTextColor(this.f40784a.getResources().getColor(C8207R.color.color_a6abb3));
            holder.f40820f.setVisibility(8);
            holder.f40826l.setAlpha(1.0f);
        }
        if (clazz.course.smartCourseState == 1) {
            holder.f40819e.setVisibility(0);
        } else {
            holder.f40819e.setVisibility(8);
        }
        if (C26117w.m106867s(clazz.beginDate) && C26117w.m106867s(clazz.endDate)) {
            holder.f40828n.setVisibility(8);
        } else {
            holder.f40828n.setVisibility(0);
            holder.f40829o.setText(String.format("开课时间：%s 至 %s", clazz.beginDate, clazz.endDate));
        }
    }

    /* renamed from: w */
    public final void m45805w(C11894f holder, Resource resource, Course course, int position) {
        holder.f40817c.setText(course.name);
        holder.f40817c.setVisibility(0);
        if (C33960f.m137137m(course.schools)) {
            holder.f40827m.setText(course.schools);
            holder.f40827m.setVisibility(0);
        } else {
            holder.f40827m.setVisibility(8);
        }
        String str = course.teacherfactor;
        if (C26117w.m106867s(str)) {
            holder.f40821g.setVisibility(8);
        } else {
            holder.f40821g.setVisibility(0);
        }
        holder.f40821g.setText(str);
        if (C33960f.m137131g(course.clazzList)) {
            holder.f40822h.setVisibility(8);
        } else {
            holder.f40822h.setVisibility(0);
        }
        holder.f40825k.setVisibility(0);
        String strM98171b = ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b();
        Context context = this.f40784a;
        ShapeableImageView shapeableImageView = holder.f40826l;
        int i11 = C8207R.drawable.ic_default_image;
        C26119y.m106944r(context, strM98171b, shapeableImageView, i11, i11);
        m45806x(holder, resource, course, position);
        holder.f40824j.setOnLongClickListener(new ViewOnLongClickListenerC11890b(position));
        if (!C26117w.m106865q(this.f40789f)) {
            if (!C26117w.m106867s(course.name) && course.name.contains(this.f40789f)) {
                holder.f40817c.setText(m45803t(course.name, this.f40789f));
            } else if (C26117w.m106867s(str) || !str.contains(this.f40789f)) {
                holder.f40817c.setText(course.name);
                holder.f40821g.setText(str);
            } else {
                holder.f40821g.setText(m45803t(str, this.f40789f));
            }
        }
        if (course.coursestate == 1) {
            holder.f40820f.setVisibility(0);
            holder.f40820f.setText(this.f40784a.getResources().getString(C8207R.string.already_end_of_course));
            holder.f40817c.setTextColor(this.f40784a.getResources().getColor(C25727R.color.color_999999));
            holder.f40821g.setTextColor(this.f40784a.getResources().getColor(C8207R.color.color_cccccc));
            holder.f40826l.setAlpha(0.5f);
        } else {
            holder.f40817c.setTextColor(this.f40784a.getResources().getColor(C8207R.color.color_34455e));
            holder.f40821g.setTextColor(this.f40784a.getResources().getColor(C8207R.color.color_a6abb3));
            holder.f40820f.setVisibility(8);
            holder.f40826l.setAlpha(1.0f);
        }
        if (course.smartCourseState == 1) {
            holder.f40819e.setVisibility(0);
        } else {
            holder.f40819e.setVisibility(8);
        }
    }

    /* renamed from: x */
    public final void m45806x(C11894f holder, Resource resource, Course course, int position) {
        holder.f40823i.setLayoutManager(new LinearLayoutManager(this.f40784a));
        ArrayList arrayList = new ArrayList();
        if (this.f40788e.get(position)) {
            arrayList.addAll(course.clazzList);
            arrayList.add(m45802s());
        } else if (course.clazzList.size() > 3) {
            arrayList.addAll(course.clazzList.subList(0, 3));
            arrayList.add(m45802s());
        } else {
            arrayList.addAll(course.clazzList);
        }
        holder.f40823i.setAdapter(new C11891c(resource, course, arrayList, position));
    }

    /* renamed from: y */
    public final void m45807y(C11894f holder, Resource item, int position) {
        holder.f40817c.setVisibility(8);
        holder.f40821g.setVisibility(8);
        holder.f40818d.setVisibility(8);
        holder.f40822h.setVisibility(8);
        holder.f40827m.setVisibility(8);
        holder.f40817c.setTextColor(this.f40784a.getResources().getColor(C8207R.color.color_34455e));
        holder.f40821g.setTextColor(this.f40784a.getResources().getColor(C8207R.color.color_a6abb3));
        holder.f40820f.setVisibility(8);
        holder.f40819e.setVisibility(8);
        holder.f40828n.setVisibility(8);
        holder.f40826l.setAlpha(1.0f);
        if (item.getTopsign() == 1) {
            holder.f40818d.setVisibility(0);
        } else {
            holder.f40818d.setVisibility(8);
        }
        Object objM82675A = ResourceClassBridge.m82675A(item);
        if (objM82675A instanceof Clazz) {
            m45804v(holder, item, (Clazz) objM82675A, position);
        } else if (objM82675A instanceof Course) {
            m45805w(holder, item, (Course) objM82675A, position);
        }
    }

    /* renamed from: z */
    public final void m45808z(C11892d holder, Resource item, FolderInfo folder) {
        holder.f40814a.setText(folder.getFolderName());
        holder.f40814a.setVisibility(0);
        if (C26117w.m106865q(this.f40789f)) {
            return;
        }
        if (C26117w.m106867s(folder.getFolderName()) || !folder.getFolderName().contains(this.f40789f)) {
            holder.f40814a.setText(folder.getFolderName());
        } else {
            holder.f40814a.setText(m45803t(folder.getFolderName(), this.f40789f));
        }
    }

    public RvResCourseAdapterNew(Context context, List<Resource> courseList) {
        this.f40784a = context;
        this.f40787d = courseList;
        this.f40785b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (C26117w.m106852d(m45801r(position).getCataid(), "100000017")) {
            return ViewType.FOLDER.ordinal();
        }
        return ViewType.RESOURCE.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Resource resourceM45801r = m45801r(position);
        if (holder instanceof C11892d) {
            m45798A((C11892d) holder, resourceM45801r);
        } else if (holder instanceof C11894f) {
            m45807y((C11894f) holder, resourceM45801r, position);
        }
    }
}
