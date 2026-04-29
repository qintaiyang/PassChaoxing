package com.chaoxing.mobile.fanya.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.SelectClazzPopupWindow;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectClazzAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f45424a;

    /* renamed from: b */
    public List<ClazzItem> f45425b;

    /* renamed from: c */
    public int f45426c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.SelectClazzAdapter$a */
    public class C13241a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ViewGroup f45427a;

        /* renamed from: b */
        public TextView f45428b;

        public C13241a(View view) {
            super(view);
            this.f45427a = (ViewGroup) view.findViewById(C8207R.id.rl_new_clazz);
            this.f45428b = (TextView) view.findViewById(C8207R.id.create_course_clazz);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.SelectClazzAdapter$b */
    public class C13242b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f45430a;

        public C13242b(View view) {
            super(view);
            this.f45430a = (TextView) view.findViewById(C8207R.id.tvTitle);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.SelectClazzAdapter$c */
    public class C13243c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f45432a;

        /* renamed from: b */
        public TextView f45433b;

        public C13243c(View view) {
            super(view);
            this.f45432a = (TextView) view.findViewById(C8207R.id.tvTitle);
            this.f45433b = (TextView) view.findViewById(C8207R.id.tvSubtitle);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f45425b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        int i11 = this.f45426c;
        SelectClazzPopupWindow.ListType listType = SelectClazzPopupWindow.ListType.TYPE_LIST;
        if (i11 == listType.ordinal()) {
            return C26117w.m106852d(this.f45425b.get(position).getItemId(), "-100") ? SelectClazzPopupWindow.ListType.TYPE_ADD_CLAZZ.ordinal() : listType.ordinal();
        }
        int i12 = this.f45426c;
        SelectClazzPopupWindow.ListType listType2 = SelectClazzPopupWindow.ListType.TYPE_GRID_LIST;
        if (i12 == listType2.ordinal()) {
            return listType2.ordinal();
        }
        return 0;
    }

    /* renamed from: n */
    public final void m50932n(C13241a holder, ClazzItem item) throws Resources.NotFoundException {
        SpannableString spannableString = new SpannableString("  " + this.f45424a.getResources().getString(C8207R.string.create_class_title));
        Drawable drawable = this.f45424a.getResources().getDrawable(C8207R.drawable.ic_course_new_clazz);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        spannableString.setSpan(new ImageSpan(drawable, 1), 0, 1, 17);
        holder.f45428b.setText(spannableString);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == SelectClazzPopupWindow.ListType.TYPE_GRID_LIST.ordinal()) {
            return new C13242b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.rv_item_grid_class, (ViewGroup) null));
        }
        if (viewType == SelectClazzPopupWindow.ListType.TYPE_LIST.ordinal()) {
            return new C13243c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.rv_item_list_class, (ViewGroup) null));
        }
        if (viewType == SelectClazzPopupWindow.ListType.TYPE_ADD_CLAZZ.ordinal()) {
            return new C13241a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.rv_item_add_class, (ViewGroup) null));
        }
        return null;
    }

    public SelectClazzAdapter(Context context, List<ClazzItem> list, int listType) {
        this.f45424a = context;
        this.f45425b = list;
        this.f45426c = listType;
    }

    /* renamed from: o */
    public final void m50933o(C13242b holder, ClazzItem item) {
        holder.f45430a.setText(item.getTitle());
        if (item.isSelect()) {
            holder.f45430a.setTextColor(this.f45424a.getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            holder.f45430a.setTextColor(this.f45424a.getResources().getColor(C25727R.color.gray_b3b3b3));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ClazzItem clazzItem = this.f45425b.get(position);
        if (holder instanceof C13242b) {
            m50933o((C13242b) holder, clazzItem);
        } else if (holder instanceof C13243c) {
            m50934p((C13243c) holder, clazzItem);
        } else if (holder instanceof C13241a) {
            m50932n((C13241a) holder, clazzItem);
        }
    }

    /* renamed from: p */
    public final void m50934p(C13243c holder, ClazzItem item) {
        holder.f45432a.setText(item.getTitle());
        holder.f45433b.setText(item.getSubtitle());
        if (item.isSelect()) {
            holder.f45432a.setTextColor(this.f45424a.getResources().getColor(C8207R.color.chaoxing_blue));
            holder.f45433b.setTextColor(this.f45424a.getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            holder.f45432a.setTextColor(this.f45424a.getResources().getColor(C8207R.color.color_333333));
            holder.f45433b.setTextColor(this.f45424a.getResources().getColor(C25727R.color.gray_b3b3b3));
        }
    }
}
