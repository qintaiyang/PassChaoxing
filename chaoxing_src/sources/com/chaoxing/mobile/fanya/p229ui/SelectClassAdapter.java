package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectClassAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f44535a;

    /* renamed from: b */
    public List<Clazz> f44536b;

    /* renamed from: c */
    public List<Clazz> f44537c;

    /* renamed from: d */
    public boolean f44538d;

    /* renamed from: e */
    public InterfaceC12972b f44539e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ClazzHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f44540a;

        /* renamed from: b */
        public TextView f44541b;

        /* renamed from: c */
        public TextView f44542c;

        public ClazzHolder(View itemView) {
            super(itemView);
            this.f44540a = (CheckBox) itemView.findViewById(C8207R.id.cbSelected);
            this.f44541b = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f44542c = (TextView) itemView.findViewById(C8207R.id.tv_content);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelectClassAdapter$a */
    public class ViewOnClickListenerC12971a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f44544a;

        /* renamed from: b */
        public final /* synthetic */ Clazz f44545b;

        public ViewOnClickListenerC12971a(final int val$position, final Clazz val$clazz) {
            this.f44544a = val$position;
            this.f44545b = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SelectClassAdapter.this.f44539e != null) {
                SelectClassAdapter.this.f44539e.mo50110a(this.f44544a, this.f44545b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelectClassAdapter$b */
    public interface InterfaceC12972b {
        /* renamed from: a */
        void mo50110a(int position, Clazz clazz);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Clazz> list = this.f44536b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public final boolean m50104o(Clazz clazz) {
        List<Clazz> list = this.f44537c;
        if (list == null) {
            return false;
        }
        Iterator<Clazz> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().f23564id.equals(clazz.f23564id)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ClazzHolder(LayoutInflater.from(this.f44535a).inflate(C8207R.layout.item_select_clazz, (ViewGroup) null));
    }

    /* renamed from: p */
    public void m50105p(InterfaceC12972b clickListener) {
        this.f44539e = clickListener;
    }

    /* renamed from: q */
    public void m50106q(boolean isSingleChoose) {
        this.f44538d = isSingleChoose;
    }

    public SelectClassAdapter(Context context, List<Clazz> clazzes, List<Clazz> selectedClazzes) {
        this.f44535a = context;
        this.f44536b = clazzes;
        this.f44537c = selectedClazzes;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ClazzHolder clazzHolder = (ClazzHolder) holder;
        Clazz clazz = this.f44536b.get(position);
        clazzHolder.f44541b.setText(clazz.name);
        clazzHolder.f44542c.setText(this.f44535a.getResources().getString(C8207R.string.course_teacher_tag_student) + clazz.studentcount);
        clazzHolder.f44540a.setChecked(m50104o(clazz));
        clazzHolder.itemView.setOnClickListener(new ViewOnClickListenerC12971a(position, clazz));
    }
}
