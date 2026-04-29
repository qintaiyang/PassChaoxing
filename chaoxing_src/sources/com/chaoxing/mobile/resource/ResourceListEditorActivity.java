package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.C21248r;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.ResourceBatchEditorAdapter;
import com.chaoxing.mobile.resource.bean.SortResult;
import com.chaoxing.mobile.resource.viewmodel.ResourceEditorViewModel;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import n30.InterfaceC37865b;
import n30.InterfaceC37867d;
import org.json.JSONArray;
import org.json.JSONObject;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceListEditorActivity extends BaseActivity {

    /* renamed from: v */
    public static final String f77049v = "folderKey";

    /* renamed from: a */
    public ResourceEditorViewModel f77050a;

    /* renamed from: b */
    public String f77051b;

    /* renamed from: c */
    public CToolbar f77052c;

    /* renamed from: d */
    public SwipeRecyclerView f77053d;

    /* renamed from: e */
    public TextView f77054e;

    /* renamed from: f */
    public TextView f77055f;

    /* renamed from: g */
    public View f77056g;

    /* renamed from: i */
    public ResourceBatchEditorAdapter f77058i;

    /* renamed from: k */
    public boolean f77060k;

    /* renamed from: h */
    public List<Resource> f77057h = new ArrayList();

    /* renamed from: j */
    public List<Resource> f77059j = new ArrayList();

    /* renamed from: l */
    public CToolbar.InterfaceC8173c f77061l = new C20997e();

    /* renamed from: m */
    public Comparator<Resource> f77062m = new C20998f();

    /* renamed from: n */
    public C21586v.z f77063n = new C20999g();

    /* renamed from: o */
    public View.OnClickListener f77064o = new ViewOnClickListenerC21000h();

    /* renamed from: p */
    public InterfaceC37621c f77065p = new C21001i();

    /* renamed from: q */
    public InterfaceC37865b f77066q = new C21002j();

    /* renamed from: r */
    public int f77067r = -1;

    /* renamed from: s */
    public int f77068s = -1;

    /* renamed from: t */
    public InterfaceC37867d f77069t = new C21003k();

    /* renamed from: u */
    public ResourceBatchEditorAdapter.InterfaceC20947i f77070u = new C21004l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$a */
    public class DialogInterfaceOnClickListenerC20993a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20993a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ResourceListEditorActivity.this.m82851C5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$b */
    public class C20994b implements C21593y.m {
        public C20994b() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        /* renamed from: a */
        public void mo44122a(Result result) {
            if (ResourceListEditorActivity.this.isFinishing()) {
                return;
            }
            ResourceListEditorActivity.this.f77056g.setVisibility(8);
            ResourceListEditorActivity.this.f77052c.getLeftAction2().setEnabled(true);
            ResourceListEditorActivity.this.f77052c.getRightAction().setEnabled(true);
            if (result.getStatus() != 1) {
                C6518a.m23606k(ResourceListEditorActivity.this, result.getMessage()).m23623s();
                return;
            }
            if (ResourceListEditorActivity.this.f77067r >= 0 && ResourceListEditorActivity.this.f77068s >= 0) {
                for (Resource resource : ResourceListEditorActivity.this.f77059j) {
                    Iterator it = ResourceListEditorActivity.this.f77057h.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Resource resource2 = (Resource) it.next();
                            if (C26117w.m106852d(resource.getCataid(), resource2.getCataid()) && C26117w.m106852d(resource.getKey(), resource2.getKey())) {
                                int iIndexOf = ResourceListEditorActivity.this.f77057h.indexOf(resource2);
                                if (iIndexOf != -1) {
                                    if (iIndexOf <= ResourceListEditorActivity.this.f77067r) {
                                        ResourceListEditorActivity.m82863b5(ResourceListEditorActivity.this);
                                        ResourceListEditorActivity.m82866f5(ResourceListEditorActivity.this);
                                    } else if (iIndexOf <= ResourceListEditorActivity.this.f77068s) {
                                        ResourceListEditorActivity.m82866f5(ResourceListEditorActivity.this);
                                    }
                                    if (ResourceListEditorActivity.this.f77067r < 0) {
                                        ResourceListEditorActivity.this.f77067r = 0;
                                    }
                                    if (ResourceListEditorActivity.this.f77068s < 0) {
                                        ResourceListEditorActivity.this.f77068s = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ResourceListEditorActivity.this.f77059j.clear();
            ResourceListEditorActivity.this.f77058i.notifyDataSetChanged();
            ResourceListEditorActivity.this.m82857L5();
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        public void onStart() {
            ResourceListEditorActivity.this.f77056g.setVisibility(0);
            ResourceListEditorActivity.this.f77052c.getLeftAction2().setEnabled(false);
            ResourceListEditorActivity.this.f77052c.getRightAction().setEnabled(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$c */
    public class C20995c implements C21248r.a {
        public C20995c() {
        }

        @Override // com.chaoxing.mobile.resource.C21248r.a
        /* renamed from: a */
        public void mo51407a(Resource folder) {
            ResourceListEditorActivity.this.m82853G5(folder);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$d */
    public class C20996d implements C21586v.b0 {
        public C20996d() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.b0
        /* renamed from: a */
        public void mo82849a(Result result) {
            int iIndexOf;
            if (ResourceListEditorActivity.this.isFinishing()) {
                return;
            }
            ResourceListEditorActivity.this.f77052c.getLeftAction2().setEnabled(true);
            ResourceListEditorActivity.this.f77052c.getRightAction().setEnabled(true);
            ResourceListEditorActivity.this.f77056g.setVisibility(8);
            if (result.getStatus() == 1) {
                for (int i11 = 0; i11 < ResourceListEditorActivity.this.f77059j.size(); i11++) {
                    Resource resource = (Resource) ResourceListEditorActivity.this.f77059j.get(i11);
                    if (ResourceListEditorActivity.this.f77067r >= 0 && ResourceListEditorActivity.this.f77068s >= 0 && (iIndexOf = ResourceListEditorActivity.this.f77057h.indexOf(resource)) != -1) {
                        if (iIndexOf <= ResourceListEditorActivity.this.f77067r) {
                            ResourceListEditorActivity.m82863b5(ResourceListEditorActivity.this);
                            ResourceListEditorActivity.m82866f5(ResourceListEditorActivity.this);
                        } else if (iIndexOf <= ResourceListEditorActivity.this.f77068s) {
                            ResourceListEditorActivity.m82866f5(ResourceListEditorActivity.this);
                        }
                        if (ResourceListEditorActivity.this.f77067r < 0) {
                            ResourceListEditorActivity.this.f77067r = 0;
                        }
                        if (ResourceListEditorActivity.this.f77068s < 0) {
                            ResourceListEditorActivity.this.f77068s = 0;
                        }
                    }
                }
                ResourceListEditorActivity.this.f77059j.clear();
                ResourceListEditorActivity.this.f77058i.notifyDataSetChanged();
                ResourceListEditorActivity.this.m82857L5();
            }
            C6518a.m23606k(ResourceListEditorActivity.this, result.getMessage()).m23623s();
        }

        @Override // com.chaoxing.mobile.resource.C21586v.b0
        public void onStart() {
            ResourceListEditorActivity.this.f77052c.getLeftAction2().setEnabled(false);
            ResourceListEditorActivity.this.f77052c.getRightAction().setEnabled(false);
            ResourceListEditorActivity.this.f77056g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$e */
    public class C20997e implements CToolbar.InterfaceC8173c {
        public C20997e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == ResourceListEditorActivity.this.f77052c.getLeftAction()) {
                ResourceListEditorActivity.this.onBackPressed();
                return;
            }
            if (view != ResourceListEditorActivity.this.f77052c.getLeftAction2()) {
                if (view == ResourceListEditorActivity.this.f77052c.getRightAction()) {
                    ResourceListEditorActivity.this.m82856K5();
                }
            } else {
                if (ResourceListEditorActivity.this.m82852F5()) {
                    ResourceListEditorActivity.this.f77059j.clear();
                } else {
                    ResourceListEditorActivity.this.f77059j.clear();
                    ResourceListEditorActivity.this.f77059j.addAll(ResourceListEditorActivity.this.f77057h);
                }
                ResourceListEditorActivity.this.f77058i.notifyDataSetChanged();
                ResourceListEditorActivity.this.m82857L5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$f */
    public class C20998f implements Comparator<Resource> {
        public C20998f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Resource resource, Resource resource2) {
            return Integer.compare(resource2.getTopsign(), resource.getTopsign());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$g */
    public class C20999g implements C21586v.z {
        public C20999g() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.z
        /* renamed from: b */
        public void mo82324b() {
            if (ResourceListEditorActivity.this.isFinishing()) {
                return;
            }
            ResourceListEditorActivity.this.m82884J5();
        }

        @Override // com.chaoxing.mobile.resource.C21586v.z
        /* renamed from: a */
        public void mo82323a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$h */
    public class ViewOnClickListenerC21000h implements View.OnClickListener {
        public ViewOnClickListenerC21000h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = v11.getId();
            if (id2 == C8207R.id.tv_delete) {
                ResourceListEditorActivity.this.m82854H5();
            } else if (id2 == C8207R.id.tv_move) {
                ResourceListEditorActivity.this.m82855I5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$i */
    public class C21001i implements InterfaceC37621c {
        public C21001i() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            CheckBox checkBox;
            if (!CommonUtils.isFastClick() && (checkBox = (CheckBox) itemView.findViewById(C8207R.id.cb_select)) != null) {
                checkBox.setChecked(!checkBox.isChecked());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$j */
    public class C21002j implements InterfaceC37865b {
        public C21002j() {
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: a */
        public boolean mo27100a(RecyclerView.ViewHolder srcHolder, RecyclerView.ViewHolder targetHolder) {
            int adapterPosition = srcHolder.getAdapterPosition();
            int adapterPosition2 = targetHolder.getAdapterPosition();
            Collections.swap(ResourceListEditorActivity.this.f77057h, adapterPosition, adapterPosition2);
            ResourceListEditorActivity.this.f77058i.notifyItemMoved(adapterPosition, adapterPosition2);
            return true;
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: b */
        public void mo27101b(RecyclerView.ViewHolder srcHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$k */
    public class C21003k implements InterfaceC37867d {

        /* renamed from: d */
        public int f77081d;

        @Override // n30.InterfaceC37867d
        /* renamed from: a */
        public void mo27102a(RecyclerView.ViewHolder viewHolder, int actionState) {
            int adapterPosition;
            int i11;
            if (actionState == 2) {
                this.f77081d = viewHolder.getAdapterPosition();
                return;
            }
            if (actionState != 0 || (adapterPosition = viewHolder.getAdapterPosition()) == (i11 = this.f77081d) || i11 < 0 || adapterPosition < 0) {
                return;
            }
            ResourceListEditorActivity.this.f77060k = true;
            if (adapterPosition <= this.f77081d ? ((Resource) ResourceListEditorActivity.this.f77057h.get(adapterPosition + 1)).getTopsign() != ((Resource) ResourceListEditorActivity.this.f77057h.get(adapterPosition)).getTopsign() : ((Resource) ResourceListEditorActivity.this.f77057h.get(adapterPosition - 1)).getTopsign() != ((Resource) ResourceListEditorActivity.this.f77057h.get(adapterPosition)).getTopsign()) {
                ResourceListEditorActivity.this.f77060k = false;
                Resource resource = (Resource) ResourceListEditorActivity.this.f77057h.remove(adapterPosition);
                for (int i12 = 0; i12 < ResourceListEditorActivity.this.f77057h.size(); i12++) {
                    if (resource.getTopsign() == 1) {
                        if (((Resource) ResourceListEditorActivity.this.f77057h.get(i12)).getTopsign() != resource.getTopsign()) {
                            ResourceListEditorActivity.this.f77057h.add(i12, resource);
                            adapterPosition = i12;
                            break;
                        }
                    } else {
                        if (((Resource) ResourceListEditorActivity.this.f77057h.get(i12)).getTopsign() == resource.getTopsign()) {
                            ResourceListEditorActivity.this.f77057h.add(i12, resource);
                            adapterPosition = i12;
                            break;
                        }
                    }
                }
                ResourceListEditorActivity.this.f77058i.notifyDataSetChanged();
            }
            if (ResourceListEditorActivity.this.f77067r == -1 || ResourceListEditorActivity.this.f77068s == -1) {
                ResourceListEditorActivity.this.f77067r = this.f77081d;
                ResourceListEditorActivity.this.f77068s = adapterPosition;
            }
            ResourceListEditorActivity resourceListEditorActivity = ResourceListEditorActivity.this;
            resourceListEditorActivity.f77067r = Math.min(resourceListEditorActivity.f77067r, this.f77081d);
            ResourceListEditorActivity resourceListEditorActivity2 = ResourceListEditorActivity.this;
            resourceListEditorActivity2.f77067r = Math.min(resourceListEditorActivity2.f77067r, adapterPosition);
            ResourceListEditorActivity resourceListEditorActivity3 = ResourceListEditorActivity.this;
            resourceListEditorActivity3.f77068s = Math.max(resourceListEditorActivity3.f77068s, this.f77081d);
            ResourceListEditorActivity resourceListEditorActivity4 = ResourceListEditorActivity.this;
            resourceListEditorActivity4.f77068s = Math.max(resourceListEditorActivity4.f77068s, adapterPosition);
            ResourceListEditorActivity.this.m82857L5();
        }

        public C21003k() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$l */
    public class C21004l implements ResourceBatchEditorAdapter.InterfaceC20947i {
        public C21004l() {
        }

        @Override // com.chaoxing.mobile.resource.ResourceBatchEditorAdapter.InterfaceC20947i
        /* renamed from: a */
        public boolean mo82672a(Resource resource) {
            return ResourceListEditorActivity.this.m82882A5(resource);
        }

        @Override // com.chaoxing.mobile.resource.ResourceBatchEditorAdapter.InterfaceC20947i
        /* renamed from: b */
        public void mo82673b(RecyclerView.ViewHolder viewHolder) {
            ResourceListEditorActivity.this.f77053d.m131427y(viewHolder);
        }

        @Override // com.chaoxing.mobile.resource.ResourceBatchEditorAdapter.InterfaceC20947i
        /* renamed from: c */
        public void mo82674c(Resource resource, boolean isChecked) {
            if (!isChecked) {
                Iterator it = ResourceListEditorActivity.this.f77059j.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Resource resource2 = (Resource) it.next();
                    if (C26117w.m106852d(resource2.getCataid(), resource.getCataid()) && C26117w.m106852d(resource2.getKey(), resource.getKey())) {
                        it.remove();
                        break;
                    }
                }
            } else if (!ResourceListEditorActivity.this.m82882A5(resource)) {
                ResourceListEditorActivity.this.f77059j.add(resource);
            }
            ResourceListEditorActivity.this.f77058i.notifyDataSetChanged();
            ResourceListEditorActivity.this.m82857L5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceListEditorActivity$m */
    public class C21005m implements Observer<C32518b<Data1<SortResult>>> {
        public C21005m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data1<SortResult>> data1ApiResponse) {
            if (data1ApiResponse.m132375f()) {
                ResourceListEditorActivity.this.f77052c.getRightAction().setEnabled(false);
                ResourceListEditorActivity.this.f77056g.setVisibility(0);
                return;
            }
            ResourceListEditorActivity.this.f77052c.getRightAction().setEnabled(true);
            ResourceListEditorActivity.this.f77056g.setVisibility(8);
            if (data1ApiResponse.m132376g()) {
                ResourceListEditorActivity.this.m82883E5(data1ApiResponse.f125855c);
            } else if (data1ApiResponse.m132373d()) {
                C6518a.m23606k(ResourceListEditorActivity.this, C41628a.m168537a(data1ApiResponse.f125856d)).m23623s();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public void m82851C5() {
        C21593y.m85392r(this, this.f77059j, new C20994b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F5 */
    public boolean m82852F5() {
        return !this.f77057h.isEmpty() && this.f77059j.size() == this.f77057h.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H5 */
    public void m82854H5() {
        if (this.f77059j.isEmpty()) {
            C6518a.m23606k(this, "没有选中任何文件").m23623s();
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.something_xuexitong_isdelete));
        customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), null);
        customerDialog.m24869N(getString(C8207R.string.something_xuexitong_ok), new DialogInterfaceOnClickListenerC20993a());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I5 */
    public void m82855I5() {
        if (this.f77059j.isEmpty()) {
            C6518a.m23606k(this, "没有选中任何文件").m23623s();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Resource resource : this.f77059j) {
            Resource resource2 = new Resource();
            resource2.setCataid(resource.getCataid());
            resource2.setKey(resource.getKey());
            arrayList.add(resource2);
        }
        C21248r.m83931b(this, this.f77051b, arrayList, new C20995c());
    }

    /* renamed from: b5 */
    public static /* synthetic */ int m82863b5(ResourceListEditorActivity resourceListEditorActivity) {
        int i11 = resourceListEditorActivity.f77067r;
        resourceListEditorActivity.f77067r = i11 - 1;
        return i11;
    }

    /* renamed from: f5 */
    public static /* synthetic */ int m82866f5(ResourceListEditorActivity resourceListEditorActivity) {
        int i11 = resourceListEditorActivity.f77068s;
        resourceListEditorActivity.f77068s = i11 - 1;
        return i11;
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f77052c = cToolbar;
        cToolbar.setOnActionClickListener(this.f77061l);
        this.f77052c.setTitle(C8207R.string.bookCollections_longclick);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_resource);
        this.f77053d = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f77053d.setOnItemClickListener(this.f77065p);
        this.f77053d.setOnItemMoveListener(this.f77066q);
        this.f77053d.setOnItemStateChangedListener(this.f77069t);
        ResourceBatchEditorAdapter resourceBatchEditorAdapter = new ResourceBatchEditorAdapter(this, this.f77057h);
        this.f77058i = resourceBatchEditorAdapter;
        resourceBatchEditorAdapter.m82652B(this.f77070u);
        this.f77053d.setAdapter(this.f77058i);
        TextView textView = (TextView) findViewById(C8207R.id.tv_delete);
        this.f77054e = textView;
        textView.setOnClickListener(this.f77064o);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_move);
        this.f77055f = textView2;
        textView2.setOnClickListener(this.f77064o);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f77056g = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* renamed from: z5 */
    public static void m82881z5(Activity activity, String folderKey) {
        Intent intent = new Intent(activity, (Class<?>) ResourceListEditorActivity.class);
        intent.putExtra("folderKey", folderKey);
        activity.startActivity(intent);
    }

    /* renamed from: A5 */
    public final boolean m82882A5(Resource resource) {
        for (Resource resource2 : this.f77059j) {
            if (C26117w.m106852d(resource2.getCataid(), resource.getCataid()) && C26117w.m106852d(resource2.getKey(), resource.getKey())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: E5 */
    public final void m82883E5(Data1<SortResult> data) {
        if (data != null) {
            if (data.getResult() != 1) {
                C6518a.m23606k(this, data.getErrorMsg()).m23623s();
            } else {
                C21586v.m85231G(this).m85259N(this);
                finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G5 */
    public void m82853G5(Resource folder) {
        C21586v.m85231G(this).m85264S(this, this.f77059j, folder, new C20996d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* renamed from: K5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m82856K5() {
        Resource resource;
        Resource resourceM85251D = C21586v.m85231G(this).m85251D("100000017", this.f77051b);
        if (resourceM85251D != null && this.f77067r >= 0 && this.f77068s >= 0 && this.f77057h.size() >= 2) {
            ArrayList<Resource> arrayList = new ArrayList();
            ArrayList<Resource> arrayList2 = new ArrayList();
            ArrayList<Resource> arrayList3 = new ArrayList();
            arrayList3.addAll(this.f77057h.subList(this.f77067r, this.f77068s + 1));
            for (Resource resource2 : arrayList3) {
                if (resource2.getTopsign() == 1) {
                    arrayList.add(resource2);
                } else {
                    arrayList2.add(resource2);
                }
            }
            Resource resource3 = null;
            if (arrayList.size() > 1) {
                int i11 = this.f77067r;
                if (i11 - 1 >= 0) {
                    resource = this.f77057h.get(i11 - 1);
                } else {
                    resource = null;
                }
            }
            if (arrayList2.size() > 1 && this.f77068s + 1 < this.f77057h.size()) {
                resource3 = this.f77057h.get(this.f77068s + 1);
            }
            try {
                HashMap map = new HashMap();
                map.put("cfid", ((FolderInfo) resourceM85251D.getContents()).getCfid() + "");
                if (arrayList.size() > 1) {
                    if (resource != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("cataid", resource.getCataid());
                        jSONObject.put("key", resource.getKey());
                        map.put("upper", jSONObject.toString());
                    }
                    JSONArray jSONArray = new JSONArray();
                    for (Resource resource4 : arrayList) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("cataid", resource4.getCataid());
                        jSONObject2.put("key", resource4.getKey());
                        jSONArray.put(jSONObject2);
                    }
                    map.put("channelList", jSONArray.toString());
                }
                if (arrayList2.size() > 1) {
                    if (resource3 != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("cataid", resource3.getCataid());
                        jSONObject3.put("key", resource3.getKey());
                        map.put("lower2", jSONObject3.toString());
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    for (Resource resource5 : arrayList2) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("cataid", resource5.getCataid());
                        jSONObject4.put("key", resource5.getKey());
                        jSONArray2.put(jSONObject4);
                    }
                    map.put("channelList2", jSONArray2.toString());
                }
                this.f77050a.m85325h(map).observe(this, new C21005m());
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L5 */
    public void m82857L5() {
        if (m82852F5()) {
            this.f77052c.getLeftAction2().setActionText(getString(C25727R.string.public_cancel_select_all));
        } else {
            this.f77052c.getLeftAction2().setActionText(C25727R.string.public_select_all);
        }
        if (this.f77057h.isEmpty()) {
            this.f77052c.getLeftAction2().setTextColor(-6710887);
            this.f77052c.getLeftAction2().setEnabled(false);
        } else {
            this.f77052c.getLeftAction2().setTextColor(-16737793);
            this.f77052c.getLeftAction2().setEnabled(true);
        }
        if (this.f77060k) {
            this.f77052c.getRightAction().setActionText(getString(C8207R.string.finish));
            this.f77052c.getRightAction().setTextColor(-16737793);
        } else {
            this.f77052c.getRightAction().setVisibility(8);
        }
        if (this.f77059j.isEmpty()) {
            this.f77054e.setTextColor(-6710887);
            this.f77054e.setBackgroundColor(-657672);
            this.f77055f.setTextColor(-6710887);
            this.f77055f.setBackgroundColor(-657672);
            return;
        }
        this.f77054e.setTextColor(-1);
        this.f77054e.setBackgroundColor(getResources().getColor(C8207R.color.common_delete));
        this.f77055f.setTextColor(-1);
        this.f77055f.setBackgroundColor(getResources().getColor(C8207R.color.common_move));
    }

    /* renamed from: J5 */
    public final void m82884J5() {
        Resource resourceM85251D = C21586v.m85231G(this).m85251D("100000017", this.f77051b);
        this.f77057h.clear();
        if (resourceM85251D != null && resourceM85251D.getSubResource() != null) {
            this.f77057h.addAll(resourceM85251D.getSubResource());
        }
        Collections.sort(this.f77057h, this.f77062m);
        this.f77058i.notifyDataSetChanged();
        m82857L5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_resource_batch_editor);
        this.f77050a = (ResourceEditorViewModel) new ViewModelProvider(this).get(ResourceEditorViewModel.class);
        this.f77051b = getIntent().getStringExtra("folderKey");
        C21586v.m85231G(this).m85288q(this.f77063n);
        initView();
        m82884J5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C21586v.m85231G(this).m85273b0(this.f77063n);
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
