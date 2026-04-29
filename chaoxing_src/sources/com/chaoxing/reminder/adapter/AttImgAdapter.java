package com.chaoxing.reminder.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.attachment.bean.AttImage;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import nr.C38001f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttImgAdapter extends RecyclerView.Adapter<MyViewHolder> {

    /* renamed from: a */
    public Context f90277a;

    /* renamed from: b */
    public List<AttImage> f90278b;

    /* renamed from: c */
    public boolean f90279c;

    /* renamed from: d */
    public InterfaceC23962b f90280d;

    /* renamed from: e */
    public InterfaceC23963c f90281e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {

        /* renamed from: a */
        public ImageView f90282a;

        /* renamed from: b */
        public ImageView f90283b;

        /* renamed from: c */
        public InterfaceC23962b f90284c;

        /* renamed from: d */
        public InterfaceC23963c f90285d;

        public MyViewHolder(View view, InterfaceC23962b interfaceC23962b, InterfaceC23963c interfaceC23963c) {
            super(view);
            this.f90284c = interfaceC23962b;
            this.f90285d = interfaceC23963c;
            this.f90282a = (ImageView) view.findViewById(C23932R.id.added_img_iv);
            this.f90283b = (ImageView) view.findViewById(C23932R.id.del_img_flag);
            view.setOnClickListener(this);
            view.setOnLongClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC23962b interfaceC23962b = this.f90284c;
            if (interfaceC23962b != null) {
                interfaceC23962b.mo97648a(view, getPosition());
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            InterfaceC23963c interfaceC23963c = this.f90285d;
            if (interfaceC23963c != null) {
                interfaceC23963c.mo97653m(view, getPosition());
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.adapter.AttImgAdapter$a */
    public class ViewOnClickListenerC23961a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f90287a;

        public ViewOnClickListenerC23961a(int i11) {
            this.f90287a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttImgAdapter.this.f90278b.remove(this.f90287a);
            AttImgAdapter.this.notifyDataSetChanged();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.adapter.AttImgAdapter$b */
    public interface InterfaceC23962b {
        /* renamed from: a */
        void mo97648a(View view, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.adapter.AttImgAdapter$c */
    public interface InterfaceC23963c {
        /* renamed from: m */
        void mo97653m(View view, int i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<AttImage> list = this.f90278b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m97703o(MyViewHolder myViewHolder, int i11) {
        C38001f.m156516a(this.f90277a, myViewHolder.f90282a, this.f90278b.get(i11).getLocalUrl());
        myViewHolder.f90283b.setVisibility(this.f90279c ? 0 : 8);
        myViewHolder.f90283b.setOnClickListener(new ViewOnClickListenerC23961a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new MyViewHolder(LayoutInflater.from(this.f90277a).inflate(C23932R.layout.item_img_add, viewGroup, false), this.f90280d, this.f90281e);
    }

    /* renamed from: q */
    public void m97705q(boolean z11) {
        this.f90279c = z11;
    }

    /* renamed from: r */
    public void m97706r(List<AttImage> list) {
        this.f90278b = list;
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m97707s(InterfaceC23962b interfaceC23962b) {
        this.f90280d = interfaceC23962b;
    }

    /* renamed from: t */
    public void m97708t(InterfaceC23963c interfaceC23963c) {
        this.f90281e = interfaceC23963c;
    }

    public AttImgAdapter(Context context, List<AttImage> list) {
        this.f90277a = context;
        this.f90278b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m97703o((MyViewHolder) viewHolder, i11);
    }
}
