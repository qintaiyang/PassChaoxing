package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15950y1 extends BaseAdapter {

    /* renamed from: a */
    public Context f56777a;

    /* renamed from: b */
    public List<Resource> f56778b;

    /* renamed from: c */
    public LayoutInflater f56779c;

    /* renamed from: d */
    public c f56780d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.y1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f56781a;

        public a(final Resource val$resource) {
            this.f56781a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15950y1.this.f56780d.mo52142q(this.f56781a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.y1$b */
    public static class b {

        /* renamed from: a */
        public ImageView f56783a;

        /* renamed from: b */
        public TextView f56784b;

        /* renamed from: c */
        public ImageView f56785c;

        /* renamed from: d */
        public TextView f56786d;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.y1$c */
    public interface c {
        /* renamed from: q */
        void mo52142q(Resource resource);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public final View m61587b(int position, View convertView) {
        b bVar;
        if (convertView == null) {
            convertView = this.f56779c.inflate(C8207R.layout.item_group_resource_folder_forselect_groupres, (ViewGroup) null);
            bVar = new b();
            bVar.f56783a = (ImageView) convertView.findViewById(C8207R.id.ivIcon);
            bVar.f56784b = (TextView) convertView.findViewById(C8207R.id.tvName);
            bVar.f56785c = (ImageView) convertView.findViewById(C8207R.id.ivRightTag);
            bVar.f56786d = (TextView) convertView.findViewById(C8207R.id.tvEnter);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        m61589d(bVar, getItem(position));
        return convertView;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource getItem(int position) {
        return this.f56778b.get(position);
    }

    /* renamed from: e */
    public void m61590e(c onItemOptionListener) {
        this.f56780d = onItemOptionListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f56778b.size();
    }

    public C15950y1(Context context, List<Resource> resourceList) {
        this.f56777a = context;
        this.f56778b = resourceList;
        this.f56779c = LayoutInflater.from(context);
    }

    /* renamed from: d */
    public final void m61589d(b holder, final Resource resource) {
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resource);
        holder.f56784b.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
        holder.f56784b.setText(folderInfoM82692k.getFolderName());
        holder.f56783a.setVisibility(0);
        holder.f56784b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        holder.f56786d.setOnClickListener(new a(resource));
        if (resource.getSubResource() != null && !resource.getSubResource().isEmpty()) {
            holder.f56786d.setVisibility(0);
            holder.f56785c.setVisibility(8);
        } else {
            holder.f56786d.setVisibility(8);
            holder.f56785c.setVisibility(0);
        }
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        return m61587b(position, convertView);
    }
}
