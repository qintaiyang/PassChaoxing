package com.chaoxing.mobile.course.p225ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseChapterListAdapter extends RecyclerView.Adapter {

    /* renamed from: j */
    public static final int f40679j = 0;

    /* renamed from: k */
    public static final int f40680k = 1;

    /* renamed from: a */
    public Context f40681a;

    /* renamed from: b */
    public ArrayList<Knowledge> f40682b;

    /* renamed from: c */
    public InterfaceC11868i f40683c;

    /* renamed from: d */
    public String f40684d;

    /* renamed from: e */
    public boolean f40685e = false;

    /* renamed from: f */
    public int f40686f = 0;

    /* renamed from: g */
    public InterfaceC37621c f40687g;

    /* renamed from: h */
    public InterfaceC37622d f40688h;

    /* renamed from: i */
    public boolean f40689i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseChapterListAdapter$a */
    public class ViewOnLongClickListenerC11860a implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView.ViewHolder f40690a;

        public ViewOnLongClickListenerC11860a(final RecyclerView.ViewHolder val$holder) {
            this.f40690a = val$holder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            CourseChapterListAdapter.this.f40688h.mo23858m(v11, this.f40690a.getAdapterPosition());
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseChapterListAdapter$b */
    public class ViewOnClickListenerC11861b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView.ViewHolder f40692a;

        public ViewOnClickListenerC11861b(final RecyclerView.ViewHolder val$holder) {
            this.f40692a = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseChapterListAdapter.this.f40687g.mo20919a(v11, this.f40692a.getAdapterPosition());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseChapterListAdapter$c */
    public class ViewOnTouchListenerC11862c implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ C11869j f40694a;

        public ViewOnTouchListenerC11862c(final C11869j val$holder) {
            this.f40694a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0 && CourseChapterListAdapter.this.f40683c != null) {
                CourseChapterListAdapter.this.f40683c.mo27098b(this.f40694a);
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseChapterListAdapter$d */
    public class ViewOnClickListenerC11863d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f40696a;

        public ViewOnClickListenerC11863d(final Knowledge val$chapter) {
            this.f40696a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseChapterListAdapter.this.f40683c != null) {
                CourseChapterListAdapter.this.f40683c.mo27099c(this.f40696a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseChapterListAdapter$e */
    public class ViewOnTouchListenerC11864e implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ C11867h f40698a;

        public ViewOnTouchListenerC11864e(final C11867h val$holder) {
            this.f40698a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0 && CourseChapterListAdapter.this.f40683c != null) {
                CourseChapterListAdapter.this.f40683c.mo27098b(this.f40698a);
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseChapterListAdapter$f */
    public class ViewOnClickListenerC11865f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f40700a;

        /* renamed from: b */
        public final /* synthetic */ Knowledge f40701b;

        /* renamed from: c */
        public final /* synthetic */ C11867h f40702c;

        public ViewOnClickListenerC11865f(final int val$position, final Knowledge val$chapter, final C11867h val$holder) {
            this.f40700a = val$position;
            this.f40701b = val$chapter;
            this.f40702c = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseChapterListAdapter.this.f40683c != null) {
                CourseChapterListAdapter.this.f40683c.mo27097a(this.f40700a, this.f40701b);
                ArrayList<Knowledge> arrayList = this.f40701b.childList;
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.f40702c.f40711d.setVisibility(0);
                    if (this.f40701b.isExpanded()) {
                        this.f40702c.f40711d.setImageResource(C8207R.drawable.group_tea_expand_arrow_up);
                    } else {
                        this.f40702c.f40711d.setImageResource(C8207R.drawable.group_tea_unexpand_arrow_down);
                    }
                } else {
                    this.f40702c.f40711d.setVisibility(8);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseChapterListAdapter$g */
    public class ViewOnClickListenerC11866g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f40704a;

        /* renamed from: b */
        public final /* synthetic */ Knowledge f40705b;

        /* renamed from: c */
        public final /* synthetic */ C11867h f40706c;

        public ViewOnClickListenerC11866g(final int val$position, final Knowledge val$chapter, final C11867h val$holder) {
            this.f40704a = val$position;
            this.f40705b = val$chapter;
            this.f40706c = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseChapterListAdapter.this.f40683c != null) {
                CourseChapterListAdapter.this.f40683c.mo27097a(this.f40704a, this.f40705b);
                ArrayList<Knowledge> arrayList = this.f40705b.childList;
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.f40706c.f40711d.setVisibility(0);
                    if (this.f40705b.isExpanded()) {
                        this.f40706c.f40711d.setImageResource(C8207R.drawable.group_tea_expand_arrow_up);
                    } else {
                        this.f40706c.f40711d.setImageResource(C8207R.drawable.group_tea_unexpand_arrow_down);
                    }
                } else {
                    this.f40706c.f40711d.setVisibility(8);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseChapterListAdapter$h */
    public class C11867h extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f40708a;

        /* renamed from: b */
        public TextView f40709b;

        /* renamed from: c */
        public AppCompatImageView f40710c;

        /* renamed from: d */
        public AppCompatImageView f40711d;

        /* renamed from: e */
        public AppCompatImageView f40712e;

        public C11867h(View view) {
            super(view);
            this.f40708a = (TextView) view.findViewById(C8207R.id.tv_node_index);
            this.f40709b = (TextView) view.findViewById(C8207R.id.tv_node_title);
            this.f40710c = (AppCompatImageView) view.findViewById(C8207R.id.iv_add);
            this.f40711d = (AppCompatImageView) view.findViewById(C8207R.id.iv_status);
            this.f40712e = (AppCompatImageView) view.findViewById(C8207R.id.iv_sort);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseChapterListAdapter$i */
    public interface InterfaceC11868i {
        /* renamed from: a */
        void mo27097a(int position, Knowledge item);

        /* renamed from: b */
        void mo27098b(RecyclerView.ViewHolder holder);

        /* renamed from: c */
        void mo27099c(Knowledge chapter);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CourseChapterListAdapter$j */
    public class C11869j extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public AppCompatTextView f40714a;

        /* renamed from: b */
        public AppCompatTextView f40715b;

        /* renamed from: c */
        public AppCompatTextView f40716c;

        /* renamed from: d */
        public AppCompatImageView f40717d;

        public C11869j(View view) {
            super(view);
            this.f40714a = (AppCompatTextView) view.findViewById(C8207R.id.tv_icon);
            this.f40715b = (AppCompatTextView) view.findViewById(C8207R.id.tv_index);
            this.f40716c = (AppCompatTextView) view.findViewById(C8207R.id.tv_title);
            this.f40717d = (AppCompatImageView) view.findViewById(C8207R.id.iv_sort);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 0) {
            return new C11867h(LayoutInflater.from(this.f40681a).inflate(C8207R.layout.item_chapter_node, (ViewGroup) null));
        }
        if (viewType == 1) {
            return new C11869j(LayoutInflater.from(this.f40681a).inflate(C8207R.layout.item_chapter_sub, (ViewGroup) null));
        }
        return null;
    }

    /* renamed from: A */
    public final void m45738A(int position, Knowledge chapter, C11869j holder) {
        int i11 = chapter.jobcount;
        if (i11 > 0) {
            if (i11 <= 9) {
                holder.f40714a.setText(" " + chapter.jobcount + "");
            } else {
                holder.f40714a.setText(chapter.jobcount + "");
            }
            holder.f40714a.setBackgroundResource(C8207R.drawable.yellownode);
        } else {
            holder.f40714a.setBackgroundResource(C8207R.drawable.whitenode);
            holder.f40714a.setText("");
        }
        holder.f40716c.setText(chapter.name);
        if (TextUtils.isEmpty(this.f40684d) || TextUtils.equals("Number", this.f40684d)) {
            holder.f40715b.setText(chapter.label);
        } else if (TextUtils.equals("Dot", this.f40684d)) {
            holder.f40715b.setText("");
        }
        if (!this.f40685e) {
            holder.f40717d.setVisibility(8);
        } else {
            holder.f40717d.setVisibility(0);
            holder.f40717d.setOnTouchListener(new ViewOnTouchListenerC11862c(holder));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<Knowledge> arrayList = this.f40682b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: q */
    public String m45739q() {
        return this.f40684d;
    }

    /* renamed from: r */
    public Knowledge m45740r(int arg0) {
        ArrayList<Knowledge> arrayList = this.f40682b;
        if (arrayList != null) {
            return arrayList.get(arg0);
        }
        return null;
    }

    /* renamed from: s */
    public void m45741s(String bulletformat) {
        this.f40684d = bulletformat;
    }

    /* renamed from: t */
    public void m45742t(boolean editable) {
        this.f40689i = editable;
    }

    /* renamed from: u */
    public final void m45743u(int position, Knowledge chapter, C11867h holder) {
        holder.f40709b.setText(chapter.name);
        if (TextUtils.isEmpty(this.f40684d) || TextUtils.equals("Number", this.f40684d)) {
            if (chapter.label.length() == 1) {
                holder.f40708a.setText(" " + chapter.label);
            } else {
                holder.f40708a.setText(chapter.label);
            }
        } else if (TextUtils.equals("Dot", this.f40684d)) {
            holder.f40708a.setText("");
        }
        if (this.f40689i) {
            holder.f40710c.setOnClickListener(new ViewOnClickListenerC11863d(chapter));
            holder.f40710c.setVisibility(0);
        } else {
            holder.f40710c.setVisibility(8);
        }
        boolean z11 = this.f40685e;
        if (z11 && this.f40686f == 1) {
            holder.f40712e.setVisibility(0);
            holder.f40711d.setVisibility(8);
            holder.f40712e.setOnTouchListener(new ViewOnTouchListenerC11864e(holder));
            return;
        }
        if (z11) {
            holder.f40711d.setVisibility(8);
            holder.f40712e.setVisibility(8);
            return;
        }
        holder.f40711d.setVisibility(8);
        holder.f40712e.setVisibility(8);
        holder.itemView.setOnClickListener(new ViewOnClickListenerC11865f(position, chapter, holder));
        holder.f40711d.setOnClickListener(new ViewOnClickListenerC11866g(position, chapter, holder));
        ArrayList<Knowledge> arrayList = chapter.childList;
        if (arrayList == null || arrayList.isEmpty()) {
            holder.f40711d.setVisibility(8);
            return;
        }
        holder.f40711d.setVisibility(0);
        if (chapter.isExpanded()) {
            holder.f40711d.setImageResource(C8207R.drawable.group_tea_expand_arrow_up);
        } else {
            holder.f40711d.setImageResource(C8207R.drawable.group_tea_unexpand_arrow_down);
        }
    }

    /* renamed from: v */
    public void m45744v(InterfaceC37621c mOnItemClickListener) {
        this.f40687g = mOnItemClickListener;
    }

    /* renamed from: w */
    public void m45745w(InterfaceC37622d mOnItemLongClickListener) {
        this.f40688h = mOnItemLongClickListener;
    }

    /* renamed from: x */
    public void m45746x(InterfaceC11868i onOptionSelectedListener) {
        this.f40683c = onOptionSelectedListener;
    }

    /* renamed from: y */
    public void m45747y(int sortMode) {
        this.f40686f = sortMode;
    }

    /* renamed from: z */
    public void m45748z(boolean sortAble) {
        this.f40685e = sortAble;
    }

    public CourseChapterListAdapter(Context mContext, ArrayList<Knowledge> list) {
        this.f40681a = mContext;
        this.f40682b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (m45740r(position).layer != 1) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Knowledge knowledgeM45740r = m45740r(position);
        if (this.f40688h != null) {
            holder.itemView.setOnLongClickListener(new ViewOnLongClickListenerC11860a(holder));
        }
        if (knowledgeM45740r.layer == 1) {
            m45743u(position, knowledgeM45740r, (C11867h) holder);
            return;
        }
        if (this.f40687g != null) {
            holder.itemView.setOnClickListener(new ViewOnClickListenerC11861b(holder));
        }
        m45738A(position, knowledgeM45740r, (C11869j) holder);
    }
}
