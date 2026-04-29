package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import bw.C3030c;
import ca.C3168a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.imageeditlibrary.EditorParams;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.AlbumGalleryItemDetailFragment;
import com.chaoxing.mobile.group.p230ui.ImageListAdapter;
import com.chaoxing.mobile.main.branch.C16960q;
import com.chaoxing.mobile.util.C22758b;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumBucket;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33964j;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import o40.C38092b;
import p1063wv.C41240a;
import p681jc.C35133c;
import r40.InterfaceC39432g;
import tc.C40272c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AlbumPreviewActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: H */
    public static final int f50386H = 0;

    /* renamed from: I */
    public static final int f50387I = 1;

    /* renamed from: J */
    public static final int f50388J = 43536;

    /* renamed from: K */
    public static final int f50389K = 43536;

    /* renamed from: C */
    public ImageListAdapter f50392C;

    /* renamed from: a */
    public Button f50397a;

    /* renamed from: b */
    public CheckBox f50398b;

    /* renamed from: c */
    public int f50399c;

    /* renamed from: d */
    public ImageViewPager f50400d;

    /* renamed from: e */
    public C14571g f50401e;

    /* renamed from: f */
    public View f50402f;

    /* renamed from: g */
    public View f50403g;

    /* renamed from: h */
    public TextView f50404h;

    /* renamed from: i */
    public TextView f50405i;

    /* renamed from: j */
    public CheckBox f50406j;

    /* renamed from: k */
    public TextView f50407k;

    /* renamed from: l */
    public TextView f50408l;

    /* renamed from: m */
    public RecyclerView f50409m;

    /* renamed from: u */
    public int f50417u;

    /* renamed from: w */
    public String f50419w;

    /* renamed from: x */
    public int f50420x;

    /* renamed from: y */
    public boolean f50421y;

    /* renamed from: n */
    public Animation f50410n = null;

    /* renamed from: o */
    public Animation f50411o = null;

    /* renamed from: p */
    public Animation f50412p = null;

    /* renamed from: q */
    public Animation f50413q = null;

    /* renamed from: r */
    public ArrayList<AlbumItem> f50414r = new ArrayList<>();

    /* renamed from: s */
    public List<AlbumItem> f50415s = new ArrayList();

    /* renamed from: t */
    public int f50416t = 0;

    /* renamed from: v */
    public boolean f50418v = false;

    /* renamed from: z */
    public int f50422z = 0;

    /* renamed from: A */
    public int f50390A = 1;

    /* renamed from: B */
    public long f50391B = 0;

    /* renamed from: D */
    public ArrayList<AlbumItem> f50393D = new ArrayList<>();

    /* renamed from: E */
    public int f50394E = -1;

    /* renamed from: F */
    public ImageListAdapter.InterfaceC15203c f50395F = new C14566b();

    /* renamed from: G */
    public ViewPager.OnPageChangeListener f50396G = new C14570f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumPreviewActivity$a */
    public class ViewOnClickListenerC14565a implements View.OnClickListener {
        public ViewOnClickListenerC14565a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            boolean zIsChecked = AlbumPreviewActivity.this.f50406j.isChecked();
            Iterator it = AlbumPreviewActivity.this.f50414r.iterator();
            while (it.hasNext()) {
                ((AlbumItem) it.next()).setUploadOriginal(zIsChecked);
            }
            AlbumPreviewActivity.this.f50421y = zIsChecked;
            AlbumPreviewActivity.this.f50418v = true;
            if (!zIsChecked) {
                AlbumPreviewActivity.this.m56231U5();
            } else {
                AlbumPreviewActivity albumPreviewActivity = AlbumPreviewActivity.this;
                albumPreviewActivity.m56230T5(albumPreviewActivity.f50400d.getCurrentItem());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumPreviewActivity$b */
    public class C14566b implements ImageListAdapter.InterfaceC15203c {
        public C14566b() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ImageListAdapter.InterfaceC15203c
        /* renamed from: a */
        public void mo56239a(int position, AlbumItem item) throws Resources.NotFoundException {
            int iM56236x5 = AlbumPreviewActivity.this.m56236x5(item.getMediaPath());
            if (iM56236x5 != -1) {
                AlbumPreviewActivity.this.f50400d.setCurrentItem(iM56236x5);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumPreviewActivity$c */
    public class C14567c implements ViewPager.OnPageChangeListener {
        public C14567c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (AlbumPreviewActivity.this.m56220C5(i11) != -1) {
                AlbumPreviewActivity.this.f50392C.m58676r(AlbumPreviewActivity.this.m56220C5(i11));
            }
            AlbumPreviewActivity.this.f50409m.scrollToPosition(i11);
            AlbumPreviewActivity.this.f50392C.notifyDataSetChanged();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float v11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumPreviewActivity$d */
    public class C14568d implements InterfaceC39432g<Result> {
        public C14568d() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Result data) throws Exception {
            List list = (List) data.getData();
            if (list != null && !list.isEmpty()) {
                AlbumPreviewActivity.this.f50415s.clear();
                AlbumPreviewActivity.this.f50415s.addAll(list);
            }
            AlbumPreviewActivity.this.m56223G5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumPreviewActivity$e */
    public class C14569e implements InterfaceC34336c0<Result> {

        /* renamed from: a */
        public final /* synthetic */ int f50427a;

        public C14569e(final int val$chooseMediaType) {
            this.f50427a = val$chooseMediaType;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Result> emitter) throws Exception {
            Result result = new Result();
            C22758b c22758b = new C22758b(AlbumPreviewActivity.this.getApplicationContext());
            int i11 = this.f50427a;
            List<AlbumBucket> listM91289b = i11 == 0 ? c22758b.m91289b(AlbumPreviewActivity.this.getApplicationContext()) : i11 == 1 ? c22758b.m91291d(AlbumPreviewActivity.this.getApplicationContext()) : c22758b.m91290c(AlbumPreviewActivity.this.getApplicationContext());
            if (listM91289b == null) {
                listM91289b = new ArrayList<>();
            }
            ArrayList arrayList = new ArrayList();
            for (AlbumBucket albumBucket : listM91289b) {
                if (C26117w.m106852d(AlbumPreviewActivity.this.f50419w, albumBucket.getBucketId())) {
                    arrayList.addAll(albumBucket.getImageList());
                }
            }
            result.setStatus(1);
            result.setData(arrayList);
            c22758b.m91288a();
            emitter.onNext(result);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumPreviewActivity$f */
    public class C14570f implements ViewPager.OnPageChangeListener {
        public C14570f() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            AlbumPreviewActivity.this.f50416t = position;
            AlbumPreviewActivity.this.m56233u5(position);
            AlbumPreviewActivity.this.m56200H5();
            if (AlbumPreviewActivity.this.f50406j.isChecked()) {
                AlbumPreviewActivity.this.m56230T5(position);
            }
            AlbumPreviewActivity.this.m56226K5(position);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int arg0) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int arg0, float arg1, int arg2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumPreviewActivity$g */
    public class C14571g extends FragmentStatePagerAdapter {

        /* renamed from: a */
        public List<AlbumItem> f50430a;

        /* renamed from: b */
        public FragmentManager f50431b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.AlbumPreviewActivity$g$a */
        public class a implements AlbumGalleryItemDetailFragment.InterfaceC14564c {
            public a() {
            }

            @Override // com.chaoxing.mobile.group.p230ui.AlbumGalleryItemDetailFragment.InterfaceC14564c
            /* renamed from: a */
            public void mo56198a() {
                AlbumPreviewActivity.this.m56228P5();
            }

            @Override // com.chaoxing.mobile.group.p230ui.AlbumGalleryItemDetailFragment.InterfaceC14564c
            /* renamed from: b */
            public void mo56199b() {
                AlbumPreviewActivity.this.m56228P5();
            }
        }

        public C14571g(FragmentManager fm2, List<AlbumItem> imgs) {
            super(fm2);
            this.f50430a = imgs;
            this.f50431b = fm2;
        }

        /* renamed from: c */
        public AlbumItem m56241c(int position) {
            return this.f50430a.get(position);
        }

        /* renamed from: d */
        public final String m56242d(int position) {
            if (!this.f50430a.get(position).isFromServer()) {
                return this.f50430a.get(position).getMediaPath();
            }
            String strM4697f = C3030c.m4697f(this.f50430a.get(position).getMediaUrl());
            if (C26115u.m106829l(strM4697f)) {
                return strM4697f;
            }
            if (!new File(strM4697f).exists()) {
                return this.f50430a.get(position).getMediaUrl();
            }
            return "file://" + strM4697f;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<AlbumItem> list = this.f50430a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            AlbumItem albumItem = this.f50430a.get(position);
            if (albumItem.getMediaType() != AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                AlbumGalleryItemDetailFragment albumGalleryItemDetailFragmentM56193k9 = AlbumGalleryItemDetailFragment.m56193k9(m56242d(position));
                albumGalleryItemDetailFragmentM56193k9.m56195l9(new a());
                return albumGalleryItemDetailFragmentM56193k9;
            }
            AlbumVideoDetailFragment albumVideoDetailFragment = new AlbumVideoDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("videoUrl", albumItem.getMediaPath());
            albumVideoDetailFragment.setArguments(bundle);
            return albumVideoDetailFragment;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object) {
            if (object.getClass().getName().equals(AlbumGalleryItemDetailFragment.class.getName())) {
                return -2;
            }
            return super.getItemPosition(object);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return 0;
    }

    /* renamed from: w5 */
    public final boolean m56235w5(AlbumItem item) {
        if (item == null || C33960f.m137127c(item.getMediaPath())) {
            return false;
        }
        if (item.getMediaType() != AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal() || this.f50390A != 1 || C3168a.m5384c(this, Uri.fromFile(new File(item.getMediaPath())), 540) <= this.f50391B) {
            return true;
        }
        C6518a.m23606k(this, "文件大小超过上限！").m23623s();
        return false;
    }

    /* renamed from: x5 */
    public final int m56236x5(String imageUrl) {
        for (int i11 = 0; i11 < this.f50415s.size(); i11++) {
            if (Objects.equals(imageUrl, this.f50415s.get(i11).getMediaPath())) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: y5 */
    public final void m56237y5() {
        for (int i11 = 0; i11 < this.f50414r.size(); i11++) {
            AlbumItem albumItem = this.f50414r.get(i11);
            albumItem.setSelected(m56219A5(albumItem, i11));
        }
        ImageListAdapter imageListAdapter = new ImageListAdapter(this, this.f50414r);
        this.f50392C = imageListAdapter;
        int i12 = this.f50394E;
        if (i12 != -1) {
            imageListAdapter.m58676r(i12);
            if (this.f50421y) {
                m56230T5(this.f50394E);
            }
        }
        this.f50392C.m58675q(this.f50395F);
        this.f50409m.setAdapter(this.f50392C);
        m56229R5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H5 */
    public void m56200H5() {
        int size = this.f50414r.size();
        if (size <= 0) {
            this.f50404h.setText(getString(C8207R.string.sure));
            return;
        }
        this.f50404h.setText(getString(C8207R.string.sure) + "(" + size + ")");
    }

    /* renamed from: O5 */
    private void m56201O5() {
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(1280);
        }
        getWindow().setNavigationBarColor(-16777216);
    }

    private void initView() {
        this.f50402f = findViewById(C8207R.id.viewTitleBar);
        this.f50403g = findViewById(C8207R.id.bottom_layout);
        this.f50397a = (Button) findViewById(C8207R.id.btnLeft);
        ImageViewPager imageViewPager = (ImageViewPager) findViewById(C8207R.id.vpGallery);
        this.f50400d = imageViewPager;
        imageViewPager.addOnPageChangeListener(this.f50396G);
        this.f50398b = (CheckBox) findViewById(C8207R.id.cbChoose);
        this.f50404h = (TextView) findViewById(C8207R.id.btnRight);
        this.f50406j = (CheckBox) findViewById(C8207R.id.cbOriginalImg);
        this.f50407k = (TextView) findViewById(C8207R.id.tvEdit);
        this.f50408l = (TextView) findViewById(C8207R.id.tvSelPosition);
        this.f50407k.setOnClickListener(this);
        this.f50397a.setOnClickListener(this);
        this.f50398b.setOnClickListener(this);
        this.f50404h.setOnClickListener(this);
        this.f50406j.setOnClickListener(new ViewOnClickListenerC14565a());
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rv_images);
        this.f50409m = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
    }

    /* renamed from: A5 */
    public final boolean m56219A5(AlbumItem item, int position) {
        int i11 = this.f50399c;
        if (i11 < 0 || i11 >= this.f50415s.size() || !Objects.equals(this.f50415s.get(this.f50399c).getMediaPath(), item.getMediaPath())) {
            return false;
        }
        this.f50394E = position;
        return true;
    }

    /* renamed from: C5 */
    public final int m56220C5(int position) {
        AlbumItem albumItem = this.f50415s.get(position);
        for (int i11 = 0; i11 < this.f50414r.size(); i11++) {
            if (Objects.equals(albumItem.getMediaPath(), this.f50414r.get(i11).getMediaPath())) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: E5 */
    public final String m56221E5(String[] split) {
        if (split == null) {
            return null;
        }
        String str = "";
        for (int i11 = 0; i11 < split.length - 1; i11++) {
            str = str + split[i11];
        }
        return str;
    }

    /* renamed from: F5 */
    public final void m56222F5() throws NoSuchAlgorithmException {
        AlbumItem albumItem = this.f50415s.get(this.f50400d.getCurrentItem());
        if (albumItem == null) {
            return;
        }
        String mediaPath = albumItem.getMediaPath();
        if (C26117w.m106867s(mediaPath)) {
            return;
        }
        File file = new File(mediaPath);
        if (file.exists()) {
            String name = file.getName();
            if (C26117w.m106867s(name)) {
                return;
            }
            String[] strArrSplit = name.split("\\.");
            if (strArrSplit.length < 2) {
                return;
            }
            String strM56221E5 = m56221E5(strArrSplit);
            if (C26117w.m106867s(strM56221E5)) {
                return;
            }
            String strReplace = mediaPath.replace(name, C33964j.m137169c(strM56221E5 + C40272c.m163522j()) + C3734b.f7400h + strArrSplit[strArrSplit.length - 1]);
            EditorParams editorParams = new EditorParams();
            editorParams.setImageUri(Uri.fromFile(file));
            editorParams.setShowMenu(0);
            editorParams.setInsertGallery(C16960q.m65651a().m65653c(this));
            editorParams.setOutputPath(strReplace);
            startActivityForResult(C35133c.m139305e(this, editorParams), 43536);
        }
    }

    /* renamed from: G5 */
    public void m56223G5() throws Resources.NotFoundException {
        RecyclerView recyclerView;
        int i11 = this.f50399c;
        if (i11 < 0) {
            this.f50399c = 0;
        } else if (i11 > this.f50415s.size() - 1) {
            this.f50399c = this.f50415s.size() - 1;
        }
        C14571g c14571g = new C14571g(getSupportFragmentManager(), this.f50415s);
        this.f50401e = c14571g;
        this.f50400d.setAdapter(c14571g);
        this.f50400d.setPageMargin(getResources().getDimensionPixelOffset(C8207R.dimen.ui_10_dip));
        int i12 = this.f50399c;
        if (i12 == 0 && (recyclerView = this.f50409m) != null) {
            recyclerView.scrollToPosition(i12);
        }
        this.f50400d.setCurrentItem(this.f50399c);
        this.f50400d.addOnPageChangeListener(new C14567c());
        int i13 = this.f50399c;
        if (i13 == 0) {
            this.f50416t = 0;
            m56233u5(0);
            m56200H5();
        } else {
            this.f50416t = i13;
        }
        m56226K5(this.f50416t);
    }

    /* renamed from: I5 */
    public final boolean m56224I5() {
        int i11 = this.f50399c;
        if (i11 <= 0 || i11 >= this.f50415s.size()) {
            return false;
        }
        AlbumItem albumItem = this.f50415s.get(this.f50399c);
        Iterator<AlbumItem> it = this.f50414r.iterator();
        while (it.hasNext()) {
            if (Objects.equals(albumItem.getMediaPath(), it.next().getMediaPath())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: J5 */
    public final void m56225J5(int chooseMediaType) {
        AbstractC34882z.create(new C14569e(chooseMediaType)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new C14568d());
    }

    /* renamed from: K5 */
    public final void m56226K5(int position) {
        C14571g c14571g = this.f50401e;
        if (c14571g == null) {
            return;
        }
        if (c14571g.m56241c(position).getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
            this.f50407k.setClickable(false);
            this.f50407k.setTextColor(ContextCompat.getColor(this, C8207R.color.color_333333));
        } else {
            this.f50407k.setClickable(true);
            this.f50407k.setTextColor(ContextCompat.getColor(this, C8207R.color.white));
        }
    }

    /* renamed from: L5 */
    public final void m56227L5(AlbumItem imageItem) {
        if (imageItem == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f50414r.size(); i11++) {
            AlbumItem albumItem = this.f50414r.get(i11);
            if (!C26117w.m106867s(albumItem.getMediaUrl()) && C26117w.m106852d(albumItem.getMediaUrl(), imageItem.getMediaUrl())) {
                this.f50414r.remove(i11);
                return;
            } else {
                if (!C26117w.m106867s(albumItem.getMediaPath()) && C26117w.m106852d(albumItem.getMediaPath(), imageItem.getMediaPath())) {
                    this.f50414r.remove(i11);
                    return;
                }
            }
        }
    }

    /* renamed from: P5 */
    public void m56228P5() {
        if (this.f50410n == null) {
            this.f50410n = AnimationUtils.loadAnimation(this, C8207R.anim.slide_alpha_in_top);
        }
        if (this.f50411o == null) {
            this.f50411o = AnimationUtils.loadAnimation(this, C25727R.anim.slide_alpha_out_top);
        }
        if (this.f50412p == null) {
            this.f50412p = AnimationUtils.loadAnimation(this, C8207R.anim.slide_alpha_in_bottom);
        }
        if (this.f50413q == null) {
            this.f50413q = AnimationUtils.loadAnimation(this, C25727R.anim.slide_alpha_out_bottom);
        }
        if (this.f50402f.getVisibility() == 0) {
            this.f50402f.startAnimation(this.f50411o);
            this.f50402f.setVisibility(8);
        } else {
            this.f50402f.startAnimation(this.f50410n);
            this.f50402f.setVisibility(0);
        }
        if (this.f50403g.getVisibility() == 0) {
            this.f50403g.startAnimation(this.f50413q);
            this.f50403g.setVisibility(8);
        } else {
            this.f50403g.startAnimation(this.f50412p);
            this.f50403g.setVisibility(0);
        }
    }

    /* renamed from: R5 */
    public final void m56229R5() {
        if (C33960f.m137131g(this.f50414r)) {
            this.f50409m.setVisibility(8);
        } else {
            this.f50409m.setVisibility(0);
        }
    }

    /* renamed from: T5 */
    public final void m56230T5(int position) {
        AlbumItem albumItemM56241c = this.f50401e.m56241c(position);
        if (albumItemM56241c == null || C26117w.m106865q(albumItemM56241c.getMediaPath())) {
            return;
        }
        String strM60225Va = TopicImageViewerFragment.m60225Va(new File(albumItemM56241c.getMediaPath()).length());
        this.f50406j.setText(getString(C8207R.string.original_img) + "(" + strM60225Va + ")");
    }

    /* renamed from: U5 */
    public final void m56231U5() {
        this.f50406j.setText(C8207R.string.original_img);
    }

    /* renamed from: t5 */
    public final void m56232t5(int backType) {
        Intent intent = new Intent();
        if (this.f50418v) {
            intent.putExtra("selectedImages", this.f50414r);
        }
        intent.putExtra("EditImages", this.f50393D);
        intent.putExtra("backType", backType);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: u5 */
    public final void m56233u5(int position) {
        AlbumItem albumItem = this.f50415s.get(position);
        if (!this.f50414r.contains(albumItem) && m56234v5(albumItem.getMediaPath()) == null) {
            this.f50398b.setChecked(false);
            return;
        }
        this.f50398b.setChecked(true);
        int iM56238z5 = m56238z5(albumItem);
        this.f50408l.setText(iM56238z5 + "");
    }

    /* renamed from: v5 */
    public final AlbumItem m56234v5(String path) {
        Iterator<AlbumItem> it = this.f50414r.iterator();
        while (it.hasNext()) {
            AlbumItem next = it.next();
            if (path.equals(next.getMediaPath())) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: z5 */
    public final int m56238z5(AlbumItem item) {
        if (this.f50414r.contains(item)) {
            return this.f50414r.indexOf(item) + 1;
        }
        for (int i11 = 0; i11 < this.f50414r.size(); i11++) {
            if (C26117w.m106852d(item.getMediaPath(), this.f50414r.get(i11).getMediaPath())) {
                return i11 + 1;
            }
        }
        return 1;
    }

    private void initData() throws Resources.NotFoundException {
        Intent intent = getIntent();
        int intExtra = intent.getIntExtra("position", 0);
        this.f50399c = intExtra;
        this.f50416t = intExtra;
        this.f50417u = intent.getIntExtra("imgChooseMax", 9);
        this.f50420x = intent.getIntExtra("canChooseOriginalImg", 0);
        this.f50422z = intent.getIntExtra(C41240a.f149752o, 0);
        this.f50390A = intent.getIntExtra(C41240a.f149756s, 1);
        this.f50391B = intent.getLongExtra(C41240a.f149759v, 209715200L);
        boolean booleanExtra = intent.getBooleanExtra("isLoadImgsFromDB", false);
        if (booleanExtra) {
            this.f50419w = intent.getStringExtra("imgFolderId");
        } else {
            List list = (List) intent.getSerializableExtra("showImgList");
            if (list != null && !list.isEmpty()) {
                this.f50415s.addAll(list);
            }
        }
        ArrayList arrayList = (ArrayList) intent.getSerializableExtra(C41240a.f149751n);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f50414r.addAll(arrayList);
        }
        if (booleanExtra) {
            m56225J5(this.f50422z);
        } else {
            m56223G5();
        }
        if (this.f50420x == 1) {
            ArrayList<AlbumItem> arrayList2 = this.f50414r;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                Iterator<AlbumItem> it = this.f50414r.iterator();
                while (it.hasNext()) {
                    boolean zIsUploadOriginal = it.next().isUploadOriginal();
                    this.f50421y = zIsUploadOriginal;
                    if (zIsUploadOriginal) {
                        break;
                    }
                }
            }
            this.f50406j.setChecked(this.f50421y);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 43536 && data != null && resultCode == -1) {
            String stringExtra = data.getStringExtra(EditImageActivity.f23951V);
            if (data.getBooleanExtra(EditImageActivity.f23952W, false) && !C26117w.m106867s(stringExtra) && new File(stringExtra).exists()) {
                int currentItem = this.f50400d.getCurrentItem();
                AlbumItem albumItem = this.f50415s.get(currentItem);
                Iterator<AlbumItem> it = this.f50414r.iterator();
                AlbumItem albumItem2 = null;
                while (it.hasNext()) {
                    AlbumItem next = it.next();
                    if (Objects.equals(albumItem.getMediaPath(), next.getMediaPath())) {
                        albumItem2 = next;
                    }
                }
                AlbumItem albumItem3 = new AlbumItem();
                if (albumItem != null) {
                    albumItem3.setMediaUrl(albumItem.getMediaUrl());
                    albumItem3.setTokenTime(albumItem.getTokenTime());
                }
                albumItem3.setMediaPath(stringExtra);
                albumItem3.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                this.f50415s.add(currentItem, albumItem3);
                m56227L5(albumItem2);
                this.f50414r.add(albumItem3);
                this.f50393D.add(albumItem3);
                this.f50418v = true;
                if (currentItem >= 0 && currentItem < this.f50415s.size()) {
                    m56233u5(currentItem);
                }
                m56200H5();
                this.f50401e.notifyDataSetChanged();
                this.f50392C.notifyDataSetChanged();
                m56229R5();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws NoSuchAlgorithmException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f50397a) {
            m56232t5(0);
        } else if (v11 == this.f50404h) {
            if (this.f50414r.size() == 0) {
                this.f50414r.add(this.f50401e.m56241c(this.f50400d.getCurrentItem()));
                this.f50418v = true;
            }
            m56232t5(1);
        } else if (v11 == this.f50398b) {
            this.f50418v = true;
            this.f50408l.setText("");
            if (this.f50398b.isChecked()) {
                if (this.f50414r.size() >= this.f50417u) {
                    this.f50398b.setChecked(false);
                    C6518a.m23606k(this, String.format(getString(C8207R.string.choose_pic_max_count_2), Integer.valueOf(this.f50417u), C15861e.m61118a(getApplicationContext(), this.f50422z))).m23623s();
                } else {
                    int size = this.f50415s.size();
                    int i11 = this.f50416t;
                    if (size > i11) {
                        AlbumItem albumItem = this.f50415s.get(i11);
                        if (m56235w5(albumItem)) {
                            albumItem.setUploadOriginal(this.f50421y);
                            this.f50414r.add(albumItem);
                            this.f50408l.setText(this.f50414r.size() + "");
                        } else {
                            this.f50398b.setChecked(false);
                        }
                    }
                }
                this.f50392C.notifyDataSetChanged();
            } else {
                int size2 = this.f50415s.size();
                int i12 = this.f50416t;
                if (size2 <= i12) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (this.f50414r.contains(this.f50415s.get(i12))) {
                    this.f50414r.remove(this.f50415s.get(this.f50416t));
                } else {
                    AlbumItem albumItemM56234v5 = m56234v5(this.f50415s.get(this.f50416t).getMediaPath());
                    if (albumItemM56234v5 != null) {
                        this.f50414r.remove(albumItemM56234v5);
                    }
                }
                this.f50392C.notifyDataSetChanged();
            }
            m56200H5();
        } else if (v11 == this.f50407k) {
            m56222F5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        m56201O5();
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.plugin_gallery_preview);
        initView();
        initData();
        m56237y5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        NBSActionInstrumentation.onKeyDownAction(keyCode);
        if (keyCode == 4) {
            m56232t5(0);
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

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(getWindow(), C8104e.m30969l().m30982p(), getBaseStatusBarColor(), false);
        } else {
            C8163b.m31317j(getWindow(), getBaseStatusBarColor(), false);
        }
    }
}
