package com.chaoxing.mobile.study.home.record.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.record.adapter.MainRecordManagerAdapter;
import com.chaoxing.mobile.study.record.p255ui.RecordViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import fo.InterfaceC33120d;
import ie.C33960f;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainRecordManagerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC33120d {

    /* renamed from: a */
    public final List<ResourceLog> f83584a;

    /* renamed from: b */
    public InterfaceC22625b f83585b;

    /* renamed from: c */
    public InterfaceC22624a f83586c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.adapter.MainRecordManagerAdapter$a */
    public interface InterfaceC22624a {
        /* renamed from: a */
        void mo90470a(RecordViewHolder holder);

        /* renamed from: i */
        void mo90471i();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.adapter.MainRecordManagerAdapter$b */
    public interface InterfaceC22625b {
        /* renamed from: a */
        void mo90468a(ResourceLog record);

        /* renamed from: b */
        void mo90469b(ResourceLog record, boolean selected);
    }

    /* renamed from: p */
    public static /* synthetic */ void m90536p(MainRecordManagerAdapter mainRecordManagerAdapter, ResourceLog resourceLog, CompoundButton compoundButton, boolean z11) {
        InterfaceC22625b interfaceC22625b = mainRecordManagerAdapter.f83585b;
        if (interfaceC22625b != null) {
            interfaceC22625b.mo90469b(resourceLog, z11);
        }
    }

    /* renamed from: v */
    private void m90537v(RecordViewHolder holder, ResourceLog resourceLog) {
        Resource resource;
        if ((!TextUtils.equals("100000009", resourceLog.getCataid()) && !TextUtils.equals("100000015", resourceLog.getCataid())) || (resource = resourceLog.getResource()) == null || C33960f.m137129e(resource.getContent())) {
            return;
        }
        String strOptString = "";
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(resource.getContent()).optJSONObject("wfwUnitConfig");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("wfwUnitName");
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (C33960f.m137137m(strOptString)) {
            holder.f83772i.setText(strOptString);
            holder.f83772i.setVisibility(0);
        }
    }

    @Override // fo.InterfaceC33120d
    /* renamed from: g */
    public boolean mo90538g(int fromPosition, int toPosition) {
        if (toPosition < 0 || toPosition > this.f83584a.size() - 1) {
            return false;
        }
        ResourceLog resourceLog = this.f83584a.get(fromPosition);
        ResourceLog resourceLog2 = this.f83584a.get(toPosition);
        if (resourceLog2.getSpeTop() != 1 && resourceLog.getTopSign() == resourceLog2.getTopSign()) {
            int orderNumber = resourceLog.getOrderNumber();
            resourceLog.setOrderNumber(resourceLog2.getOrderNumber());
            resourceLog2.setOrderNumber(orderNumber);
            Collections.swap(this.f83584a, fromPosition, toPosition);
            notifyItemMoved(fromPosition, toPosition);
            InterfaceC22624a interfaceC22624a = this.f83586c;
            if (interfaceC22624a != null) {
                interfaceC22624a.mo90471i();
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f83584a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new RecordViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_recent_record, parent, false));
    }

    /* renamed from: q */
    public ResourceLog m90539q(int position) {
        if (position >= this.f83584a.size()) {
            return null;
        }
        return this.f83584a.get(position);
    }

    /* renamed from: r */
    public void m90540r(InterfaceC22625b adapterCallback) {
        this.f83585b = adapterCallback;
    }

    /* renamed from: s */
    public void m90541s(List<ResourceLog> dataList) {
        List<ResourceLog> list = this.f83584a;
        if (list == null || dataList == null) {
            return;
        }
        list.clear();
        this.f83584a.addAll(dataList);
        notifyDataSetChanged();
    }

    /* renamed from: t */
    public void m90542t(InterfaceC22624a onItemDragListener) {
        this.f83586c = onItemDragListener;
    }

    public MainRecordManagerAdapter(List<ResourceLog> recordList) {
        this.f83584a = recordList;
    }

    /* renamed from: n */
    public static /* synthetic */ boolean m90534n(MainRecordManagerAdapter mainRecordManagerAdapter, RecordViewHolder recordViewHolder, View view, MotionEvent motionEvent) {
        InterfaceC22624a interfaceC22624a;
        mainRecordManagerAdapter.getClass();
        if (motionEvent.getAction() == 0 && (interfaceC22624a = mainRecordManagerAdapter.f83586c) != null) {
            interfaceC22624a.mo90470a(recordViewHolder);
            return false;
        }
        return false;
    }

    /* renamed from: o */
    public static /* synthetic */ void m90535o(MainRecordManagerAdapter mainRecordManagerAdapter, ResourceLog resourceLog, View view) {
        mainRecordManagerAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22625b interfaceC22625b = mainRecordManagerAdapter.f83585b;
        if (interfaceC22625b != null) {
            interfaceC22625b.mo90468a(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof RecordViewHolder) {
            m90543u((RecordViewHolder) holder, position);
        }
    }

    /* renamed from: u */
    public final void m90543u(final RecordViewHolder holder, int position) {
        holder.m90840q();
        final ResourceLog resourceLog = this.f83584a.get(position);
        holder.m90838j(resourceLog, position);
        if (!C22300b.m88749e(resourceLog)) {
            holder.f83775l.setImageResource(C8207R.drawable.ic_record_manager_not_select);
            holder.f83775l.setVisibility(0);
        } else {
            holder.f83776m.setVisibility(0);
            holder.f83776m.setChecked(resourceLog.isSelected());
            holder.f83776m.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: fo.a
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    MainRecordManagerAdapter.m90536p(this.f127353a, resourceLog, compoundButton, z11);
                }
            });
        }
        if (resourceLog.getTopSign() != 2) {
            holder.f83773j.setVisibility(0);
            holder.f83773j.setImageResource(C8207R.drawable.ic_sort_36dp);
            holder.f83774k.setImageResource(C8207R.drawable.ic_recent_top_sign2);
        } else {
            holder.f83773j.setVisibility(0);
            holder.f83773j.setImageResource(C8207R.drawable.ic_sort_36dp);
            holder.f83774k.setImageResource(C8207R.drawable.ic_recent_top_unsign2);
        }
        if (resourceLog.getSpeTop() == 1) {
            holder.f83773j.setVisibility(8);
            holder.f83774k.setVisibility(8);
        } else {
            holder.f83774k.setVisibility(0);
        }
        holder.f83774k.setOnClickListener(new View.OnClickListener() { // from class: fo.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainRecordManagerAdapter.m90535o(this.f127355a, resourceLog, view);
            }
        });
        holder.f83773j.setPadding(0, 0, 0, 0);
        holder.f83773j.setOnTouchListener(new View.OnTouchListener() { // from class: fo.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MainRecordManagerAdapter.m90534n(this.f127357a, holder, view, motionEvent);
            }
        });
        m90537v(holder, resourceLog);
    }
}
