package com.chaoxing.mobile.course.p225ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzSortAdapter extends RecyclerView.Adapter {

    /* renamed from: e */
    public static final int f40666e = 1;

    /* renamed from: f */
    public static final int f40667f = 2;

    /* renamed from: a */
    public Context f40668a;

    /* renamed from: b */
    public List<Clazz> f40669b;

    /* renamed from: c */
    public int f40670c;

    /* renamed from: d */
    public InterfaceC11859a f40671d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ClazzViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f40672a;

        /* renamed from: b */
        public TextView f40673b;

        /* renamed from: c */
        public TextView f40674c;

        /* renamed from: d */
        public ImageView f40675d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.ui.adapter.ClazzSortAdapter$ClazzViewHolder$a */
        public class ViewOnTouchListenerC11858a implements View.OnTouchListener {
            public ViewOnTouchListenerC11858a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v11, MotionEvent event) {
                if (event.getAction() == 0 && ClazzSortAdapter.this.f40671d != null) {
                    ClazzSortAdapter.this.f40671d.mo44956A3(ClazzViewHolder.this);
                    return false;
                }
                return false;
            }
        }

        public ClazzViewHolder(View itemView) {
            super(itemView);
            m45731m();
            m45730l();
        }

        /* renamed from: l */
        private void m45730l() {
            this.f40675d.setOnTouchListener(new ViewOnTouchListenerC11858a());
        }

        /* renamed from: m */
        private void m45731m() {
            this.f40672a = (TextView) this.itemView.findViewById(C8207R.id.tv_name);
            this.f40673b = (TextView) this.itemView.findViewById(C8207R.id.tv_member_count);
            this.f40674c = (TextView) this.itemView.findViewById(C8207R.id.tv_arrow);
            ImageView imageView = (ImageView) this.itemView.findViewById(C8207R.id.iv_option);
            this.f40675d = imageView;
            imageView.setImageResource(C8207R.drawable.public_ic_list_drag);
        }

        /* renamed from: k */
        public final void m45732k(Clazz clazz) {
            this.f40672a.setText(clazz.name);
            if (ClazzSortAdapter.this.f40670c == 1) {
                this.f40674c.setText(clazz.studentcount + "");
                this.f40674c.setVisibility(0);
                this.f40673b.setVisibility(8);
                return;
            }
            this.f40674c.setVisibility(8);
            this.f40673b.setVisibility(0);
            this.f40673b.setText(ClazzSortAdapter.this.f40668a.getString(C8207R.string.course_teacher_tag_student) + clazz.studentcount);
        }

        /* renamed from: n */
        public void m45733n() {
            this.itemView.setTranslationZ(0.0f);
        }

        /* renamed from: o */
        public void m45734o() {
            this.itemView.setTranslationZ(10.0f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class DividerViewHolder extends RecyclerView.ViewHolder {
        public DividerViewHolder(View itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.ClazzSortAdapter$a */
    public interface InterfaceC11859a {
        /* renamed from: A3 */
        void mo44956A3(ClazzViewHolder holder);

        /* renamed from: i */
        void mo44958i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 1 ? new DividerViewHolder(LayoutInflater.from(this.f40668a).inflate(C8207R.layout.item_common_sort_divider, parent, false)) : new ClazzViewHolder(LayoutInflater.from(this.f40668a).inflate(C8207R.layout.item_course_clazz2, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Clazz> list = this.f40669b;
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
    public List<Clazz> m45726q() {
        return this.f40669b;
    }

    /* renamed from: r */
    public void m45727r(int fromPosition, int toPosition) {
        Collections.swap(this.f40669b, fromPosition - 1, toPosition - 1);
        notifyItemMoved(fromPosition, toPosition);
        InterfaceC11859a interfaceC11859a = this.f40671d;
        if (interfaceC11859a != null) {
            interfaceC11859a.mo44958i();
        }
    }

    /* renamed from: s */
    public void m45728s(InterfaceC11859a onItemDragListener) {
        this.f40671d = onItemDragListener;
    }

    public ClazzSortAdapter(Context context, List<Clazz> list, int from) {
        this.f40668a = context;
        this.f40669b = list;
        this.f40670c = from;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        if (viewHolder instanceof ClazzViewHolder) {
            ((ClazzViewHolder) viewHolder).m45732k(this.f40669b.get(position - 1));
        }
    }
}
