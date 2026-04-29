package com.chaoxing.mobile.group.p230ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10852z;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.bean.SubscribeStatus;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.ResourceCountLoading;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.ResourceAdapter;
import com.chaoxing.mobile.group.branch.TopicListActivity;
import com.chaoxing.mobile.group.p230ui.C15927s2;
import com.chaoxing.mobile.group.p230ui.C15954z1;
import com.chaoxing.mobile.group.p230ui.GroupResourceAdapter;
import com.chaoxing.mobile.group.p230ui.ResourceFolderCreatorActivity;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.statistic.YunPanAnalysis;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.MyInfoEditActivity;
import com.fanzhou.C25727R;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.C26167c;
import com.fanzhou.widget.ListFooter;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.net.URLEncoder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jm.C35161a;
import jm.C35164d;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import org.json.JSONObject;
import p1063wv.C41243d;
import p716kf.C35305a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupResourceFragmentNew extends BaseFragment implements View.OnClickListener, DataLoader.OnCompleteListener, AdapterView.OnItemClickListener, InterfaceC0165e {

    /* renamed from: C0 */
    public static final int f52746C0 = 65318;

    /* renamed from: P0 */
    public static final int f52747P0 = 65319;

    /* renamed from: V0 */
    public static final int f52748V0 = 65328;

    /* renamed from: W */
    public static final int f52749W = 0;

    /* renamed from: W0 */
    public static final int f52750W0 = 65329;

    /* renamed from: X */
    public static final int f52751X = 1;

    /* renamed from: X0 */
    public static final int f52752X0 = 65330;

    /* renamed from: Y */
    public static final int f52753Y = 61216;

    /* renamed from: Y0 */
    public static final int f52754Y0 = 65331;

    /* renamed from: Z */
    public static final int f52755Z = 61218;

    /* renamed from: Z0 */
    public static final int f52756Z0 = 65332;

    /* renamed from: a0 */
    public static final int f52757a0 = 65315;

    /* renamed from: a1 */
    public static final int f52758a1 = 65333;

    /* renamed from: b0 */
    public static final int f52759b0 = 65316;

    /* renamed from: b1 */
    public static final int f52760b1 = 62247;

    /* renamed from: c0 */
    public static final int f52761c0 = 65317;

    /* renamed from: c1 */
    public static final int f52762c1 = 65079;

    /* renamed from: A */
    public C13436b f52763A;

    /* renamed from: B */
    public int f52764B;

    /* renamed from: C */
    public boolean f52765C;

    /* renamed from: D */
    public int f52766D;

    /* renamed from: E */
    public int f52767E;

    /* renamed from: F */
    public Context f52768F;

    /* renamed from: H */
    public String f52770H;

    /* renamed from: I */
    public CustomerDialog f52771I;

    /* renamed from: U */
    public InterfaceC0162b f52783U;

    /* renamed from: V */
    public String f52784V;

    /* renamed from: e */
    public CToolbar f52785e;

    /* renamed from: f */
    public ActionView f52786f;

    /* renamed from: g */
    public ActionView f52787g;

    /* renamed from: h */
    public ActionView f52788h;

    /* renamed from: i */
    public AppCompatTextView f52789i;

    /* renamed from: j */
    public SwipeRecyclerView f52790j;

    /* renamed from: k */
    public View f52791k;

    /* renamed from: l */
    public TextView f52792l;

    /* renamed from: m */
    public View f52793m;

    /* renamed from: n */
    public View f52794n;

    /* renamed from: o */
    public View f52795o;

    /* renamed from: p */
    public TextView f52796p;

    /* renamed from: q */
    public Group f52797q;

    /* renamed from: r */
    public String f52798r;

    /* renamed from: s */
    public String f52799s;

    /* renamed from: t */
    public Resource f52800t;

    /* renamed from: u */
    public ListFooter f52801u;

    /* renamed from: w */
    public ResourceAdapter f52803w;

    /* renamed from: x */
    public Resource f52804x;

    /* renamed from: v */
    public ArrayList<Resource> f52802v = new ArrayList<>();

    /* renamed from: y */
    public List<Resource> f52805y = new ArrayList();

    /* renamed from: z */
    public C21234p f52806z = new C21234p();

    /* renamed from: G */
    public Handler f52769G = new Handler();

    /* renamed from: J */
    public CToolbar.InterfaceC8173c f52772J = new C15143v();

    /* renamed from: K */
    public GroupResourceAdapter.InterfaceC15117p f52773K = new C15130i();

    /* renamed from: L */
    public ResourceAdapter.InterfaceC13865f f52774L = new C15131j();

    /* renamed from: M */
    public InterfaceC37622d f52775M = new C15133l();

    /* renamed from: N */
    public C21592x.a f52776N = new C15136o();

    /* renamed from: O */
    public C15927s2.a f52777O = new C15137p();

    /* renamed from: P */
    public C15927s2.b f52778P = new C15138q();

    /* renamed from: Q */
    public InterfaceC8101b f52779Q = new C15139r();

    /* renamed from: R */
    public InterfaceC37623e f52780R = new C15140s();

    /* renamed from: S */
    public InterfaceC37626h f52781S = new C15141t();

    /* renamed from: T */
    public Paint f52782T = new Paint();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$a */
    public class C15119a implements C15954z1.h {
        public C15119a() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: a */
        public void mo54178a() {
            GroupResourceFragmentNew.this.m58529ba();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: b */
        public void mo54179b() {
            GroupResourceFragmentNew.this.m58530ca();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: c */
        public void mo54180c() {
            GroupResourceFragmentNew.this.m58531da();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: d */
        public void mo54181d() {
            GroupResourceFragmentNew.this.m58543ma();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: e */
        public void mo54182e() {
            GroupResourceFragmentNew.this.m58569Aa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$a0 */
    public class C15120a0 implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f52808a;

        public C15120a0(final C26167c val$pwMenu) {
            this.f52808a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            this.f52808a.m107252f();
            if (C26117w.m106852d(item, GroupResourceFragmentNew.this.getString(C8207R.string.menu_group_list_new_folder))) {
                GroupResourceFragmentNew.this.m58573ea();
                return;
            }
            if (!C26117w.m106852d(item, GroupResourceFragmentNew.this.getString(C8207R.string.menu_group_add_resource))) {
                if (C26117w.m106852d(item, GroupResourceFragmentNew.this.getString(C8207R.string.menu_group_list_edit))) {
                    GroupResourceFragmentNew.this.m58572Z9();
                }
            } else if (ServiceAppConfig.getCurConfig().getNoInsertRecs() != 1) {
                GroupResourceFragmentNew.this.m58571Ma();
            } else if (C26117w.m106852d(AccountManager.m97946E().m97969F().getFid(), "0")) {
                GroupResourceFragmentNew.this.m58513Na("");
            } else {
                C6518a.m23606k(GroupResourceFragmentNew.this.f52768F, "因单位管理员限制，该功能暂不可用").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$b */
    public class C15121b implements Observer<List<SubscribeStatus>> {
        public C15121b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<SubscribeStatus> subscribeStatuses) {
            if (subscribeStatuses == null || subscribeStatuses.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < subscribeStatuses.size(); i11++) {
                SubscribeStatus subscribeStatus = subscribeStatuses.get(i11);
                String resourceId = subscribeStatus.getResourceId();
                boolean zIsStatus = subscribeStatus.isStatus();
                if (!TextUtils.isEmpty(resourceId)) {
                    Iterator it = GroupResourceFragmentNew.this.f52802v.iterator();
                    while (it.hasNext()) {
                        Resource resource = (Resource) it.next();
                        if (TextUtils.equals(resourceId, resource.getKey())) {
                            resource.setFavoriteStatus(zIsStatus);
                        }
                    }
                }
            }
            if (GroupResourceFragmentNew.this.f52803w != null) {
                GroupResourceFragmentNew.this.f52803w.m53363z(1);
                GroupResourceFragmentNew.this.f52803w.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$b0 */
    public class DialogInterfaceOnClickListenerC15122b0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15122b0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupResourceFragmentNew.this.startActivity(new Intent(GroupResourceFragmentNew.this.getContext(), (Class<?>) MyInfoEditActivity.class));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$c */
    public class ViewOnClickListenerC15123c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52812a;

        public ViewOnClickListenerC15123c(final PopupWindow val$popupWindow) {
            this.f52812a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceFragmentNew.this.m58530ca();
            this.f52812a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$c0 */
    public class C15124c0 implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f52814a;

        /* renamed from: b */
        public Resource f52815b;

        public C15124c0() {
        }

        public C15124c0(Resource resource) {
            this.f52815b = resource;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            GroupResourceFragmentNew.this.getActivity().getSupportLoaderManager().destroyLoader(loader.getId());
            GroupResourceFragmentNew.this.f52794n.setVisibility(8);
            switch (loader.getId()) {
                case 65328:
                case 65333:
                    GroupResourceFragmentNew.this.m58551qa(result);
                    break;
                case 65329:
                case 65332:
                    GroupResourceFragmentNew.this.m58549pa(this.f52815b, result);
                    break;
                case 65330:
                    GroupResourceFragmentNew.this.m58545na(result, this.f52815b);
                    break;
                case 65331:
                    GroupResourceFragmentNew.this.m58547oa(result);
                    break;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            switch (id2) {
                case 65328:
                    args.putSerializable("fieldsMap", this.f52814a);
                    DataLoader dataLoader = new DataLoader(GroupResourceFragmentNew.this.f52768F, args);
                    dataLoader.setOnCompleteListener(GroupResourceFragmentNew.this);
                    return dataLoader;
                case 65329:
                case 65330:
                case 65331:
                case 65332:
                case 65333:
                    DataLoader dataLoader2 = new DataLoader(GroupResourceFragmentNew.this.f52768F, args);
                    dataLoader2.setOnCompleteListener(GroupResourceFragmentNew.this);
                    return dataLoader2;
                default:
                    return null;
            }
        }

        public C15124c0(HashMap<String, String> fieldsMap) {
            this.f52814a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$d */
    public class ViewOnClickListenerC15125d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52817a;

        public ViewOnClickListenerC15125d(final PopupWindow val$popupWindow) {
            this.f52817a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceFragmentNew.this.m58531da();
            this.f52817a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$e */
    public class ViewOnClickListenerC15126e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52819a;

        public ViewOnClickListenerC15126e(final PopupWindow val$popupWindow) {
            this.f52819a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceFragmentNew.this.m58529ba();
            this.f52819a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$f */
    public class C15127f implements Observer<List<Object>> {
        public C15127f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        arrayList.add(GroupResourceFragmentNew.this.f52763A.m51764a((CloudDiskFile1) obj, AccountManager.m97946E().m97969F()));
                    } else if (obj instanceof Resource) {
                        arrayList.add((Resource) obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                GroupResourceFragmentNew.this.m58515Oa(arrayList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$g */
    public class ViewOnClickListenerC15128g implements View.OnClickListener {
        public ViewOnClickListenerC15128g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceFragmentNew.this.m58559ua();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$h */
    public class RunnableC15129h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15129h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            GroupResourceFragmentNew.this.m58495Da();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$i */
    public class C15130i implements GroupResourceAdapter.InterfaceC15117p {
        public C15130i() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: a */
        public boolean mo58445a(Resource resource) {
            return GroupResourceFragmentNew.this.f52797q.getGroupAuth().getAddData() == 1;
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: b */
        public void mo58446b(Resource resource) {
            GroupResourceFragmentNew.this.m58517Pa(resource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: k */
        public void mo58447k(Resource resource) {
            GroupResourceFragmentNew.this.m58564xa(resource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: l */
        public void mo58448l(Resource resource) {
            GroupResourceFragmentNew.this.m58534ha(resource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: m */
        public void mo58449m(Resource resource) {
            GroupResourceFragmentNew.this.m58508Ka(resource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: n */
        public boolean mo58450n(Resource resource) {
            return C26117w.m106852d("100000017", resource.getCataid()) ? GroupResourceFragmentNew.this.f52797q.getGroupAuth().getDelDataFolder() == 1 : GroupResourceFragmentNew.this.f52797q.getGroupAuth().getDelData() == 1;
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: o */
        public boolean mo58451o(Resource resource) {
            return C26117w.m106852d("100000017", resource.getCataid()) && GroupResourceFragmentNew.this.f52797q.getGroupAuth().getModifyDataFolder() == 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$j */
    public class C15131j implements ResourceAdapter.InterfaceC13865f {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$j$a */
        public class a implements C21593y.m {

            /* renamed from: a */
            public final /* synthetic */ Resource f52825a;

            public a(final Resource val$resource) {
                this.f52825a = val$resource;
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                if (GroupResourceFragmentNew.this.isAdded() && result != null && result.getStatus() == 1) {
                    String key = this.f52825a.getKey();
                    if (!TextUtils.isEmpty(key) && GroupResourceFragmentNew.this.f52802v != null && !GroupResourceFragmentNew.this.f52802v.isEmpty()) {
                        Iterator it = GroupResourceFragmentNew.this.f52802v.iterator();
                        while (it.hasNext()) {
                            Resource resource = (Resource) it.next();
                            if (TextUtils.equals(key, resource.getKey())) {
                                resource.setFavoriteStatus(true);
                            }
                        }
                    }
                    if (GroupResourceFragmentNew.this.f52803w != null) {
                        GroupResourceFragmentNew.this.f52803w.m53363z(1);
                        GroupResourceFragmentNew.this.f52803w.notifyDataSetChanged();
                    }
                    GroupResourceFragmentNew.this.f52765C = true;
                    C6518a.m23606k(GroupResourceFragmentNew.this.f52768F, "已保存到云盘").m23623s();
                }
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$j$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ CustomerDialog f52827a;

            public b(final CustomerDialog val$cd) {
                this.f52827a = val$cd;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                this.f52827a.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$j$c */
        public class c implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ Resource f52829a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$j$c$a */
            public class a implements Observer<SubscribeStatus> {
                public a() {
                }

                @Override // androidx.lifecycle.Observer
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onChanged(@Nullable SubscribeStatus subscribeStatus) {
                    if (subscribeStatus != null) {
                        String resourceId = subscribeStatus.getResourceId();
                        boolean zIsStatus = subscribeStatus.isStatus();
                        if (!TextUtils.isEmpty(resourceId) && GroupResourceFragmentNew.this.f52802v != null && !GroupResourceFragmentNew.this.f52802v.isEmpty()) {
                            Iterator it = GroupResourceFragmentNew.this.f52802v.iterator();
                            while (it.hasNext()) {
                                Resource resource = (Resource) it.next();
                                if (TextUtils.equals(resourceId, resource.getKey())) {
                                    resource.setFavoriteStatus(zIsStatus);
                                }
                            }
                        }
                        if (GroupResourceFragmentNew.this.f52803w != null) {
                            GroupResourceFragmentNew.this.f52803w.m53363z(1);
                            GroupResourceFragmentNew.this.f52803w.notifyDataSetChanged();
                        }
                    }
                }
            }

            public c(final Resource val$resource) {
                this.f52829a = val$resource;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                new C10852z().m41380c(this.f52829a).observe(GroupResourceFragmentNew.this, new a());
            }
        }

        @Override // com.chaoxing.mobile.group.branch.ResourceAdapter.InterfaceC13865f
        /* renamed from: f */
        public void mo53365f(final Resource resource) {
            C35164d.m139661k(1);
            C21593y.m85388n(GroupResourceFragmentNew.this.f52768F, resource, 1, new a(resource));
        }

        public C15131j() {
        }

        @Override // com.chaoxing.mobile.group.branch.ResourceAdapter.InterfaceC13865f
        /* renamed from: a */
        public void mo53364a(Resource pResource) {
            if (C26117w.m106852d("100000017", pResource.getCataid())) {
                C14125v.m54300o(GroupResourceFragmentNew.this.getActivity(), GroupResourceFragmentNew.this.f52797q, pResource, 0, TopicListActivity.f47780m);
                return;
            }
            if (C26117w.m106852d(pResource.getCataid(), "100000019")) {
                Object contents = pResource.getContents();
                if (contents instanceof YunPan) {
                    m58580d(pResource, (YunPan) contents);
                    return;
                }
                return;
            }
            if (C33960f.m137137m(GroupResourceFragmentNew.this.f52770H)) {
                HashMap map = new HashMap();
                try {
                    map.put("_from_", URLEncoder.encode(GroupResourceFragmentNew.this.f52770H, "UTF-8"));
                    map.put("uid", AccountManager.m97946E().m97969F().getPuid());
                    map.put("busi", "1");
                    map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, m58578b());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                pResource.setAnalysisMap(map);
            }
            GroupResourceFragmentNew.this.f52806z.m83857i(GroupResourceFragmentNew.this.getContext(), GroupResourceFragmentNew.this, pResource);
        }

        /* renamed from: b */
        public final String m58578b() {
            if (GroupResourceFragmentNew.this.f52797q != null && C26117w.m106865q(GroupResourceFragmentNew.this.f52798r)) {
                GroupResourceFragmentNew groupResourceFragmentNew = GroupResourceFragmentNew.this;
                groupResourceFragmentNew.f52798r = groupResourceFragmentNew.f52797q.getId();
            }
            String puid = AccountManager.m97946E().m97969F().getPuid();
            try {
                JSONObject jSONObject = new JSONObject();
                if (!C33960f.m137137m(GroupResourceFragmentNew.this.f52770H)) {
                    return "";
                }
                jSONObject.put("_from_", GroupResourceFragmentNew.this.f52770H);
                if (!C26117w.m106865q(GroupResourceFragmentNew.this.f52798r)) {
                    jSONObject.put("group", GroupResourceFragmentNew.this.f52798r + "_" + puid);
                }
                return URLEncoder.encode(jSONObject.toString(), "UTF-8");
            } catch (Exception e11) {
                e11.printStackTrace();
                return "";
            }
        }

        /* renamed from: e */
        public final void m58581e(YunPan yunPan) {
            ArrayList arrayList = new ArrayList();
            Iterator it = GroupResourceFragmentNew.this.f52802v.iterator();
            int iIndexOf = 0;
            while (it.hasNext()) {
                Object contents = ((Resource) it.next()).getContents();
                if (contents instanceof YunPan) {
                    YunPan yunPan2 = (YunPan) contents;
                    if (C10355f0.m39467Z(yunPan2)) {
                        TopicImage topicImage = new TopicImage();
                        PreviewConfig previewConfig = new PreviewConfig();
                        ImageObject imageObject = new ImageObject();
                        previewConfig.setEdit(1);
                        imageObject.setNeedLoadUrl(1);
                        imageObject.setPreviewName(yunPan2.getName());
                        imageObject.setObjectId(yunPan2.getObjectId());
                        imageObject.setResId(yunPan2.getResid());
                        topicImage.setImageObject(imageObject);
                        previewConfig.setShowOpt(1);
                        previewConfig.setJustShowOriginImg(1);
                        topicImage.setConfig(previewConfig);
                        arrayList.add(topicImage);
                        if (Objects.equals(yunPan.getResid(), yunPan2.getResid()) && Objects.equals(yunPan.getObjectId(), yunPan2.getObjectId())) {
                            iIndexOf = arrayList.indexOf(topicImage);
                        }
                    }
                }
            }
            TopicImageViewerActivity.m60135G5(GroupResourceFragmentNew.this.getContext(), arrayList, iIndexOf, true);
        }

        @Override // com.chaoxing.mobile.group.branch.ResourceAdapter.InterfaceC13865f
        /* renamed from: p */
        public void mo53366p(final Resource resource) {
            CustomerDialog customerDialog = new CustomerDialog(GroupResourceFragmentNew.this.f52768F);
            if (C26117w.m106852d(resource.getCataid(), "100000001") && ResourceClassBridge.m82686e(resource.getContent()) != null && ResourceClassBridge.m82686e(resource.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
                customerDialog.m24858C(GroupResourceFragmentNew.this.getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)"));
            } else {
                customerDialog.m24858C(GroupResourceFragmentNew.this.getString(C8207R.string.something_xuexitong_issaveloction));
            }
            customerDialog.m24864I(GroupResourceFragmentNew.this.getString(C8207R.string.something_xuexitong_cancle), new b(customerDialog));
            customerDialog.m24869N(GroupResourceFragmentNew.this.getString(C8207R.string.something_xuexitong_ok), new c(resource));
            customerDialog.show();
        }

        /* renamed from: c */
        public final void m58579c(Resource resource, YunPan yunPan) {
            CloudDiskFile1 cloudDiskFile1M39449H0 = C10355f0.m39449H0(yunPan);
            cloudDiskFile1M39449H0.setName(yunPan.getName());
            CloudParams cloudParams = new CloudParams();
            cloudParams.setCloudDiskFile(cloudDiskFile1M39449H0);
            cloudParams.setForbidDownload(resource.getForbidDownload());
            YunPanAnalysis yunPanAnalysis = new YunPanAnalysis();
            yunPanAnalysis.setBookFrom(2);
            cloudParams.setAnalysisObject(yunPanAnalysis);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(GroupResourceFragmentNew.this.getContext(), cloudParams);
        }

        /* renamed from: d */
        public final void m58580d(Resource resource, YunPan yunPan) {
            if (C10355f0.m39466Y(C10355f0.m39449H0(yunPan))) {
                m58581e(yunPan);
                return;
            }
            if (C33960f.m137137m(GroupResourceFragmentNew.this.f52770H)) {
                HashMap map = new HashMap();
                try {
                    map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, C35161a.m139543a(GroupResourceFragmentNew.this.f52770H));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                resource.setAnalysisMap(map);
                resource.setSourceFrom(2);
            }
            GroupResourceFragmentNew.this.f52806z.m83857i(GroupResourceFragmentNew.this.getContext(), GroupResourceFragmentNew.this, resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$k */
    public class C15132k implements ListFooter.InterfaceC26135b {
        public C15132k() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$l */
    public class C15133l implements InterfaceC37622d {
        public C15133l() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int position) {
            if (GroupResourceFragmentNew.this.f52797q == null || GroupResourceFragmentNew.this.f52797q.getGroupAuth().getAddData() != 1) {
                return;
            }
            GroupResourceFragmentNew.this.m58572Z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$m */
    public class DialogInterfaceOnClickListenerC15134m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52834a;

        public DialogInterfaceOnClickListenerC15134m(final Resource val$resource) {
            this.f52834a = val$resource;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            GroupResourceFragmentNew.this.m58533ga(this.f52834a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$n */
    public class DialogInterfaceOnClickListenerC15135n implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15135n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$o */
    public class C15136o implements C21592x.a {
        public C15136o() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            if (selectedResource == null || selectedResource.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedResource);
            selectedResource.clear();
            GroupResourceFragmentNew.this.m58515Oa(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$p */
    public class C15137p implements C15927s2.a {
        public C15137p() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.a
        /* renamed from: a */
        public void mo58453a(Resource parentFolder, Resource newResource) {
            GroupResourceFragmentNew.this.m58526X9(parentFolder, newResource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.a
        /* renamed from: b */
        public Resource mo58454b() {
            return GroupResourceFragmentNew.this.f52800t;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$q */
    public class C15138q implements C15927s2.b {
        public C15138q() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.b
        /* renamed from: a */
        public void mo52410a(Resource parentFolder, Resource newResource) {
            GroupResourceFragmentNew.this.m58526X9(parentFolder, newResource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.b
        /* renamed from: b */
        public List<Resource> mo52411b() {
            return GroupResourceFragmentNew.this.f52805y;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.b
        /* renamed from: c */
        public Resource mo52412c() {
            return GroupResourceFragmentNew.this.f52804x;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$r */
    public class C15139r implements InterfaceC8101b {
        public C15139r() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int what, Bundle message) {
            ArrayList<CloudDiskFile1> arrayListM39480g;
            if (what != 14720 || message == null || (arrayListM39480g = C10355f0.m39480g(message.getString("value"), AccountManager.m97946E().m97969F())) == null || arrayListM39480g.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<CloudDiskFile1> it = arrayListM39480g.iterator();
            while (it.hasNext()) {
                CloudDiskFile1 next = it.next();
                if (next != null) {
                    arrayList.add(GroupResourceFragmentNew.this.f52763A.m51764a(next, AccountManager.m97946E().m97969F()));
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            GroupResourceFragmentNew.this.m58515Oa(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$s */
    public class C15140s implements InterfaceC37623e {
        public C15140s() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            Object item = GroupResourceFragmentNew.this.f52803w.getItem(position);
            menuBridge.m154649a();
            if (item instanceof Resource) {
                Resource resource = (Resource) item;
                if (!C26117w.m106852d("100000017", resource.getCataid())) {
                    if (menuBridge.m154651c() == 0) {
                        GroupResourceFragmentNew.this.m58517Pa(resource);
                        return;
                    } else if (menuBridge.m154651c() == 1) {
                        GroupResourceFragmentNew.this.m58564xa(resource);
                        return;
                    } else {
                        if (menuBridge.m154651c() == 2) {
                            GroupResourceFragmentNew.this.m58508Ka(resource);
                            return;
                        }
                        return;
                    }
                }
                if (menuBridge.m154651c() == 0) {
                    GroupResourceFragmentNew.this.m58517Pa(resource);
                    return;
                }
                if (menuBridge.m154651c() == 1) {
                    GroupResourceFragmentNew.this.m58564xa(resource);
                } else if (menuBridge.m154651c() == 2) {
                    GroupResourceFragmentNew.this.m58534ha(resource);
                } else if (menuBridge.m154651c() == 3) {
                    GroupResourceFragmentNew.this.m58508Ka(resource);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$t */
    public class C15141t implements InterfaceC37626h {
        public C15141t() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            Object item = GroupResourceFragmentNew.this.f52803w.getItem(position);
            if (item instanceof Resource) {
                Resource resource = (Resource) item;
                if (resource.getTopsign() == 0) {
                    GroupResourceFragmentNew groupResourceFragmentNew = GroupResourceFragmentNew.this;
                    rightMenu.m154641a(groupResourceFragmentNew.m58539ka(groupResourceFragmentNew.getString(C8207R.string.common_stick), GroupResourceFragmentNew.this.getResources().getColor(C8207R.color.common_edit)));
                } else {
                    GroupResourceFragmentNew groupResourceFragmentNew2 = GroupResourceFragmentNew.this;
                    rightMenu.m154641a(groupResourceFragmentNew2.m58539ka(groupResourceFragmentNew2.getString(C8207R.string.common_cancel_stick), GroupResourceFragmentNew.this.getResources().getColor(C8207R.color.common_edit)));
                }
                GroupResourceFragmentNew groupResourceFragmentNew3 = GroupResourceFragmentNew.this;
                rightMenu.m154641a(groupResourceFragmentNew3.m58539ka(groupResourceFragmentNew3.getString(C8207R.string.move_resource), ContextCompat.getColor(GroupResourceFragmentNew.this.f52768F, C8207R.color.public_swipe_menu_blue)));
                if (C26117w.m106852d("100000017", resource.getCataid())) {
                    GroupResourceFragmentNew groupResourceFragmentNew4 = GroupResourceFragmentNew.this;
                    rightMenu.m154641a(groupResourceFragmentNew4.m58539ka(groupResourceFragmentNew4.getString(C8207R.string.common_rename), ContextCompat.getColor(GroupResourceFragmentNew.this.f52768F, C8207R.color.color_commen_stick)));
                }
                GroupResourceFragmentNew groupResourceFragmentNew5 = GroupResourceFragmentNew.this;
                rightMenu.m154641a(groupResourceFragmentNew5.m58539ka(groupResourceFragmentNew5.getString(C8207R.string.grouplist_Delete), ContextCompat.getColor(GroupResourceFragmentNew.this.f52768F, C8207R.color.public_swipe_menu_red)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$u */
    public class C15142u implements TextWatcher {
        public C15142u() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (GroupResourceFragmentNew.this.f52789i.getText().length() >= 8) {
                GroupResourceFragmentNew.this.f52789i.setTextSize(14.0f);
            } else {
                GroupResourceFragmentNew.this.f52789i.setTextSize(18.0f);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$v */
    public class C15143v implements CToolbar.InterfaceC8173c {
        public C15143v() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == GroupResourceFragmentNew.this.f52786f) {
                GroupResourceFragmentNew.this.onBackPressed();
            } else if (view == GroupResourceFragmentNew.this.f52787g) {
                GroupResourceFragmentNew.this.m58535ia();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$w */
    public class C15144w extends ClickableSpan {
        public C15144w() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (ServiceAppConfig.getCurConfig().getNoInsertRecs() == 1) {
                if (C26117w.m106852d(AccountManager.m97946E().m97969F().getFid(), "0")) {
                    GroupResourceFragmentNew.this.m58513Na("");
                } else {
                    C6518a.m23606k(GroupResourceFragmentNew.this.f52768F, "因单位管理员限制，该功能暂不可用").m23623s();
                }
            } else {
                GroupResourceFragmentNew.this.m58571Ma();
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$x */
    public class ViewOnClickListenerC15145x implements View.OnClickListener {
        public ViewOnClickListenerC15145x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceFragmentNew.this.m58491Ba(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$y */
    public class ViewOnClickListenerC15146y implements View.OnClickListener {
        public ViewOnClickListenerC15146y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceFragmentNew.this.m58528aa();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceFragmentNew$z */
    public class DialogInterfaceOnClickListenerC15147z implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15147z() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupResourceFragmentNew.this.m58537ja();
        }
    }

    /* renamed from: sa */
    private boolean m58555sa(Group group) {
        return group != null && group.getIsCheck() == 1;
    }

    /* renamed from: ta */
    private boolean m58557ta(Group group) {
        return (group == null || group.getGroupAuth() == null || group.getGroupAuth().getAddDataFolder() != 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m58491Ba(View v11) {
        ArrayList arrayList = new ArrayList();
        if (this.f52797q.getGroupAuth().getAddDataFolder() == 1) {
            arrayList.add(getString(C8207R.string.menu_group_list_new_folder));
        }
        if (this.f52797q.getGroupAuth().getAddData() == 1) {
            arrayList.add(getString(C8207R.string.menu_group_list_edit));
            arrayList.add(getString(C8207R.string.menu_group_add_resource));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C26167c c26167c = new C26167c();
        c26167c.m107249c(this.f52768F, arrayList);
        c26167c.m107259m(this.f52788h, 8388693, (int) C6514d.m23592a(this.f52768F, 8.0f), (int) C6514d.m23592a(this.f52768F, 1.0f));
        c26167c.m107256j(new C15120a0(c26167c));
    }

    /* renamed from: Ca */
    private void m58493Ca() {
        this.f52791k.setVisibility(8);
        this.f52793m.setVisibility(8);
        ArrayList<Resource> arrayList = this.f52802v;
        if (arrayList != null && arrayList.isEmpty()) {
            if (this.f52797q.getGroupAuth().getAddDataFolder() != 1 || this.f52766D == 1) {
                this.f52793m.setVisibility(0);
            } else {
                this.f52791k.setVisibility(0);
            }
        }
        this.f52801u.setLoadEnable(false);
        this.f52769G.postDelayed(new RunnableC15129h(), 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public void m58495Da() {
        if (this.f52801u.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f52790j.getLayoutManager();
            if (this.f52790j.getAdapter().getItemCount() - this.f52803w.m53354q().size() > linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f52801u.setLoadEnable(true);
                this.f52801u.m107019e();
            } else {
                this.f52801u.setLoadEnable(false);
            }
            this.f52803w.notifyDataSetChanged();
        }
    }

    /* renamed from: Ea */
    private void m58497Ea() {
        String folderName = ((FolderInfo) this.f52800t.getContents()).getFolderName();
        if (C26117w.m106865q(folderName)) {
            folderName = "";
        }
        if (C21081a0.m83141a(this.f52800t).getCfid() == -1) {
            this.f52789i.setText(getResources().getString(C8207R.string.pcenter_groupsetting_cloudstorage_text));
        } else {
            this.f52789i.setText(folderName);
        }
        if (this.f52800t.getParent() == null) {
            this.f52787g.setVisibility(8);
        } else {
            this.f52787g.setVisibility(8);
        }
    }

    /* renamed from: Fa */
    private void m58499Fa() {
        Intent intent = new Intent(this.f52768F, (Class<?>) ResourceCountLoading.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f52797q);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65319);
    }

    /* renamed from: Ha */
    private void m58502Ha() {
        String string = getString(C8207R.string.topiclist_add_resource);
        String string2 = getString(C8207R.string.topiclist_add_resource_tag);
        int iIndexOf = string.indexOf(string2);
        if (iIndexOf < 0) {
            this.f52792l.setText(string);
            return;
        }
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(-16737793), iIndexOf, string2.length() + iIndexOf, 33);
        spannableString.setSpan(new C15144w(), iIndexOf, string2.length() + iIndexOf, 18);
        this.f52792l.setMovementMethod(LinkMovementMethod.getInstance());
        this.f52792l.setText(spannableString);
        m58527Y9(this.f52792l);
    }

    /* renamed from: Ia */
    private void m58504Ia() {
        Group group = this.f52797q;
        if (group != null && group.getGroupAuth() != null && this.f52797q.getGroupAuth().getAddData() == 1 && this.f52766D != 1) {
            this.f52788h.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
            this.f52788h.setVisibility(0);
            this.f52788h.setOnClickListener(new ViewOnClickListenerC15145x());
        } else {
            if (this.f52766D != 1) {
                this.f52788h.setVisibility(8);
                return;
            }
            ArrayList<Resource> arrayList = this.f52802v;
            if (arrayList == null || arrayList.isEmpty()) {
                this.f52788h.setVisibility(8);
                return;
            }
            this.f52788h.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_shared, 0, 0, 0);
            this.f52788h.setVisibility(0);
            this.f52788h.setOnClickListener(new ViewOnClickListenerC15146y());
        }
    }

    /* renamed from: Ja */
    private void m58506Ja(View v11) {
        View viewInflate = LayoutInflater.from(this.f52768F).inflate(C8207R.layout.resource_collection_popwindow_view, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvNote);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvBookRoom);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tvPcCloud);
        textView3.setVisibility(8);
        textView.setVisibility(8);
        textView.setOnClickListener(new ViewOnClickListenerC15123c(popupWindow));
        textView2.setOnClickListener(new ViewOnClickListenerC15125d(popupWindow));
        textView3.setOnClickListener(new ViewOnClickListenerC15126e(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(v11, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public void m58508Ka(final Resource resource) {
        String string = getString(C8207R.string.common_delete_remind);
        CustomerDialog customerDialog = new CustomerDialog(this.f52768F);
        customerDialog.m24858C(string);
        customerDialog.setCancelable(false);
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC15134m(resource));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC15135n());
        customerDialog.show();
    }

    /* renamed from: La */
    private void m58510La() {
        CustomerDialog customerDialog = new CustomerDialog(this.f52768F);
        customerDialog.m24858C("分享后可能会被非本小组人员查看和分享，确定分享吗？");
        customerDialog.m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC15147z()).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m58513Na(String errorMsg) {
        if (C26119y.m106919e0(this.f52768F)) {
            return;
        }
        CustomerDialog customerDialog = this.f52771I;
        if (customerDialog == null || !customerDialog.isShowing()) {
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "暂无权限，请先绑定单位后重试";
            }
            CustomerDialog customerDialog2 = new CustomerDialog(this.f52768F);
            this.f52771I = customerDialog2;
            customerDialog2.m24858C(errorMsg).m24864I(getString(C8207R.string.notice_cancel), null).m24869N(getString(C8207R.string.notice_to_bind), new DialogInterfaceOnClickListenerC15122b0());
            this.f52771I.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m58515Oa(List<Resource> selectedResource) {
        if (selectedResource == null || !selectedResource.isEmpty()) {
            try {
                HashMap map = new HashMap();
                map.put("ownertype", String.valueOf(1));
                map.put("ownerId", this.f52797q.getId());
                if (!C26117w.m106865q(AccountManager.m97946E().m97969F().getPuid())) {
                    map.put(NoticeSettingsActivity.f70939V0, AccountManager.m97946E().m97969F().getPuid());
                }
                map.put("cfid", String.valueOf(((FolderInfo) this.f52800t.getContents()).getCfid()));
                map.put("atTop", String.valueOf(0));
                Gson gsonM166798a = C41243d.m166798a();
                C6335d.m22919d().mo22905d("123456789", selectedResource.size() + "");
                map.put("data", gsonM166798a.m107913D(selectedResource));
                C6335d.m22919d().mo22905d("123456789", gsonM166798a.m107913D(selectedResource));
                Bundle bundle = new Bundle();
                bundle.putString("apiUrl", C21883s.m87148lc());
                getActivity().getSupportLoaderManager().destroyLoader(65328);
                this.f52794n.setVisibility(0);
                this.f52795o.setVisibility(8);
                getActivity().getSupportLoaderManager().initLoader(65328, bundle, new C15124c0((HashMap<String, String>) map));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pa */
    public void m58517Pa(Resource resource) {
        Bundle bundle = new Bundle();
        int i11 = resource.getTopsign() == 0 ? 1 : 0;
        bundle.putString("apiUrl", C26117w.m106852d("100000017", resource.getCataid()) ? C21883s.m87328xc(1, this.f52797q.getId(), "", resource.getId(), i11) : C21883s.m87328xc(1, this.f52797q.getId(), resource.getId(), "", i11));
        getActivity().getSupportLoaderManager().destroyLoader(65333);
        getActivity().getSupportLoaderManager().initLoader(65333, bundle, new C15124c0(resource));
    }

    /* renamed from: Qa */
    private void m58519Qa() {
        if (this.f52802v == null) {
            return;
        }
        new C10852z().m41382e(this.f52802v).observe(this, new C15121b());
    }

    /* renamed from: Y9 */
    private void m58527Y9(View view) {
        if (view instanceof TextView) {
            ((TextView) view).setHighlightColor(getResources().getColor(R.color.transparent));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m58528aa() {
        if (m58555sa(this.f52797q)) {
            m58510La();
        } else {
            m58537ja();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m58529ba() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000006");
        arrayList.add("100000017");
        arrayList.add("100000019");
        arrayList.add("100000018");
        arrayList.add("100000020");
        arrayList.add("100000021");
        arrayList.add("100000015");
        arrayList.add("100000005");
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(20);
        cloudSelectRules.setTitleClickAble(0);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setSubscribeSupportExp(arrayList);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(this, cloudSelectRules).observe(this, new C15127f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public void m58530ca() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putBoolean("canSelectHeJiNote", false);
        bundle.putInt(C10883e.f36843a, C10883e.f36826J);
        C8107h.m31050e(this, NoteListResultFragment.class, bundle, 61216);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m58531da() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000006");
        arrayList.add("100000017");
        arrayList.add("100000019");
        arrayList.add("100000018");
        arrayList.add("100000020");
        arrayList.add("100000021");
        arrayList.add("100000015");
        arrayList.add("100000005");
        Intent intentM84923wa = ResourceSelectorFragment.m84923wa(this.f52768F, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), arrayList, Integer.MAX_VALUE, 20);
        C21592x.m85366d().m85374i(this.f52776N);
        startActivity(intentM84923wa);
    }

    /* renamed from: fa */
    private Resource m58532fa() {
        Resource resource = new Resource();
        resource.setCfid(-1L);
        resource.setCataid("100000017");
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setFolderName(getString(C8207R.string.comment_root_folder));
        folderInfo.setCfid(-1L);
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        return resource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m58533ga(Resource resource) {
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C26117w.m106852d("100000017", resource.getCataid()) ? C21883s.m87077h1(1, this.f52797q.getId(), resource.getId(), 1) : C21883s.m87062g1(1, this.f52797q.getId(), resource.getId(), 0));
        getActivity().getSupportLoaderManager().destroyLoader(65330);
        this.f52794n.setVisibility(0);
        this.f52796p.setText(C8207R.string.resource_datamanager_delete_hint);
        getActivity().getSupportLoaderManager().initLoader(65330, bundle, new C15124c0(resource));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m58534ha(Resource resource) {
        Intent intent = new Intent(this.f52768F, (Class<?>) ResourceFolderCreatorActivity.class);
        intent.putExtra("operation", ResourceFolderCreatorActivity.OperationType.EDIT);
        intent.putExtra("group", this.f52797q);
        intent.putExtra("folder", resource);
        startActivityForResult(intent, 65316);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m58535ia() {
        if (this.f52764B == 1 && this.f52765C && this.f52797q != null) {
            m58499Fa();
        } else {
            getActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ja */
    public void m58537ja() {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(48);
        sourceData.setResource(this.f52800t);
        sourceData.setGroup(this.f52797q);
        C13449m.m51828R(this, sourceData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public C37627i m58539ka(String menu, int backgroundColor) {
        this.f52782T.setTextSize(C6514d.m23595d(this.f52768F, 16.0f));
        return new C37627i(this.f52768F).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f52782T.measureText(menu)) + C6514d.m23592a(this.f52768F, 24.0f))).m154666o(-1);
    }

    /* renamed from: la */
    private Resource m58541la() {
        Resource parent = this.f52800t;
        while (parent.getParent() != null) {
            parent = parent.getParent();
        }
        return parent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ma */
    public void m58543ma() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this.f52768F, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m58545na(Result result, Resource resource) {
        this.f52796p.setText(C8207R.string.loading_data_please_wait);
        if (result.getStatus() != 1) {
            C6518a.m23606k(this.f52768F, result.getMessage()).m23623s();
            return;
        }
        this.f52765C = true;
        C6518a.m23605j(this.f52768F, C8207R.string.resource_delete_success).m23623s();
        Iterator<Resource> it = this.f52802v.iterator();
        while (true) {
            if (it.hasNext()) {
                if (C26117w.m106852d(it.next().getId(), resource.getId())) {
                    it.remove();
                    break;
                }
            } else {
                break;
            }
        }
        this.f52803w.notifyDataSetChanged();
        m58493Ca();
        for (int i11 = 0; i11 < this.f52800t.getSubResource().size(); i11++) {
            if (C26117w.m106852d(this.f52800t.getSubResource().get(i11).getId(), resource.getId())) {
                this.f52800t.getSubResource().remove(i11);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m58549pa(Resource parent, Result result) {
        new ArrayList();
        if (result.getStatus() != 1) {
            C6518a.m23606k(this.f52768F, result.getMessage()).m23623s();
            return;
        }
        this.f52770H = result.get_from();
        List<Resource> list = (List) result.getData();
        if (list != null) {
            Iterator<Resource> it = list.iterator();
            while (it.hasNext()) {
                it.next().setParent(parent);
            }
            if (parent != null) {
                parent.setSubResource(list);
                m58568za(parent);
            }
        }
    }

    /* renamed from: ra */
    private void m58553ra(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f52785e = cToolbar;
        if (this.f52767E == 1) {
            cToolbar.setVisibility(0);
        } else {
            cToolbar.setVisibility(8);
        }
        this.f52785e.setOnActionClickListener(this.f52772J);
        this.f52789i = this.f52785e.getTitleView();
        String folderName = ((FolderInfo) this.f52800t.getContents()).getFolderName();
        if (C26117w.m106865q(folderName)) {
            folderName = "";
        }
        if (C21081a0.m83141a(this.f52800t).getCfid() == -1) {
            this.f52789i.setText(getResources().getString(C8207R.string.pcenter_groupsetting_cloudstorage_text));
        } else {
            this.f52789i.setText(folderName);
        }
        this.f52789i.addTextChangedListener(new C15142u());
        this.f52786f = this.f52785e.getLeftAction();
        ActionView leftAction2 = this.f52785e.getLeftAction2();
        this.f52787g = leftAction2;
        leftAction2.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_toolbar_colose_gray_24dp, 0, 0, 0);
        this.f52788h = this.f52785e.getRightAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m58559ua() {
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86630C4(this.f52798r, this.f52799s, AccountManager.m97946E().m97969F().getPuid(), 256));
        getActivity().getSupportLoaderManager().destroyLoader(65331);
        this.f52794n.setVisibility(0);
        this.f52795o.setVisibility(8);
        getActivity().getSupportLoaderManager().initLoader(65331, bundle, new C15124c0());
    }

    /* renamed from: va */
    private void m58561va(Resource folder) {
        if (this.f52783U != null) {
            return;
        }
        this.f52794n.setVisibility(0);
        this.f52795o.setVisibility(8);
        getActivity().getSupportLoaderManager().destroyLoader(65329);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86725I9(1, this.f52797q.getId(), C21081a0.m83141a(folder).getCfid()));
        getActivity().getSupportLoaderManager().initLoader(65329, bundle, new C15124c0(folder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m58564xa(Resource resource) {
        this.f52805y.clear();
        this.f52805y.add(resource);
        C15927s2.m61494f().m61502i(this.f52778P);
        startActivityForResult(C15927s2.m61494f().m61500g(this.f52768F, this.f52797q), 65318);
    }

    /* renamed from: ya */
    public static GroupResourceFragmentNew m58566ya(Bundle args) {
        GroupResourceFragmentNew groupResourceFragmentNew = new GroupResourceFragmentNew();
        groupResourceFragmentNew.setArguments(args);
        return groupResourceFragmentNew;
    }

    /* renamed from: Aa */
    public void m58569Aa() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(this.f52768F, (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, 62247);
    }

    /* renamed from: Ga */
    public void m58570Ga() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f52790j.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (linearLayoutManager.findFirstVisibleItemPosition() == 0) {
            return;
        }
        if (iFindLastVisibleItemPosition > 10) {
            this.f52790j.scrollToPosition(10);
        }
        this.f52790j.smoothScrollToPosition(0);
    }

    /* renamed from: Ma */
    public void m58571Ma() {
        C15954z1 c15954z1 = new C15954z1(this.f52768F, this.f52789i);
        c15954z1.m61592b(new C15119a());
        c15954z1.m61593c();
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f52783U = listener;
    }

    /* renamed from: ea */
    public void m58573ea() {
        Intent intent = new Intent(this.f52768F, (Class<?>) ResourceFolderCreatorActivity.class);
        intent.putExtra("operation", ResourceFolderCreatorActivity.OperationType.CREATE);
        intent.putExtra("group", this.f52797q);
        intent.putExtra("folder", this.f52800t);
        startActivityForResult(intent, 65315);
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        Resource parent = this.f52800t.getParent();
        if (parent == null) {
            m58535ia();
            return true;
        }
        getActivity().getSupportLoaderManager().destroyLoader(65328);
        getActivity().getSupportLoaderManager().destroyLoader(65329);
        this.f52794n.setVisibility(8);
        m58568za(parent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m58526X9(Resource parentFolder, Resource newResource) {
        Resource resourceM58541la = m58541la();
        if (C26117w.m106852d(resourceM58541la.getId(), parentFolder.getId())) {
            newResource.setParent(resourceM58541la);
            resourceM58541la.getSubResource().add(newResource);
            m58568za(this.f52800t);
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(resourceM58541la);
        while (arrayDeque.size() != 0) {
            List<Resource> subResource = ((Resource) arrayDeque.poll()).getSubResource();
            if (subResource != null) {
                Iterator<Resource> it = subResource.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Resource next = it.next();
                        if (C26117w.m106852d(next.getCataid(), "100000017")) {
                            if (C26117w.m106852d(next.getId(), parentFolder.getId())) {
                                newResource.setParent(next);
                                if (next.getSubResource() == null) {
                                    next.setSubResource(new ArrayList());
                                }
                                next.getSubResource().add(newResource);
                                m58568za(this.f52800t);
                            } else {
                                arrayDeque.add(next);
                            }
                        }
                    }
                }
            }
        }
    }

    private void initView(View view) {
        m58553ra(view);
        m58497Ea();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.listView);
        this.f52790j = swipeRecyclerView;
        swipeRecyclerView.setHasFixedSize(true);
        this.f52790j.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f52803w = new ResourceAdapter(this.f52768F, this.f52802v);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f52801u = listFooter;
        listFooter.f100348c.setBackgroundColor(getResources().getColor(C8207R.color.white));
        this.f52801u.setOnLoadMoreListener(new C15132k());
        this.f52801u.setLoadEnable(false);
        this.f52803w.m53362y(3);
        this.f52803w.m53353o(this.f52801u);
        this.f52803w.m53343A(this.f52774L);
        if (m58557ta(this.f52797q)) {
            this.f52790j.setSwipeMenuCreator(this.f52781S);
        }
        this.f52790j.setOnItemMenuClickListener(this.f52780R);
        this.f52790j.setOnItemLongClickListener(this.f52775M);
        this.f52790j.setAdapter(this.f52803w);
        View viewFindViewById = view.findViewById(C8207R.id.empty_tip);
        this.f52791k = viewFindViewById;
        this.f52792l = (TextView) viewFindViewById.findViewById(C8207R.id.tv_empty_message);
        m58502Ha();
        this.f52791k.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.tvTip);
        this.f52793m = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        View viewFindViewById3 = view.findViewById(C8207R.id.loading_transparent);
        this.f52794n = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        this.f52796p = (TextView) view.findViewById(C8207R.id.tvLoading);
        View viewFindViewById4 = view.findViewById(C8207R.id.reload);
        this.f52795o = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m58547oa(Result result) {
        if (result.getStatus() == 1) {
            Group group = (Group) result.getData();
            this.f52797q = group;
            if (group.getGroupAuth() == null) {
                this.f52797q.setGroupAuth(new GroupAuth());
            }
            m58504Ia();
            m58568za(this.f52800t);
            return;
        }
        this.f52795o.setVisibility(0);
        this.f52795o.setOnClickListener(new ViewOnClickListenerC15128g());
        C6518a.m23606k(this.f52768F, result.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qa */
    public void m58551qa(Result result) {
        if (result.getStatus() == 1) {
            this.f52765C = true;
            C6518a.m23606k(this.f52768F, result.getMessage()).m23623s();
            this.f52800t.setSubResource(null);
            m58568za(this.f52800t);
            return;
        }
        C6518a.m23606k(this.f52768F, result.getMessage()).m23623s();
    }

    /* renamed from: za */
    private void m58568za(Resource folder) {
        if (folder.getSubResource() == null) {
            m58561va(folder);
        } else {
            this.f52800t = folder;
            m58497Ea();
            this.f52802v.clear();
            this.f52802v.addAll(folder.getSubResource());
            this.f52803w.notifyDataSetChanged();
            m58493Ca();
            m58519Qa();
        }
        m58504Ia();
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        m58574wa(keyword);
    }

    /* renamed from: Z9 */
    public void m58572Z9() {
        C15927s2.m61494f().m61501h(this.f52777O);
        startActivityForResult(C15927s2.m61494f().m61496b(this.f52768F, this.f52797q), 65317);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f52779Q);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Resource resource;
        Resource resource2;
        ArrayList parcelableArrayListExtra;
        Parcelable[] parcelableArrayExtra;
        Bundle bundleExtra;
        ArrayList parcelableArrayList;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (requestCode == 65319) {
            if (resultCode == -1 && data != null) {
                getActivity().setResult(-1, data);
                getActivity().finish();
                return;
            } else {
                getActivity().finish();
                return;
            }
        }
        if (requestCode == 61216) {
            if (resultCode == -1 && data != null) {
                ArrayList arrayList = new ArrayList();
                String stringExtra = data.getStringExtra("_note_data_holder_id");
                ArrayList arrayList2 = new ArrayList();
                if (!C26117w.m106867s(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                    arrayList2.addAll(selectNoteData);
                }
                if (!arrayList2.isEmpty()) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Parcelable parcelable = (Parcelable) it.next();
                        if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                            NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote((Note) parcelable);
                            noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                            noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                            noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                            noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                            arrayList.add(this.f52763A.m51769h(noteInfoConvertFromNote));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    m58515Oa(arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 61218) {
            if (resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("data")) != null && (parcelableArrayList = bundleExtra.getParcelableArrayList("selectedCloudList")) != null && !parcelableArrayList.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = parcelableArrayList.iterator();
                while (it2.hasNext()) {
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) it2.next();
                    if (cloudDiskFile1 != null) {
                        arrayList3.add(this.f52763A.m51764a(cloudDiskFile1, AccountManager.m97946E().m97969F()));
                    }
                }
                if (!arrayList3.isEmpty()) {
                    m58515Oa(arrayList3);
                    return;
                }
                return;
            }
            return;
        }
        int i11 = 0;
        if (requestCode == 62247) {
            if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                ArrayList<Uri> arrayList4 = new ArrayList<>();
                int length = cxFileArr.length;
                while (i11 < length) {
                    arrayList4.add(cxFileArr[i11].uri());
                    i11++;
                }
                startActivityForResult(C40307a.m163709c().mo63215b(getContext(), arrayList4), 65079);
                return;
            }
            return;
        }
        if (requestCode == 65079) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = parcelableArrayListExtra.iterator();
                while (it3.hasNext()) {
                    CloudDiskFile1 cloudDiskFile12 = (CloudDiskFile1) it3.next();
                    if (cloudDiskFile12 != null) {
                        arrayList5.add(this.f52763A.m51764a(cloudDiskFile12, AccountManager.m97946E().m97969F()));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    m58515Oa(arrayList5);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65315) {
            if (resultCode == -1 && data != null && (resource2 = (Resource) data.getParcelableExtra("resourceFolder")) != null && this.f52800t.getSubResource() != null) {
                this.f52765C = true;
                resource2.setParent(this.f52800t);
                this.f52800t.getSubResource().add(resource2);
                this.f52802v.add(resource2);
                this.f52803w.notifyDataSetChanged();
                m58493Ca();
                return;
            }
            return;
        }
        if (requestCode == 65316) {
            if (resultCode == -1 && data != null && (resource = (Resource) data.getParcelableExtra("resourceFolder")) != null) {
                this.f52765C = true;
                int i12 = 0;
                while (true) {
                    if (i12 >= this.f52802v.size()) {
                        break;
                    }
                    Resource resource3 = this.f52802v.get(i12);
                    if (C26117w.m106852d(resource3.getCataid(), resource.getCataid()) && C26117w.m106852d(resource3.getId(), resource.getId())) {
                        Resource resourceRemove = this.f52802v.remove(i12);
                        resource.setParent(resourceRemove.getParent());
                        resource.setSubResource(resourceRemove.getSubResource());
                        this.f52802v.add(i12, resource);
                        this.f52803w.notifyDataSetChanged();
                        break;
                    }
                    i12++;
                }
                while (i11 < this.f52800t.getSubResource().size()) {
                    Resource resource4 = this.f52800t.getSubResource().get(i11);
                    if (C26117w.m106852d(resource4.getCataid(), resource.getCataid()) && C26117w.m106852d(resource4.getId(), resource.getId())) {
                        this.f52800t.getSubResource().remove(i11);
                        this.f52800t.getSubResource().add(i11, resource);
                        return;
                    }
                    i11++;
                }
                return;
            }
            return;
        }
        if (requestCode == 65317) {
            if (resultCode == -1) {
                this.f52765C = true;
                if (data != null) {
                    int intExtra = data.getIntExtra("topicIndex", -1);
                    if (data.getIntExtra("isShow", -1) == 1) {
                        this.f52802v.clear();
                    }
                    if (intExtra >= 0) {
                        this.f52797q.setTopicIndex(intExtra);
                    }
                }
                m58568za(this.f52800t);
                return;
            }
            return;
        }
        if (requestCode == 65318 && resultCode == -1 && data != null) {
            this.f52765C = true;
            String stringExtra2 = data.getStringExtra("folderId");
            data.getLongExtra("folderCfid", -1L);
            Resource resource5 = this.f52805y.get(0);
            Iterator<Resource> it4 = this.f52800t.getSubResource().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Resource next = it4.next();
                if (C26117w.m106852d(next.getCataid(), resource5.getCataid()) && C26117w.m106852d(next.getId(), resource5.getId())) {
                    it4.remove();
                    break;
                }
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(m58541la());
            while (true) {
                if (arrayDeque.size() == 0) {
                    break;
                }
                Resource resource6 = (Resource) arrayDeque.poll();
                if (C26117w.m106852d(resource6.getId(), stringExtra2)) {
                    if (resource6.getSubResource() != null) {
                        resource6.setSubResource(null);
                        this.f52805y.clear();
                    }
                } else {
                    List<Resource> subResource = resource6.getSubResource();
                    if (subResource != null && !subResource.isEmpty()) {
                        for (Resource resource7 : subResource) {
                            if (C26117w.m106852d(resource7.getCataid(), "100000017")) {
                                arrayDeque.add(resource7);
                            }
                        }
                    }
                }
            }
            arrayDeque.clear();
            this.f52804x.setSubResource(null);
            m58568za(this.f52800t);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f52768F = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        switch (loaderId) {
            case 65328:
            case 65333:
                DataParser.parseResultStatus(context, result);
                break;
            case 65329:
            case 65332:
                DataParser.parseList3(context, result, Resource.class);
                if (!m58557ta(this.f52797q) && result.getStatus() == 1) {
                    Iterator it = ((List) result.getData()).iterator();
                    while (it.hasNext()) {
                        Resource resource = (Resource) it.next();
                        if (C26117w.m106852d(resource.getCataid(), "100000001")) {
                            if (900 < ((AppInfo) resource.getContents()).getLevel()) {
                                it.remove();
                            }
                            resource.setContents(null);
                        }
                    }
                    break;
                }
                break;
            case 65330:
                DataParser.parseResultStatus(context, result);
                break;
            case 65331:
                DataParser.parseObject(context, result, Group.class);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.activity_collected_resource_new, container, false);
        C35164d.m139661k(0);
        Bundle arguments = getArguments();
        this.f52804x = m58532fa();
        if (arguments != null) {
            this.f52797q = (Group) arguments.getParcelable("group");
            this.f52798r = arguments.getString("groupId");
            this.f52799s = arguments.getString("bbsId");
            this.f52800t = (Resource) arguments.getParcelable("folder");
            this.f52764B = arguments.getInt("aboutResourceCount");
            this.f52766D = arguments.getInt("from");
            this.f52767E = arguments.getInt("isShowTitle", 0);
        }
        if (this.f52797q != null) {
            if (C26117w.m106865q(this.f52798r)) {
                this.f52798r = this.f52797q.getId();
            }
            if (C26117w.m106865q(this.f52799s)) {
                this.f52799s = this.f52797q.getBbsid();
            }
        }
        this.f52763A = C13436b.m51763g();
        initView(viewInflate);
        m58559ua();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C21592x.m85366d().m85374i(null);
        this.f52776N = null;
        C15927s2.m61494f().m61501h(null);
        this.f52777O = null;
        C15927s2.m61494f().m61502i(null);
        this.f52778P = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if ((getActivity() instanceof InterfaceC8100a) && this.f52779Q != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f52779Q);
        }
        super.onDestroyView();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Resource resource = (Resource) parent.getItemAtPosition(position);
        if (C26117w.m106852d("100000017", resource.getCataid())) {
            m58568za(resource);
        } else {
            this.f52806z.m83857i(this.f52768F, this, resource);
        }
        NBSActionInstrumentation.onItemClickExit();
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

    /* renamed from: wa */
    public void m58574wa(String kw2) {
        if (TextUtils.isEmpty(kw2)) {
            return;
        }
        this.f52784V = kw2;
        ResourceAdapter resourceAdapter = this.f52803w;
        if (resourceAdapter != null) {
            resourceAdapter.m53352J(kw2);
        }
        this.f52794n.setVisibility(0);
        this.f52795o.setVisibility(8);
        getActivity().getSupportLoaderManager().destroyLoader(65332);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86770L9(this.f52797q.getId(), kw2));
        getActivity().getSupportLoaderManager().initLoader(65332, bundle, new C15124c0(this.f52800t));
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
