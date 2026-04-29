package com.chaoxing.mobile.clouddisk.p219ui;

import ae.C0133a;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import ch.C3192b;
import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.StringUtils;
import com.baidu.platform.comapi.map.MapController;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.MimeTypes;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.app.InterfaceC8109j;
import com.chaoxing.library.data.DataSelector;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.clouddisk.C10297b;
import com.chaoxing.mobile.clouddisk.C10353e0;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10382r;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.CategoryOptionsPanel;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CategoryOption;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudFolderShareResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudListResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.bean.CloudUserAuthResponse;
import com.chaoxing.mobile.clouddisk.bean.FolderShare;
import com.chaoxing.mobile.clouddisk.bean.IllegalParams;
import com.chaoxing.mobile.clouddisk.bean.SaveFailedResponse;
import com.chaoxing.mobile.clouddisk.bean.UnitCloudSaveResponse;
import com.chaoxing.mobile.clouddisk.p219ui.CloudApplyRecordActivity;
import com.chaoxing.mobile.clouddisk.p219ui.CloudBatchEditActivity;
import com.chaoxing.mobile.clouddisk.p219ui.CloudListAdapter;
import com.chaoxing.mobile.clouddisk.p219ui.CloudListHubFragment;
import com.chaoxing.mobile.clouddisk.p219ui.UnitCloudAuthUsersActivity;
import com.chaoxing.mobile.clouddisk.recyclebin.CloudRecycleBinActivity;
import com.chaoxing.mobile.downloadspecial.p228ui.SelectSubChapterActivity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.note.p238ui.VideoSelectActivity;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceActivity;
import com.chaoxing.mobile.resource.p246ui.CreateSubjectActivity;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Mirror;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import ie.C33967m;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import jm.C35162b;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import nf.C37950g;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p065ce.C3185a;
import p1156zg.C41939h;
import p584ft.C33154n;
import p716kf.C35305a;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p812of.C38141a;
import p812of.C38143c;
import p883qf.DialogC39284e;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudFragment extends BaseFragment {

    /* renamed from: V0 */
    public static final int f35784V0 = 100;

    /* renamed from: W0 */
    public static final int f35785W0 = 20624;

    /* renamed from: X0 */
    public static final int f35786X0 = 20625;

    /* renamed from: Y0 */
    public static final int f35787Y0 = 20626;

    /* renamed from: Z0 */
    public static final int f35788Z0 = 20627;

    /* renamed from: a1 */
    public static final int f35789a1 = 20628;

    /* renamed from: b1 */
    public static final int f35790b1 = 20629;

    /* renamed from: c1 */
    public static final int f35791c1 = 20630;

    /* renamed from: d1 */
    public static final int f35792d1 = 20632;

    /* renamed from: e1 */
    public static final int f35793e1 = 20633;

    /* renamed from: f1 */
    public static final int f35794f1 = 20736;

    /* renamed from: g1 */
    public static final int f35795g1 = 20738;

    /* renamed from: h1 */
    public static final int f35796h1 = 20739;

    /* renamed from: i1 */
    public static final int f35797i1 = 20740;

    /* renamed from: j1 */
    public static final int f35798j1 = 20741;

    /* renamed from: k1 */
    public static final int f35799k1 = 20497;

    /* renamed from: l1 */
    public static final int f35800l1 = 20498;

    /* renamed from: m1 */
    public static final int f35801m1 = 10;

    /* renamed from: n1 */
    public static final String f35802n1 = "-1000";

    /* renamed from: o1 */
    public static final String f35803o1 = "-2000";

    /* renamed from: p1 */
    public static final String f35804p1 = "cloud_disk_";

    /* renamed from: q1 */
    public static final String f35805q1 = "action_mode_";

    /* renamed from: r1 */
    public static final String f35806r1 = "yunPanType";

    /* renamed from: s1 */
    public static final String f35807s1 = "isSuperAdmin";

    /* renamed from: t1 */
    public static final int f35808t1 = 37001;

    /* renamed from: u1 */
    public static final /* synthetic */ boolean f35809u1 = false;

    /* renamed from: D */
    public String f35814D;

    /* renamed from: E */
    public String f35815E;

    /* renamed from: F */
    public DataSelector<Object> f35816F;

    /* renamed from: G */
    public FolderShare f35817G;

    /* renamed from: H */
    public int f35818H;

    /* renamed from: J */
    public MirrorConfig f35820J;

    /* renamed from: K */
    public CloudUserAuthResponse.Data.UserAuth f35821K;

    /* renamed from: L */
    public ActivityResultLauncher<String[]> f35822L;

    /* renamed from: N */
    public String f35824N;

    /* renamed from: O */
    public String f35825O;

    /* renamed from: f */
    public SwipeRecyclerView f35842f;

    /* renamed from: g */
    public View f35843g;

    /* renamed from: h */
    public View f35844h;

    /* renamed from: i */
    public View f35845i;

    /* renamed from: j */
    public SwipeBackLayout f35846j;

    /* renamed from: k */
    public LoadMoreFooter f35847k;

    /* renamed from: l */
    public View f35848l;

    /* renamed from: m */
    public StiffSearchBar f35849m;

    /* renamed from: n */
    public CToolbar f35850n;

    /* renamed from: o */
    public TextView f35851o;

    /* renamed from: r */
    public CloudListAdapter f35854r;

    /* renamed from: s */
    public CloudDiskFile1 f35855s;

    /* renamed from: t */
    public CloudDiskFile1 f35856t;

    /* renamed from: u */
    public int f35857u;

    /* renamed from: w */
    public int f35859w;

    /* renamed from: z */
    public List<AlbumItem> f35862z;

    /* renamed from: e */
    public int f35841e = 17493;

    /* renamed from: p */
    public List<CloudDiskFile1> f35852p = new ArrayList();

    /* renamed from: q */
    public Map<Integer, C37624f> f35853q = new HashMap();

    /* renamed from: v */
    public Handler f35858v = new Handler();

    /* renamed from: x */
    public boolean f35860x = false;

    /* renamed from: y */
    public boolean f35861y = false;

    /* renamed from: A */
    public int f35810A = 1;

    /* renamed from: B */
    public int f35811B = 1;

    /* renamed from: C */
    public int f35812C = 1;

    /* renamed from: I */
    public int f35819I = 0;

    /* renamed from: M */
    public int f35823M = CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal();

    /* renamed from: P */
    public int f35826P = 0;

    /* renamed from: Q */
    public int f35828Q = 0;

    /* renamed from: R */
    public int f35829R = 0;

    /* renamed from: S */
    public SwipeRecyclerView.InterfaceC32249g f35830S = new C10628h();

    /* renamed from: T */
    public CloudListHubFragment.InterfaceC10678a f35831T = new C10636l();

    /* renamed from: U */
    public InterfaceC37622d f35832U = new C10638m();

    /* renamed from: V */
    public CloudListAdapter.InterfaceC10676h f35833V = new C10640n();

    /* renamed from: W */
    public CToolbar.InterfaceC8173c f35834W = new C10646q();

    /* renamed from: X */
    public GridLayoutItemDecoration f35835X = null;

    /* renamed from: Y */
    public View.OnClickListener f35836Y = new ViewOnClickListenerC10648r();

    /* renamed from: Z */
    public C21592x.a f35837Z = new C10650s();

    /* renamed from: a0 */
    public C3185a.c f35838a0 = new C10614c0();

    /* renamed from: b0 */
    public InterfaceC37621c f35839b0 = new C10633j0();

    /* renamed from: c0 */
    public InterfaceC37623e f35840c0 = new C10635k0();

    /* renamed from: C0 */
    public InterfaceC37626h f35813C0 = new C10637l0();

    /* renamed from: P0 */
    public Paint f35827P0 = new Paint();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CLOUD_TYPE {
        TYPE_PERSONAL_CLOUD,
        TYPE_UNIT_CLOUD,
        TYPE_SHARE_FOLDER,
        TYPE_MIRROR_PERSONAL_CLOUD
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Category {
        all,
        image,
        audio,
        video,
        doc,
        ti,
        ppt,
        word,
        excel,
        pdf,
        epub,
        rar,
        installpackage,
        subject,
        mag,
        newspaper,
        note,
        topic,
        other
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$a */
    public class C10607a extends AbstractC33340c<CloudListResponse> {
        public C10607a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFragment.this.m40428Lc(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$a0 */
    public class C10608a0 implements CategoryOptionsPanel.InterfaceC10271f {
        public C10608a0() {
        }

        @Override // com.chaoxing.mobile.clouddisk.CategoryOptionsPanel.InterfaceC10271f
        /* renamed from: a */
        public void mo39225a() {
            CloudFragment.this.m40416I8(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$a1 */
    public class C10609a1 extends AbstractC33340c<CloudListResponse> {
        public C10609a1() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFragment.this.m40428Lc(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$b */
    public class C10610b implements Observer<C32518b<CloudUserAuthResponse>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f35867a;

        public C10610b(final boolean val$refresh) {
            this.f35867a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUserAuthResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudFragment.this.f35843g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                CloudUserAuthResponse cloudUserAuthResponse = apiResponse.f125855c;
                if (cloudUserAuthResponse != null) {
                    CloudUserAuthResponse.Data data = cloudUserAuthResponse.getData();
                    if (data != null) {
                        CloudFragment.this.f35860x = data.isIsSuperAdmin();
                        if (data.getUserAuth() != null) {
                            CloudFragment.this.f35821K = data.getUserAuth();
                            CloudFragment.this.m40566Uc();
                        }
                    }
                    CloudFragment.this.f35854r.m40679C0(CloudFragment.this.f35860x);
                }
                CloudFragment.this.m40609sc(this.f35867a);
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$b0 */
    public class C10611b0 implements InterfaceC8109j {

        /* renamed from: a */
        public final /* synthetic */ Intent f35869a;

        public C10611b0(final Intent val$intentSearch) {
            this.f35869a = val$intentSearch;
        }

        @Override // com.chaoxing.library.app.InterfaceC8109j
        /* renamed from: a */
        public Intent mo31061a() {
            return this.f35869a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$b1 */
    public class C10612b1 implements ActivityResultCallback<List<Uri>> {
        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(List<Uri> uris) {
            if (C33960f.m137141q(uris)) {
                CloudFragment.this.m40618xd(uris);
            }
        }

        public C10612b1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$c */
    public class C10613c extends AbstractC33340c<CloudUserAuthResponse> {
        public C10613c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUserAuthResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUserAuthResponse) C0133a.m637b(responseBody.string(), CloudUserAuthResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$c0 */
    public class C10614c0 implements C3185a.c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$c0$a */
        public class a implements C16753a.c {
            public a() {
            }

            @Override // com.chaoxing.mobile.login.C16753a.c
            /* renamed from: a */
            public void mo35347a() {
                CloudFragment.this.m40600nd();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$c0$b */
        public class b implements C16753a.d {
            public b() {
            }

            @Override // com.chaoxing.mobile.login.C16753a.d
            public void onCancel() {
            }
        }

        public C10614c0() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (C26117w.m106852d(CloudFragment.this.getContext().getString(C8207R.string.cloud_upload_file), item)) {
                if (!CloudFragment.this.m40480fc()) {
                    C35162b.m139565u();
                } else if (C10355f0.m39462U(CloudFragment.this.f35855s)) {
                    C35162b.m139555k();
                } else {
                    C35162b.m139554j();
                }
                if (!CloudFragment.this.m40480fc()) {
                    CloudFragment.this.m40600nd();
                    return;
                } else if (C39327a.f143010P) {
                    C16753a.m64944e(CloudFragment.this.getContext(), CloudFragment.this.getString(C8207R.string.cloud_no_real_name_auth_tip), new a(), new b(), CloudFragment.this.f35841e);
                    return;
                } else {
                    CloudFragment.this.m40600nd();
                    return;
                }
            }
            if (C26117w.m106852d(CloudFragment.this.getContext().getString(C8207R.string.cloud_pc_upload), item)) {
                if (CloudFragment.this.m40480fc() && !C10355f0.m39462U(CloudFragment.this.f35855s)) {
                    C35162b.m139553i();
                }
                CloudFragment.this.m40558Nc();
                return;
            }
            if (C26117w.m106852d(CloudFragment.this.getContext().getString(C8207R.string.create_folder), item)) {
                if (!CloudFragment.this.m40480fc()) {
                    C35162b.m139564t();
                } else if (C10355f0.m39462U(CloudFragment.this.f35855s)) {
                    C35162b.m139552h();
                } else {
                    C35162b.m139551g();
                }
                CloudFragment.this.m40521ub();
                return;
            }
            if (C26117w.m106852d(CloudFragment.this.getContext().getString(C8207R.string.common_batch_edit), item)) {
                CloudFragment.this.m40485hb();
                return;
            }
            if (C26117w.m106852d(CloudFragment.this.getContext().getString(C8207R.string.share_person_list), item)) {
                CloudFragment.this.m40592kd();
                return;
            }
            if (C26117w.m106852d(CloudFragment.this.getContext().getString(C8207R.string.personal_cloud_upload), item)) {
                C35162b.m139568x();
                CloudFragment.this.m40603pb();
                return;
            }
            if (C26117w.m106852d(CloudFragment.this.getResources().getString(C8207R.string.cloud_save_all), item)) {
                CloudFragment.this.m40570Yc();
                return;
            }
            if (Objects.equals(CloudFragment.this.getResources().getString(C8207R.string.personal_cloud_transfer), item)) {
                CloudFragment.this.m40579dd();
                return;
            }
            if (Objects.equals(CloudFragment.this.getResources().getString(C8207R.string.unit_cloud_auth_setting), item)) {
                CloudFragment.this.m40543Bc();
                return;
            }
            if (Objects.equals(CloudFragment.this.getResources().getString(C8207R.string.personal_cloud_add_recent), item)) {
                CloudFragment.this.m40583gb();
                return;
            }
            if (Objects.equals(CloudFragment.this.getContext().getString(C8207R.string.create_resource), item)) {
                CloudFragment.this.m40531xb();
                return;
            }
            if (Objects.equals(CloudFragment.this.getContext().getString(C8207R.string.cloud_down_center), item)) {
                CloudDownCenterActivity.m40207g5(CloudFragment.this.getActivity(), "", CloudFragment.this.f35820J);
                return;
            }
            if (Objects.equals(CloudFragment.this.getContext().getString(C8207R.string.cloud_recycling_station), item)) {
                CloudRecycleBinActivity.m39594T4(CloudFragment.this.getContext(), CloudFragment.this.f35820J);
            } else if (Objects.equals(CloudFragment.this.getContext().getString(C8207R.string.unit_cloud_application_record), item)) {
                CloudApplyRecordActivity.Params params = new CloudApplyRecordActivity.Params();
                params.setFolder(CloudFragment.this.f35855s == null ? CloudFragment.this.f35856t : CloudFragment.this.f35855s).setFid(CloudFragment.this.f35824N).setMirrorConfig(CloudFragment.this.f35820J);
                CloudApplyRecordActivity.m39845x5(CloudFragment.this.getContext(), params);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$c1 */
    public class C10615c1 implements Observer<List<CloudDiskFile1>> {

        /* renamed from: a */
        public final /* synthetic */ int f35876a;

        public C10615c1(final int val$type) {
            this.f35876a = val$type;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<CloudDiskFile1> list) {
            if (list != null && !list.isEmpty()) {
                CloudFragment.this.m40612td(list);
            }
            if (CloudFragment.this.f35810A == 1) {
                CloudFragment cloudFragment = CloudFragment.this;
                if (cloudFragment.m40580ec(cloudFragment.f35855s)) {
                    CloudFragment.this.m40599nc();
                    return;
                }
                if (this.f35876a == CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal() || this.f35876a == CLOUD_TYPE.TYPE_MIRROR_PERSONAL_CLOUD.ordinal()) {
                    CloudFragment.this.m40604pc(1, false);
                    return;
                }
                if (this.f35876a == CLOUD_TYPE.TYPE_SHARE_FOLDER.ordinal()) {
                    CloudFragment.this.m40596mc(1, false);
                    CloudFragment.this.m40524vc();
                } else if (this.f35876a == CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal()) {
                    CloudFragment.this.m40611tc(1, false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$d */
    public class C10616d implements Observer<C32518b<CloudListResponse>> {
        public C10616d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudFragment.this.f35843g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    CloudFragment.this.m40470ac(cloudListResponse.getData());
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$d0 */
    public class C10617d0 implements Observer<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f35879a;

        public C10617d0(final Context val$appContext) {
            this.f35879a = val$appContext;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer state) {
            if (state == null) {
                return;
            }
            if (state.intValue() == 1) {
                C6518a.m23606k(this.f35879a, "添加成功").m23623s();
            } else if (state.intValue() == 2) {
                C6518a.m23606k(this.f35879a, "已经加为常用了").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$d1 */
    public class C10618d1 extends AbstractC33340c<CloudUserAuthResponse> {
        public C10618d1() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUserAuthResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUserAuthResponse) C0133a.m637b(responseBody.string(), CloudUserAuthResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$e */
    public class C10619e extends AbstractC33340c<CloudListResponse> {
        public C10619e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudListResponse) C0133a.m637b(responseBody.string(), CloudListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$e0 */
    public class C10620e0 implements Observer<List<Object>> {
        public C10620e0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        arrayList.add((CloudDiskFile1) obj);
                    }
                }
                CloudFragment.this.m40575bd(arrayList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$e1 */
    public class C10621e1 implements Observer<C32518b<CloudDiskFile1>> {
        public C10621e1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDiskFile1> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudFragment.this.f35810A == 1) {
                    CloudFragment.this.f35843g.setVisibility(0);
                    return;
                } else {
                    CloudFragment.this.f35843g.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudDiskFile1 cloudDiskFile1 = apiResponse.f125855c;
                if (cloudDiskFile1 != null) {
                    CloudFragment.this.f35855s = cloudDiskFile1;
                    return;
                }
                return;
            }
            apiResponse.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$f */
    public class C10622f implements C24197p.h {

        /* renamed from: a */
        public final /* synthetic */ Map f35885a;

        /* renamed from: b */
        public final /* synthetic */ CloudDiskFile1 f35886b;

        public C10622f(final Map val$map, final CloudDiskFile1 val$cloudDiskFile1) {
            this.f35885a = val$map;
            this.f35886b = val$cloudDiskFile1;
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: b */
        public void mo40634b(ContactPersonInfo personInfo) {
            this.f35885a.put(this.f35886b.getShareInfo().getOwner(), personInfo);
            CloudFragment.this.f35854r.m40720o0(this.f35885a);
            CloudFragment.this.f35854r.notifyDataSetChanged();
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: a */
        public void mo40633a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$f0 */
    public class C10623f0 implements Observer<C32518b<UnitCloudSaveResponse>> {
        public C10623f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<UnitCloudSaveResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudFragment.this.f35810A == 1) {
                    CloudFragment.this.f35843g.setVisibility(0);
                    return;
                } else {
                    CloudFragment.this.f35843g.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                UnitCloudSaveResponse unitCloudSaveResponse = apiResponse.f125855c;
                if (unitCloudSaveResponse != null) {
                    if (unitCloudSaveResponse.getResult()) {
                        List<SaveFailedResponse> data = apiResponse.f125855c.getData();
                        if (data != null && !data.isEmpty()) {
                            C6518a.m23606k(CloudFragment.this.getContext(), "部分文件保存失败").m23623s();
                        } else if (apiResponse.f125855c.isAudit()) {
                            C6518a.m23606k(CloudFragment.this.getContext(), "上传成功，将在审核通过后显示").m23623s();
                        } else {
                            C6518a.m23606k(CloudFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                        }
                        CloudFragment.this.m40587ic(true);
                        return;
                    }
                    C6518a.m23606k(CloudFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$f1 */
    public class C10624f1 extends AbstractC33340c<CloudDiskFile1> {
        public C10624f1() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDiskFile1 mo879a(ResponseBody responseBody) throws IOException {
            return CloudFragment.this.m40552Jc(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$g */
    public class C10625g extends RecyclerView.OnScrollListener {
        public C10625g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            CloudFragment.this.m40539zc();
            if (newState == 0 && (recyclerView.getLayoutManager() instanceof StaggeredGridLayoutManager)) {
                ((StaggeredGridLayoutManager) recyclerView.getLayoutManager()).invalidateSpanAssignments();
                recyclerView.invalidateItemDecorations();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$g0 */
    public class C10626g0 implements SwipeBackLayout.InterfaceC26159c {
        public C10626g0() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            CloudFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$g1 */
    public class C10627g1 implements Observer<C32518b<CloudListResponse>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f35892a;

        public C10627g1(final boolean val$showLoading) {
            this.f35892a = val$showLoading;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudFragment.this.f35810A == 1 && this.f35892a) {
                    CloudFragment.this.f35843g.setVisibility(0);
                    return;
                } else {
                    CloudFragment.this.f35843g.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    if (cloudListResponse.getResult()) {
                        CloudFragment.this.m40569Yb(apiResponse.f125855c);
                        return;
                    } else {
                        C6518a.m23606k(CloudFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                        return;
                    }
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
                CloudFragment.this.m40488id();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$h */
    public class C10628h implements SwipeRecyclerView.InterfaceC32249g {
        public C10628h() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            CloudFragment.this.f35847k.mo31684f();
            if (CloudFragment.this.f35859w == 20497) {
                CloudFragment cloudFragment = CloudFragment.this;
                cloudFragment.m40557N8(cloudFragment.f35814D);
            } else if (CloudFragment.this.f35859w == 20498) {
                CloudFragment.this.m40606qc(false);
            } else {
                CloudFragment.this.m40585hc(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$h0 */
    public class C10629h0 extends AbstractC33340c<UnitCloudSaveResponse> {
        public C10629h0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public UnitCloudSaveResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFragment.this.m40556Mc(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$i */
    public class C10630i extends AbstractC33340c<CloudListResponse> {
        public C10630i() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFragment.this.m40428Lc(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$i0 */
    public class C10631i0 implements C10353e0.g {
        public C10631i0() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10353e0.g
        /* renamed from: d */
        public void mo39428d() {
            CloudFragment.this.m40512rb();
        }

        @Override // com.chaoxing.mobile.clouddisk.C10353e0.g
        /* renamed from: e */
        public void mo39429e() {
            CloudFragment.this.m40595mb();
        }

        @Override // com.chaoxing.mobile.clouddisk.C10353e0.g
        /* renamed from: f */
        public void mo39430f() {
            CloudFragment.this.m40503ob();
        }

        @Override // com.chaoxing.mobile.clouddisk.C10353e0.g
        /* renamed from: g */
        public void mo39431g() {
            CloudFragment.this.m40598nb(CategoryDocumentsListActivity.f35263u);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10353e0.g
        /* renamed from: h */
        public void mo39432h() {
            CloudFragment.this.m40598nb(CategoryDocumentsListActivity.f35260r);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$j */
    public class C10632j implements InterfaceC8109j {

        /* renamed from: a */
        public final /* synthetic */ Intent f35898a;

        public C10632j(final Intent val$intentCategory) {
            this.f35898a = val$intentCategory;
        }

        @Override // com.chaoxing.library.app.InterfaceC8109j
        /* renamed from: a */
        public Intent mo31061a() {
            return this.f35898a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$j0 */
    public class C10633j0 implements InterfaceC37621c {
        public C10633j0() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            Resource resource;
            CloudDiskFile1 cloudDiskFile1M40732v = CloudFragment.this.f35854r.m40732v(position);
            if (CloudFragment.this.f35857u == 0) {
                if (cloudDiskFile1M40732v.isIsfile()) {
                    CloudFragment.this.m40403Dc(cloudDiskFile1M40732v);
                    return;
                }
                if (CloudFragment.this.f35859w == 20497) {
                    CloudFragment.this.m40548Gc(cloudDiskFile1M40732v);
                    return;
                } else if (CloudFragment.f35803o1.equals(cloudDiskFile1M40732v.getResid())) {
                    CloudFragment.this.m40550Hc();
                    return;
                } else {
                    CloudFragment.this.m40407Ec(cloudDiskFile1M40732v);
                    return;
                }
            }
            if (CloudFragment.this.f35816F.m31278k().isSingle()) {
                if (cloudDiskFile1M40732v.isIsfile()) {
                    CloudFragment.this.m40478eb(cloudDiskFile1M40732v);
                    CloudFragment.this.m40509qd();
                    return;
                } else {
                    if (cloudDiskFile1M40732v.isIsfile()) {
                        return;
                    }
                    CloudFragment.this.m40407Ec(cloudDiskFile1M40732v);
                    return;
                }
            }
            if (cloudDiskFile1M40732v.isIsfile()) {
                if (C33960f.m137137m(cloudDiskFile1M40732v.getExtinfo()) && (resource = (Resource) C0133a.m637b(cloudDiskFile1M40732v.getExtinfo(), Resource.class)) != null && CloudFragment.this.m40586ib("100000001", resource.getCataid())) {
                    CloudFragment.this.m40541Ac(resource);
                    return;
                }
                CheckBox checkBox = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
                if (checkBox != null) {
                    checkBox.setChecked(!checkBox.isChecked());
                    return;
                }
                return;
            }
            if (CloudFragment.this.m40483gc(cloudDiskFile1M40732v)) {
                CloudFragment.this.m40460Wc(cloudDiskFile1M40732v);
                CloudFragment.this.m40566Uc();
                CloudFragment.this.f35854r.notifyDataSetChanged();
            } else if (CloudFragment.this.f35859w == 20497) {
                CloudFragment.this.m40548Gc(cloudDiskFile1M40732v);
            } else if (CloudFragment.f35803o1.equals(cloudDiskFile1M40732v.getResid())) {
                CloudFragment.this.m40550Hc();
            } else {
                CloudFragment.this.m40407Ec(cloudDiskFile1M40732v);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$k */
    public class C10634k implements Observer<DataSelector<Object>> {
        public C10634k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DataSelector<Object> selector) {
            CloudFragment.this.m40566Uc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$k0 */
    public class C10635k0 implements InterfaceC37623e {
        public C10635k0() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) throws Resources.NotFoundException {
            if (CommonUtils.isFastClick()) {
                return;
            }
            CloudDiskFile1 cloudDiskFile1M40732v = CloudFragment.this.f35854r.m40732v(position);
            CloudFragment.this.m40608sb(((C37624f) CloudFragment.this.f35853q.get(Integer.valueOf(position))).m154642b(), menuBridge.m154651c(), cloudDiskFile1M40732v);
            menuBridge.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$l */
    public class C10636l implements CloudListHubFragment.InterfaceC10678a {
        public C10636l() {
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudListHubFragment.InterfaceC10678a
        public void onChanged() {
            if (CloudFragment.this.f35859w == 20497) {
                ((CloudSearchActivity) CloudFragment.this.getActivity()).m40783x5();
            } else {
                CloudFragment.this.m40566Uc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$l0 */
    public class C10637l0 implements InterfaceC37626h {
        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) CloudFragment.this.f35852p.get(position);
            if (cloudDiskFile1.getResid() != CloudFragment.f35803o1) {
                if (CloudFragment.this.f35829R != 1 || CloudFragment.this.f35855s == null) {
                    if (!cloudDiskFile1.isIsfile()) {
                        if (!CloudFragment.this.m40480fc()) {
                            if (CloudFragment.this.f35860x) {
                                CloudFragment cloudFragment = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment.m40444Rb(cloudFragment.getString(C8207R.string.unit_auth_title), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_gray)));
                            }
                            if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1.getCreator())) {
                                CloudFragment cloudFragment2 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment2.m40444Rb(cloudFragment2.getString(C8207R.string.common_move), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                                CloudFragment cloudFragment3 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment3.m40444Rb(cloudFragment3.getString(C8207R.string.common_rename), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_orange)));
                                CloudFragment cloudFragment4 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment4.m40444Rb(cloudFragment4.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                            } else if (cloudDiskFile1.getFolderAuthorization() != null) {
                                if (cloudDiskFile1.getFolderAuthorization().getMove() == 1) {
                                    CloudFragment cloudFragment5 = CloudFragment.this;
                                    swipeRightMenu.m154641a(cloudFragment5.m40444Rb(cloudFragment5.getString(C8207R.string.common_move), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                                }
                                if (cloudDiskFile1.getFolderAuthorization().getRename() == 1) {
                                    CloudFragment cloudFragment6 = CloudFragment.this;
                                    swipeRightMenu.m154641a(cloudFragment6.m40444Rb(cloudFragment6.getString(C8207R.string.common_rename), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_orange)));
                                }
                                if (cloudDiskFile1.getFolderAuthorization().getDelete() == 1) {
                                    CloudFragment cloudFragment7 = CloudFragment.this;
                                    swipeRightMenu.m154641a(cloudFragment7.m40444Rb(cloudFragment7.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                                }
                            }
                            CloudFragment.this.f35853q.put(Integer.valueOf(position), swipeRightMenu);
                            return;
                        }
                        if (C10355f0.m39497o0(cloudDiskFile1)) {
                            if (CloudFragment.this.m40480fc() && CloudFragment.this.f35859w != 20497) {
                                if (cloudDiskFile1.getTopsort() == 0) {
                                    CloudFragment cloudFragment8 = CloudFragment.this;
                                    swipeRightMenu.m154641a(cloudFragment8.m40444Rb(cloudFragment8.getString(C8207R.string.common_stick), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_gray)));
                                } else {
                                    CloudFragment cloudFragment9 = CloudFragment.this;
                                    swipeRightMenu.m154641a(cloudFragment9.m40444Rb(cloudFragment9.getString(C8207R.string.common_cancel_stick), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_gray)));
                                }
                            }
                            CloudFragment cloudFragment10 = CloudFragment.this;
                            swipeRightMenu.m154641a(cloudFragment10.m40444Rb(cloudFragment10.getString(C8207R.string.common_move), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                            CloudFragment cloudFragment11 = CloudFragment.this;
                            swipeRightMenu.m154641a(cloudFragment11.m40444Rb(cloudFragment11.getString(C8207R.string.common_modify), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_orange)));
                            CloudFragment cloudFragment12 = CloudFragment.this;
                            swipeRightMenu.m154641a(cloudFragment12.m40444Rb(cloudFragment12.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                        } else if (C10355f0.m39471b0(cloudDiskFile1)) {
                            if (CloudFragment.this.f35818H == 1 || C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1.getCreator())) {
                                CloudFragment cloudFragment13 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment13.m40444Rb(cloudFragment13.getString(C8207R.string.common_modify), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_orange)));
                                CloudFragment cloudFragment14 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment14.m40444Rb(cloudFragment14.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                            }
                        } else if (!C10355f0.m39473c0(cloudDiskFile1)) {
                            CloudFragment cloudFragment15 = CloudFragment.this;
                            swipeRightMenu.m154641a(cloudFragment15.m40444Rb(cloudFragment15.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                        }
                        CloudFragment.this.f35853q.put(Integer.valueOf(position), swipeRightMenu);
                        return;
                    }
                    if (!CloudFragment.this.m40480fc()) {
                        if (C26117w.m106852d(cloudDiskFile1.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name())) {
                            if (cloudDiskFile1.getFolderAuthorization() != null) {
                                if (cloudDiskFile1.getFolderAuthorization().getMove() == 1) {
                                    CloudFragment cloudFragment16 = CloudFragment.this;
                                    swipeRightMenu.m154641a(cloudFragment16.m40444Rb(cloudFragment16.getString(C8207R.string.common_move), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                                }
                                if (cloudDiskFile1.getFolderAuthorization().getDelete() == 1) {
                                    CloudFragment cloudFragment17 = CloudFragment.this;
                                    swipeRightMenu.m154641a(cloudFragment17.m40444Rb(cloudFragment17.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                                }
                            }
                        } else if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1.getCreator())) {
                            CloudFragment cloudFragment18 = CloudFragment.this;
                            swipeRightMenu.m154641a(cloudFragment18.m40444Rb(cloudFragment18.getString(C8207R.string.common_move), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                            CloudFragment cloudFragment19 = CloudFragment.this;
                            swipeRightMenu.m154641a(cloudFragment19.m40444Rb(cloudFragment19.getString(C8207R.string.common_rename), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_orange)));
                            CloudFragment cloudFragment20 = CloudFragment.this;
                            swipeRightMenu.m154641a(cloudFragment20.m40444Rb(cloudFragment20.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                        } else if (cloudDiskFile1.getFolderAuthorization() != null) {
                            if (cloudDiskFile1.getFolderAuthorization().getMove() == 1) {
                                CloudFragment cloudFragment21 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment21.m40444Rb(cloudFragment21.getString(C8207R.string.common_move), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                            }
                            if (cloudDiskFile1.getFolderAuthorization().getRename() == 1) {
                                CloudFragment cloudFragment22 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment22.m40444Rb(cloudFragment22.getString(C8207R.string.common_rename), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_orange)));
                            }
                            if (cloudDiskFile1.getFolderAuthorization().getDelete() == 1) {
                                CloudFragment cloudFragment23 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment23.m40444Rb(cloudFragment23.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                            }
                        }
                        CloudFragment.this.f35853q.put(Integer.valueOf(position), swipeRightMenu);
                        return;
                    }
                    if (CloudFragment.this.f35855s == null || C10355f0.m39497o0(CloudFragment.this.f35855s)) {
                        if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1.getPuid())) {
                            if (C26117w.m106852d(cloudDiskFile1.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name())) {
                                if (CloudFragment.this.m40480fc() && CloudFragment.this.f35859w != 20497) {
                                    if (cloudDiskFile1.getTopsort() == 0) {
                                        CloudFragment cloudFragment24 = CloudFragment.this;
                                        swipeRightMenu.m154641a(cloudFragment24.m40444Rb(cloudFragment24.getString(C8207R.string.common_stick), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_gray)));
                                    } else {
                                        CloudFragment cloudFragment25 = CloudFragment.this;
                                        swipeRightMenu.m154641a(cloudFragment25.m40444Rb(cloudFragment25.getString(C8207R.string.common_cancel_stick), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_gray)));
                                    }
                                }
                                CloudFragment cloudFragment26 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment26.m40444Rb(cloudFragment26.getString(C8207R.string.common_move), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                                CloudFragment cloudFragment27 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment27.m40444Rb(cloudFragment27.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                            } else {
                                if (CloudFragment.this.m40480fc() && CloudFragment.this.f35859w != 20497) {
                                    if (cloudDiskFile1.getTopsort() == 0) {
                                        CloudFragment cloudFragment28 = CloudFragment.this;
                                        swipeRightMenu.m154641a(cloudFragment28.m40444Rb(cloudFragment28.getString(C8207R.string.common_stick), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_gray)));
                                    } else {
                                        CloudFragment cloudFragment29 = CloudFragment.this;
                                        swipeRightMenu.m154641a(cloudFragment29.m40444Rb(cloudFragment29.getString(C8207R.string.common_cancel_stick), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_gray)));
                                    }
                                }
                                CloudFragment cloudFragment30 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment30.m40444Rb(cloudFragment30.getString(C8207R.string.common_move), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                                CloudFragment cloudFragment31 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment31.m40444Rb(cloudFragment31.getString(C8207R.string.common_rename), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_orange)));
                                CloudFragment cloudFragment32 = CloudFragment.this;
                                swipeRightMenu.m154641a(cloudFragment32.m40444Rb(cloudFragment32.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                            }
                        }
                    } else if (CloudFragment.this.f35818H == 1 || C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1.getCreator())) {
                        if (!C26117w.m106852d(cloudDiskFile1.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name())) {
                            CloudFragment cloudFragment33 = CloudFragment.this;
                            swipeRightMenu.m154641a(cloudFragment33.m40444Rb(cloudFragment33.getString(C8207R.string.common_move), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_blue)));
                            CloudFragment cloudFragment34 = CloudFragment.this;
                            swipeRightMenu.m154641a(cloudFragment34.m40444Rb(cloudFragment34.getString(C8207R.string.common_rename), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_orange)));
                        }
                        CloudFragment cloudFragment35 = CloudFragment.this;
                        swipeRightMenu.m154641a(cloudFragment35.m40444Rb(cloudFragment35.getString(C25727R.string.common_delete), ContextCompat.getColor(CloudFragment.this.getContext(), C8207R.color.public_swipe_menu_red)));
                    }
                    CloudFragment.this.f35853q.put(Integer.valueOf(position), swipeRightMenu);
                }
            }
        }

        public C10637l0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$m */
    public class C10638m implements InterfaceC37622d {
        public C10638m() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int position) {
            CloudDiskFile1 cloudDiskFile1M40732v = CloudFragment.this.f35854r.m40732v(position);
            if (!CloudFragment.this.m40480fc() || CloudFragment.this.f35857u != 0 || CloudFragment.this.f35859w == 20498 || CloudFragment.this.f35859w == 20497) {
                return;
            }
            if ((!C10355f0.m39462U(CloudFragment.this.f35855s) && !C10355f0.m39471b0(CloudFragment.this.f35855s)) || CloudFragment.this.f35818H == 1 || C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), CloudFragment.this.f35855s.getCreator())) {
                if (cloudDiskFile1M40732v.isIsfile() || C10355f0.m39497o0(cloudDiskFile1M40732v)) {
                    CloudFragment.this.m40485hb();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$m0 */
    public class DialogInterfaceOnClickListenerC10639m0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10639m0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$n */
    public class C10640n implements CloudListAdapter.InterfaceC10676h {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$n$a */
        public class a implements Comparator<Object> {
            public a() {
            }

            @Override // java.util.Comparator
            public int compare(Object o12, Object o22) {
                return ((o12 instanceof CloudDiskFile1) && (o22 instanceof CloudDiskFile1) && Objects.equals(((CloudDiskFile1) o12).getResid(), ((CloudDiskFile1) o22).getResid())) ? 0 : 1;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$n$b */
        public class b implements Comparator<Object> {
            public b() {
            }

            @Override // java.util.Comparator
            public int compare(Object o12, Object o22) {
                return ((o12 instanceof CloudDiskFile1) && (o22 instanceof CloudDiskFile1) && Objects.equals(((CloudDiskFile1) o12).getResid(), ((CloudDiskFile1) o22).getResid())) ? 0 : 1;
            }
        }

        public C10640n() {
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudListAdapter.InterfaceC10676h
        /* renamed from: a */
        public boolean mo39983a(CloudDiskFile1 item) {
            return CloudFragment.this.f35816F.m31275g(item, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudListAdapter.InterfaceC10676h
        /* renamed from: b */
        public void mo39984b(boolean select, CloudDiskFile1 item) {
            if (!select) {
                CloudFragment.this.f35816F.m31281s(item, new b());
                return;
            }
            if (CloudFragment.this.f35816F.m31276i() < CloudFragment.this.m40567Vb()) {
                CloudFragment.this.m40478eb(item);
                return;
            }
            C6518a.m23606k(CloudFragment.this.getContext(), "最多只能选择" + CloudFragment.this.m40567Vb() + "个文件哦").m23623s();
            if (CloudFragment.this.f35842f.isComputingLayout()) {
                return;
            }
            CloudFragment.this.f35854r.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudListAdapter.InterfaceC10676h
        /* renamed from: c */
        public void mo39985c(CloudDiskFile1 item) {
            CloudFragment.this.m40548Gc(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$n0 */
    public class DialogInterfaceOnClickListenerC10641n0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35910a;

        public DialogInterfaceOnClickListenerC10641n0(final CloudDiskFile1 val$cloudDiskFile) {
            this.f35910a = val$cloudDiskFile;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudFragment.this.m40535yb(this.f35910a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$o */
    public class C10642o implements Comparator<Object> {
        public C10642o() {
        }

        @Override // java.util.Comparator
        public int compare(Object o12, Object o22) {
            return ((o12 instanceof CloudDiskFile1) && (o22 instanceof CloudDiskFile1) && Objects.equals(((CloudDiskFile1) o12).getResid(), ((CloudDiskFile1) o22).getResid())) ? 0 : 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$o0 */
    public class C10643o0 implements Observer<C32518b<CloudBaseResponse>> {
        public C10643o0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudFragment.this.f35843g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                if (apiResponse.f125855c != null) {
                    C6518a.m23606k(CloudFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                    if (apiResponse.f125855c.getResult()) {
                        CloudFragment.this.m40585hc(true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$p */
    public class C10644p implements Comparator<Object> {
        public C10644p() {
        }

        @Override // java.util.Comparator
        public int compare(Object o12, Object o22) {
            return ((o12 instanceof CloudDiskFile1) && (o22 instanceof CloudDiskFile1) && Objects.equals(((CloudDiskFile1) o12).getResid(), ((CloudDiskFile1) o22).getResid())) ? 0 : 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$p0 */
    public class C10645p0 implements Observer<C32518b<CloudBaseResponse>> {
        public C10645p0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudFragment.this.f35843g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                if (apiResponse.f125855c != null) {
                    C6518a.m23606k(CloudFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                    if (apiResponse.f125855c.getResult()) {
                        CloudFragment.this.m40585hc(true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$q */
    public class C10646q implements CToolbar.InterfaceC8173c {
        public C10646q() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CloudFragment.this.f35850n.getLeftAction()) {
                CloudFragment.this.getActivity().onBackPressed();
                return;
            }
            if (actionView == CloudFragment.this.f35850n.getRightAction2()) {
                CloudFragment.this.m40568Xc();
            } else if (actionView == CloudFragment.this.f35850n.getRightAction()) {
                if (CloudFragment.this.f35859w == 20498) {
                    CloudFragment.this.m40579dd();
                } else {
                    CloudFragment.this.m40590kb();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$q0 */
    public class C10647q0 implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35917a;

        public C10647q0(final CloudDiskFile1 val$cloudDiskFile) {
            this.f35917a = val$cloudDiskFile;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudFragment.this.f35843g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    CloudFragment.this.m40445Rc(this.f35917a);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$r */
    public class ViewOnClickListenerC10648r implements View.OnClickListener {
        public ViewOnClickListenerC10648r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.reload_view) {
                CloudFragment.this.m40456Vc();
            } else if (v11 == CloudFragment.this.f35850n.getTitleView()) {
                if (CloudFragment.this.m40584gd()) {
                    CloudFragment.this.m40486hd();
                } else {
                    C35162b.m139548d();
                    CloudFragment.this.m40594ld();
                }
            } else if (v11.equals(CloudFragment.this.f35849m)) {
                CloudFragment.this.m40406Eb();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$r0 */
    public class C10649r0 extends AbstractC33340c<CloudListResponse> {
        public C10649r0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFragment.this.m40428Lc(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$s */
    public class C10650s implements C21592x.a {
        public C10650s() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            if (CloudFragment.this.f35816F != null) {
                CloudFragment.this.f35816F.m31269L();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$s0 */
    public class C10651s0 extends AbstractC33340c<CloudBaseResponse> {
        public C10651s0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFragment.this.m40553Kc(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$t */
    public class C10652t implements C10365p.a {
        public C10652t() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 selectedFolder, CloudDiskFile1 rootFolder) {
            if (CloudFragment.this.f35855s == null && C10355f0.m39497o0(selectedFolder)) {
                CloudFragment cloudFragment = CloudFragment.this;
                cloudFragment.m40573ad(cloudFragment.f35856t, selectedFolder);
            } else if (CloudFragment.this.f35855s != null) {
                if (C10355f0.m39493m0(selectedFolder)) {
                    CloudFragment cloudFragment2 = CloudFragment.this;
                    cloudFragment2.m40573ad(cloudFragment2.f35855s, selectedFolder);
                } else {
                    CloudFragment cloudFragment3 = CloudFragment.this;
                    cloudFragment3.m40572Zc(selectedFolder, cloudFragment3.f35855s);
                }
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$t0 */
    public class C10653t0 implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35924a;

        public C10653t0(final CloudDiskFile1 val$cloudDiskFile) {
            this.f35924a = val$cloudDiskFile;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudFragment.this.f35843g.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    CloudFragment.this.m40445Rc(this.f35924a);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$u */
    public class C10654u implements C10400s.h0 {
        public C10654u() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            C6518a.m23606k(CloudFragment.this.getContext(), message).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$u0 */
    public class C10655u0 extends AbstractC33340c<CloudBaseResponse> {
        public C10655u0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFragment.this.m40553Kc(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$v */
    public class C10656v implements DataSelector.InterfaceC8157b {
        public C10656v() {
        }

        @Override // com.chaoxing.library.data.DataSelector.InterfaceC8157b
        /* renamed from: a */
        public void mo31286a() {
            CloudFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$v0 */
    public class C10657v0 implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35929a;

        public C10657v0(final CloudDiskFile1 val$cloudDiskFile) {
            this.f35929a = val$cloudDiskFile;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudFragment.this.f35843g.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    CloudFragment.this.m40445Rc(this.f35929a);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$w */
    public class C10658w implements C10400s.h0 {
        public C10658w() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            C6518a.m23606k(CloudFragment.this.getContext(), message).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$w0 */
    public class C10659w0 extends AbstractC33340c<CloudBaseResponse> {
        public C10659w0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFragment.this.m40553Kc(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$x */
    public class C10660x implements Observer<C32518b<CloudFolderShareResponse>> {
        public C10660x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudFolderShareResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudFragment.this.f35843g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                CloudFolderShareResponse cloudFolderShareResponse = apiResponse.f125855c;
                if (cloudFolderShareResponse != null && cloudFolderShareResponse.getResult()) {
                    CloudFragment.this.f35817G = apiResponse.f125855c.getData();
                    if (CloudFragment.this.f35857u == 1) {
                        for (Object obj : CloudFragment.this.m40453Ub()) {
                            if (obj instanceof CloudDiskFile1) {
                                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                                if (!cloudDiskFile1.isIsfile()) {
                                    cloudDiskFile1.setShareInfo(CloudFragment.this.f35817G);
                                }
                            }
                        }
                        CloudFragment.this.m40509qd();
                        return;
                    }
                    CloudFragment cloudFragment = CloudFragment.this;
                    cloudFragment.m40581ed(cloudFragment.f35817G);
                    return;
                }
                C6518a.m23606k(CloudFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$x0 */
    public class C10661x0 implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35934a;

        public C10661x0(final CloudDiskFile1 val$cloudDiskFile) {
            this.f35934a = val$cloudDiskFile;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudFragment.this.f35843g.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFragment.this.f35843g.setVisibility(8);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    CloudFragment.this.m40445Rc(this.f35934a);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFragment.this.f35843g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$y */
    public class C10662y extends AbstractC33340c<CloudFolderShareResponse> {
        public C10662y() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudFolderShareResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudFolderShareResponse) C0133a.m637b(responseBody.string(), CloudFolderShareResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$y0 */
    public class C10663y0 extends AbstractC33340c<CloudBaseResponse> {
        public C10663y0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFragment.this.m40553Kc(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$z */
    public class C10664z implements CategoryOptionsPanel.InterfaceC10270e {

        /* renamed from: a */
        public final /* synthetic */ CategoryOptionsPanel f35938a;

        public C10664z(final CategoryOptionsPanel val$optionsPanel) {
            this.f35938a = val$optionsPanel;
        }

        @Override // com.chaoxing.mobile.clouddisk.CategoryOptionsPanel.InterfaceC10270e
        /* renamed from: a */
        public void mo39224a(String item, CategoryOptionsPanel.OptionsAdapter adapter) {
            CloudFragment.this.m40416I8(0);
            adapter.notifyDataSetChanged();
            CloudFragment.this.m40545Cc(item);
            this.f35938a.m39215d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFragment$z0 */
    public class C10665z0 implements InterfaceC8109j {

        /* renamed from: a */
        public final /* synthetic */ Intent f35940a;

        public C10665z0(final Intent val$intentFolder) {
            this.f35940a = val$intentFolder;
        }

        @Override // com.chaoxing.library.app.InterfaceC8109j
        /* renamed from: a */
        public Intent mo31061a() {
            return this.f35940a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Vc */
    public void m40456Vc() {
        m40585hc(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ub */
    public void m40521ub() {
        m40410Fb(null, 0, f35786X0);
    }

    /* renamed from: Jc */
    public final CloudDiskFile1 m40552Jc(String ss2) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.optBoolean("result") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                return (CloudDiskFile1) C0133a.m637b(jSONObjectOptJSONObject.toString(), CloudDiskFile1.class);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: ld */
    public final void m40594ld() {
        m40416I8(1);
        CategoryOptionsPanel categoryOptionsPanel = new CategoryOptionsPanel(this.f35823M);
        categoryOptionsPanel.m39217f(new C10664z(categoryOptionsPanel));
        categoryOptionsPanel.m39218g(new C10608a0());
        categoryOptionsPanel.m39219h(getActivity(), this.f35850n, m40554Lb(), "");
    }

    /* renamed from: oc */
    public final void m40601oc(boolean refresh) {
        if (refresh) {
            this.f35810A = 1;
        }
        if (m40580ec(this.f35855s)) {
            m40593lc(this.f35823M);
            return;
        }
        if (C10355f0.m39501q0(this.f35855s)) {
            m40565Tc();
            m40606qc(refresh);
            return;
        }
        if (this.f35819I == 1) {
            this.f35823M = CLOUD_TYPE.TYPE_MIRROR_PERSONAL_CLOUD.ordinal();
        } else {
            this.f35823M = CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal();
        }
        int i11 = this.f35810A;
        if (i11 == 1) {
            m40593lc(this.f35823M);
        } else {
            m40604pc(i11, true);
        }
    }

    /* renamed from: qc */
    public final void m40606qc(boolean refresh) {
        if (refresh) {
            this.f35811B = 1;
        }
        int i11 = this.f35811B;
        int iOrdinal = CLOUD_TYPE.TYPE_SHARE_FOLDER.ordinal();
        this.f35823M = iOrdinal;
        if (this.f35811B == 1) {
            m40593lc(iOrdinal);
        } else {
            m40596mc(i11, true);
        }
    }

    @Subscribe
    public void refreshCloudList(C10382r event) {
        m40585hc(true);
    }

    /* renamed from: Fb */
    private void m40410Fb(CloudDiskFile1 cloudDiskFile, int mode, int requestCode) {
        CloudDiskFile1 cloudDiskFile1;
        Intent intent = new Intent(getContext(), (Class<?>) CloudEditActivity.class);
        intent.putExtra("folder", this.f35855s);
        if (cloudDiskFile != null && (cloudDiskFile1 = this.f35855s) != null) {
            cloudDiskFile.setShareInfo(cloudDiskFile1.getShareInfo());
        }
        intent.putExtra("editItem", cloudDiskFile);
        intent.putExtra(f35806r1, this.f35823M);
        intent.putExtra("fid", this.f35824N);
        intent.putExtra("mode", mode);
        intent.putExtra("mirrorConfig", this.f35820J);
        startActivityForResult(intent, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I8 */
    public void m40416I8(int folder) {
        if (this.f35828Q == 1) {
            this.f35850n.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            return;
        }
        if (this.f35855s != null) {
            this.f35850n.getTitleView().setOnClickListener(null);
            this.f35850n.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            return;
        }
        if (folder == 0) {
            this.f35850n.getTitleView().setCompoundDrawablePadding((int) C6514d.m23592a(getActivity(), 8.0f));
            this.f35850n.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            this.f35850n.getTitleView().setOnClickListener(this.f35836Y);
        } else if (folder != 1) {
            this.f35850n.getTitleView().setOnClickListener(null);
            this.f35850n.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            this.f35850n.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
            this.f35850n.getTitleView().setCompoundDrawablePadding((int) C6514d.m23592a(getActivity(), 8.0f));
            this.f35850n.getTitleView().setOnClickListener(this.f35836Y);
        }
    }

    /* renamed from: Ib */
    private String m40419Ib() {
        JSONArray jSONArray = new JSONArray();
        for (int i11 = 0; i11 < this.f35852p.size(); i11++) {
            CloudDiskFile1 cloudDiskFile1 = this.f35852p.get(i11);
            JSONObject jSONObject = new JSONObject();
            if ((C10355f0.m39513w0(cloudDiskFile1) || C10355f0.m39455N(cloudDiskFile1)) && cloudDiskFile1.getDuration() <= 0) {
                try {
                    jSONObject.put("resid", cloudDiskFile1.getResid());
                    jSONObject.put("fromPuid", cloudDiskFile1.getPuid());
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray.length() > 0 ? jSONArray.toString() : "";
    }

    /* renamed from: Kb */
    private List<String> m40425Kb() {
        if (this.f35857u != 1) {
            return m40433Nb();
        }
        DataSelector<Object> dataSelector = this.f35816F;
        if (dataSelector == null || !(dataSelector.m31278k() instanceof CloudSelectRules)) {
            return m40433Nb();
        }
        List<String> arrayList = this.f35816F.m31278k() == null ? new ArrayList<>() : ((CloudSelectRules) this.f35816F.m31278k()).getSubscribeSupportExp();
        return arrayList == null ? m40433Nb() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Lc */
    public CloudListResponse m40428Lc(String ss2) {
        CloudListResponse cloudListResponse = (CloudListResponse) C0133a.m637b(ss2, CloudListResponse.class);
        if (cloudListResponse != null) {
            try {
                if (cloudListResponse.getData() != null) {
                    CloudDiskFile1 cloudDiskFile1 = this.f35855s;
                    String resid = cloudDiskFile1 == null ? "0" : cloudDiskFile1.getResid();
                    for (CloudDiskFile1 cloudDiskFile12 : cloudListResponse.getData()) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("objectId", cloudDiskFile12.getObjectId());
                        if (C26117w.m106852d(cloudDiskFile12.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name())) {
                            Resource resource = new Resource();
                            resource.setCataid("100000015");
                            String filepath = cloudDiskFile12.getFilepath();
                            resource.setKey(filepath.lastIndexOf("/") == filepath.length() - 1 ? C33154n.m134641f(filepath.substring(0, filepath.length() - 1)) : C33154n.m134641f(filepath));
                            ResWeb resWeb = new ResWeb();
                            resWeb.setResTitle(cloudDiskFile12.getName());
                            resWeb.setResUrl(cloudDiskFile12.getFilepath());
                            resWeb.setToolbarType(2);
                            resWeb.setResLogo("https://appswh.chaoxing.com/res/images/app/vclass/cover150.png");
                            resource.setContent(C0133a.m642g(resWeb));
                            cloudDiskFile12.setExtinfo(C0133a.m642g(resource));
                            cloudDiskFile12.setFiletype("COLLECT_CLASS");
                        }
                        if (this.f35855s == null) {
                            cloudDiskFile12.setParentPath(jSONObject.toString());
                            if (this.f35856t == null) {
                                m40615vb(cloudListResponse.getCurDir());
                            }
                            cloudDiskFile12.setParent(this.f35856t);
                            cloudDiskFile12.setCfid(resid);
                            cloudDiskFile12.setCloudUserId(AccountManager.m97946E().m97969F().getPuid());
                            cloudDiskFile12.setCloudType(this.f35823M);
                            if (this.f35819I == 1) {
                                cloudDiskFile12.setIsMirror(1);
                                cloudDiskFile12.setFid(this.f35820J.getFid());
                                cloudDiskFile12.setMirrorConfig(C2987b.m4488i(this.f35820J.getFid()));
                            } else {
                                cloudDiskFile12.setIsMirror(0);
                            }
                        } else {
                            cloudDiskFile12.setParentPath(jSONObject.toString());
                            cloudDiskFile12.setParent(this.f35855s);
                            cloudDiskFile12.setCfid(resid);
                            cloudDiskFile12.setCloudUserId(AccountManager.m97946E().m97969F().getPuid());
                            cloudDiskFile12.setCloudType(this.f35823M);
                            if (this.f35819I == 1) {
                                cloudDiskFile12.setIsMirror(1);
                                cloudDiskFile12.setFid(this.f35820J.getFid());
                                cloudDiskFile12.setMirrorConfig(C2987b.m4488i(this.f35820J.getFid()));
                            } else {
                                cloudDiskFile12.setIsMirror(0);
                            }
                        }
                    }
                    if (this.f35810A == 1) {
                        if (this.f35855s == null && m40480fc() && cloudListResponse.getShareCount() > 0) {
                            this.f35861y = true;
                            CloudDiskFile1 cloudDiskFile1M40527wb = m40527wb("");
                            if (cloudListResponse.getData() != null) {
                                if (!m40532xc()) {
                                    cloudListResponse.getData().add(0, cloudDiskFile1M40527wb);
                                }
                                cloudListResponse.setData(cloudListResponse.getData());
                            }
                        }
                        C38143c.m157057b(getContext()).m157060e(AccountManager.m97946E().m97969F().getPuid(), this.f35823M, resid, cloudListResponse.getData());
                        return cloudListResponse;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return cloudListResponse;
    }

    /* renamed from: Nb */
    public static List<String> m40433Nb() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000006");
        arrayList.add("100000017");
        arrayList.add("100000019");
        arrayList.add("100000018");
        arrayList.add("100000020");
        arrayList.add("100000021");
        arrayList.add("100000015");
        arrayList.add("100000022");
        return arrayList;
    }

    /* renamed from: Qc */
    private void m40441Qc(CloudDiskFile1 cloudDiskFile1) {
        ArrayList arrayList = new ArrayList();
        int iIndexOf = 0;
        for (CloudDiskFile1 cloudDiskFile12 : this.f35852p) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rb */
    public C37627i m40444Rb(String menu, int backgroundColor) {
        this.f35827P0.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f35827P0.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rc */
    public void m40445Rc(CloudDiskFile1 deleteDiskFile) {
        Iterator<CloudDiskFile1> it = this.f35852p.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (C26117w.m106852d(deleteDiskFile.getResid(), it.next().getResid())) {
                it.remove();
                this.f35854r.notifyDataSetChanged();
                break;
            }
        }
        m40448Sc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ub */
    public List<Object> m40453Ub() {
        return this.f35816F.m31277j();
    }

    /* renamed from: Wb */
    private String m40459Wb(List<CloudDiskFile1> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            CloudDiskFile1 cloudDiskFile1 = list.get(i11);
            if (!cloudDiskFile1.isIsfile()) {
                if (i11 == list.size() - 1) {
                    sb2.append(cloudDiskFile1.getResid() + "");
                } else {
                    sb2.append(cloudDiskFile1.getResid() + ",");
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wc */
    public void m40460Wc(CloudDiskFile1 item) {
        this.f35816F.m31281s(item, new C10644p());
    }

    /* renamed from: Xb */
    private List<String> m40463Xb() {
        if (this.f35857u != 1) {
            return new ArrayList();
        }
        DataSelector<Object> dataSelector = this.f35816F;
        if (dataSelector == null || !(dataSelector.m31278k() instanceof CloudSelectRules)) {
            return new ArrayList();
        }
        List<String> arrayList = ((CloudSelectRules) this.f35816F.m31278k()) == null ? new ArrayList<>() : ((CloudSelectRules) this.f35816F.m31278k()).getSubscribeCloudSupportExp();
        List<String> arrayList2 = ((CloudSelectRules) this.f35816F.m31278k()) == null ? new ArrayList<>() : ((CloudSelectRules) this.f35816F.m31278k()).getSupportExp();
        if (arrayList2 == null) {
            arrayList2 = new ArrayList<>();
        }
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ac */
    public void m40470ac(List<CloudDiskFile1> data) {
        if (data == null || data.isEmpty()) {
            return;
        }
        for (CloudDiskFile1 cloudDiskFile1 : data) {
            for (CloudDiskFile1 cloudDiskFile12 : this.f35852p) {
                if (Objects.equals(cloudDiskFile1.getResid(), cloudDiskFile12.getResid())) {
                    cloudDiskFile12.setDuration(cloudDiskFile1.getDuration());
                }
            }
        }
        this.f35854r.notifyDataSetChanged();
    }

    /* renamed from: db */
    private void m40476db() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f35847k = loadMoreFooter;
        this.f35842f.m131409b(loadMoreFooter);
        this.f35842f.setLoadMoreView(this.f35847k);
        this.f35842f.setAutoLoadMore(true);
        this.f35847k.mo31679a(this.f35830S);
        this.f35842f.setLoadMoreListener(this.f35830S);
        this.f35847k.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: eb */
    public void m40478eb(CloudDiskFile1 item) {
        this.f35816F.m31270b(item, new C10642o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fc */
    public boolean m40480fc() {
        return this.f35823M != CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal();
    }

    /* renamed from: fd */
    private void m40481fd(final CloudDiskFile1 cloudDiskFile) throws Resources.NotFoundException {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        String string = getResources().getString(C8207R.string.cloud_delete);
        if (cloudDiskFile.getShareInfo() != null && C10355f0.m39499p0(cloudDiskFile)) {
            string = getResources().getString(C8207R.string.cloud_delete_personal_share);
        }
        customerDialog.m24858C(string);
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC10639m0());
        customerDialog.m24869N(getResources().getString(C25727R.string.delete), new DialogInterfaceOnClickListenerC10641n0(cloudDiskFile));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gc */
    public boolean m40483gc(CloudDiskFile1 item) {
        for (Object obj : this.f35816F.m31277j()) {
            if (!(obj instanceof Resource) && (obj instanceof CloudDiskFile1) && C26117w.m106852d(item.getResid(), ((CloudDiskFile1) obj).getResid())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public void m40485hb() {
        Intent intent = new Intent(getContext(), (Class<?>) CloudBatchEditActivity.class);
        CloudBatchEditActivity.Params params = new CloudBatchEditActivity.Params();
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null) {
            cloudDiskFile1 = this.f35856t;
        }
        intent.putExtra("params", params.setFolder(cloudDiskFile1).setYunPanType(this.f35823M).setFid(this.f35824N).setMirrorConfig(this.f35820J).setList(m40551Jb()));
        startActivityForResult(intent, f35789a1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hd */
    public void m40486hd() {
        if (this.f35855s == null) {
            return;
        }
        try {
            DialogC39284e dialogC39284e = new DialogC39284e(getContext());
            dialogC39284e.m159891g(this.f35855s.getName(), this.f35855s.getShareInfo().getRw().getInviteCode(), this.f35855s.getShareInfo().getRw().getJoinpage());
            dialogC39284e.show();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: id */
    public void m40488id() {
        if (this.f35852p.isEmpty()) {
            this.f35844h.setVisibility(0);
            this.f35844h.setOnClickListener(this.f35836Y);
        } else {
            this.f35842f.m131416n(0, "加载出错了!");
            this.f35847k.m31682d();
            m40539zc();
        }
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.title_bar);
        this.f35850n = cToolbar;
        cToolbar.setOnActionClickListener(this.f35834W);
        this.f35850n.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.mipmap.public_ic_share_blue_24dp, 0, 0, 0);
        this.f35850n.getLeftAction().setContentDescription(getResources().getString(C8207R.string.accessibility_back_content_description));
        if (this.f35855s != null) {
            this.f35850n.getTitleView().setText(this.f35855s.getName());
        } else if (m40480fc()) {
            this.f35850n.getTitleView().setText(getContext().getResources().getString(C8207R.string.cloud_disk));
        } else if (C33960f.m137137m(this.f35825O)) {
            this.f35850n.getTitleView().setText(this.f35825O);
        } else {
            this.f35850n.getTitleView().setText(getContext().getResources().getString(C8207R.string.cloud_disk_unit_share));
        }
        View viewFindViewById = view.findViewById(C8207R.id.loading_view);
        this.f35843g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.reload_view);
        this.f35844h = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        View viewFindViewById3 = view.findViewById(C8207R.id.empty_view);
        this.f35845i = viewFindViewById3;
        this.f35851o = (TextView) viewFindViewById3.findViewById(C8207R.id.tvNoDataTip);
        View viewFindViewById4 = view.findViewById(C8207R.id.tv_select_no_file_tip);
        this.f35848l = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        this.f35845i.setVisibility(8);
        this.f35842f = (SwipeRecyclerView) view.findViewById(C8207R.id.recycler_view);
        this.f35842f.setLayoutManager(new LinearLayoutManager(getContext()));
        if (this.f35857u == 0 && this.f35859w != 20498) {
            this.f35842f.setSwipeMenuCreator(this.f35813C0);
            this.f35842f.setOnItemMenuClickListener(this.f35840c0);
        }
        StiffSearchBar stiffSearchBar = new StiffSearchBar(getActivity());
        this.f35849m = stiffSearchBar;
        stiffSearchBar.setOnClickListener(this.f35836Y);
        this.f35842f.m131410c(this.f35849m);
        int i11 = this.f35859w;
        if (i11 == 20497) {
            this.f35849m.m93833a();
            this.f35850n.setVisibility(8);
        } else if (i11 == 20498) {
            this.f35849m.m93833a();
            this.f35850n.setVisibility(0);
            m40416I8(-1);
        } else {
            this.f35849m.m93836d();
            m40416I8(0);
            this.f35850n.setVisibility(0);
        }
        m40476db();
        this.f35842f.setOnItemClickListener(this.f35839b0);
        this.f35842f.addOnScrollListener(new C10625g());
        this.f35842f.setOnItemLongClickListener(this.f35832U);
        CloudListAdapter cloudListAdapter = new CloudListAdapter(getContext(), this.f35852p);
        this.f35854r = cloudListAdapter;
        cloudListAdapter.m40718n0(this.f35833V);
        if (this.f35857u == 1 && (this.f35816F.m31278k() instanceof CloudSelectRules)) {
            this.f35854r.m40682E(((CloudSelectRules) this.f35816F.m31278k()) == null ? 0 : ((CloudSelectRules) this.f35816F.m31278k()).getChooseSuKe());
            this.f35854r.m40715k0(m40532xc());
            this.f35854r.m40737y0(this.f35816F.m31278k() != null ? this.f35816F.m31278k().isSingle() : false);
        }
        this.f35854r.m40693O(this.f35857u);
        this.f35854r.m40675A0(m40463Xb());
        this.f35854r.m40678C(m40425Kb());
        this.f35854r.m40695Q(this.f35826P);
        this.f35854r.m40679C0(this.f35860x);
        this.f35854r.m40722p0(this.f35855s);
        this.f35842f.setAdapter(this.f35854r);
        m40577cd();
    }

    /* renamed from: lb */
    private void m40496lb(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof CloudDiskFile1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                if (!C10355f0.m39491l0(cloudDiskFile1) && (C10355f0.m39513w0(cloudDiskFile1) || C10355f0.m39469a0(cloudDiskFile1) || C10355f0.m39455N(cloudDiskFile1) || C10355f0.m39466Y(cloudDiskFile1))) {
                    IllegalParams illegalParams = new IllegalParams();
                    illegalParams.setFileName(cloudDiskFile1.getName());
                    illegalParams.setObjectId(cloudDiskFile1.getObjectId());
                    arrayList.add(illegalParams);
                }
            }
        }
        if (C33960f.m137131g(arrayList)) {
            return;
        }
        C38141a.m157018b().m157019a(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid(), arrayList);
    }

    /* renamed from: qb */
    private void m40508qb() {
        boolean z11;
        int i11;
        ArrayList arrayList = new ArrayList();
        DataSelector<Object> dataSelector = this.f35816F;
        if (dataSelector == null || dataSelector.m31278k() == null || !(this.f35816F.m31278k() instanceof CloudSelectRules)) {
            z11 = false;
            i11 = 100;
        } else {
            CloudSelectRules cloudSelectRules = (CloudSelectRules) this.f35816F.m31278k();
            int maxCount = this.f35816F.m31278k().getMaxCount();
            List<String> subscribeSupportExp = cloudSelectRules.getSubscribeSupportExp();
            boolean zIsResourceFolderSelectable = cloudSelectRules.isResourceFolderSelectable();
            if (subscribeSupportExp != null) {
                arrayList.addAll(subscribeSupportExp);
            }
            z11 = zIsResourceFolderSelectable;
            i11 = maxCount;
        }
        if (arrayList.isEmpty()) {
            arrayList.add("100000001");
            arrayList.add("100000006");
            arrayList.add("100000017");
            arrayList.add("100000019");
            arrayList.add("100000018");
            arrayList.add("100000020");
            arrayList.add("100000021");
            arrayList.add("100000015");
            arrayList.add("100000028");
            arrayList.add("100000022");
            arrayList.add("100000026");
            arrayList.add("100000023");
        }
        Context context = getContext();
        int iOrdinal = ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal();
        DataSelector<Object> dataSelector2 = this.f35816F;
        Intent intentM84848Aa = ResourceSelectorFragment.m84848Aa(context, iOrdinal, z11, i11, arrayList, dataSelector2 == null ? "" : dataSelector2.m31279n());
        if (intentM84848Aa != null) {
            startActivityForResult(intentM84848Aa, 20739);
        }
        C21592x.m85366d().m85374i(this.f35837Z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qd */
    public void m40509qd() {
        this.f35850n.getRightAction().setEnabled(false);
        this.f35850n.getRightAction().setClickable(false);
        if (C33960f.m137133i()) {
            return;
        }
        this.f35850n.getRightAction().setClickable(false);
        this.f35850n.getRightAction().setEnabled(false);
        List<Object> listM31277j = this.f35816F.m31277j();
        ArrayList arrayList = new ArrayList();
        if (this.f35816F.m31278k() instanceof CloudSelectRules) {
            if (((CloudSelectRules) this.f35816F.m31278k()).getNeedOriginalData() == 1) {
                arrayList.addAll(listM31277j);
            } else {
                for (Object obj : listM31277j) {
                    if (obj instanceof CloudDiskFile1) {
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                        if (C10355f0.m39491l0(cloudDiskFile1)) {
                            arrayList.add((Resource) C0133a.m637b(cloudDiskFile1.getExtinfo(), Resource.class));
                        } else {
                            arrayList.add(obj);
                        }
                    } else if (obj instanceof Resource) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        m40496lb(listM31277j);
        this.f35816F.m31274f();
        this.f35816F.m31271c(arrayList, null);
        DataSelector.m31246M(this.f35816F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rb */
    public void m40512rb() {
        Intent intent = new Intent(getContext(), (Class<?>) VideoSelectActivity.class);
        intent.putExtra(AndroidReferenceMatchers.MEIZU, 3);
        intent.putExtra("compress", false);
        intent.putExtra("limitVideoSize", false);
        startActivityForResult(intent, f35808t1);
    }

    /* renamed from: rd */
    private void m40513rd() {
        HashMap map = new HashMap();
        String strM40419Ib = m40419Ib();
        if (C33960f.m137127c(strM40419Ib)) {
            return;
        }
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("resArray", strM40419Ib);
        ((InterfaceC35306b) C32535s.m132429a().m135176k(new C10619e()).m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140572i0(map).observe(this, new C10616d());
    }

    /* renamed from: sd */
    private void m40516sd(CloudDiskFile1 editFile) {
        this.f35852p.add(0, editFile);
        this.f35854r.notifyDataSetChanged();
        m40448Sc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vc */
    public void m40524vc() {
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null || cloudDiskFile1.getShareInfo() == null || this.f35859w == 20498) {
            return;
        }
        ((InterfaceC35306b) C32535s.m132429a().m135176k(new C10618d1()).m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140588n1(AccountManager.m97946E().m97969F().getPuid(), this.f35855s.getShareInfo().getShareid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudFragment.m40492k9(this.f36310a, (C32518b) obj);
            }
        });
    }

    /* renamed from: wb */
    private CloudDiskFile1 m40527wb(String curDir) {
        CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
        cloudDiskFile1.setResid("-1000");
        cloudDiskFile1.setRestype(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name());
        cloudDiskFile1.setShareInfo(new FolderShare());
        cloudDiskFile1.setName(getString(C8207R.string.cloud_share_to_me));
        if (C26117w.m106867s(curDir)) {
            curDir = "0";
        }
        cloudDiskFile1.setCfid(curDir);
        cloudDiskFile1.setCloudUserId(AccountManager.m97946E().m97969F().getPuid());
        cloudDiskFile1.setCloudType(this.f35823M);
        cloudDiskFile1.setIsfile(false);
        return cloudDiskFile1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xb */
    public void m40531xb() {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateSubjectActivity.class);
        intent.putExtra("type", CreateSubjectActivity.f78502A);
        CloudDiskFile1 cloudDiskFile1 = this.f35856t;
        intent.putExtra("folderResId", (cloudDiskFile1 == null && (cloudDiskFile1 = this.f35855s) == null) ? "" : cloudDiskFile1.getResid());
        startActivity(intent);
    }

    /* renamed from: xc */
    private boolean m40532xc() {
        DataSelector<Object> dataSelector;
        return this.f35857u == 1 && (dataSelector = this.f35816F) != null && (dataSelector.m31278k() instanceof CloudSelectRules) && ((CloudSelectRules) this.f35816F.m31278k()).getNeedOriginalData() == 1;
    }

    /* renamed from: yc */
    public static CloudFragment m40536yc(Bundle arguments) {
        CloudFragment cloudFragment = new CloudFragment();
        cloudFragment.setArguments(arguments);
        return cloudFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zc */
    public void m40539zc() {
        RecyclerView.LayoutManager layoutManager = this.f35842f.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            this.f35842f.getFooterCount();
            this.f35842f.getHeaderCount();
            if (this.f35854r.getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
                this.f35847k.m31681c();
            } else {
                this.f35847k.m31683e();
            }
        }
    }

    /* renamed from: Bb */
    public final void m40542Bb(CloudDiskFile1 cloudDiskFile) {
        try {
            CloudDiskFile1 cloudDiskFile1 = this.f35855s;
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135176k(new C10663y0()).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140573i1(AccountManager.m97946E().m97969F().getPuid(), (cloudDiskFile1 == null || cloudDiskFile1.getShareInfo() == null) ? cloudDiskFile.getShareInfo().getRw().getShareid() : this.f35855s.getShareInfo().getRw().getShareid(), cloudDiskFile.getResid()).observe(this, new C10661x0(cloudDiskFile));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Bc */
    public final void m40543Bc() {
        UnitCloudAuthUsersActivity.Params params = new UnitCloudAuthUsersActivity.Params();
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null) {
            cloudDiskFile1 = this.f35856t;
        }
        params.setFolder(cloudDiskFile1).setFid(this.f35824N).setMirrorConfig(this.f35820J);
        UnitCloudAuthUsersActivity.m40918n5(this, params);
    }

    /* renamed from: Cb */
    public final void m40544Cb(CloudDiskFile1 cloudDiskFile) {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135176k(new C10659w0()).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140526P0(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile.getShareInfo() != null ? cloudDiskFile.getShareInfo().getRw().getShareid() : "").observe(this, new C10657v0(cloudDiskFile));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Fc */
    public final void m40547Fc(CloudDiskFile1 folder) {
        UnitCloudAuthUsersActivity.Params params = new UnitCloudAuthUsersActivity.Params();
        params.setParent(this.f35855s).setFolder(folder).setFid(this.f35824N).setMirrorConfig(this.f35820J);
        UnitCloudAuthUsersActivity.m40918n5(this, params);
    }

    /* renamed from: Gc */
    public final void m40548Gc(CloudDiskFile1 folder) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", folder);
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 != null) {
            folder.setShareInfo(cloudDiskFile1.getShareInfo());
        }
        bundle.putInt("editMode", this.f35857u);
        bundle.putInt("comeFrom", 0);
        bundle.putString("fid", this.f35824N);
        bundle.putInt("folderEnable", this.f35826P);
        bundle.putInt(f35806r1, this.f35823M);
        bundle.putBoolean(f35807s1, this.f35860x);
        bundle.putInt("titleClickAble", this.f35828Q);
        bundle.putParcelable("mirrorConfig", this.f35820J);
        Intent intent = new Intent(getContext(), (Class<?>) CloudFileListActivity.class);
        intent.putExtras(bundle);
        if (this.f35857u == 1) {
            startActivityForResult(DataSelector.m31251h(new C10665z0(intent), this.f35816F), 20738);
        } else {
            startActivityForResult(intent, 20738);
        }
    }

    /* renamed from: Hb */
    public final void m40549Hb(List<CloudDiskFile1> list) {
        DataSelector<Object> dataSelector = this.f35816F;
        if (dataSelector == null) {
            return;
        }
        List<String> arrayList = ((CloudSelectRules) dataSelector.m31278k()) == null ? new ArrayList<>() : ((CloudSelectRules) this.f35816F.m31278k()).getSubscribeCloudSupportExp();
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<CloudDiskFile1> it = list.iterator();
        while (it.hasNext()) {
            CloudDiskFile1 next = it.next();
            if (next.isIsfile()) {
                String suffix = next.getSuffix();
                if (StringUtils.isEmpty(suffix)) {
                    String name = next.getName();
                    if (!C26117w.m106867s(name)) {
                        name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
                    }
                }
                if (!m40576cc(arrayList, suffix)) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: Hc */
    public final void m40550Hc() {
        int i11 = this.f35857u;
        if (i11 != 0) {
            if (i11 == 1) {
                m40508qb();
            }
        } else {
            Intent intent = new Intent(getActivity(), (Class<?>) ResourceActivity.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("isShowBackBtn", true);
            intent.putExtra("args", bundle);
            startActivity(intent);
        }
    }

    /* renamed from: Jb */
    public final ArrayList<CloudDiskFile1> m40551Jb() {
        ArrayList<CloudDiskFile1> arrayList = new ArrayList<>();
        for (CloudDiskFile1 cloudDiskFile1 : this.f35852p) {
            if (!C26117w.m106852d(f35803o1, cloudDiskFile1.getResid()) && !"-1000".equals(cloudDiskFile1.getResid())) {
                arrayList.add(cloudDiskFile1);
            }
        }
        return arrayList;
    }

    /* renamed from: Kc */
    public final CloudBaseResponse m40553Kc(String ss2) {
        return (CloudBaseResponse) C0133a.m637b(ss2, CloudBaseResponse.class);
    }

    /* renamed from: Lb */
    public final ArrayList<CategoryOption> m40554Lb() {
        ArrayList<CategoryOption> arrayList = new ArrayList<>();
        if (!m40480fc()) {
            arrayList.add(m40555Mb(0, getContext().getString(C8207R.string.cloud_category_image), C8207R.drawable.ic_category_imgage));
            arrayList.add(m40555Mb(0, getContext().getString(C8207R.string.cloud_category_music), C8207R.drawable.ic_category_music));
            arrayList.add(m40555Mb(0, getContext().getString(C8207R.string.cloud_category_video), C8207R.drawable.ic_category_video));
            arrayList.add(m40555Mb(0, getContext().getString(C8207R.string.cloud_category_document), C8207R.drawable.ic_category_pdf));
            arrayList.add(m40555Mb(0, getContext().getString(C8207R.string.cloud_category_other), C8207R.drawable.ic_category_other));
            return arrayList;
        }
        arrayList.add(m40555Mb(1, getContext().getString(C8207R.string.cloud_category_ppt), C8207R.drawable.ic_category_ppt));
        arrayList.add(m40555Mb(1, getContext().getString(C8207R.string.cloud_category_word), C8207R.drawable.ic_category_word));
        arrayList.add(m40555Mb(1, getContext().getString(C8207R.string.cloud_category_excel), C8207R.drawable.ic_category_excel));
        arrayList.add(m40555Mb(1, getContext().getString(C8207R.string.cloud_category_pdf), C8207R.drawable.ic_category_pdf));
        arrayList.add(m40559Ob(100));
        arrayList.add(m40555Mb(2, getContext().getString(C8207R.string.cloud_category_image), C8207R.drawable.ic_category_imgage));
        arrayList.add(m40555Mb(2, getContext().getString(C8207R.string.cloud_category_video), C8207R.drawable.ic_category_video));
        arrayList.add(m40555Mb(2, getContext().getString(C8207R.string.cloud_category_music), C8207R.drawable.ic_category_music));
        arrayList.add(m40555Mb(2, getContext().getString(C8207R.string.cloud_category_zip), C8207R.drawable.ic_category_zip));
        arrayList.add(m40555Mb(2, getContext().getString(C8207R.string.cloud_category_epub), C8207R.drawable.ic_category_epub));
        arrayList.add(m40555Mb(2, getContext().getString(C8207R.string.cloud_category_apk), C8207R.drawable.ic_category_apk));
        arrayList.add(m40559Ob(200));
        arrayList.add(m40559Ob(200));
        arrayList.add(m40559Ob(100));
        arrayList.add(m40555Mb(3, getContext().getString(C8207R.string.cloud_category_special), C8207R.drawable.ic_category_special));
        arrayList.add(m40555Mb(3, getContext().getString(C8207R.string.cloud_category_qikan), C8207R.drawable.ic_category_qikan));
        arrayList.add(m40555Mb(3, getContext().getString(C8207R.string.cloud_category_newspaper), C8207R.drawable.ic_category_newspaper));
        arrayList.add(m40555Mb(3, getContext().getString(C8207R.string.cloud_category_note), C8207R.drawable.ic_category_note));
        arrayList.add(m40555Mb(3, getContext().getString(C8207R.string.cloud_category_topic), C8207R.drawable.ic_category_topic));
        arrayList.add(m40555Mb(3, getContext().getString(C8207R.string.cloud_category_tiku), C8207R.drawable.ic_category_tiku));
        arrayList.add(m40555Mb(3, getContext().getString(C8207R.string.cloud_category_other), C8207R.drawable.ic_category_other));
        return arrayList;
    }

    /* renamed from: Mb */
    public final CategoryOption m40555Mb(int gourpId, String title, int icon) {
        CategoryOption categoryOption = new CategoryOption();
        categoryOption.setTitle(title);
        categoryOption.setGroupId(gourpId);
        categoryOption.setIcon(icon);
        return categoryOption;
    }

    /* renamed from: Mc */
    public final UnitCloudSaveResponse m40556Mc(String ss2) {
        return (UnitCloudSaveResponse) C0133a.m637b(ss2, UnitCloudSaveResponse.class);
    }

    /* renamed from: N8 */
    public void m40557N8(String keyword) {
        String strM140493x;
        DataSelector<Object> dataSelector;
        if (!C26117w.m106852d(this.f35814D, keyword)) {
            this.f35812C = 1;
        }
        this.f35814D = keyword;
        this.f35854r.m40696R(this.f35859w);
        this.f35854r.m40713i0(this.f35814D);
        if (C26117w.m106865q(keyword)) {
            return;
        }
        int i11 = this.f35812C;
        if (m40480fc()) {
            int chooseResource = (this.f35857u == 1 && (dataSelector = this.f35816F) != null && (dataSelector.m31278k() instanceof CloudSelectRules)) ? ((CloudSelectRules) this.f35816F.m31278k()).getChooseResource() : 1;
            CloudDiskFile1 cloudDiskFile1 = this.f35855s;
            if (cloudDiskFile1 == null || C10355f0.m39497o0(cloudDiskFile1)) {
                String puid = AccountManager.m97946E().m97969F().getPuid();
                CloudDiskFile1 cloudDiskFile12 = this.f35855s;
                strM140493x = C35305a.m140475f(puid, keyword, 100, i11, cloudDiskFile12 != null ? cloudDiskFile12.getResid() : "0", chooseResource);
            } else {
                String puid2 = AccountManager.m97946E().m97969F().getPuid();
                String shareid = this.f35855s.getShareInfo().getShareid();
                CloudDiskFile1 cloudDiskFile13 = this.f35855s;
                strM140493x = C35305a.m140479j(puid2, keyword, shareid, 100, i11, cloudDiskFile13 != null ? cloudDiskFile13.getResid() : "0", chooseResource);
            }
        } else {
            strM140493x = C35305a.m140493x(AccountManager.m97946E().m97969F().getPuid(), keyword, 100, i11, this.f35824N);
        }
        ((InterfaceC35306b) C32535s.m132429a().m135176k(new C10609a1()).m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140527Q(strM140493x).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudFragment.m40501o9(this.f36311a, (C32518b) obj);
            }
        });
    }

    /* renamed from: Nc */
    public final void m40558Nc() {
        String resid;
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null) {
            CloudDiskFile1 cloudDiskFile12 = this.f35856t;
            resid = cloudDiskFile12 != null ? cloudDiskFile12.getResid() : "0";
        } else {
            resid = cloudDiskFile1.getResid();
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM140480k = m40480fc() ? C10355f0.m39501q0(this.f35855s) ? C35305a.m140480k(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig()), this.f35855s.getResid(), this.f35855s.getShareInfo().getRw().getShareid(), 100) : C35305a.m140484o(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig()), resid, 100) : C35305a.m140494y(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig()), resid, 100, this.f35824N);
        if (C26117w.m106865q(strM140480k)) {
            return;
        }
        webViewerParams.setUrl(strM140480k);
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f35788Z0);
    }

    /* renamed from: Ob */
    public final CategoryOption m40559Ob(int id2) {
        CategoryOption categoryOption = new CategoryOption();
        categoryOption.setOptionId(id2);
        return categoryOption;
    }

    /* renamed from: Qb */
    public int m40562Qb() {
        int iIndexOf = 0;
        if (this.f35852p.isEmpty()) {
            return 0;
        }
        Iterator<CloudDiskFile1> it = this.f35852p.iterator();
        int iIndexOf2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CloudDiskFile1 next = it.next();
            if (!next.isIsfile()) {
                iIndexOf2 = this.f35852p.indexOf(next);
            }
            if (next.isIsfile()) {
                iIndexOf = this.f35852p.indexOf(next);
                break;
            }
        }
        if (iIndexOf2 + 1 == 10) {
            return -1;
        }
        return iIndexOf;
    }

    /* renamed from: Sb */
    public final String m40563Sb() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f35852p.size(); i11++) {
            if (i11 == this.f35852p.size() - 1) {
                sb2.append(this.f35852p.get(i11).getResid() + "");
            } else {
                sb2.append(this.f35852p.get(i11).getResid() + ",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: Tb */
    public final String m40564Tb(List<CloudDiskFile1> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            CloudDiskFile1 cloudDiskFile1 = list.get(i11);
            if (i11 == list.size() - 1) {
                sb2.append(cloudDiskFile1.getResid() + "");
            } else {
                sb2.append(cloudDiskFile1.getResid() + ",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: Tc */
    public final void m40565Tc() {
        try {
            if (C10355f0.m39471b0(this.f35855s) || System.currentTimeMillis() <= this.f35855s.getShareInfo().getRw().getEndTime()) {
                return;
            }
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135176k(new C10624f1()).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140499C(AccountManager.m97946E().m97969F().getPuid(), this.f35855s.getShareInfo().getShareid()).observe(this, new C10621e1());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Uc */
    public void m40566Uc() {
        if (this.f35857u != 0) {
            this.f35850n.getRightAction().setVisibility(8);
            this.f35850n.getRightAction2().setVisibility(0);
            this.f35850n.getRightAction().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            if (isAdded()) {
                if (m40453Ub().isEmpty()) {
                    this.f35850n.getRightAction2().setText(getString(C8207R.string.comment_ok));
                    this.f35850n.getRightAction2().setTextColor(getResources().getColor(C8207R.color.normal_gray));
                } else {
                    this.f35850n.getRightAction2().setText(getString(C8207R.string.comment_ok) + "(" + m40453Ub().size() + ")");
                    this.f35850n.getRightAction2().setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
                }
                this.f35850n.setOnActionClickListener(this.f35834W);
                return;
            }
            return;
        }
        if (m40580ec(this.f35855s)) {
            this.f35850n.getRightAction2().setVisibility(8);
            int i11 = this.f35829R;
            if (i11 == 0) {
                this.f35850n.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.cloud_icon_list_2_grid, 0, 0, 0);
                this.f35850n.getRightAction().setVisibility(0);
                return;
            } else {
                if (i11 == 1) {
                    this.f35850n.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.cloud_icon_grid_2_list, 0, 0, 0);
                    this.f35850n.getRightAction().setVisibility(0);
                    return;
                }
                return;
            }
        }
        if (!m40480fc()) {
            this.f35850n.getRightAction2().setActionIcon(this.f35850n.getIconMore());
            this.f35850n.getRightAction().setVisibility(8);
            this.f35850n.setOnActionClickListener(this.f35834W);
            if (this.f35821K != null) {
                this.f35850n.getRightAction2().setVisibility(0);
                return;
            } else {
                this.f35850n.getRightAction2().setVisibility(8);
                return;
            }
        }
        m40597md();
        if (this.f35855s == null) {
            m40416I8(0);
            this.f35850n.getRightAction2().setActionIcon(this.f35850n.getIconMore());
            this.f35850n.getRightAction2().setVisibility(0);
            this.f35850n.getRightAction().setVisibility(8);
        } else if (this.f35859w != 20498) {
            this.f35850n.getRightAction2().setActionIcon(this.f35850n.getIconMore());
            this.f35850n.getRightAction2().setVisibility(0);
            int i12 = this.f35829R;
            if (i12 == 0) {
                this.f35850n.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.cloud_icon_list_2_grid, 0, 0, 0);
                this.f35850n.getRightAction().setVisibility(0);
            } else if (i12 == 1) {
                this.f35850n.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.cloud_icon_grid_2_list, 0, 0, 0);
                this.f35850n.getRightAction().setVisibility(0);
            }
        } else {
            this.f35850n.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.mipmap.public_ic_share_blue_24dp, 0, 0, 0);
            this.f35850n.getRightAction().setVisibility(0);
            this.f35850n.getRightAction2().setVisibility(0);
            this.f35850n.getRightAction2().setActionIcon(this.f35850n.getIconMore());
            List<CloudDiskFile1> list = this.f35852p;
            if (list != null && !list.isEmpty()) {
                if (this.f35855s.getShareInfo() == null || !C26117w.m106852d(this.f35855s.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid())) {
                    this.f35850n.getRightAction2().setVisibility(0);
                } else {
                    this.f35850n.getRightAction2().setVisibility(8);
                }
            }
        }
        this.f35850n.setOnActionClickListener(this.f35834W);
    }

    /* renamed from: Vb */
    public final int m40567Vb() {
        DataSelector<Object> dataSelector;
        if (!(this.f35816F.m31278k() instanceof CloudSelectRules) || (dataSelector = this.f35816F) == null || dataSelector.m31278k() == null) {
            return 10;
        }
        return this.f35816F.m31278k().getMaxCount();
    }

    /* renamed from: Xc */
    public final void m40568Xc() {
        if (this.f35857u != 1) {
            if (this.f35859w == 20498) {
                m40561Pc();
                return;
            } else {
                m40436Oc();
                return;
            }
        }
        List<Object> listM40453Ub = m40453Ub();
        if (listM40453Ub.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM40453Ub) {
            if (obj instanceof CloudDiskFile1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                if (!cloudDiskFile1.isIsfile()) {
                    arrayList.add(cloudDiskFile1);
                }
            }
        }
        if (arrayList.isEmpty()) {
            m40509qd();
        } else {
            m40491jc(arrayList);
        }
    }

    /* renamed from: bd */
    public final void m40575bd(List<CloudDiskFile1> chooseList) {
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135176k(new C10629h0()).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140586n(AccountManager.m97946E().m97969F().getPuid(), m40564Tb(chooseList), AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1 == null ? "0" : cloudDiskFile1.getResid(), this.f35824N).observe(this, new C10623f0());
    }

    /* renamed from: cd */
    public final void m40577cd() {
        if (this.f35855s != null) {
            if (this.f35829R == 1) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
                staggeredGridLayoutManager.setGapStrategy(0);
                this.f35842f.setLayoutManager(staggeredGridLayoutManager);
                GridLayoutItemDecoration gridLayoutItemDecoration = this.f35835X;
                if (gridLayoutItemDecoration != null) {
                    this.f35842f.removeItemDecoration(gridLayoutItemDecoration);
                }
                GridLayoutItemDecoration gridLayoutItemDecoration2 = new GridLayoutItemDecoration(getContext(), C8207R.drawable.item_divider_white);
                this.f35835X = gridLayoutItemDecoration2;
                this.f35842f.addItemDecoration(gridLayoutItemDecoration2);
                this.f35842f.invalidateItemDecorations();
            } else {
                GridLayoutItemDecoration gridLayoutItemDecoration3 = this.f35835X;
                if (gridLayoutItemDecoration3 != null) {
                    this.f35842f.removeItemDecoration(gridLayoutItemDecoration3);
                }
                this.f35842f.setLayoutManager(new LinearLayoutManager(getContext()));
            }
            m40566Uc();
            this.f35854r.m40674A(this.f35829R);
            this.f35842f.setAdapter(this.f35854r);
            this.f35854r.notifyDataSetChanged();
        }
    }

    /* renamed from: dd */
    public final void m40579dd() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f35855s);
        if (this.f35859w == 20498) {
            CloudDiskFile1 cloudDiskFile1 = this.f35855s;
            if (cloudDiskFile1 == null || cloudDiskFile1.getShareInfo() == null) {
                return;
            }
            m40581ed(this.f35855s.getShareInfo());
            return;
        }
        FolderShare folderShare = this.f35817G;
        if (folderShare != null) {
            m40581ed(folderShare);
        } else {
            m40491jc(arrayList);
        }
    }

    /* renamed from: ec */
    public final boolean m40580ec(CloudDiskFile1 folder) {
        return folder != null && C26117w.m106852d("-1000", folder.getResid());
    }

    /* renamed from: ed */
    public final void m40581ed(FolderShare share) {
        FolderShare shareInfo = this.f35855s.getShareInfo();
        String restype = this.f35855s.getRestype();
        this.f35855s.setShareInfo(share);
        this.f35855s.setRestype(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_FOLDER.name());
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(38);
        sourceData.setCloudDiskFile(this.f35855s);
        sourceData.setUser(AccountManager.m97946E().m97969F());
        C13449m.m51823M(getContext(), sourceData);
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null || shareInfo == null) {
            return;
        }
        cloudDiskFile1.setShareInfo(shareInfo);
        this.f35855s.setRestype(restype);
    }

    /* renamed from: gb */
    public final void m40583gb() {
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null) {
            return;
        }
        Resource resourceM39486j = C10355f0.m39486j(cloudDiskFile1);
        Context applicationContext = getContext().getApplicationContext();
        C20740h.m82046l().m82056j(applicationContext, resourceM39486j).observe(this, new C10617d0(applicationContext));
    }

    /* renamed from: gd */
    public final boolean m40584gd() {
        CloudDiskFile1 cloudDiskFile1;
        return this.f35818H == 1 || !((cloudDiskFile1 = this.f35855s) == null || cloudDiskFile1.getShareInfo() == null || !Objects.equals(this.f35855s.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid()));
    }

    /* renamed from: hc */
    public final void m40585hc(boolean refresh) {
        int i11 = this.f35859w;
        if (i11 == 20497) {
            m40557N8(this.f35814D);
        } else if (i11 == 20498) {
            m40606qc(refresh);
        } else {
            m40587ic(refresh);
        }
    }

    /* renamed from: kb */
    public final void m40590kb() {
        if (this.f35829R == 0) {
            this.f35829R = 1;
        } else {
            this.f35829R = 0;
        }
        C33967m.m137216w(getContext(), f35804p1, f35805q1 + AccountManager.m97946E().m97969F().getPuid(), this.f35829R);
        EventBus.getDefault().post(new C10297b());
        m40577cd();
    }

    /* renamed from: kd */
    public final void m40592kd() {
        Intent intent = new Intent(getContext(), (Class<?>) CloudSharePersonListActivity.class);
        intent.putExtra("folder", this.f35855s);
        intent.putExtra("mirrorConfig", this.f35820J);
        intent.putExtra("role", this.f35818H);
        startActivity(intent);
    }

    /* renamed from: lc */
    public final void m40593lc(int type) {
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        C38143c.m157057b(getContext()).m157058c(AccountManager.m97946E().m97969F().getPuid(), type, cloudDiskFile1 != null ? cloudDiskFile1.getResid() : "0").observe(this, new C10615c1(type));
    }

    /* renamed from: mb */
    public final void m40595mb() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(requireContext(), (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, f35787Y0);
    }

    /* renamed from: nb */
    public final void m40598nb(String type) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f35822L.launch(MimeTypes.m22556d(CategoryDocumentsListActivity.f35260r.equals(type) ? MimeTypes.Category.AUDIO : MimeTypes.Category.DOCUMENT));
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) CategoryDocumentsListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("documentType", type);
        bundle.putInt(f35806r1, this.f35823M);
        bundle.putString("fid", this.f35824N);
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null) {
            bundle.putInt("mode", 0);
            bundle.putString("folderId", this.f35856t.getResid());
        } else if (cloudDiskFile1.getShareInfo() != null) {
            intent.putExtra("mode", 3);
            intent.putExtra("shareId", this.f35855s.getShareInfo().getShareid());
            intent.putExtra("folderId", this.f35855s.getResid());
        } else {
            intent.putExtra("mode", 0);
            intent.putExtra("folderId", this.f35855s.getResid());
        }
        bundle.putParcelable("mirrorConfig", this.f35820J);
        intent.putExtras(bundle);
        startActivityForResult(intent, f35798j1);
    }

    /* renamed from: nd */
    public final void m40600nd() {
        C10353e0 c10353e0 = new C10353e0(getActivity(), this.f35850n.getRightAction());
        c10353e0.m39427c();
        c10353e0.m39426b(new C10631i0());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        ArrayList<CloudDiskFile1> parcelableArrayListExtra2;
        Parcelable[] parcelableArrayExtra;
        if (requestCode == 20624) {
            return;
        }
        if (requestCode == 20625) {
            if (resultCode != -1 || data == null) {
                return;
            }
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) data.getParcelableExtra("editItem");
            if (cloudDiskFile1 == null || !cloudDiskFile1.isAudit()) {
                m40516sd(cloudDiskFile1);
                return;
            } else {
                C6518a.m23606k(getContext(), "创建成功，将在审核通过后显示").m23623s();
                m40448Sc();
                return;
            }
        }
        if (requestCode == 20626) {
            if (resultCode != -1 || data == null || (parcelableArrayExtra = data.getParcelableArrayExtra("files")) == null || parcelableArrayExtra.length <= 0) {
                return;
            }
            CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
            ArrayList arrayList = new ArrayList();
            for (CxFile cxFile : cxFileArr) {
                arrayList.add(cxFile.uri());
            }
            UploadParams uploadParams = new UploadParams();
            uploadParams.setYunPanType(this.f35823M);
            uploadParams.setFid(this.f35824N);
            uploadParams.setMirrorConfig(this.f35820J);
            CloudDiskFile1 cloudDiskFile12 = this.f35855s;
            if (cloudDiskFile12 != null) {
                uploadParams.setFolderId(cloudDiskFile12.getResid());
                if (this.f35855s.getShareInfo() != null) {
                    uploadParams.setMode(3);
                    uploadParams.setShareId(this.f35855s.getShareInfo().getShareid());
                } else {
                    uploadParams.setMode(0);
                }
            } else {
                uploadParams.setMode(0);
                uploadParams.setFolderId(this.f35856t.getResid());
            }
            startActivityForResult(C10363n.m39540a(getContext(), arrayList, uploadParams), f35798j1);
            return;
        }
        if (requestCode == 20741) {
            if (resultCode != -1 || data == null || (parcelableArrayListExtra2 = data.getParcelableArrayListExtra("data")) == null) {
                return;
            }
            m40617wd(parcelableArrayListExtra2);
            return;
        }
        if (requestCode == 20627) {
            m40585hc(true);
            return;
        }
        if (requestCode == 20628 || requestCode == 20629) {
            if (resultCode == -1 || resultCode != 0 || data == null || this.f35859w == 20497 || (parcelableArrayListExtra = data.getParcelableArrayListExtra("list")) == null) {
                return;
            }
            if (this.f35855s == null && m40480fc() && this.f35861y && !m40578dc(parcelableArrayListExtra)) {
                parcelableArrayListExtra.add(0, m40527wb(""));
            }
            this.f35852p.clear();
            this.f35852p.addAll(parcelableArrayListExtra);
            this.f35854r.notifyDataSetChanged();
            return;
        }
        if (requestCode == 20632) {
            if (resultCode != -1 || data == null) {
                return;
            }
            final AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
            if (albumResultM27595e.getSelectedList().isEmpty()) {
                return;
            }
            this.f35858v.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.clouddisk.ui.x
                @Override // java.lang.Runnable
                public final void run() {
                    CloudFragment.m40497m9(this.f36317a, albumResultM27595e);
                }
            }, 200L);
            return;
        }
        if (requestCode == 20633) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m40617wd(data.getParcelableArrayListExtra("data"));
            return;
        }
        if (requestCode == 37001) {
            if (resultCode == -1) {
                File file = new File(data.getStringExtra("video_uri"));
                if (file.exists()) {
                    m40619yd(Uri.fromFile(file));
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 20739) {
            m40566Uc();
        } else if (requestCode == 20740 && resultCode == -1) {
            m40509qd();
        }
    }

    /* renamed from: pb */
    public final void m40603pb() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(10);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        cloudSelectRules.setNeedOriginalData(1);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(this, cloudSelectRules).observe(this, new C10620e0());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* renamed from: pc */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m40604pc(int page, final boolean showLoading) {
        int i11;
        int i12;
        DataSelector<Object> dataSelector;
        if (this.f35857u == 1 && (dataSelector = this.f35816F) != null && (dataSelector.m31278k() instanceof CloudSelectRules)) {
            int addRec = ((CloudSelectRules) this.f35816F.m31278k()).getAddRec();
            int chooseResource = ((CloudSelectRules) this.f35816F.m31278k()).getChooseResource();
            i11 = addRec;
            if (((CloudSelectRules) this.f35816F.m31278k()).getNeedOriginalData() != 1) {
                i12 = chooseResource;
            }
            CloudDiskFile1 cloudDiskFile1 = this.f35855s;
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135176k(new C10649r0()).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140500C0(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1 != null ? "" : cloudDiskFile1.getResid(), page, 100, i11, i12).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.v
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CloudFragment.m40494l9(this.f36313a, showLoading, (C32518b) obj);
                }
            });
        }
        i11 = 0;
        i12 = 1;
        CloudDiskFile1 cloudDiskFile12 = this.f35855s;
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135176k(new C10649r0()).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140500C0(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile12 != null ? "" : cloudDiskFile12.getResid(), page, 100, i11, i12).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudFragment.m40494l9(this.f36313a, showLoading, (C32518b) obj);
            }
        });
    }

    /* renamed from: rc */
    public final void m40607rc(boolean refresh) {
        if (refresh) {
            this.f35810A = 1;
        }
        this.f35823M = CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal();
        m40613uc(refresh);
    }

    /* renamed from: tb */
    public final void m40610tb() {
        this.f35822L = registerForActivityResult(new ActivityResultContracts.OpenMultipleDocuments(), new C10612b1());
    }

    /* renamed from: tc */
    public final void m40611tc(int page, boolean showLoading) {
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135176k(new C10607a()).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140533T(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1 == null ? "0" : cloudDiskFile1.getResid(), page, 100, this.f35824N).observe(this, new C10627g1(showLoading));
    }

    /* renamed from: td */
    public final void m40612td(List<CloudDiskFile1> list) {
        try {
            CloudDiskFile1 cloudDiskFile1 = this.f35855s;
            if (cloudDiskFile1 == null && this.f35856t == null) {
                m40615vb("");
                m40582fb();
            } else if (cloudDiskFile1 != null && cloudDiskFile1.getShareInfo() == null) {
                CloudDiskFile1 cloudDiskFile12 = this.f35855s;
                cloudDiskFile12.setShareInfo(cloudDiskFile12.getShareInfo());
            }
            for (CloudDiskFile1 cloudDiskFile13 : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("objectId", cloudDiskFile13.getObjectId());
                if (this.f35855s == null) {
                    cloudDiskFile13.setParentPath(jSONObject.toString());
                    cloudDiskFile13.setParent(this.f35856t);
                } else {
                    cloudDiskFile13.setParentPath(jSONObject.toString());
                    cloudDiskFile13.setParent(this.f35855s);
                }
            }
            if (list.size() < 100) {
                this.f35842f.m131417o(false, false);
                this.f35847k.mo31685g(false, false);
            } else {
                this.f35842f.m131417o(false, true);
                this.f35847k.mo31685g(false, true);
            }
            m40413Gb(list);
            m40549Hb(list);
            this.f35852p.addAll(list);
            this.f35854r.notifyDataSetChanged();
            m40448Sc();
            m40566Uc();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ud */
    public final void m40614ud(CloudDiskFile1 editFile) {
        for (CloudDiskFile1 cloudDiskFile1 : this.f35852p) {
            if (C26117w.m106852d(editFile.getResid(), cloudDiskFile1.getResid())) {
                cloudDiskFile1.setName(editFile.getName());
                this.f35854r.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: vb */
    public final void m40615vb(String curDir) {
        CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
        this.f35856t = cloudDiskFile1;
        cloudDiskFile1.setName(getString(C8207R.string.comment_root_folder));
        this.f35856t.setPuid(AccountManager.m97946E().m97969F().getPuid());
        if (C26117w.m106867s(curDir)) {
            curDir = "0";
        }
        this.f35856t.setObjectId("-1");
        this.f35856t.setResid(curDir);
    }

    /* renamed from: vd */
    public final void m40616vd() {
        HashMap map = new HashMap();
        for (CloudDiskFile1 cloudDiskFile1 : this.f35852p) {
            if (!cloudDiskFile1.isIsfile() && cloudDiskFile1.getShareInfo() != null && C33960f.m137137m(cloudDiskFile1.getShareInfo().getOwner())) {
                if (!this.f35854r.m40734w().containsKey(cloudDiskFile1.getShareInfo().getOwner())) {
                    C24197p.m98584k(getContext()).m98590o(cloudDiskFile1.getShareInfo().getOwner(), new C10622f(map, cloudDiskFile1));
                }
            }
        }
    }

    /* renamed from: xd */
    public final void m40618xd(List<Uri> uriList) {
        ArrayList arrayList = new ArrayList(uriList);
        UploadParams uploadParams = new UploadParams();
        uploadParams.setYunPanType(this.f35823M);
        uploadParams.setFid(this.f35824N);
        uploadParams.setMirrorConfig(this.f35820J);
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 != null) {
            uploadParams.setFolderId(cloudDiskFile1.getResid());
            if (this.f35855s.getShareInfo() != null) {
                uploadParams.setMode(3);
                uploadParams.setShareId(this.f35855s.getShareInfo().getShareid());
            } else {
                uploadParams.setMode(0);
            }
        } else {
            uploadParams.setMode(0);
            uploadParams.setFolderId(this.f35856t.getResid());
        }
        startActivityForResult(C10363n.m39540a(getContext(), arrayList, uploadParams), f35798j1);
    }

    /* renamed from: yd */
    public final void m40619yd(Uri uri) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(uri);
        m40618xd(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dc */
    public void m40403Dc(CloudDiskFile1 cloudDiskFile) {
        if (C26117w.m106852d(cloudDiskFile.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name())) {
            m40420Ic(cloudDiskFile);
            return;
        }
        if (C10355f0.m39491l0(cloudDiskFile)) {
            new C21234p().m83857i(getContext(), this, (Resource) C0133a.m637b(cloudDiskFile.getExtinfo(), Resource.class));
            return;
        }
        if (C10355f0.m39466Y(cloudDiskFile)) {
            m40441Qc(cloudDiskFile);
            return;
        }
        C35162b.m139550f();
        Intent intent = new Intent(getContext(), (Class<?>) CloudDetailsActivity.class);
        if (C10355f0.m39501q0(this.f35855s)) {
            intent.putExtra("from", CloudDetailsActivity.f35512T);
        } else if (m40480fc()) {
            intent.putExtra("from", CloudDetailsActivity.f35513U);
        }
        intent.putExtra(f35806r1, this.f35823M);
        if (this.f35859w == 20497 && cloudDiskFile.getParentFolder() != null) {
            cloudDiskFile.setCfid(cloudDiskFile.getParentFolder().getResid());
        }
        intent.putExtra("cloudFile", cloudDiskFile);
        intent.putExtra("mUserAuth", this.f35821K);
        intent.putExtra("mirrorConfig", this.f35820J);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Eb */
    public void m40406Eb() {
        if (m40480fc()) {
            C35162b.m139557m();
        } else {
            C35162b.m139567w();
        }
        Intent intent = new Intent(getContext(), (Class<?>) CloudSearchActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", this.f35855s);
        bundle.putInt("comeFrom", f35799k1);
        bundle.putInt("editMode", this.f35857u);
        bundle.putString("fid", this.f35824N);
        bundle.putInt("folderEnable", this.f35826P);
        bundle.putInt("titleClickAble", this.f35828Q);
        bundle.putInt(f35806r1, this.f35823M);
        bundle.putParcelable("mirrorConfig", this.f35820J);
        bundle.putBoolean(f35807s1, this.f35860x);
        intent.putExtras(bundle);
        if (this.f35857u == 1) {
            startActivityForResult(DataSelector.m31251h(new C10611b0(intent), this.f35816F), f35791c1);
        } else {
            startActivityForResult(intent, f35791c1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ec */
    public void m40407Ec(CloudDiskFile1 folder) {
        if (m40580ec(folder)) {
            C35162b.m139558n();
        }
        Bundle bundle = new Bundle();
        if (this.f35855s != null && folder.getShareInfo() == null) {
            folder.setShareInfo(this.f35855s.getShareInfo());
        }
        bundle.putParcelable("folder", folder);
        bundle.putInt("editMode", this.f35857u);
        bundle.putInt("comeFrom", this.f35859w);
        bundle.putParcelable("mirrorConfig", this.f35820J);
        bundle.putInt("folderEnable", this.f35826P);
        bundle.putInt("titleClickAble", this.f35828Q);
        bundle.putInt(f35806r1, this.f35823M);
        bundle.putString("fid", this.f35824N);
        bundle.putBoolean(f35807s1, this.f35860x);
        CloudFragment cloudFragment = new CloudFragment();
        cloudFragment.setArguments(bundle);
        ((HubFragment) getParentFragment()).m22180k9(cloudFragment, false, true);
    }

    /* renamed from: Gb */
    private void m40413Gb(List<CloudDiskFile1> list) {
        CloudDiskFile1 cloudDiskFile1;
        Iterator<CloudDiskFile1> it = list.iterator();
        while (it.hasNext()) {
            CloudDiskFile1 next = it.next();
            if (!next.isIsfile() && (cloudDiskFile1 = this.f35855s) != null && cloudDiskFile1.getShareInfo() != null && next.getShareInfo() == null) {
                next.setShareInfo(this.f35855s.getShareInfo());
            }
            Iterator<CloudDiskFile1> it2 = this.f35852p.iterator();
            while (it2.hasNext()) {
                if (C26117w.m106852d(it2.next().getResid(), next.getResid())) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: Ic */
    private void m40420Ic(CloudDiskFile1 cloudDiskFile) {
        C22674c.m90872c(getContext(), cloudDiskFile.getName(), cloudDiskFile.getFilepath());
    }

    /* renamed from: Oc */
    private void m40436Oc() {
        String string = getContext().getString(C8207R.string.cloud_upload_file);
        String string2 = getContext().getString(C8207R.string.cloud_pc_upload);
        String string3 = getContext().getString(C8207R.string.create_folder);
        String string4 = getContext().getString(C8207R.string.common_batch_edit);
        String string5 = getContext().getString(C8207R.string.share_person_list);
        String string6 = getContext().getString(C8207R.string.personal_cloud_upload);
        String string7 = getContext().getString(C8207R.string.personal_cloud_transfer);
        String string8 = getContext().getString(C8207R.string.unit_cloud_auth_setting);
        String string9 = getContext().getString(C8207R.string.personal_cloud_add_recent);
        String string10 = getContext().getString(C8207R.string.create_resource);
        String string11 = getContext().getString(C8207R.string.cloud_down_center);
        String string12 = getContext().getString(C8207R.string.cloud_recycling_station);
        String string13 = getContext().getString(C8207R.string.unit_cloud_application_record);
        if (m40480fc()) {
            if (this.f35856t == null && this.f35855s == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            String str = this.f35815E;
            if (str == null || C26117w.m106852d(str, Category.all.name())) {
                arrayList.add(string);
                arrayList.add(string2);
                arrayList.add(string3);
            }
            if (!C10355f0.m39462U(this.f35855s) && this.f35820J.getIsMirror() != 1) {
                arrayList.add(string10);
            }
            if (!C10355f0.m39462U(this.f35855s) && !C10355f0.m39471b0(this.f35855s)) {
                arrayList.add(string4);
                arrayList.add(string11);
                arrayList.add(string12);
            } else if (this.f35818H == 1 || C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f35855s.getCreator())) {
                arrayList.add(string4);
            }
            if (this.f35855s != null) {
                arrayList.add(string9);
            }
            if (C10355f0.m39503r0(this.f35855s) && C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f35855s.getShareInfo().getOwner())) {
                arrayList.add(string5);
            }
            if (this.f35818H == 1 && Objects.equals(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name(), this.f35855s.getRestype()) && !arrayList.contains(string5)) {
                arrayList.add(string5);
            }
            if (this.f35856t == null && !C10355f0.m39462U(this.f35855s)) {
                if (!arrayList.contains(string9)) {
                    arrayList.add(string9);
                }
                arrayList.add(string7);
            }
            CToolbar cToolbar = this.f35850n;
            cToolbar.m31338d(cToolbar.getRightAction2(), arrayList, this.f35838a0);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        CloudUserAuthResponse.Data.UserAuth userAuth = this.f35821K;
        if (userAuth != null) {
            if (userAuth.getUpload() == 1 || this.f35821K.getUpload() == 2) {
                arrayList2.add(string);
                arrayList2.add(string2);
                arrayList2.add(string6);
            }
            if (this.f35821K.getCreate() == 1 || this.f35821K.getCreate() == 2) {
                arrayList2.add(string3);
            }
        } else {
            arrayList2.add(string);
            arrayList2.add(string2);
            arrayList2.add(string6);
            arrayList2.add(string3);
        }
        if (this.f35818H != 1 && !this.f35860x) {
            arrayList2.add(string13);
        }
        if (this.f35860x) {
            arrayList2.add(string8);
        }
        CloudDiskFile1 cloudDiskFile1 = this.f35856t;
        if (cloudDiskFile1 != null && "0".equals(cloudDiskFile1.getResid())) {
            arrayList2.add(string11);
        }
        CToolbar cToolbar2 = this.f35850n;
        cToolbar2.m31338d(cToolbar2.getRightAction2(), arrayList2, this.f35838a0);
    }

    /* renamed from: Sc */
    private void m40448Sc() {
        m40539zc();
        m40566Uc();
        this.f35844h.setVisibility(8);
        List<CloudDiskFile1> list = this.f35852p;
        if (list != null && !list.isEmpty()) {
            this.f35848l.setVisibility(8);
            this.f35845i.setVisibility(8);
            int i11 = this.f35859w;
            if (i11 != 20497 && i11 != 20498) {
                if (m40580ec(this.f35855s)) {
                    this.f35849m.m93833a();
                    return;
                } else {
                    this.f35849m.m93836d();
                    return;
                }
            }
            this.f35849m.m93833a();
            return;
        }
        int i12 = this.f35859w;
        if (i12 == 20497 || i12 == 20498 || m40580ec(this.f35855s)) {
            this.f35849m.m93833a();
        } else {
            this.f35849m.m93836d();
        }
        if (this.f35857u == 1) {
            this.f35848l.setVisibility(0);
            return;
        }
        this.f35845i.setVisibility(0);
        int i13 = this.f35859w;
        if (i13 == 20497) {
            this.f35851o.setText(C8207R.string.search_none);
            return;
        }
        if (i13 != 20498 && !m40580ec(this.f35855s)) {
            CloudUserAuthResponse.Data.UserAuth userAuth = this.f35821K;
            if (userAuth != null && userAuth.getOpen() == 0 && this.f35821K.getCreate() == 0) {
                this.f35851o.setText(C8207R.string.no_auth_cloud_file_tip);
                return;
            } else {
                this.f35851o.setText(C8207R.string.no_cloud_file_tip);
                return;
            }
        }
        this.f35851o.setText(C8207R.string.no_share_file_tip);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j9 */
    public static /* synthetic */ void m40489j9(CloudFragment cloudFragment, C32518b c32518b) {
        cloudFragment.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        if (c32518b.m132376g()) {
            T t11 = c32518b.f125855c;
            if (t11 != 0) {
                cloudFragment.f35855s.setShareInfo(((CloudListResponse) t11).getShareInfo());
            }
            C38143c.m157057b(cloudFragment.getContext()).m157061f(AccountManager.m97946E().m97969F().getPuid(), cloudFragment.f35823M, cloudFragment.f35855s.getResid(), ((CloudListResponse) c32518b.f125855c).getData());
            cloudFragment.m40569Yb((CloudListResponse) c32518b.f125855c);
            return;
        }
        c32518b.m132373d();
    }

    /* renamed from: jc */
    private void m40491jc(List<CloudDiskFile1> list) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135176k(new C10662y()).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140557d0(AccountManager.m97946E().m97969F().getPuid(), m40459Wb(list), "SHARE_APP", "VT_FOREVER", "USER_PAN").observe(this, new C10660x());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k9 */
    public static /* synthetic */ void m40492k9(CloudFragment cloudFragment, C32518b c32518b) {
        cloudFragment.getClass();
        if (c32518b.m132375f()) {
            cloudFragment.f35843g.setVisibility(0);
            return;
        }
        if (c32518b.m132376g()) {
            cloudFragment.f35843g.setVisibility(8);
            T t11 = c32518b.f125855c;
            if (t11 != 0) {
                CloudUserAuthResponse.Data data = ((CloudUserAuthResponse) t11).getData();
                if (data != null) {
                    cloudFragment.f35818H = data.getRole();
                }
                cloudFragment.m40566Uc();
                return;
            }
            return;
        }
        if (c32518b.m132373d()) {
            cloudFragment.f35843g.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l9 */
    public static /* synthetic */ void m40494l9(CloudFragment cloudFragment, boolean z11, C32518b c32518b) {
        cloudFragment.getClass();
        if (c32518b.m132375f()) {
            if (cloudFragment.f35810A == 1 && z11) {
                cloudFragment.f35843g.setVisibility(0);
                return;
            } else {
                cloudFragment.f35843g.setVisibility(8);
                return;
            }
        }
        if (c32518b.m132376g()) {
            cloudFragment.f35843g.setVisibility(8);
            T t11 = c32518b.f125855c;
            if (t11 != 0) {
                cloudFragment.m40569Yb((CloudListResponse) t11);
                return;
            }
            return;
        }
        if (c32518b.m132373d()) {
            cloudFragment.f35843g.setVisibility(8);
            cloudFragment.m40488id();
        }
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m40497m9(CloudFragment cloudFragment, AlbumResult albumResult) {
        cloudFragment.getClass();
        cloudFragment.m40618xd(albumResult.getSelectedList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n9 */
    public static /* synthetic */ void m40499n9(CloudFragment cloudFragment, boolean z11, C32518b c32518b) {
        cloudFragment.getClass();
        if (c32518b.m132375f()) {
            if (cloudFragment.f35810A == 1 && z11) {
                cloudFragment.f35843g.setVisibility(0);
                return;
            } else {
                cloudFragment.f35843g.setVisibility(8);
                return;
            }
        }
        if (c32518b.m132376g()) {
            cloudFragment.f35843g.setVisibility(8);
            cloudFragment.m40574bc((CloudListResponse) c32518b.f125855c);
        } else if (c32518b.m132373d()) {
            cloudFragment.f35843g.setVisibility(8);
            cloudFragment.m40488id();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o9 */
    public static /* synthetic */ void m40501o9(CloudFragment cloudFragment, C32518b c32518b) {
        cloudFragment.getClass();
        if (c32518b.m132375f()) {
            if (cloudFragment.f35812C == 1) {
                cloudFragment.f35843g.setVisibility(0);
                return;
            } else {
                cloudFragment.f35843g.setVisibility(8);
                return;
            }
        }
        if (c32518b.m132376g()) {
            cloudFragment.f35843g.setVisibility(8);
            T t11 = c32518b.f125855c;
            if (t11 != 0) {
                cloudFragment.m40571Zb((CloudListResponse) t11);
                return;
            }
            return;
        }
        if (c32518b.m132373d()) {
            cloudFragment.f35843g.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ob */
    public void m40503ob() {
        AlbumSelector.m27593c().m27601d(0).m27605h(true).m27604g(Integer.MAX_VALUE).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this, f35792d1);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: p9 */
    private void m40504p9(CloudDiskFile1 cloudDiskFile) {
        if (m40480fc()) {
            if (!C10355f0.m39497o0(this.f35855s)) {
                C35162b.m139556l();
            }
        } else {
            C35162b.m139566v();
        }
        m40410Fb(cloudDiskFile, 1, f35785W0);
    }

    /* renamed from: wc */
    private void m40528wc(CloudDiskFile1 cloudDiskFile) {
        if (!m40480fc()) {
            C35162b.m139563s();
        }
        Intent intent = new Intent(getContext(), (Class<?>) CloudChooseFolderActivity.class);
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(cloudDiskFile);
        bundle.putParcelableArrayList("moveList", arrayList);
        if (this.f35859w == 20497) {
            intent.putExtra("parentItem", cloudDiskFile.getParentFolder());
        } else {
            CloudDiskFile1 cloudDiskFile1 = this.f35855s;
            if (cloudDiskFile1 == null) {
                intent.putExtra("parentItem", this.f35856t);
            } else {
                intent.putExtra("parentItem", cloudDiskFile1);
            }
        }
        bundle.putInt(f35806r1, this.f35823M);
        bundle.putString("fid", this.f35824N);
        bundle.putParcelable("mirrorConfig", this.f35820J);
        intent.putExtra("mode", this.f35857u);
        intent.putExtras(bundle);
        startActivityForResult(intent, f35790b1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yb */
    public void m40535yb(CloudDiskFile1 cloudDiskFile) {
        if (m40480fc()) {
            m40620zb(cloudDiskFile);
        } else {
            C35162b.m139561q();
            m40546Db(cloudDiskFile);
        }
    }

    /* renamed from: Ab */
    public final void m40540Ab(CloudDiskFile1 cloudDiskFile) {
        C35162b.m139549e();
        if (C10355f0.m39503r0(cloudDiskFile)) {
            m40544Cb(cloudDiskFile);
        } else {
            m40542Bb(cloudDiskFile);
        }
    }

    /* renamed from: Ac */
    public final void m40541Ac(Resource item) {
        String strOptString;
        String key = item.getKey();
        String content = item.getContent();
        try {
            strOptString = new JSONObject(content).optString("appname");
        } catch (JSONException e11) {
            e11.printStackTrace();
            strOptString = "";
        }
        if (C26117w.m106867s(content)) {
            strOptString = "选择章节";
        }
        String id2 = item.getId();
        String[] strArrSplit = key.split("_");
        if (C33960f.m137140p(strArrSplit) && strArrSplit.length > 1) {
            id2 = strArrSplit[1];
        }
        Intent intent = new Intent(getActivity(), (Class<?>) SelectSubChapterActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 1);
        bundle.putString(C3192b.f3927f, id2);
        bundle.putString(ResourceSelectorFragment.f79074C0, this.f35816F.m31279n());
        bundle.putString("title", strOptString);
        bundle.putString(MapController.ITEM_LAYER_TAG, content);
        bundle.putInt(ResourceSelectorFragment.f79089Z, m40567Vb());
        intent.putExtras(bundle);
        startActivityForResult(intent, f35797i1);
    }

    /* renamed from: Cc */
    public final void m40545Cc(String type) {
        String strM40560Pb = m40560Pb(type);
        Intent intent = new Intent(getContext(), (Class<?>) CloudCategoryListActivity.class);
        intent.putExtra("editMode", this.f35857u);
        intent.putExtra("type", strM40560Pb);
        intent.putExtra(f35806r1, this.f35823M);
        intent.putExtra("folderEnable", this.f35826P);
        intent.putExtra("titleClickAble", this.f35828Q);
        intent.putExtra("mirrorConfig", this.f35820J);
        intent.putExtra("fid", this.f35824N);
        intent.putExtra(f35807s1, this.f35860x);
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null) {
            intent.putExtra("folder", this.f35856t);
        } else {
            intent.putExtra("folder", cloudDiskFile1);
        }
        if (this.f35857u == 1) {
            startActivityForResult(DataSelector.m31251h(new C10632j(intent), this.f35816F), f35794f1);
        } else {
            startActivityForResult(intent, f35794f1);
        }
    }

    /* renamed from: Db */
    public final void m40546Db(CloudDiskFile1 cloudDiskFile) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135176k(new C10651s0()).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140518L0(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile.getResid(), this.f35824N).observe(this, new C10647q0(cloudDiskFile));
    }

    /* renamed from: Pb */
    public final String m40560Pb(String type) {
        if (C26117w.m106852d(type, getContext().getString(C8207R.string.cloud_category_all))) {
            return Category.all.name();
        }
        if (C26117w.m106852d(type, getContext().getString(C8207R.string.cloud_category_image))) {
            return Category.image.name();
        }
        if (C26117w.m106852d(type, getContext().getString(C8207R.string.cloud_category_music))) {
            return Category.audio.name();
        }
        if (C26117w.m106852d(type, getContext().getString(C8207R.string.cloud_category_video))) {
            return Category.video.name();
        }
        if (C26117w.m106852d(type, getContext().getString(C8207R.string.cloud_category_document))) {
            return Category.doc.name();
        }
        if (C26117w.m106852d(type, getContext().getString(C8207R.string.cloud_category_other))) {
            return Category.other.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_ppt))) {
            return Category.ppt.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_word))) {
            return Category.word.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_excel))) {
            return Category.excel.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_pdf))) {
            return Category.pdf.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_zip))) {
            return Category.rar.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_epub))) {
            return Category.epub.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_apk))) {
            return Category.installpackage.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_special))) {
            return Category.subject.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_qikan))) {
            return Category.mag.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_newspaper))) {
            return Category.newspaper.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_note))) {
            return Category.note.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_topic))) {
            return Category.topic.name();
        }
        if (Objects.equals(type, getContext().getString(C8207R.string.cloud_category_tiku))) {
            return Category.ti.name();
        }
        return Category.all.name();
    }

    /* renamed from: Pc */
    public final void m40561Pc() {
        String string = getContext().getString(C8207R.string.cloud_save_all);
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        CToolbar cToolbar = this.f35850n;
        cToolbar.m31338d(cToolbar.getRightAction2(), arrayList, this.f35838a0);
    }

    /* renamed from: Yb */
    public final void m40569Yb(CloudListResponse result) {
        try {
            if (result.getResult()) {
                if (this.f35810A == 1) {
                    this.f35852p.clear();
                    if (this.f35855s == null) {
                        m40582fb();
                    }
                }
                List<CloudDiskFile1> data = result.getData();
                CloudDiskFile1 cloudDiskFile1 = this.f35855s;
                if (cloudDiskFile1 == null && this.f35856t == null) {
                    m40615vb(result.getCurDir());
                    this.f35856t.setShareInfo(result.getShareInfo());
                } else if (cloudDiskFile1 != null && cloudDiskFile1.getShareInfo() == null) {
                    this.f35855s.setShareInfo(result.getShareInfo());
                }
                for (CloudDiskFile1 cloudDiskFile12 : data) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("objectId", cloudDiskFile12.getObjectId());
                    if (this.f35855s == null) {
                        cloudDiskFile12.setParentPath(jSONObject.toString());
                        cloudDiskFile12.setParent(this.f35856t);
                    } else {
                        cloudDiskFile12.setParentPath(jSONObject.toString());
                        cloudDiskFile12.setParent(this.f35855s);
                    }
                    if (this.f35819I == 1) {
                        cloudDiskFile12.setIsMirror(1);
                        cloudDiskFile12.setFid(this.f35820J.getFid());
                        cloudDiskFile12.setMirrorConfig(C2987b.m4488i(this.f35820J.getFid()));
                    } else {
                        cloudDiskFile12.setIsMirror(0);
                    }
                }
                if (data.size() < 100) {
                    this.f35842f.m131417o(false, false);
                    this.f35847k.mo31685g(false, false);
                } else {
                    this.f35810A++;
                    this.f35842f.m131417o(false, true);
                    this.f35847k.mo31685g(false, true);
                }
                m40413Gb(data);
                m40549Hb(data);
                this.f35852p.addAll(data);
                this.f35854r.notifyDataSetChanged();
                m40616vd();
                m40513rd();
                m40448Sc();
                m40566Uc();
                return;
            }
            m40591kc(result);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Yc */
    public final void m40570Yc() {
        C10365p.m39541a(getContext(), new C10652t());
    }

    /* renamed from: Zb */
    public final void m40571Zb(CloudListResponse response) {
        if (response.getResult()) {
            List<CloudDiskFile1> data = response.getData();
            if (this.f35812C == 1) {
                this.f35852p.clear();
            }
            if (data.size() < 100) {
                this.f35842f.m131417o(false, false);
                this.f35847k.mo31685g(false, false);
            } else {
                this.f35812C++;
                this.f35842f.m131417o(false, true);
                this.f35847k.mo31685g(false, true);
            }
            m40413Gb(data);
            m40549Hb(data);
            this.f35852p.addAll(data);
            this.f35854r.notifyDataSetChanged();
            m40513rd();
            m40448Sc();
            return;
        }
        C6518a.m23606k(getContext(), response.getMsg()).m23623s();
    }

    /* renamed from: Zc */
    public final void m40572Zc(CloudDiskFile1 selectedFolder, CloudDiskFile1 originalFolder) {
        C10400s.m39658n(getContext()).m39685x(getContext(), originalFolder, selectedFolder, new C10658w());
    }

    /* renamed from: ad */
    public final void m40573ad(CloudDiskFile1 shareFolder, CloudDiskFile1 selectedFolder) {
        C10400s.m39658n(getContext()).m39684w(getContext(), shareFolder, selectedFolder, new C10654u());
    }

    /* renamed from: bc */
    public final void m40574bc(CloudListResponse response) {
        if (response.getResult()) {
            List<CloudDiskFile1> data = response.getData();
            if (this.f35811B == 1) {
                this.f35852p.clear();
            }
            if (data.size() < 100) {
                this.f35842f.m131417o(false, false);
                this.f35847k.mo31685g(false, false);
            } else {
                this.f35811B++;
                this.f35842f.m131417o(false, true);
                this.f35847k.mo31685g(false, true);
            }
            m40413Gb(data);
            m40549Hb(data);
            this.f35852p.addAll(data);
            this.f35854r.notifyDataSetChanged();
            m40513rd();
            m40448Sc();
            m40566Uc();
            return;
        }
        m40591kc(response);
    }

    /* renamed from: cc */
    public final boolean m40576cc(List<String> suffixList1, String suffix) {
        Iterator<String> it = suffixList1.iterator();
        while (it.hasNext()) {
            if (Objects.equals(suffix, it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: dc */
    public final boolean m40578dc(List<CloudDiskFile1> list) {
        Iterator<CloudDiskFile1> it = list.iterator();
        while (it.hasNext()) {
            if ("-1000".equals(it.next().getResid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ib */
    public final boolean m40586ib(String resourceCataZhuanti, String cataid) {
        boolean z11;
        List<String> listM40425Kb = m40425Kb();
        DataSelector<Object> dataSelector = this.f35816F;
        if (dataSelector != null && (dataSelector.m31278k() instanceof CloudSelectRules) && ((CloudSelectRules) this.f35816F.m31278k()).getContainZTChapter() == 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!Objects.equals(resourceCataZhuanti, cataid) || !listM40425Kb.contains(resourceCataZhuanti) || !z11) {
            return false;
        }
        return true;
    }

    /* renamed from: ic */
    public final void m40587ic(boolean refresh) {
        if (m40480fc()) {
            m40601oc(refresh);
        } else {
            m40607rc(refresh);
        }
    }

    /* renamed from: jb */
    public final void m40588jb(CloudDiskFile1 cloudDiskFile) {
        String resid;
        InterfaceC35306b interfaceC35306b = (InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String resid2 = cloudDiskFile.getResid();
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null) {
            resid = "0";
        } else {
            resid = cloudDiskFile1.getResid();
        }
        interfaceC35306b.m140608w0(puid, resid2, resid).observe(this, new C10645p0());
    }

    /* renamed from: jd */
    public final boolean m40589jd() {
        int i11;
        if (m40480fc()) {
            int i12 = this.f35857u;
            if (i12 == 1) {
                DataSelector<Object> dataSelector = this.f35816F;
                if (dataSelector != null && dataSelector.m31278k() != null && (this.f35816F.m31278k() instanceof CloudSelectRules) && ((CloudSelectRules) this.f35816F.m31278k()).getChooseResource() == 1 && this.f35855s == null) {
                    return true;
                }
            } else if (i12 == 0 && (i11 = this.f35859w) != 20497 && i11 != 20498 && this.f35855s == null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: kc */
    public final void m40591kc(CloudListResponse response) {
        C6518a.m23606k(getContext(), response.getMsg()).m23623s();
        if (response.getNewCode() != 200004 && response.getNewCode() != 200019 && response.getNewCode() != 200007) {
            m40488id();
        } else {
            getActivity().finish();
        }
    }

    /* renamed from: mc */
    public final void m40596mc(int page, final boolean showLoading) {
        String fid;
        int isMirror;
        String mirrorConfig;
        String fid2;
        C33346i c33346iM132429a = C32535s.m132429a();
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        String mirrorConfig2 = "";
        if (cloudDiskFile1 == null) {
            fid = "";
        } else {
            fid = cloudDiskFile1.getFid();
        }
        CloudDiskFile1 cloudDiskFile12 = this.f35855s;
        int isMirror2 = 0;
        if (cloudDiskFile12 != null) {
            isMirror = cloudDiskFile12.getIsMirror();
        } else {
            isMirror = 0;
        }
        CloudDiskFile1 cloudDiskFile13 = this.f35855s;
        if (cloudDiskFile13 == null) {
            mirrorConfig = "";
        } else {
            mirrorConfig = cloudDiskFile13.getMirrorConfig();
        }
        C33346i c33346iM135176k = c33346iM132429a.m135166a(new C35308d(fid, isMirror, mirrorConfig)).m135176k(new C10630i());
        CloudDiskFile1 cloudDiskFile14 = this.f35855s;
        if (cloudDiskFile14 == null) {
            fid2 = "";
        } else {
            fid2 = cloudDiskFile14.getFid();
        }
        CloudDiskFile1 cloudDiskFile15 = this.f35855s;
        if (cloudDiskFile15 != null) {
            isMirror2 = cloudDiskFile15.getIsMirror();
        }
        CloudDiskFile1 cloudDiskFile16 = this.f35855s;
        if (cloudDiskFile16 != null) {
            mirrorConfig2 = cloudDiskFile16.getMirrorConfig();
        }
        ((InterfaceC35306b) c33346iM135176k.m135168c(C2987b.m4497r(fid2, isMirror2, mirrorConfig2)).m160426g(InterfaceC35306b.class)).m140599s(AccountManager.m97946E().m97969F().getPuid(), this.f35855s.getShareInfo().getShareid(), this.f35855s.getResid(), 100, page).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudFragment.m40499n9(this.f36315a, showLoading, (C32518b) obj);
            }
        });
    }

    /* renamed from: md */
    public final void m40597md() {
        if (m40584gd()) {
            this.f35850n.getTitleView().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_class_mamager_qrcode, 0, 0, 0);
            this.f35850n.getTitleView().setOnClickListener(this.f35836Y);
            return;
        }
        this.f35850n.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f35850n.getTitleView().setOnClickListener(null);
        if (C10355f0.m39503r0(this.f35855s)) {
            this.f35850n.getRightAction().setVisibility(8);
            return;
        }
        List<CloudDiskFile1> list = this.f35852p;
        if (list != null && !list.isEmpty()) {
            if (m40480fc()) {
                if (C10355f0.m39462U(this.f35855s)) {
                    this.f35850n.getRightAction().setVisibility(8);
                    return;
                } else {
                    this.f35850n.getRightAction().setVisibility(0);
                    return;
                }
            }
            this.f35850n.getRightAction().setVisibility(8);
            return;
        }
        this.f35850n.getRightAction2().setVisibility(8);
    }

    /* renamed from: nc */
    public final void m40599nc() {
        C37950g c37950gM156311c = C37950g.m156311c();
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        String resid = "0";
        if (cloudDiskFile1 != null && !m40580ec(cloudDiskFile1)) {
            resid = this.f35855s.getResid();
        }
        c37950gM156311c.m156313b(resid, this.f35820J).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudFragment.m40489j9(this.f36312a, (C32518b) obj);
            }
        });
    }

    /* renamed from: od */
    public final void m40602od(CloudDiskFile1 cloudDiskFile) {
        String resid;
        InterfaceC35306b interfaceC35306b = (InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String resid2 = cloudDiskFile.getResid();
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null) {
            resid = "0";
        } else {
            resid = cloudDiskFile1.getResid();
        }
        interfaceC35306b.m140590o0(puid, resid2, resid).observe(this, new C10643o0());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (this.f35855s == null) {
            this.f35846j.setEnableGesture(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String mirrorConfig;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_cloud, container, false);
        EventBus.getDefault().register(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f35855s = (CloudDiskFile1) arguments.getParcelable("folder");
            this.f35820J = (MirrorConfig) arguments.getParcelable("mirrorConfig");
            this.f35857u = arguments.getInt("editMode", 0);
            this.f35826P = arguments.getInt("folderEnable", 0);
            this.f35828Q = arguments.getInt("titleClickAble", 0);
            this.f35859w = arguments.getInt("comeFrom", 0);
            this.f35824N = arguments.getString("fid");
            this.f35823M = arguments.getInt(f35806r1, CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal());
            this.f35825O = arguments.getString("title");
            this.f35860x = arguments.getBoolean(f35807s1, false);
            this.f35829R = C33967m.m137204k(getContext(), f35804p1, f35805q1 + AccountManager.m97946E().m97969F().getPuid(), 0);
            if (this.f35857u == 1) {
                DataSelector<Object> dataSelectorM31252l = DataSelector.m31252l(getActivity().getIntent(), Object.class);
                this.f35816F = dataSelectorM31252l;
                DataSelector.m31256q(dataSelectorM31252l, this, new C10634k());
                DataSelector.m31255p(this, this.f35816F, new C10656v());
            }
        }
        MirrorConfig mirrorConfig2 = this.f35820J;
        if (mirrorConfig2 == null) {
            this.f35820J = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
        } else {
            this.f35819I = mirrorConfig2.getIsMirror();
        }
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 != null) {
            int isMirror = cloudDiskFile1.getIsMirror();
            this.f35819I = isMirror;
            if (isMirror == 1) {
                this.f35820J.setIsMirror(isMirror);
                this.f35820J.setFid(this.f35855s.getFid());
                MirrorConfig mirrorConfig3 = this.f35820J;
                if (C33960f.m137129e(this.f35855s.getMirrorConfig())) {
                    mirrorConfig = C2987b.m4488i(this.f35855s.getFid());
                } else {
                    mirrorConfig = this.f35855s.getMirrorConfig();
                }
                mirrorConfig3.setMirrorConfig(mirrorConfig);
                if (C33960f.m137139o(this.f35855s.getFid())) {
                    Mirror mirrorM32294a = C8528c.m32294a(this.f35855s.getFid());
                    if (mirrorM32294a == null || !C33960f.m137139o(mirrorM32294a.getYunPanDomain())) {
                        C6518a.m23606k(getActivity(), "暂不支持打开").m23623s();
                        getActivity().finish();
                        NBSFragmentSession.fragmentOnCreateViewEnd(this);
                        return viewInflate;
                    }
                } else {
                    C6518a.m23606k(getActivity(), "暂不支持打开").m23623s();
                    getActivity().finish();
                    NBSFragmentSession.fragmentOnCreateViewEnd(this);
                    return viewInflate;
                }
            }
        }
        if (this.f35857u == 1 || this.f35859w == 20497 || !m40480fc()) {
            this.f35829R = 0;
        }
        if (((CloudListHubFragment) getParentFragment()) != null) {
            ((CloudListHubFragment) getParentFragment()).m40743p9(this.f35831T);
        }
        initView(viewInflate);
        m40610tb();
        SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f35830S;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        this.f35846j = swipeBackLayout;
        swipeBackLayout.m107196u();
        this.f35846j.setOnSwipeBackListener(new C10626g0());
        View viewM107188m = this.f35846j.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f35810A = 1;
        EventBus.getDefault().unregister(this);
        if (((CloudListHubFragment) getParentFragment()) != null) {
            ((CloudListHubFragment) getParentFragment()).m40748v9(this.f35831T);
        }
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

    /* renamed from: pd */
    public final void m40605pd(CloudDiskFile1 cloudDiskFile) {
        if (cloudDiskFile.getTopsort() == 0) {
            m40602od(cloudDiskFile);
        } else {
            m40588jb(cloudDiskFile);
        }
    }

    @Subscribe
    public void refreshCloudAction(C10297b event) {
        this.f35829R = C33967m.m137204k(getContext(), f35804p1, f35805q1 + AccountManager.m97946E().m97969F().getPuid(), 0);
        m40577cd();
    }

    @Subscribe
    public void refreshEditFile(C10382r event) {
        CloudDiskFile1 cloudDiskFile1M39590a = event.m39590a();
        if (cloudDiskFile1M39590a != null) {
            m40614ud(cloudDiskFile1M39590a);
        }
    }

    /* renamed from: sb */
    public final void m40608sb(List<C37627i> options, int position, CloudDiskFile1 cloudDiskFile) throws Resources.NotFoundException {
        C37627i c37627i = options.get(position);
        if (Objects.equals(getString(C8207R.string.unit_auth_title), c37627i.m154655d())) {
            m40547Fc(cloudDiskFile);
            return;
        }
        if (Objects.equals(getString(C8207R.string.common_move), c37627i.m154655d())) {
            m40528wc(cloudDiskFile);
            return;
        }
        if (!Objects.equals(getString(C8207R.string.common_rename), c37627i.m154655d()) && !Objects.equals(getString(C8207R.string.common_modify), c37627i.m154655d())) {
            if (Objects.equals(getString(C25727R.string.common_delete), c37627i.m154655d())) {
                m40481fd(cloudDiskFile);
                return;
            } else if (Objects.equals(getString(C8207R.string.common_stick), c37627i.m154655d())) {
                m40605pd(cloudDiskFile);
                return;
            } else {
                if (Objects.equals(getString(C8207R.string.common_cancel_stick), c37627i.m154655d())) {
                    m40605pd(cloudDiskFile);
                    return;
                }
                return;
            }
        }
        m40504p9(cloudDiskFile);
    }

    /* renamed from: sc */
    public final void m40609sc(boolean refresh) {
        C35162b.m139562r();
        int i11 = this.f35810A;
        if (i11 == 1) {
            m40593lc(this.f35823M);
        } else {
            m40611tc(i11, true);
        }
    }

    /* renamed from: uc */
    public final void m40613uc(boolean refresh) {
        String resid;
        InterfaceC35306b interfaceC35306b = (InterfaceC35306b) C32535s.m132429a().m135176k(new C10613c()).m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str = this.f35824N;
        CloudDiskFile1 cloudDiskFile1 = this.f35855s;
        if (cloudDiskFile1 == null) {
            resid = "0";
        } else {
            resid = cloudDiskFile1.getResid();
        }
        interfaceC35306b.m140510H0(puid, str, resid).observe(this, new C10610b(refresh));
    }

    /* renamed from: wd */
    public final void m40617wd(ArrayList<CloudDiskFile1> upList) {
        int iM40562Qb = m40562Qb();
        if (iM40562Qb == -1) {
            return;
        }
        ArrayList<CloudDiskFile1> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        Iterator<CloudDiskFile1> it = upList.iterator();
        while (it.hasNext()) {
            CloudDiskFile1 next = it.next();
            if (!next.isAudit()) {
                arrayList.add(next);
            } else {
                arrayList2.add(next);
            }
        }
        if (arrayList2.size() > 0) {
            C6518a.m23606k(getContext(), "上传成功，将在审核通过后显示").m23623s();
        }
        if (arrayList == upList) {
            this.f35852p.addAll(iM40562Qb, upList);
        } else {
            this.f35852p.addAll(iM40562Qb, arrayList);
        }
        this.f35854r.notifyDataSetChanged();
        m40448Sc();
    }

    /* renamed from: zb */
    public final void m40620zb(CloudDiskFile1 cloudDiskFile) {
        if (C26117w.m106852d(cloudDiskFile.getPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m135176k(new C10655u0()).m135168c(C2987b.m4497r(this.f35820J.getFid(), this.f35820J.getIsMirror(), this.f35820J.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140542X0(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile.getResid()).observe(this, new C10653t0(cloudDiskFile));
        } else {
            m40540Ab(cloudDiskFile);
        }
    }

    /* renamed from: fb */
    public final void m40582fb() {
    }
}
