package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7325i extends BaseAdapter {

    /* renamed from: a */
    public Context f23310a;

    /* renamed from: b */
    public List<Resource> f23311b;

    /* renamed from: c */
    public LayoutInflater f23312c;

    /* renamed from: d */
    public b f23313d;

    /* renamed from: e */
    public long f23314e;

    /* renamed from: f */
    public long f23315f;

    /* renamed from: g */
    public boolean f23316g;

    /* renamed from: h */
    public List<Resource> f23317h;

    /* renamed from: i */
    public int f23318i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.i$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ FolderInfo f23319a;

        public a(final FolderInfo val$folder) {
            this.f23319a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C7325i.this.f23313d != null) {
                C7325i.this.f23313d.mo26317b(this.f23319a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.i$b */
    public interface b {
        /* renamed from: a */
        boolean mo26316a(FolderInfo folder);

        /* renamed from: b */
        boolean mo26317b(FolderInfo folder);

        /* renamed from: c */
        void mo26318c(FolderInfo folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.i$c */
    public static class c {

        /* renamed from: a */
        public TextView f23321a;

        /* renamed from: b */
        public ImageView f23322b;

        /* renamed from: c */
        public Button f23323c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public final boolean m27221b(long folderId) {
        if (!C22766f.m91330a(this.f23317h)) {
            for (int i11 = 0; i11 < this.f23317h.size(); i11++) {
                Resource resource = this.f23317h.get(i11);
                if (resource.getCataid().equalsIgnoreCase("100000017") && ResourceClassBridge.m82692k(resource).getCfid() == folderId) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public void m27223d(b callbackListener) {
        this.f23313d = callbackListener;
    }

    /* renamed from: e */
    public final void m27224e(c holder, final FolderInfo folder, Resource resource) {
        if (this.f23316g) {
            if (this.f23318i == 8744) {
                holder.f23321a.setTextColor(this.f23310a.getResources().getColor(C8207R.color.color_333333));
            } else if (this.f23315f == folder.getCfid() || this.f23314e == folder.getCfid() || m27221b(folder.getCfid())) {
                holder.f23321a.setTextColor(this.f23310a.getResources().getColor(C8207R.color.color_cccccc));
            } else {
                holder.f23321a.setTextColor(this.f23310a.getResources().getColor(C8207R.color.color_333333));
            }
            if (m27221b(this.f23314e) || folder.getCfid() == -1 || m27221b(folder.getCfid()) || C22766f.m91330a(resource.getSubResource())) {
                holder.f23323c.setVisibility(8);
            } else {
                holder.f23323c.setVisibility(0);
            }
        } else {
            if (this.f23318i == 8744) {
                holder.f23321a.setTextColor(this.f23310a.getResources().getColor(C8207R.color.color_333333));
            } else if (this.f23314e == folder.getCfid() || this.f23315f == folder.getCfid()) {
                holder.f23321a.setTextColor(this.f23310a.getResources().getColor(C8207R.color.color_cccccc));
            } else {
                holder.f23321a.setTextColor(this.f23310a.getResources().getColor(C8207R.color.color_333333));
            }
            if (C22766f.m91330a(resource.getSubResource()) || this.f23315f == folder.getCfid()) {
                holder.f23323c.setVisibility(8);
            } else {
                holder.f23323c.setVisibility(0);
            }
        }
        holder.f23323c.setOnClickListener(new a(folder));
        holder.f23321a.setText(folder.getFolderName());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (C22766f.m91330a(this.f23311b)) {
            return 0;
        }
        return this.f23311b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f23311b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        c cVar;
        if (convertView == null) {
            cVar = new c();
            viewInflate = this.f23312c.inflate(C8207R.layout.move_data_folder_item_layout, (ViewGroup) null);
            cVar.f23321a = (TextView) viewInflate.findViewById(C8207R.id.tvName);
            cVar.f23323c = (Button) viewInflate.findViewById(C8207R.id.btnNext);
            cVar.f23322b = (ImageView) viewInflate.findViewById(C8207R.id.iv_icon);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        m27224e(cVar, ResourceClassBridge.m82692k((Resource) getItem(position)), this.f23311b.get(position));
        return viewInflate;
    }

    public C7325i(Context context, List<Resource> folderList, long parentFolderId, long folderId, int mode) {
        this.f23310a = context;
        this.f23311b = folderList;
        this.f23312c = LayoutInflater.from(context);
        this.f23315f = folderId;
        this.f23314e = parentFolderId;
        this.f23318i = mode;
    }

    /* renamed from: c */
    public void m27222c(List<Resource> list) {
        this.f23316g = !C22766f.m91330a(list);
        this.f23317h = list;
    }
}
