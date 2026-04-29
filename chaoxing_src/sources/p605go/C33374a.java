package p605go;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.record.p255ui.RecordIconViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: go.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33374a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<ResourceLog> f127962a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f127962a.size();
    }

    /* renamed from: n */
    public final void m135233n(RecordIconViewHolder holder, int position) {
        ResourceLog resourceLog = this.f127962a.get(position);
        holder.m90810p();
        if (resourceLog != null) {
            holder.m90806j(resourceLog, position);
            holder.f83763g.setVisibility(position < 4 ? 0 : 8);
        }
    }

    /* renamed from: o */
    public ResourceLog m135234o(int position) {
        if (position < 0 || position >= this.f127962a.size()) {
            return null;
        }
        return this.f127962a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new RecordIconViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_recent_record_icon, parent, false));
    }

    /* renamed from: p */
    public void m135235p(List<ResourceLog> recordList) {
        this.f127962a.clear();
        this.f127962a.addAll(recordList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof RecordIconViewHolder) {
            m135233n((RecordIconViewHolder) holder, position);
        }
    }
}
