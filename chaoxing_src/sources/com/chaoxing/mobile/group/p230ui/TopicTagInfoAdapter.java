package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicTagInfoAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f55304a;

    /* renamed from: b */
    public boolean f55305b = false;

    /* renamed from: c */
    public List<TopicTagsInfo> f55306c;

    /* renamed from: d */
    public InterfaceC15736i f55307d;

    /* renamed from: e */
    public InterfaceC15738k f55308e;

    /* renamed from: f */
    public InterfaceC15737j f55309f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        FOLDER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$a */
    public class ViewOnClickListenerC15728a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicTagsInfo f55310a;

        /* renamed from: b */
        public final /* synthetic */ C15735h f55311b;

        public ViewOnClickListenerC15728a(final TopicTagsInfo val$folder, final C15735h val$holder) {
            this.f55310a = val$folder;
            this.f55311b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicTagInfoAdapter.this.f55308e != null) {
                boolean zMo60877b = TopicTagInfoAdapter.this.f55308e.mo60877b(this.f55310a);
                this.f55311b.f55336i.setChecked(!zMo60877b);
                TopicTagInfoAdapter.this.f55308e.mo60876a(!zMo60877b, this.f55310a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$b */
    public class ViewOnLongClickListenerC15729b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15735h f55313a;

        /* renamed from: b */
        public final /* synthetic */ TopicTagsInfo f55314b;

        public ViewOnLongClickListenerC15729b(final C15735h val$holder, final TopicTagsInfo val$folder) {
            this.f55313a = val$holder;
            this.f55314b = val$folder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (TopicTagInfoAdapter.this.f55307d != null) {
                TopicTagInfoAdapter.this.f55307d.mo60871d(this.f55313a.f55329b, this.f55314b);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$c */
    public class ViewOnClickListenerC15730c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15735h f55316a;

        /* renamed from: b */
        public final /* synthetic */ TopicTagsInfo f55317b;

        public ViewOnClickListenerC15730c(final C15735h val$holder, final TopicTagsInfo val$folder) {
            this.f55316a = val$holder;
            this.f55317b = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicTagInfoAdapter.this.f55307d != null) {
                TopicTagInfoAdapter.this.f55307d.mo60869b(this.f55316a.f55329b, this.f55317b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$d */
    public class ViewOnClickListenerC15731d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15735h f55319a;

        /* renamed from: b */
        public final /* synthetic */ TopicTagsInfo f55320b;

        public ViewOnClickListenerC15731d(final C15735h val$holder, final TopicTagsInfo val$folder) {
            this.f55319a = val$holder;
            this.f55320b = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicTagInfoAdapter.this.f55307d != null) {
                TopicTagInfoAdapter.this.f55307d.mo60872e(this.f55319a.f55329b, this.f55320b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$e */
    public class ViewOnClickListenerC15732e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicTagsInfo f55322a;

        /* renamed from: b */
        public final /* synthetic */ C15735h f55323b;

        public ViewOnClickListenerC15732e(final TopicTagsInfo val$folder, final C15735h val$holder) {
            this.f55322a = val$folder;
            this.f55323b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicTagInfoAdapter.this.f55305b) {
                if (TopicTagInfoAdapter.this.f55308e != null) {
                    boolean zMo60877b = TopicTagInfoAdapter.this.f55308e.mo60877b(this.f55322a);
                    this.f55323b.f55336i.setChecked(!zMo60877b);
                    TopicTagInfoAdapter.this.f55308e.mo60876a(!zMo60877b, this.f55322a);
                }
            } else if (TopicTagInfoAdapter.this.f55307d != null) {
                TopicTagInfoAdapter.this.f55307d.mo60868a(this.f55322a, this.f55323b.f55330c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$f */
    public class ViewOnTouchListenerC15733f implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ C15735h f55325a;

        public ViewOnTouchListenerC15733f(final C15735h val$holder) {
            this.f55325a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (TopicTagInfoAdapter.this.f55309f == null) {
                return false;
            }
            TopicTagInfoAdapter.this.f55309f.mo60875a(this.f55325a);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$g */
    public class C15734g implements CompoundButton.OnCheckedChangeListener {
        public C15734g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$h */
    public class C15735h extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f55328a;

        /* renamed from: b */
        public TopicFolderListItem f55329b;

        /* renamed from: c */
        public View f55330c;

        /* renamed from: d */
        public ImageView f55331d;

        /* renamed from: e */
        public TextView f55332e;

        /* renamed from: f */
        public TextView f55333f;

        /* renamed from: g */
        public TextView f55334g;

        /* renamed from: h */
        public View f55335h;

        /* renamed from: i */
        public CheckBox f55336i;

        /* renamed from: j */
        public ImageView f55337j;

        public C15735h(View convertView) {
            super(convertView);
            this.f55329b = (TopicFolderListItem) convertView;
            this.f55330c = convertView.findViewById(C8207R.id.content_view);
            this.f55331d = (ImageView) convertView.findViewById(C8207R.id.iv_folder);
            this.f55332e = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f55333f = (TextView) convertView.findViewById(C8207R.id.tv_edit);
            this.f55334g = (TextView) convertView.findViewById(C8207R.id.tv_delete);
            this.f55328a = (TextView) convertView.findViewById(C8207R.id.tv_group_count);
            this.f55335h = convertView.findViewById(C8207R.id.view_cover);
            this.f55336i = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f55337j = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$i */
    public interface InterfaceC15736i {
        /* renamed from: a */
        void mo60868a(TopicTagsInfo item, View pView);

        /* renamed from: b */
        void mo60869b(TopicFolderListItem itemView, TopicTagsInfo folder);

        /* renamed from: c */
        boolean mo60870c(TopicTagsInfo item);

        /* renamed from: d */
        void mo60871d(TopicFolderListItem itemView, TopicTagsInfo folder);

        /* renamed from: e */
        void mo60872e(TopicFolderListItem itemView, TopicTagsInfo folder);

        /* renamed from: f */
        boolean mo60873f(TopicTagsInfo item);

        /* renamed from: g */
        void mo60874g(TopicTagsInfo folder, boolean checked);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$j */
    public interface InterfaceC15737j {
        /* renamed from: a */
        void mo60875a(C15735h holder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagInfoAdapter$k */
    public interface InterfaceC15738k {
        /* renamed from: a */
        void mo60876a(boolean selected, TopicTagsInfo resource);

        /* renamed from: b */
        boolean mo60877b(TopicTagsInfo resource);
    }

    /* renamed from: u */
    private void m60860u(CheckBox pCheckBox, Topic topic, TopicTagsInfo folder) {
        InterfaceC15736i interfaceC15736i;
        InterfaceC15736i interfaceC15736i2;
        pCheckBox.setOnCheckedChangeListener(null);
        boolean zMo60870c = false;
        if (this.f55305b) {
            pCheckBox.setVisibility(0);
        } else {
            pCheckBox.setVisibility(8);
        }
        if ((folder == null || (interfaceC15736i2 = this.f55307d) == null) ? false : interfaceC15736i2.mo60873f(folder)) {
            pCheckBox.setChecked(true);
        } else {
            if (folder != null && (interfaceC15736i = this.f55307d) != null) {
                zMo60870c = interfaceC15736i.mo60870c(folder);
            }
            pCheckBox.setChecked(zMo60870c);
        }
        if (!pCheckBox.isEnabled()) {
            pCheckBox.setButtonDrawable(C8207R.drawable.checkbox_unnable);
        } else {
            pCheckBox.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            pCheckBox.setOnCheckedChangeListener(new C15734g());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: r */
    private Context m60859r() {
        return this.f55304a;
    }

    public Object getItem(int position) {
        return this.f55306c.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f55306c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return ViewType.FOLDER.ordinal();
    }

    /* renamed from: t */
    public boolean m60862t() {
        return this.f55305b;
    }

    /* renamed from: v */
    public void m60863v(boolean pChoiceModel) {
        this.f55305b = pChoiceModel;
    }

    /* renamed from: w */
    public final void m60864w(final C15735h holder, final TopicTagsInfo folder) {
        m60860u(holder.f55336i, null, folder);
        if (this.f55305b) {
            holder.f55337j.setVisibility(0);
            InterfaceC15738k interfaceC15738k = this.f55308e;
            if (interfaceC15738k != null) {
                holder.f55336i.setChecked(interfaceC15738k.mo60877b(folder));
            }
            holder.f55336i.setOnClickListener(new ViewOnClickListenerC15728a(folder, holder));
        } else {
            holder.f55337j.setVisibility(8);
        }
        holder.f55333f.setVisibility(8);
        holder.f55334g.setVisibility(8);
        holder.f55332e.setText(folder.getName());
        holder.f55333f.setVisibility(0);
        holder.f55334g.setVisibility(0);
        holder.f55330c.setOnLongClickListener(new ViewOnLongClickListenerC15729b(holder, folder));
        if (this.f55305b) {
            holder.f55330c.setOnLongClickListener(null);
            holder.f55329b.setCanSlide(false);
            holder.f55328a.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            holder.f55329b.setCanSlide(true);
            holder.f55328a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
        }
        holder.f55334g.setOnClickListener(new ViewOnClickListenerC15730c(holder, folder));
        holder.f55333f.setOnClickListener(new ViewOnClickListenerC15731d(holder, folder));
        holder.f55330c.setTag(holder);
        holder.f55330c.setOnClickListener(new ViewOnClickListenerC15732e(folder, holder));
        holder.f55337j.setOnTouchListener(new ViewOnTouchListenerC15733f(holder));
    }

    /* renamed from: x */
    public void m60865x(InterfaceC15736i onFolderOperationListener) {
        this.f55307d = onFolderOperationListener;
    }

    /* renamed from: y */
    public void m60866y(InterfaceC15737j onItemDropListener) {
        this.f55309f = onItemDropListener;
    }

    /* renamed from: z */
    public void m60867z(InterfaceC15738k onItemSelectedListener) {
        this.f55308e = onItemSelectedListener;
    }

    public TopicTagInfoAdapter(Context context, List<TopicTagsInfo> folderList) {
        this.f55304a = context;
        this.f55306c = folderList;
        new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.RGB_565;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder pViewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(pViewHolder, position);
        getItemViewType(position);
        m60864w((C15735h) pViewHolder, (TopicTagsInfo) getItem(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C15735h(LayoutInflater.from(m60859r()).inflate(C8207R.layout.item_sub_topic_tag_folder, (ViewGroup) null));
    }

    /* renamed from: s */
    public int m60861s() {
        return ViewType.values().length;
    }
}
