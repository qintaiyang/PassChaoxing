package com.chaoxing.mobile.clouddisk.recyclebin;

import ae.C0133a;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.p219ui.CloudDetailsActivity;
import com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment;
import com.chaoxing.mobile.clouddisk.recyclebin.edit.CloudRecycleBinBatchEditFragment;
import com.chaoxing.mobile.clouddisk.recyclebin.search.CloudRecycleBinSearchActivity;
import com.chaoxing.mobile.clouddisk.viewmodel.CloudRecycleBinViewModel;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.fanzhou.C25727R;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import jm.C35162b;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import p065ce.C3185a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudRecyclerBinFragment extends BaseFragment implements CToolbar.InterfaceC8173c, InterfaceC37621c, InterfaceC37623e, SwipeRecyclerView.InterfaceC32249g, View.OnClickListener {

    /* renamed from: t */
    public static final String f35070t = "params";

    /* renamed from: e */
    public CToolbar f35071e;

    /* renamed from: f */
    public MainSwipeRecyclerView f35072f;

    /* renamed from: g */
    public StiffSearchBar f35073g;

    /* renamed from: h */
    public LoadMoreFooter f35074h;

    /* renamed from: i */
    public View f35075i;

    /* renamed from: j */
    public View f35076j;

    /* renamed from: k */
    public LinearLayoutManager f35077k;

    /* renamed from: l */
    public CloudBatchEditAdapter f35078l;

    /* renamed from: m */
    public CloudRecycleBinViewModel f35079m;

    /* renamed from: n */
    public final Observer<Boolean> f35080n = new C10389f();

    /* renamed from: o */
    public final Observer<Boolean> f35081o = new C10390g();

    /* renamed from: p */
    public final Observer<CloudBaseResponse> f35082p = new C10391h();

    /* renamed from: q */
    public final Observer<List<CloudDiskFile1>> f35083q = new C10392i();

    /* renamed from: r */
    public final RecyclerView.OnScrollListener f35084r = new C10393j();

    /* renamed from: s */
    public final InterfaceC37626h f35085s = new C10384a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C10383a();
        private MirrorConfig mirror;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$Params$a */
        public class C10383a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.mirror = (MirrorConfig) in2.readParcelable(MirrorConfig.class.getClassLoader());
        }

        public MirrorConfig getMirror() {
            return this.mirror;
        }

        public Params setMirror(MirrorConfig mirror) {
            this.mirror = mirror;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.mirror, flags);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$a */
    public class C10384a implements InterfaceC37626h {

        /* renamed from: a */
        public final Paint f35086a = new Paint();

        public C10384a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            rightMenu.m154641a(m39624b(C8207R.string.common_reback, C8207R.color.public_swipe_menu_blue));
            rightMenu.m154641a(m39624b(C8207R.string.comment_delete, C8207R.color.public_swipe_menu_red));
        }

        /* renamed from: b */
        public final C37627i m39624b(@StringRes int menu, @ColorRes int color) {
            this.f35086a.setTextSize(C6514d.m23595d(CloudRecyclerBinFragment.this.getContext(), 16.0f));
            return new C37627i(CloudRecyclerBinFragment.this.getContext()).m154664m(CloudRecyclerBinFragment.this.getResources().getColor(color)).m154669r(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f35086a.measureText(CloudRecyclerBinFragment.this.getString(menu))) + C6514d.m23592a(CloudRecyclerBinFragment.this.getContext(), 24.0f))).m154666o(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$b */
    public class DialogInterfaceOnClickListenerC10385b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10385b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$c */
    public class DialogInterfaceOnClickListenerC10386c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10386c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudRecyclerBinFragment.this.m39609s9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$d */
    public class DialogInterfaceOnClickListenerC10387d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10387d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$e */
    public class DialogInterfaceOnClickListenerC10388e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35091a;

        public DialogInterfaceOnClickListenerC10388e(final CloudDiskFile1 val$cloudDiskFile1) {
            this.f35091a = val$cloudDiskFile1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudRecyclerBinFragment.this.m39610t9(this.f35091a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$f */
    public class C10389f implements Observer<Boolean> {
        public C10389f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (aBoolean == null) {
                CloudRecyclerBinFragment.this.f35072f.m90302K();
                return;
            }
            CloudRecyclerBinFragment.this.f35078l.notifyDataSetChanged();
            CloudRecyclerBinFragment.this.f35072f.m90303L(false, aBoolean.booleanValue());
            CloudRecyclerBinFragment.this.f35072f.stopScroll();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$g */
    public class C10390g implements Observer<Boolean> {
        public C10390g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (aBoolean == null || !aBoolean.booleanValue()) {
                CloudRecyclerBinFragment.this.f35075i.setVisibility(8);
            } else {
                CloudRecyclerBinFragment.this.f35075i.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$h */
    public class C10391h implements Observer<CloudBaseResponse> {
        public C10391h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudBaseResponse response) {
            if (response != null) {
                C6518a.m23606k(CloudRecyclerBinFragment.this.getContext(), response.getMsg()).m23623s();
                if (response.getResult()) {
                    CloudRecyclerBinFragment.this.m39611u9(true);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$i */
    public class C10392i implements Observer<List<CloudDiskFile1>> {
        public C10392i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<CloudDiskFile1> list) {
            if (list != null) {
                CloudRecyclerBinFragment.this.f35078l.m39252y(list);
                CloudRecyclerBinFragment.this.m39596B9();
                CloudRecyclerBinFragment.this.f35078l.notifyDataSetChanged();
                CloudRecyclerBinFragment.this.m39599I9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.CloudRecyclerBinFragment$j */
    public class C10393j extends RecyclerView.OnScrollListener {
        public C10393j() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            CloudRecyclerBinFragment.this.m39599I9();
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m39611u9(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m39596B9() {
        if (C33960f.m137131g(this.f35079m.m41315p())) {
            this.f35071e.getRightAction().setVisibility(8);
            this.f35076j.setVisibility(0);
        } else {
            this.f35076j.setVisibility(8);
            this.f35071e.getRightAction().setVisibility(0);
        }
    }

    /* renamed from: E9 */
    private void m39597E9() {
        this.f35071e.setTitle(C8207R.string.cloud_recycle_bin);
        this.f35071e.getRightAction().setActionIcon(this.f35071e.getIconMore());
        this.f35071e.getRightAction().setVisibility(8);
        this.f35071e.setOnActionClickListener(this);
    }

    /* renamed from: G9 */
    private void m39598G9(CloudDiskFile1 cloudDiskFile1) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getResources().getString(C8207R.string.cloud_delete));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC10387d());
        customerDialog.m24869N(getResources().getString(C25727R.string.delete), new DialogInterfaceOnClickListenerC10388e(cloudDiskFile1));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m39599I9() {
        if (this.f35074h == null) {
            return;
        }
        if (this.f35078l.getItemCount() == 0) {
            this.f35074h.m31681c();
            return;
        }
        if (this.f35072f.getAdapter() != null) {
            int itemCount = this.f35072f.getAdapter().getItemCount() - 1;
            int iFindLastVisibleItemPosition = this.f35077k.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - this.f35077k.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f35074h.m31681c();
            } else {
                this.f35074h.m31683e();
            }
        }
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m39600j9(CloudRecyclerBinFragment cloudRecyclerBinFragment, String str) {
        if (Objects.equals(str, cloudRecyclerBinFragment.getString(C8207R.string.common_batch_edit))) {
            cloudRecyclerBinFragment.m39621H9();
        } else if (Objects.equals(str, cloudRecyclerBinFragment.getString(C8207R.string.cloud_clear_recycle_bin))) {
            cloudRecyclerBinFragment.m39620F9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s9 */
    public void m39609s9() {
        this.f35079m.m41311l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t9 */
    public void m39610t9(CloudDiskFile1 cloudDiskFile1) {
        this.f35079m.m41312m(cloudDiskFile1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m39611u9(boolean refresh) {
        this.f35079m.m41317r(refresh);
    }

    /* renamed from: v9 */
    public static CloudRecyclerBinFragment m39612v9(Bundle args) {
        CloudRecyclerBinFragment cloudRecyclerBinFragment = new CloudRecyclerBinFragment();
        cloudRecyclerBinFragment.setArguments(args);
        return cloudRecyclerBinFragment;
    }

    /* renamed from: w9 */
    private void m39613w9() {
        this.f35079m.m41318s().observe(getViewLifecycleOwner(), this.f35083q);
        this.f35079m.m41319t().observe(getViewLifecycleOwner(), this.f35080n);
        this.f35079m.m41320u().observe(getViewLifecycleOwner(), this.f35081o);
        this.f35079m.m41321w().observe(getViewLifecycleOwner(), this.f35082p);
    }

    /* renamed from: z9 */
    private void m39616z9() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C8207R.string.common_batch_edit));
        arrayList.add(getString(C8207R.string.cloud_clear_recycle_bin));
        CToolbar cToolbar = this.f35071e;
        cToolbar.m31338d(cToolbar.getRightAction(), arrayList, new C3185a.c() { // from class: pf.a
            @Override // p065ce.C3185a.c
            /* renamed from: a */
            public final void mo5480a(String str) {
                CloudRecyclerBinFragment.m39600j9(this.f141947a, str);
            }
        });
    }

    /* renamed from: A9 */
    public final void m39617A9(CloudDiskFile1 cloudDiskFile1) {
        ArrayList arrayList = new ArrayList();
        int iIndexOf = 0;
        for (CloudDiskFile1 cloudDiskFile12 : this.f35079m.m41315p()) {
            if (C10355f0.m39466Y(cloudDiskFile12)) {
                TopicImage topicImage = new TopicImage();
                PreviewConfig previewConfig = new PreviewConfig();
                ImageObject imageObject = new ImageObject();
                previewConfig.setEdit(1);
                imageObject.setNeedLoadUrl(1);
                imageObject.setPreviewName(cloudDiskFile12.getName());
                imageObject.setObjectId(cloudDiskFile12.getObjectId());
                imageObject.setResId(cloudDiskFile12.getResid());
                topicImage.setImageObject(imageObject);
                previewConfig.setShowOpt(1);
                previewConfig.setJustShowOriginImg(1);
                topicImage.setConfig(previewConfig);
                topicImage.setImgUrl(cloudDiskFile12.getPreviewUrl());
                arrayList.add(topicImage);
                if (Objects.equals(cloudDiskFile1.getObjectId(), cloudDiskFile12.getObjectId())) {
                    iIndexOf = arrayList.indexOf(topicImage);
                }
            }
        }
        TopicImageViewerActivity.m60135G5(getContext(), arrayList, iIndexOf, true);
    }

    /* renamed from: C9 */
    public final void m39618C9(CloudDiskFile1 cloudDiskFile1) {
        this.f35079m.m41324z(cloudDiskFile1);
    }

    /* renamed from: D9 */
    public final void m39619D9() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.f35077k = linearLayoutManager;
        this.f35072f.setLayoutManager(linearLayoutManager);
        this.f35073g = new StiffSearchBar(getContext());
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f35074h = loadMoreFooter;
        loadMoreFooter.setContentColor(ContextCompat.getColor(getContext(), C8207R.color.color_f5f6f8));
        this.f35072f.m131438b(this.f35074h);
        this.f35072f.setLoadMoreView(this.f35074h);
        this.f35072f.setAutoLoadMore(true);
        this.f35074h.m31681c();
        this.f35073g.setOnClickListener(this);
        this.f35072f.setSwipeMenuCreator(this.f35085s);
        this.f35072f.addOnScrollListener(this.f35084r);
        this.f35072f.setOnItemClickListener(this);
        this.f35072f.setOnItemMenuClickListener(this);
        this.f35072f.setLoadMoreListener(this);
        this.f35074h.mo31679a(this);
        CloudBatchEditAdapter cloudBatchEditAdapter = new CloudBatchEditAdapter(getContext());
        this.f35078l = cloudBatchEditAdapter;
        cloudBatchEditAdapter.m39238L(false);
        this.f35072f.setAdapter(this.f35078l);
    }

    /* renamed from: F9 */
    public final void m39620F9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getResources().getString(C8207R.string.cloud_clear_tips));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC10385b());
        customerDialog.m24869N(getResources().getString(C8207R.string.cloud_clear), new DialogInterfaceOnClickListenerC10386c());
        customerDialog.show();
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        CloudDiskFile1 cloudDiskFile1M39243p = this.f35078l.m39243p(adapterPosition);
        if (cloudDiskFile1M39243p.isIsfile()) {
            m39614x9(cloudDiskFile1M39243p);
        }
    }

    @Override // m30.InterfaceC37623e
    /* renamed from: a7 */
    public void mo23861a7(C37625g menuBridge, int adapterPosition) {
        CloudDiskFile1 cloudDiskFile1M39243p = this.f35078l.m39243p(adapterPosition);
        if (menuBridge.m154651c() == 0) {
            m39618C9(cloudDiskFile1M39243p);
        } else if (menuBridge.m154651c() == 1) {
            m39598G9(cloudDiskFile1M39243p);
        }
        menuBridge.m154649a();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f35071e = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f35072f = (MainSwipeRecyclerView) view.findViewById(C8207R.id.rv_cloud);
        View viewFindViewById = view.findViewById(C8207R.id.loading_view);
        this.f35075i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.empty_tips);
        this.f35076j = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
    }

    /* renamed from: x9 */
    private void m39614x9(CloudDiskFile1 cloudDiskFile) {
        if (C26117w.m106852d(cloudDiskFile.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name())) {
            m39615y9(cloudDiskFile);
            return;
        }
        if (C10355f0.m39491l0(cloudDiskFile)) {
            new C21234p().m83857i(getContext(), this, (Resource) C0133a.m637b(cloudDiskFile.getExtinfo(), Resource.class));
        } else {
            if (C10355f0.m39466Y(cloudDiskFile)) {
                m39617A9(cloudDiskFile);
                return;
            }
            C35162b.m139550f();
            Intent intent = new Intent(getContext(), (Class<?>) CloudDetailsActivity.class);
            intent.putExtra("from", CloudDetailsActivity.f35513U);
            intent.putExtra("cloudFile", cloudDiskFile);
            startActivity(intent);
        }
    }

    /* renamed from: y9 */
    private void m39615y9(CloudDiskFile1 cloudDiskFile) {
        C22674c.m90872c(getContext(), cloudDiskFile.getName(), cloudDiskFile.getFilepath());
    }

    /* renamed from: H9 */
    public final void m39621H9() {
        if (getParentFragment() instanceof CloudRecycleBinHubFragment) {
            ((CloudRecycleBinHubFragment) getParentFragment()).m22179j9(CloudRecycleBinBatchEditFragment.m39637s9());
        }
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar toolbar, View actionView) {
        if (actionView == toolbar.getLeftAction()) {
            getActivity().onBackPressed();
        } else if (actionView == toolbar.getRightAction()) {
            m39616z9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m39597E9();
        m39619D9();
        m39613w9();
        m39611u9(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f35073g) {
            CloudRecycleBinSearchActivity.m39645n5(getContext());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        MirrorConfig mirror;
        Params params;
        super.onCreate(savedInstanceState);
        this.f35079m = (CloudRecycleBinViewModel) new ViewModelProvider(getActivity()).get(CloudRecycleBinViewModel.class);
        if (getArguments() != null && (params = (Params) getArguments().getParcelable("params")) != null) {
            mirror = params.getMirror();
            if (mirror == null) {
                mirror = new MirrorConfig();
            }
        } else {
            mirror = null;
        }
        this.f35079m.m41308A(mirror);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_cloud_recycle_bin, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
