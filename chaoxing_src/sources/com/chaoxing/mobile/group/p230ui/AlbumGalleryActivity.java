package com.chaoxing.mobile.group.p230ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.p230ui.AlbunGalleryFragment;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.common.PreviewResult;
import com.fanzhou.util.C26117w;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41240a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AlbumGalleryActivity extends BaseActivity implements AlbunGalleryFragment.InterfaceC14576a {

    /* renamed from: m */
    public static final String f50361m = "previewMode";

    /* renamed from: n */
    public static final String f50362n = "isShowDelete";

    /* renamed from: a */
    public int f50363a;

    /* renamed from: b */
    public List<AlbumItem> f50364b;

    /* renamed from: c */
    public View f50365c;

    /* renamed from: f */
    public int f50368f;

    /* renamed from: h */
    public int f50370h;

    /* renamed from: i */
    public ImageViewPager f50371i;

    /* renamed from: k */
    public C14561c f50373k;

    /* renamed from: l */
    public CustomerDialog f50374l;

    /* renamed from: d */
    public int f50366d = 0;

    /* renamed from: e */
    public boolean f50367e = false;

    /* renamed from: g */
    public List<AlbumItem> f50369g = new ArrayList();

    /* renamed from: j */
    public List<TopicImageViewerFragment> f50372j = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumGalleryActivity$a */
    public class ViewOnClickListenerC14559a implements View.OnClickListener {
        public ViewOnClickListenerC14559a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AlbumGalleryActivity.this.m56183i5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumGalleryActivity$b */
    public class DialogInterfaceOnClickListenerC14560b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14560b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws Resources.NotFoundException {
            AlbumGalleryActivity.this.m56185a5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumGalleryActivity$c */
    public class C14561c extends FragmentStatePagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object) {
            return -2;
        }

        public C14561c(FragmentManager fm2) {
            super(fm2);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return AlbumGalleryActivity.this.f50372j.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            return (Fragment) AlbumGalleryActivity.this.f50372j.get(position);
        }
    }

    /* renamed from: a5 */
    public final void m56185a5() throws Resources.NotFoundException {
        this.f50367e = true;
        int currentItem = this.f50371i.getCurrentItem();
        if (currentItem >= 0 && currentItem < this.f50364b.size()) {
            if (this.f50363a == 1) {
                m56191j5(1, this.f50364b.get(currentItem));
            }
            this.f50364b.remove(currentItem);
        }
        if (this.f50364b.isEmpty()) {
            onBackPressed();
            return;
        }
        m56189f5();
        this.f50371i.setCurrentItem(currentItem);
        this.f50373k.notifyDataSetChanged();
    }

    /* renamed from: e5 */
    public final void m56188e5() {
        for (int i11 = 0; i11 < this.f50364b.size(); i11++) {
            AlbumItem albumItem = this.f50364b.get(i11);
            PreviewResult result = albumItem.getResult();
            if (result == null) {
                result = new PreviewResult();
            }
            result.setPosition(i11);
            albumItem.setResult(result);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return 0;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(AlbumGalleryActivity.class, this, savedInstanceState, 35);
    }

    /* renamed from: h5 */
    private void m56182h5() throws Resources.NotFoundException {
        C14561c c14561c = new C14561c(getSupportFragmentManager());
        this.f50373k = c14561c;
        this.f50371i.setAdapter(c14561c);
        int i11 = this.f50370h;
        if (i11 < 0 || i11 >= this.f50372j.size()) {
            this.f50370h = 0;
        }
        this.f50371i.setCurrentItem(this.f50370h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i5 */
    public void m56183i5() {
        CustomerDialog customerDialog = this.f50374l;
        if (customerDialog != null && customerDialog.isShowing()) {
            this.f50374l.dismiss();
        }
        CustomerDialog customerDialogM24867L = new CustomerDialog(this).m24883z(C8207R.string.note_image_delete).m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_delete, new DialogInterfaceOnClickListenerC14560b());
        this.f50374l = customerDialogM24867L;
        customerDialogM24867L.show();
    }

    /* renamed from: X4 */
    public final void m56184X4() {
        Intent intent = new Intent();
        if (this.f50367e) {
            if (this.f50363a == 1) {
                intent.putExtra(C41240a.f149751n, (Serializable) this.f50369g);
            } else {
                intent.putExtra(C41240a.f149751n, (Serializable) this.f50364b);
            }
            setResult(-1, intent);
        } else {
            setResult(0);
        }
        finish();
    }

    /* renamed from: b5 */
    public int m56186b5() {
        return C8207R.layout.activity_gallery_camera;
    }

    /* renamed from: f5 */
    public final void m56189f5() {
        if (!this.f50372j.isEmpty()) {
            this.f50372j.clear();
        }
        for (int i11 = 0; i11 < this.f50364b.size(); i11++) {
            AlbumItem albumItem = this.f50364b.get(i11);
            if (albumItem != null) {
                if (albumItem.getConfig() == null) {
                    albumItem.setConfig(new PreviewConfig());
                }
                albumItem.getConfig().setDelete(this.f50366d == 1 ? 0 : 1);
                Bundle bundle = new Bundle();
                bundle.putParcelable("imageItem", albumItem);
                bundle.putInt("offset", i11);
                bundle.putInt("totalCount", this.f50364b.size());
                bundle.putBoolean("canCheckOriImg", false);
                bundle.putBoolean(TopicImageViewerFragment.f54577y1, true);
                bundle.putInt(C10883e.f36843a, this.f50368f);
                AlbunGalleryFragment albunGalleryFragmentM56256lc = AlbunGalleryFragment.m56256lc(bundle);
                albunGalleryFragmentM56256lc.m56259mc(this);
                this.f50372j.add(albunGalleryFragmentM56256lc);
            }
        }
    }

    /* renamed from: g5 */
    public void m56190g5(String newFilePath, int position) {
        if (position < 0 || position >= this.f50364b.size()) {
            return;
        }
        if (this.f50363a == 1) {
            m56191j5(2, this.f50364b.get(position));
        }
        this.f50367e = true;
        AlbumItem albumItem = this.f50364b.get(position);
        albumItem.setFromServer(false);
        albumItem.setMediaPath(newFilePath);
        albumItem.setThumbPath(newFilePath);
        albumItem.setMediaUrl("");
        m56184X4();
    }

    public void initView() {
        this.f50371i = (ImageViewPager) findViewById(C8207R.id.vpImage);
        View viewFindViewById = findViewById(C8207R.id.gallery_del);
        this.f50365c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f50365c.setOnClickListener(new ViewOnClickListenerC14559a());
    }

    /* renamed from: j5 */
    public final void m56191j5(int opt, AlbumItem imageItem) {
        AlbumItem next;
        if (imageItem == null || this.f50369g.isEmpty()) {
            return;
        }
        PreviewResult result = imageItem.getResult();
        if (result == null) {
            boolean zIsFromServer = imageItem.isFromServer();
            Iterator<AlbumItem> it = this.f50369g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (zIsFromServer) {
                    if (next.isFromServer() && C26117w.m106852d(next.getMediaUrl(), imageItem.getMediaUrl())) {
                        break;
                    }
                } else if (!next.isFromServer() && C26117w.m106852d(next.getMediaPath(), imageItem.getMediaPath())) {
                    break;
                }
            }
        } else {
            next = this.f50369g.get(result.getPosition());
        }
        if (next == null) {
            return;
        }
        if (next.isFromServer()) {
            if (!C26117w.m106852d(next.getMediaUrl(), imageItem.getMediaUrl())) {
                return;
            }
        } else if (!C26117w.m106852d(next.getMediaPath(), imageItem.getMediaPath())) {
            return;
        }
        PreviewResult result2 = next.getResult();
        if (result2 == null) {
            result2 = new PreviewResult();
        }
        result2.setOpt(opt);
        result2.setFromService(imageItem.isFromServer());
        result2.setImagePath(imageItem.getMediaPath());
        result2.setUrl(imageItem.getMediaUrl());
        next.setResult(result2);
    }

    /* renamed from: c5 */
    public boolean m56187c5() {
        Intent intent = getIntent();
        if (intent == null) {
            return false;
        }
        this.f50370h = intent.getIntExtra("position", 0);
        this.f50364b = (List) intent.getSerializableExtra(C41240a.f149751n);
        this.f50363a = intent.getIntExtra("previewMode", 0);
        this.f50366d = intent.getIntExtra(f50362n, 0);
        this.f50368f = intent.getIntExtra(C10883e.f36843a, -1);
        List<AlbumItem> list = this.f50364b;
        if (list != null && !list.isEmpty()) {
            if (this.f50363a == 1) {
                m56188e5();
                this.f50369g.addAll(this.f50364b);
            }
            return true;
        }
        C6518a.m23606k(this, "没有图片可以显示").m23623s();
        onBackPressed();
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void initData() {
        m56189f5();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m56184X4();
    }

    @Override // com.chaoxing.mobile.group.p230ui.AlbunGalleryFragment.InterfaceC14576a
    public void onDelete() {
        m56183i5();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        NBSActionInstrumentation.onKeyDownAction(keyCode);
        if (keyCode == 4) {
            m56184X4();
            return true;
        }
        return true;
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
