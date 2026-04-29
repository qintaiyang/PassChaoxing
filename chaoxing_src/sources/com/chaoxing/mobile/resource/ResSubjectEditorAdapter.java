package com.chaoxing.mobile.resource;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResSubjectEditorAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: h */
    public static final int f76679h = 0;

    /* renamed from: i */
    public static final int f76680i = 1;

    /* renamed from: a */
    public Context f76681a;

    /* renamed from: b */
    public LayoutInflater f76682b;

    /* renamed from: c */
    public List<Resource> f76683c;

    /* renamed from: d */
    public InterfaceC20889e f76684d;

    /* renamed from: e */
    public int f76685e;

    /* renamed from: f */
    public InterfaceC20891g f76686f;

    /* renamed from: g */
    public InterfaceC20890f f76687g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ShowMode {
        NORMAL,
        EDIT,
        MOVE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectEditorAdapter$a */
    public class ViewOnTouchListenerC20885a implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ C20892h f76688a;

        public ViewOnTouchListenerC20885a(final C20892h val$itemHolder) {
            this.f76688a = val$itemHolder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (ResSubjectEditorAdapter.this.f76687g == null) {
                return false;
            }
            ResSubjectEditorAdapter.this.f76687g.mo82511b(this.f76688a);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectEditorAdapter$b */
    public class ViewOnLongClickListenerC20886b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C20892h f76690a;

        public ViewOnLongClickListenerC20886b(final C20892h val$itemHolder) {
            this.f76690a = val$itemHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ResSubjectEditorAdapter.this.f76687g != null) {
                ResSubjectEditorAdapter.this.f76687g.mo82511b(this.f76690a);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectEditorAdapter$c */
    public class C20887c implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76692a;

        public C20887c(final Resource val$item) {
            this.f76692a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ResSubjectEditorAdapter.this.f76684d.mo82509b(isChecked, this.f76692a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectEditorAdapter$d */
    public class ViewOnClickListenerC20888d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76694a;

        public ViewOnClickListenerC20888d(final Resource val$item) {
            this.f76694a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ResSubjectEditorAdapter.this.f76686f.mo82514c(this.f76694a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectEditorAdapter$e */
    public interface InterfaceC20889e {
        /* renamed from: a */
        boolean mo82508a(Resource item);

        /* renamed from: b */
        void mo82509b(boolean checked, Resource item);

        /* renamed from: c */
        boolean mo82510c(Resource item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectEditorAdapter$f */
    public interface InterfaceC20890f {
        /* renamed from: b */
        void mo82511b(RecyclerView.ViewHolder viewHolder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectEditorAdapter$g */
    public interface InterfaceC20891g {
        /* renamed from: a */
        boolean mo82512a(Resource resource);

        /* renamed from: b */
        boolean mo82513b(FolderInfo folderInfo);

        /* renamed from: c */
        void mo82514c(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectEditorAdapter$h */
    public static class C20892h extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f76696a;

        /* renamed from: b */
        public CheckBox f76697b;

        /* renamed from: c */
        public View f76698c;

        /* renamed from: d */
        public RoundedImageView f76699d;

        /* renamed from: e */
        public TextView f76700e;

        /* renamed from: f */
        public TextView f76701f;

        /* renamed from: g */
        public TextView f76702g;

        /* renamed from: h */
        public TextView f76703h;

        /* renamed from: i */
        public ImageView f76704i;

        public C20892h(View itemView) {
            super(itemView);
            this.f76696a = itemView;
            this.f76698c = itemView.findViewById(C8207R.id.itemContainer);
            this.f76697b = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f76699d = (RoundedImageView) itemView.findViewById(C8207R.id.ga_icon);
            this.f76700e = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f76701f = (TextView) itemView.findViewById(C8207R.id.tv_tag);
            this.f76702g = (TextView) itemView.findViewById(C8207R.id.tv_content);
            this.f76703h = (TextView) itemView.findViewById(C8207R.id.tv_folder_enter);
            this.f76704i = (ImageView) itemView.findViewById(C8207R.id.iv_sort);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Resource> list = this.f76683c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C20892h(this.f76682b.inflate(C8207R.layout.item_res_edit_suject, parent, false));
    }

    /* renamed from: q */
    public final void m82501q(C20892h holder, final Resource item, FolderInfo folder) {
        holder.f76699d.setScaleType(ImageView.ScaleType.FIT_XY);
        holder.f76699d.setImageResource(C25727R.drawable.ic_folder_private);
        holder.f76700e.setText(folder.getFolderName());
        holder.f76700e.setVisibility(0);
        if (this.f76685e != ShowMode.MOVE.ordinal()) {
            if (item.getTopsign() == 1) {
                holder.f76701f.setText(C8207R.string.common_stick);
                holder.f76701f.setVisibility(0);
            }
            holder.f76704i.setVisibility(0);
            return;
        }
        InterfaceC20891g interfaceC20891g = this.f76686f;
        if (interfaceC20891g == null || !interfaceC20891g.mo82513b(folder)) {
            holder.f76699d.setVisibility(0);
        } else {
            holder.f76699d.setVisibility(8);
        }
        if (this.f76684d.mo82508a(item)) {
            holder.f76700e.setTextColor(-13421773);
        } else {
            holder.f76700e.setTextColor(-6710887);
        }
        InterfaceC20891g interfaceC20891g2 = this.f76686f;
        if (interfaceC20891g2 == null || !interfaceC20891g2.mo82512a(item)) {
            return;
        }
        holder.f76703h.setText(this.f76681a.getString(C8207R.string.common_enter));
        holder.f76703h.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
        holder.f76703h.setOnClickListener(new ViewOnClickListenerC20888d(item));
        holder.f76703h.setVisibility(0);
    }

    /* renamed from: r */
    public void m82502r(InterfaceC20889e onCheckedChangedListener) {
        this.f76684d = onCheckedChangedListener;
    }

    /* renamed from: s */
    public void m82503s(InterfaceC20890f onItemOperationListener) {
        this.f76687g = onItemOperationListener;
    }

    /* renamed from: t */
    public void m82504t(InterfaceC20891g onSubFolderListener) {
        this.f76686f = onSubFolderListener;
    }

    /* renamed from: u */
    public final void m82505u(C20892h holder, final Resource item) {
        if (this.f76685e != ShowMode.EDIT.ordinal()) {
            holder.f76697b.setVisibility(8);
            return;
        }
        holder.f76697b.setVisibility(0);
        holder.f76697b.setOnCheckedChangeListener(null);
        holder.f76697b.setChecked(this.f76684d.mo82510c(item));
        holder.f76697b.setOnCheckedChangeListener(new C20887c(item));
    }

    /* renamed from: v */
    public void m82506v(int showMode) {
        this.f76685e = showMode;
    }

    /* renamed from: w */
    public final void m82507w(C20892h holder, Resource item, AppInfo appInfo) {
        holder.f76699d.setScaleType(ImageView.ScaleType.CENTER_CROP);
        C26119y.m106942q(this.f76681a, ImageUrlBuilder.m98169l(appInfo.getLogoUrl()).m98180k(120).m98171b(), holder.f76699d, C25727R.drawable.ic_resource_default);
        holder.f76700e.setText(appInfo.getName());
        holder.f76700e.setVisibility(0);
        String author = appInfo.getAuthor();
        if (!C26117w.m106867s(author)) {
            holder.f76702g.setText(author);
            holder.f76702g.setVisibility(0);
        }
        if (item.getTopsign() == 1) {
            holder.f76701f.setText(C8207R.string.common_stick);
            holder.f76701f.setVisibility(0);
        }
        if (this.f76685e == ShowMode.EDIT.ordinal()) {
            holder.f76704i.setVisibility(0);
        }
    }

    public ResSubjectEditorAdapter(Context context, List<Resource> subjectList) {
        this.f76681a = context;
        this.f76682b = LayoutInflater.from(context);
        this.f76683c = subjectList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, final int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C20892h c20892h = (C20892h) holder;
        Resource resource = this.f76683c.get(position);
        c20892h.f76700e.setVisibility(8);
        c20892h.f76702g.setVisibility(8);
        c20892h.f76701f.setVisibility(8);
        c20892h.f76703h.setVisibility(8);
        c20892h.f76704i.setVisibility(8);
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        m82505u(c20892h, resource);
        if (objM82675A instanceof FolderInfo) {
            m82501q(c20892h, resource, (FolderInfo) objM82675A);
        } else if (objM82675A instanceof AppInfo) {
            m82507w(c20892h, resource, (AppInfo) objM82675A);
        }
        if (this.f76685e == ShowMode.EDIT.ordinal()) {
            c20892h.f76704i.setOnTouchListener(new ViewOnTouchListenerC20885a(c20892h));
            c20892h.f76696a.setOnLongClickListener(new ViewOnLongClickListenerC20886b(c20892h));
        }
    }
}
