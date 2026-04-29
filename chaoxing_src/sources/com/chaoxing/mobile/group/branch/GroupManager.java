package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DyInfo;
import com.chaoxing.mobile.group.FolderCounts;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupCounts;
import com.chaoxing.mobile.group.GroupRaw;
import com.chaoxing.mobile.group.branch.ResourceTopicListFragment;
import com.chaoxing.mobile.group.dao.C14143e;
import com.chaoxing.mobile.group.dao.GroupMessageTip;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.DataLoadThread;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import p1063wv.C41243d;
import p540e9.SharedPreferencesC32779b;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupManager {

    /* renamed from: g */
    public static final int f47298g = 65153;

    /* renamed from: h */
    public static boolean f47299h = false;

    /* renamed from: j */
    public static GroupManager f47301j = null;

    /* renamed from: k */
    public static Account f47302k = null;

    /* renamed from: l */
    public static Group f47303l = null;

    /* renamed from: m */
    public static Group f47304m = null;

    /* renamed from: o */
    public static final String f47306o = "group_list";

    /* renamed from: p */
    public static final String f47307p = "sign";

    /* renamed from: q */
    public static final String f47308q = "list_order";

    /* renamed from: r */
    public static final String f47309r = "list_raw";

    /* renamed from: c */
    public boolean f47313c;

    /* renamed from: f */
    public InterfaceC13815n f47316f;

    /* renamed from: i */
    public static Handler f47300i = new Handler(Looper.getMainLooper());

    /* renamed from: n */
    public static Map<String, Integer> f47305n = new HashMap();

    /* renamed from: s */
    public static int f47310s = -1;

    /* renamed from: a */
    public Set<AbstractC14121r> f47311a = new HashSet();

    /* renamed from: b */
    public Set<InterfaceC13816o> f47312b = new HashSet();

    /* renamed from: d */
    public Comparator<Group> f47314d = new C13804c();

    /* renamed from: e */
    public Set<InterfaceC13810i> f47315e = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class GroupListActiveCount implements Serializable {
        int mindCount;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LoadMode {
        LOAD,
        SYNC,
        REFRESH
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$a */
    public class C13802a implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ Context f47317a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC13811j f47318b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Context context = C13802a.this.f47317a;
                if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                boolean z11 = true;
                if (this.val$result.getStatus() != 1) {
                    z11 = false;
                }
                if (z11) {
                    Group unused = GroupManager.f47304m = (Group) this.val$result.getData();
                }
                String message = this.val$result.getMessage();
                InterfaceC13811j interfaceC13811j = C13802a.this.f47318b;
                if (interfaceC13811j != null) {
                    interfaceC13811j.mo53164a(z11, message);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(Context appContext, boolean loadStatus, int loaderId, final Result result) {
            try {
                ResultGroupList resultGroupList = (ResultGroupList) C41243d.m166798a().m107935r(result.getRawData(), ResultGroupList.class);
                if (resultGroupList.getResult() == 1) {
                    if (resultGroupList.getData() == null) {
                        resultGroupList.setData(new ArrayList<>());
                    }
                    Group groupM53096a0 = GroupManager.m53096a0();
                    ArrayList arrayList = new ArrayList();
                    Iterator<Group> it = resultGroupList.getData().iterator();
                    while (it.hasNext()) {
                        Group next = it.next();
                        if (next.getFolderId() == 0) {
                            next.setParent(groupM53096a0);
                            arrayList.add(next);
                        }
                    }
                    groupM53096a0.getList().addAll(arrayList);
                    GroupManager.this.m53158w(groupM53096a0);
                    result.setStatus(1);
                    result.setData(groupM53096a0);
                    result.setMessage(resultGroupList.getMsg());
                } else {
                    result.setStatus(0);
                    result.setMessage(resultGroupList.getErrorMsg());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                result.setStatus(0);
                result.setMessage(C26119y.m106895L(appContext, e11));
            }
            GroupManager.f47300i.post(new a(result));
        }

        public C13802a(final Context val$context, final InterfaceC13811j val$callbacks) {
            this.f47317a = val$context;
            this.f47318b = val$callbacks;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$b */
    public class RunnableC13803b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$b$a */
        public class a implements Comparator<Group> {
            public a() {
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Group group1, Group group2) {
                return group1.getOrder() - group2.getOrder();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$b$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Group val$finalRootFolder;

            public b(final Group val$finalRootFolder) {
                this.val$finalRootFolder = val$finalRootFolder;
            }

            @Override // java.lang.Runnable
            public void run() {
                LoadMode loadMode;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$finalRootFolder != null) {
                    if (GroupManager.this.m53121P() == null || GroupManager.this.m53121P().getList().isEmpty()) {
                        Group unused = GroupManager.f47303l = this.val$finalRootFolder;
                    }
                    GroupManager.this.m53152r();
                    for (AbstractC14121r abstractC14121r : GroupManager.this.f47311a) {
                        if (abstractC14121r != null) {
                            abstractC14121r.mo53088e(LoadMode.SYNC, "");
                        }
                    }
                }
                if (GroupManager.this.m53121P().getList().isEmpty()) {
                    RunnableC13803b runnableC13803b = RunnableC13803b.this;
                    GroupManager groupManager = GroupManager.this;
                    Context context = runnableC13803b.val$appContext;
                    if (groupManager.m53121P() != null && !GroupManager.this.m53121P().getList().isEmpty()) {
                        loadMode = LoadMode.SYNC;
                    } else {
                        loadMode = LoadMode.LOAD;
                    }
                    groupManager.m53128Y(context, loadMode);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC13803b(final Context val$appContext) {
            this.val$appContext = val$appContext;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            DyInfo dyinfo;
            List<GroupCounts> circle;
            List<FolderCounts> folder;
            ArrayList arrayList;
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM53117L = GroupManager.this.m53117L(this.val$appContext, AccountManager.m97946E().m97969F().getPuid());
            String strM53116K = GroupManager.this.m53116K(this.val$appContext, AccountManager.m97946E().m97969F().getPuid());
            Group groupM53096a0 = null;
            if (!C26117w.m106865q(strM53117L)) {
                Result result = new Result();
                result.setRawData(strM53117L);
                DataParser.parseObject(this.val$appContext, result, GroupRaw.class);
                if (result.getStatus() == 1) {
                    GroupRaw groupRaw = (GroupRaw) result.getData();
                    if (!C26117w.m106865q(strM53116K)) {
                        Result result2 = new Result();
                        result2.setData(strM53116K);
                        DataParser.parseObject(this.val$appContext, result2, GroupRaw.class);
                        if (result2.getStatus() == 1) {
                            dyinfo = ((GroupRaw) result.getData()).getDyinfo();
                        } else {
                            dyinfo = null;
                        }
                        if (dyinfo == null) {
                            dyinfo = groupRaw.getDyinfo();
                        }
                        if (dyinfo != null) {
                            folder = dyinfo.getFolder();
                            circle = dyinfo.getCircle();
                        } else {
                            circle = null;
                            folder = null;
                        }
                        if (groupRaw.getStainfo() != null) {
                            List<Group> circleList = groupRaw.getStainfo().getCircleList();
                            List<Group> folderList = groupRaw.getStainfo().getFolderList();
                            if (circleList != null || folderList != null) {
                                arrayList = new ArrayList();
                                if (circleList != null) {
                                    arrayList.addAll(circleList);
                                }
                                if (folderList != null) {
                                    Iterator<Group> it = folderList.iterator();
                                    while (it.hasNext()) {
                                        it.next().setIsFolder(1);
                                    }
                                    arrayList.addAll(folderList);
                                }
                            } else {
                                arrayList = null;
                            }
                            if (arrayList != null) {
                                groupM53096a0 = GroupManager.m53096a0();
                                GroupManager.this.m53142m(groupM53096a0, arrayList);
                            }
                            if (groupM53096a0 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.add(groupM53096a0);
                                while (arrayDeque.size() != 0) {
                                    Group group = (Group) arrayDeque.poll();
                                    if (group.getList() == null) {
                                        group.setList(new ArrayList());
                                    }
                                    for (Group group2 : group.getList()) {
                                        if (group2.getIsFolder() == 1) {
                                            if (folder != null) {
                                                Iterator<FolderCounts> it2 = folder.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        break;
                                                    }
                                                    FolderCounts next = it2.next();
                                                    if (C26117w.m106852d(group2.getId(), next.getId())) {
                                                        group2.setOrder(next.getOrd());
                                                        it2.remove();
                                                        break;
                                                    }
                                                }
                                            }
                                            arrayDeque.add(group2);
                                        } else if (circle != null) {
                                            Iterator<GroupCounts> it3 = circle.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    GroupCounts next2 = it3.next();
                                                    if (C26117w.m106852d(group2.getId(), next2.getId())) {
                                                        group2.setOrder(next2.getOrd());
                                                        group2.setMem_count(next2.getMc());
                                                        group2.setS_memCount(next2.getS_memcount());
                                                        group2.setShowTopicCount(next2.getShowTopicCount());
                                                        group2.setShowMemberCount(next2.getShowMemberCount());
                                                        group2.setTopic_Count(next2.getTc());
                                                        group2.setS_topicCount(next2.getS_topiccount());
                                                        it3.remove();
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.addAll(group.getList());
                                    Group[] groupArr = (Group[]) arrayList2.toArray(new Group[arrayList2.size()]);
                                    arrayList2.clear();
                                    Arrays.sort(groupArr, new a());
                                    Collections.addAll(arrayList2, groupArr);
                                    group.setList(arrayList2);
                                }
                            }
                        }
                    }
                }
            }
            GroupManager.f47300i.post(new b(groupM53096a0));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$c */
    public class C13804c implements Comparator<Group> {
        public C13804c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Group group, Group group2) {
            return Integer.compare(group.getOrder(), group2.getOrder());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$d */
    public class RunnableC13805d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13805d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (GroupManager.this.f47316f != null) {
                GroupManager.this.f47316f.onRefresh();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$e */
    public class RunnableC13806e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ InterfaceC13816o val$operationCallback;
        final /* synthetic */ boolean val$refreshDynamic;

        public RunnableC13806e(final InterfaceC13816o val$operationCallback, final boolean val$refreshDynamic) {
            this.val$operationCallback = val$operationCallback;
            this.val$refreshDynamic = val$refreshDynamic;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC13816o interfaceC13816o = this.val$operationCallback;
            if (interfaceC13816o != null) {
                interfaceC13816o.mo53082y7(this.val$refreshDynamic);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$f */
    public class RunnableC13807f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Group val$item;

        public RunnableC13807f(final Group val$item) {
            this.val$item = val$item;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Group groupM53157v = GroupManager.this.m53157v(this.val$item.getId());
            if (groupM53157v != null) {
                Iterator<Group> it = groupM53157v.getParent().getList().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (C26117w.m106852d(it.next().getId(), groupM53157v.getId())) {
                        it.remove();
                        break;
                    }
                }
            }
            GroupManager.this.m53132d0(true);
            WebViewerUtil.m93623c().m93629h(1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$g */
    public class RunnableC13808g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ String val$groupId;
        final /* synthetic */ long val$lastUpdateTime;

        public RunnableC13808g(final Context val$appContext, final String val$groupId, final long val$lastUpdateTime) {
            this.val$appContext = val$appContext;
            this.val$groupId = val$groupId;
            this.val$lastUpdateTime = val$lastUpdateTime;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C14143e.m54388m(this.val$appContext).m54393k(GroupManager.f47302k.getUid(), this.val$groupId) == null) {
                GroupMessageTip groupMessageTip = new GroupMessageTip();
                groupMessageTip.setUserId(GroupManager.f47302k.getUid());
                groupMessageTip.setGroupId(this.val$groupId);
                groupMessageTip.setLastUpdateTime(this.val$lastUpdateTime);
                C14143e.m54388m(this.val$appContext).m54389g(groupMessageTip);
            } else {
                C14143e.m54388m(this.val$appContext).m54395n(GroupManager.f47302k.getUid(), this.val$groupId, this.val$lastUpdateTime);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$h */
    public class RunnableC13809h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ InterfaceC13813l val$listener;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RunnableC13809h.this.val$listener.onError("");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$h$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ResourceTopicListFragment.TabResource val$tabResource;

            public b(final ResourceTopicListFragment.TabResource val$tabResource) {
                this.val$tabResource = val$tabResource;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$tabResource.getList().size() > 0) {
                    RunnableC13809h.this.val$listener.mo51402a(true);
                } else {
                    RunnableC13809h.this.val$listener.mo51402a(false);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$h$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RunnableC13809h.this.val$listener.onError("");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$h$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RunnableC13809h.this.val$listener.onError("");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC13809h(final String val$apiUrl, final InterfaceC13813l val$listener) {
            this.val$apiUrl = val$apiUrl;
            this.val$listener = val$listener;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                strM135959g = C33627c.m135959g(this.val$apiUrl);
            } catch (Exception e11) {
                e11.printStackTrace();
                strM135959g = null;
            }
            if (C26117w.m106867s(strM135959g)) {
                GroupManager.f47300i.post(new a());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strM135959g);
                if (jSONObject.optInt("result") == 1) {
                    ResourceTopicListFragment.TabResource tabResource = (ResourceTopicListFragment.TabResource) C41243d.m166798a().m107935r(jSONObject.optString("data"), ResourceTopicListFragment.TabResource.class);
                    if (tabResource.getList() != null) {
                        GroupManager.f47300i.post(new b(tabResource));
                    } else {
                        GroupManager.f47300i.post(new c());
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                GroupManager.f47300i.post(new d());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$i */
    public interface InterfaceC13810i {
        /* renamed from: L7 */
        void mo53023L7();

        /* renamed from: R3 */
        void mo53034R3(String groupId);

        /* renamed from: c2 */
        void mo53051c2(long topicId);

        /* renamed from: v4 */
        void mo53078v4(long topicId);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$j */
    public interface InterfaceC13811j {
        /* renamed from: a */
        void mo53164a(boolean result, String message);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$k */
    public static class C13812k {

        /* renamed from: a */
        public boolean f47322a;

        /* renamed from: b */
        public Group f47323b;

        /* renamed from: c */
        public Map<String, Integer> f47324c;

        /* renamed from: d */
        public Map<String, Integer> f47325d;

        /* renamed from: a */
        public Map<String, Integer> m53165a() {
            return this.f47325d;
        }

        /* renamed from: b */
        public Map<String, Integer> m53166b() {
            return this.f47324c;
        }

        /* renamed from: c */
        public Group m53167c() {
            return this.f47323b;
        }

        /* renamed from: d */
        public boolean m53168d() {
            return this.f47322a;
        }

        /* renamed from: e */
        public void m53169e(Map<String, Integer> activeTopicCount) {
            this.f47325d = activeTopicCount;
        }

        /* renamed from: f */
        public void m53170f(Map<String, Integer> newTopicCount) {
            this.f47324c = newTopicCount;
        }

        /* renamed from: g */
        public void m53171g(boolean rawChanged) {
            this.f47322a = rawChanged;
        }

        /* renamed from: h */
        public void m53172h(Group rootFolder) {
            this.f47323b = rootFolder;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$l */
    public interface InterfaceC13813l {
        /* renamed from: a */
        void mo51402a(boolean isResourceGroup);

        void onError(String msg);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$m */
    public class C13814m implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public LoadMode f47326a;

        /* renamed from: b */
        public Account f47327b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$m$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$appContext;
            final /* synthetic */ Result val$result;

            public a(final Context val$appContext, final Result val$result) {
                this.val$appContext = val$appContext;
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C13814m c13814m = C13814m.this;
                GroupManager.this.m53123R(this.val$appContext, this.val$result, c13814m.f47326a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C13814m(LoadMode mode, Account user) {
            this.f47326a = mode;
            this.f47327b = user;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(final Context appContext, boolean loadStatus, final int loaderId, final Result result) throws InterruptedException {
            if (loadStatus) {
                GroupManager.this.m53130b0(this.f47327b, appContext, this.f47326a, result);
            }
            GroupManager.f47300i.post(new a(appContext, result));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$n */
    public interface InterfaceC13815n {
        void onRefresh();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$o */
    public interface InterfaceC13816o {
        /* renamed from: y7 */
        void mo53082y7(boolean refreshDynamic);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupManager$p */
    public interface InterfaceC13817p {
        /* renamed from: a */
        boolean mo53089a(Group dull, Group edge);
    }

    /* renamed from: R */
    public final void m53123R(Context context, Result result, LoadMode mode) {
        this.f47313c = false;
        if (result.getStatus() == 1) {
            f47299h = true;
            C13812k c13812k = (C13812k) result.getData();
            if (c13812k.m53168d()) {
                f47304m.getList().clear();
            }
            f47303l = c13812k.m53167c();
            if (c13812k.m53166b() != null) {
                f47305n.clear();
                f47305n.putAll(c13812k.m53166b());
            }
            if (c13812k.m53165a() != null) {
                f47310s = -1;
            }
            for (AbstractC14121r abstractC14121r : this.f47311a) {
                if (abstractC14121r != null) {
                    abstractC14121r.mo53088e(mode, result.getMessage());
                }
            }
        } else {
            for (AbstractC14121r abstractC14121r2 : this.f47311a) {
                if (abstractC14121r2 != null) {
                    abstractC14121r2.mo53086c(mode, result.getMessage());
                }
            }
        }
        for (AbstractC14121r abstractC14121r3 : this.f47311a) {
            if (abstractC14121r3 != null) {
                abstractC14121r3.mo53085b(mode);
            }
        }
        InterfaceC13815n interfaceC13815n = this.f47316f;
        if (interfaceC13815n != null) {
            interfaceC13815n.onRefresh();
        }
    }

    /* renamed from: y */
    public int m53160y(Group group) {
        return 0;
    }

    /* renamed from: I */
    public static GroupManager m53092I(Context context) {
        if (f47301j == null) {
            synchronized (GroupManager.class) {
                try {
                    if (f47301j == null) {
                        f47301j = new GroupManager();
                    }
                } finally {
                }
            }
        }
        m53093S(context);
        return f47301j;
    }

    /* renamed from: S */
    public static void m53093S(Context context) {
        if (f47303l == null) {
            f47303l = m53096a0();
        }
        if (f47304m == null) {
            f47304m = m53096a0();
        }
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (f47302k == null || !C26117w.m106852d(accountM97969F.getUid(), f47302k.getUid())) {
            f47302k = accountM97969F;
            f47303l.setList(new ArrayList());
            f47304m.setList(new ArrayList());
            f47305n.clear();
            f47310s = -1;
            f47299h = false;
        }
    }

    /* renamed from: V */
    public static boolean m53094V() {
        return f47299h;
    }

    /* renamed from: a0 */
    public static Group m53096a0() {
        Group group = new Group();
        group.setIsFolder(1);
        group.setId("0");
        group.setFolderId(0L);
        group.setName(C6759c.m24571b(C8207R.string.note_root));
        group.setList(new ArrayList());
        return group;
    }

    /* renamed from: A */
    public List<Group> m53107A() {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(f47304m);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (group.getList() == null) {
                group.setList(new ArrayList());
            } else {
                for (Group group2 : group.getList()) {
                    if (group2.getIsFolder() == 1) {
                        arrayList.add(group2);
                        arrayDeque.add(group2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: B */
    public List<Group> m53108B() {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(f47304m);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (group.getList() == null) {
                group.setList(new ArrayList());
            } else {
                for (Group group2 : group.getList()) {
                    if (group2.getIsFolder() == 1) {
                        arrayDeque.add(group2);
                    } else {
                        arrayList.add(group2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: C */
    public List<Group> m53109C() {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(f47304m);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (group.getList() == null) {
                group.setList(new ArrayList());
            } else {
                for (Group group2 : group.getList()) {
                    arrayList.add(group2);
                    if (group2.getIsFolder() == 1) {
                        arrayDeque.add(group2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: D */
    public List<Group> m53110D() {
        return m53111E(f47303l);
    }

    /* renamed from: E */
    public List<Group> m53111E(Group parentFolder) {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(parentFolder);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (group.getList() == null) {
                group.setList(new ArrayList());
            } else {
                for (Group group2 : group.getList()) {
                    if (group2.getIsFolder() == 1) {
                        arrayDeque.add(group2);
                    } else {
                        arrayList.add(group2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: F */
    public List<Group> m53112F() {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(f47303l);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (group.getList() == null) {
                group.setList(new ArrayList());
            } else {
                for (Group group2 : group.getList()) {
                    arrayList.add(group2);
                    if (group2.getIsFolder() == 1) {
                        arrayDeque.add(group2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: G */
    public Group m53113G() {
        return f47304m;
    }

    /* renamed from: H */
    public int m53114H(Group folder) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(folder);
        int i11 = 0;
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (group.getList() == null) {
                group.setList(new ArrayList());
            }
            for (Group group2 : group.getList()) {
                if (group2.getIsFolder() == 1) {
                    arrayDeque.add(group2);
                } else {
                    i11++;
                }
            }
        }
        return i11;
    }

    /* renamed from: N */
    public int m53119N(String groupId) {
        Integer num = f47305n.get(groupId);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: O */
    public final int m53120O(Group folder) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(folder);
        int iIntValue = 0;
        while (arrayDeque.size() != 0) {
            for (Group group : ((Group) arrayDeque.poll()).getList()) {
                if (group.getIsFolder() == 1) {
                    arrayDeque.add(group);
                } else if (group.getIsFolder() == 0) {
                    Integer num = f47305n.get(group.getId());
                    if (num == null) {
                        num = 0;
                    }
                    iIntValue += num.intValue();
                }
            }
        }
        return iIntValue;
    }

    /* renamed from: P */
    public Group m53121P() {
        return f47303l;
    }

    /* renamed from: T */
    public boolean m53124T(String groupId) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(f47303l);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (group.getList() != null) {
                for (Group group2 : group.getList()) {
                    if (group2.getIsFolder() == 1) {
                        arrayDeque.add(group2);
                    } else if (C26117w.m106852d(group2.getId(), groupId)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: U */
    public boolean m53125U() {
        return this.f47313c;
    }

    /* renamed from: W */
    public void m53126W() {
        for (InterfaceC13810i interfaceC13810i : this.f47315e) {
            if (interfaceC13810i != null) {
                interfaceC13810i.mo53023L7();
            }
        }
    }

    /* renamed from: b0 */
    public final void m53130b0(Account user, Context context, LoadMode mode, Result result) throws InterruptedException {
        List<GroupCounts> circle;
        List<FolderCounts> folder;
        String sign;
        List<Group> arrayList;
        Group groupM53121P;
        boolean z11;
        DataParser.parseObject(context, result, GroupRaw.class);
        int i11 = 1;
        if (result.getStatus() == 1) {
            GroupRaw groupRaw = (GroupRaw) result.getData();
            DyInfo dyinfo = groupRaw.getDyinfo();
            HashMap map = null;
            if (dyinfo != null) {
                folder = dyinfo.getFolder();
                circle = dyinfo.getCircle();
            } else {
                circle = null;
                folder = null;
            }
            if (groupRaw.getStainfo() != null) {
                sign = groupRaw.getStainfo().getSign();
                Collection<? extends Group> circleList = groupRaw.getStainfo().getCircleList();
                List<Group> folderList = groupRaw.getStainfo().getFolderList();
                if (circleList == null && folderList == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList<>();
                    if (circleList != null) {
                        arrayList.addAll(circleList);
                    }
                    if (folderList != null) {
                        Iterator<Group> it = folderList.iterator();
                        while (it.hasNext()) {
                            it.next().setIsFolder(1);
                        }
                        arrayList.addAll(folderList);
                    }
                }
            } else {
                sign = null;
                arrayList = null;
            }
            m53139k0(context, user.getPuid(), sign);
            if (arrayList == null && folder == null && circle == null) {
                arrayList = new ArrayList<>();
                m53137i0(context, user.getPuid(), null);
            }
            if (arrayList != null) {
                for (Group group : arrayList) {
                    if (group.getIsFolder() == 0 && !C14143e.m54388m(context).m54392j(user.getUid(), group.getId())) {
                        GroupMessageTip groupMessageTip = new GroupMessageTip();
                        groupMessageTip.setUserId(user.getUid());
                        groupMessageTip.setGroupId(group.getId());
                        groupMessageTip.setGroupBBSId(group.getBbsid());
                        groupMessageTip.setLastUpdateTime(System.currentTimeMillis());
                        C14143e.m54388m(context).m54389g(groupMessageTip);
                    }
                }
                groupM53121P = m53096a0();
                m53142m(groupM53121P, arrayList);
                m53138j0(context, user.getPuid(), result.getRawData());
                z11 = true;
            } else {
                groupM53121P = m53121P();
                m53137i0(context, user.getPuid(), result.getRawData());
                z11 = false;
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(groupM53121P);
            HashMap map2 = null;
            while (arrayDeque.size() != 0) {
                Group group2 = (Group) arrayDeque.poll();
                if (group2.getList() == null) {
                    group2.setList(new ArrayList());
                }
                for (Group group3 : group2.getList()) {
                    if (group3.getIsFolder() == i11) {
                        if (folder != null) {
                            Iterator<FolderCounts> it2 = folder.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                FolderCounts next = it2.next();
                                if (C26117w.m106852d(group3.getId(), next.getId())) {
                                    group3.setOrder(next.getOrd());
                                    it2.remove();
                                    break;
                                }
                            }
                        }
                        arrayDeque.add(group3);
                    } else if (circle != null) {
                        if (map == null) {
                            map = new HashMap();
                        }
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        Iterator<GroupCounts> it3 = circle.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                GroupCounts next2 = it3.next();
                                if (C26117w.m106852d(group3.getId(), next2.getId())) {
                                    group3.setOrder(next2.getOrd());
                                    group3.setMem_count(next2.getMc());
                                    group3.setS_memCount(next2.getS_memcount());
                                    group3.setShowTopicCount(next2.getShowTopicCount());
                                    group3.setShowMemberCount(next2.getShowMemberCount());
                                    group3.setTopic_Count(next2.getTc());
                                    group3.setS_topicCount(next2.getS_topiccount());
                                    map.put(group3.getId(), Integer.valueOf(next2.getTnc()));
                                    map2.put(group3.getId(), Integer.valueOf(next2.getRnc()));
                                    it3.remove();
                                    break;
                                }
                            }
                        }
                    }
                    i11 = 1;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(group2.getList());
                Collections.sort(arrayList2, this.f47314d);
                group2.setList(arrayList2);
                i11 = 1;
            }
            C13812k c13812k = new C13812k();
            c13812k.m53171g(z11);
            c13812k.m53172h(groupM53121P);
            c13812k.m53170f(map);
            c13812k.m53169e(map2);
            result.setData(c13812k);
        }
    }

    /* renamed from: c0 */
    public void m53131c0(long topicId) {
        for (InterfaceC13810i interfaceC13810i : this.f47315e) {
            if (interfaceC13810i != null) {
                interfaceC13810i.mo53051c2(topicId);
            }
        }
    }

    /* renamed from: d0 */
    public void m53132d0(final boolean refreshDynamic) {
        f47300i.post(new RunnableC13805d());
        Iterator<InterfaceC13816o> it = this.f47312b.iterator();
        while (it.hasNext()) {
            f47300i.post(new RunnableC13806e(it.next(), refreshDynamic));
        }
    }

    /* renamed from: e0 */
    public void m53133e0(InterfaceC13810i callbacks) {
        this.f47315e.remove(callbacks);
    }

    /* renamed from: f0 */
    public void m53134f0(String groupId) {
        for (InterfaceC13810i interfaceC13810i : this.f47315e) {
            if (interfaceC13810i != null) {
                interfaceC13810i.mo53034R3(groupId);
            }
        }
    }

    /* renamed from: g0 */
    public void m53135g0(AbstractC14121r callbacks) {
        this.f47311a.remove(callbacks);
    }

    /* renamed from: h0 */
    public void m53136h0(InterfaceC13816o callback) {
        this.f47312b.remove(callback);
    }

    /* renamed from: l */
    public void m53140l(AbstractC14121r callbacks) {
        this.f47311a.add(callbacks);
    }

    /* renamed from: l0 */
    public void m53141l0(InterfaceC13810i callbacks) {
        this.f47315e.add(callbacks);
    }

    /* renamed from: m */
    public final void m53142m(Group parent, List<Group> groupList) {
        ArrayList arrayList = new ArrayList();
        for (Group group : groupList) {
            if (C26117w.m106852d(parent.getId(), group.getFolderId() + "")) {
                group.setParent(parent);
                arrayList.add(group);
            }
        }
        groupList.removeAll(arrayList);
        parent.setList(arrayList);
        for (Group group2 : arrayList) {
            if (group2.getIsFolder() == 1) {
                m53142m(group2, groupList);
            }
        }
    }

    /* renamed from: m0 */
    public void m53143m0(InterfaceC13815n onRefreshHomePageRedCount) {
        this.f47316f = onRefreshHomePageRedCount;
    }

    /* renamed from: n */
    public void m53144n(long topicId) {
        for (InterfaceC13810i interfaceC13810i : this.f47315e) {
            if (interfaceC13810i != null) {
                interfaceC13810i.mo53078v4(topicId);
            }
        }
    }

    /* renamed from: n0 */
    public void m53145n0(InterfaceC13816o callback) {
        this.f47312b.add(callback);
    }

    /* renamed from: o0 */
    public final String m53147o0(String puid) {
        return puid + "_" + f47306o;
    }

    /* renamed from: p0 */
    public void m53149p0(Context context) {
        if (f47303l.getList() == null || f47303l.getList().isEmpty()) {
            m53128Y(context, LoadMode.LOAD);
        } else {
            m53128Y(context, LoadMode.SYNC);
        }
    }

    /* renamed from: r */
    public void m53152r() {
        Iterator<AbstractC14121r> it = this.f47311a.iterator();
        while (it.hasNext()) {
            AbstractC14121r next = it.next();
            if (next == null || !next.m54258a()) {
                it.remove();
            }
        }
    }

    /* renamed from: r0 */
    public void m53153r0(final Context context, final Group item, final InterfaceC13817p callback) {
        Group groupM53157v;
        if (callback == null || (groupM53157v = m53157v(item.getId())) == null || !callback.mo53089a(groupM53157v, item)) {
            return;
        }
        m53132d0(true);
    }

    /* renamed from: t */
    public void m53155t(final Context context, final Group item) {
        new Thread(new RunnableC13807f(item)).start();
    }

    /* renamed from: u */
    public Group m53156u(String id2) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(f47304m);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (C26117w.m106852d(group.getId(), id2)) {
                return group;
            }
            if (group.getList() == null) {
                group.setList(new ArrayList());
            } else {
                for (Group group2 : group.getList()) {
                    if (C26117w.m106852d(group2.getId(), id2)) {
                        return group2;
                    }
                    if (group2.getIsFolder() == 1) {
                        arrayDeque.add(group2);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: v */
    public Group m53157v(String id2) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(f47303l);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (C26117w.m106852d(group.getId(), id2)) {
                return group;
            }
            if (group.getList() == null) {
                group.setList(new ArrayList());
            } else {
                for (Group group2 : group.getList()) {
                    if (C26117w.m106852d(group2.getId(), id2)) {
                        return group2;
                    }
                    if (group2.getIsFolder() == 1) {
                        arrayDeque.add(group2);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: w */
    public void m53158w(Group root) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(root);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (group.getList() == null) {
                group.setList(new ArrayList());
            } else {
                for (Group group2 : group.getList()) {
                    group2.setParent(group);
                    if (group2.getIsFolder() == 1) {
                        arrayDeque.add(group2);
                    }
                }
            }
        }
    }

    /* renamed from: z */
    public final int m53161z(Group folder) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(folder);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (group.getList() == null) {
                group.setList(new ArrayList());
            } else {
                for (Group group2 : group.getList()) {
                    if (group2.getIsFolder() == 1) {
                        arrayDeque.add(group2);
                    } else {
                        group2.getIsFolder();
                    }
                }
            }
        }
        return 0;
    }

    /* renamed from: J */
    public long m53115J(Context context, String userId, String groupId) throws Throwable {
        GroupMessageTip groupMessageTipM54393k = C14143e.m54388m(context).m54393k(userId, groupId);
        if (groupMessageTipM54393k == null) {
            return 0L;
        }
        return groupMessageTipM54393k.getLastUpdateTime();
    }

    /* renamed from: K */
    public final String m53116K(Context context, String puid) {
        String string = SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).m133264h().getString(f47308q, null);
        if (string != null) {
            return string;
        }
        return SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).getString(f47308q, null);
    }

    /* renamed from: L */
    public final String m53117L(Context context, String puid) {
        String string = SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).m133264h().getString(f47309r, null);
        if (string != null) {
            return string;
        }
        return SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).getString(f47309r, null);
    }

    /* renamed from: M */
    public int m53118M(Group group) {
        if (group.getIsFolder() == 0) {
            Integer num = f47305n.get(group.getId());
            if (num == null) {
                num = 0;
            }
            return num.intValue();
        }
        return m53120O(group);
    }

    /* renamed from: Q */
    public final String m53122Q(Context context, String puid) {
        String string = SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).m133264h().getString("sign", null);
        if (string != null) {
            return string;
        }
        return SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).getString("sign", null);
    }

    /* renamed from: X */
    public void m53127X(final Context context, final InterfaceC13811j callbacks) {
        DataLoadThread dataLoadThread = new DataLoadThread(context.getApplicationContext(), 0, C21883s.m87355z9(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid(), 100, 0, null));
        dataLoadThread.setOnCompleteListener(new C13802a(context, callbacks));
        if (callbacks != null) {
            callbacks.onStart();
        }
        dataLoadThread.loadData();
    }

    /* renamed from: Y */
    public void m53128Y(Context context, LoadMode mode) {
        String strM53122Q;
        m53152r();
        if (this.f47313c) {
            for (AbstractC14121r abstractC14121r : this.f47311a) {
                if (abstractC14121r != null) {
                    abstractC14121r.mo53087d(mode);
                }
            }
            return;
        }
        this.f47313c = true;
        if (C26119y.m106919e0(context)) {
            this.f47313c = false;
            return;
        }
        for (AbstractC14121r abstractC14121r2 : this.f47311a) {
            if (abstractC14121r2 != null) {
                abstractC14121r2.mo53087d(mode);
            }
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String fid = AccountManager.m97946E().m97969F().getFid();
        if (f47303l.getList().isEmpty()) {
            strM53122Q = null;
        } else {
            strM53122Q = m53122Q(context, AccountManager.m97946E().m97969F().getPuid());
        }
        DataLoadThread dataLoadThread = new DataLoadThread(context.getApplicationContext(), 0, C21883s.m86620B9(puid, fid, 100, strM53122Q));
        dataLoadThread.setOnCompleteListener(new C13814m(mode, AccountManager.m97946E().m97969F()));
        dataLoadThread.loadData();
    }

    /* renamed from: Z */
    public void m53129Z(Context context) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        new Thread(new RunnableC13803b(context.getApplicationContext())).start();
    }

    /* renamed from: i0 */
    public final void m53137i0(Context context, String puid, String listOrderJson) {
        SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).m133264h().edit().putString(f47308q, listOrderJson).apply();
        SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).edit().remove(f47308q).apply();
    }

    /* renamed from: j0 */
    public final void m53138j0(Context context, String puid, String listRawJson) {
        SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).edit().remove(f47308q).apply();
        SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).m133264h().edit().remove(f47308q).apply();
        SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).m133264h().edit().putString(f47309r, listRawJson).apply();
        SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).edit().remove(f47309r).apply();
    }

    /* renamed from: k0 */
    public final void m53139k0(Context context, String puid, String sign) {
        SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).m133264h().edit().putString("sign", sign).apply();
        SharedPreferencesC32779b.m133260k(context, m53147o0(puid)).edit().remove("sign").apply();
    }

    /* renamed from: o */
    public void m53146o(Group group, final InterfaceC13813l listener) {
        String strM86755K9 = C21883s.m86755K9(1, group.getId(), -1L, 0);
        if (listener != null) {
            listener.onError("");
        } else {
            listener.onStart();
            new Thread(new RunnableC13809h(strM86755K9, listener)).start();
        }
    }

    /* renamed from: p */
    public void m53148p() {
        f47303l = m53096a0();
        f47304m = m53096a0();
        f47305n.clear();
        f47310s = -1;
        f47302k = null;
        for (InterfaceC13816o interfaceC13816o : this.f47312b) {
            if (interfaceC13816o != null) {
                interfaceC13816o.mo53082y7(true);
            }
        }
    }

    /* renamed from: q */
    public void m53150q(String groupId) {
        if (C26117w.m106865q(groupId)) {
            return;
        }
        m53132d0(false);
    }

    /* renamed from: q0 */
    public void m53151q0(final Context context, final String groupId, final long lastUpdateTime) {
        new Thread(new RunnableC13808g(context.getApplicationContext(), groupId, lastUpdateTime)).start();
    }

    /* renamed from: s */
    public void m53154s(String groupId) {
        if (C26117w.m106865q(groupId)) {
            return;
        }
        f47305n.put(groupId, 0);
        m53132d0(false);
    }

    /* renamed from: x */
    public int m53159x(Context context) {
        if (AccountManager.m97946E().m98012c0()) {
            return 0;
        }
        int i11 = f47310s;
        if (i11 >= 0) {
            return i11;
        }
        return m53161z(f47303l);
    }
}
