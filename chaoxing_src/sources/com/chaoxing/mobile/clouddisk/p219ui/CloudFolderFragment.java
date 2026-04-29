package com.chaoxing.mobile.clouddisk.p219ui;

import ae.C0133a;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10382r;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudListResponse;
import com.chaoxing.mobile.clouddisk.bean.FolderShare;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFolderAdapter;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Mirror;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import nf.C37950g;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import p047bk.C2987b;
import p509d9.InterfaceC32467c;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudFolderFragment extends BaseFragment implements InterfaceC32467c {

    /* renamed from: E */
    public static final int f35727E = 500;

    /* renamed from: F */
    public static final int f35728F = 16786;

    /* renamed from: G */
    public static final int f35729G = 20881;

    /* renamed from: e */
    public CToolbar f35734e;

    /* renamed from: f */
    public SwipeRecyclerView f35735f;

    /* renamed from: g */
    public View f35736g;

    /* renamed from: h */
    public View f35737h;

    /* renamed from: i */
    public TextView f35738i;

    /* renamed from: j */
    public SwipeBackLayout f35739j;

    /* renamed from: k */
    public LoadMoreFooter f35740k;

    /* renamed from: n */
    public CloudFolderAdapter f35743n;

    /* renamed from: o */
    public CloudDiskFile1 f35744o;

    /* renamed from: p */
    public CloudDiskFile1 f35745p;

    /* renamed from: q */
    public CloudDiskFile1 f35746q;

    /* renamed from: s */
    public int f35748s;

    /* renamed from: w */
    public String f35752w;

    /* renamed from: x */
    public MirrorConfig f35753x;

    /* renamed from: l */
    public List<CloudDiskFile1> f35741l = new ArrayList();

    /* renamed from: m */
    public List<CloudDiskFile1> f35742m = new ArrayList();

    /* renamed from: r */
    public Handler f35747r = new Handler();

    /* renamed from: t */
    public int f35749t = CloudFragment.CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal();

    /* renamed from: u */
    public int f35750u = 1;

    /* renamed from: v */
    public int f35751v = 1;

    /* renamed from: y */
    public SwipeRecyclerView.InterfaceC32249g f35754y = new C10581a0();

    /* renamed from: z */
    public CloudFolderAdapter.InterfaceC10576d f35755z = new C10582b();

    /* renamed from: A */
    public CloudFolderAdapter.InterfaceC10579g f35730A = new C10583c();

    /* renamed from: B */
    public CToolbar.InterfaceC8173c f35731B = new C10584d();

    /* renamed from: C */
    public View.OnClickListener f35732C = new ViewOnClickListenerC10585e();

    /* renamed from: D */
    public InterfaceC37621c f35733D = new C10586f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$a */
    public class C10580a implements Observer<C32518b<CloudListResponse>> {
        public C10580a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c != null) {
                    CloudFolderFragment.this.f35744o.setShareInfo(apiResponse.f125855c.getShareInfo());
                }
                CloudFolderFragment.this.m40362V9(apiResponse.f125855c);
                return;
            }
            apiResponse.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$a0 */
    public class C10581a0 implements SwipeRecyclerView.InterfaceC32249g {
        public C10581a0() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            CloudFolderFragment.this.f35740k.mo31684f();
            CloudFolderFragment.this.m40365Z9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$b */
    public class C10582b implements CloudFolderAdapter.InterfaceC10576d {
        public C10582b() {
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudFolderAdapter.InterfaceC10576d
        /* renamed from: a */
        public void mo40311a(CloudDiskFile1 folder) {
            CloudFolderFragment.this.m40371ha(folder);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudFolderAdapter.InterfaceC10576d
        /* renamed from: b */
        public boolean mo40312b(CloudDiskFile1 folder) {
            return !CloudFolderFragment.this.m40354L9(folder);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudFolderAdapter.InterfaceC10576d
        /* renamed from: c */
        public boolean mo40313c(CloudDiskFile1 folder) {
            return CloudFolderFragment.this.m40353K9(folder);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$c */
    public class C10583c implements CloudFolderAdapter.InterfaceC10579g {
        public C10583c() {
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudFolderAdapter.InterfaceC10579g
        /* renamed from: a */
        public boolean mo40314a(CloudDiskFile1 item) {
            return CloudFolderFragment.this.m40364Y9(item);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudFolderAdapter.InterfaceC10579g
        /* renamed from: b */
        public void mo40315b(boolean select, CloudDiskFile1 item) {
            if (select) {
                ((CloudListHubFragment) CloudFolderFragment.this.getParentFragment()).m40741n9(item);
            } else {
                CloudFolderFragment.this.m40335la(item);
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudFolderAdapter.InterfaceC10579g
        /* renamed from: c */
        public void mo40316c(CloudDiskFile1 item) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$d */
    public class C10584d implements CToolbar.InterfaceC8173c {
        public C10584d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CloudFolderFragment.this.f35734e.getLeftAction()) {
                CloudFolderFragment.this.getActivity().onBackPressed();
            } else if (actionView == CloudFolderFragment.this.f35734e.getRightAction()) {
                CloudFolderFragment.this.m40324N9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$e */
    public class ViewOnClickListenerC10585e implements View.OnClickListener {
        public ViewOnClickListenerC10585e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.reload_view) {
                CloudFolderFragment.this.m40333ka();
            } else if (id2 == C8207R.id.no_data_tip) {
                CloudFolderFragment.this.m40324N9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$f */
    public class C10586f implements InterfaceC37621c {
        public C10586f() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            CloudDiskFile1 cloudDiskFile1M40306p = CloudFolderFragment.this.f35743n.m40306p(position);
            if (CloudFolderFragment.this.f35748s == 32920 || CloudFolderFragment.this.f35748s == 32919) {
                if (C10355f0.m39473c0(cloudDiskFile1M40306p)) {
                    CloudFolderFragment.this.m40371ha(cloudDiskFile1M40306p);
                    return;
                } else {
                    CloudFolderFragment.this.m40355M9(cloudDiskFile1M40306p);
                    return;
                }
            }
            if (CloudFolderFragment.this.m40354L9(cloudDiskFile1M40306p)) {
                return;
            }
            if (C10355f0.m39473c0(cloudDiskFile1M40306p)) {
                CloudFolderFragment.this.m40371ha(cloudDiskFile1M40306p);
            } else if (CloudFolderFragment.this.m40326X9()) {
                CloudFolderFragment.this.m40369da(cloudDiskFile1M40306p);
            } else {
                CloudFolderFragment.this.m40370ea(cloudDiskFile1M40306p);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$g */
    public class C10587g implements Observer<C32518b<CloudListResponse>> {
        public C10587g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132375f()) {
                CloudFolderFragment.this.f35736g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    CloudFolderFragment.this.m40363W9(cloudListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$h */
    public class C10588h extends AbstractC33340c<CloudListResponse> {
        public C10588h() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFolderFragment.this.m40329ia(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$i */
    public class C10589i implements Observer<C32518b<CloudListResponse>> {
        public C10589i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132375f()) {
                CloudFolderFragment.this.f35736g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    CloudFolderFragment.this.m40363W9(cloudListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$j */
    public class C10590j extends AbstractC33340c<CloudListResponse> {
        public C10590j() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFolderFragment.this.m40329ia(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$k */
    public class C10591k implements SwipeBackLayout.InterfaceC26159c {
        public C10591k() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            CloudFolderFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$l */
    public class C10592l implements Observer<C32518b<CloudListResponse>> {
        public C10592l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132375f()) {
                CloudFolderFragment.this.f35736g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    CloudFolderFragment.this.m40363W9(cloudListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$m */
    public class C10593m extends AbstractC33340c<CloudListResponse> {
        public C10593m() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFolderFragment.this.m40329ia(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$n */
    public class C10594n implements Observer<C32518b<CloudBaseResponse>> {
        public C10594n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                    if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                        C6518a.m23606k(CloudFolderFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                        EventBus.getDefault().post(new C10382r());
                        CloudFolderFragment.this.getActivity().setResult(-1);
                        CloudFolderFragment.this.getActivity().finish();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$o */
    public class C10595o extends AbstractC33340c<CloudBaseResponse> {
        public C10595o() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C0133a.m637b(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$p */
    public class C10596p implements Observer<C32518b<CloudListResponse>> {
        public C10596p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132375f()) {
                CloudFolderFragment.this.f35736g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    CloudFolderFragment.this.m40363W9(cloudListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$q */
    public class C10597q extends AbstractC33340c<CloudListResponse> {
        public C10597q() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFolderFragment.this.m40329ia(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$r */
    public class C10598r implements Observer<C32518b<CloudListResponse>> {
        public C10598r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132375f()) {
                CloudFolderFragment.this.f35736g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    CloudFolderFragment.this.m40363W9(cloudListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$s */
    public class C10599s extends AbstractC33340c<CloudListResponse> {
        public C10599s() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFolderFragment.this.m40329ia(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$t */
    public class C10600t implements Observer<C32518b<CloudListResponse>> {
        public C10600t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudFolderFragment.this.f35750u == 1) {
                    CloudFolderFragment.this.f35736g.setVisibility(0);
                    return;
                } else {
                    CloudFolderFragment.this.f35736g.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    CloudFolderFragment.this.m40362V9(cloudListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$u */
    public class C10601u extends AbstractC33340c<CloudListResponse> {
        public C10601u() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFolderFragment.this.m40329ia(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$v */
    public class C10602v implements Observer<C32518b<CloudListResponse>> {
        public C10602v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudFolderFragment.this.f35750u == 1) {
                    CloudFolderFragment.this.f35736g.setVisibility(0);
                    return;
                } else {
                    CloudFolderFragment.this.f35736g.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    CloudFolderFragment.this.m40362V9(cloudListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$w */
    public class C10603w extends AbstractC33340c<CloudListResponse> {
        public C10603w() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFolderFragment.this.m40329ia(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$x */
    public class C10604x implements Observer<C32518b<CloudListResponse>> {
        public C10604x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudFolderFragment.this.f35750u == 1) {
                    CloudFolderFragment.this.f35736g.setVisibility(0);
                    return;
                } else {
                    CloudFolderFragment.this.f35736g.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
                CloudListResponse cloudListResponse = apiResponse.f125855c;
                if (cloudListResponse != null) {
                    CloudFolderFragment.this.m40362V9(cloudListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudFolderFragment.this.f35736g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$y */
    public class C10605y extends AbstractC33340c<CloudListResponse> {
        public C10605y() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudListResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudFolderFragment.this.m40329ia(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderFragment$z */
    public class C10606z extends RecyclerView.OnScrollListener {
        public C10606z() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            CloudFolderFragment.this.m40328ga();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m40324N9() {
        m40358Q9(null, 0, f35729G);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m40333ka() {
        m40365Z9(true);
    }

    /* renamed from: aa */
    public final void m40366aa(boolean refresh) {
        if (refresh) {
            this.f35751v = 1;
        }
        int i11 = this.f35751v;
        CloudDiskFile1 cloudDiskFile1 = this.f35744o;
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m135176k(new C10605y()).m135168c(C2987b.m4497r(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140515K(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1 == null ? "" : cloudDiskFile1.getShareInfo().getRw().getShareid(), this.f35744o.getResid(), i11, 500).observe(this, new C10604x());
    }

    /* renamed from: ca */
    public final void m40368ca(boolean refresh) {
        if (refresh) {
            this.f35750u = 1;
        }
        int i11 = this.f35750u;
        CloudDiskFile1 cloudDiskFile1 = this.f35744o;
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m135176k(new C10601u()).m135168c(C2987b.m4497r(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140611y(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1 == null ? "" : cloudDiskFile1.getResid(), i11, 500, this.f35752w).observe(this, new C10600t());
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: G9 */
    private void m40323G9() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f35740k = loadMoreFooter;
        this.f35735f.m131409b(loadMoreFooter);
        this.f35735f.setLoadMoreView(this.f35740k);
        this.f35735f.setAutoLoadMore(true);
        this.f35740k.mo31679a(this.f35754y);
        this.f35735f.setLoadMoreListener(this.f35754y);
        this.f35740k.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public boolean m40326X9() {
        return this.f35749t != CloudFragment.CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal();
    }

    /* renamed from: fa */
    public static Fragment m40327fa(Bundle arguments) {
        CloudFolderFragment cloudFolderFragment = new CloudFolderFragment();
        cloudFolderFragment.setArguments(arguments);
        return cloudFolderFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m40328ga() {
        if (this.f35740k.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f35735f.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (this.f35735f.getAdapter().getItemCount() - 2 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1 || iFindFirstVisibleItemPosition == -1) {
            this.f35740k.m31681c();
        } else {
            this.f35740k.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public CloudListResponse m40329ia(String ss2) {
        return (CloudListResponse) C0133a.m637b(ss2, CloudListResponse.class);
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.title_bar);
        this.f35734e = cToolbar;
        cToolbar.setOnActionClickListener(this.f35731B);
        this.f35734e.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.create_folder, 0, 0, 0);
        this.f35734e.getRightAction().setImportantForAccessibility(2);
        this.f35734e.getLeftAction().setContentDescription("返回按钮");
        if (C10355f0.m39475d0(this.f35744o)) {
            this.f35734e.getRightAction().setVisibility(8);
        } else {
            this.f35734e.getRightAction().setVisibility(0);
        }
        if (this.f35748s == 32919) {
            this.f35734e.getTitleView().setText(getContext().getResources().getString(C8207R.string.mine_header_clond));
        } else {
            this.f35734e.getTitleView().setText(getContext().getResources().getString(C8207R.string.move_to));
        }
        View viewFindViewById = view.findViewById(C8207R.id.loading_view);
        this.f35736g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.reload_view);
        this.f35737h = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView = (TextView) view.findViewById(C8207R.id.no_data_tip);
        this.f35738i = textView;
        textView.setVisibility(8);
        this.f35735f = (SwipeRecyclerView) view.findViewById(C8207R.id.recycler_view);
        this.f35735f.setLayoutManager(new LinearLayoutManager(getContext()));
        m40323G9();
        this.f35735f.setOnItemClickListener(this.f35733D);
        this.f35735f.addOnScrollListener(new C10606z());
        CloudFolderAdapter cloudFolderAdapter = new CloudFolderAdapter(getContext(), this.f35741l);
        this.f35743n = cloudFolderAdapter;
        cloudFolderAdapter.m40307q(this.f35755z);
        this.f35743n.m40310t(this.f35730A);
        this.f35735f.setAdapter(this.f35743n);
    }

    /* renamed from: K9 */
    public final boolean m40353K9(CloudDiskFile1 folder) {
        int i11 = this.f35748s;
        if (i11 == 32920 || i11 == 32919) {
            return true;
        }
        boolean z11 = false;
        if (this.f35746q == null || C26117w.m106852d(folder.getResid(), this.f35746q.getResid())) {
            List<CloudDiskFile1> list = this.f35742m;
            if (list != null) {
                for (CloudDiskFile1 cloudDiskFile1 : list) {
                    if (!cloudDiskFile1.isIsfile()) {
                        C26117w.m106852d(folder.getResid(), cloudDiskFile1.getResid());
                    }
                    z11 = true;
                }
            }
        } else {
            Iterator<CloudDiskFile1> it = this.f35742m.iterator();
            if (it.hasNext()) {
                CloudDiskFile1 next = it.next();
                return next.isIsfile() || !C26117w.m106852d(folder.getResid(), next.getResid());
            }
        }
        return z11;
    }

    /* renamed from: M9 */
    public final void m40355M9(CloudDiskFile1 folder) {
        Intent intent = new Intent();
        intent.putExtra("folder", folder);
        getActivity().setResult(-1, intent);
        getActivity().finish();
        C10365p.m39545e(folder, this.f35744o);
    }

    /* renamed from: O9 */
    public final CloudDiskFile1 m40356O9(String curDir) {
        CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
        this.f35745p = cloudDiskFile1;
        cloudDiskFile1.setName(getString(C8207R.string.comment_root_folder));
        if (C26117w.m106867s(curDir)) {
            curDir = "0";
        }
        this.f35745p.setResid(curDir);
        this.f35745p.setObjectId("-1");
        this.f35745p.setPuid(AccountManager.m97946E().m97969F().getPuid());
        this.f35745p.setIsempty(true);
        return this.f35745p;
    }

    /* renamed from: P9 */
    public final CloudDiskFile1 m40357P9(String curDir) {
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
        cloudDiskFile1.setIsfile(false);
        cloudDiskFile1.setCloudType(this.f35749t);
        cloudDiskFile1.setIsfile(false);
        return cloudDiskFile1;
    }

    /* renamed from: Q9 */
    public final void m40358Q9(CloudDiskFile1 cloudDiskFile, int mode, int requestCode) {
        CloudDiskFile1 cloudDiskFile1;
        Intent intent = new Intent(getContext(), (Class<?>) CloudEditActivity.class);
        intent.putExtra("folder", this.f35744o);
        if (cloudDiskFile != null && (cloudDiskFile1 = this.f35744o) != null) {
            cloudDiskFile.setShareInfo(cloudDiskFile1.getShareInfo());
        }
        intent.putExtra("fid", this.f35752w);
        intent.putExtra("editItem", cloudDiskFile);
        intent.putExtra(CloudFragment.f35806r1, this.f35749t);
        intent.putExtra("mirrorConfig", this.f35753x);
        intent.putExtra("mode", mode);
        startActivityForResult(intent, requestCode);
    }

    /* renamed from: S9 */
    public final String m40359S9() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f35742m.size(); i11++) {
            if (i11 == this.f35742m.size() - 1) {
                sb2.append(this.f35742m.get(i11).getResid() + "");
            } else {
                sb2.append(this.f35742m.get(i11).getResid() + ",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: U9 */
    public int m40361U9() {
        for (CloudDiskFile1 cloudDiskFile1 : this.f35741l) {
            if (cloudDiskFile1.isIsfile()) {
                return this.f35741l.indexOf(cloudDiskFile1);
            }
        }
        return 0;
    }

    /* renamed from: ba */
    public final void m40367ba(boolean refresh) {
        if (C10355f0.m39501q0(this.f35744o)) {
            m40366aa(false);
            return;
        }
        if (refresh) {
            this.f35750u = 1;
        }
        int i11 = this.f35750u;
        CloudDiskFile1 cloudDiskFile1 = this.f35744o;
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m135176k(new C10603w()).m135168c(C2987b.m4497r(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140495A(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1 == null ? "" : cloudDiskFile1.getResid(), i11, 500).observe(this, new C10602v());
    }

    /* renamed from: da */
    public final void m40369da(CloudDiskFile1 folder) {
        if (C10355f0.m39495n0(this.f35746q, folder)) {
            if (C10355f0.m39495n0(null, folder)) {
                m40352J9(folder);
                return;
            } else if (C10355f0.m39464W(this.f35746q, folder)) {
                m40350H9(folder);
                return;
            } else {
                m40351I9(folder);
                return;
            }
        }
        if (C10355f0.m39463V(this.f35746q, folder)) {
            m40372ma(folder);
        } else if (C10355f0.m39495n0(null, folder)) {
            m40373na(folder);
        } else {
            m40350H9(folder);
        }
    }

    /* renamed from: ha */
    public final void m40371ha(CloudDiskFile1 folder) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", folder);
        bundle.putParcelableArrayList("moveList", (ArrayList) this.f35742m);
        bundle.putParcelable("parentItem", this.f35746q);
        bundle.putInt("mode", this.f35748s);
        bundle.putInt(CloudFragment.f35806r1, this.f35749t);
        bundle.putString("fid", this.f35752w);
        bundle.putParcelable("mirrorConfig", this.f35753x);
        CloudFolderFragment cloudFolderFragment = new CloudFolderFragment();
        cloudFolderFragment.setArguments(bundle);
        ((HubFragment) getParentFragment()).m22180k9(cloudFolderFragment, false, true);
    }

    /* renamed from: oa */
    public final void m40374oa(CloudDiskFile1 editFile) {
        if (this.f35744o == null) {
            CloudDiskFile1 cloudDiskFile1 = this.f35745p;
            int iIndexOf = cloudDiskFile1 != null ? this.f35741l.indexOf(cloudDiskFile1) : 0;
            if (this.f35741l.size() > iIndexOf) {
                this.f35741l.add(iIndexOf + 1, editFile);
            } else {
                this.f35741l.add(0, editFile);
            }
        } else {
            this.f35741l.add(0, editFile);
        }
        this.f35743n.notifyDataSetChanged();
        m40331ja();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 20881 && resultCode == -1 && data != null) {
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) data.getParcelableExtra("editItem");
            CloudDiskFile1 cloudDiskFile12 = this.f35744o;
            if (cloudDiskFile12 == null) {
                CloudDiskFile1 cloudDiskFile13 = this.f35745p;
                if (cloudDiskFile13 != null) {
                    cloudDiskFile1.setShareInfo(cloudDiskFile13.getShareInfo());
                }
            } else {
                cloudDiskFile1.setShareInfo(cloudDiskFile12.getShareInfo());
            }
            m40374oa(cloudDiskFile1);
        }
    }

    /* renamed from: R9 */
    private void m40325R9(List<CloudDiskFile1> list) {
        CloudDiskFile1 cloudDiskFile1;
        Iterator<CloudDiskFile1> it = list.iterator();
        while (it.hasNext()) {
            CloudDiskFile1 next = it.next();
            if (!next.isIsfile() && (cloudDiskFile1 = this.f35744o) != null && cloudDiskFile1.getShareInfo() != null) {
                next.setShareInfo(this.f35744o.getShareInfo());
            }
            Iterator<CloudDiskFile1> it2 = this.f35741l.iterator();
            while (it2.hasNext()) {
                if (C26117w.m106852d(it2.next().getResid(), next.getResid())) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: ja */
    private void m40331ja() {
        m40328ga();
        List<CloudDiskFile1> list = this.f35741l;
        if (list != null && !list.isEmpty()) {
            this.f35738i.setVisibility(8);
            return;
        }
        this.f35738i.setVisibility(0);
        if (this.f35744o == null) {
            SpannableString spannableString = new SpannableString(getContext().getResources().getString(C8207R.string.create_folder_first));
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 2, spannableString.length(), 0);
            this.f35738i.setText(spannableString);
            this.f35738i.setOnClickListener(this.f35732C);
            return;
        }
        this.f35738i.setText(getContext().getResources().getString(C8207R.string.no_folder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m40335la(CloudDiskFile1 item) {
        Iterator<CloudDiskFile1> it = ((CloudListHubFragment) getParentFragment()).m40745r9().iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(item.getResid(), it.next().getResid())) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: H9 */
    public final void m40350H9(CloudDiskFile1 folder) {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m135176k(new C10590j()).m135168c(C2987b.m4497r(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140609x(AccountManager.m97946E().m97969F().getPuid(), folder.getResid(), folder.getShareInfo().getShareid(), m40359S9()).observe(this, new C10589i());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: I9 */
    public final void m40351I9(CloudDiskFile1 folder) {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m135176k(new C10593m()).m135168c(C2987b.m4497r(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140568h(AccountManager.m97946E().m97969F().getPuid(), folder.getResid(), folder.getShareInfo().getShareid(), m40359S9()).observe(this, new C10592l());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: J9 */
    public final void m40352J9(CloudDiskFile1 folder) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m135176k(new C10597q()).m135168c(C2987b.m4497r(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140603u(AccountManager.m97946E().m97969F().getPuid(), folder.getResid(), m40359S9()).observe(this, new C10596p());
    }

    /* renamed from: L9 */
    public final boolean m40354L9(CloudDiskFile1 folder) {
        int i11;
        if (!C10355f0.m39473c0(folder) && (i11 = this.f35748s) != 32920 && i11 != 32919 && i11 != 33024) {
            if (this.f35746q != null && C26117w.m106852d(folder.getResid(), this.f35746q.getResid())) {
                return true;
            }
            List<CloudDiskFile1> list = this.f35742m;
            if (list != null) {
                Iterator<CloudDiskFile1> it = list.iterator();
                while (it.hasNext()) {
                    if (C26117w.m106852d(folder.getResid(), it.next().getResid())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: T9 */
    public final void m40360T9() {
        String resid;
        C37950g c37950gM156311c = C37950g.m156311c();
        if (C10355f0.m39473c0(this.f35744o)) {
            resid = "0";
        } else {
            resid = this.f35744o.getResid();
        }
        c37950gM156311c.m156312a(resid, this.f35753x).observe(this, new C10580a());
    }

    /* renamed from: V9 */
    public final void m40362V9(CloudListResponse result) {
        try {
            if (result.getResult()) {
                if (this.f35750u == 1) {
                    this.f35741l.clear();
                }
                CloudDiskFile1 cloudDiskFile1 = this.f35744o;
                if (cloudDiskFile1 == null && this.f35745p == null) {
                    m40356O9(result.getCurDir());
                    if (result.getShareCount() > 0) {
                        this.f35741l.add(m40357P9(result.getCurDir()));
                    }
                    this.f35741l.add(this.f35745p);
                } else if (cloudDiskFile1 != null) {
                    cloudDiskFile1.setShareInfo(result.getShareInfo());
                }
                List<CloudDiskFile1> data = result.getData();
                if (data.size() < 500) {
                    this.f35735f.m131417o(false, false);
                    this.f35740k.mo31685g(false, false);
                } else {
                    this.f35750u++;
                    this.f35735f.m131417o(false, true);
                    this.f35740k.mo31685g(false, true);
                }
                m40325R9(data);
                this.f35741l.addAll(data);
                this.f35743n.notifyDataSetChanged();
                m40331ja();
                return;
            }
            this.f35737h.setVisibility(0);
            this.f35737h.setOnClickListener(this.f35732C);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: W9 */
    public final void m40363W9(CloudListResponse data) throws Resources.NotFoundException {
        String string;
        if (data.getResult()) {
            List<CloudDiskFile1> data2 = data.getData();
            if (data2 != null && data2.size() > 0) {
                if (this.f35742m.size() > 1) {
                    string = getResources().getString(C8207R.string.cloud_has_same_name_mutiple);
                } else {
                    string = getResources().getString(C8207R.string.cloud_has_same_name);
                }
                data.setMsg(string);
            }
            C6518a.m23606k(getContext(), data.getMsg()).m23623s();
            EventBus.getDefault().post(new C10382r());
            getActivity().setResult(-1);
            getActivity().finish();
            return;
        }
        C6518a.m23606k(getContext(), data.getMsg()).m23623s();
    }

    /* renamed from: Y9 */
    public final boolean m40364Y9(CloudDiskFile1 item) {
        Iterator<CloudDiskFile1> it = ((CloudListHubFragment) getParentFragment()).m40745r9().iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(item.getResid(), it.next().getResid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Z9 */
    public final void m40365Z9(boolean refresh) {
        if (m40326X9()) {
            CloudDiskFile1 cloudDiskFile1 = this.f35744o;
            if (cloudDiskFile1 != null) {
                if (C10355f0.m39473c0(cloudDiskFile1)) {
                    m40360T9();
                    return;
                } else {
                    m40367ba(refresh);
                    return;
                }
            }
            m40367ba(refresh);
            return;
        }
        m40368ca(refresh);
    }

    /* renamed from: ea */
    public final void m40370ea(CloudDiskFile1 folder) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m135176k(new C10599s()).m135168c(C2987b.m4497r(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140498B0(AccountManager.m97946E().m97969F().getPuid(), folder.getResid(), m40359S9(), this.f35752w).observe(this, new C10598r());
    }

    /* renamed from: ma */
    public final void m40372ma(CloudDiskFile1 folder) {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m135176k(new C10588h()).m135168c(C2987b.m4497r(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140512I0(AccountManager.m97946E().m97969F().getPuid(), this.f35742m.get(0).getResid(), this.f35746q.getShareInfo().getShareid(), folder.getShareInfo().getShareid(), this.f35746q.getShareInfo().getOwner(), folder.getPuid(), folder.getResid()).observe(this, new C10587g());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: na */
    public final void m40373na(CloudDiskFile1 folder) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m135176k(new C10595o()).m135168c(C2987b.m4497r(this.f35753x.getFid(), this.f35753x.getIsMirror(), this.f35753x.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140559e(AccountManager.m97946E().m97969F().getPuid(), this.f35746q.getShareInfo().getShareid(), folder.getResid(), this.f35742m.get(0).getResid()).observe(this, new C10594n());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (this.f35744o == null) {
            this.f35739j.setEnableGesture(false);
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        C10365p.m39543c();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String mirrorConfig;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_cloud_folder, container, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f35742m = arguments.getParcelableArrayList("moveList");
            this.f35744o = (CloudDiskFile1) arguments.getParcelable("folder");
            this.f35752w = arguments.getString("fid");
            this.f35746q = (CloudDiskFile1) arguments.getParcelable("parentItem");
            this.f35748s = arguments.getInt("mode", CloudFolderAdapter.f35701h);
            MirrorConfig mirrorConfig2 = (MirrorConfig) arguments.getParcelable("mirrorConfig");
            this.f35753x = mirrorConfig2;
            if (mirrorConfig2 == null) {
                this.f35753x = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
            }
            if (this.f35744o != null) {
                this.f35753x = new MirrorConfig();
                if (this.f35744o.getIsMirror() == 1) {
                    this.f35753x.setIsMirror(this.f35744o.getIsMirror());
                    this.f35753x.setFid(this.f35744o.getFid());
                    MirrorConfig mirrorConfig3 = this.f35753x;
                    if (C33960f.m137129e(this.f35744o.getMirrorConfig())) {
                        mirrorConfig = C2987b.m4488i(this.f35744o.getFid());
                    } else {
                        mirrorConfig = this.f35744o.getMirrorConfig();
                    }
                    mirrorConfig3.setMirrorConfig(mirrorConfig);
                    if (C33960f.m137139o(this.f35744o.getFid())) {
                        Mirror mirrorM32294a = C8528c.m32294a(this.f35744o.getFid());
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
            this.f35749t = arguments.getInt(CloudFragment.f35806r1, CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal());
        }
        initView(viewInflate);
        SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f35754y;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        this.f35739j = swipeBackLayout;
        swipeBackLayout.m107196u();
        this.f35739j.setOnSwipeBackListener(new C10591k());
        View viewM107188m = this.f35739j.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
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
