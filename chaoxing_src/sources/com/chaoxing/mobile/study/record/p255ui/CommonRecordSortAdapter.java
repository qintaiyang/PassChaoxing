package com.chaoxing.mobile.study.record.p255ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.record.p255ui.CommonRecordSortAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CommonRecordSortAdapter extends RecyclerView.Adapter {

    /* renamed from: e */
    public static final int f83714e = 1;

    /* renamed from: f */
    public static final int f83715f = 2;

    /* renamed from: a */
    public Context f83716a;

    /* renamed from: b */
    public List<ResourceLog> f83717b;

    /* renamed from: c */
    public InterfaceC22661b f83718c;

    /* renamed from: d */
    public InterfaceC22660a f83719d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CommonRecordDividerViewHolder extends RecyclerView.ViewHolder {
        public CommonRecordDividerViewHolder(View itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CommonRecordViewHolder extends RecordViewHolder {

        /* renamed from: n */
        public TextView f83721n;

        /* renamed from: o */
        public CheckBox f83722o;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.record.ui.CommonRecordSortAdapter$CommonRecordViewHolder$a */
        public class ViewOnTouchListenerC22659a implements View.OnTouchListener {
            public ViewOnTouchListenerC22659a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v11, MotionEvent event) {
                if (event.getAction() == 0 && CommonRecordSortAdapter.this.f83718c != null) {
                    CommonRecordSortAdapter.this.f83718c.m90743a(CommonRecordViewHolder.this);
                    return false;
                }
                return false;
            }
        }

        public CommonRecordViewHolder(View itemView) {
            super(itemView);
            this.f83721n = (TextView) itemView.findViewById(C8207R.id.tv_tag);
            this.f83722o = (CheckBox) itemView.findViewById(C8207R.id.cb_select);
            this.f83773j.setImageResource(C8207R.drawable.ic_sort_36dp);
            this.f83773j.setPadding(0, 0, 0, 0);
            m90738N();
        }

        /* renamed from: N */
        private void m90738N() {
            this.f83773j.setOnTouchListener(new ViewOnTouchListenerC22659a());
        }

        @Override // com.chaoxing.mobile.study.record.p255ui.RecordViewHolder
        /* renamed from: o */
        public void mo90739o() {
            this.itemView.setTranslationZ(0.0f);
        }

        @Override // com.chaoxing.mobile.study.record.p255ui.RecordViewHolder
        /* renamed from: p */
        public void mo90740p() {
            this.itemView.setTranslationZ(10.0f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.CommonRecordSortAdapter$a */
    public interface InterfaceC22660a {
        /* renamed from: a */
        boolean m90741a(ResourceLog log, int position);

        /* renamed from: b */
        void m90742b(ResourceLog log, int position, boolean isCheck);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.CommonRecordSortAdapter$b */
    public interface InterfaceC22661b {
        /* renamed from: a */
        void m90743a(CommonRecordViewHolder holder);

        /* renamed from: i */
        void m90744i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 1 ? new CommonRecordDividerViewHolder(LayoutInflater.from(this.f83716a).inflate(C8207R.layout.item_common_sort_divider, parent, false)) : new CommonRecordViewHolder(LayoutInflater.from(this.f83716a).inflate(C8207R.layout.item_recent_record, parent, false));
    }

    /* renamed from: o */
    public static /* synthetic */ void m90732o(CommonRecordSortAdapter commonRecordSortAdapter, ResourceLog resourceLog, int i11, CompoundButton compoundButton, boolean z11) {
        InterfaceC22660a interfaceC22660a = commonRecordSortAdapter.f83719d;
        if (interfaceC22660a != null) {
            interfaceC22660a.m90742b(resourceLog, i11 - 1, z11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ResourceLog> list = this.f83717b;
        if (list == null) {
            return 1;
        }
        return list.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position == 0 ? 1 : 2;
    }

    /* renamed from: q */
    public void m90734q(int fromPosition, int toPosition) {
        int i11;
        int i12 = fromPosition - 1;
        if (i12 < 0 || i12 > this.f83717b.size() || toPosition - 1 < 0 || i11 > this.f83717b.size()) {
            return;
        }
        ResourceLog resourceLog = this.f83717b.get(i12);
        ResourceLog resourceLog2 = this.f83717b.get(i11);
        if (resourceLog2.getSpeTop() != 1 && resourceLog.getTopSign() == resourceLog2.getTopSign()) {
            int orderNumber = resourceLog.getOrderNumber();
            resourceLog.setOrderNumber(resourceLog2.getOrderNumber());
            resourceLog2.setOrderNumber(orderNumber);
            Collections.swap(this.f83717b, i12, i11);
            notifyItemMoved(fromPosition, toPosition);
            InterfaceC22661b interfaceC22661b = this.f83718c;
            if (interfaceC22661b != null) {
                interfaceC22661b.m90744i();
            }
        }
    }

    /* renamed from: r */
    public void m90735r(InterfaceC22660a checkedListener) {
        this.f83719d = checkedListener;
    }

    /* renamed from: s */
    public void m90736s(InterfaceC22661b onItemDragListener) {
        this.f83718c = onItemDragListener;
    }

    public CommonRecordSortAdapter(Context context, List<ResourceLog> list) {
        this.f83716a = context;
        this.f83717b = list;
    }

    /* renamed from: n */
    public static /* synthetic */ void m90731n(CommonRecordViewHolder commonRecordViewHolder, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (commonRecordViewHolder.f83722o != null && commonRecordViewHolder.f83722o.getVisibility() == 0) {
            commonRecordViewHolder.f83722o.setChecked(!commonRecordViewHolder.f83722o.isChecked());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int position) {
        int i11;
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        if (viewHolder instanceof CommonRecordViewHolder) {
            final CommonRecordViewHolder commonRecordViewHolder = (CommonRecordViewHolder) viewHolder;
            int i12 = position - 1;
            final ResourceLog resourceLog = this.f83717b.get(i12);
            int i13 = 8;
            commonRecordViewHolder.f83765b.setVisibility(8);
            commonRecordViewHolder.f83766c.setVisibility(8);
            commonRecordViewHolder.f83767d.setVisibility(8);
            commonRecordViewHolder.f83769f.setVisibility(8);
            boolean zM90741a = false;
            commonRecordViewHolder.f83769f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            commonRecordViewHolder.f83770g.setVisibility(8);
            commonRecordViewHolder.f83772i.setVisibility(8);
            ImageView imageView = commonRecordViewHolder.f83773j;
            if (resourceLog.getSpeTop() == 1) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            imageView.setVisibility(i11);
            commonRecordViewHolder.f83721n.setVisibility(8);
            commonRecordViewHolder.m90838j(resourceLog, position);
            if (!C22300b.m88749e(resourceLog)) {
                commonRecordViewHolder.f83775l.setImageResource(C8207R.drawable.ic_record_manager_not_delete);
                commonRecordViewHolder.f83775l.setVisibility(0);
                commonRecordViewHolder.f83722o.setVisibility(8);
            } else {
                commonRecordViewHolder.f83722o.setVisibility(0);
                commonRecordViewHolder.f83775l.setVisibility(8);
            }
            commonRecordViewHolder.f83771h.setImageResource(C8207R.drawable.ic_main_common_record_top);
            ImageView imageView2 = commonRecordViewHolder.f83771h;
            if (resourceLog.getTopSign() == 2) {
                i13 = 0;
            }
            imageView2.setVisibility(i13);
            commonRecordViewHolder.f83722o.setOnCheckedChangeListener(null);
            InterfaceC22660a interfaceC22660a = this.f83719d;
            if (interfaceC22660a != null) {
                zM90741a = interfaceC22660a.m90741a(resourceLog, i12);
            }
            commonRecordViewHolder.f83722o.setChecked(zM90741a);
            commonRecordViewHolder.f83722o.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: mo.a
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    CommonRecordSortAdapter.m90732o(this.f139506a, resourceLog, position, compoundButton, z11);
                }
            });
            commonRecordViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: mo.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CommonRecordSortAdapter.m90731n(commonRecordViewHolder, view);
                }
            });
        }
    }
}
