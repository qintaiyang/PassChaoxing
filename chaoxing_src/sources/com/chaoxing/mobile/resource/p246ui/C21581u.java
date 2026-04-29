package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.AbstractC26085a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.ui.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21581u extends AbstractC26085a<Resource> {

    /* renamed from: d */
    public int f79408d;

    /* renamed from: e */
    public List<GroupFolder> f79409e;

    /* renamed from: f */
    public c f79410f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.u$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Object f79411a;

        public a(final Object val$item) {
            this.f79411a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C21581u.this.f79410f.mo85119b((Resource) this.f79411a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.u$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f79413a;

        /* renamed from: b */
        public final /* synthetic */ Object f79414b;

        public b(final int val$position, final Object val$item) {
            this.f79413a = val$position;
            this.f79414b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21581u.this.f79410f != null) {
                C21581u.this.f79410f.mo85122e(this.f79413a, this.f79414b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.u$c */
    public interface c {
        /* renamed from: a */
        boolean mo85118a(Resource item);

        /* renamed from: b */
        void mo85119b(Resource item);

        /* renamed from: c */
        boolean mo85120c(Resource item);

        /* renamed from: d */
        long mo85121d();

        /* renamed from: e */
        void mo85122e(int position, Object o11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.u$d */
    public class d {

        /* renamed from: a */
        public View f79416a;

        /* renamed from: b */
        public ImageView f79417b;

        /* renamed from: c */
        public TextView f79418c;

        /* renamed from: d */
        public Button f79419d;

        /* renamed from: e */
        public TextView f79420e;

        public d() {
        }
    }

    public C21581u(Context context, List<Resource> dataList) {
        this(context, dataList, null);
    }

    public C21581u(Context context, List<Resource> dataList, List<GroupFolder> groupFolders) {
        super(context, dataList);
        if (groupFolders == null) {
            this.f79409e = new ArrayList();
        } else {
            this.f79409e = groupFolders;
        }
    }

    /* renamed from: b */
    public int m85154b() {
        return this.f79408d;
    }

    /* renamed from: c */
    public void m85155c(c callbackListener) {
        this.f79410f = callbackListener;
    }

    /* renamed from: d */
    public final void m85156d(d vHolder, long id2, String name) {
        vHolder.f79418c.setText(name);
        c cVar = this.f79410f;
        if ((cVar == null || id2 != cVar.mo85121d()) && id2 != 0) {
            vHolder.f79418c.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.ic_folder_private, 0, 0, 0);
        } else {
            vHolder.f79418c.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: f */
    public void m85158f(int selectedItem) {
        this.f79408d = selectedItem;
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public int getCount() {
        return this.f100182b.size() + this.f79409e.size();
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public Object getItem(int position) {
        return position < this.f100182b.size() ? this.f100182b.get(position) : this.f79409e.get(position);
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        d dVar;
        if (convertView == null) {
            convertView = this.f100183c.inflate(C8207R.layout.move_folder_item_layout, (ViewGroup) null);
            dVar = new d();
            dVar.f79416a = convertView.findViewById(C8207R.id.icon);
            dVar.f79417b = (ImageView) convertView.findViewById(C8207R.id.iv_icon);
            dVar.f79418c = (TextView) convertView.findViewById(C8207R.id.tvName);
            dVar.f79419d = (Button) convertView.findViewById(C8207R.id.btnNext);
            dVar.f79420e = (TextView) convertView.findViewById(C8207R.id.tv_top);
            convertView.setTag(dVar);
        } else {
            dVar = (d) convertView.getTag();
        }
        Object item = getItem(position);
        dVar.f79419d.setVisibility(8);
        if (item instanceof Resource) {
            Resource resource = (Resource) item;
            m85157e(dVar, resource);
            c cVar = this.f79410f;
            if (cVar != null && cVar.mo85118a(resource)) {
                dVar.f79419d.setVisibility(0);
                dVar.f79419d.setOnClickListener(new a(item));
            }
            if (resource.getTopsign() == 1) {
                dVar.f79420e.setVisibility(0);
            } else {
                dVar.f79420e.setVisibility(8);
            }
        } else if (item instanceof GroupFolder) {
            GroupFolder groupFolder = (GroupFolder) item;
            m85156d(dVar, groupFolder.getId(), groupFolder.getName());
        }
        convertView.setOnClickListener(new b(position, item));
        return convertView;
    }

    /* renamed from: e */
    public final void m85157e(d vHolder, Resource item) {
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(item);
        vHolder.f79418c.setText(folderInfoM82692k.getFolderName());
        long cfid = folderInfoM82692k.getCfid();
        c cVar = this.f79410f;
        if ((cVar != null && cfid == cVar.mo85121d()) || cfid == 0) {
            vHolder.f79416a.setVisibility(8);
        } else {
            int i11 = C25727R.drawable.ic_folder_private;
            if (folderInfoM82692k.getShareType() == 0) {
                i11 = C25727R.drawable.ic_cloud_share_folder;
            } else if (folderInfoM82692k.getShareType() == 2) {
                i11 = C25727R.drawable.ic_folder_private;
            } else if (folderInfoM82692k.getShareType() == 3) {
                i11 = C25727R.drawable.ic_cloud_share_folder;
            }
            vHolder.f79417b.setImageResource(i11);
            vHolder.f79416a.setVisibility(0);
        }
        c cVar2 = this.f79410f;
        if (cVar2 != null) {
            if (cVar2.mo85120c(item)) {
                vHolder.f79418c.setTextColor(Color.parseColor("#999999"));
            } else {
                vHolder.f79418c.setTextColor(Color.parseColor("#333333"));
            }
        }
    }
}
