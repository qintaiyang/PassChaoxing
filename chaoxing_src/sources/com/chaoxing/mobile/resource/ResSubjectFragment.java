package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.LabelHeader;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.resource.C21092c0;
import com.chaoxing.mobile.resource.p246ui.C21572l;
import com.chaoxing.mobile.resource.p246ui.CreateSubjectActivity;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import ml.C37769f;
import p1063wv.C41243d;
import p899qv.C39327a;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResSubjectFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: E */
    public static final int f76705E = 1;

    /* renamed from: F */
    public static final int f76706F = 2;

    /* renamed from: G */
    public static final int f76707G = 36960;

    /* renamed from: H */
    public static final int f76708H = 36961;

    /* renamed from: I */
    public static final int f76709I = 36962;

    /* renamed from: J */
    public static final String f76710J = "protocol";

    /* renamed from: A */
    public Resource f76711A;

    /* renamed from: e */
    public CToolbar f76715e;

    /* renamed from: f */
    public SwipeRecyclerView f76716f;

    /* renamed from: g */
    public View f76717g;

    /* renamed from: h */
    public View f76718h;

    /* renamed from: i */
    public TextView f76719i;

    /* renamed from: l */
    public SubjectListAdapter f76722l;

    /* renamed from: m */
    public C37769f f76723m;

    /* renamed from: n */
    public SearchBar f76724n;

    /* renamed from: o */
    public Resource f76725o;

    /* renamed from: p */
    public Activity f76726p;

    /* renamed from: j */
    public C21234p f76720j = new C21234p();

    /* renamed from: k */
    public List<Resource> f76721k = new ArrayList();

    /* renamed from: q */
    public C26167c f76727q = new C26167c();

    /* renamed from: r */
    public String f76728r = "";

    /* renamed from: s */
    public CToolbar.InterfaceC8173c f76729s = new C20900h();

    /* renamed from: t */
    public InterfaceC37621c f76730t = new C20901i();

    /* renamed from: u */
    public InterfaceC37626h f76731u = new C20902j();

    /* renamed from: v */
    public Paint f76732v = new Paint();

    /* renamed from: w */
    public InterfaceC37622d f76733w = new C20903k();

    /* renamed from: x */
    public C21092c0.k f76734x = new C20905m();

    /* renamed from: y */
    public C21092c0.l f76735y = new C20906n();

    /* renamed from: z */
    public InterfaceC37623e f76736z = new C20907o();

    /* renamed from: B */
    public C21092c0.i f76712B = new C20896d();

    /* renamed from: C */
    public C21092c0.j f76713C = new C20897e();

    /* renamed from: D */
    public C21092c0.m f76714D = new C20898f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$a */
    public class DialogInterfaceOnClickListenerC20893a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C37625g f76737a;

        /* renamed from: b */
        public final /* synthetic */ CustomerDialog f76738b;

        public DialogInterfaceOnClickListenerC20893a(final C37625g val$menuBridge, final CustomerDialog val$cd) {
            this.f76737a = val$menuBridge;
            this.f76738b = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C37625g c37625g = this.f76737a;
            if (c37625g != null) {
                c37625g.m154649a();
            }
            this.f76738b.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$b */
    public class DialogInterfaceOnClickListenerC20894b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76740a;

        /* renamed from: b */
        public final /* synthetic */ C37625g f76741b;

        public DialogInterfaceOnClickListenerC20894b(final Resource val$resource, final C37625g val$menuBridge) {
            this.f76740a = val$resource;
            this.f76741b = val$menuBridge;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ResSubjectFragment.this.m82533Z9(this.f76740a);
            C37625g c37625g = this.f76741b;
            if (c37625g != null) {
                c37625g.m154649a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$c */
    public class C20895c implements C21092c0.m {
        public C20895c() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: a */
        public void mo82565a(Resource item, Result result) throws InterruptedException {
            if (ResSubjectFragment.this.isAdded()) {
                if (result.getStatus() == 1) {
                    C37769f.m155342o(ResSubjectFragment.this.getActivity()).m155347j(AccountManager.m97946E().m97969F().getUid(), item.getCataid(), item.getKey());
                    C21092c0.m83175u().m83192n(item);
                    ResSubjectFragment.this.m82527N9(item);
                } else {
                    ResSubjectFragment.this.f76715e.getRightAction().setEnabled(true);
                    ResSubjectFragment.this.f76717g.setVisibility(8);
                    C6518a.m23606k(ResSubjectFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: b */
        public void mo82566b(Resource item) {
            ResSubjectFragment.this.f76715e.getRightAction().setEnabled(false);
            ResSubjectFragment.this.f76717g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$d */
    public class C20896d implements C21092c0.i {
        public C20896d() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.i
        /* renamed from: a */
        public List<Resource> mo82567a() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(ResSubjectFragment.this.f76711A);
            return arrayList;
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.i
        /* renamed from: b */
        public Resource mo82568b() {
            return C21092c0.m83173p(ResSubjectFragment.this.f76725o);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$e */
    public class C20897e implements C21092c0.j {
        public C20897e() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: a */
        public void mo82569a(Resource folder, List<Resource> movedList) {
            ResSubjectFragment.this.f76721k.clear();
            ResSubjectFragment.this.f76722l.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: c */
        public void mo82571c() {
            ResSubjectFragment.this.f76721k.clear();
            ResSubjectFragment.this.f76722l.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: e */
        public void mo82573e(List<Resource> deleteList) {
            ResSubjectFragment.this.f76721k.clear();
            ResSubjectFragment.this.f76722l.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: b */
        public void mo82570b(Resource item) {
            WebViewerUtil.m93623c().m93628g();
            Resource resourceM83174q = C21092c0.m83174q(C21092c0.m83173p(ResSubjectFragment.this.f76725o), item.getCataid(), item.getKey());
            if (resourceM83174q != null) {
                Iterator<Resource> it = resourceM83174q.getParent().getSubResource().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Resource next = it.next();
                    if (C26117w.m106852d(item.getCataid(), next.getCataid()) && C26117w.m106852d(item.getKey(), next.getKey())) {
                        it.remove();
                        break;
                    }
                }
            }
            Iterator it2 = ResSubjectFragment.this.f76721k.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Resource resource = (Resource) it2.next();
                if (C26117w.m106852d(item.getCataid(), resource.getCataid()) && C26117w.m106852d(item.getKey(), resource.getKey())) {
                    it2.remove();
                    break;
                }
            }
            ResSubjectFragment.this.f76722l.notifyDataSetChanged();
            ResSubjectFragment.this.f76715e.getRightAction().setEnabled(true);
            ResSubjectFragment.this.f76717g.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: d */
        public void mo82572d(Resource folder, Resource movedResource) {
            Resource next;
            WebViewerUtil.m93623c().m93628g();
            Resource resourceM83173p = C21092c0.m83173p(ResSubjectFragment.this.f76725o);
            Resource resourceM83174q = C21092c0.m83174q(resourceM83173p, movedResource.getCataid(), movedResource.getKey());
            if (resourceM83174q != null) {
                Iterator<Resource> it = resourceM83174q.getParent().getSubResource().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (C26117w.m106852d(movedResource.getCataid(), next.getCataid()) && C26117w.m106852d(movedResource.getKey(), next.getKey())) {
                            it.remove();
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next == null) {
                    return;
                }
                next.setCfid(movedResource.getCfid());
                next.setOrder(movedResource.getOrder());
                Resource resourceM83174q2 = C21092c0.m83174q(resourceM83173p, folder.getCataid(), folder.getKey());
                if (resourceM83174q2 != null) {
                    next.setParent(resourceM83174q2);
                    resourceM83174q2.getSubResource().add(0, next);
                }
                Resource resourceM83174q3 = C21092c0.m83174q(resourceM83173p, ResSubjectFragment.this.f76725o.getCataid(), ResSubjectFragment.this.f76725o.getKey());
                if (resourceM83174q3 != null) {
                    resourceM83173p = resourceM83174q3;
                }
                ResSubjectFragment.this.m82535ba(resourceM83173p);
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.j
        /* renamed from: f */
        public void mo82574f(Resource item) {
            WebViewerUtil.m93623c().m93628g();
            C21092c0.m83175u().m83198w(ResSubjectFragment.this.f76726p);
            ResSubjectFragment.this.f76715e.getRightAction().setEnabled(true);
            ResSubjectFragment.this.f76717g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$f */
    public class C20898f implements C21092c0.m {
        public C20898f() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: b */
        public void mo82566b(Resource item) {
            ResSubjectFragment.this.f76715e.getRightAction().setEnabled(false);
            ResSubjectFragment.this.f76717g.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.m
        /* renamed from: a */
        public void mo82565a(Resource item, Result result) throws InterruptedException {
            if (result.getStatus() == 1) {
                C37769f.m155342o(ResSubjectFragment.this.getActivity()).m155354s(item);
                C21092c0.m83175u().m83183H(item);
            } else {
                ResSubjectFragment.this.f76715e.getRightAction().setEnabled(true);
                ResSubjectFragment.this.f76717g.setVisibility(8);
                C6518a.m23606k(ResSubjectFragment.this.getActivity(), result.getMessage()).m23623s();
            }
            ResSubjectFragment.this.f76717g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$g */
    public class ViewOnClickListenerC20899g implements View.OnClickListener {
        public ViewOnClickListenerC20899g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResSubjectFragment.this.m82562ca();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$h */
    public class C20900h implements CToolbar.InterfaceC8173c {
        public C20900h() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == ResSubjectFragment.this.f76715e.getRightAction2()) {
                if (!ResSubjectFragment.this.m82530S9()) {
                    ResSubjectFragment.this.m82557P9();
                    return;
                } else {
                    ResSubjectFragment resSubjectFragment = ResSubjectFragment.this;
                    resSubjectFragment.m82536da(resSubjectFragment.f76715e.getRightAction2());
                    return;
                }
            }
            if (view == ResSubjectFragment.this.f76715e.getRightAction()) {
                ResSubjectFragment resSubjectFragment2 = ResSubjectFragment.this;
                resSubjectFragment2.m82536da(resSubjectFragment2.f76715e.getRightAction());
            } else if (view == ResSubjectFragment.this.f76715e.getLeftAction()) {
                ResSubjectFragment.this.getActivity().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$i */
    public class C20901i implements InterfaceC37621c {
        public C20901i() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            Resource resource;
            if (CommonUtils.isFastClick() || (resource = (Resource) ResSubjectFragment.this.f76722l.getItem(position)) == null) {
                return;
            }
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                ResSubjectActivity.m82497W4(ResSubjectFragment.this.getActivity(), "", resource.getKey());
                MobclickAgent.onEvent(ResSubjectFragment.this.getContext(), "openFolder");
            } else {
                ResSubjectFragment.this.f76720j.m83857i(ResSubjectFragment.this.getContext(), ResSubjectFragment.this, resource);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$j */
    public class C20902j implements InterfaceC37626h {
        public C20902j() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            Resource resource = (Resource) ResSubjectFragment.this.f76722l.getItem(position);
            if (!C26117w.m106852d(resource.getCataid(), "100000017")) {
                String string = resource.getTopsign() == 1 ? ResSubjectFragment.this.getString(C8207R.string.topic_Unpin) : ResSubjectFragment.this.getString(C8207R.string.topic_Top);
                ResSubjectFragment resSubjectFragment = ResSubjectFragment.this;
                rightMenu.m154641a(resSubjectFragment.m82528Q9(string, resSubjectFragment.getResources().getColor(C8207R.color.public_swipe_menu_gray)));
                ResSubjectFragment resSubjectFragment2 = ResSubjectFragment.this;
                rightMenu.m154641a(resSubjectFragment2.m82528Q9(resSubjectFragment2.getString(C8207R.string.common_move), ResSubjectFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_blue)));
                ResSubjectFragment resSubjectFragment3 = ResSubjectFragment.this;
                rightMenu.m154641a(resSubjectFragment3.m82528Q9(resSubjectFragment3.getString(C25727R.string.delete), ResSubjectFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_red)));
                return;
            }
            String string2 = resource.getTopsign() == 1 ? ResSubjectFragment.this.getString(C8207R.string.topic_Unpin) : ResSubjectFragment.this.getString(C8207R.string.topic_Top);
            ResSubjectFragment resSubjectFragment4 = ResSubjectFragment.this;
            rightMenu.m154641a(resSubjectFragment4.m82528Q9(string2, resSubjectFragment4.getResources().getColor(C8207R.color.public_swipe_menu_gray)));
            ResSubjectFragment resSubjectFragment5 = ResSubjectFragment.this;
            rightMenu.m154641a(resSubjectFragment5.m82528Q9(resSubjectFragment5.getString(C8207R.string.common_move), ResSubjectFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_blue)));
            ResSubjectFragment resSubjectFragment6 = ResSubjectFragment.this;
            rightMenu.m154641a(resSubjectFragment6.m82528Q9(resSubjectFragment6.getString(C8207R.string.common_rename), ResSubjectFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_orange)));
            ResSubjectFragment resSubjectFragment7 = ResSubjectFragment.this;
            rightMenu.m154641a(resSubjectFragment7.m82528Q9(resSubjectFragment7.getString(C25727R.string.delete), ResSubjectFragment.this.getResources().getColor(C8207R.color.public_swipe_menu_red)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$k */
    public class C20903k implements InterfaceC37622d {
        public C20903k() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int position) {
            if (((Resource) ResSubjectFragment.this.f76722l.getItem(position)) == null) {
                return;
            }
            ResSubjectFragment.this.m82556O9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$l */
    public class C20904l implements C26167c.e {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$l$a */
        public class a implements C16753a.c {
            public a() {
            }

            @Override // com.chaoxing.mobile.login.C16753a.c
            /* renamed from: a */
            public void mo35347a() {
                ResSubjectFragment.this.m82561Y9();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$l$b */
        public class b implements C16753a.d {
            public b() {
            }

            @Override // com.chaoxing.mobile.login.C16753a.d
            public void onCancel() {
            }
        }

        public C20904l() {
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            ResSubjectFragment.this.f76727q.m107252f();
            if (C26117w.m106852d(item, ResSubjectFragment.this.getString(C8207R.string.create_folder))) {
                ResSubjectFragment.this.m82532X9();
                return;
            }
            if (C26117w.m106852d(item, ResSubjectFragment.this.getString(C8207R.string.create_resource))) {
                C16753a.m64941b(ResSubjectFragment.this.requireContext(), 1, "当前账号暂未实名认证，根据法律法规规定，创建专题需要您完成实名认证。", new a(), new b(), ResSubjectFragment.f76709I);
                return;
            }
            if (C26117w.m106852d(item, ResSubjectFragment.this.getString(C8207R.string.common_batch_edit))) {
                ResSubjectFragment.this.m82556O9();
            } else if (C26117w.m106852d(item, ResSubjectFragment.this.getString(C8207R.string.create_folder_subject))) {
                C21572l.m85066d(ResSubjectFragment.this.f76726p, ResourceClassBridge.m82692k(ResSubjectFragment.this.f76725o));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$m */
    public class C20905m implements C21092c0.k {
        public C20905m() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.k
        /* renamed from: a */
        public void mo82575a(boolean refreshable) {
            if (!ResSubjectFragment.this.isAdded() || ResSubjectFragment.this.f76717g == null) {
                return;
            }
            ResSubjectFragment.this.f76717g.setVisibility(8);
            ResSubjectFragment resSubjectFragment = ResSubjectFragment.this;
            resSubjectFragment.m82535ba(resSubjectFragment.f76725o);
            if (C26117w.m106852d(ResSubjectFragment.this.f76728r, C40097a.c.f146144f) || !refreshable) {
                return;
            }
            ResSubjectFragment.this.m82559U9();
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.k
        public void onStart() {
            if (!ResSubjectFragment.this.isAdded() || ResSubjectFragment.this.f76717g == null) {
                return;
            }
            ResSubjectFragment.this.f76717g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$n */
    public class C20906n implements C21092c0.l {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$n$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ResSubjectFragment.this.m82559U9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C20906n() {
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.l
        /* renamed from: b */
        public void mo82576b(String message) {
            if (!ResSubjectFragment.this.isAdded() || ResSubjectFragment.this.f76717g == null) {
                return;
            }
            ResSubjectFragment.this.f76717g.setVisibility(8);
            if (ResSubjectFragment.this.f76721k.isEmpty()) {
                ResSubjectFragment.this.f76718h.setOnClickListener(new a());
                ResSubjectFragment.this.f76718h.setVisibility(0);
            }
            C6518a.m23606k(ResSubjectFragment.this.getActivity(), message).m23623s();
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.l
        public void onStart() {
            if (!ResSubjectFragment.this.isAdded() || ResSubjectFragment.this.f76717g == null) {
                return;
            }
            ResSubjectFragment.this.f76718h.setVisibility(8);
            if (ResSubjectFragment.this.f76721k.isEmpty()) {
                ResSubjectFragment.this.f76717g.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.resource.C21092c0.l
        public void onSuccess(String message) {
            if (!ResSubjectFragment.this.isAdded() || ResSubjectFragment.this.f76717g == null) {
                return;
            }
            ResSubjectFragment.this.f76717g.setVisibility(8);
            ResSubjectFragment resSubjectFragment = ResSubjectFragment.this;
            resSubjectFragment.m82535ba(resSubjectFragment.f76725o);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResSubjectFragment$o */
    public class C20907o implements InterfaceC37623e {
        public C20907o() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (!CommonUtils.isFastClick()) {
                Resource resource = (Resource) ResSubjectFragment.this.f76722l.getItem(position);
                int iM154651c = menuBridge.m154651c();
                if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                    if (iM154651c == 0) {
                        if (resource.getTopsign() == 0) {
                            C21092c0.m83175u().m83182G(ResSubjectFragment.this.f76726p, ResSubjectFragment.this.f76725o, resource, ResSubjectFragment.this.f76714D);
                        } else if (resource.getTopsign() == 1) {
                            C21092c0.m83175u().m83189j(ResSubjectFragment.this.f76726p, ResSubjectFragment.this.f76725o, resource, ResSubjectFragment.this.f76714D);
                        }
                        menuBridge.m154649a();
                        return;
                    }
                    if (iM154651c == 1) {
                        ResSubjectFragment.this.f76711A = resource;
                        ResSubjectFragment.this.m82560V9();
                        menuBridge.m154649a();
                        return;
                    } else if (iM154651c == 2) {
                        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                            ResSubjectFragment.this.m82534aa(resource);
                        }
                        menuBridge.m154649a();
                        return;
                    } else {
                        if (iM154651c == 3) {
                            ResSubjectFragment.this.m82564ga(resource, menuBridge);
                            return;
                        }
                        return;
                    }
                }
                if (iM154651c == 0) {
                    if (resource.getTopsign() == 0) {
                        C21092c0.m83175u().m83182G(ResSubjectFragment.this.f76726p, ResSubjectFragment.this.f76725o, resource, ResSubjectFragment.this.f76714D);
                    } else if (resource.getTopsign() == 1) {
                        C21092c0.m83175u().m83189j(ResSubjectFragment.this.f76726p, ResSubjectFragment.this.f76725o, resource, ResSubjectFragment.this.f76714D);
                    }
                    menuBridge.m154649a();
                    return;
                }
                if (iM154651c == 1) {
                    ResSubjectFragment.this.f76711A = resource;
                    ResSubjectFragment.this.m82560V9();
                    menuBridge.m154649a();
                } else if (iM154651c == 2) {
                    ResSubjectFragment.this.m82564ga(resource, menuBridge);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m82527N9(final Resource resource) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        C21586v.m85231G(getContext()).m85295z(this.f76726p, arrayList, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public C37627i m82528Q9(String menu, int backgroundColor) {
        this.f76732v.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f76732v.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: R9 */
    private void m82529R9() {
        startActivity(new Intent(getActivity(), (Class<?>) ResSubjectSearchActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public boolean m82530S9() {
        Resource resource = this.f76725o;
        return resource == null || resource.getParent() == null || C21081a0.m83141a(this.f76725o).getCfid() == -1;
    }

    /* renamed from: W9 */
    public static ResSubjectFragment m82531W9() {
        return new ResSubjectFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m82532X9() {
        Resource resource = this.f76725o;
        if (resource == null) {
            return;
        }
        SubjectFolderCreatorActivity.m83061q5(getActivity(), C21081a0.m83141a(resource).getCfid(), f76707G);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m82534aa(Resource folder) {
        long cfid = C21081a0.m83141a(this.f76725o).getCfid();
        Intent intent = new Intent(getActivity(), (Class<?>) SubjectFolderCreatorActivity.class);
        intent.putExtra("folderKey", folder.getKey());
        intent.putExtra("folderId", C21081a0.m83141a(folder).getCfid());
        intent.putExtra("folderName", C21081a0.m83141a(folder).getFolderName());
        intent.putExtra("parentFolderId", cfid);
        intent.putExtra("operation", 1);
        startActivityForResult(intent, f76708H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m82535ba(Resource item) {
        if (item != null) {
            this.f76725o = C21092c0.m83175u().m83194r(item.getCataid(), item.getKey());
        }
        if (this.f76725o == null) {
            this.f76725o = C21092c0.m83175u().m83196t();
        }
        this.f76721k.clear();
        ArrayList arrayList = new ArrayList();
        for (Resource resource : this.f76725o.getSubResource()) {
            if (resource.getTopsign() == 1) {
                arrayList.add(resource);
            }
        }
        for (Resource resource2 : this.f76725o.getSubResource()) {
            if (resource2.getTopsign() != 1) {
                arrayList.add(resource2);
            }
        }
        this.f76721k.addAll(arrayList);
        this.f76722l.notifyDataSetChanged();
        m82537ea();
        if (this.f76725o.getParent() == null) {
            if (!this.f76721k.isEmpty()) {
                this.f76719i.setVisibility(8);
                return;
            } else {
                this.f76719i.setText(C8207R.string.subject_no_data);
                this.f76719i.setVisibility(0);
                return;
            }
        }
        if (!this.f76721k.isEmpty()) {
            this.f76719i.setVisibility(8);
        } else {
            this.f76719i.setText(C8207R.string.subjectfolder_no_data);
            this.f76719i.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m82536da(View parent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C8207R.string.create_folder));
        arrayList.add(getString(C8207R.string.common_batch_edit));
        Resource resource = this.f76725o;
        if (resource != null && C21081a0.m83141a(resource).getCfid() != -1) {
            arrayList.add(getString(C8207R.string.create_folder_subject));
        }
        arrayList.add(getString(C8207R.string.create_resource));
        this.f76727q.m107249c(getActivity(), arrayList);
        if (m82530S9()) {
            this.f76727q.m107259m(parent, 53, (int) C6514d.m23592a(this.f76726p, 8.0f), 0);
        } else {
            this.f76727q.m107254h(this.f76726p, C25727R.drawable.bg_popup_mid);
            this.f76727q.m107259m(parent, 53, (int) C6514d.m23592a(this.f76726p, 38.0f), 0);
        }
        this.f76727q.m107256j(new C20904l());
    }

    /* renamed from: ea */
    private void m82537ea() {
        Resource resource = this.f76725o;
        if (resource == null || resource.getParent() == null) {
            m82563fa();
            this.f76715e.getRightAction2().setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
            this.f76715e.getRightAction2().setVisibility(0);
            this.f76715e.getRightAction().setVisibility(8);
            return;
        }
        this.f76715e.setTitle(C21081a0.m83141a(this.f76725o).getFolderName());
        this.f76715e.getRightAction2().setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.group_shared, 0, 0, 0);
        this.f76715e.getRightAction2().setVisibility(0);
        this.f76715e.getRightAction().setVisibility(0);
    }

    private void initView(View view) {
        this.f76715e = (CToolbar) view.findViewById(C8207R.id.toolbar);
        m82563fa();
        this.f76715e.setOnActionClickListener(this.f76729s);
        this.f76715e.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.lv_subject);
        this.f76716f = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f76716f.setSwipeMenuCreator(this.f76731u);
        this.f76716f.setOnItemClickListener(this.f76730t);
        this.f76716f.setOnItemLongClickListener(this.f76733w);
        this.f76716f.setOnItemMenuClickListener(this.f76736z);
        m82555L9();
        SubjectListAdapter subjectListAdapter = new SubjectListAdapter(getActivity(), this.f76721k);
        this.f76722l = subjectListAdapter;
        this.f76716f.setAdapter(subjectListAdapter);
        View viewFindViewById = view.findViewById(C8207R.id.pbWait);
        this.f76717g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.reload);
        this.f76718h = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        if (getArguments().getInt("toolBar", 1) == 2) {
            view.findViewById(C8207R.id.toolbar).setVisibility(8);
        } else {
            view.findViewById(C8207R.id.toolbar).setVisibility(0);
        }
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_message_tip);
        this.f76719i = textView;
        textView.setVisibility(8);
        if (AccountManager.m97946E().m98012c0()) {
            this.f76719i.setVisibility(8);
            this.f76715e.getRightAction2().setVisibility(8);
        }
    }

    /* renamed from: L9 */
    public final void m82555L9() {
        SearchBar searchBar = new SearchBar(getActivity());
        this.f76724n = searchBar;
        searchBar.setSearchText(C8207R.string.chaoxing_finding);
        this.f76724n.setOnClickListener(this);
        this.f76716f.m131410c(this.f76724n);
        boolean z11 = C39327a.f143001G;
        if (m82530S9() && z11) {
            LabelHeader labelHeader = new LabelHeader(getContext());
            labelHeader.setIcon(C8207R.drawable.ic_resource_bookmark);
            labelHeader.m41456c();
            labelHeader.setLabel(getString(C8207R.string.subscrip_res_center));
            labelHeader.setLabelTextColor(-16737793);
            labelHeader.setOnClickListener(new ViewOnClickListenerC20899g());
            this.f76716f.m131410c(labelHeader);
        }
    }

    /* renamed from: O9 */
    public final void m82556O9() {
        Intent intent = new Intent(getActivity(), (Class<?>) SubjectListEditorActivity.class);
        intent.putExtra("operation", 0);
        intent.putExtra("folderKey", this.f76725o.getKey());
        startActivity(intent);
    }

    /* renamed from: P9 */
    public final void m82557P9() {
        Resource resource = new Resource();
        resource.setCataid(this.f76725o.getCataid());
        resource.setKey(this.f76725o.getKey());
        resource.setContent(this.f76725o.getContent());
        resource.setCataName(this.f76725o.getCataName());
        resource.setTopsign(this.f76725o.getTopsign());
        resource.setOwner(this.f76725o.getOwner());
        resource.setUnitId(this.f76725o.getUnitId());
        resource.setCfid(this.f76725o.getCfid());
        resource.setId(this.f76725o.getId());
        resource.setOrder(this.f76725o.getOrder());
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(37);
        sourceData.setResource(resource);
        Account account = new Account();
        account.setUid(resource.getOwner());
        if (!C26117w.m106865q(account.getUid())) {
            sourceData.setUser(account);
        }
        C13449m.m51823M(getContext(), sourceData);
    }

    /* renamed from: Y9 */
    public final void m82561Y9() {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateSubjectActivity.class);
        intent.putExtra("type", CreateSubjectActivity.f78502A);
        Resource resource = this.f76725o;
        if (resource != null) {
            intent.putExtra("folderId", C21081a0.m83141a(resource).getCfid() + "");
        }
        this.f76726p.startActivity(intent);
    }

    /* renamed from: ca */
    public final void m82562ca() {
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setTitle(getString(C8207R.string.subscrip_res_center));
        webViewerParams.setUrl(C21883s.m86618B7("专题市场", AccountManager.m97946E().m97969F().getFid()));
        webViewerParams.setShowCloseBtnOnForwardPage(0);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: fa */
    public final void m82563fa() {
        if (C26117w.m106852d(this.f76728r, f76710J)) {
            this.f76715e.setTitle(C8207R.string.createsubject);
        } else {
            this.f76715e.setTitle(C8207R.string.mine_createsubject);
        }
    }

    /* renamed from: M9 */
    private boolean m82526M9(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017") && resource.getSubResource() != null && !resource.getSubResource().isEmpty()) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24879v("提示");
            customerDialog.m24858C("文件夹中存在内容不允许删除");
            customerDialog.m24867L(C8207R.string.f26861ok, null);
            customerDialog.show();
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m82533Z9(Resource item) {
        C21092c0.m83175u().m83191m(getActivity(), item, new C20895c());
    }

    /* renamed from: T9 */
    public final void m82558T9() {
        C21092c0.m83175u().m83197v(getActivity(), true);
    }

    /* renamed from: U9 */
    public final void m82559U9() {
        C21092c0.m83175u().m83198w(getActivity());
    }

    /* renamed from: V9 */
    public final void m82560V9() {
        C21092c0.m83175u().m83179D(this.f76712B);
        Intent intent = new Intent(getActivity(), (Class<?>) SubjectListEditorActivity.class);
        intent.putExtra("operation", 1);
        intent.putExtra("moveMethod", 1);
        startActivity(intent);
    }

    /* renamed from: ga */
    public final void m82564ga(Resource resource, C37625g menuBridge) {
        String string;
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            if (C26117w.m106852d(resource.getCataid(), "100000017") && resource.getSubResource() != null && !resource.getSubResource().isEmpty()) {
                string = getString(C8207R.string.comment_delete_folder_nonempty_message);
            } else {
                string = getString(C8207R.string.comment_delete_folder_empty_message);
            }
        } else {
            string = getString(C8207R.string.subject_delete_tip);
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(string);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC20893a(menuBridge, customerDialog));
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC20894b(resource, menuBridge));
        customerDialog.show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Resource resource = this.f76725o;
        if (resource != null && resource.getSubResource() != null && !this.f76725o.getSubResource().isEmpty()) {
            m82535ba(this.f76725o);
        } else {
            m82558T9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws InterruptedException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 36960) {
            if (resultCode == -1) {
                WebViewerUtil.m93623c().m93628g();
                return;
            }
            return;
        }
        if (requestCode == 36961 && resultCode == -1 && data != null) {
            WebViewerUtil.m93623c().m93628g();
            String stringExtra = data.getStringExtra("folderKey");
            String stringExtra2 = data.getStringExtra("folderName");
            Iterator<Resource> it = this.f76721k.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource next = it.next();
                if (C26117w.m106852d(next.getCataid(), "100000017") && C26117w.m106852d(next.getKey(), stringExtra)) {
                    FolderInfo folderInfo = (FolderInfo) next.getContents();
                    folderInfo.setFolderName(stringExtra2);
                    next.setContent(C41243d.m166798a().m107913D(folderInfo));
                    break;
                }
            }
            this.f76722l.notifyDataSetChanged();
            for (Resource resource : this.f76725o.getSubResource()) {
                if (C26117w.m106852d(resource.getCataid(), "100000017") && C26117w.m106852d(resource.getKey(), stringExtra)) {
                    FolderInfo folderInfo2 = (FolderInfo) resource.getContents();
                    folderInfo2.setFolderName(stringExtra2);
                    resource.setContent(C41243d.m166798a().m107913D(folderInfo2));
                    this.f76723m.m155354s(resource);
                    return;
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f76726p = getActivity();
        C21092c0.m83175u().m83180E(this.f76734x);
        C21092c0.m83175u().m83181F(this.f76735y);
        C21092c0.m83175u().m83186f(this.f76713C);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == this.f76724n.getId()) {
            m82529R9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.activity_res_suject, (ViewGroup) null);
        this.f76723m = new C37769f(getActivity());
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f76728r = arguments.getString("from");
            String string = arguments.getString("folderKey");
            if (!C26117w.m106865q(string)) {
                this.f76725o = C21092c0.m83175u().m83194r("100000017", string);
            }
        }
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C21092c0.m83175u().m83176A(this.f76734x);
        C21092c0.m83175u().m83177B(this.f76735y);
        C21092c0.m83175u().m83178C(this.f76713C);
        super.onDestroy();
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
