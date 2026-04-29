package com.chaoxing.gallery.album;

import ac.C0121a;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import cc.C3181g;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AbsEditHandler;
import com.chaoxing.gallery.C7441R;
import com.chaoxing.gallery.C7443a;
import com.chaoxing.gallery.album.AlbumPreviewActivity;
import com.chaoxing.gallery.album.adapter.AlbumPreviewPagerAdapter;
import com.chaoxing.gallery.album.bean.Album;
import com.chaoxing.gallery.album.viewmodel.AlbumPreviewViewModel;
import com.chaoxing.gallery.album.widget.AlbumPreviewBottomBar;
import com.chaoxing.gallery.album.widget.AlbumPreviewBottomGallery;
import com.chaoxing.gallery.album.widget.AlbumPreviewTopBar;
import com.chaoxing.gallery.internal.AlbumOptions;
import com.chaoxing.gallery.internal.C7483b;
import com.chaoxing.gallery.internal.TransferData;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8163b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1045wb.InterfaceC41183k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumPreviewActivity extends BaseActivity implements InterfaceC41183k {

    /* renamed from: a */
    public ViewPager f23639a;

    /* renamed from: b */
    public AlbumPreviewTopBar f23640b;

    /* renamed from: c */
    public AlbumPreviewBottomBar f23641c;

    /* renamed from: d */
    public C3181g f23642d;

    /* renamed from: e */
    public AlbumPreviewViewModel f23643e;

    /* renamed from: f */
    public AlbumPreviewPagerAdapter f23644f;

    /* renamed from: g */
    public AbsEditHandler f23645g;

    /* renamed from: h */
    public final Observer<List<Album>> f23646h = new C7453a();

    /* renamed from: i */
    public final Observer<List<Album>> f23647i = new C7454b();

    /* renamed from: j */
    public final ViewPager.OnPageChangeListener f23648j = new C7455c();

    /* renamed from: k */
    public final AlbumPreviewBottomGallery.InterfaceC7473c f23649k = new C7456d();

    /* renamed from: l */
    public final AbsEditHandler.InterfaceC7435a f23650l = new C7457e();

    /* renamed from: m */
    public final AlbumPreviewBottomBar.InterfaceC7470a f23651m = new C7458f();

    /* renamed from: n */
    public final AlbumPreviewTopBar.InterfaceC7474a f23652n = new C7459g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumPreviewActivity$a */
    public class C7453a implements Observer<List<Album>> {
        public C7453a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Album> list) throws Resources.NotFoundException {
            AlbumPreviewActivity.this.f23644f.setData(list);
            AlbumPreviewActivity albumPreviewActivity = AlbumPreviewActivity.this;
            albumPreviewActivity.m27673g5(albumPreviewActivity.f23643e.m27716j());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumPreviewActivity$b */
    public class C7454b implements Observer<List<Album>> {
        public C7454b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Album> list) {
            AlbumPreviewActivity.this.f23641c.getBottomGallery().setData(list);
            AlbumPreviewActivity.this.m27676h5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumPreviewActivity$c */
    public class C7455c implements ViewPager.OnPageChangeListener {
        public C7455c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            AlbumPreviewActivity.this.f23643e.m27727u(i11);
            AlbumPreviewActivity.this.m27676h5();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumPreviewActivity$d */
    public class C7456d implements AlbumPreviewBottomGallery.InterfaceC7473c {
        public C7456d() {
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumPreviewBottomGallery.InterfaceC7473c
        /* renamed from: a */
        public void mo27680a(Album album) throws Resources.NotFoundException {
            int iM27714h = AlbumPreviewActivity.this.f23643e.m27714h(album);
            if (iM27714h != -1) {
                AlbumPreviewActivity.this.f23643e.m27727u(iM27714h);
                AlbumPreviewActivity.this.m27673g5(iM27714h);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumPreviewActivity$e */
    public class C7457e implements AbsEditHandler.InterfaceC7435a {
        public C7457e() {
        }

        @Override // com.chaoxing.gallery.AbsEditHandler.InterfaceC7435a
        /* renamed from: a */
        public void mo27588a(Uri uri) {
            AlbumPreviewActivity.this.f23643e.m27708b(uri);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumPreviewActivity$f */
    public class C7458f implements AlbumPreviewBottomBar.InterfaceC7470a {
        public C7458f() {
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumPreviewBottomBar.InterfaceC7470a
        /* renamed from: a */
        public void mo27681a() {
            AlbumPreviewActivity.this.f23643e.m27725s(1);
            AlbumPreviewActivity.this.finish();
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumPreviewBottomBar.InterfaceC7470a
        /* renamed from: b */
        public void mo27682b() {
            boolean z11 = !AlbumPreviewActivity.this.f23643e.m27723q();
            AlbumPreviewActivity.this.f23643e.m27726t(z11);
            AlbumPreviewActivity.this.f23641c.setAlbumOriginalState(z11);
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumPreviewBottomBar.InterfaceC7470a
        /* renamed from: c */
        public String mo27683c() {
            long jM27715i = AlbumPreviewActivity.this.f23643e.m27715i();
            return jM27715i > 0 ? C0121a.m609a(jM27715i) : "";
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumPreviewBottomBar.InterfaceC7470a
        /* renamed from: d */
        public void mo27684d() {
            AlbumPreviewActivity.this.m27675e5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.AlbumPreviewActivity$g */
    public class C7459g implements AlbumPreviewTopBar.InterfaceC7474a {
        public C7459g() {
        }

        /* renamed from: c */
        public static /* synthetic */ void m27685c(C7459g c7459g, Album album, Boolean bool) {
            if (Boolean.TRUE == bool) {
                AlbumPreviewActivity.this.f23643e.m27730x(album);
            } else {
                AlbumPreviewActivity albumPreviewActivity = AlbumPreviewActivity.this;
                C6518a.m23606k(albumPreviewActivity, albumPreviewActivity.getString(C7441R.string.cx_gallery_file_size_exceeds_limit)).m23623s();
            }
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumPreviewTopBar.InterfaceC7474a
        /* renamed from: a */
        public void mo27686a() {
            final Album albumM27711e = AlbumPreviewActivity.this.f23643e.m27711e(AlbumPreviewActivity.this.f23643e.m27716j());
            if (albumM27711e.isSelected()) {
                AlbumPreviewActivity.this.f23643e.m27730x(albumM27711e);
                return;
            }
            if (!AlbumPreviewActivity.this.f23643e.m27722p(AlbumPreviewActivity.this, albumM27711e)) {
                AlbumPreviewActivity.this.f23640b.setAlbumSelectedState(false);
                return;
            }
            if (!AlbumPreviewActivity.this.f23643e.m27709c(albumM27711e)) {
                AlbumPreviewActivity albumPreviewActivity = AlbumPreviewActivity.this;
                C6518a.m23606k(albumPreviewActivity, albumPreviewActivity.getString(C7441R.string.cx_gallery_file_not_exist)).m23623s();
            } else if (albumM27711e.getMediaMineType().isVideo()) {
                AlbumPreviewActivity.this.f23643e.m27710d(albumM27711e).observe(AlbumPreviewActivity.this, new Observer() { // from class: wb.i
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        AlbumPreviewActivity.C7459g.m27685c(this.f149503a, albumM27711e, (Boolean) obj);
                    }
                });
            } else {
                AlbumPreviewActivity.this.f23643e.m27730x(albumM27711e);
            }
        }

        @Override // com.chaoxing.gallery.album.widget.AlbumPreviewTopBar.InterfaceC7474a
        /* renamed from: b */
        public void mo27687b() {
            AlbumPreviewActivity.this.onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return 0;
    }

    /* renamed from: f5 */
    private void m27672f5() {
        this.f23643e.m27713g().observe(this, this.f23646h);
        this.f23643e.m27719m().observe(this, this.f23647i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m27673g5(int i11) throws Resources.NotFoundException {
        this.f23639a.setCurrentItem(i11, false);
    }

    /* renamed from: i5 */
    public static void m27674i5(Context context, AlbumOptions albumOptions, String str) {
        Intent intent = new Intent(context, (Class<?>) AlbumPreviewActivity.class);
        intent.putExtra("options", albumOptions);
        intent.putExtra("dataId", str);
        context.startActivity(intent);
    }

    private void initData() {
        this.f23643e.m27712f();
    }

    private void initView() {
        this.f23639a = (ViewPager) findViewById(C7441R.id.vp_preview);
        this.f23640b = (AlbumPreviewTopBar) findViewById(C7441R.id.topBar);
        this.f23641c = (AlbumPreviewBottomBar) findViewById(C7441R.id.bottomBar);
        this.f23640b.setTopBarCallback(this.f23652n);
        this.f23641c.setBottomBarCallback(this.f23651m);
        this.f23641c.getBottomGallery().setOnItemClickListener(this.f23649k);
        this.f23639a.addOnPageChangeListener(this.f23648j);
    }

    /* renamed from: e5 */
    public final void m27675e5() {
        AlbumPreviewViewModel albumPreviewViewModel = this.f23643e;
        Album albumM27711e = albumPreviewViewModel.m27711e(albumPreviewViewModel.m27716j());
        if (albumM27711e == null) {
            return;
        }
        if (this.f23645g == null && C7443a.m27615a() != null) {
            this.f23645g = C7443a.m27615a().mo41529e();
        }
        AbsEditHandler absEditHandler = this.f23645g;
        if (absEditHandler != null) {
            absEditHandler.m27586d(this, this.f23650l);
            this.f23645g.mo27587e(this, albumM27711e.getUri());
        }
    }

    /* renamed from: h5 */
    public final void m27676h5() {
        Album albumM27711e = this.f23643e.m27711e(this.f23643e.m27716j());
        if (albumM27711e != null) {
            this.f23640b.setAlbumSelectedState(albumM27711e.isSelected());
            this.f23641c.setSelectCount(this.f23643e.m27718l().size());
            this.f23641c.setAlbumEditable(this.f23643e.m27721o(albumM27711e));
            this.f23641c.setAlbumOriginalState(this.f23643e.m27723q());
            this.f23641c.getBottomGallery().setChooseAlbum(albumM27711e);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f23643e.m27725s(0);
        super.onBackPressed();
    }

    @Override // p1045wb.InterfaceC41183k
    /* renamed from: p4 */
    public void mo27677p4() {
        this.f23642d.m5463i();
    }

    private void init() throws Resources.NotFoundException {
        AlbumOptions albumOptions = (AlbumOptions) getIntent().getParcelableExtra("options");
        Object objM27838d = TransferData.m27838d(getIntent().getStringExtra("dataId"));
        if (albumOptions != null && (objM27838d instanceof C7483b)) {
            this.f23643e.m27729w(albumOptions, (C7483b) objM27838d);
            this.f23642d = new C3181g(this.f23640b.getContentView(), this.f23641c);
            this.f23641c.setSupportChooseOriginal(albumOptions.supportChooseOriginal);
            this.f23641c.setBottomGalleryVisibleState(this.f23643e.m27724r());
            AlbumPreviewPagerAdapter albumPreviewPagerAdapter = new AlbumPreviewPagerAdapter(getSupportFragmentManager());
            this.f23644f = albumPreviewPagerAdapter;
            this.f23639a.setAdapter(albumPreviewPagerAdapter);
            m27672f5();
            initData();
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
        AbsEditHandler absEditHandler = this.f23645g;
        if (absEditHandler != null) {
            absEditHandler.mo27585c(i11, i12, intent);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 23) {
            window.getDecorView().setSystemUiVisibility(1280);
        }
        window.setNavigationBarColor(-16777216);
        super.onCreate(bundle);
        setContentView(C7441R.layout.cx_gallery_activity_album_preview);
        this.f23643e = (AlbumPreviewViewModel) new ViewModelProvider(this).get(AlbumPreviewViewModel.class);
        initView();
        init();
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

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(getWindow(), C8104e.m30969l().m30982p(), getBaseStatusBarColor(), false);
        } else {
            C8163b.m31317j(getWindow(), getBaseStatusBarColor(), false);
        }
    }
}
