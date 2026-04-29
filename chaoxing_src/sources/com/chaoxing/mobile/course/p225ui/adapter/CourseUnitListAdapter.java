package com.chaoxing.mobile.course.p225ui.adapter;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.p225ui.adapter.CourseUnitListAdapter;
import com.chaoxing.mobile.resource.bean.CourseUnitDataList;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class CourseUnitListAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a */
    @NotNull
    public final List<CourseUnitDataList.CourseUnit> f40719a;

    /* renamed from: b */
    @Nullable
    public InterfaceC11870a f40720b;

    /* renamed from: c */
    @Nullable
    public SparseBooleanArray f40721c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        @NotNull
        public CheckBox f40722a;

        /* renamed from: b */
        @NotNull
        public TextView f40723b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            C35645f0.m144276p(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(C8207R.id.cb_selector);
            C35645f0.m144273m(viewFindViewById);
            this.f40722a = (CheckBox) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(C8207R.id.tv_name);
            C35645f0.m144273m(viewFindViewById2);
            this.f40723b = (TextView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: j */
        public final CheckBox m45764j() {
            return this.f40722a;
        }

        @NotNull
        /* renamed from: k */
        public final TextView m45765k() {
            return this.f40723b;
        }

        /* renamed from: l */
        public final void m45766l(@NotNull CheckBox checkBox) {
            C35645f0.m144276p(checkBox, "<set-?>");
            this.f40722a = checkBox;
        }

        /* renamed from: m */
        public final void m45767m(@NotNull TextView textView) {
            C35645f0.m144276p(textView, "<set-?>");
            this.f40723b = textView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseUnitListAdapter$a */
    public interface InterfaceC11870a {
        /* renamed from: a */
        void mo45157a(@NotNull CourseUnitDataList.CourseUnit courseUnit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CourseUnitListAdapter(@NotNull List<? extends CourseUnitDataList.CourseUnit> dataList) {
        C35645f0.m144276p(dataList, "dataList");
        this.f40719a = dataList;
        this.f40721c = new SparseBooleanArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public static final void m45753w(CourseUnitListAdapter courseUnitListAdapter, int i11, Ref.ObjectRef objectRef, CompoundButton compoundButton, boolean z11) {
        courseUnitListAdapter.m45760t(i11, (CourseUnitDataList.CourseUnit) objectRef.element);
    }

    /* renamed from: A */
    public final void m45755A(int i11) {
        SparseBooleanArray sparseBooleanArray = this.f40721c;
        if (sparseBooleanArray != null) {
            sparseBooleanArray.clear();
        }
        SparseBooleanArray sparseBooleanArray2 = this.f40721c;
        if (sparseBooleanArray2 != null) {
            sparseBooleanArray2.put(i11, true);
        }
    }

    /* renamed from: B */
    public final void m45756B(@Nullable SparseBooleanArray sparseBooleanArray) {
        this.f40721c = sparseBooleanArray;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f40719a.size();
    }

    @NotNull
    /* renamed from: q */
    public final List<CourseUnitDataList.CourseUnit> m45757q() {
        return this.f40719a;
    }

    @Nullable
    /* renamed from: r */
    public final InterfaceC11870a m45758r() {
        return this.f40720b;
    }

    @Nullable
    /* renamed from: s */
    public final SparseBooleanArray m45759s() {
        return this.f40721c;
    }

    /* renamed from: t */
    public final void m45760t(int i11, CourseUnitDataList.CourseUnit courseUnit) {
        SparseBooleanArray sparseBooleanArray = this.f40721c;
        if (sparseBooleanArray != null) {
            sparseBooleanArray.clear();
        }
        SparseBooleanArray sparseBooleanArray2 = this.f40721c;
        if (sparseBooleanArray2 != null) {
            sparseBooleanArray2.put(i11, true);
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: og.c
            @Override // java.lang.Runnable
            public final void run() {
                CourseUnitListAdapter.m45752u(this.f140920a);
            }
        });
        InterfaceC11870a interfaceC11870a = this.f40720b;
        if (interfaceC11870a != null) {
            interfaceC11870a.mo45157a(courseUnit);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    /* renamed from: v */
    public void m45761v(@NotNull ViewHolder holder, final int i11) {
        C35645f0.m144276p(holder, "holder");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.f40719a.get(i11);
        holder.m45765k().setText(((CourseUnitDataList.CourseUnit) objectRef.element).getSchoolName());
        holder.m45764j().setOnCheckedChangeListener(null);
        CheckBox checkBoxM45764j = holder.m45764j();
        SparseBooleanArray sparseBooleanArray = this.f40721c;
        boolean z11 = false;
        if (sparseBooleanArray != null && sparseBooleanArray.get(i11)) {
            z11 = true;
        }
        checkBoxM45764j.setChecked(z11);
        holder.m45764j().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: og.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z12) {
                CourseUnitListAdapter.m45753w(this.f140914a, i11, objectRef, compoundButton, z12);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: og.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CourseUnitListAdapter.m45754x(this.f140917a, i11, objectRef, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int i11) {
        C35645f0.m144276p(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_course_unit, (ViewGroup) null);
        C35645f0.m144273m(viewInflate);
        return new ViewHolder(viewInflate);
    }

    /* renamed from: z */
    public final void m45763z(@Nullable InterfaceC11870a interfaceC11870a) {
        this.f40720b = interfaceC11870a;
    }

    /* renamed from: u */
    public static final void m45752u(CourseUnitListAdapter courseUnitListAdapter) {
        courseUnitListAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public static final void m45754x(CourseUnitListAdapter courseUnitListAdapter, int i11, Ref.ObjectRef objectRef, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        courseUnitListAdapter.m45760t(i11, (CourseUnitDataList.CourseUnit) objectRef.element);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m45761v((ViewHolder) viewHolder, i11);
    }
}
