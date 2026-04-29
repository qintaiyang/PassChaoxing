package com.chaoxing.mobile.downloadspecial;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.DownloadState;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadspecial.bean.ChildrenBean;
import com.chaoxing.mobile.util.C22781m0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ChapterDownloadAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public final LayoutInflater f41537a;

    /* renamed from: b */
    public Activity f41538b;

    /* renamed from: c */
    public ArrayList<ChildrenBean> f41539c;

    /* renamed from: d */
    public InterfaceC12069c f41540d;

    /* renamed from: e */
    public boolean f41541e = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ChapterHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RelativeLayout f41542a;

        /* renamed from: b */
        public ImageView f41543b;

        /* renamed from: c */
        public TextView f41544c;

        /* renamed from: d */
        public CheckBox f41545d;

        /* renamed from: e */
        public View f41546e;

        /* renamed from: f */
        public TextView f41547f;

        public ChapterHolder(View itemView) {
            super(itemView);
            this.f41544c = (TextView) itemView.findViewById(C8207R.id.tvTitle);
            this.f41545d = (CheckBox) itemView.findViewById(C8207R.id.cb_checked);
            this.f41546e = itemView.findViewById(C8207R.id.llContainer);
            this.f41543b = (ImageView) itemView.findViewById(C8207R.id.ivShowEnable);
            this.f41542a = (RelativeLayout) itemView.findViewById(C8207R.id.rlContainer);
            this.f41547f = (TextView) itemView.findViewById(C8207R.id.tvPacketSize);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ChapterNodeHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f41549a;

        public ChapterNodeHolder(View itemView) {
            super(itemView);
            this.f41549a = (TextView) itemView.findViewById(C8207R.id.tvTitle);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        ITEM_NODE,
        ITEM_SUB
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadspecial.ChapterDownloadAdapter$a */
    public class ViewOnClickListenerC12067a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ChildrenBean f41551a;

        /* renamed from: b */
        public final /* synthetic */ ChapterHolder f41552b;

        public ViewOnClickListenerC12067a(final ChildrenBean val$chapterItem, final ChapterHolder val$holder) {
            this.f41551a = val$chapterItem;
            this.f41552b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!ChapterDownloadAdapter.this.f41541e && TextUtils.isEmpty(this.f41551a.getDownUrl())) {
                ChapterDownloadAdapter.this.f41540d.mo46547a(this.f41551a);
            } else {
                boolean zIsChecked = this.f41552b.f41545d.isChecked();
                this.f41552b.f41545d.setChecked(!zIsChecked);
                if (!zIsChecked) {
                    ChapterDownloadAdapter.this.f41540d.mo46547a(this.f41551a);
                } else {
                    ChapterDownloadAdapter.this.f41540d.mo46548b(this.f41551a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ChapterDownloadAdapter$c */
    public interface InterfaceC12069c {
        /* renamed from: a */
        void mo46547a(ChildrenBean chapterItem);

        /* renamed from: b */
        void mo46548b(ChildrenBean chapterItem);

        /* renamed from: c */
        void mo46549c(ChildrenBean chapterItem);

        /* renamed from: d */
        boolean mo46550d(ChildrenBean chapterItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ChapterDownloadAdapter$b */
    public static /* synthetic */ class C12068b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41554a;

        static {
            int[] iArr = new int[DownloadState.values().length];
            f41554a = iArr;
            try {
                iArr[DownloadState.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41554a[DownloadState.INITIALIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41554a[DownloadState.PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<ChildrenBean> arrayList = this.f41539c;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f41539c.get(position).getLayer() <= 1 ? ItemType.ITEM_NODE.ordinal() : ItemType.ITEM_SUB.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == ItemType.ITEM_NODE.ordinal() ? new ChapterNodeHolder(this.f41537a.inflate(C8207R.layout.item_select_subchapter_node, parent, false)) : new ChapterHolder(this.f41537a.inflate(C8207R.layout.item_chapterdownload, parent, false));
    }

    /* renamed from: q */
    public final void m46542q(final ChapterHolder holder, final ChildrenBean chapterItem) {
        holder.f41544c.setText(chapterItem.getName());
        DownloadTask task = chapterItem.getTask();
        if (task == null || this.f41541e) {
            holder.f41547f.setText(C22781m0.m91388a(chapterItem.getPackSize()));
        } else {
            holder.f41547f.setText(m46541p(task, chapterItem.getPackSize()));
            chapterItem.setDownload(true);
        }
        if (!this.f41541e && chapterItem.isDownload()) {
            holder.f41546e.setOnClickListener(null);
            holder.f41543b.setVisibility(0);
            holder.f41545d.setVisibility(8);
            return;
        }
        holder.f41543b.setVisibility(8);
        holder.f41545d.setVisibility(0);
        InterfaceC12069c interfaceC12069c = this.f41540d;
        if (interfaceC12069c != null) {
            if (interfaceC12069c.mo46550d(chapterItem)) {
                holder.f41545d.setChecked(true);
            } else {
                holder.f41545d.setChecked(false);
            }
        }
        holder.f41546e.setOnClickListener(new ViewOnClickListenerC12067a(chapterItem, holder));
    }

    /* renamed from: r */
    public final void m46543r(final ChapterNodeHolder holder, final ChildrenBean item) {
        holder.f41549a.setText(item.getName());
    }

    /* renamed from: s */
    public final void m46544s(ChapterHolder holder) {
        holder.f41545d.setVisibility(0);
        holder.f41543b.setVisibility(8);
        holder.f41545d.setOnCheckedChangeListener(null);
        holder.f41544c.setTextSize(16.0f);
        holder.f41544c.setTextColor(this.f41538b.getResources().getColor(C8207R.color.select_res_chapter_content_color));
    }

    /* renamed from: t */
    public void m46545t(InterfaceC12069c onItemCheckedChangedListener) {
        this.f41540d = onItemCheckedChangedListener;
    }

    /* renamed from: u */
    public void m46546u(boolean selectAble) {
        this.f41541e = selectAble;
    }

    public ChapterDownloadAdapter(Activity activity, ArrayList<ChildrenBean> datas) {
        this.f41539c = new ArrayList<>();
        this.f41538b = activity;
        this.f41537a = LayoutInflater.from(activity);
        this.f41539c = datas;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ChildrenBean childrenBean = this.f41539c.get(position);
        if (holder instanceof ChapterNodeHolder) {
            m46543r((ChapterNodeHolder) holder, childrenBean);
        } else if (holder instanceof ChapterHolder) {
            ChapterHolder chapterHolder = (ChapterHolder) holder;
            m46544s(chapterHolder);
            m46542q(chapterHolder, childrenBean);
        }
    }

    /* renamed from: p */
    public final String m46541p(DownloadTask task, long packageSize) {
        int i11 = C12068b.f41554a[task.getDownloadState().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    return C22781m0.m91388a(packageSize);
                }
                return this.f41538b.getString(C8207R.string.downloadres_chapterDownload_waitdownload);
            }
            return this.f41538b.getString(C8207R.string.downloadres_chapterDownload_waitdownload);
        }
        return this.f41538b.getString(C8207R.string.downloadres_chapterDownload_downloadding);
    }
}
