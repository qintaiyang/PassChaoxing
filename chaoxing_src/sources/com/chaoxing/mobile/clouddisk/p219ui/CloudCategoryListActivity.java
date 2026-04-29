package com.chaoxing.mobile.clouddisk.p219ui;

import ae.C0133a;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.C5414j;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.InterfaceC8109j;
import com.chaoxing.library.data.DataSelector;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10382r;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudListResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.bean.IllegalParams;
import com.chaoxing.mobile.clouddisk.p219ui.CloudBatchEditActivity;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.clouddisk.p219ui.CloudListAdapter;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.C15916q;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.theartofdev.edmodo.cropper.CropImage;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41240a;
import p1144z3.InterfaceC41863p;
import p584ft.C33154n;
import p716kf.C35305a;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p812of.C38141a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudCategoryListActivity extends BaseActivity {

    /* renamed from: K */
    public static final int f35374K = 28817;

    /* renamed from: L */
    public static final int f35375L = 28818;

    /* renamed from: M */
    public static final int f35376M = 28819;

    /* renamed from: N */
    public static final int f35377N = 29072;

    /* renamed from: O */
    public static final int f35378O = 100;

    /* renamed from: A */
    public MirrorConfig f35379A;

    /* renamed from: b */
    public SwipeRecyclerView f35390b;

    /* renamed from: c */
    public View f35391c;

    /* renamed from: d */
    public View f35392d;

    /* renamed from: e */
    public View f35393e;

    /* renamed from: f */
    public LoadMoreFooter f35394f;

    /* renamed from: g */
    public View f35395g;

    /* renamed from: h */
    public CToolbar f35396h;

    /* renamed from: i */
    public TextView f35397i;

    /* renamed from: j */
    public CloudListAdapter f35398j;

    /* renamed from: k */
    public StiffSearchBar f35399k;

    /* renamed from: l */
    public int f35400l;

    /* renamed from: n */
    public String f35402n;

    /* renamed from: q */
    public int f35405q;

    /* renamed from: s */
    public CloudDiskFile1 f35407s;

    /* renamed from: v */
    public DataSelector<Object> f35410v;

    /* renamed from: w */
    public String f35411w;

    /* renamed from: x */
    public int f35412x;

    /* renamed from: y */
    public int f35413y;

    /* renamed from: z */
    public int f35414z;

    /* renamed from: a */
    public int f35389a = 10;

    /* renamed from: m */
    public int f35401m = CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal();

    /* renamed from: o */
    public List<CloudDiskFile1> f35403o = new ArrayList();

    /* renamed from: p */
    public int f35404p = 1;

    /* renamed from: r */
    public boolean f35406r = false;

    /* renamed from: t */
    public int f35408t = 0;

    /* renamed from: u */
    public int f35409u = 0;

    /* renamed from: B */
    public SwipeRecyclerView.InterfaceC32249g f35380B = new C10469r();

    /* renamed from: C */
    public InterfaceC37622d f35381C = new C10470s();

    /* renamed from: D */
    public CloudListAdapter.InterfaceC10676h f35382D = new C10471t();

    /* renamed from: E */
    public InterfaceC37621c f35383E = new C10472u();

    /* renamed from: F */
    public InterfaceC37623e f35384F = new C10473v();

    /* renamed from: G */
    public InterfaceC37626h f35385G = new C10457f();

    /* renamed from: H */
    public Paint f35386H = new Paint();

    /* renamed from: I */
    public CToolbar.InterfaceC8173c f35387I = new C10458g();

    /* renamed from: J */
    public View.OnClickListener f35388J = new ViewOnClickListenerC10460i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$a */
    public class DialogInterfaceOnClickListenerC10452a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35415a;

        public DialogInterfaceOnClickListenerC10452a(final CloudDiskFile1 val$cloudDiskFile) {
            this.f35415a = val$cloudDiskFile;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudCategoryListActivity.this.m39950V5(this.f35415a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$b */
    public class C10453b implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35417a;

        public C10453b(final CloudDiskFile1 val$cloudDiskFile) {
            this.f35417a = val$cloudDiskFile;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(8);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    EventBus.getDefault().post(new C10382r());
                    CloudCategoryListActivity.this.m39969u6(this.f35417a);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$c */
    public class C10454c extends AbstractC33340c<CloudBaseResponse> {
        public C10454c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C0133a.m637b(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$d */
    public class C10455d implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35420a;

        public C10455d(final CloudDiskFile1 val$cloudDiskFile) {
            this.f35420a = val$cloudDiskFile;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(8);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    EventBus.getDefault().post(new C10382r());
                    CloudCategoryListActivity.this.m39969u6(this.f35420a);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$e */
    public class C10456e extends AbstractC33340c<CloudBaseResponse> {
        public C10456e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C0133a.m637b(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$f */
    public class C10457f implements InterfaceC37626h {
        public C10457f() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            int itemViewType = CloudCategoryListActivity.this.f35398j.getItemViewType(position);
            if (itemViewType == 0 || itemViewType == 1) {
                CloudCategoryListActivity cloudCategoryListActivity = CloudCategoryListActivity.this;
                swipeRightMenu.m154641a(cloudCategoryListActivity.m39926e6(cloudCategoryListActivity.getString(C8207R.string.common_move), CloudCategoryListActivity.this.getResources().getColor(C8207R.color.common_move)));
                CloudCategoryListActivity cloudCategoryListActivity2 = CloudCategoryListActivity.this;
                swipeRightMenu.m154641a(cloudCategoryListActivity2.m39926e6(cloudCategoryListActivity2.getString(C8207R.string.common_rename), CloudCategoryListActivity.this.getResources().getColor(C8207R.color.common_edit)));
                CloudCategoryListActivity cloudCategoryListActivity3 = CloudCategoryListActivity.this;
                swipeRightMenu.m154641a(cloudCategoryListActivity3.m39926e6(cloudCategoryListActivity3.getString(C25727R.string.common_delete), CloudCategoryListActivity.this.getResources().getColor(C8207R.color.common_delete)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$g */
    public class C10458g implements CToolbar.InterfaceC8173c {
        public C10458g() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CloudCategoryListActivity.this.f35396h.getLeftAction()) {
                CloudCategoryListActivity.this.onBackPressed();
                return;
            }
            if (actionView == CloudCategoryListActivity.this.f35396h.getRightAction() && CloudCategoryListActivity.this.f35400l == 1) {
                if (CloudCategoryListActivity.this.f35412x == 1) {
                    CloudCategoryListActivity.this.m39968t6();
                } else {
                    CloudCategoryListActivity.this.m39905A6();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$h */
    public class C10459h implements InterfaceC5575g<File> {
        public C10459h() {
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(File file, Object model, InterfaceC41863p<File> target, DataSource dataSource, boolean isFirstResource) {
            if (file == null || !file.isFile() || !file.exists()) {
                return false;
            }
            C15916q.m61437c(CloudCategoryListActivity.this, Uri.fromFile(file).toString(), CloudCategoryListActivity.this.f35413y, CloudCategoryListActivity.this.f35414z, 1, 203);
            return false;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p<File> target, boolean isFirstResource) {
            C6518a.m23606k(CloudCategoryListActivity.this, "下载失败,请点击重试").m23623s();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$i */
    public class ViewOnClickListenerC10460i implements View.OnClickListener {
        public ViewOnClickListenerC10460i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                CloudCategoryListActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.reload_view) {
                CloudCategoryListActivity.this.m39942x6();
            } else if (v11 == CloudCategoryListActivity.this.f35399k) {
                CloudCategoryListActivity.this.m39920Y5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$j */
    public class C10461j implements InterfaceC8109j {

        /* renamed from: a */
        public final /* synthetic */ Intent f35427a;

        public C10461j(final Intent val$intent) {
            this.f35427a = val$intent;
        }

        @Override // com.chaoxing.library.app.InterfaceC8109j
        /* renamed from: a */
        public Intent mo31061a() {
            return this.f35427a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$k */
    public class C10462k implements Observer<DataSelector<Object>> {
        public C10462k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DataSelector<Object> selector) {
            CloudCategoryListActivity.this.m39970w6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$l */
    public class C10463l implements Observer<C32518b<CloudListResponse>> {
        public C10463l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudCategoryListActivity.this.f35404p == 1) {
                    CloudCategoryListActivity.this.f35391c.setVisibility(0);
                    return;
                } else {
                    CloudCategoryListActivity.this.f35391c.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(8);
                if (apiResponse.f125855c.getResult()) {
                    List<CloudDiskFile1> data = apiResponse.f125855c.getData();
                    if (CloudCategoryListActivity.this.f35404p == 1) {
                        CloudCategoryListActivity.this.f35403o.clear();
                    }
                    if (data.size() < 100) {
                        CloudCategoryListActivity.this.f35390b.m131417o(false, false);
                        CloudCategoryListActivity.this.f35394f.mo31685g(false, false);
                    } else {
                        CloudCategoryListActivity.m39941x5(CloudCategoryListActivity.this);
                        CloudCategoryListActivity.this.f35390b.m131417o(false, true);
                        CloudCategoryListActivity.this.f35394f.mo31685g(false, true);
                    }
                    CloudCategoryListActivity.this.m39953Z5(data);
                    CloudCategoryListActivity.this.f35403o.addAll(data);
                    CloudCategoryListActivity.this.m39945B6();
                    CloudCategoryListActivity.this.f35398j.notifyDataSetChanged();
                    CloudCategoryListActivity.this.m39939v6();
                    return;
                }
                C6518a.m23606k(CloudCategoryListActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                return;
            }
            if (apiResponse.m132373d()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$m */
    public class C10464m extends AbstractC33340c<CloudListResponse> {
        public C10464m() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudCategoryListActivity.this.m39967s6(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$n */
    public class C10465n implements Observer<C32518b<CloudListResponse>> {
        public C10465n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    CloudCategoryListActivity.this.m39959j6(cloudListResponse.getData());
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudCategoryListActivity.this.f35391c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$o */
    public class C10466o extends AbstractC33340c<CloudListResponse> {
        public C10466o() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudListResponse) C0133a.m637b(responseBody.string(), CloudListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$p */
    public class C10467p implements DataSelector.InterfaceC8157b {
        public C10467p() {
        }

        @Override // com.chaoxing.library.data.DataSelector.InterfaceC8157b
        /* renamed from: a */
        public void mo31286a() {
            CloudCategoryListActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$q */
    public class C10468q extends RecyclerView.OnScrollListener {
        public C10468q() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            CloudCategoryListActivity.this.m39964p6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$r */
    public class C10469r implements SwipeRecyclerView.InterfaceC32249g {
        public C10469r() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            CloudCategoryListActivity.this.f35394f.mo31684f();
            CloudCategoryListActivity cloudCategoryListActivity = CloudCategoryListActivity.this;
            cloudCategoryListActivity.m39961m6(cloudCategoryListActivity.f35402n, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$s */
    public class C10470s implements InterfaceC37622d {
        public C10470s() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int adapterPosition) {
            if (CloudCategoryListActivity.this.f35400l == 0) {
                CloudCategoryListActivity.this.m39948T5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$t */
    public class C10471t implements CloudListAdapter.InterfaceC10676h {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$t$a */
        public class a implements Comparator<Object> {
            public a() {
            }

            @Override // java.util.Comparator
            public int compare(Object o12, Object o22) {
                return ((o12 instanceof CloudDiskFile1) && (o22 instanceof CloudDiskFile1) && Objects.equals(((CloudDiskFile1) o12).getResid(), ((CloudDiskFile1) o22).getResid())) ? 0 : 1;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$t$b */
        public class b implements Comparator<Object> {
            public b() {
            }

            @Override // java.util.Comparator
            public int compare(Object o12, Object o22) {
                return ((o12 instanceof CloudDiskFile1) && (o22 instanceof CloudDiskFile1) && Objects.equals(((CloudDiskFile1) o12).getResid(), ((CloudDiskFile1) o22).getResid())) ? 0 : 1;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$t$c */
        public class c implements Comparator<Object> {
            public c() {
            }

            @Override // java.util.Comparator
            public int compare(Object o12, Object o22) {
                return ((o12 instanceof CloudDiskFile1) && (o22 instanceof CloudDiskFile1) && Objects.equals(((CloudDiskFile1) o12).getResid(), ((CloudDiskFile1) o22).getResid())) ? 0 : 1;
            }
        }

        public C10471t() {
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudListAdapter.InterfaceC10676h
        /* renamed from: a */
        public boolean mo39983a(CloudDiskFile1 item) {
            return CloudCategoryListActivity.this.f35410v.m31275g(item, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudListAdapter.InterfaceC10676h
        /* renamed from: b */
        public void mo39984b(boolean select, CloudDiskFile1 item) {
            if (!select) {
                CloudCategoryListActivity.this.f35410v.m31281s(item, new c());
                return;
            }
            if (CloudCategoryListActivity.this.f35410v.m31277j().size() < CloudCategoryListActivity.this.f35389a) {
                CloudCategoryListActivity.this.f35410v.m31270b(item, new b());
                return;
            }
            C6518a.m23606k(CloudCategoryListActivity.this, "最多只能选择" + CloudCategoryListActivity.this.f35389a + "个文件哦").m23623s();
            CloudCategoryListActivity.this.f35398j.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudListAdapter.InterfaceC10676h
        /* renamed from: c */
        public void mo39985c(CloudDiskFile1 item) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$u */
    public class C10472u implements InterfaceC37621c {
        public C10472u() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            CheckBox checkBox;
            CloudDiskFile1 cloudDiskFile1M40732v = CloudCategoryListActivity.this.f35398j.m40732v(position);
            if (CloudCategoryListActivity.this.f35400l == 0) {
                if (cloudDiskFile1M40732v.isIsfile()) {
                    CloudCategoryListActivity.this.m39965q6(cloudDiskFile1M40732v);
                }
            } else {
                if (!cloudDiskFile1M40732v.isIsfile() || (checkBox = (CheckBox) itemView.findViewById(C8207R.id.cb_selector)) == null) {
                    return;
                }
                checkBox.setChecked(!checkBox.isChecked());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$v */
    public class C10473v implements InterfaceC37623e {
        public C10473v() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (!CommonUtils.isFastClick()) {
                CloudDiskFile1 cloudDiskFile1M40732v = CloudCategoryListActivity.this.f35398j.m40732v(position);
                int iM154651c = menuBridge.m154651c();
                if (iM154651c == 0) {
                    CloudCategoryListActivity.this.m39962n6(cloudDiskFile1M40732v);
                    menuBridge.m154649a();
                } else if (iM154651c == 1) {
                    CloudCategoryListActivity.this.m39947T4(cloudDiskFile1M40732v);
                    menuBridge.m154649a();
                } else if (iM154651c == 2) {
                    CloudCategoryListActivity.this.m39972z6(cloudDiskFile1M40732v);
                    menuBridge.m154649a();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCategoryListActivity$w */
    public class DialogInterfaceOnClickListenerC10474w implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10474w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* renamed from: m6 */
    public final void m39961m6(String type, boolean refresh) {
        if (refresh) {
            this.f35404p = 1;
        }
        int i11 = this.f35404p;
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35379A.getFid(), this.f35379A.getIsMirror(), this.f35379A.getMirrorConfig())).m135176k(new C10464m()).m135168c(C2987b.m4497r(this.f35379A.getFid(), this.f35379A.getIsMirror(), this.f35379A.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140531S(m39960k6() ? C35305a.m140473d(C2987b.m4497r(this.f35379A.getFid(), this.f35379A.getIsMirror(), this.f35379A.getMirrorConfig()), AccountManager.m97946E().m97969F().getPuid(), type, 100, i11) : C35305a.m140492w(C2987b.m4497r(this.f35379A.getFid(), this.f35379A.getIsMirror(), this.f35379A.getMirrorConfig()), AccountManager.m97946E().m97969F().getPuid(), type, 100, i11, this.f35411w)).observe(this, new C10463l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A6 */
    public void m39905A6() {
        List<Object> listM31277j = this.f35410v.m31277j();
        ArrayList arrayList = new ArrayList();
        if (this.f35410v.m31278k() instanceof CloudSelectRules) {
            if (((CloudSelectRules) this.f35410v.m31278k()).getNeedOriginalData() == 1) {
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
        m39949U5(listM31277j);
        this.f35410v.m31274f();
        this.f35410v.m31271c(arrayList, null);
        DataSelector.m31246M(this.f35410v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y5 */
    public void m39920Y5() {
        Intent intent = new Intent(this, (Class<?>) CloudSearchActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", this.f35407s);
        bundle.putInt("comeFrom", CloudFragment.f35799k1);
        bundle.putInt("editMode", this.f35400l);
        bundle.putInt("comeFrom", CloudFragment.f35799k1);
        bundle.putInt("folderEnable", this.f35408t);
        bundle.putInt("titleClickAble", this.f35409u);
        bundle.putInt(CloudFragment.f35806r1, this.f35401m);
        bundle.putString("fid", this.f35411w);
        bundle.putBoolean(CloudFragment.f35807s1, this.f35406r);
        bundle.putString("fid", this.f35411w);
        intent.putExtras(bundle);
        if (this.f35400l == 1) {
            startActivityForResult(DataSelector.m31251h(new C10461j(intent), this.f35410v), f35377N);
        } else {
            startActivityForResult(intent, f35377N);
        }
    }

    /* renamed from: c6 */
    public static List<String> m39924c6() {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e6 */
    public C37627i m39926e6(String menu, int backgroundColor) {
        this.f35386H.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f35386H.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f35396h = cToolbar;
        cToolbar.setOnActionClickListener(this.f35387I);
        this.f35396h.getTitleView().setOnClickListener(this.f35388J);
        View viewFindViewById = findViewById(C8207R.id.loading_view);
        this.f35391c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.reload_view);
        this.f35392d = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        View viewFindViewById3 = findViewById(C8207R.id.empty_view);
        this.f35393e = viewFindViewById3;
        this.f35397i = (TextView) viewFindViewById3.findViewById(C8207R.id.tvNoDataTip);
        View viewFindViewById4 = findViewById(C8207R.id.tv_select_no_file_tip);
        this.f35395g = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        this.f35393e.setVisibility(8);
        this.f35390b = (SwipeRecyclerView) findViewById(C8207R.id.recycler_view);
        this.f35390b.setLayoutManager(new LinearLayoutManager(this));
        StiffSearchBar stiffSearchBar = new StiffSearchBar(this);
        this.f35399k = stiffSearchBar;
        stiffSearchBar.setOnClickListener(this.f35388J);
        if (this.f35400l == 0) {
            this.f35390b.setSwipeMenuCreator(this.f35385G);
            this.f35390b.setOnItemMenuClickListener(this.f35384F);
        }
        this.f35390b.setOnItemLongClickListener(this.f35381C);
        this.f35396h.setVisibility(0);
        this.f35390b.m131410c(this.f35399k);
        this.f35399k.m93833a();
        m39946R5();
        this.f35390b.setOnItemClickListener(this.f35383E);
        this.f35390b.addOnScrollListener(new C10468q());
        this.f35398j = new CloudListAdapter(this, this.f35403o);
        if (this.f35400l == 1) {
            this.f35389a = this.f35410v.m31278k().getMaxCount();
            if (this.f35410v.m31278k() instanceof CloudSelectRules) {
                this.f35398j.m40682E(((CloudSelectRules) this.f35410v.m31278k()) == null ? 0 : ((CloudSelectRules) this.f35410v.m31278k()).getChooseSuKe());
                this.f35398j.m40715k0(m39963o6());
                this.f35398j.m40737y0(this.f35410v.m31278k() != null ? this.f35410v.m31278k().isSingle() : false);
            } else {
                this.f35398j.m40682E(0);
            }
        }
        this.f35398j.m40718n0(this.f35382D);
        this.f35398j.m40679C0(this.f35406r);
        this.f35398j.m40678C(m39955b6());
        this.f35398j.m40675A0(m39958i6());
        if (this.f35400l == 1 && (this.f35410v.m31278k() instanceof CloudSelectRules)) {
            this.f35398j.m40675A0(((CloudSelectRules) this.f35410v.m31278k()).getSupportExp());
        }
        this.f35398j.m40693O(this.f35400l);
        this.f35390b.setAdapter(this.f35398j);
        m39970w6();
        m39971y6();
    }

    /* renamed from: x5 */
    public static /* synthetic */ int m39941x5(CloudCategoryListActivity cloudCategoryListActivity) {
        int i11 = cloudCategoryListActivity.f35404p;
        cloudCategoryListActivity.f35404p = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x6 */
    public void m39942x6() {
        m39961m6(this.f35402n, true);
    }

    /* renamed from: B6 */
    public final void m39945B6() {
        HashMap map = new HashMap();
        String strM39954a6 = m39954a6();
        if (C33960f.m137127c(strM39954a6)) {
            return;
        }
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("resArray", strM39954a6);
        ((InterfaceC35306b) C32535s.m132429a().m135176k(new C10466o()).m135166a(new C35308d(this.f35379A.getFid(), this.f35379A.getIsMirror(), this.f35379A.getMirrorConfig())).m135168c(C2987b.m4497r(this.f35379A.getFid(), this.f35379A.getIsMirror(), this.f35379A.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140572i0(map).observe(this, new C10465n());
    }

    /* renamed from: R5 */
    public final void m39946R5() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f35394f = loadMoreFooter;
        this.f35390b.m131409b(loadMoreFooter);
        this.f35390b.setLoadMoreView(this.f35394f);
        this.f35390b.setAutoLoadMore(true);
        this.f35394f.mo31679a(this.f35380B);
        this.f35390b.setLoadMoreListener(this.f35380B);
        this.f35394f.m31681c();
    }

    /* renamed from: T4 */
    public final void m39947T4(CloudDiskFile1 cloudDiskFile) {
        Intent intent = new Intent(this, (Class<?>) CloudEditActivity.class);
        intent.putExtra(CloudFragment.f35806r1, this.f35401m);
        intent.putExtra("fid", this.f35411w);
        intent.putExtra("editItem", cloudDiskFile);
        intent.putExtra("mode", 1);
        startActivityForResult(intent, f35376M);
    }

    /* renamed from: T5 */
    public final void m39948T5() {
        Intent intent = new Intent(this, (Class<?>) CloudBatchEditActivity.class);
        intent.putExtra("params", new CloudBatchEditActivity.Params().setYunPanType(this.f35405q).setFid(this.f35411w).setSortable(false).setMirrorConfig(this.f35379A).setList(this.f35403o));
        startActivityForResult(intent, f35374K);
    }

    /* renamed from: U5 */
    public final void m39949U5(List<Object> list) {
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

    /* renamed from: a6 */
    public final String m39954a6() {
        JSONArray jSONArray = new JSONArray();
        for (int i11 = 0; i11 < this.f35403o.size(); i11++) {
            CloudDiskFile1 cloudDiskFile1 = this.f35403o.get(i11);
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

    /* renamed from: b6 */
    public final List<String> m39955b6() {
        if (this.f35400l != 1) {
            return m39924c6();
        }
        DataSelector<Object> dataSelector = this.f35410v;
        if (dataSelector == null) {
            return m39924c6();
        }
        if (!(dataSelector.m31278k() instanceof CloudSelectRules)) {
            return m39924c6();
        }
        List<String> arrayList = ((CloudSelectRules) this.f35410v.m31278k()) == null ? new ArrayList<>() : ((CloudSelectRules) this.f35410v.m31278k()).getSubscribeSupportExp();
        return arrayList == null ? m39924c6() : arrayList;
    }

    /* renamed from: d6 */
    public final void m39956d6(CloudDiskFile1 cloudDiskFile1) {
        ArrayList arrayList = new ArrayList();
        int iIndexOf = 0;
        for (CloudDiskFile1 cloudDiskFile12 : this.f35403o) {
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
                arrayList.add(topicImage);
                if (Objects.equals(cloudDiskFile1.getObjectId(), cloudDiskFile12.getObjectId())) {
                    iIndexOf = arrayList.indexOf(topicImage);
                }
            }
        }
        TopicImageViewerActivity.m60135G5(this, arrayList, iIndexOf, true);
    }

    /* renamed from: g6 */
    public final String m39957g6(CloudDiskFile1 cloudDiskFile) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("objectId", cloudDiskFile.getObjectId());
            jSONObject.put("size", cloudDiskFile.getSize());
            String name = cloudDiskFile.getName();
            jSONObject.put("name", name);
            String suffix = cloudDiskFile.getSuffix();
            if (C26117w.m106867s(suffix)) {
                suffix = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
            jSONObject.put("suffix", suffix);
            if (!C26117w.m106867s(cloudDiskFile.getResid())) {
                jSONObject.put("resid", cloudDiskFile.getResid());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return "pptData=" + jSONObject.toString();
    }

    /* renamed from: i6 */
    public final List<String> m39958i6() {
        if (this.f35400l != 1) {
            return new ArrayList();
        }
        DataSelector<Object> dataSelector = this.f35410v;
        if (dataSelector == null) {
            return new ArrayList();
        }
        if (!(dataSelector.m31278k() instanceof CloudSelectRules)) {
            return new ArrayList();
        }
        List<String> arrayList = ((CloudSelectRules) this.f35410v.m31278k()) == null ? new ArrayList<>() : ((CloudSelectRules) this.f35410v.m31278k()).getSubscribeCloudSupportExp();
        List<String> arrayList2 = ((CloudSelectRules) this.f35410v.m31278k()) == null ? new ArrayList<>() : ((CloudSelectRules) this.f35410v.m31278k()).getSupportExp();
        if (arrayList2 == null) {
            arrayList2 = new ArrayList<>();
        }
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        return arrayList2;
    }

    /* renamed from: j6 */
    public final void m39959j6(List<CloudDiskFile1> data) {
        if (data == null || data.isEmpty()) {
            return;
        }
        for (CloudDiskFile1 cloudDiskFile1 : data) {
            for (CloudDiskFile1 cloudDiskFile12 : this.f35403o) {
                if (Objects.equals(cloudDiskFile1.getResid(), cloudDiskFile12.getResid())) {
                    cloudDiskFile12.setDuration(cloudDiskFile1.getDuration());
                }
            }
        }
        this.f35398j.notifyDataSetChanged();
    }

    /* renamed from: k6 */
    public final boolean m39960k6() {
        return this.f35401m != CloudFragment.CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal();
    }

    /* renamed from: n6 */
    public final void m39962n6(CloudDiskFile1 cloudDiskFile) {
        Intent intent = new Intent(this, (Class<?>) CloudChooseFolderActivity.class);
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(cloudDiskFile);
        bundle.putParcelableArrayList("moveList", arrayList);
        intent.putExtra(CloudFragment.f35806r1, this.f35401m);
        intent.putExtra("fid", this.f35411w);
        intent.putExtra("mode", this.f35400l);
        intent.putExtras(bundle);
        startActivityForResult(intent, f35375L);
    }

    /* renamed from: o6 */
    public final boolean m39963o6() {
        DataSelector<Object> dataSelector;
        return this.f35400l == 1 && (dataSelector = this.f35410v) != null && (dataSelector.m31278k() instanceof CloudSelectRules) && ((CloudSelectRules) this.f35410v.m31278k()).getNeedOriginalData() == 1;
    }

    /* renamed from: p6 */
    public final void m39964p6() {
        if (this.f35394f.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f35390b.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f35390b.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
            this.f35394f.m31681c();
        } else {
            this.f35394f.m31683e();
        }
    }

    @Subscribe
    public void refreshCloudList(C10382r event) {
        m39961m6(this.f35402n, true);
    }

    /* renamed from: s6 */
    public final CloudListResponse m39967s6(String ss2) {
        CloudListResponse cloudListResponse = (CloudListResponse) C0133a.m637b(ss2, CloudListResponse.class);
        if (cloudListResponse != null) {
            try {
                if (cloudListResponse.getData() != null) {
                    for (CloudDiskFile1 cloudDiskFile1 : cloudListResponse.getData()) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("objectId", cloudDiskFile1.getObjectId());
                        cloudDiskFile1.setParentPath(jSONObject.toString());
                        if (C26117w.m106852d(cloudDiskFile1.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name())) {
                            Resource resource = new Resource();
                            resource.setCataid("100000015");
                            String filepath = cloudDiskFile1.getFilepath();
                            resource.setKey(filepath.lastIndexOf("/") == filepath.length() + (-1) ? C33154n.m134641f(filepath.substring(0, filepath.length() - 1)) : C33154n.m134641f(filepath));
                            ResWeb resWeb = new ResWeb();
                            resWeb.setResTitle(cloudDiskFile1.getName());
                            resWeb.setResUrl(cloudDiskFile1.getFilepath());
                            resWeb.setToolbarType(2);
                            resWeb.setResLogo("https://appswh.chaoxing.com/res/images/app/vclass/cover150.png");
                            resource.setContent(C0133a.m642g(resWeb));
                            cloudDiskFile1.setExtinfo(C0133a.m642g(resource));
                            cloudDiskFile1.setFiletype("COLLECT_CLASS");
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return cloudListResponse;
    }

    /* renamed from: t6 */
    public final void m39968t6() {
        List<Object> listM31277j = this.f35410v.m31277j();
        if (C33960f.m137131g(listM31277j)) {
            return;
        }
        Object obj = listM31277j.get(0);
        if (obj instanceof CloudDiskFile1) {
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
            if (C10355f0.m39466Y(cloudDiskFile1)) {
                String previewUrl = cloudDiskFile1.getPreviewUrl();
                ComponentCallbacks2C5415k componentCallbacks2C5415kM17357H = ComponentCallbacks2C5403c.m17357H(this);
                C5414j<File> c5414jMo17562A = componentCallbacks2C5415kM17357H.mo17562A();
                C5576h c5576h = new C5576h();
                c5576h.m18267F().mo17833b();
                componentCallbacks2C5415kM17357H.mo17582U(c5576h);
                c5414jMo17562A.load(previewUrl);
                c5414jMo17562A.mo17550o1(new C10459h());
                c5414jMo17562A.m17518A1();
            }
        }
    }

    /* renamed from: u6 */
    public final void m39969u6(CloudDiskFile1 deleteDiskFile) {
        Iterator<CloudDiskFile1> it = this.f35403o.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (C26117w.m106852d(deleteDiskFile.getResid(), it.next().getResid())) {
                it.remove();
                this.f35398j.notifyDataSetChanged();
                break;
            }
        }
        m39939v6();
    }

    /* renamed from: w6 */
    public void m39970w6() {
        if (this.f35400l == 0) {
            this.f35396h.getRightAction().setVisibility(8);
            return;
        }
        this.f35396h.getRightAction().setVisibility(0);
        if (this.f35410v.m31277j().isEmpty()) {
            this.f35396h.getRightAction().setText(getString(C8207R.string.comment_done));
            this.f35396h.getRightAction().setTextColor(getResources().getColor(C8207R.color.normal_gray));
            return;
        }
        this.f35396h.getRightAction().setText(getString(C8207R.string.comment_done) + "(" + this.f35410v.m31277j().size() + ")");
        this.f35396h.getRightAction().setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
    }

    /* renamed from: y6 */
    public final void m39971y6() {
        if (C26117w.m106852d(this.f35402n, CloudFragment.Category.image.name())) {
            this.f35396h.getTitleView().setText(getResources().getString(C8207R.string.cloud_category_image));
            return;
        }
        if (C26117w.m106852d(this.f35402n, CloudFragment.Category.audio.name())) {
            this.f35396h.getTitleView().setText(getResources().getString(C8207R.string.cloud_category_music));
            return;
        }
        if (C26117w.m106852d(this.f35402n, CloudFragment.Category.video.name())) {
            this.f35396h.getTitleView().setText(getResources().getString(C8207R.string.cloud_category_video));
            return;
        }
        if (C26117w.m106852d(this.f35402n, CloudFragment.Category.doc.name())) {
            this.f35396h.getTitleView().setText(getResources().getString(C8207R.string.cloud_category_document));
            return;
        }
        if (C26117w.m106852d(this.f35402n, CloudFragment.Category.other.name())) {
            this.f35396h.getTitleView().setText(getResources().getString(C8207R.string.cloud_category_other));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.ppt.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_ppt));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.word.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_word));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.excel.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_excel));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.pdf.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_pdf));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.rar.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_zip));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.epub.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_epub));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.installpackage.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_apk));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.subject.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_special));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.mag.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_qikan));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.newspaper.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_newspaper));
            return;
        }
        if (Objects.equals(this.f35402n, CloudFragment.Category.note.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_note));
        } else if (Objects.equals(this.f35402n, CloudFragment.Category.topic.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_topic));
        } else if (Objects.equals(this.f35402n, CloudFragment.Category.ti.name())) {
            this.f35396h.setTitle(getString(C8207R.string.cloud_category_tiku));
        }
    }

    /* renamed from: z6 */
    public final void m39972z6(final CloudDiskFile1 cloudDiskFile) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v("确定要删除此文件吗?");
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC10474w());
        customerDialog.m24869N(getResources().getString(C8207R.string.f26861ok), new DialogInterfaceOnClickListenerC10452a(cloudDiskFile));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v6 */
    public void m39939v6() {
        m39964p6();
        List<CloudDiskFile1> list = this.f35403o;
        if (list != null && !list.isEmpty()) {
            this.f35395g.setVisibility(8);
            this.f35393e.setVisibility(8);
            this.f35399k.m93836d();
        } else {
            this.f35399k.m93833a();
            if (this.f35400l == 1) {
                this.f35395g.setVisibility(0);
            } else {
                this.f35393e.setVisibility(0);
                this.f35397i.setText(C8207R.string.no_cloud_category_tip);
            }
        }
    }

    /* renamed from: V5 */
    public final void m39950V5(CloudDiskFile1 cloudDiskFile) {
        if (m39960k6()) {
            m39951W5(cloudDiskFile);
        } else {
            m39952X5(cloudDiskFile);
        }
    }

    /* renamed from: W5 */
    public final void m39951W5(CloudDiskFile1 cloudDiskFile) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35379A.getFid(), this.f35379A.getIsMirror(), this.f35379A.getMirrorConfig())).m135176k(new C10456e()).m135168c(C2987b.m4497r(this.f35379A.getFid(), this.f35379A.getIsMirror(), this.f35379A.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140542X0(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile.getResid()).observe(this, new C10455d(cloudDiskFile));
    }

    /* renamed from: X5 */
    public final void m39952X5(CloudDiskFile1 cloudDiskFile) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35379A.getFid(), this.f35379A.getIsMirror(), this.f35379A.getMirrorConfig())).m135176k(new C10454c()).m135168c(C2987b.m4497r(this.f35379A.getFid(), this.f35379A.getIsMirror(), this.f35379A.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140518L0(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile.getResid(), this.f35411w).observe(this, new C10453b(cloudDiskFile));
    }

    /* renamed from: Z5 */
    public final void m39953Z5(List<CloudDiskFile1> list) {
        Iterator<CloudDiskFile1> it = list.iterator();
        while (it.hasNext()) {
            CloudDiskFile1 next = it.next();
            Iterator<CloudDiskFile1> it2 = this.f35403o.iterator();
            while (it2.hasNext()) {
                if (C26117w.m106852d(it2.next().getResid(), next.getResid())) {
                    it.remove();
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 29072 && resultCode == -1 && data != null && this.f35400l == 1) {
            setResult(-1, data);
            finish();
        }
        if (resultCode == -1 && data != null) {
            String schemeSpecificPart = CropImage.m123342c(data).getUri().getSchemeSpecificPart();
            if (!C33960f.m137129e(schemeSpecificPart)) {
                List<Object> listM31277j = this.f35410v.m31277j();
                if (!C33960f.m137131g(listM31277j)) {
                    Object obj = listM31277j.get(0);
                    if (obj instanceof CloudDiskFile1) {
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                        if (C10355f0.m39466Y(cloudDiskFile1)) {
                            cloudDiskFile1.setFilepath(schemeSpecificPart);
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            m39905A6();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cloud_category);
        Intent intent = getIntent();
        EventBus.getDefault().register(this);
        this.f35400l = intent.getIntExtra("editMode", 0);
        this.f35408t = intent.getIntExtra("folderEnable", 0);
        this.f35409u = intent.getIntExtra("titleClickAble", 0);
        this.f35407s = (CloudDiskFile1) intent.getParcelableExtra("folder");
        this.f35412x = intent.getIntExtra("cutImage", 0);
        this.f35413y = intent.getIntExtra(C41240a.f149743f, 1);
        this.f35414z = intent.getIntExtra(C41240a.f149744g, 1);
        CloudFragment.CLOUD_TYPE cloud_type = CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD;
        this.f35405q = intent.getIntExtra(CloudFragment.f35806r1, cloud_type.ordinal());
        this.f35411w = intent.getStringExtra("fid");
        MirrorConfig mirrorConfig = (MirrorConfig) intent.getParcelableExtra("mirrorConfig");
        this.f35379A = mirrorConfig;
        if (mirrorConfig == null) {
            this.f35379A = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
        }
        DataSelector<Object> dataSelectorM31252l = DataSelector.m31252l(getIntent(), Object.class);
        this.f35410v = dataSelectorM31252l;
        DataSelector.m31256q(dataSelectorM31252l, this, new C10462k());
        DataSelector.m31255p(this, this.f35410v, new C10467p());
        this.f35401m = intent.getIntExtra(CloudFragment.f35806r1, cloud_type.ordinal());
        this.f35402n = intent.getStringExtra("type");
        this.f35406r = intent.getBooleanExtra(CloudFragment.f35807s1, false);
        initView();
        m39961m6(this.f35402n, false);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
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

    /* renamed from: q6 */
    public final void m39965q6(CloudDiskFile1 cloudDiskFile) {
        if (C26117w.m106852d(cloudDiskFile.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name())) {
            m39966r6(cloudDiskFile);
            return;
        }
        if (C10355f0.m39491l0(cloudDiskFile)) {
            new C21234p().m83857i(this, this, (Resource) C0133a.m637b(cloudDiskFile.getExtinfo(), Resource.class));
        } else {
            if (C10355f0.m39466Y(cloudDiskFile)) {
                m39956d6(cloudDiskFile);
                return;
            }
            Intent intent = new Intent(this, (Class<?>) CloudDetailsActivity.class);
            if (C10355f0.m39501q0(this.f35407s)) {
                intent.putExtra("from", CloudDetailsActivity.f35512T);
            } else if (m39960k6()) {
                intent.putExtra("from", CloudDetailsActivity.f35513U);
            }
            intent.putExtra("cloudFile", cloudDiskFile);
            startActivity(intent);
        }
    }

    /* renamed from: r6 */
    public final void m39966r6(CloudDiskFile1 cloudDiskFile) {
        C22674c.m90871b(this, cloudDiskFile.getName(), cloudDiskFile.getFilepath());
    }
}
