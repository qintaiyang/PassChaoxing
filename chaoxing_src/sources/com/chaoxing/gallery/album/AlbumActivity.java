package com.chaoxing.gallery.album;

import ac.C0121a;
import ac.C0122b;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc.C3179e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AbsCropHandler;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.C7441R;
import com.chaoxing.gallery.C7443a;
import com.chaoxing.gallery.album.AlbumActivity;
import com.chaoxing.gallery.album.adapter.AlbumAdapter;
import com.chaoxing.gallery.album.bean.Album;
import com.chaoxing.gallery.album.bean.AlbumFolder;
import com.chaoxing.gallery.album.viewmodel.AlbumViewModel;
import com.chaoxing.gallery.album.widget.AlbumBottomBar;
import com.chaoxing.gallery.album.widget.AlbumGridSpacingDecoration;
import com.chaoxing.gallery.data.MediaMineType;
import com.chaoxing.gallery.internal.AlbumOptions;
import com.chaoxing.gallery.internal.C7482a;
import com.chaoxing.gallery.internal.C7483b;
import com.chaoxing.gallery.internal.TransferData;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.widget.CToolbar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p1045wb.InterfaceC41182j;
import p1117yb.C41622a;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumActivity extends BaseActivity {

    /* renamed from: u */
    public static final int f23606u = 4097;

    /* renamed from: v */
    public static final int f23607v = 4098;

    /* renamed from: w */
    public static final int f23608w = 4099;

    /* renamed from: a */
    public CToolbar f23609a;

    /* renamed from: b */
    public AlbumBottomBar f23610b;

    /* renamed from: c */
    public View f23611c;

    /* renamed from: d */
    public View f23612d;

    /* renamed from: e */
    public RecyclerView f23613e;

    /* renamed from: f */
    public GridLayoutManager f23614f;

    /* renamed from: g */
    public AlbumAdapter f23615g;

    /* renamed from: h */
    public AlbumViewModel f23616h;

    /* renamed from: i */
    public C3179e f23617i;

    /* renamed from: j */
    public AbsCropHandler f23618j;

    /* renamed from: k */
    public C0122b f23619k = new C0122b();

    /* renamed from: l */
    public final C3179e.d f23620l = new C7444a();

    /* renamed from: m */
    public final Observer<List<Album>> f23621m = new C7445b();

    /* renamed from: n */
    public final Observer<List<AlbumFolder>> f23622n = new Observer() { // from class: wb.g
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            AlbumActivity.m27624W4(this.f149500a, (List) obj);
        }
    };

    /* renamed from: o */
    public final Observer<List<Album>> f23623o = new C7446c();

    /* renamed from: p */
    public final AbsCropHandler.InterfaceC7433a f23624p = new C7447d();

    /* renamed from: q */
    public final AlbumAdapter.InterfaceC7461a f23625q = new C7448e();

    /* renamed from: r */
    public final InterfaceC41182j f23626r = new C7449f();

    /* renamed from: s */
    public final AlbumBottomBar.InterfaceC7469a f23627s = new C7450g();

    /* renamed from: t */
    public final CToolbar.InterfaceC8173c f23628t = new C7451h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumActivity$a */
    public class C7444a implements C3179e.d {
        public C7444a() {
        }

        @Override // cc.C3179e.d
        /* renamed from: a */
        public void mo5454a(AlbumFolder albumFolder) {
            AlbumActivity.this.m27649v5(albumFolder);
        }

        @Override // cc.C3179e.d
        public void onDismiss() {
            AlbumActivity.this.m27646I5(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumActivity$b */
    public class C7445b implements Observer<List<Album>> {
        public C7445b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Album> list) {
            AlbumActivity.this.f23615g.m27702u(list, AlbumActivity.this.f23616h.m27744D());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumActivity$c */
    public class C7446c implements Observer<List<Album>> {
        public C7446c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Album> list) {
            AlbumActivity.this.f23615g.notifyDataSetChanged();
            AlbumActivity.this.f23610b.setOriginalState(AlbumActivity.this.f23616h.m27743C());
            AlbumActivity.this.f23610b.setSelectCount(AlbumActivity.this.f23616h.m27761s().size());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumActivity$d */
    public class C7447d implements AbsCropHandler.InterfaceC7433a {
        public C7447d() {
        }

        @Override // com.chaoxing.gallery.AbsCropHandler.InterfaceC7433a
        /* renamed from: a */
        public void mo27582a(Uri uri) {
            ArrayList arrayList = new ArrayList();
            if (uri != null) {
                arrayList.add(uri);
            }
            AlbumActivity.this.m27645H5(arrayList);
            AlbumActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumActivity$e */
    public class C7448e implements AlbumAdapter.InterfaceC7461a {
        public C7448e() {
        }

        /* renamed from: e */
        public static /* synthetic */ void m27655e(C7448e c7448e, Album album, Boolean bool) {
            if (Boolean.TRUE == bool) {
                AlbumActivity.this.f23616h.m27749J(album);
            } else {
                AlbumActivity albumActivity = AlbumActivity.this;
                C6518a.m23606k(albumActivity, albumActivity.getString(C7441R.string.cx_gallery_file_size_exceeds_limit)).m23623s();
            }
        }

        @Override // com.chaoxing.gallery.album.adapter.AlbumAdapter.InterfaceC7461a
        /* renamed from: a */
        public void mo27656a(Album album) {
            if (AlbumActivity.this.f23616h.m27745E()) {
                AlbumActivity.this.m27652y5(album);
            } else {
                AlbumActivity.this.m27650w5(album);
            }
        }

        @Override // com.chaoxing.gallery.album.adapter.AlbumAdapter.InterfaceC7461a
        /* renamed from: b */
        public void mo27657b() {
            if (AlbumActivity.this.f23616h.m27742B(AlbumActivity.this, new MediaMineType("image/jpeg"))) {
                AlbumActivity.this.m27643F5();
            }
        }

        @Override // com.chaoxing.gallery.album.adapter.AlbumAdapter.InterfaceC7461a
        /* renamed from: c */
        public Size mo27658c() {
            int i11 = AlbumActivity.this.getResources().getDisplayMetrics().widthPixels;
            int spanCount = AlbumActivity.this.f23614f.getSpanCount();
            int i12 = (i11 - ((spanCount - 1) * 4)) / spanCount;
            return new Size(i12, i12);
        }

        @Override // com.chaoxing.gallery.album.adapter.AlbumAdapter.InterfaceC7461a
        /* renamed from: d */
        public void mo27659d(final Album album) {
            if (album.isSelected()) {
                AlbumActivity.this.f23616h.m27749J(album);
                return;
            }
            if (!AlbumActivity.this.f23616h.m27742B(AlbumActivity.this, album.getMediaMineType())) {
                return;
            }
            if (!AlbumActivity.this.f23616h.m27753k(album)) {
                AlbumActivity albumActivity = AlbumActivity.this;
                C6518a.m23606k(albumActivity, albumActivity.getString(C7441R.string.cx_gallery_file_not_exist)).m23623s();
            } else if (album.getMediaMineType().isVideo()) {
                AlbumActivity.this.f23616h.m27754l(album).observe(AlbumActivity.this, new Observer() { // from class: wb.h
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        AlbumActivity.C7448e.m27655e(this.f149501a, album, (Boolean) obj);
                    }
                });
            } else {
                AlbumActivity.this.f23616h.m27749J(album);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumActivity$f */
    public class C7449f implements InterfaceC41182j {
        public C7449f() {
        }

        @Override // p1045wb.InterfaceC41182j
        /* renamed from: a */
        public void mo27660a(C41622a c41622a, int i11) {
            if (c41622a == null) {
                return;
            }
            if (i11 == 0) {
                AlbumActivity.this.f23616h.m27747G((!c41622a.m168531c() || c41622a.m168530b() == null || c41622a.m168530b().isEmpty()) ? false : true);
                AlbumActivity.this.f23616h.m27750K(c41622a);
            } else if (i11 == 1) {
                AlbumActivity.this.f23616h.m27747G(c41622a.m168531c());
                AlbumActivity.this.m27645H5(c41622a.m168530b());
                AlbumActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumActivity$g */
    public class C7450g implements AlbumBottomBar.InterfaceC7469a {
        public C7450g() {
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumBottomBar.InterfaceC7469a
        /* renamed from: a */
        public void mo27661a() {
            AlbumActivity.this.m27645H5(AlbumActivity.this.f23616h.m27768z());
            AlbumActivity.this.finish();
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumBottomBar.InterfaceC7469a
        /* renamed from: b */
        public void mo27662b() {
            boolean z11 = !AlbumActivity.this.f23616h.m27743C();
            AlbumActivity.this.f23616h.m27747G(z11);
            AlbumActivity.this.f23610b.setOriginalState(z11);
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumBottomBar.InterfaceC7469a
        /* renamed from: c */
        public void mo27663c() {
            AlbumActivity.this.m27651x5();
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumBottomBar.InterfaceC7469a
        /* renamed from: d */
        public String mo27664d() {
            long jM27764v = AlbumActivity.this.f23616h.m27764v();
            return jM27764v > 0 ? C0121a.m609a(jM27764v) : "";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumActivity$h */
    public class C7451h implements CToolbar.InterfaceC8173c {
        public C7451h() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                AlbumActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumActivity$i */
    public class DialogInterfaceOnClickListenerC7452i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f23637a;

        public DialogInterfaceOnClickListenerC7452i(String str) {
            this.f23637a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AlbumActivity.this.m27642E5(this.f23637a);
        }
    }

    /* renamed from: I5 */
    public final void m27646I5(boolean z11) {
        if (z11) {
            this.f23609a.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C7441R.drawable.cx_gallery_ic_blue_arrow_up, 0);
        } else {
            this.f23609a.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C7441R.drawable.cx_gallery_ic_blue_arrow_down, 0);
        }
    }

    /* renamed from: C5 */
    private void m27618C5() {
        this.f23616h.m27758p().observe(this, this.f23622n);
        this.f23616h.m27760r().observe(this, this.f23621m);
        this.f23616h.m27763u().observe(this, this.f23623o);
    }

    /* renamed from: K5 */
    private void m27619K5() {
        this.f23612d.setVisibility(0);
    }

    /* renamed from: O5 */
    public static void m27620O5(Activity activity, AlbumOptions albumOptions, String str, int i11) {
        Intent intent = new Intent(activity, (Class<?>) AlbumActivity.class);
        intent.putExtra("options", albumOptions);
        intent.putExtra("dataId", str);
        activity.startActivityForResult(intent, i11);
    }

    /* renamed from: P5 */
    public static void m27621P5(Fragment fragment, AlbumOptions albumOptions, String str, int i11) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) AlbumActivity.class);
        intent.putExtra("options", albumOptions);
        intent.putExtra("dataId", str);
        fragment.startActivityForResult(intent, i11);
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m27628c5(AlbumActivity albumActivity, Boolean bool) {
        if (bool == Boolean.TRUE) {
            albumActivity.m27644G5();
        } else {
            albumActivity.finish();
        }
    }

    private void initView() {
        this.f23609a = (CToolbar) findViewById(C7441R.id.toolBar);
        this.f23610b = (AlbumBottomBar) findViewById(C7441R.id.bottomBar);
        this.f23613e = (RecyclerView) findViewById(C7441R.id.rv_album);
        this.f23611c = findViewById(C7441R.id.tv_empty_tip);
        this.f23612d = findViewById(C7441R.id.pb_loading);
        this.f23609a.setOnActionClickListener(this.f23628t);
        this.f23609a.getTitleView().setOnClickListener(new View.OnClickListener() { // from class: wb.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumActivity.m27627b5(this.f149494a, view);
            }
        });
        this.f23610b.setAlbumBottomBarCallback(this.f23627s);
    }

    /* renamed from: z5 */
    private void m27641z5() {
        this.f23612d.setVisibility(8);
    }

    /* renamed from: E5 */
    public final void m27642E5(String str) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getPackageName(), null));
        if ("android.permission.WRITE_EXTERNAL_STORAGE".equals(str)) {
            startActivityForResult(intent, 4097);
        } else if ("android.permission.CAMERA".equals(str)) {
            startActivityForResult(intent, 4098);
        }
    }

    /* renamed from: F5 */
    public final void m27643F5() {
        new C38876c(this).m158744r("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: wb.d
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AlbumActivity.m27626a5(this.f149497a, (C38875b) obj);
            }
        });
    }

    /* renamed from: G5 */
    public final void m27644G5() {
        new C38876c(this).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: wb.e
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AlbumActivity.m27625X4(this.f149498a, (C38875b) obj);
            }
        });
    }

    /* renamed from: H5 */
    public final void m27645H5(List<Uri> list) {
        Intent intent = new Intent();
        AlbumResult albumResult = new AlbumResult();
        albumResult.setSelectedList(list);
        albumResult.setChooseOriginal(this.f23616h.m27743C());
        intent.putExtra(AlbumSelector.f23588c, albumResult);
        setResult(-1, intent);
    }

    /* renamed from: J5 */
    public final void m27647J5() {
        if (this.f23617i == null) {
            C3179e c3179e = new C3179e(this, this.f23613e.getMeasuredHeight());
            this.f23617i = c3179e;
            c3179e.m5446g(this.f23620l);
        }
        if (this.f23617i.m5444e()) {
            return;
        }
        this.f23617i.m5445f(this.f23616h.m27757o());
        this.f23617i.m5447h(this.f23609a);
        m27646I5(true);
    }

    /* renamed from: L5 */
    public final void m27648L5(String str) {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31039t(C7441R.string.cx_gallery_permission_prompt);
        dialogC8106g.m31017B("android.permission.CAMERA".equals(str) ? getString(C7441R.string.cx_gallery_permission_camera_content) : "android.permission.WRITE_EXTERNAL_STORAGE".equals(str) ? getString(C7441R.string.cx_gallery_permission_storage_content) : "");
        dialogC8106g.m31026K(C7441R.string.cx_gallery_permission_to_set, new DialogInterfaceOnClickListenerC7452i(str));
        dialogC8106g.m31021F(C7441R.string.cx_gallery_permission_cancel, new DialogInterface.OnClickListener() { // from class: wb.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f149495a.onBackPressed();
            }
        });
        dialogC8106g.setCancelable(false);
        dialogC8106g.show();
    }

    /* renamed from: v5 */
    public final void m27649v5(AlbumFolder albumFolder) {
        this.f23609a.setTitle(albumFolder.getBucketName());
        this.f23616h.m27755m(albumFolder);
    }

    /* renamed from: w5 */
    public final void m27650w5(Album album) {
        if (album == null) {
            return;
        }
        List<Album> listM27759q = this.f23616h.m27759q();
        int iIndexOf = listM27759q.indexOf(album);
        AlbumOptions albumOptionsM27767y = this.f23616h.m27767y();
        C7483b c7483bM27844a = C7483b.m27844a(listM27759q);
        c7483bM27844a.m27850g(Math.max(iIndexOf, 0));
        c7483bM27844a.m27849f(this.f23616h.m27743C());
        c7483bM27844a.m27851h(this.f23616h.m27761s());
        if (this.f23616h.m27741A() != null) {
            c7483bM27844a.f23797e = this.f23616h.m27741A().f23792b;
        }
        c7483bM27844a.f23798f = this.f23626r;
        AlbumPreviewActivity.m27674i5(this, albumOptionsM27767y, TransferData.m27837c(this, c7483bM27844a).m27841g());
    }

    /* renamed from: x5 */
    public final void m27651x5() {
        C7483b c7483bM27844a = C7483b.m27844a(this.f23616h.m27762t());
        c7483bM27844a.m27850g(0);
        c7483bM27844a.m27849f(this.f23616h.m27743C());
        c7483bM27844a.m27851h(this.f23616h.m27762t());
        if (this.f23616h.m27741A() != null) {
            c7483bM27844a.f23797e = this.f23616h.m27741A().f23792b;
        }
        c7483bM27844a.f23798f = this.f23626r;
        AlbumPreviewActivity.m27674i5(this, this.f23616h.m27767y(), TransferData.m27837c(this, c7483bM27844a).m27841g());
    }

    /* renamed from: y5 */
    public final void m27652y5(Album album) {
        if (album == null) {
            return;
        }
        if (this.f23618j == null && C7443a.m27615a() != null) {
            this.f23618j = C7443a.m27615a().mo41526b();
        }
        AbsCropHandler absCropHandler = this.f23618j;
        if (absCropHandler != null) {
            absCropHandler.m27580d(this, this.f23624p);
            this.f23618j.mo27581e(this, album.getUri(), this.f23616h.m27767y().cropConfig);
        }
    }

    /* renamed from: A5 */
    private void m27617A5() {
        m27619K5();
        this.f23616h.m27756n();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m27624W4(AlbumActivity albumActivity, List list) {
        boolean z11;
        albumActivity.m27641z5();
        int i11 = 0;
        if (list != null && !list.isEmpty()) {
            z11 = false;
        } else {
            z11 = true;
        }
        View view = albumActivity.f23611c;
        if (!z11) {
            i11 = 8;
        }
        view.setVisibility(i11);
        if (!z11) {
            albumActivity.m27649v5((AlbumFolder) list.get(list.size() - 1));
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m27625X4(AlbumActivity albumActivity, C38875b c38875b) {
        albumActivity.getClass();
        if (C7443a.m27615a() != null) {
            C7443a.m27615a().mo41525a(c38875b.f141759b);
        }
        if (c38875b.f141759b) {
            albumActivity.init();
        } else {
            albumActivity.m27648L5("android.permission.WRITE_EXTERNAL_STORAGE");
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m27626a5(AlbumActivity albumActivity, C38875b c38875b) {
        albumActivity.getClass();
        if (c38875b.f141759b) {
            albumActivity.f23619k.m617c(albumActivity, 4099);
        } else {
            albumActivity.m27648L5("android.permission.CAMERA");
        }
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m27627b5(AlbumActivity albumActivity, View view) {
        albumActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        albumActivity.m27647J5();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void init() {
        AlbumOptions albumOptions = (AlbumOptions) getIntent().getParcelableExtra("options");
        Object objM27838d = TransferData.m27838d(getIntent().getStringExtra("dataId"));
        if (albumOptions != null && (objM27838d instanceof C7482a)) {
            this.f23616h.m27748I(albumOptions, (C7482a) objM27838d);
            m27646I5(false);
            this.f23610b.setSupportChooseOriginal(albumOptions.supportChooseOriginal);
            this.f23613e.setHasFixedSize(true);
            this.f23614f = new GridLayoutManager(this, 3);
            this.f23613e.setLayoutManager(new GridLayoutManager(this, 3));
            this.f23613e.addItemDecoration(new AlbumGridSpacingDecoration(3, 4, false));
            AlbumAdapter albumAdapter = new AlbumAdapter(this.f23616h.m27745E());
            this.f23615g = albumAdapter;
            albumAdapter.m27701t(this.f23625q);
            this.f23613e.setAdapter(this.f23615g);
            m27618C5();
            m27617A5();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        AbsCropHandler absCropHandler = this.f23618j;
        if (absCropHandler == null || !absCropHandler.mo27579c(i11, i12, intent)) {
            if (i11 == 4097) {
                if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                    init();
                    return;
                } else {
                    C6518a.m23605j(this, C7441R.string.cx_gallery_permission_write_storage_failed).m23623s();
                    return;
                }
            }
            if (i11 == 4098) {
                if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
                    C6518a.m23605j(this, C7441R.string.cx_gallery_permission_camera_failed).m23623s();
                }
            } else if (i11 == 4099 && i12 == -1) {
                this.f23619k.m616b(this).observe(this, new Observer() { // from class: wb.c
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        this.f149496a.f23616h.m27746F((Uri) obj);
                    }
                });
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C7441R.layout.cx_gallery_activity_album);
        this.f23616h = (AlbumViewModel) new ViewModelProvider(this).get(AlbumViewModel.class);
        initView();
        this.f23616h.m27751L(this).observe(this, new Observer() { // from class: wb.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlbumActivity.m27628c5(this.f149499a, (Boolean) obj);
            }
        });
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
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
