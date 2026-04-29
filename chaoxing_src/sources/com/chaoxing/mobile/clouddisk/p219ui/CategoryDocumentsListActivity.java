package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.provider.columns.AudioColumns;
import com.chaoxing.android.provider.columns.FileColumns;
import com.chaoxing.android.provider.columns.ImageColumns;
import com.chaoxing.android.provider.columns.MediaColumns;
import com.chaoxing.android.provider.columns.VideoColumns;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.p219ui.CategoryDocumentAdapter;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import p20.C38875b;
import p20.C38876c;
import p620ha.C33617e;
import p651ia.InterfaceC33940d;
import p878q9.C39260c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CategoryDocumentsListActivity extends BaseActivity {

    /* renamed from: r */
    public static final String f35260r = "music";

    /* renamed from: s */
    public static final String f35261s = "video";

    /* renamed from: t */
    public static final String f35262t = "image";

    /* renamed from: u */
    public static final String f35263u = "document";

    /* renamed from: v */
    public static final int f35264v = 34969;

    /* renamed from: w */
    public static final int f35265w = 34968;

    /* renamed from: x */
    public static final String[] f35266x = {"ppt", "pptx", "doc", "docx", "xlsx", "xls", "xlsm", "xltm", "pdf", "epub", "txt", "pdz"};

    /* renamed from: a */
    public CToolbar f35267a;

    /* renamed from: b */
    public SwipeRecyclerView f35268b;

    /* renamed from: c */
    public View f35269c;

    /* renamed from: g */
    public CategoryDocumentAdapter f35273g;

    /* renamed from: i */
    public int f35275i;

    /* renamed from: j */
    public String f35276j;

    /* renamed from: l */
    public String f35278l;

    /* renamed from: m */
    public String f35279m;

    /* renamed from: n */
    public MirrorConfig f35280n;

    /* renamed from: d */
    public List<UriFile> f35270d = new ArrayList();

    /* renamed from: e */
    public List<UriFile> f35271e = new ArrayList();

    /* renamed from: f */
    public List<UriFile> f35272f = new ArrayList();

    /* renamed from: h */
    public String f35274h = f35260r;

    /* renamed from: k */
    public int f35277k = CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal();

    /* renamed from: o */
    public InterfaceC37621c f35281o = new C10420a();

    /* renamed from: p */
    public CategoryDocumentAdapter.InterfaceC10419c f35282p = new C10421b();

    /* renamed from: q */
    public CToolbar.InterfaceC8173c f35283q = new C10423d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CategoryDocumentsListActivity$a */
    public class C10420a implements InterfaceC37621c {
        public C10420a() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            ((CheckBox) itemView.findViewById(C8207R.id.cb_selector)).setChecked(!r1.isChecked());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CategoryDocumentsListActivity$b */
    public class C10421b implements CategoryDocumentAdapter.InterfaceC10419c {
        public C10421b() {
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CategoryDocumentAdapter.InterfaceC10419c
        /* renamed from: a */
        public boolean mo39810a(UriFile file) {
            return CategoryDocumentsListActivity.this.f35271e.contains(file);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CategoryDocumentAdapter.InterfaceC10419c
        /* renamed from: b */
        public void mo39811b(UriFile file, boolean checked) {
            if (checked) {
                CategoryDocumentsListActivity.this.f35271e.add(file);
            } else {
                CategoryDocumentsListActivity.this.f35271e.remove(file);
            }
            CategoryDocumentsListActivity.this.m39824s5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CategoryDocumentsListActivity$c */
    public class C10422c implements Observer<List<UriFile>> {
        public C10422c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UriFile> uriFiles) {
            CategoryDocumentsListActivity.this.f35272f.addAll(uriFiles);
            Result result = new Result();
            result.setStatus(1);
            result.setData(CategoryDocumentsListActivity.this.f35272f);
            CategoryDocumentsListActivity.this.m39826l5(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CategoryDocumentsListActivity$d */
    public class C10423d implements CToolbar.InterfaceC8173c {
        public C10423d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CategoryDocumentsListActivity.this.f35267a.getLeftAction()) {
                CategoryDocumentsListActivity.this.onBackPressed();
            } else {
                if (actionView != CategoryDocumentsListActivity.this.f35267a.getRightAction() || CategoryDocumentsListActivity.this.f35271e.isEmpty()) {
                    return;
                }
                CategoryDocumentsListActivity.this.m39829t5();
            }
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f35267a = cToolbar;
        cToolbar.setOnActionClickListener(this.f35283q);
        this.f35269c = findViewById(C8207R.id.category_loading);
        if (C26117w.m106852d(this.f35274h, f35260r)) {
            this.f35267a.getTitleView().setText(getString(C8207R.string.document_type_music));
        } else if (C26117w.m106852d(this.f35274h, "image")) {
            this.f35267a.getTitleView().setText(getString(C8207R.string.document_type_image));
        } else if (C26117w.m106852d(this.f35274h, "video")) {
            this.f35267a.getTitleView().setText(getString(C8207R.string.document_type_video));
        } else if (C26117w.m106852d(this.f35274h, f35263u)) {
            this.f35267a.getTitleView().setText(getString(C8207R.string.cloud_category_document));
        }
        this.f35268b = (SwipeRecyclerView) findViewById(C8207R.id.rv_file);
        this.f35268b.setLayoutManager(new LinearLayoutManager(this));
        this.f35268b.setOnItemClickListener(this.f35281o);
        CategoryDocumentAdapter categoryDocumentAdapter = new CategoryDocumentAdapter(this, this.f35270d, this.f35274h);
        this.f35273g = categoryDocumentAdapter;
        categoryDocumentAdapter.m39809p(this.f35282p);
        this.f35268b.setAdapter(this.f35273g);
        m39824s5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m39824s5() {
        this.f35267a.getRightAction().setVisibility(0);
        if (this.f35271e.isEmpty()) {
            this.f35267a.getRightAction().setText(getString(C8207R.string.f26861ok));
            this.f35267a.getRightAction().setTextColor(getResources().getColor(C8207R.color.normal_gray));
            return;
        }
        this.f35267a.getRightAction().setText(getString(C8207R.string.f26861ok) + "(" + this.f35271e.size() + ")");
        this.f35267a.getRightAction().setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
    }

    /* renamed from: j5 */
    public final void m39825j5() {
        new C38876c(this).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.clouddisk.ui.f
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                CategoryDocumentsListActivity.m39813U4(this.f36294a, (C38875b) obj);
            }
        });
    }

    /* renamed from: n5 */
    public final void m39827n5() {
        this.f35269c.setVisibility(0);
        if (C26117w.m106852d(this.f35274h, f35263u)) {
            C33617e.m135926u(this, FileColumns.PROJECTION, null, new InterfaceC33940d() { // from class: com.chaoxing.mobile.clouddisk.ui.a
                @Override // p651ia.InterfaceC33940d
                /* renamed from: a */
                public final boolean mo41023a(MediaColumns mediaColumns) {
                    return CategoryDocumentsListActivity.m39815X4(mediaColumns);
                }
            }).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f36286a.m39828q5((ArrayList) obj);
                }
            });
            return;
        }
        if (C26117w.m106852d(this.f35274h, f35260r)) {
            C33617e.m135925t(this, AudioColumns.SIMPLE_PROJECTION, null, null).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f36288a.m39828q5((ArrayList) obj);
                }
            });
        } else if (C26117w.m106852d(this.f35274h, "image")) {
            C33617e.m135927v(this, ImageColumns.PROJECTION, null, null).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.d
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f36290a.m39828q5((ArrayList) obj);
                }
            });
        } else if (C26117w.m106852d(this.f35274h, "video")) {
            C33617e.m135929x(this, VideoColumns.SIMPLE_PROJECTION, null, null).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.e
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f36292a.m39828q5((ArrayList) obj);
                }
            });
        }
    }

    /* renamed from: q5 */
    public final void m39828q5(List<MediaColumns> columnsList) {
        this.f35269c.setVisibility(8);
        this.f35272f.clear();
        ArrayList arrayList = new ArrayList();
        Iterator<MediaColumns> it = columnsList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getUri());
        }
        UriFile.factory().mo22841d().mo22829b(this, arrayList).observe(this, new C10422c());
    }

    /* renamed from: t5 */
    public final void m39829t5() {
        Intent intent = new Intent(this, (Class<?>) UploadListActivity.class);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator<UriFile> it = this.f35271e.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getUri());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selectFile", arrayList);
        bundle.putInt(CloudFragment.f35806r1, this.f35277k);
        bundle.putString("fid", this.f35279m);
        bundle.putInt("mode", this.f35275i);
        bundle.putString("folderId", this.f35276j);
        bundle.putString("fid", this.f35279m);
        bundle.putString("shareId", this.f35278l);
        bundle.putParcelable("mirrorConfig", this.f35280n);
        intent.putExtras(bundle);
        startActivityForResult(intent, f35265w);
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m39813U4(CategoryDocumentsListActivity categoryDocumentsListActivity, C38875b c38875b) {
        categoryDocumentsListActivity.getClass();
        if (c38875b.f141759b) {
            categoryDocumentsListActivity.m39827n5();
        } else if (c38875b.f141760c) {
            C6518a.m23605j(categoryDocumentsListActivity, C8207R.string.public_permission_external_storage_failed).m23623s();
            categoryDocumentsListActivity.finish();
        } else {
            C6518a.m23605j(categoryDocumentsListActivity, C8207R.string.public_permission_external_storage_failed).m23623s();
            categoryDocumentsListActivity.finish();
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ boolean m39815X4(MediaColumns mediaColumns) {
        String strM159710c = C39260c.m159710c(mediaColumns.getDisplay_name());
        if (strM159710c != null) {
            for (String str : f35266x) {
                if (str.equalsIgnoreCase(strM159710c)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final void m39826l5(Result data) {
        if (data.getStatus() == 1) {
            List list = (List) data.getData();
            this.f35270d.clear();
            this.f35270d.addAll(list);
            this.f35273g.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 34968 && resultCode == -1 && data != null) {
            setResult(-1, data);
            finish();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_category_document_list);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f35274h = extras.getString("documentType");
            this.f35275i = extras.getInt("mode", 0);
            this.f35276j = extras.getString("folderId");
            this.f35278l = extras.getString("shareId");
            this.f35279m = extras.getString("fid");
            this.f35280n = (MirrorConfig) extras.getParcelable("mirrorConfig");
            this.f35277k = extras.getInt(CloudFragment.f35806r1, CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal());
        }
        initView();
        m39825j5();
        NBSAppInstrumentation.activityCreateEndIns();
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
