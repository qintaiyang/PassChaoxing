package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.FooterViewHolder;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BatchEditTagFolderAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<TopicFolder> f50627a;

    /* renamed from: b */
    public Context f50628b;

    /* renamed from: i */
    public InterfaceC14620d f50635i;

    /* renamed from: k */
    public boolean f50637k;

    /* renamed from: c */
    public int f50629c = 0;

    /* renamed from: d */
    public int f50630d = 2;

    /* renamed from: e */
    public int f50631e = 5;

    /* renamed from: f */
    public boolean f50632f = false;

    /* renamed from: g */
    public int f50633g = 100;

    /* renamed from: h */
    public ArrayList<TopicFolder> f50634h = new ArrayList<>();

    /* renamed from: j */
    public List<View> f50636j = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class FolderViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f50638a;

        /* renamed from: b */
        public final ImageView f50639b;

        /* renamed from: c */
        public final CheckBox f50640c;

        /* renamed from: d */
        public final View f50641d;

        public FolderViewHolder(View rootView) {
            super(rootView);
            this.f50638a = (TextView) rootView.findViewById(C8207R.id.tvName);
            this.f50639b = (ImageView) rootView.findViewById(C8207R.id.iv_sort);
            this.f50640c = (CheckBox) rootView.findViewById(C8207R.id.cbSelect);
            this.f50641d = rootView.findViewById(C8207R.id.rlContainer);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderAdapter$a */
    public class C14617a extends RecyclerView.ViewHolder {
        public C14617a(View itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderAdapter$b */
    public class ViewOnClickListenerC14618b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f50644a;

        /* renamed from: b */
        public final /* synthetic */ FolderViewHolder f50645b;

        public ViewOnClickListenerC14618b(final TopicFolder val$folder, final FolderViewHolder val$holder) {
            this.f50644a = val$folder;
            this.f50645b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            boolean zMo56442c = BatchEditTagFolderAdapter.this.f50635i.mo56442c(this.f50644a);
            if (BatchEditTagFolderAdapter.this.f50634h.size() >= BatchEditTagFolderAdapter.this.f50633g && !zMo56442c) {
                C6518a.m23606k(BatchEditTagFolderAdapter.this.f50628b, BatchEditTagFolderAdapter.this.f50628b.getString(C8207R.string.group_choose_max_count, Integer.valueOf(BatchEditTagFolderAdapter.this.f50633g))).m23623s();
            } else {
                this.f50645b.f50640c.setChecked(!zMo56442c);
                BatchEditTagFolderAdapter.this.f50635i.mo56440a(this.f50644a, !zMo56442c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderAdapter$c */
    public class ViewOnTouchListenerC14619c implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ FolderViewHolder f50647a;

        public ViewOnTouchListenerC14619c(final FolderViewHolder val$holder) {
            this.f50647a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (BatchEditTagFolderAdapter.this.f50635i == null) {
                return false;
            }
            BatchEditTagFolderAdapter.this.f50635i.mo56443d(this.f50647a);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderAdapter$d */
    public interface InterfaceC14620d {
        /* renamed from: a */
        void mo56440a(TopicFolder topicFolder, boolean select);

        /* renamed from: b */
        void mo56441b(Topic topic, boolean select);

        /* renamed from: c */
        boolean mo56442c(TopicFolder topicFolder);

        /* renamed from: d */
        void mo56443d(FolderViewHolder holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f50627a.size() + (m56456u() ? 1 : 0) + this.f50636j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.f50632f) {
            if (position == 0) {
                return this.f50630d;
            }
            position--;
        }
        return position < this.f50627a.size() ? this.f50629c : this.f50631e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == this.f50630d ? new C14617a(LayoutInflater.from(this.f50628b).inflate(C8207R.layout.header_label_edit, parent, false)) : viewType == this.f50629c ? new FolderViewHolder(LayoutInflater.from(this.f50628b).inflate(C8207R.layout.layout_edit_topicfolder, (ViewGroup) null)) : new FooterViewHolder(this.f50636j.get(0));
    }

    /* renamed from: r */
    public void m56453r(View footer) {
        this.f50636j.add(footer);
    }

    /* renamed from: s */
    public List<View> m56454s() {
        return this.f50636j;
    }

    /* renamed from: t */
    public boolean m56455t() {
        return this.f50637k;
    }

    /* renamed from: u */
    public boolean m56456u() {
        return this.f50632f;
    }

    /* renamed from: v */
    public void m56457v(boolean footIsShow) {
        this.f50637k = footIsShow;
    }

    /* renamed from: w */
    public void m56458w(InterfaceC14620d onItemDropListener) {
        this.f50635i = onItemDropListener;
    }

    /* renamed from: x */
    public void m56459x(ArrayList<TopicFolder> pSelectFolders) {
        this.f50634h = pSelectFolders;
    }

    /* renamed from: y */
    public void m56460y(boolean showSortHintBar) {
        if (this.f50632f != showSortHintBar) {
            this.f50632f = showSortHintBar;
            notifyDataSetChanged();
        }
    }

    public BatchEditTagFolderAdapter(Context context, List<TopicFolder> mTopicFolders) {
        this.f50628b = context;
        this.f50627a = mTopicFolders;
    }

    public Object getItem(int position) {
        if (m56456u()) {
            if (position == 0) {
                return null;
            }
            position--;
        }
        if (position < this.f50627a.size()) {
            return this.f50627a.get(position);
        }
        return this.f50636j.get(position - this.f50627a.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final RecyclerView.ViewHolder viewholder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewholder, position);
        int itemViewType = getItemViewType(position);
        if (itemViewType == this.f50629c) {
            FolderViewHolder folderViewHolder = (FolderViewHolder) viewholder;
            TopicFolder topicFolder = (TopicFolder) getItem(position);
            folderViewHolder.f50638a.setText(topicFolder.getName());
            if (this.f50635i != null) {
                folderViewHolder.f50640c.setChecked(this.f50635i.mo56442c(topicFolder));
                folderViewHolder.f50641d.setOnClickListener(new ViewOnClickListenerC14618b(topicFolder, folderViewHolder));
                folderViewHolder.f50640c.setClickable(false);
                folderViewHolder.f50639b.setOnTouchListener(new ViewOnTouchListenerC14619c(folderViewHolder));
                return;
            }
            return;
        }
        if (itemViewType == this.f50631e) {
            Object item = getItem(position);
            if (item instanceof ListFooter) {
                ((ListFooter) item).m107024j();
            }
        }
    }
}
