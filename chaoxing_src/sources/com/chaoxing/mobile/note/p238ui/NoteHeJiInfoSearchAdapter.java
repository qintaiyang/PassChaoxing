package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.widget.ShareDynamicItemView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiInfoSearchAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<NoteInfo> f64707a = new ArrayList();

    /* renamed from: b */
    public ArrayList<DynamicDataInfo> f64708b;

    /* renamed from: c */
    public boolean f64709c;

    /* renamed from: d */
    public C17328d f64710d;

    /* renamed from: e */
    public Context f64711e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoSearchAdapter$a */
    public class C17973a extends C17974b {
        public C17973a(ShareDynamicItemView itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoSearchAdapter$b */
    public static class C17974b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public boolean f64713a;

        /* renamed from: b */
        public ShareDynamicItemView f64714b;

        /* renamed from: c */
        public C17328d f64715c;

        /* renamed from: d */
        public NoteInfo f64716d;

        /* renamed from: e */
        public ArrayList<DynamicDataInfo> f64717e;

        /* renamed from: f */
        public int f64718f;

        /* renamed from: j */
        public boolean m70446j() {
            return this.f64713a;
        }

        /* renamed from: k */
        public void m70447k(boolean choiceModel) {
            this.f64713a = choiceModel;
        }

        /* renamed from: l */
        public void m70448l(C17328d contentItemListener) {
            this.f64715c = contentItemListener;
        }

        /* renamed from: m */
        public void m70449m(ArrayList<DynamicDataInfo> listSelected) {
            this.f64717e = listSelected;
        }

        /* renamed from: n */
        public void m70450n(NoteInfo note, int position) throws Resources.NotFoundException {
            this.f64716d = note;
            this.f64718f = position;
            if (this.f64714b != null) {
                DynamicDataInfo dynamicDataInfo = new DynamicDataInfo();
                dynamicDataInfo.setNote(note);
                dynamicDataInfo.setType(2);
                this.f64714b.setChoiceModel(this.f64713a);
                this.f64714b.setContentItemListener(this.f64715c);
                this.f64714b.setListSelected(this.f64717e);
                this.f64714b.setDynamicDataInfo(dynamicDataInfo);
            }
        }

        public C17974b(ShareDynamicItemView itemView) {
            super(itemView);
            this.f64714b = itemView;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    public Object getItem(int position) {
        List<NoteInfo> list = this.f64707a;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.f64707a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f64707a.size();
    }

    /* renamed from: n */
    public void m70442n(boolean choiceModel) {
        this.f64709c = choiceModel;
    }

    /* renamed from: o */
    public void m70443o(C17328d contentItemListener) {
        this.f64710d = contentItemListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C17973a(new ShareDynamicItemView(this.f64711e));
    }

    /* renamed from: p */
    public void m70444p(List<NoteInfo> list) {
        this.f64707a = list;
    }

    /* renamed from: q */
    public void m70445q(ArrayList<DynamicDataInfo> listSelected) {
        this.f64708b = listSelected;
    }

    public NoteHeJiInfoSearchAdapter(Context context) {
        this.f64711e = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        NoteInfo noteInfo = this.f64707a.get(position);
        if (holder instanceof C17974b) {
            C17974b c17974b = (C17974b) holder;
            c17974b.m70447k(this.f64709c);
            c17974b.m70448l(this.f64710d);
            c17974b.m70449m(this.f64708b);
            c17974b.m70450n(noteInfo, position);
        }
    }
}
