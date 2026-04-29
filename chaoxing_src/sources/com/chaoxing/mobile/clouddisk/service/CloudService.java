package com.chaoxing.mobile.clouddisk.service;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.C0264s;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chaoxing.library.app.InterfaceC8109j;
import com.chaoxing.library.data.DataSelector;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.p219ui.CloudCategoryListActivity;
import com.chaoxing.mobile.clouddisk.p219ui.CloudDetailsActivity;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFileListActivity;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.statistic.YunPanAnalysis;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import java.util.ArrayList;
import java.util.List;
import p1063wv.C41240a;
import p741lf.C37455d;
import p930rr.C39602a;
import p930rr.InterfaceC39606e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Route(path = C39602a.f143762b)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudService implements ICloudDiskService {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudService$a */
    public class C10407a implements InterfaceC8109j {

        /* renamed from: a */
        public final /* synthetic */ Intent f35203a;

        public C10407a(final Intent val$intent) {
            this.f35203a = val$intent;
        }

        @Override // com.chaoxing.library.app.InterfaceC8109j
        /* renamed from: a */
        public Intent mo31061a() {
            return this.f35203a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudService$b */
    public class C10408b implements InterfaceC8109j {

        /* renamed from: a */
        public final /* synthetic */ Intent f35205a;

        public C10408b(final Intent val$intent) {
            this.f35205a = val$intent;
        }

        @Override // com.chaoxing.library.app.InterfaceC8109j
        /* renamed from: a */
        public Intent mo31061a() {
            return this.f35205a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudService$c */
    public class C10409c implements InterfaceC8109j {

        /* renamed from: a */
        public final /* synthetic */ Intent f35207a;

        public C10409c(final Intent val$intent) {
            this.f35207a = val$intent;
        }

        @Override // com.chaoxing.library.app.InterfaceC8109j
        /* renamed from: a */
        public Intent mo31061a() {
            return this.f35207a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudService$d */
    public class C10410d implements InterfaceC8109j {

        /* renamed from: a */
        public final /* synthetic */ Intent f35209a;

        public C10410d(final Intent val$intent) {
            this.f35209a = val$intent;
        }

        @Override // com.chaoxing.library.app.InterfaceC8109j
        /* renamed from: a */
        public Intent mo31061a() {
            return this.f35209a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.service.CloudService$e */
    public class C10411e implements InterfaceC8109j {

        /* renamed from: a */
        public final /* synthetic */ Intent f35211a;

        public C10411e(final Intent val$intentCategory) {
            this.f35211a = val$intentCategory;
        }

        @Override // com.chaoxing.library.app.InterfaceC8109j
        /* renamed from: a */
        public Intent mo31061a() {
            return this.f35211a;
        }
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: b */
    public void mo39759b(Context context, CloudParams params) {
        Intent intent = new Intent(context, (Class<?>) CloudFileListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", 0);
        bundle.putInt("folderEnable", params.getFolderEnable());
        bundle.putInt("titleClickAble", params.getTitleClickAble());
        bundle.putString("title", params.getTitle());
        bundle.putInt(CloudFragment.f35806r1, params.getCloudType());
        bundle.putString("fid", params.getFid());
        bundle.putParcelable("mirrorConfig", new MirrorConfig(params.getFid(), params.getIsMirror(), params.getMirrorConfig()));
        bundle.putStringArrayList(ResourceSelectorFragment.f79084W, new ArrayList<>());
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: c */
    public void mo39760c(Context context, CloudParams params) {
        Intent intent = new Intent(context, (Class<?>) CloudFileListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", 0);
        bundle.putInt("folderEnable", params.getFolderEnable());
        bundle.putInt("titleClickAble", params.getTitleClickAble());
        bundle.putParcelable("folder", params.getCloudDiskFile());
        bundle.putParcelable("mirrorConfig", new MirrorConfig(params.getFid(), params.getIsMirror(), params.getMirrorConfig()));
        bundle.putInt(CloudFragment.f35806r1, params.getCloudType());
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: d */
    public InterfaceC39606e mo39761d() {
        return new C37455d();
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: h */
    public Intent mo39764h(Context context, CloudParams params) {
        Intent intent = new Intent(context, (Class<?>) CloudDetailsActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", params.getFrom());
        bundle.putParcelable("cloudFile", params.getCloudDiskFile());
        intent.putExtras(bundle);
        return intent;
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: k */
    public LiveData<List<Object>> mo39766k(Context context, CloudSelectRules selectRules) {
        if (!(context instanceof AppCompatActivity)) {
            return null;
        }
        DataSelector dataSelectorM31248O = DataSelector.m31248O((AppCompatActivity) context, Object.class);
        Intent intent = new Intent(context, (Class<?>) CloudCategoryListActivity.class);
        intent.putExtra("editMode", 1);
        intent.putExtra("type", selectRules.getFilterType());
        intent.putExtra("folderEnable", selectRules.getFolderEnable());
        intent.putExtra("titleClickAble", selectRules.getTitleClickAble());
        intent.putExtra("cutImage", selectRules.getCutImage());
        intent.putExtra(C41240a.f149743f, selectRules.getAspectX());
        intent.putExtra(C41240a.f149744g, selectRules.getAspectY());
        intent.putExtra("mirrorConfig", new MirrorConfig(selectRules.getFid(), selectRules.getIsMirror(), selectRules.getMirrorConfig()));
        return dataSelectorM31248O.m31263F(new C10411e(intent)).m31265H(selectRules).m31283w();
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: m */
    public void mo39768m(Context context, CloudParams params) {
        Intent intent = new Intent(context, (Class<?>) CloudFileListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", 0);
        bundle.putParcelable("folder", params.getFolder());
        bundle.putInt("folderEnable", params.getFolderEnable());
        bundle.putInt("titleClickAble", params.getTitleClickAble());
        bundle.putInt("comeFrom", params.getFrom());
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: o */
    public final void m39770o(Context context, CloudParams params) {
        Intent intent = new Intent(context, (Class<?>) CloudDetailsActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("cloudFile", params.getCloudDiskFile());
        bundle.putInt("forbidDownload", params.getForbidDownload());
        bundle.putInt("canStartClass", params.getCanStartClass());
        bundle.putString("requestMap", C0133a.m642g(params.getRequestParams()));
        if (params.getAnalysisObject() instanceof YunPanAnalysis) {
            bundle.putParcelable("cloud_analysis", (YunPanAnalysis) params.getAnalysisObject());
        }
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: a */
    public LiveData<List<Object>> mo39758a(Fragment fragment, CloudSelectRules selectRules) {
        if (fragment.getContext() instanceof AppCompatActivity) {
            if (selectRules.getMaxCount() == 0) {
                selectRules.setMaxCount(10);
            }
            DataSelector dataSelectorM31248O = DataSelector.m31248O((AppCompatActivity) fragment.getContext(), Object.class);
            Intent intent = new Intent(fragment.getContext(), (Class<?>) CloudFileListActivity.class);
            String strM31279n = dataSelectorM31248O.m31279n();
            Bundle bundle = new Bundle();
            bundle.putInt("editMode", 1);
            bundle.putInt("folderEnable", selectRules.getFolderEnable());
            bundle.putInt("titleClickAble", selectRules.getTitleClickAble());
            bundle.putString("selectId", strM31279n);
            bundle.putParcelable("mirrorConfig", new MirrorConfig(selectRules.getFid(), selectRules.getIsMirror(), selectRules.getMirrorConfig()));
            intent.putExtras(bundle);
            return dataSelectorM31248O.m31263F(new C10409c(intent)).m31265H(selectRules).m31283w();
        }
        return null;
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: e */
    public void mo39762e(Context context, CloudParams params) {
        m39771p(context, params);
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: f */
    public LiveData<Object> mo39763f(Fragment fragment, CloudSelectRules selectRules) {
        if (fragment.getContext() instanceof AppCompatActivity) {
            if (selectRules.getMaxCount() == 0) {
                selectRules.setMaxCount(10);
            }
            DataSelector dataSelectorM31248O = DataSelector.m31248O((AppCompatActivity) fragment.getContext(), Object.class);
            Intent intent = new Intent(fragment.getContext(), (Class<?>) CloudFileListActivity.class);
            String strM31279n = dataSelectorM31248O.m31279n();
            Bundle bundle = new Bundle();
            bundle.putInt("editMode", 1);
            bundle.putInt("folderEnable", selectRules.getFolderEnable());
            bundle.putInt("titleClickAble", selectRules.getTitleClickAble());
            bundle.putString("selectId", strM31279n);
            bundle.putParcelable("mirrorConfig", new MirrorConfig(selectRules.getFid(), selectRules.getIsMirror(), selectRules.getMirrorConfig()));
            intent.putExtras(bundle);
            return dataSelectorM31248O.m31263F(new C10410d(intent)).m31265H(selectRules).m31260C();
        }
        return null;
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: i */
    public LiveData<Object> mo39765i(AppCompatActivity activity, CloudSelectRules selectRules) {
        if (C0264s.m968a(activity)) {
            if (selectRules.getMaxCount() == 0) {
                selectRules.setMaxCount(10);
            }
            DataSelector dataSelectorM31248O = DataSelector.m31248O(activity, Object.class);
            Intent intent = new Intent(activity, (Class<?>) CloudFileListActivity.class);
            String strM31279n = dataSelectorM31248O.m31279n();
            Bundle bundle = new Bundle();
            bundle.putInt("editMode", 1);
            bundle.putInt("folderEnable", selectRules.getFolderEnable());
            bundle.putInt("titleClickAble", selectRules.getTitleClickAble());
            bundle.putParcelable("mirrorConfig", new MirrorConfig(selectRules.getFid(), selectRules.getIsMirror(), selectRules.getMirrorConfig()));
            bundle.putString("selectId", strM31279n);
            intent.putExtras(bundle);
            return dataSelectorM31248O.m31263F(new C10408b(intent)).m31265H(selectRules).m31260C();
        }
        return null;
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: l */
    public LiveData<List<Object>> mo39767l(AppCompatActivity activity, CloudSelectRules selectRules) {
        if (C0264s.m968a(activity)) {
            if (selectRules.getMaxCount() == 0) {
                selectRules.setMaxCount(10);
            }
            DataSelector dataSelectorM31248O = DataSelector.m31248O(activity, Object.class);
            Intent intent = new Intent(activity, (Class<?>) CloudFileListActivity.class);
            String strM31279n = dataSelectorM31248O.m31279n();
            Bundle bundle = new Bundle();
            bundle.putInt("editMode", 1);
            bundle.putInt("folderEnable", selectRules.getFolderEnable());
            bundle.putInt("titleClickAble", selectRules.getTitleClickAble());
            bundle.putParcelable("mirrorConfig", new MirrorConfig(selectRules.getFid(), selectRules.getIsMirror(), selectRules.getMirrorConfig()));
            bundle.putString("selectId", strM31279n);
            intent.putExtras(bundle);
            return dataSelectorM31248O.m31263F(new C10407a(intent)).m31265H(selectRules).m31283w();
        }
        return null;
    }

    @Override // com.chaoxing.router.clouddisk.services.ICloudDiskService
    /* renamed from: n */
    public void mo39769n(Context context, CloudParams params) {
        CloudDiskFile1 cloudDiskFile = params.getCloudDiskFile();
        if (cloudDiskFile.isIsfile()) {
            m39770o(context, params);
            return;
        }
        if (cloudDiskFile.getShareInfo() != null) {
            params.setFrom(CloudFragment.f35800l1);
        }
        m39771p(context, params);
    }

    /* renamed from: p */
    public final void m39771p(Context context, CloudParams params) {
        CloudDiskFile1 cloudDiskFile = params.getCloudDiskFile();
        Intent intent = new Intent(context, (Class<?>) CloudFileListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", params.getCloudDiskFile());
        bundle.putInt("editMode", 0);
        bundle.putInt("folderEnable", params.getFolderEnable());
        bundle.putInt("titleClickAble", params.getTitleClickAble());
        bundle.putString("title", cloudDiskFile.getName());
        bundle.putInt("comeFrom", params.getFrom());
        bundle.putInt(CloudFragment.f35806r1, params.getCloudType());
        bundle.putString("fid", params.getFid());
        bundle.putParcelable("mirrorConfig", new MirrorConfig(params.getFid(), params.getIsMirror(), params.getMirrorConfig()));
        bundle.putStringArrayList(ResourceSelectorFragment.f79084W, new ArrayList<>());
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
