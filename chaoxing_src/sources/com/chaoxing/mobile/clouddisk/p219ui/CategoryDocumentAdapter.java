package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p878q9.C39260c;
import p878q9.C39261d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CategoryDocumentAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f35249a;

    /* renamed from: b */
    public List<UriFile> f35250b;

    /* renamed from: c */
    public String f35251c;

    /* renamed from: d */
    public InterfaceC10419c f35252d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CategoryDocumentAdapter$a */
    public class C10417a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ UriFile f35253a;

        public C10417a(final UriFile val$documents) {
            this.f35253a = val$documents;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CategoryDocumentAdapter.this.f35252d.mo39811b(this.f35253a, isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CategoryDocumentAdapter$b */
    public class C10418b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f35255a;

        /* renamed from: b */
        public CircleImageView f35256b;

        /* renamed from: c */
        public TextView f35257c;

        /* renamed from: d */
        public CheckBox f35258d;

        public C10418b(View itemView) {
            super(itemView);
            this.f35255a = itemView;
            this.f35256b = (CircleImageView) itemView.findViewById(C8207R.id.iv_logo);
            this.f35257c = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f35258d = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CategoryDocumentAdapter$c */
    public interface InterfaceC10419c {
        /* renamed from: a */
        boolean mo39810a(UriFile file);

        /* renamed from: b */
        void mo39811b(UriFile file, boolean checked);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f35250b.size();
    }

    /* renamed from: o */
    public final void m39808o(final UriFile documents, C10418b holder) {
        holder.f35258d.setOnCheckedChangeListener(null);
        if (C26117w.m106852d(this.f35251c, CategoryDocumentsListActivity.f35260r)) {
            holder.f35257c.setText(documents.getName());
            C26119y.m106942q(this.f35249a, "", holder.f35256b, C8207R.drawable.ic_audio_file);
        } else if (C26117w.m106852d(this.f35251c, "video")) {
            holder.f35257c.setText(documents.getName());
            C26119y.m106942q(this.f35249a, "", holder.f35256b, C8207R.drawable.ic_video_file);
        } else if (C26117w.m106852d(this.f35251c, CategoryDocumentsListActivity.f35263u)) {
            holder.f35257c.setText(documents.getName());
            C26119y.m106942q(this.f35249a, "", holder.f35256b, C39261d.m159730g(C39260c.m159710c(documents.getName())));
        } else if (C26117w.m106852d(this.f35251c, "image")) {
            holder.f35257c.setText(documents.getName());
            Context context = this.f35249a;
            String string = documents.getUri().toString();
            CircleImageView circleImageView = holder.f35256b;
            int i11 = C25727R.drawable.ic_resource_default;
            C26119y.m106957z(context, string, circleImageView, i11, i11, 100, 100);
        }
        holder.f35258d.setVisibility(0);
        InterfaceC10419c interfaceC10419c = this.f35252d;
        if (interfaceC10419c != null) {
            boolean zMo39810a = interfaceC10419c.mo39810a(documents);
            holder.f35258d.setEnabled(true);
            holder.f35258d.setChecked(zMo39810a);
            holder.f35258d.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f35258d.setOnCheckedChangeListener(new C10417a(documents));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C10418b(LayoutInflater.from(this.f35249a).inflate(C8207R.layout.category_documents_item, parent, false));
    }

    /* renamed from: p */
    public void m39809p(InterfaceC10419c onCheckedListener) {
        this.f35252d = onCheckedListener;
    }

    public CategoryDocumentAdapter(Context context, List<UriFile> list, String documentType) {
        this.f35249a = context;
        this.f35250b = list;
        this.f35251c = documentType;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        UriFile uriFile = this.f35250b.get(position);
        if (holder instanceof C10418b) {
            m39808o(uriFile, (C10418b) holder);
        }
    }
}
