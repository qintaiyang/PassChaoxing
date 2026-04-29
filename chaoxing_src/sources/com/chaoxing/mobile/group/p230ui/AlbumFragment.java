package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ca.C3168a;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.AlbumRecyclerAdapter;
import com.chaoxing.mobile.util.C22758b;
import com.chaoxing.reserveseat.p265ui.GridSpacingItemDecoration;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumBucket;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.theartofdev.edmodo.cropper.CropImage;
import ie.C33960f;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import o40.C38092b;
import p010a9.C0112b;
import p1063wv.C41240a;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AlbumFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: Q */
    public static final int f50305Q = 43521;

    /* renamed from: R */
    public static final int f50306R = 45055;

    /* renamed from: S */
    public static final int f50307S = 65313;

    /* renamed from: T */
    public static int f50308T;

    /* renamed from: A */
    public String f50309A;

    /* renamed from: B */
    public int f50310B;

    /* renamed from: G */
    public int f50315G;

    /* renamed from: H */
    public int f50316H;

    /* renamed from: I */
    public int f50317I;

    /* renamed from: J */
    public int f50318J;

    /* renamed from: O */
    public C38876c f50323O;

    /* renamed from: e */
    public RecyclerView f50325e;

    /* renamed from: f */
    public TextView f50326f;

    /* renamed from: g */
    public AlbumRecyclerAdapter f50327g;

    /* renamed from: h */
    public Button f50328h;

    /* renamed from: i */
    public View f50329i;

    /* renamed from: j */
    public View f50330j;

    /* renamed from: k */
    public CheckBox f50331k;

    /* renamed from: l */
    public TextView f50332l;

    /* renamed from: m */
    public CToolbar f50333m;

    /* renamed from: n */
    public Activity f50334n;

    /* renamed from: o */
    public C22758b f50335o;

    /* renamed from: p */
    public ArrayList<AlbumItem> f50336p;

    /* renamed from: q */
    public List<AlbumBucket> f50337q;

    /* renamed from: r */
    public ArrayList<AlbumItem> f50338r;

    /* renamed from: s */
    public Handler f50339s;

    /* renamed from: t */
    public PopupWindow f50340t;

    /* renamed from: x */
    public int f50344x;

    /* renamed from: z */
    public File f50346z;

    /* renamed from: u */
    public int f50341u = 0;

    /* renamed from: v */
    public int f50342v = 0;

    /* renamed from: w */
    public int f50343w = 1;

    /* renamed from: y */
    public boolean f50345y = false;

    /* renamed from: C */
    public boolean f50311C = false;

    /* renamed from: D */
    public boolean f50312D = true;

    /* renamed from: E */
    public boolean f50313E = false;

    /* renamed from: F */
    public boolean f50314F = true;

    /* renamed from: K */
    public String f50319K = "";

    /* renamed from: L */
    public int f50320L = 0;

    /* renamed from: M */
    public int f50321M = 1;

    /* renamed from: N */
    public long f50322N = 0;

    /* renamed from: P */
    public CToolbar.InterfaceC8173c f50324P = new C14552e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$a */
    public class C14548a implements InterfaceC39432g<Throwable> {
        public C14548a() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable throwable) throws Exception {
            C6335d.m22919d().mo22952m(throwable.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$b */
    public class C14549b implements InterfaceC34336c0<Result> {

        /* renamed from: a */
        public final /* synthetic */ int f50348a;

        public C14549b(final int val$chooseMediaType) {
            this.f50348a = val$chooseMediaType;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Result> emitter) throws Exception {
            Result result = new Result();
            int i11 = this.f50348a;
            List<AlbumBucket> listM91289b = i11 == 0 ? AlbumFragment.this.f50335o.m91289b(AlbumFragment.this.getContext()) : i11 == 1 ? AlbumFragment.this.f50335o.m91291d(AlbumFragment.this.getContext()) : AlbumFragment.this.f50335o.m91290c(AlbumFragment.this.getContext());
            if (listM91289b == null) {
                listM91289b = new ArrayList<>();
            }
            result.setStatus(1);
            result.setData(listM91289b);
            emitter.onNext(result);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$c */
    public class C14550c implements AlbumRecyclerAdapter.InterfaceC14574c {
        public C14550c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.AlbumRecyclerAdapter.InterfaceC14574c
        /* renamed from: a */
        public void mo56172a(int position) {
            if (!AlbumFragment.this.f50312D) {
                AlbumFragment.this.m56162W9(position);
                return;
            }
            AlbumItem albumItemM56248s = AlbumFragment.this.f50327g.m56248s(position);
            AlbumFragment.this.f50338r.clear();
            AlbumFragment.this.f50338r.add(albumItemM56248s);
            AlbumFragment.this.m56167da();
        }

        @Override // com.chaoxing.mobile.group.p230ui.AlbumRecyclerAdapter.InterfaceC14574c
        /* renamed from: b */
        public int mo56173b(AlbumItem item) {
            if (AlbumFragment.this.f50338r.contains(item)) {
                return AlbumFragment.this.f50338r.indexOf(item) + 1;
            }
            for (int i11 = 0; i11 < AlbumFragment.this.f50338r.size(); i11++) {
                if (C26117w.m106852d(item.getMediaPath(), ((AlbumItem) AlbumFragment.this.f50338r.get(i11)).getMediaPath())) {
                    return i11 + 1;
                }
            }
            return 1;
        }

        @Override // com.chaoxing.mobile.group.p230ui.AlbumRecyclerAdapter.InterfaceC14574c
        /* renamed from: c */
        public void mo56174c() {
            if (AlbumFragment.this.f50338r.size() < AlbumFragment.this.f50343w) {
                AlbumFragment.this.m56138ia();
            } else {
                C6518a.m23606k(AlbumFragment.this.f50334n, String.format(AlbumFragment.this.getString(C8207R.string.choose_pic_max_count_2), Integer.valueOf(AlbumFragment.this.f50343w), C15861e.m61118a(AlbumFragment.this.getContext(), AlbumFragment.this.f50320L))).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.AlbumRecyclerAdapter.InterfaceC14574c
        /* renamed from: d */
        public boolean mo56175d(AlbumItem imageItem) {
            return AlbumFragment.this.m56158Q9(imageItem) != null;
        }

        @Override // com.chaoxing.mobile.group.p230ui.AlbumRecyclerAdapter.InterfaceC14574c
        /* renamed from: e */
        public void mo56176e(final CheckBox imgCheck, View mask, int position, boolean isChecked) {
            if (!C26117w.m106852d(AlbumFragment.this.f50319K, "from_notice") && AlbumFragment.this.f50338r.size() >= AlbumFragment.this.f50343w && isChecked) {
                String strM61118a = C15861e.m61118a(AlbumFragment.this.getContext(), AlbumFragment.this.f50320L);
                C6518a.m23606k(AlbumFragment.this.f50334n, !C26117w.m106867s(AlbumFragment.this.f50319K) ? String.format(AlbumFragment.this.getString(C8207R.string.can_choose_pic_max_count), Integer.valueOf(AlbumFragment.this.f50343w), strM61118a) : String.format(AlbumFragment.this.getString(C8207R.string.choose_pic_max_count_2), Integer.valueOf(AlbumFragment.this.f50343w), strM61118a)).m23623s();
                imgCheck.setChecked(false);
                return;
            }
            AlbumItem albumItem = (AlbumItem) AlbumFragment.this.f50336p.get(position);
            if (C26117w.m106852d(AlbumFragment.this.f50319K, "from_notice") && isChecked) {
                Iterator it = AlbumFragment.this.f50338r.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    if (((AlbumItem) it.next()).getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                        i11++;
                    }
                }
                if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal() && i11 >= AlbumFragment.this.f50344x) {
                    C6518a.m23606k(AlbumFragment.this.f50334n, AlbumFragment.this.getString(C7662R.string.choose_pic_max_count_tip)).m23623s();
                    imgCheck.setChecked(false);
                    return;
                } else if (AlbumFragment.this.f50338r.size() >= AlbumFragment.this.f50343w) {
                    C6518a.m23606k(AlbumFragment.this.f50334n, String.format(AlbumFragment.this.getString(C8207R.string.choose_pic_max_count_2), Integer.valueOf(AlbumFragment.this.f50343w), C15861e.m61118a(AlbumFragment.this.getContext(), AlbumFragment.this.f50320L))).m23623s();
                    imgCheck.setChecked(false);
                    return;
                }
            }
            if (albumItem != null && !new File(albumItem.getMediaPath()).exists()) {
                C6518a.m23606k(AlbumFragment.this.f50334n, AlbumFragment.this.getString(C8207R.string.album_image_exists)).m23623s();
                imgCheck.setChecked(false);
                return;
            }
            if (!isChecked) {
                AlbumItem albumItemM56158Q9 = AlbumFragment.this.m56158Q9(albumItem);
                if (albumItemM56158Q9 != null) {
                    AlbumFragment.this.f50338r.remove(albumItemM56158Q9);
                    AlbumFragment.m56143n9(AlbumFragment.this);
                }
            } else {
                if (!AlbumFragment.this.m56133S9(albumItem)) {
                    return;
                }
                if (AlbumFragment.this.m56158Q9(albumItem) == null) {
                    if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal() && AlbumFragment.this.f50310B == 1) {
                        albumItem.setUploadOriginal(AlbumFragment.this.f50311C);
                    }
                    AlbumFragment.this.f50338r.add(albumItem);
                    AlbumFragment.m56142m9(AlbumFragment.this);
                }
            }
            if (albumItem == null || !new File(albumItem.getMediaPath()).exists()) {
                return;
            }
            AlbumFragment.this.m56157P9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$d */
    public class ViewOnClickListenerC14551d implements View.OnClickListener {
        public ViewOnClickListenerC14551d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            boolean zIsChecked = AlbumFragment.this.f50331k.isChecked();
            AlbumFragment.this.m56159R9(zIsChecked);
            if (zIsChecked) {
                long jM56161V9 = AlbumFragment.this.m56161V9();
                if (jM56161V9 >= 0) {
                    String strM60225Va = TopicImageViewerFragment.m60225Va(jM56161V9);
                    AlbumFragment.this.f50331k.setText(AlbumFragment.this.getString(C8207R.string.original_img) + "(" + strM60225Va + ")");
                }
            } else {
                AlbumFragment.this.f50331k.setText(C8207R.string.original_img);
            }
            AlbumFragment.this.f50311C = zIsChecked;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$e */
    public class C14552e implements CToolbar.InterfaceC8173c {
        public C14552e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                AlbumFragment.this.f50334n.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$f */
    public class C14553f implements Observer<Integer> {

        /* renamed from: a */
        public final /* synthetic */ String f50353a;

        public C14553f(final String val$imageUri) {
            this.f50353a = val$imageUri;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer targetPx) {
            if (targetPx.intValue() < 0) {
                return;
            }
            int iIntValue = targetPx.intValue();
            int iIntValue2 = targetPx.intValue();
            if (AlbumFragment.this.f50315G != AlbumFragment.this.f50316H) {
                iIntValue2 = (int) (iIntValue / (AlbumFragment.this.f50315G / AlbumFragment.this.f50316H));
            }
            C15916q.m61439e(AlbumFragment.this.f50334n, this.f50353a, AlbumFragment.this.f50315G, AlbumFragment.this.f50316H, iIntValue, iIntValue2, AlbumFragment.this.f50317I, 203);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$g */
    public class C14554g implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f50355a;

        public C14554g(final PopupWindow val$pop) {
            this.f50355a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            AlbumFragment.this.m56164aa(position);
            this.f50355a.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$h */
    public class ViewOnClickListenerC14555h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f50357a;

        public ViewOnClickListenerC14555h(final PopupWindow val$pop) {
            this.f50357a = val$pop;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f50357a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$i */
    public class C14556i implements PopupWindow.OnDismissListener {
        public C14556i() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            AlbumFragment.this.f50333m.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$j */
    public class RunnableC14557j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14557j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AlbumFragment.this.f50334n.isFinishing()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumFragment$k */
    public class C14558k implements InterfaceC39432g<Result> {
        public C14558k() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Result data) throws Exception {
            if (data != null) {
                List list = (List) data.getData();
                AlbumFragment.this.f50337q.clear();
                if (list != null && !list.isEmpty()) {
                    AlbumFragment.this.f50337q.addAll(list);
                }
            }
            AlbumFragment.this.f50336p.clear();
            if (!AlbumFragment.this.f50337q.isEmpty()) {
                AlbumBucket albumBucket = (AlbumBucket) AlbumFragment.this.f50337q.get(AlbumFragment.this.f50337q.size() - 1);
                AlbumFragment.this.f50336p.addAll(albumBucket.getImageList());
                AlbumFragment.this.f50333m.getTitleView().setText(albumBucket.getBucketName());
            }
            if (AlbumFragment.this.f50345y) {
                AlbumItem albumItem = new AlbumItem();
                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_CAMERA.ordinal());
                AlbumFragment.this.f50336p.add(albumItem);
            }
            AlbumFragment.this.m56166ca();
            AlbumFragment.f50308T = AlbumFragment.this.f50337q.size() - 1;
            AlbumFragment.this.f50330j.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public boolean m56133S9(AlbumItem item) {
        if (item == null || C33960f.m137127c(item.getMediaPath())) {
            return false;
        }
        if (item.getMediaType() != AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal() || this.f50321M != 1 || C3168a.m5384c(requireContext(), Uri.fromFile(new File(item.getMediaPath())), 540) <= this.f50322N) {
            return true;
        }
        C6518a.m23606k(this.f50334n, "文件大小超过上限！").m23623s();
        return false;
    }

    /* renamed from: U9 */
    public static Fragment m56134U9() {
        return new AlbumFragment();
    }

    /* renamed from: X9 */
    private void m56135X9() {
        this.f50337q = new ArrayList();
        this.f50336p = new ArrayList<>();
        this.f50338r = new ArrayList<>();
        Bundle arguments = getArguments();
        if (arguments != null) {
            List list = (List) arguments.getSerializable(C41240a.f149751n);
            if (list != null && !list.isEmpty()) {
                this.f50338r.addAll(list);
            }
            int size = this.f50338r.size();
            this.f50342v = size;
            this.f50341u = size;
            this.f50343w = arguments.getInt("imgMaxSize", this.f50343w);
            this.f50344x = arguments.getInt("imgLimitCount", this.f50344x);
            this.f50345y = arguments.getBoolean(C41240a.f149750m, false);
        }
        if (this.f50343w == 1 && this.f50318J == 0) {
            this.f50312D = true;
        } else {
            this.f50312D = false;
        }
        AlbumRecyclerAdapter albumRecyclerAdapter = new AlbumRecyclerAdapter(this.f50334n.getApplicationContext(), this.f50336p);
        this.f50327g = albumRecyclerAdapter;
        albumRecyclerAdapter.m56251v(this.f50312D);
        this.f50325e.setAdapter(this.f50327g);
        m56169fa();
    }

    /* renamed from: Y9 */
    private void m56136Y9() {
        this.f50327g.m56250u(new C14550c());
        this.f50331k.setOnClickListener(new ViewOnClickListenerC14551d());
        this.f50328h.setOnClickListener(this);
        this.f50332l.setOnClickListener(this);
        this.f50333m.getTitleView().setOnClickListener(this);
    }

    /* renamed from: ha */
    private void m56137ha() {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.f50325e.getLayoutManager();
        int iFindFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == 0) {
            return;
        }
        if (iFindLastVisibleItemPosition > 20) {
            this.f50325e.scrollToPosition(20);
        }
        this.f50325e.smoothScrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m56138ia() {
        if (ContextCompat.checkSelfPermission(this.f50334n, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.f50334n, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f50334n, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return;
        }
        String strM61442h = C15916q.m61442h();
        this.f50309A = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()) + C19747o.f72588d;
        File file = new File(strM61442h, this.f50309A);
        this.f50346z = file;
        if (!file.getParentFile().exists()) {
            this.f50346z.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(getContext(), C0112b.m560a() + ".appFileProvider", this.f50346z);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 65313);
    }

    private void initView(View contentView) {
        this.f50336p = new ArrayList<>();
        this.f50326f = (TextView) contentView.findViewById(C8207R.id.tvTip);
        this.f50328h = (Button) contentView.findViewById(C8207R.id.btnOk);
        RecyclerView recyclerView = (RecyclerView) contentView.findViewById(C8207R.id.gvAlbum);
        this.f50325e = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this.f50334n, 3));
        this.f50325e.addItemDecoration(new GridSpacingItemDecoration(3, 4, false));
        this.f50330j = contentView.findViewById(C8207R.id.pbLoading);
        this.f50331k = (CheckBox) contentView.findViewById(C8207R.id.cbOriginalImg);
        this.f50332l = (TextView) contentView.findViewById(C8207R.id.button_preview);
        CToolbar cToolbar = (CToolbar) contentView.findViewById(C8207R.id.toolBar);
        this.f50333m = cToolbar;
        cToolbar.setOnActionClickListener(this.f50324P);
        this.f50333m.getRightAction().setTextColor(-16737793);
        this.f50333m.getRightAction().setText(C8207R.string.comment_cancle);
        this.f50333m.getRightAction().setVisibility(8);
        this.f50333m.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f50333m.getTitleView().setCompoundDrawablePadding((int) C6514d.m23592a(getActivity(), 8.0f));
        if (this.f50310B == 1) {
            this.f50331k.setVisibility(0);
        }
        m56135X9();
        m56136Y9();
    }

    /* renamed from: m9 */
    public static /* synthetic */ int m56142m9(AlbumFragment albumFragment) {
        int i11 = albumFragment.f50341u;
        albumFragment.f50341u = i11 + 1;
        return i11;
    }

    /* renamed from: n9 */
    public static /* synthetic */ int m56143n9(AlbumFragment albumFragment) {
        int i11 = albumFragment.f50341u;
        albumFragment.f50341u = i11 - 1;
        return i11;
    }

    /* renamed from: O9 */
    public final void m56156O9(AlbumItem imageItem) {
        for (AlbumBucket albumBucket : this.f50337q) {
            if (albumBucket.getBucketName().contains("topicimg")) {
                albumBucket.getImageList().add(0, imageItem);
            }
        }
    }

    /* renamed from: P9 */
    public void m56157P9() {
        if (this.f50341u <= 0 && (this.f50338r.size() != 0 || this.f50342v <= 0)) {
            this.f50328h.setClickable(false);
            this.f50328h.setTextColor(getResources().getColor(C8207R.color.color_cccccc));
            this.f50332l.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.color_cccccc));
            this.f50332l.setClickable(false);
            this.f50328h.setBackgroundResource(C8207R.drawable.bg_rect_e9ebec);
            this.f50328h.setText(getString(C8207R.string.sure));
            this.f50331k.setEnabled(false);
            this.f50331k.setChecked(false);
            this.f50331k.setTextColor(-13421773);
            this.f50331k.setText(C8207R.string.original_img);
            return;
        }
        this.f50328h.setClickable(true);
        this.f50328h.setTextColor(-1);
        this.f50332l.setClickable(true);
        this.f50332l.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.color_333333));
        if (this.f50341u > 0) {
            this.f50328h.setText(getString(C8207R.string.sure) + "(" + this.f50341u + ")");
        } else {
            this.f50328h.setText(getString(C8207R.string.sure));
        }
        this.f50332l.setText("预览");
        this.f50328h.setBackgroundResource(C8207R.drawable.bg_rect_0099ff);
        this.f50331k.setEnabled(true);
        this.f50331k.setTextColor(-13421773);
        long jM56161V9 = m56161V9();
        if (jM56161V9 >= 0) {
            String strM60225Va = TopicImageViewerFragment.m60225Va(jM56161V9);
            this.f50331k.setText(getString(C8207R.string.original_img) + "(" + strM60225Va + ")");
        }
    }

    /* renamed from: Q9 */
    public AlbumItem m56158Q9(AlbumItem checkItem) {
        ArrayList<AlbumItem> arrayList = this.f50338r;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (this.f50338r.contains(checkItem)) {
                return checkItem;
            }
            String mediaPath = checkItem.getMediaPath();
            Iterator<AlbumItem> it = this.f50338r.iterator();
            while (it.hasNext()) {
                AlbumItem next = it.next();
                if (mediaPath.equals(next.getMediaPath())) {
                    return next;
                }
            }
        }
        return null;
    }

    /* renamed from: R9 */
    public final void m56159R9(boolean isChecked) {
        ArrayList<AlbumItem> arrayList = this.f50338r;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<AlbumItem> it = this.f50338r.iterator();
        while (it.hasNext()) {
            it.next().setUploadOriginal(isChecked);
        }
    }

    /* renamed from: V9 */
    public final long m56161V9() {
        if (!this.f50331k.isChecked()) {
            return -1L;
        }
        Iterator<AlbumItem> it = this.f50338r.iterator();
        long length = 0;
        while (it.hasNext()) {
            AlbumItem next = it.next();
            if (!next.isFromServer()) {
                length += new File(next.getMediaPath()).length();
            }
        }
        return length;
    }

    /* renamed from: W9 */
    public final void m56162W9(int position) {
        ArrayList<AlbumItem> arrayList = this.f50336p;
        if (arrayList != null && arrayList.size() > 0 && !new File(this.f50336p.get(position).getMediaPath()).exists()) {
            C6518a.m23606k(this.f50334n, getString(C8207R.string.album_image_exists)).m23623s();
            return;
        }
        Intent intent = new Intent(this.f50334n, (Class<?>) AlbumPreviewActivity.class);
        intent.putExtra("position", position);
        if (this.f50336p.size() < 1000) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f50336p);
            if (!arrayList2.isEmpty() && arrayList2.get(arrayList2.size() - 1) == null) {
                arrayList2.remove(arrayList2.size() - 1);
            }
            intent.putExtra("showImgList", arrayList2);
        } else {
            intent.putExtra("isLoadImgsFromDB", true);
            intent.putExtra("imgFolderId", this.f50337q.get(f50308T).getBucketId());
        }
        intent.putExtra(C41240a.f149751n, this.f50338r);
        intent.putExtra("imgChooseMax", this.f50343w);
        intent.putExtra("canChooseOriginalImg", this.f50310B);
        intent.putExtra(C41240a.f149752o, this.f50320L);
        intent.putExtra(C41240a.f149756s, this.f50321M);
        intent.putExtra(C41240a.f149759v, this.f50322N);
        this.f50334n.startActivityForResult(intent, 45055);
    }

    /* renamed from: Z9 */
    public final void m56163Z9(int chooseMediaType) {
        this.f50330j.setVisibility(0);
        AbstractC34882z.create(new C14549b(chooseMediaType)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new C14558k(), new C14548a());
    }

    /* renamed from: aa */
    public void m56164aa(int position) {
        if (f50308T == position) {
            return;
        }
        this.f50336p.clear();
        AlbumBucket albumBucket = this.f50337q.get(position);
        this.f50336p.addAll(albumBucket.getImageList());
        this.f50333m.getTitleView().setText(albumBucket.getBucketName());
        if (this.f50345y && C26117w.m106852d("-1", albumBucket.getBucketId())) {
            AlbumItem albumItem = new AlbumItem();
            albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_CAMERA.ordinal());
            this.f50336p.add(albumItem);
        }
        m56166ca();
        f50308T = position;
    }

    /* renamed from: ba */
    public final void m56165ba() {
        Intent intent = new Intent(this.f50334n, (Class<?>) AlbumPreviewActivity.class);
        intent.putExtra("position", 0);
        intent.putExtra(C41240a.f149751n, this.f50338r);
        intent.putExtra("showImgList", this.f50338r);
        intent.putExtra("imgChooseMax", this.f50343w);
        intent.putExtra("canChooseOriginalImg", this.f50310B);
        intent.putExtra(C41240a.f149752o, this.f50320L);
        intent.putExtra(C41240a.f149756s, this.f50321M);
        intent.putExtra(C41240a.f149759v, this.f50322N);
        this.f50334n.startActivityForResult(intent, 45055);
    }

    /* renamed from: ca */
    public final void m56166ca() {
        this.f50327g.m56249t();
        this.f50339s.postDelayed(new RunnableC14557j(), 20L);
    }

    /* renamed from: da */
    public final void m56167da() {
        Uri uriFromFile;
        if (!this.f50313E) {
            Intent intent = new Intent();
            intent.putExtra(C41240a.f149751n, this.f50338r);
            this.f50334n.setResult(-1, intent);
            this.f50334n.finish();
            return;
        }
        ArrayList<AlbumItem> arrayList = this.f50338r;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        String mediaPath = this.f50338r.get(0).getMediaPath();
        if (mediaPath.startsWith("file://")) {
            uriFromFile = Uri.parse(mediaPath);
        } else {
            mediaPath = "file://" + mediaPath;
            uriFromFile = Uri.fromFile(new File(mediaPath));
        }
        String str = mediaPath;
        if (this.f50314F) {
            C15916q.m61446l(this.f50334n.getApplication(), uriFromFile).observe(this, new C14553f(str));
        } else {
            C15916q.m61437c(this.f50334n, str, this.f50315G, this.f50316H, this.f50317I, 203);
        }
    }

    /* renamed from: ea */
    public final void m56168ea(String cutImagePath) {
        Intent intent = new Intent();
        intent.putExtra("cutImagePath", cutImagePath);
        this.f50334n.setResult(-1, intent);
        this.f50334n.finish();
    }

    /* renamed from: fa */
    public final void m56169fa() {
        ArrayList<AlbumItem> arrayList;
        if (this.f50310B == 1 && (arrayList = this.f50338r) != null && !arrayList.isEmpty()) {
            Iterator<AlbumItem> it = this.f50338r.iterator();
            while (it.hasNext()) {
                boolean zIsUploadOriginal = it.next().isUploadOriginal();
                this.f50311C = zIsUploadOriginal;
                if (zIsUploadOriginal) {
                    break;
                }
            }
        }
        this.f50331k.setChecked(this.f50311C);
    }

    /* renamed from: ga */
    public final void m56170ga(View v11) {
        this.f50340t.showAsDropDown(v11, 0, 0);
        C6778g.m24682d().m24684b(this.f50340t);
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m56139j9(AlbumFragment albumFragment, Boolean bool) {
        albumFragment.getClass();
        if (bool.booleanValue()) {
            albumFragment.m56163Z9(albumFragment.f50320L);
        } else {
            C6518a.m23605j(albumFragment.getActivity(), C25727R.string.fz_permission_write_external_storage).m23623s();
            albumFragment.getActivity().finish();
        }
    }

    /* renamed from: T9 */
    public PopupWindow m56160T9(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.plugin_camera_image_file, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, (this.f50329i.getHeight() - this.f50333m.getHeight()) - this.f50329i.findViewById(C8207R.id.lyBottom).getHeight());
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.fileListView);
        listView.setAdapter((ListAdapter) new C15928t(context, this.f50337q));
        listView.setOnItemClickListener(new C14554g(popupWindow));
        viewInflate.findViewById(C8207R.id.pwFileView).setOnClickListener(new ViewOnClickListenerC14555h(popupWindow));
        popupWindow.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#77000000")));
        popupWindow.setFocusable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C14556i());
        return popupWindow;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f50323O.m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.group.ui.d
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AlbumFragment.m56139j9(this.f55780a, (Boolean) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 45055 && resultCode == -1) {
            int intExtra = data.getIntExtra("backType", 0);
            ArrayList arrayList = (ArrayList) data.getSerializableExtra("selectedImages");
            ArrayList arrayList2 = (ArrayList) data.getSerializableExtra("EditImages");
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    AlbumItem albumItem = (AlbumItem) it.next();
                    AlbumItem albumItem2 = new AlbumItem();
                    albumItem2.setTokenTime(System.currentTimeMillis());
                    albumItem2.setMediaPath(albumItem.getMediaPath());
                    this.f50336p.add(0, albumItem2);
                }
            }
            this.f50327g.notifyDataSetChanged();
            if (arrayList != null) {
                this.f50338r.clear();
                this.f50338r.addAll(arrayList);
                if (intExtra == 0) {
                    this.f50327g.notifyDataSetChanged();
                    this.f50341u = this.f50338r.size();
                    m56169fa();
                    m56157P9();
                    return;
                }
                if (intExtra == 1) {
                    m56167da();
                    return;
                }
                return;
            }
            if (intExtra == 1) {
                m56167da();
                return;
            }
            return;
        }
        if (requestCode == 65313) {
            if (resultCode == -1) {
                AlbumItem albumItem3 = new AlbumItem();
                albumItem3.setTokenTime(System.currentTimeMillis());
                albumItem3.setMediaPath(this.f50346z.getPath());
                albumItem3.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                ArrayList<AlbumItem> arrayList3 = this.f50336p;
                arrayList3.add(arrayList3.size() - 1, albumItem3);
                this.f50338r.add(albumItem3);
                this.f50341u++;
                m56157P9();
                m56156O9(albumItem3);
                m56166ca();
                return;
            }
            return;
        }
        if (requestCode == 203) {
            CropImage.ActivityResult activityResultM123342c = CropImage.m123342c(data);
            if (resultCode == -1) {
                m56168ea(activityResultM123342c.getUri().toString());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context activity) {
        super.onAttach(activity);
        this.f50334n = getActivity();
        this.f50339s = new Handler();
        this.f50335o = new C22758b(getContext());
        this.f50323O = new C38876c(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f50328h) {
            m56167da();
        } else if (v11 == this.f50332l) {
            m56165ba();
        } else if (v11 == this.f50333m.getTitleView()) {
            if (this.f50340t == null) {
                this.f50340t = m56160T9(this.f50334n);
            }
            if (this.f50340t.isShowing()) {
                this.f50340t.dismiss();
                this.f50333m.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            } else {
                this.f50333m.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
                m56170ga(this.f50333m);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f50329i = inflater.inflate(C8207R.layout.plugin_camera_album, (ViewGroup) null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f50310B = arguments.getInt(C41240a.f149738a, 0);
            this.f50313E = arguments.getBoolean(C41240a.f149741d, false);
            this.f50314F = arguments.getBoolean(C41240a.f149742e, true);
            this.f50315G = arguments.getInt(C41240a.f149743f, 1);
            this.f50317I = arguments.getInt(C41240a.f149745h, 1);
            this.f50316H = arguments.getInt(C41240a.f149744g, 1);
            this.f50318J = arguments.getInt(C41240a.f149746i, 1);
            this.f50319K = arguments.getString("from");
            this.f50320L = arguments.getInt(C41240a.f149752o, 0);
            this.f50321M = arguments.getInt(C41240a.f149756s, 1);
            this.f50322N = arguments.getLong(C41240a.f149759v, 209715200L);
        }
        initView(this.f50329i);
        View view = this.f50329i;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f50338r.clear();
        ArrayList<AlbumItem> arrayList = this.f50336p;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f50336p.clear();
        }
        List<AlbumBucket> list = this.f50337q;
        if (list != null && !list.isEmpty()) {
            this.f50337q.clear();
        }
        this.f50335o.m91288a();
        this.f50335o = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m56157P9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
