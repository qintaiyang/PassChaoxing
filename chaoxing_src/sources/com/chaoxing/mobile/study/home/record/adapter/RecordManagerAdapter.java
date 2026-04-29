package com.chaoxing.mobile.study.home.record.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.record.adapter.RecordManagerAdapter;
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
public class RecordManagerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC33120d {

    /* renamed from: a */
    public List<ResourceLog> f83592a;

    /* renamed from: b */
    public InterfaceC22630c f83593b;

    /* renamed from: c */
    public InterfaceC22629b f83594c;

    /* renamed from: d */
    public int f83595d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.record.adapter.RecordManagerAdapter$a */
    public class ViewOnClickListenerC22628a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ResourceLog f83596a;

        public ViewOnClickListenerC22628a(final ResourceLog val$record) {
            this.f83596a = val$record;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RecordManagerAdapter.this.f83593b != null) {
                RecordManagerAdapter.this.f83593b.mo90526a(this.f83596a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.adapter.RecordManagerAdapter$b */
    public interface InterfaceC22629b {
        /* renamed from: a */
        void mo90528a(RecordViewHolder holder);

        /* renamed from: i */
        void mo90529i();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.adapter.RecordManagerAdapter$c */
    public interface InterfaceC22630c {
        /* renamed from: a */
        void mo90526a(ResourceLog record);

        /* renamed from: b */
        void mo90527b(ResourceLog record);
    }

    /* renamed from: v */
    private void m90554v(RecordViewHolder holder, ResourceLog resourceLog) {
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
        if (toPosition < 0 || toPosition > this.f83592a.size() - 1) {
            return false;
        }
        ResourceLog resourceLog = this.f83592a.get(fromPosition);
        ResourceLog resourceLog2 = this.f83592a.get(toPosition);
        if (resourceLog2.getSpeTop() != 1 && resourceLog.getTopSign() == resourceLog2.getTopSign()) {
            int orderNumber = resourceLog.getOrderNumber();
            resourceLog.setOrderNumber(resourceLog2.getOrderNumber());
            resourceLog2.setOrderNumber(orderNumber);
            Collections.swap(this.f83592a, fromPosition, toPosition);
            notifyItemMoved(fromPosition, toPosition);
            InterfaceC22629b interfaceC22629b = this.f83594c;
            if (interfaceC22629b != null) {
                interfaceC22629b.mo90529i();
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ResourceLog> list = this.f83592a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new RecordViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_recent_record, parent, false));
    }

    /* renamed from: q */
    public ResourceLog m90555q(int position) {
        List<ResourceLog> list = this.f83592a;
        if (list == null || position >= list.size()) {
            return null;
        }
        return this.f83592a.get(position);
    }

    /* renamed from: r */
    public void m90556r(InterfaceC22630c adapterCallback) {
        this.f83593b = adapterCallback;
    }

    /* renamed from: s */
    public void m90557s(InterfaceC22629b onItemDragListener) {
        this.f83594c = onItemDragListener;
    }

    /* renamed from: u */
    public void m90558u(int count) {
        this.f83595d = count;
    }

    public RecordManagerAdapter(List<ResourceLog> recordList) {
        this.f83592a = recordList;
    }

    /* renamed from: n */
    public static /* synthetic */ boolean m90550n(RecordManagerAdapter recordManagerAdapter, RecordViewHolder recordViewHolder, View view, MotionEvent motionEvent) {
        InterfaceC22629b interfaceC22629b;
        recordManagerAdapter.getClass();
        if (motionEvent.getAction() == 0 && (interfaceC22629b = recordManagerAdapter.f83594c) != null) {
            interfaceC22629b.mo90528a(recordViewHolder);
            return false;
        }
        return false;
    }

    /* renamed from: o */
    public static /* synthetic */ void m90551o(RecordManagerAdapter recordManagerAdapter, ResourceLog resourceLog, View view) {
        recordManagerAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22630c interfaceC22630c = recordManagerAdapter.f83593b;
        if (interfaceC22630c != null) {
            interfaceC22630c.mo90527b(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: t */
    private void m90553t(final RecordViewHolder holder, int position) {
        holder.m90840q();
        final ResourceLog resourceLog = this.f83592a.get(position);
        holder.m90838j(resourceLog, position);
        holder.f83775l.setOnClickListener(new View.OnClickListener() { // from class: fo.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecordManagerAdapter.m90551o(this.f127362a, resourceLog, view);
            }
        });
        if (!C22300b.m88749e(resourceLog)) {
            holder.f83775l.setImageResource(C8207R.drawable.ic_record_manager_not_delete);
        } else {
            holder.f83775l.setImageResource(C8207R.drawable.ic_record_manager_delete);
        }
        holder.f83775l.setVisibility(0);
        if (resourceLog.getTopSign() != 2) {
            holder.f83773j.setVisibility(0);
            holder.f83773j.setImageResource(C8207R.drawable.ic_sort_36dp);
            holder.f83774k.setImageResource(C8207R.drawable.ic_recent_top_sign2);
        } else {
            holder.f83773j.setVisibility(0);
            holder.f83773j.setImageResource(C8207R.drawable.ic_sort_36dp);
            holder.f83774k.setImageResource(C8207R.drawable.ic_recent_top_unsign2);
        }
        int i11 = 8;
        if (resourceLog.getSpeTop() == 1) {
            holder.f83773j.setVisibility(8);
            holder.f83774k.setVisibility(8);
        } else {
            ImageView imageView = holder.f83774k;
            if (resourceLog.isSynced()) {
                i11 = 0;
            }
            imageView.setVisibility(i11);
        }
        holder.f83774k.setOnClickListener(new ViewOnClickListenerC22628a(resourceLog));
        holder.f83773j.setPadding(0, 0, 0, 0);
        holder.f83773j.setOnTouchListener(new View.OnTouchListener() { // from class: fo.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RecordManagerAdapter.m90550n(this.f127364a, holder, view, motionEvent);
            }
        });
        m90554v(holder, resourceLog);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof RecordViewHolder) {
            m90553t((RecordViewHolder) holder, position);
        }
    }
}
