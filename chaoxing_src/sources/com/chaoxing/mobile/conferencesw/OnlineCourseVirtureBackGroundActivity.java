package com.chaoxing.mobile.conferencesw;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.HorizontalListView;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.ImageType;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.bean.VirtureBgBean;
import com.chaoxing.mobile.conferencesw.view.MeetSurfaceViewContainer;
import com.chaoxing.mobile.conferencesw.viewmodel.OnlineCourseVirtureBgViewModel;
import com.chaoxing.mobile.group.widget.RoundProgressView;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33959e;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtc2.RtcEngine;
import io.agora.rtc2.video.SegmentationProperty;
import io.agora.rtc2.video.VideoCanvas;
import io.agora.rtc2.video.VirtualBackgroundSource;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p005a4.InterfaceC0070f;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;
import p1086xh.C41407b;
import p1144z3.AbstractC41861n;
import p1144z3.InterfaceC41863p;
import p1156zg.C41939h;
import p878q9.C39260c;
import p987uf.C40506e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OnlineCourseVirtureBackGroundActivity extends BaseActivity implements InterfaceC2930m, View.OnClickListener {

    /* renamed from: s */
    public static final int f37923s = 65314;

    /* renamed from: a */
    public MeetSurfaceViewContainer f37924a;

    /* renamed from: b */
    public RelativeLayout f37925b;

    /* renamed from: c */
    public RelativeLayout f37926c;

    /* renamed from: d */
    public LinearLayout f37927d;

    /* renamed from: e */
    public RelativeLayout f37928e;

    /* renamed from: f */
    public ImageView f37929f;

    /* renamed from: g */
    public HorizontalListView f37930g;

    /* renamed from: h */
    public ImageView f37931h;

    /* renamed from: i */
    public TextView f37932i;

    /* renamed from: j */
    public OnlineCourseVirtureBgViewModel f37933j;

    /* renamed from: k */
    public C11206k f37934k;

    /* renamed from: l */
    public boolean f37935l;

    /* renamed from: o */
    public TextureView f37938o;

    /* renamed from: q */
    public boolean f37940q;

    /* renamed from: m */
    public int f37936m = 2;

    /* renamed from: n */
    public RtcEngine f37937n = null;

    /* renamed from: p */
    public Handler f37939p = new Handler();

    /* renamed from: r */
    public C41407b.h f37941r = new C11200e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$a */
    public class C11196a implements Observer<InterfaceC2930m.a> {

        /* renamed from: a */
        public final /* synthetic */ int f37942a;

        /* renamed from: b */
        public final /* synthetic */ View f37943b;

        /* renamed from: c */
        public final /* synthetic */ int f37944c;

        /* renamed from: d */
        public final /* synthetic */ int f37945d;

        /* renamed from: e */
        public final /* synthetic */ int f37946e;

        public C11196a(final int val$rltopPaddingEnd, final View val$mainView, final int val$mainEnd, final int val$rltopPaddingTop, final int val$mainBottom) {
            this.f37942a = val$rltopPaddingEnd;
            this.f37943b = val$mainView;
            this.f37944c = val$mainEnd;
            this.f37945d = val$rltopPaddingTop;
            this.f37946e = val$mainBottom;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            if (OnlineCourseVirtureBackGroundActivity.this.getResources().getConfiguration().orientation != 2) {
                OnlineCourseVirtureBackGroundActivity.this.f37925b.setPadding(0, this.f37945d + insets.f2962a.top, 0, 0);
                View view = this.f37943b;
                view.setPadding(view.getPaddingStart(), this.f37943b.getPaddingTop(), this.f37944c, this.f37946e + insets.f2962a.bottom);
            } else {
                OnlineCourseVirtureBackGroundActivity.this.f37925b.setPadding(OnlineCourseVirtureBackGroundActivity.this.f37925b.getPaddingStart(), OnlineCourseVirtureBackGroundActivity.this.f37925b.getPaddingTop(), this.f37942a + insets.f2962a.right, OnlineCourseVirtureBackGroundActivity.this.f37925b.getPaddingBottom());
                View view2 = this.f37943b;
                int paddingStart = view2.getPaddingStart();
                int paddingTop = this.f37943b.getPaddingTop();
                int i11 = this.f37944c;
                view2.setPadding(paddingStart, paddingTop, insets.f2962a.right + i11, i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$b */
    public class C11197b implements Observer<List<VirtureBgBean>> {
        public C11197b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<VirtureBgBean> virtureBgBeans) {
            OnlineCourseVirtureBackGroundActivity.this.f37934k.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$c */
    public class C11198c extends IRtcEngineEventHandler {
        public C11198c() {
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onWarning(int warn) {
            super.onWarning(warn);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$d */
    public class C11199d implements Observer<TDataListNew<VirtureBgBean>> {
        public C11199d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataListNew<VirtureBgBean> data) {
            if (data == null || data.getResult() == 1) {
                return;
            }
            String errorMsg = data.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "获取虚拟背景失败";
            }
            C6518a.m23606k(OnlineCourseVirtureBackGroundActivity.this, errorMsg).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$e */
    public class C11200e implements C41407b.h {
        public C11200e() {
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: a */
        public void mo42912a(AlbumItem albumItem, String url) {
            List<VirtureBgBean> list;
            if (albumItem == null || (list = OnlineCourseVirtureBackGroundActivity.this.f37933j.f38914a) == null || list.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < list.size(); i11++) {
                VirtureBgBean virtureBgBean = list.get(i11);
                if (TextUtils.equals(albumItem.getMediaPath(), virtureBgBean.getPath()) && !TextUtils.isEmpty(virtureBgBean.getPath())) {
                    virtureBgBean.setUploadStatus(3);
                    virtureBgBean.setUrl(url);
                    virtureBgBean.setPath("");
                    OnlineCourseVirtureBackGroundActivity.this.m42897h5(AccountManager.m97946E().m97969F().getPuid(), virtureBgBean);
                    if (OnlineCourseVirtureBackGroundActivity.this.f37934k != null) {
                        OnlineCourseVirtureBackGroundActivity.this.f37934k.notifyDataSetChanged();
                    }
                }
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: b */
        public void mo42913b(AlbumItem albumItem) {
            List<VirtureBgBean> list;
            if (albumItem == null || (list = OnlineCourseVirtureBackGroundActivity.this.f37933j.f38914a) == null || list.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < list.size(); i11++) {
                VirtureBgBean virtureBgBean = list.get(i11);
                if (TextUtils.equals(albumItem.getMediaPath(), virtureBgBean.getPath()) && !TextUtils.isEmpty(virtureBgBean.getPath())) {
                    virtureBgBean.setUploadStatus(0);
                    virtureBgBean.setProcess(0);
                    if (OnlineCourseVirtureBackGroundActivity.this.f37934k != null) {
                        OnlineCourseVirtureBackGroundActivity.this.f37934k.notifyDataSetChanged();
                    }
                }
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: d */
        public void mo42915d(AlbumItem albumItem) {
            List<VirtureBgBean> list = OnlineCourseVirtureBackGroundActivity.this.f37933j.f38914a;
            if (list == null || list.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < list.size(); i11++) {
                VirtureBgBean virtureBgBean = list.get(i11);
                if (TextUtils.equals(albumItem.getMediaPath(), virtureBgBean.getPath()) && !TextUtils.isEmpty(virtureBgBean.getPath())) {
                    virtureBgBean.setUploadStatus(2);
                    if (OnlineCourseVirtureBackGroundActivity.this.f37934k != null) {
                        OnlineCourseVirtureBackGroundActivity.this.f37934k.notifyDataSetChanged();
                    }
                }
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: e */
        public void mo42916e(AlbumItem albumItem, long bytes, long total) {
            List<VirtureBgBean> list;
            if (albumItem == null || (list = OnlineCourseVirtureBackGroundActivity.this.f37933j.f38914a) == null || list.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < list.size(); i11++) {
                VirtureBgBean virtureBgBean = list.get(i11);
                if (TextUtils.equals(albumItem.getMediaPath(), virtureBgBean.getPath()) && !TextUtils.isEmpty(virtureBgBean.getPath())) {
                    int i12 = (int) (((bytes * 1.0d) / total) * 100.0d);
                    if (i12 == albumItem.getProgress()) {
                        return;
                    }
                    virtureBgBean.setProcess(i12);
                    virtureBgBean.setUploadStatus(1);
                    if (OnlineCourseVirtureBackGroundActivity.this.f37934k != null) {
                        OnlineCourseVirtureBackGroundActivity.this.f37934k.notifyDataSetChanged();
                    }
                }
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: c */
        public void mo42914c(AlbumItem albumItem) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$f */
    public class C11201f implements Observer<TData<String>> {
        public C11201f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data == null || data.getResult() == 1) {
                return;
            }
            if (data.getResult() == -1 || data.getResult() == -2) {
                String errorMsg = data.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    return;
                }
                C6518a.m23606k(OnlineCourseVirtureBackGroundActivity.this, errorMsg).m23623s();
                return;
            }
            String errorMsg2 = data.getErrorMsg();
            if (!TextUtils.isEmpty(errorMsg2)) {
                C6518a.m23606k(OnlineCourseVirtureBackGroundActivity.this, errorMsg2).m23623s();
            }
            C6335d.m22919d().mo22909i("VirtureBackGround", "------addVirtualBg----errorMsg===" + errorMsg2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$g */
    public class C11202g implements Observer<TData<String>> {
        public C11202g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data == null) {
                data = new TData<>();
            }
            if (data.getResult() == 0) {
                String errorMsg = data.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = "删除失败";
                }
                C6518a.m23606k(OnlineCourseVirtureBackGroundActivity.this, errorMsg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$h */
    public class C11203h extends AbstractC41861n<File> {

        /* renamed from: d */
        public final /* synthetic */ VirtureBgBean f37954d;

        /* renamed from: e */
        public final /* synthetic */ C11205j f37955e;

        /* renamed from: f */
        public final /* synthetic */ File f37956f;

        /* renamed from: g */
        public final /* synthetic */ String f37957g;

        public C11203h(final VirtureBgBean val$bgBean, final C11205j val$holder, final File val$destFile, final String val$path) {
            this.f37954d = val$bgBean;
            this.f37955e = val$holder;
            this.f37956f = val$destFile;
            this.f37957g = val$path;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull File resource, @Nullable InterfaceC0070f<? super File> transition) throws Throwable {
            if (!C26119y.m106919e0(OnlineCourseVirtureBackGroundActivity.this) && Objects.equals(this.f37954d, this.f37955e.f37970j)) {
                this.f37955e.f37963c.setVisibility(8);
                if (resource == null || !resource.exists() || !resource.isFile()) {
                    this.f37955e.f37961a.setImageResource(C8207R.drawable.bg_img_default_online_course);
                    return;
                }
                C33959e.m137120a(resource, this.f37956f);
                if (TextUtils.equals(OnlineCourseVirtureBackGroundActivity.this.f37933j.m43854f(), this.f37957g)) {
                    OnlineCourseVirtureBackGroundActivity.this.m42908z5(true, this.f37957g);
                }
                OnlineCourseVirtureBackGroundActivity onlineCourseVirtureBackGroundActivity = OnlineCourseVirtureBackGroundActivity.this;
                String str = this.f37957g;
                RoundedImageView roundedImageView = this.f37955e.f37961a;
                int i11 = C8207R.drawable.bg_img_default_online_course;
                C26119y.m106944r(onlineCourseVirtureBackGroundActivity, str, roundedImageView, i11, i11);
            }
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            super.mo5114o(errorDrawable);
            this.f37955e.f37963c.setVisibility(8);
            this.f37955e.f37961a.setImageResource(C8207R.drawable.bg_img_default_online_course);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$i */
    public class C11204i implements InterfaceC5575g<File> {

        /* renamed from: a */
        public final /* synthetic */ String f37959a;

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(File resource, Object model, InterfaceC41863p<File> target, DataSource dataSource, boolean isFirstResource) {
            return false;
        }

        public C11204i(final String val$url) {
            this.f37959a = val$url;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p<File> target, boolean isFirstResource) {
            C6335d.m22919d().m23008u().mo22909i("OnlineCourseVirture", "----onLoadFailed---url==" + this.f37959a + "-----" + e11.toString());
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$j */
    public class C11205j {

        /* renamed from: a */
        public RoundedImageView f37961a;

        /* renamed from: b */
        public RelativeLayout f37962b;

        /* renamed from: c */
        public ProgressBar f37963c;

        /* renamed from: d */
        public ImageView f37964d;

        /* renamed from: e */
        public ImageView f37965e;

        /* renamed from: f */
        public RelativeLayout f37966f;

        /* renamed from: g */
        public RelativeLayout f37967g;

        /* renamed from: h */
        public TextView f37968h;

        /* renamed from: i */
        public RelativeLayout f37969i;

        /* renamed from: j */
        public VirtureBgBean f37970j;

        /* renamed from: k */
        public View f37971k;

        /* renamed from: l */
        public RoundProgressView f37972l;

        /* renamed from: m */
        public ImageView f37973m;

        /* renamed from: n */
        public ViewGroup f37974n;

        public C11205j() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$k */
    public class C11206k extends BaseAdapter {

        /* renamed from: a */
        public List<VirtureBgBean> f37976a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$k$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ boolean f37978a;

            /* renamed from: b */
            public final /* synthetic */ VirtureBgBean f37979b;

            public a(final boolean val$isAdd, final VirtureBgBean val$bgBean) {
                this.f37978a = val$isAdd;
                this.f37979b = val$bgBean;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (this.f37978a) {
                    OnlineCourseVirtureBackGroundActivity.this.m42898i5();
                    NBSActionInstrumentation.onClickEventExit();
                } else {
                    OnlineCourseVirtureBackGroundActivity.this.m42905v5(this.f37979b);
                    NBSActionInstrumentation.onClickEventExit();
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity$k$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ VirtureBgBean f37981a;

            public b(final VirtureBgBean val$bgBean) {
                this.f37981a = val$bgBean;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                OnlineCourseVirtureBackGroundActivity.this.m42899j5(this.f37981a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            C11205j c11205j;
            if (convertView == null) {
                convertView = LayoutInflater.from(OnlineCourseVirtureBackGroundActivity.this).inflate(C8207R.layout.online_course_virture_bg_layout_item, parent, false);
                c11205j = OnlineCourseVirtureBackGroundActivity.this.new C11205j();
                c11205j.f37961a = (RoundedImageView) convertView.findViewById(C8207R.id.roundImage);
                c11205j.f37962b = (RelativeLayout) convertView.findViewById(C8207R.id.rl_image);
                c11205j.f37963c = (ProgressBar) convertView.findViewById(C8207R.id.process_bar);
                c11205j.f37964d = (ImageView) convertView.findViewById(C8207R.id.ivAdd);
                c11205j.f37965e = (ImageView) convertView.findViewById(C8207R.id.ivNone);
                c11205j.f37966f = (RelativeLayout) convertView.findViewById(C8207R.id.rlDel);
                c11205j.f37967g = (RelativeLayout) convertView.findViewById(C8207R.id.rt_name);
                c11205j.f37968h = (TextView) convertView.findViewById(C8207R.id.tvBgName);
                c11205j.f37969i = (RelativeLayout) convertView.findViewById(C8207R.id.roundImageBoder);
                c11205j.f37971k = convertView.findViewById(C8207R.id.viewCover);
                c11205j.f37972l = (RoundProgressView) convertView.findViewById(C8207R.id.progressView);
                c11205j.f37973m = (ImageView) convertView.findViewById(C8207R.id.iv_error);
                c11205j.f37974n = (ViewGroup) convertView.findViewById(C8207R.id.item);
                convertView.setTag(c11205j);
            } else {
                c11205j = (C11205j) convertView.getTag();
            }
            VirtureBgBean virtureBgBean = this.f37976a.get(position);
            boolean zEquals = TextUtils.equals(virtureBgBean.getName(), "空白");
            boolean zEquals2 = TextUtils.equals(virtureBgBean.getName(), "添加");
            c11205j.f37970j = virtureBgBean;
            if (virtureBgBean.getOption() == 0) {
                c11205j.f37966f.setVisibility(8);
            } else {
                c11205j.f37966f.setVisibility(0);
            }
            if (virtureBgBean.getUploadStatus() == 2) {
                c11205j.f37973m.setVisibility(0);
            } else {
                c11205j.f37973m.setVisibility(8);
            }
            if (virtureBgBean.getUploadStatus() == 1) {
                c11205j.f37972l.setProgress(virtureBgBean.getProcess());
                c11205j.f37972l.setVisibility(0);
            } else {
                c11205j.f37972l.setVisibility(8);
            }
            if (virtureBgBean.getUploadStatus() == 1 || virtureBgBean.getUploadStatus() == 2) {
                c11205j.f37971k.setVisibility(0);
            } else {
                c11205j.f37971k.setVisibility(8);
            }
            String url = virtureBgBean.getUrl();
            if (!TextUtils.isEmpty(virtureBgBean.getUrl()) && virtureBgBean.getUrl().startsWith("http")) {
                url = C3030c.m4697f(virtureBgBean.getUrl());
            }
            if (zEquals2 || !TextUtils.equals(OnlineCourseVirtureBackGroundActivity.this.f37933j.m43854f(), url)) {
                c11205j.f37969i.setVisibility(8);
            } else {
                c11205j.f37969i.setVisibility(0);
            }
            if (TextUtils.isEmpty(virtureBgBean.getName()) || zEquals2 || zEquals) {
                c11205j.f37968h.setText("");
                c11205j.f37967g.setVisibility(8);
            } else {
                c11205j.f37968h.setText(virtureBgBean.getName());
                c11205j.f37967g.setVisibility(0);
            }
            if (zEquals2) {
                c11205j.f37964d.setVisibility(0);
            } else {
                c11205j.f37964d.setVisibility(8);
            }
            if (zEquals) {
                c11205j.f37965e.setVisibility(0);
            } else {
                c11205j.f37965e.setVisibility(8);
            }
            c11205j.f37974n.setOnClickListener(new a(zEquals2, virtureBgBean));
            c11205j.f37966f.setOnClickListener(new b(virtureBgBean));
            c11205j.f37963c.setVisibility(8);
            if (!zEquals2 && !zEquals) {
                OnlineCourseVirtureBackGroundActivity.this.m42903t5(virtureBgBean, c11205j);
                return convertView;
            }
            if (TextUtils.isEmpty(OnlineCourseVirtureBackGroundActivity.this.f37933j.m43854f())) {
                OnlineCourseVirtureBackGroundActivity.this.m42908z5(false, "");
            }
            c11205j.f37961a.setImageResource(C8207R.drawable.bg_img_default);
            return convertView;
        }

        public C11206k(List<VirtureBgBean> list) {
            this.f37976a = list;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VirtureBgBean getItem(int position) {
            List<VirtureBgBean> list = this.f37976a;
            if (list == null) {
                return null;
            }
            return list.get(position);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<VirtureBgBean> list = this.f37976a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m42887W4(OnlineCourseVirtureBackGroundActivity onlineCourseVirtureBackGroundActivity, String str, boolean z11) {
        onlineCourseVirtureBackGroundActivity.f37933j.m43857i(str);
        RtcEngine rtcEngine = onlineCourseVirtureBackGroundActivity.f37937n;
        if (rtcEngine != null) {
            rtcEngine.enableVirtualBackground(z11, new VirtualBackgroundSource(2, 0, "", 0), new SegmentationProperty());
        } else {
            LessonOnlineManager.m41732W3(onlineCourseVirtureBackGroundActivity).m41972S8(z11, new VirtualBackgroundSource(2, 0, "", 0));
        }
    }

    private void initData() {
        this.f37933j.m43853e(AccountManager.m97946E().m97969F().getPuid()).observe(this, new C11199d());
    }

    private void initView() {
        this.f37924a = (MeetSurfaceViewContainer) findViewById(C8207R.id.rl_surface);
        this.f37925b = (RelativeLayout) findViewById(C8207R.id.rl_top);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_back);
        this.f37931h = imageView;
        imageView.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tv_right);
        this.f37932i = textView;
        textView.setVisibility(8);
        this.f37932i.setOnClickListener(this);
        this.f37926c = (RelativeLayout) findViewById(C8207R.id.rl_title);
        this.f37928e = (RelativeLayout) findViewById(C8207R.id.rl_check);
        this.f37927d = (LinearLayout) findViewById(C8207R.id.ll_check);
        this.f37929f = (ImageView) findViewById(C8207R.id.ivCheck);
        this.f37927d.setOnClickListener(this);
        this.f37930g = (HorizontalListView) findViewById(C8207R.id.listView);
    }

    /* renamed from: l5 */
    private void m42894l5() {
        C11206k c11206k = new C11206k(this.f37933j.f38914a);
        this.f37934k = c11206k;
        this.f37930g.setAdapter((ListAdapter) c11206k);
    }

    /* renamed from: w5 */
    private void m42895w5() {
        ViewGroup viewGroup;
        RtcEngine rtcEngine = this.f37937n;
        if (rtcEngine != null) {
            rtcEngine.setupLocalVideo(new VideoCanvas(null, 2, C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid())));
            this.f37937n.stopPreview();
            this.f37937n.disableVideo();
            RtcEngine.destroy();
            this.f37937n = null;
            return;
        }
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B == null || (viewGroup = userStatusDataM43568B.mView) == null || viewGroup.getChildAt(0) == null) {
            return;
        }
        LessonOnlineManager.m41732W3(this).m42082f7(true, userStatusDataM43568B.mView.getChildAt(0), userStatusDataM43568B.mUid);
    }

    /* renamed from: h5 */
    public void m42897h5(String puid, VirtureBgBean item) {
        this.f37933j.m43851c(puid, item).observe(this, new C11201f());
    }

    /* renamed from: q5 */
    public final void m42901q5() {
        String strM91367f = C22775j0.m91367f(this, LessonOnlineManager.f37160r2 + "_" + AccountManager.m97946E().m97969F().getPuid(), "");
        this.f37936m = C22775j0.m91364c(this, LessonOnlineManager.f37161s2 + "_" + AccountManager.m97946E().m97969F().getPuid(), 1);
        m42908z5(true, strM91367f);
        m42907y5();
    }

    /* renamed from: u5 */
    public final void m42904u5() {
        this.f37933j.f38918e.observe(this, new C11197b());
    }

    /* renamed from: v5 */
    public void m42905v5(VirtureBgBean virtureBgBean) {
        if (virtureBgBean != null) {
            if (TextUtils.equals(virtureBgBean.getName(), "空白")) {
                this.f37933j.m43857i("");
            } else {
                if (TextUtils.equals(virtureBgBean.getName(), "添加")) {
                    return;
                }
                if (virtureBgBean.getUploadStatus() == 2) {
                    if (!TextUtils.isEmpty(virtureBgBean.getUrl())) {
                        m42897h5(AccountManager.m97946E().m97969F().getPuid(), virtureBgBean);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    AlbumItem albumItem = new AlbumItem();
                    albumItem.setMediaPath(virtureBgBean.getPath());
                    albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                    albumItem.setUploadOriginal(true);
                    arrayList.add(albumItem);
                    m42896g5(arrayList);
                    return;
                }
                String path = virtureBgBean.getPath();
                if (!TextUtils.isEmpty(virtureBgBean.getUrl()) && virtureBgBean.getUrl().startsWith("http")) {
                    path = C3030c.m4697f(virtureBgBean.getUrl());
                }
                if (TextUtils.equals(this.f37933j.m43854f(), path)) {
                    return;
                } else {
                    this.f37933j.m43857i(path);
                }
            }
            this.f37934k.notifyDataSetChanged();
        }
    }

    /* renamed from: x5 */
    public final void m42906x5() {
        RtcEngine rtcEngine = this.f37937n;
        if (rtcEngine != null) {
            rtcEngine.setLocalRenderMode(2, this.f37936m);
        } else {
            LessonOnlineManager.m41732W3(this).m41892I8(2, this.f37936m);
        }
    }

    /* renamed from: y5 */
    public final void m42907y5() {
        if (this.f37936m == 2) {
            this.f37929f.setImageResource(C8207R.drawable.ic_course_online_virture_bg_uncheck);
        } else {
            this.f37929f.setImageResource(C8207R.drawable.ic_course_online_virture_bg_check);
        }
        m42906x5();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m42885T4(OnlineCourseVirtureBackGroundActivity onlineCourseVirtureBackGroundActivity, List list, Boolean bool) {
        onlineCourseVirtureBackGroundActivity.getClass();
        if (bool == Boolean.TRUE) {
            ArrayList arrayList = new ArrayList();
            List<VirtureBgBean> list2 = onlineCourseVirtureBackGroundActivity.f37933j.f38914a;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str) && new File(str).isFile()) {
                    VirtureBgBean virtureBgBean = new VirtureBgBean();
                    virtureBgBean.setOption(1);
                    virtureBgBean.setPath(str);
                    virtureBgBean.setUrl("");
                    if (list2 != null) {
                        arrayList2.add(virtureBgBean);
                        AlbumItem albumItem = new AlbumItem();
                        albumItem.setMediaPath(str);
                        albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                        albumItem.setUploadOriginal(true);
                        arrayList.add(albumItem);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                onlineCourseVirtureBackGroundActivity.f37933j.m43855g();
                onlineCourseVirtureBackGroundActivity.f37933j.f38914a.addAll(arrayList2);
                onlineCourseVirtureBackGroundActivity.f37933j.m43850b();
                onlineCourseVirtureBackGroundActivity.m42896g5(arrayList);
            }
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m42886U4(final OnlineCourseVirtureBackGroundActivity onlineCourseVirtureBackGroundActivity, List list) {
        onlineCourseVirtureBackGroundActivity.getClass();
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UriFile uriFile = (UriFile) it.next();
            if (uriFile.getUri() != null && !C39260c.m159722o(C39260c.m159710c(uriFile.getName()))) {
                String strConcat = C3030c.m4700i(uriFile.getUri().getPath()).concat(C19747o.f72588d);
                if (!TextUtils.isEmpty(strConcat)) {
                    arrayList.add(uriFile.getUri());
                    arrayList2.add(strConcat);
                }
            }
        }
        C40506e.m164892a(onlineCourseVirtureBackGroundActivity, arrayList, arrayList2).observe(onlineCourseVirtureBackGroundActivity, new Observer() { // from class: com.chaoxing.mobile.conferencesw.g1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OnlineCourseVirtureBackGroundActivity.m42885T4(this.f38203a, arrayList2, (Boolean) obj);
            }
        });
    }

    private void setSystemUI() {
        mo4116Z1(getWindow().getDecorView());
        int paddingTop = this.f37925b.getPaddingTop();
        int paddingEnd = this.f37925b.getPaddingEnd();
        View viewFindViewById = findViewById(C8207R.id.main);
        int paddingBottom = viewFindViewById.getPaddingBottom();
        int paddingEnd2 = viewFindViewById.getPaddingEnd();
        this.f37928e.getPaddingBottom();
        this.f37928e.getPaddingEnd();
        mo4115L0().observe(this, new C11196a(paddingEnd, viewFindViewById, paddingEnd2, paddingTop, paddingBottom));
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g5 */
    public final void m42896g5(List<AlbumItem> albumItems) {
        C41407b.m167696l().m167706s(albumItems, this.f37941r);
    }

    /* renamed from: i5 */
    public void m42898i5() {
        AlbumSelector.m27593c().m27601d(0).m27599b(ImageType.jpeg, ImageType.png).m27604g(1).m27605h(true).m27609l(this, 65314);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: j5 */
    public final void m42899j5(VirtureBgBean bgBean) {
        if (bgBean.getUploadStatus() == 2) {
            this.f37933j.m43856h(bgBean);
            this.f37934k.notifyDataSetChanged();
        } else {
            this.f37933j.m43852d(bgBean).observe(this, new C11202g());
        }
    }

    /* renamed from: n5 */
    public final void m42900n5() {
        if (!AccountManager.m97946E().m98013d0()) {
            finish();
            return;
        }
        if (LessonOnlineManager.m41732W3(getApplicationContext()).m41872G4() != LessonOnlineManager.f37141Y1) {
            C6518a.m23606k(this, "课堂暂不支持").m23623s();
            finish();
            return;
        }
        this.f37938o = RtcEngine.CreateTextureView(getApplicationContext());
        ViewGroup relativeLayout = new RelativeLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.addView(this.f37938o);
        this.f37924a.m43766a(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        if (LessonOnlineManager.m41732W3(getApplicationContext()).m42105i3() == null) {
            try {
                RtcEngine rtcEngineCreate = RtcEngine.create(getApplicationContext(), "70ab64cac53c4be1bddd00adb23d5608", new C11198c());
                this.f37937n = rtcEngineCreate;
                rtcEngineCreate.disableAudio();
                this.f37937n.enableVideo();
                this.f37937n.setBeautyEffectOptions(true, C11313k.f38363t);
                this.f37937n.setupLocalVideo(new VideoCanvas(this.f37938o, 2, C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid())));
                this.f37937n.startPreview();
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                C6518a.m23606k(this, "初始化失败").m23623s();
                finish();
                return;
            }
        }
        LessonOnlineManager.m41732W3(this).m42082f7(true, this.f37938o, C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid()));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        AlbumResult albumResultM27595e;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65314 && resultCode == -1 && (albumResultM27595e = AlbumSelector.m27595e(data)) != null && albumResultM27595e.getSelectedList() != null) {
            UriFile.factory().mo22841d().mo22829b(this, albumResultM27595e.getSelectedList()).observe(this, new Observer() { // from class: com.chaoxing.mobile.conferencesw.f1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    OnlineCourseVirtureBackGroundActivity.m42886U4(this.f38200a, (List) obj);
                }
            });
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f37931h) {
            finish();
        } else if (v11 == this.f37932i) {
            C22775j0.m91371j(this, LessonOnlineManager.f37160r2 + "_" + AccountManager.m97946E().m97969F().getPuid(), this.f37933j.m43854f());
            finish();
        } else if (v11 == this.f37927d) {
            this.f37936m = 3 - this.f37936m;
            m42907y5();
            C22775j0.m91369h(this, LessonOnlineManager.f37161s2 + "_" + AccountManager.m97946E().m97969F().getPuid(), this.f37936m);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f37933j = (OnlineCourseVirtureBgViewModel) new ViewModelProvider(this).get(OnlineCourseVirtureBgViewModel.class);
        setContentView(C8207R.layout.online_course_virture_bg_layout);
        m42902s5();
        initView();
        m42900n5();
        m42894l5();
        initData();
        m42904u5();
        setSystemUI();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C22775j0.m91371j(this, LessonOnlineManager.f37160r2 + "_" + AccountManager.m97946E().m97969F().getPuid(), this.f37933j.m43854f());
        m42895w5();
        m42906x5();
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
        if (!this.f37940q) {
            m42901q5();
            this.f37940q = true;
        }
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

    /* renamed from: s5 */
    public final void m42902s5() {
        getWindow().addFlags(6815872);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
    }

    /* renamed from: t5 */
    public final void m42903t5(VirtureBgBean bgBean, C11205j holder) {
        C11205j c11205j;
        String url = bgBean.getUrl();
        String path = bgBean.getPath();
        holder.f37961a.setImageResource(C8207R.drawable.bg_img_default_online_course);
        holder.f37963c.setVisibility(0);
        if (url.startsWith("http")) {
            String strM4697f = C3030c.m4697f(url);
            File file = new File(strM4697f);
            if (file.isFile()) {
                if (TextUtils.equals(this.f37933j.m43854f(), strM4697f)) {
                    m42908z5(true, strM4697f);
                }
                holder.f37963c.setVisibility(8);
                RoundedImageView roundedImageView = holder.f37961a;
                int i11 = C8207R.drawable.bg_img_default_online_course;
                C26119y.m106944r(this, url, roundedImageView, i11, i11);
                return;
            }
            try {
                c11205j = holder;
                try {
                    ComponentCallbacks2C5403c.m17357H(this).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16003c).mo18336x0(C8207R.drawable.bg_img_default_online_course).mo18257A(C8207R.drawable.bg_img_default_online_course).mo18337y(C8207R.drawable.bg_img_default_online_course)).mo17594v().load(url).mo17550o1(new C11204i(url)).m17544j1(new C11203h(bgBean, c11205j, file, strM4697f));
                } catch (Exception e11) {
                    e = e11;
                    e.printStackTrace();
                    c11205j.f37963c.setVisibility(8);
                }
            } catch (Exception e12) {
                e = e12;
                c11205j = holder;
            }
        } else {
            holder.f37963c.setVisibility(8);
            if (!TextUtils.isEmpty(path) && new File(path).isFile()) {
                if (TextUtils.equals(this.f37933j.m43854f(), path)) {
                    m42908z5(true, path);
                }
                RoundedImageView roundedImageView2 = holder.f37961a;
                int i12 = C8207R.drawable.bg_img_default_online_course;
                C26119y.m106944r(this, path, roundedImageView2, i12, i12);
            }
        }
    }

    /* renamed from: z5 */
    public final void m42908z5(final boolean enabled, final String path) {
        if (TextUtils.isEmpty(path)) {
            this.f37939p.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.e1
                @Override // java.lang.Runnable
                public final void run() {
                    OnlineCourseVirtureBackGroundActivity.m42887W4(this.f38196a, path, enabled);
                }
            });
            return;
        }
        if (new File(path).isFile()) {
            this.f37933j.m43857i(path);
            RtcEngine rtcEngine = this.f37937n;
            if (rtcEngine != null) {
                rtcEngine.enableVirtualBackground(enabled, new VirtualBackgroundSource(2, 0, path, 0), new SegmentationProperty());
            } else {
                LessonOnlineManager.m41732W3(this).m41972S8(enabled, new VirtualBackgroundSource(2, 0, path, 0));
            }
        }
    }
}
