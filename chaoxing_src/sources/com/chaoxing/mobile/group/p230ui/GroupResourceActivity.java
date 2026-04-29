package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10852z;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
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
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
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
import org.json.JSONObject;
import p1063wv.C41243d;
import p716kf.C35305a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupResourceActivity extends BaseActivity implements View.OnClickListener, DataLoader.OnCompleteListener, AdapterView.OnItemClickListener {

    /* renamed from: H */
    public static final int f52593H = 0;

    /* renamed from: I */
    public static final int f52594I = 1;

    /* renamed from: J */
    public static final int f52595J = 61216;

    /* renamed from: K */
    public static final int f52596K = 61218;

    /* renamed from: L */
    public static final int f52597L = 65315;

    /* renamed from: M */
    public static final int f52598M = 65316;

    /* renamed from: N */
    public static final int f52599N = 65317;

    /* renamed from: O */
    public static final int f52600O = 65318;

    /* renamed from: P */
    public static final int f52601P = 65319;

    /* renamed from: Q */
    public static final int f52602Q = 65328;

    /* renamed from: R */
    public static final int f52603R = 65329;

    /* renamed from: S */
    public static final int f52604S = 65330;

    /* renamed from: T */
    public static final int f52605T = 65331;

    /* renamed from: U */
    public static final int f52606U = 65333;

    /* renamed from: V */
    public static final int f52607V = 62247;

    /* renamed from: W */
    public static final int f52608W = 65079;

    /* renamed from: A */
    public String f52609A;

    /* renamed from: a */
    public CToolbar f52616a;

    /* renamed from: b */
    public ActionView f52617b;

    /* renamed from: c */
    public ActionView f52618c;

    /* renamed from: d */
    public ActionView f52619d;

    /* renamed from: e */
    public AppCompatTextView f52620e;

    /* renamed from: f */
    public SwipeListView f52621f;

    /* renamed from: g */
    public View f52622g;

    /* renamed from: h */
    public TextView f52623h;

    /* renamed from: i */
    public View f52624i;

    /* renamed from: j */
    public View f52625j;

    /* renamed from: k */
    public View f52626k;

    /* renamed from: l */
    public TextView f52627l;

    /* renamed from: m */
    public Group f52628m;

    /* renamed from: n */
    public String f52629n;

    /* renamed from: o */
    public String f52630o;

    /* renamed from: p */
    public Resource f52631p;

    /* renamed from: q */
    public ListFooter f52632q;

    /* renamed from: s */
    public GroupResourceAdapter f52634s;

    /* renamed from: t */
    public Resource f52635t;

    /* renamed from: w */
    public C13436b f52638w;

    /* renamed from: x */
    public int f52639x;

    /* renamed from: y */
    public boolean f52640y;

    /* renamed from: z */
    public int f52641z;

    /* renamed from: r */
    public ArrayList<Resource> f52633r = new ArrayList<>();

    /* renamed from: u */
    public List<Resource> f52636u = new ArrayList();

    /* renamed from: v */
    public C21234p f52637v = new C21234p();

    /* renamed from: B */
    public CToolbar.InterfaceC8173c f52610B = new C15094q();

    /* renamed from: C */
    public GroupResourceAdapter.InterfaceC15117p f52611C = new C15085h();

    /* renamed from: D */
    public GroupResourceAdapter.InterfaceC15115n f52612D = new C15086i();

    /* renamed from: E */
    public C21592x.a f52613E = new C15090m();

    /* renamed from: F */
    public C15927s2.a f52614F = new C15091n();

    /* renamed from: G */
    public C15927s2.b f52615G = new C15092o();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$a */
    public class C15078a implements Observer<List<SubscribeStatus>> {
        public C15078a() {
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
                    Iterator it = GroupResourceActivity.this.f52633r.iterator();
                    while (it.hasNext()) {
                        Resource resource = (Resource) it.next();
                        if (TextUtils.equals(resourceId, resource.getKey())) {
                            resource.setFavoriteStatus(zIsStatus);
                        }
                    }
                }
            }
            if (GroupResourceActivity.this.f52634s != null) {
                GroupResourceActivity.this.f52634s.m58481s(1);
                GroupResourceActivity.this.f52634s.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$b */
    public class ViewOnClickListenerC15079b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52643a;

        public ViewOnClickListenerC15079b(final PopupWindow val$popupWindow) {
            this.f52643a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceActivity.this.m58382W5();
            this.f52643a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$c */
    public class ViewOnClickListenerC15080c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52645a;

        public ViewOnClickListenerC15080c(final PopupWindow val$popupWindow) {
            this.f52645a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceActivity.this.m58384X5();
            this.f52645a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$d */
    public class ViewOnClickListenerC15081d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52647a;

        public ViewOnClickListenerC15081d(final PopupWindow val$popupWindow) {
            this.f52647a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceActivity.this.m58430V5();
            this.f52647a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$e */
    public class C15082e implements Observer<List<Object>> {
        public C15082e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        arrayList.add(GroupResourceActivity.this.f52638w.m51764a((CloudDiskFile1) obj, AccountManager.m97946E().m97969F()));
                    } else if (obj instanceof Resource) {
                        arrayList.add((Resource) obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                GroupResourceActivity.this.m58424K6(arrayList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$f */
    public class C15083f implements AdapterView.OnItemLongClickListener {
        public C15083f() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            C15927s2.m61494f().m61501h(GroupResourceActivity.this.f52614F);
            C15927s2 c15927s2M61494f = C15927s2.m61494f();
            GroupResourceActivity groupResourceActivity = GroupResourceActivity.this;
            GroupResourceActivity.this.startActivityForResult(c15927s2M61494f.m61496b(groupResourceActivity, groupResourceActivity.f52628m), 65317);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$g */
    public class ViewOnClickListenerC15084g implements View.OnClickListener {
        public ViewOnClickListenerC15084g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceActivity.this.m58405r6();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$h */
    public class C15085h implements GroupResourceAdapter.InterfaceC15117p {
        public C15085h() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: a */
        public boolean mo58445a(Resource resource) {
            return GroupResourceActivity.this.f52628m.getGroupAuth().getAddData() == 1;
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: b */
        public void mo58446b(Resource resource) {
            GroupResourceActivity.this.f52621f.m107220N();
            GroupResourceActivity.this.m58425L6(resource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: k */
        public void mo58447k(Resource resource) {
            GroupResourceActivity.this.f52621f.m107220N();
            GroupResourceActivity.this.m58439t6(resource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: l */
        public void mo58448l(Resource resource) {
            GroupResourceActivity.this.f52621f.m107220N();
            GroupResourceActivity.this.m58432b6(resource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: m */
        public void mo58449m(Resource resource) {
            GroupResourceActivity.this.m58422F6(resource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: n */
        public boolean mo58450n(Resource resource) {
            return C26117w.m106852d("100000017", resource.getCataid()) ? GroupResourceActivity.this.f52628m.getGroupAuth().getDelDataFolder() == 1 : GroupResourceActivity.this.f52628m.getGroupAuth().getDelData() == 1;
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15117p
        /* renamed from: o */
        public boolean mo58451o(Resource resource) {
            return C26117w.m106852d("100000017", resource.getCataid()) && GroupResourceActivity.this.f52628m.getGroupAuth().getModifyDataFolder() == 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$i */
    public class C15086i implements GroupResourceAdapter.InterfaceC15115n {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$i$a */
        public class a implements C21593y.m {

            /* renamed from: a */
            public final /* synthetic */ Resource f52654a;

            public a(final Resource val$resource) {
                this.f52654a = val$resource;
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                if (GroupResourceActivity.this.isFinishing()) {
                    return;
                }
                if (result != null && result.getStatus() == 1) {
                    String key = this.f52654a.getKey();
                    if (!TextUtils.isEmpty(key) && GroupResourceActivity.this.f52633r != null && !GroupResourceActivity.this.f52633r.isEmpty()) {
                        Iterator it = GroupResourceActivity.this.f52633r.iterator();
                        while (it.hasNext()) {
                            Resource resource = (Resource) it.next();
                            if (TextUtils.equals(key, resource.getKey())) {
                                resource.setFavoriteStatus(true);
                            }
                        }
                    }
                }
                if (GroupResourceActivity.this.f52634s != null) {
                    GroupResourceActivity.this.f52634s.m58481s(1);
                    GroupResourceActivity.this.f52634s.notifyDataSetChanged();
                }
                GroupResourceActivity.this.f52640y = true;
                C6518a.m23606k(GroupResourceActivity.this, "已保存到云盘").m23623s();
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$i$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ CustomerDialog f52656a;

            public b(final CustomerDialog val$cd) {
                this.f52656a = val$cd;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                this.f52656a.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$i$c */
        public class c implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ Resource f52658a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$i$c$a */
            public class a implements Observer<SubscribeStatus> {
                public a() {
                }

                @Override // androidx.lifecycle.Observer
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onChanged(@Nullable SubscribeStatus subscribeStatus) {
                    if (subscribeStatus != null) {
                        String resourceId = subscribeStatus.getResourceId();
                        boolean zIsStatus = subscribeStatus.isStatus();
                        if (!TextUtils.isEmpty(resourceId) && GroupResourceActivity.this.f52633r != null && !GroupResourceActivity.this.f52633r.isEmpty()) {
                            Iterator it = GroupResourceActivity.this.f52633r.iterator();
                            while (it.hasNext()) {
                                Resource resource = (Resource) it.next();
                                if (TextUtils.equals(resourceId, resource.getKey())) {
                                    resource.setFavoriteStatus(zIsStatus);
                                }
                            }
                        }
                        if (GroupResourceActivity.this.f52634s != null) {
                            GroupResourceActivity.this.f52634s.m58481s(1);
                            GroupResourceActivity.this.f52634s.notifyDataSetChanged();
                        }
                    }
                }
            }

            public c(final Resource val$resource) {
                this.f52658a = val$resource;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                new C10852z().m41380c(this.f52658a).observe(GroupResourceActivity.this, new a());
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15115n
        /* renamed from: f */
        public void mo52405f(final Resource resource) {
            C35164d.m139661k(1);
            C21593y.m85388n(GroupResourceActivity.this, resource, 1, new a(resource));
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15115n
        /* renamed from: r */
        public boolean mo52408r(Resource resource) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15115n
        /* renamed from: s */
        public boolean mo52409s(Resource resource) {
            return false;
        }

        public C15086i() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15115n
        /* renamed from: p */
        public void mo52406p(final Resource resource) {
            CustomerDialog customerDialog = new CustomerDialog(GroupResourceActivity.this);
            if (C26117w.m106852d(resource.getCataid(), "100000001") && ResourceClassBridge.m82686e(resource.getContent()) != null && ResourceClassBridge.m82686e(resource.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
                customerDialog.m24858C(GroupResourceActivity.this.getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)"));
            } else {
                customerDialog.m24858C(GroupResourceActivity.this.getString(C8207R.string.something_xuexitong_issaveloction));
            }
            customerDialog.m24864I(GroupResourceActivity.this.getString(C8207R.string.something_xuexitong_cancle), new b(customerDialog));
            customerDialog.m24869N(GroupResourceActivity.this.getString(C8207R.string.something_xuexitong_ok), new c(resource));
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupResourceAdapter.InterfaceC15115n
        /* renamed from: q */
        public void mo52407q(Resource resource) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$j */
    public class DialogInterfaceOnClickListenerC15087j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52661a;

        public DialogInterfaceOnClickListenerC15087j(final Resource val$resource) {
            this.f52661a = val$resource;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            GroupResourceActivity.this.f52621f.m107220N();
            GroupResourceActivity.this.m58431a6(this.f52661a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$k */
    public class C15088k implements AbsListView.OnScrollListener {
        public C15088k() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (GroupResourceActivity.this.f52633r == null || GroupResourceActivity.this.f52633r.isEmpty()) {
                return;
            }
            if (GroupResourceActivity.this.f52633r.size() - visibleItemCount <= 0) {
                GroupResourceActivity.this.f52632q.setLoadEnable(false);
            } else {
                GroupResourceActivity.this.f52632q.setLoadEnable(true);
                GroupResourceActivity.this.f52632q.m107019e();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$l */
    public class DialogInterfaceOnClickListenerC15089l implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15089l() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            GroupResourceActivity.this.f52621f.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$m */
    public class C15090m implements C21592x.a {
        public C15090m() {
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
            GroupResourceActivity.this.m58424K6(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$n */
    public class C15091n implements C15927s2.a {
        public C15091n() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.a
        /* renamed from: a */
        public void mo58453a(Resource parentFolder, Resource newResource) {
            GroupResourceActivity.this.m58427R5(parentFolder, newResource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.a
        /* renamed from: b */
        public Resource mo58454b() {
            return GroupResourceActivity.this.f52631p;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$o */
    public class C15092o implements C15927s2.b {
        public C15092o() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.b
        /* renamed from: a */
        public void mo52410a(Resource parentFolder, Resource newResource) {
            GroupResourceActivity.this.m58427R5(parentFolder, newResource);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.b
        /* renamed from: b */
        public List<Resource> mo52411b() {
            return GroupResourceActivity.this.f52636u;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15927s2.b
        /* renamed from: c */
        public Resource mo52412c() {
            return GroupResourceActivity.this.f52635t;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$p */
    public class C15093p implements TextWatcher {
        public C15093p() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (GroupResourceActivity.this.f52620e.getText().length() >= 8) {
                GroupResourceActivity.this.f52620e.setTextSize(14.0f);
            } else {
                GroupResourceActivity.this.f52620e.setTextSize(18.0f);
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$q */
    public class C15094q implements CToolbar.InterfaceC8173c {
        public C15094q() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == GroupResourceActivity.this.f52617b) {
                GroupResourceActivity.this.onBackPressed();
            } else if (view == GroupResourceActivity.this.f52618c) {
                GroupResourceActivity.this.m58390c6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$r */
    public class C15095r extends ClickableSpan {
        public C15095r() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            GroupResourceActivity.this.m58372H6();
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$s */
    public class ViewOnClickListenerC15096s implements View.OnClickListener {
        public ViewOnClickListenerC15096s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceActivity.this.m58414x6(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$t */
    public class ViewOnClickListenerC15097t implements View.OnClickListener {
        public ViewOnClickListenerC15097t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceActivity.this.m58429U5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$u */
    public class DialogInterfaceOnClickListenerC15098u implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15098u() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupResourceActivity.this.m58433d6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$v */
    public class C15099v implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f52674a;

        public C15099v(final C26167c val$pwMenu) {
            this.f52674a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            this.f52674a.m107252f();
            if (C26117w.m106852d(item, GroupResourceActivity.this.getString(C8207R.string.menu_group_list_new_folder))) {
                GroupResourceActivity.this.m58385Y5();
                return;
            }
            if (C26117w.m106852d(item, GroupResourceActivity.this.getString(C8207R.string.menu_group_add_resource))) {
                GroupResourceActivity.this.m58372H6();
                return;
            }
            if (!C26117w.m106852d(item, GroupResourceActivity.this.getString(C8207R.string.menu_group_list_edit))) {
                if (C26117w.m106852d(item, GroupResourceActivity.this.getString(C8207R.string.forward_shard))) {
                    GroupResourceActivity.this.m58433d6();
                }
            } else {
                C15927s2.m61494f().m61501h(GroupResourceActivity.this.f52614F);
                C15927s2 c15927s2M61494f = C15927s2.m61494f();
                GroupResourceActivity groupResourceActivity = GroupResourceActivity.this;
                GroupResourceActivity.this.startActivityForResult(c15927s2M61494f.m61496b(groupResourceActivity, groupResourceActivity.f52628m), 65317);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$w */
    public class C15100w implements C15954z1.h {
        public C15100w() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: a */
        public void mo54178a() {
            GroupResourceActivity.this.m58430V5();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: b */
        public void mo54179b() {
            GroupResourceActivity.this.m58382W5();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: c */
        public void mo54180c() {
            GroupResourceActivity.this.m58384X5();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: d */
        public void mo54181d() {
            GroupResourceActivity.this.m58397i6();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: e */
        public void mo54182e() {
            GroupResourceActivity.this.m58441w6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceActivity$x */
    public class C15101x implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f52677a;

        /* renamed from: b */
        public Resource f52678b;

        public C15101x() {
        }

        public C15101x(Resource resource) {
            this.f52678b = resource;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            GroupResourceActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            GroupResourceActivity.this.f52625j.setVisibility(8);
            switch (loader.getId()) {
                case 65328:
                case 65333:
                    GroupResourceActivity.this.m58402n6(result);
                    break;
                case 65329:
                    GroupResourceActivity.this.m58400m6(this.f52678b, result);
                    break;
                case 65330:
                    GroupResourceActivity.this.m58435j6(result, this.f52678b);
                    break;
                case 65331:
                    GroupResourceActivity.this.m58436k6(result);
                    break;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            switch (id2) {
                case 65328:
                    args.putSerializable("fieldsMap", this.f52677a);
                    DataLoader dataLoader = new DataLoader(GroupResourceActivity.this, args);
                    dataLoader.setOnCompleteListener(GroupResourceActivity.this);
                    return dataLoader;
                case 65329:
                case 65330:
                case 65331:
                case 65333:
                    DataLoader dataLoader2 = new DataLoader(GroupResourceActivity.this, args);
                    dataLoader2.setOnCompleteListener(GroupResourceActivity.this);
                    return dataLoader2;
                case 65332:
                default:
                    return null;
            }
        }

        public C15101x(HashMap<String, String> fieldsMap) {
            this.f52677a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: p6 */
    public final boolean m58437p6(Group group) {
        return group != null && group.getIsCheck() == 1;
    }

    /* renamed from: q6 */
    public final boolean m58438q6(Group group) {
        return (group == null || group.getGroupAuth() == null || group.getGroupAuth().getAddDataFolder() != 1) ? false : true;
    }

    /* renamed from: A6 */
    private void m58366A6() {
        String folderName = ((FolderInfo) this.f52631p.getContents()).getFolderName();
        if (C26117w.m106865q(folderName)) {
            folderName = "";
        }
        if (C21081a0.m83141a(this.f52631p).getCfid() == -1) {
            this.f52620e.setText(getResources().getString(C8207R.string.group_res));
        } else {
            this.f52620e.setText(folderName);
        }
        if (this.f52631p.getParent() == null) {
            this.f52618c.setVisibility(8);
        } else {
            this.f52618c.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H6 */
    public void m58372H6() {
        C15954z1 c15954z1 = new C15954z1(this, this.f52620e);
        c15954z1.m61592b(new C15100w());
        c15954z1.m61593c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W5 */
    public void m58382W5() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putBoolean("canSelectHeJiNote", false);
        bundle.putInt(C10883e.f36843a, C10883e.f36826J);
        C8107h.m31048c(this, NoteListResultFragment.class, bundle, 61216);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X5 */
    public void m58384X5() {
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
        Intent intentM84923wa = ResourceSelectorFragment.m84923wa(this, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), arrayList, Integer.MAX_VALUE, 20);
        C21592x.m85366d().m85374i(this.f52613E);
        startActivity(intentM84923wa);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y5 */
    public void m58385Y5() {
        Intent intent = new Intent(this, (Class<?>) ResourceFolderCreatorActivity.class);
        intent.putExtra("operation", ResourceFolderCreatorActivity.OperationType.CREATE);
        intent.putExtra("group", this.f52628m);
        intent.putExtra("folder", this.f52631p);
        startActivityForResult(intent, 65315);
    }

    /* renamed from: Z5 */
    private Resource m58386Z5() {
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
    /* renamed from: c6 */
    public void m58390c6() {
        if (this.f52639x == 1 && this.f52640y && this.f52628m != null) {
            m58418B6();
        } else {
            finish();
        }
    }

    /* renamed from: g6 */
    private Resource m58394g6() {
        Resource parent = this.f52631p;
        while (parent.getParent() != null) {
            parent = parent.getParent();
        }
        return parent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i6 */
    public void m58397i6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: o6 */
    private void m58403o6() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f52616a = cToolbar;
        cToolbar.setOnActionClickListener(this.f52610B);
        this.f52620e = this.f52616a.getTitleView();
        String folderName = ((FolderInfo) this.f52631p.getContents()).getFolderName();
        if (C26117w.m106865q(folderName)) {
            folderName = "";
        }
        if (C21081a0.m83141a(this.f52631p).getCfid() == -1) {
            this.f52620e.setText(getResources().getString(C8207R.string.group_res));
        } else {
            this.f52620e.setText(folderName);
        }
        this.f52620e.addTextChangedListener(new C15093p());
        this.f52617b = this.f52616a.getLeftAction();
        ActionView leftAction2 = this.f52616a.getLeftAction2();
        this.f52618c = leftAction2;
        leftAction2.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_toolbar_colose_gray_24dp, 0, 0, 0);
        this.f52619d = this.f52616a.getRightAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r6 */
    public void m58405r6() {
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86630C4(this.f52629n, this.f52630o, AccountManager.m97946E().m97969F().getPuid(), 256));
        getSupportLoaderManager().destroyLoader(65331);
        this.f52625j.setVisibility(0);
        this.f52626k.setVisibility(8);
        getSupportLoaderManager().initLoader(65331, bundle, new C15101x());
    }

    /* renamed from: s6 */
    private void m58407s6(Resource folder) {
        this.f52625j.setVisibility(0);
        this.f52626k.setVisibility(8);
        getSupportLoaderManager().destroyLoader(65329);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86725I9(1, this.f52628m.getId(), C21081a0.m83141a(folder).getCfid()));
        getSupportLoaderManager().initLoader(65329, bundle, new C15101x(folder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x6 */
    public void m58414x6(View v11) {
        ArrayList arrayList = new ArrayList();
        if (this.f52628m.getGroupAuth().getAddDataFolder() == 1) {
            arrayList.add(getString(C8207R.string.menu_group_list_new_folder));
        }
        if (this.f52628m.getGroupAuth().getAddData() == 1) {
            arrayList.add(getString(C8207R.string.menu_group_list_edit));
            arrayList.add(getString(C8207R.string.menu_group_add_resource));
        }
        arrayList.add(getString(C8207R.string.forward_shard));
        if (arrayList.isEmpty()) {
            return;
        }
        C26167c c26167c = new C26167c();
        c26167c.m107249c(this, arrayList);
        c26167c.m107259m(this.f52619d, 8388693, (int) C6514d.m23592a(this, 8.0f), (int) C6514d.m23592a(this, 1.0f));
        c26167c.m107256j(new C15099v(c26167c));
    }

    /* renamed from: z6 */
    private void m58417z6() {
        this.f52622g.setVisibility(8);
        this.f52624i.setVisibility(8);
        ArrayList<Resource> arrayList = this.f52633r;
        if (arrayList == null || !arrayList.isEmpty()) {
            this.f52632q.setLoadEnable(true);
            this.f52632q.m107019e();
            return;
        }
        if (this.f52628m.getGroupAuth().getAddDataFolder() != 1 || this.f52641z == 1) {
            this.f52624i.setVisibility(0);
        } else {
            this.f52622g.setVisibility(0);
        }
        this.f52632q.setLoadEnable(false);
    }

    /* renamed from: B6 */
    public final void m58418B6() {
        Intent intent = new Intent(this, (Class<?>) ResourceCountLoading.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f52628m);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65319);
    }

    /* renamed from: C6 */
    public final void m58419C6() {
        String string = getString(C8207R.string.topiclist_add_resource);
        String string2 = getString(C8207R.string.topiclist_add_resource_tag);
        int iIndexOf = string.indexOf(string2);
        if (iIndexOf < 0) {
            this.f52623h.setText(string);
            return;
        }
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(-16737793), iIndexOf, string2.length() + iIndexOf, 33);
        spannableString.setSpan(new C15095r(), iIndexOf, string2.length() + iIndexOf, 18);
        this.f52623h.setMovementMethod(LinkMovementMethod.getInstance());
        this.f52623h.setText(spannableString);
        m58428T5(this.f52623h);
    }

    /* renamed from: D6 */
    public final void m58420D6() {
        Group group = this.f52628m;
        if (group != null && group.getGroupAuth() != null && this.f52628m.getGroupAuth().getAddData() == 1 && this.f52641z != 1) {
            this.f52619d.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
            this.f52619d.setVisibility(0);
            this.f52619d.setOnClickListener(new ViewOnClickListenerC15096s());
        } else {
            if (this.f52641z != 1) {
                this.f52619d.setVisibility(8);
                return;
            }
            ArrayList<Resource> arrayList = this.f52633r;
            if (arrayList == null || arrayList.isEmpty()) {
                this.f52619d.setVisibility(8);
                return;
            }
            this.f52619d.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_shared, 0, 0, 0);
            this.f52619d.setVisibility(0);
            this.f52619d.setOnClickListener(new ViewOnClickListenerC15097t());
        }
    }

    /* renamed from: F6 */
    public final void m58422F6(final Resource resource) {
        String string = getString(C8207R.string.common_delete_remind);
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(string);
        customerDialog.setCancelable(false);
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC15087j(resource));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC15089l());
        customerDialog.show();
    }

    /* renamed from: G6 */
    public final void m58423G6() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("分享后可能会被非本小组人员查看和分享，确定分享吗？");
        customerDialog.m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC15098u()).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* renamed from: K6 */
    public final void m58424K6(List<Resource> selectedResource) {
        if (selectedResource == null || !selectedResource.isEmpty()) {
            try {
                HashMap map = new HashMap();
                map.put("ownertype", String.valueOf(1));
                map.put("ownerId", this.f52628m.getId());
                if (!C26117w.m106865q(AccountManager.m97946E().m97969F().getPuid())) {
                    map.put(NoticeSettingsActivity.f70939V0, AccountManager.m97946E().m97969F().getPuid());
                }
                map.put("cfid", String.valueOf(((FolderInfo) this.f52631p.getContents()).getCfid()));
                map.put("atTop", String.valueOf(0));
                map.put("data", C41243d.m166798a().m107913D(selectedResource));
                Bundle bundle = new Bundle();
                bundle.putString("apiUrl", C21883s.m87148lc());
                getSupportLoaderManager().destroyLoader(65328);
                this.f52625j.setVisibility(0);
                this.f52626k.setVisibility(8);
                getSupportLoaderManager().initLoader(65328, bundle, new C15101x((HashMap<String, String>) map));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: L6 */
    public final void m58425L6(Resource resource) {
        Bundle bundle = new Bundle();
        int i11 = resource.getTopsign() == 0 ? 1 : 0;
        bundle.putString("apiUrl", C26117w.m106852d("100000017", resource.getCataid()) ? C21883s.m87328xc(1, this.f52628m.getId(), "", resource.getId(), i11) : C21883s.m87328xc(1, this.f52628m.getId(), resource.getId(), "", i11));
        getSupportLoaderManager().destroyLoader(65333);
        getSupportLoaderManager().initLoader(65333, bundle, new C15101x(resource));
    }

    /* renamed from: M6 */
    public final void m58426M6() {
        if (this.f52633r == null) {
            return;
        }
        new C10852z().m41382e(this.f52633r).observe(this, new C15078a());
    }

    /* renamed from: T5 */
    public final void m58428T5(View view) {
        if (view instanceof TextView) {
            ((TextView) view).setHighlightColor(getResources().getColor(R.color.transparent));
        }
    }

    /* renamed from: U5 */
    public final void m58429U5() {
        if (m58437p6(this.f52628m)) {
            m58423G6();
        } else {
            m58433d6();
        }
    }

    /* renamed from: V5 */
    public final void m58430V5() {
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
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C15082e());
    }

    /* renamed from: a6 */
    public final void m58431a6(Resource resource) {
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C26117w.m106852d("100000017", resource.getCataid()) ? C21883s.m87077h1(1, this.f52628m.getId(), resource.getId(), 1) : C21883s.m87062g1(1, this.f52628m.getId(), resource.getId(), 0));
        getSupportLoaderManager().destroyLoader(65330);
        this.f52625j.setVisibility(0);
        this.f52627l.setText(C8207R.string.resource_datamanager_delete_hint);
        getSupportLoaderManager().initLoader(65330, bundle, new C15101x(resource));
    }

    /* renamed from: b6 */
    public final void m58432b6(Resource resource) {
        Intent intent = new Intent(this, (Class<?>) ResourceFolderCreatorActivity.class);
        intent.putExtra("operation", ResourceFolderCreatorActivity.OperationType.EDIT);
        intent.putExtra("group", this.f52628m);
        intent.putExtra("folder", resource);
        startActivityForResult(intent, 65316);
    }

    /* renamed from: d6 */
    public final void m58433d6() {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(48);
        sourceData.setResource(this.f52631p);
        sourceData.setGroup(this.f52628m);
        C13449m.m51823M(this, sourceData);
    }

    /* renamed from: e6 */
    public final String m58434e6() {
        if (this.f52628m != null && C26117w.m106865q(this.f52629n)) {
            this.f52629n = this.f52628m.getId();
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        try {
            JSONObject jSONObject = new JSONObject();
            if (!C33960f.m137137m(this.f52609A)) {
                return "";
            }
            jSONObject.put("_from_", this.f52609A);
            if (!C26117w.m106865q(this.f52629n)) {
                jSONObject.put("group", this.f52629n + "_" + puid);
            }
            return URLEncoder.encode(jSONObject.toString(), "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: j6 */
    public final void m58435j6(Result result, Resource resource) {
        this.f52627l.setText(C8207R.string.loading_data_please_wait);
        if (result.getStatus() != 1) {
            C6518a.m23606k(this, result.getMessage()).m23623s();
            return;
        }
        this.f52640y = true;
        C6518a.m23605j(this, C8207R.string.resource_delete_success).m23623s();
        Iterator<Resource> it = this.f52633r.iterator();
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
        this.f52634s.notifyDataSetChanged();
        m58417z6();
        for (int i11 = 0; i11 < this.f52631p.getSubResource().size(); i11++) {
            if (C26117w.m106852d(this.f52631p.getSubResource().get(i11).getId(), resource.getId())) {
                this.f52631p.getSubResource().remove(i11);
                return;
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Resource parent = this.f52631p.getParent();
        if (parent == null) {
            m58390c6();
            return;
        }
        getSupportLoaderManager().destroyLoader(65328);
        getSupportLoaderManager().destroyLoader(65329);
        this.f52625j.setVisibility(8);
        m58411v6(parent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        ArrayList<CloudDiskFile1> arrayListM39480g;
        if (message == null || (arrayListM39480g = C10355f0.m39480g(message.getString("value"), AccountManager.m97946E().m97969F())) == null || arrayListM39480g.isEmpty()) {
            return super.onReceiveMessage(what, message);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<CloudDiskFile1> it = arrayListM39480g.iterator();
        while (it.hasNext()) {
            CloudDiskFile1 next = it.next();
            if (next != null) {
                arrayList.add(this.f52638w.m51764a(next, AccountManager.m97946E().m97969F()));
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        m58424K6(arrayList);
        return true;
    }

    /* renamed from: t6 */
    public final void m58439t6(Resource resource) {
        this.f52636u.clear();
        this.f52636u.add(resource);
        C15927s2.m61494f().m61502i(this.f52615G);
        startActivityForResult(C15927s2.m61494f().m61500g(this, this.f52628m), 65318);
    }

    /* renamed from: w6 */
    public void m58441w6() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(this, (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, 62247);
    }

    /* renamed from: y6 */
    public final void m58442y6(YunPan yunPan) {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = this.f52633r.iterator();
        int iIndexOf = 0;
        while (it.hasNext()) {
            Object contents = it.next().getContents();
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
        TopicImageViewerActivity.m60135G5(this, arrayList, iIndexOf, true);
    }

    private void initView() {
        m58403o6();
        m58366A6();
        SwipeListView swipeListView = (SwipeListView) findViewById(C8207R.id.listView);
        this.f52621f = swipeListView;
        swipeListView.m107073x(false);
        this.f52621f.m107217F(SwipeListView.f100641V0);
        ListFooter listFooter = new ListFooter(this);
        this.f52632q = listFooter;
        listFooter.setLoadEnable(false);
        this.f52621f.addFooterView(this.f52632q);
        GroupResourceAdapter groupResourceAdapter = new GroupResourceAdapter(this, this.f52633r);
        this.f52634s = groupResourceAdapter;
        if (this.f52641z == 0) {
            groupResourceAdapter.m58484v(this.f52611C);
        }
        this.f52634s.m58480r(3);
        this.f52634s.m58482t(this.f52612D);
        this.f52621f.setAdapter((BaseAdapter) this.f52634s);
        this.f52621f.setOnScrollListener(new C15088k());
        this.f52621f.setOnItemClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.empty_tip);
        this.f52622g = viewFindViewById;
        this.f52623h = (TextView) viewFindViewById.findViewById(C8207R.id.tv_empty_message);
        m58419C6();
        this.f52622g.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.tvTip);
        this.f52624i = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        View viewFindViewById3 = findViewById(C8207R.id.loading_transparent);
        this.f52625j = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        this.f52627l = (TextView) findViewById(C8207R.id.tvLoading);
        View viewFindViewById4 = findViewById(C8207R.id.reload);
        this.f52626k = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m6 */
    public void m58400m6(Resource parent, Result result) {
        if (result.getStatus() == 1) {
            this.f52609A = result.get_from();
            List<Resource> list = (List) result.getData();
            Iterator<Resource> it = list.iterator();
            while (it.hasNext()) {
                it.next().setParent(parent);
            }
            parent.setSubResource(list);
            m58411v6(parent);
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n6 */
    public void m58402n6(Result result) {
        if (result.getStatus() == 1) {
            this.f52640y = true;
            C6518a.m23606k(this, result.getMessage()).m23623s();
            this.f52631p.setSubResource(null);
            m58411v6(this.f52631p);
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: v6 */
    private void m58411v6(Resource folder) {
        if (folder.getSubResource() == null) {
            m58407s6(folder);
        } else {
            this.f52631p = folder;
            m58366A6();
            this.f52633r.clear();
            this.f52633r.addAll(folder.getSubResource());
            this.f52634s.notifyDataSetChanged();
            m58417z6();
            m58426M6();
        }
        m58420D6();
    }

    /* renamed from: E6 */
    public final void m58421E6(View v11) {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.resource_collection_popwindow_view, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvNote);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvBookRoom);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tvPcCloud);
        textView3.setVisibility(8);
        textView.setVisibility(8);
        textView.setOnClickListener(new ViewOnClickListenerC15079b(popupWindow));
        textView2.setOnClickListener(new ViewOnClickListenerC15080c(popupWindow));
        textView3.setOnClickListener(new ViewOnClickListenerC15081d(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(v11, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: R5 */
    public final void m58427R5(Resource parentFolder, Resource newResource) {
        Resource resourceM58394g6 = m58394g6();
        if (C26117w.m106852d(resourceM58394g6.getId(), parentFolder.getId())) {
            newResource.setParent(resourceM58394g6);
            resourceM58394g6.getSubResource().add(newResource);
            m58411v6(this.f52631p);
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(resourceM58394g6);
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
                                m58411v6(this.f52631p);
                            } else {
                                arrayDeque.add(next);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: k6 */
    public final void m58436k6(Result result) {
        if (result.getStatus() == 1) {
            Group group = (Group) result.getData();
            this.f52628m = group;
            if (group.getGroupAuth() == null) {
                this.f52628m.setGroupAuth(new GroupAuth());
            }
            Group group2 = this.f52628m;
            if (group2 != null && group2.getGroupAuth().getAddData() == 1) {
                this.f52621f.setOnItemLongClickListener(new C15083f());
            }
            m58420D6();
            m58411v6(this.f52631p);
            return;
        }
        this.f52626k.setVisibility(0);
        this.f52626k.setOnClickListener(new ViewOnClickListenerC15084g());
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        int intExtra;
        Resource resource;
        Resource resource2;
        ArrayList parcelableArrayListExtra;
        Parcelable[] parcelableArrayExtra;
        Bundle bundleExtra;
        ArrayList parcelableArrayList;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65319) {
            if (resultCode == -1 && data != null) {
                setResult(-1, data);
                finish();
                return;
            } else {
                finish();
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
                            arrayList.add(this.f52638w.m51769h(noteInfoConvertFromNote));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    m58424K6(arrayList);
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
                        arrayList3.add(this.f52638w.m51764a(cloudDiskFile1, AccountManager.m97946E().m97969F()));
                    }
                }
                if (!arrayList3.isEmpty()) {
                    m58424K6(arrayList3);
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
                startActivityForResult(C40307a.m163709c().mo63215b(this, arrayList4), 65079);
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
                        arrayList5.add(this.f52638w.m51764a(cloudDiskFile12, AccountManager.m97946E().m97969F()));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    m58424K6(arrayList5);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65315) {
            if (resultCode == -1 && data != null && (resource2 = (Resource) data.getParcelableExtra("resourceFolder")) != null && this.f52631p.getSubResource() != null) {
                this.f52640y = true;
                resource2.setParent(this.f52631p);
                this.f52631p.getSubResource().add(resource2);
                this.f52633r.add(resource2);
                this.f52634s.notifyDataSetChanged();
                m58417z6();
                return;
            }
            return;
        }
        if (requestCode == 65316) {
            if (resultCode == -1 && data != null && (resource = (Resource) data.getParcelableExtra("resourceFolder")) != null) {
                this.f52640y = true;
                int i12 = 0;
                while (true) {
                    if (i12 >= this.f52633r.size()) {
                        break;
                    }
                    Resource resource3 = this.f52633r.get(i12);
                    if (C26117w.m106852d(resource3.getCataid(), resource.getCataid()) && C26117w.m106852d(resource3.getId(), resource.getId())) {
                        Resource resourceRemove = this.f52633r.remove(i12);
                        resource.setParent(resourceRemove.getParent());
                        resource.setSubResource(resourceRemove.getSubResource());
                        this.f52633r.add(i12, resource);
                        this.f52634s.notifyDataSetChanged();
                        break;
                    }
                    i12++;
                }
                while (i11 < this.f52631p.getSubResource().size()) {
                    Resource resource4 = this.f52631p.getSubResource().get(i11);
                    if (C26117w.m106852d(resource4.getCataid(), resource.getCataid()) && C26117w.m106852d(resource4.getId(), resource.getId())) {
                        this.f52631p.getSubResource().remove(i11);
                        this.f52631p.getSubResource().add(i11, resource);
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
                this.f52640y = true;
                m58411v6(this.f52631p);
                if (data != null && (intExtra = data.getIntExtra("topicIndex", -1)) >= 0) {
                    this.f52628m.setTopicIndex(intExtra);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65318 && resultCode == -1 && data != null) {
            this.f52640y = true;
            String stringExtra2 = data.getStringExtra("folderId");
            data.getLongExtra("folderCfid", -1L);
            Resource resource5 = this.f52636u.get(0);
            Iterator<Resource> it4 = this.f52631p.getSubResource().iterator();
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
            arrayDeque.add(m58394g6());
            while (true) {
                if (arrayDeque.size() == 0) {
                    break;
                }
                Resource resource6 = (Resource) arrayDeque.poll();
                if (C26117w.m106852d(resource6.getId(), stringExtra2)) {
                    if (resource6.getSubResource() != null) {
                        resource6.setSubResource(null);
                        this.f52636u.clear();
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
            this.f52635t.setSubResource(null);
            m58411v6(this.f52631p);
        }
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
                DataParser.parseList3(context, result, Resource.class);
                if (!m58438q6(this.f52628m) && result.getStatus() == 1) {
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

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_collected_resource);
        Bundle extras = getIntent().getExtras();
        this.f52635t = m58386Z5();
        if (extras != null) {
            this.f52628m = (Group) extras.getParcelable("group");
            this.f52629n = extras.getString("groupId");
            this.f52630o = extras.getString("bbsId");
            this.f52631p = (Resource) extras.getParcelable("folder");
            this.f52639x = extras.getInt("aboutResourceCount");
            this.f52641z = extras.getInt("from");
        }
        if (this.f52628m != null) {
            if (C26117w.m106865q(this.f52629n)) {
                this.f52629n = this.f52628m.getId();
            }
            if (C26117w.m106865q(this.f52630o)) {
                this.f52630o = this.f52628m.getBbsid();
            }
        }
        this.f52638w = C13436b.m51763g();
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C21592x.m85366d().m85374i(null);
        this.f52613E = null;
        C15927s2.m61494f().m61501h(null);
        this.f52614F = null;
        C15927s2.m61494f().m61502i(null);
        this.f52615G = null;
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Resource resource = (Resource) parent.getItemAtPosition(position);
        if (C26117w.m106852d("100000017", resource.getCataid())) {
            m58411v6(resource);
        } else if (C26117w.m106852d(resource.getCataid(), "100000019")) {
            Object contents = resource.getContents();
            if (contents instanceof YunPan) {
                m58440u6(resource, (YunPan) contents);
            }
        } else {
            if (C33960f.m137137m(this.f52609A)) {
                HashMap map = new HashMap();
                try {
                    map.put("_from_", URLEncoder.encode(this.f52609A, "UTF-8"));
                    map.put("uid", AccountManager.m97946E().m97969F().getPuid());
                    map.put("busi", "1");
                    map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, m58434e6());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                resource.setAnalysisMap(map);
            }
            this.f52637v.m83857i(this, this, resource);
        }
        NBSActionInstrumentation.onItemClickExit();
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
        m58405r6();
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

    /* renamed from: u6 */
    public final void m58440u6(Resource resource, YunPan yunPan) {
        if (C10355f0.m39466Y(C10355f0.m39449H0(yunPan))) {
            m58442y6(yunPan);
            return;
        }
        if (C33960f.m137137m(this.f52609A)) {
            HashMap map = new HashMap();
            try {
                map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, C35161a.m139543a(this.f52609A));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            resource.setAnalysisMap(map);
            resource.setSourceFrom(2);
        }
        this.f52637v.m83857i(this, this, resource);
    }
}
