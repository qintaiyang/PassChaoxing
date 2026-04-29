package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicDeleteCauseAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f54383a;

    /* renamed from: b */
    public boolean f54384b = false;

    /* renamed from: c */
    public List<TopicTagsInfo> f54385c;

    /* renamed from: d */
    public InterfaceC15526h f54386d;

    /* renamed from: e */
    public InterfaceC15527i f54387e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        FOLDER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseAdapter$a */
    public class ViewOnClickListenerC15519a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicTagsInfo f54388a;

        /* renamed from: b */
        public final /* synthetic */ C15525g f54389b;

        public ViewOnClickListenerC15519a(final TopicTagsInfo val$folder, final C15525g val$holder) {
            this.f54388a = val$folder;
            this.f54389b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicDeleteCauseAdapter.this.f54387e != null) {
                boolean zMo60014b = TopicDeleteCauseAdapter.this.f54387e.mo60014b(this.f54388a);
                this.f54389b.f54410g.setChecked(!zMo60014b);
                TopicDeleteCauseAdapter.this.f54387e.mo60013a(!zMo60014b, this.f54388a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseAdapter$b */
    public class ViewOnLongClickListenerC15520b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15525g f54391a;

        /* renamed from: b */
        public final /* synthetic */ TopicTagsInfo f54392b;

        public ViewOnLongClickListenerC15520b(final C15525g val$holder, final TopicTagsInfo val$folder) {
            this.f54391a = val$holder;
            this.f54392b = val$folder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (TopicDeleteCauseAdapter.this.f54386d != null) {
                TopicDeleteCauseAdapter.this.f54386d.mo60009d(this.f54391a.f54404a, this.f54392b);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseAdapter$c */
    public class ViewOnClickListenerC15521c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15525g f54394a;

        /* renamed from: b */
        public final /* synthetic */ TopicTagsInfo f54395b;

        public ViewOnClickListenerC15521c(final C15525g val$holder, final TopicTagsInfo val$folder) {
            this.f54394a = val$holder;
            this.f54395b = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicDeleteCauseAdapter.this.f54386d != null) {
                TopicDeleteCauseAdapter.this.f54386d.mo60007b(this.f54394a.f54404a, this.f54395b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseAdapter$d */
    public class ViewOnClickListenerC15522d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15525g f54397a;

        /* renamed from: b */
        public final /* synthetic */ TopicTagsInfo f54398b;

        public ViewOnClickListenerC15522d(final C15525g val$holder, final TopicTagsInfo val$folder) {
            this.f54397a = val$holder;
            this.f54398b = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicDeleteCauseAdapter.this.f54386d != null) {
                TopicDeleteCauseAdapter.this.f54386d.mo60010e(this.f54397a.f54404a, this.f54398b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseAdapter$e */
    public class ViewOnClickListenerC15523e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicTagsInfo f54400a;

        /* renamed from: b */
        public final /* synthetic */ C15525g f54401b;

        public ViewOnClickListenerC15523e(final TopicTagsInfo val$folder, final C15525g val$holder) {
            this.f54400a = val$folder;
            this.f54401b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicDeleteCauseAdapter.this.f54384b) {
                if (TopicDeleteCauseAdapter.this.f54387e != null) {
                    boolean zMo60014b = TopicDeleteCauseAdapter.this.f54387e.mo60014b(this.f54400a);
                    this.f54401b.f54410g.setChecked(!zMo60014b);
                    TopicDeleteCauseAdapter.this.f54387e.mo60013a(!zMo60014b, this.f54400a);
                }
            } else if (TopicDeleteCauseAdapter.this.f54386d != null) {
                TopicDeleteCauseAdapter.this.f54386d.mo60006a(this.f54400a, this.f54401b.f54405b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseAdapter$f */
    public class C15524f implements CompoundButton.OnCheckedChangeListener {
        public C15524f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseAdapter$g */
    public class C15525g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TopicFolderListItem f54404a;

        /* renamed from: b */
        public View f54405b;

        /* renamed from: c */
        public TextView f54406c;

        /* renamed from: d */
        public TextView f54407d;

        /* renamed from: e */
        public TextView f54408e;

        /* renamed from: f */
        public TextView f54409f;

        /* renamed from: g */
        public CheckBox f54410g;

        public C15525g(View convertView) {
            super(convertView);
            this.f54404a = (TopicFolderListItem) convertView;
            this.f54405b = convertView.findViewById(C8207R.id.content_view);
            this.f54406c = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f54408e = (TextView) convertView.findViewById(C8207R.id.tv_edit);
            this.f54409f = (TextView) convertView.findViewById(C8207R.id.tv_delete);
            this.f54407d = (TextView) convertView.findViewById(C8207R.id.tv_group_count);
            this.f54410g = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseAdapter$h */
    public interface InterfaceC15526h {
        /* renamed from: a */
        void mo60006a(TopicTagsInfo item, View pView);

        /* renamed from: b */
        void mo60007b(TopicFolderListItem itemView, TopicTagsInfo folder);

        /* renamed from: c */
        boolean mo60008c(TopicTagsInfo item);

        /* renamed from: d */
        void mo60009d(TopicFolderListItem itemView, TopicTagsInfo folder);

        /* renamed from: e */
        void mo60010e(TopicFolderListItem itemView, TopicTagsInfo folder);

        /* renamed from: f */
        boolean mo60011f(TopicTagsInfo item);

        /* renamed from: g */
        void mo60012g(TopicTagsInfo folder, boolean checked);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseAdapter$i */
    public interface InterfaceC15527i {
        /* renamed from: a */
        void mo60013a(boolean selected, TopicTagsInfo resource);

        /* renamed from: b */
        boolean mo60014b(TopicTagsInfo resource);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: t */
    public final void m60000t(CheckBox pCheckBox, Topic topic, TopicTagsInfo folder) {
        InterfaceC15526h interfaceC15526h;
        InterfaceC15526h interfaceC15526h2;
        pCheckBox.setOnCheckedChangeListener(null);
        boolean zMo60008c = false;
        if (this.f54384b) {
            pCheckBox.setVisibility(0);
        } else {
            pCheckBox.setVisibility(8);
        }
        if ((folder == null || (interfaceC15526h2 = this.f54386d) == null) ? false : interfaceC15526h2.mo60011f(folder)) {
            pCheckBox.setChecked(true);
        } else {
            if (folder != null && (interfaceC15526h = this.f54386d) != null) {
                zMo60008c = interfaceC15526h.mo60008c(folder);
            }
            pCheckBox.setChecked(zMo60008c);
        }
        if (!pCheckBox.isEnabled()) {
            pCheckBox.setButtonDrawable(C8207R.drawable.checkbox_unnable);
        } else {
            pCheckBox.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            pCheckBox.setOnCheckedChangeListener(new C15524f());
        }
    }

    /* renamed from: q */
    private Context m59997q() {
        return this.f54383a;
    }

    public Object getItem(int position) {
        return this.f54385c.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f54385c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return ViewType.FOLDER.ordinal();
    }

    /* renamed from: s */
    public boolean m59999s() {
        return this.f54384b;
    }

    /* renamed from: u */
    public void m60001u(boolean pChoiceModel) {
        this.f54384b = pChoiceModel;
    }

    /* renamed from: v */
    public final void m60002v(final C15525g holder, final TopicTagsInfo folder) {
        m60000t(holder.f54410g, null, folder);
        if (this.f54384b) {
            InterfaceC15527i interfaceC15527i = this.f54387e;
            if (interfaceC15527i != null) {
                holder.f54410g.setChecked(interfaceC15527i.mo60014b(folder));
            }
            holder.f54410g.setOnClickListener(new ViewOnClickListenerC15519a(folder, holder));
        }
        holder.f54408e.setVisibility(8);
        holder.f54409f.setVisibility(8);
        holder.f54406c.setText(folder.getName());
        holder.f54408e.setVisibility(8);
        holder.f54409f.setVisibility(0);
        holder.f54405b.setOnLongClickListener(new ViewOnLongClickListenerC15520b(holder, folder));
        if (this.f54384b) {
            holder.f54405b.setOnLongClickListener(null);
            holder.f54404a.setCanSlide(false);
            holder.f54407d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            holder.f54404a.setCanSlide(true);
            holder.f54407d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
        }
        holder.f54409f.setOnClickListener(new ViewOnClickListenerC15521c(holder, folder));
        holder.f54408e.setOnClickListener(new ViewOnClickListenerC15522d(holder, folder));
        holder.f54405b.setTag(holder);
        holder.f54405b.setOnClickListener(new ViewOnClickListenerC15523e(folder, holder));
    }

    /* renamed from: w */
    public void m60003w(InterfaceC15526h onFolderOperationListener) {
        this.f54386d = onFolderOperationListener;
    }

    /* renamed from: x */
    public void m60004x(InterfaceC15527i onItemSelectedListener) {
        this.f54387e = onItemSelectedListener;
    }

    public TopicDeleteCauseAdapter(Context context, List<TopicTagsInfo> folderList) {
        this.f54383a = context;
        this.f54385c = folderList;
        new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.RGB_565;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder pViewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(pViewHolder, position);
        getItemViewType(position);
        m60002v((C15525g) pViewHolder, (TopicTagsInfo) getItem(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C15525g(LayoutInflater.from(m59997q()).inflate(C8207R.layout.item_sub_topic_delete_cause, (ViewGroup) null));
    }

    /* renamed from: r */
    public int m59998r() {
        return ViewType.values().length;
    }

    /* renamed from: y */
    public void m60005y(View view) {
        C37443h.m153811b(view);
    }
}
