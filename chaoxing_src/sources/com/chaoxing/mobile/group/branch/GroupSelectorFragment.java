package com.chaoxing.mobile.group.branch;

import am.C0163c;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import bm.C2994b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.bean.C7677a;
import com.chaoxing.libhtmleditor.bean.C7678b;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.group.C14198p;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.branch.C14103d;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.branch.C14124u;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.forward.FowordTopicFolderListActivity;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1017vh.C40738a;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupSelectorFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: M */
    public static final int f47333M = 30;

    /* renamed from: N */
    public static final int f47334N = 35209;

    /* renamed from: O */
    public static final int f47335O = 35210;

    /* renamed from: P */
    public static final String f47336P = "selectMode";

    /* renamed from: Q */
    public static boolean f47337Q;

    /* renamed from: A */
    public boolean f47338A;

    /* renamed from: B */
    public View f47339B;

    /* renamed from: C */
    public List<Group> f47340C;

    /* renamed from: D */
    public C7678b<Parcelable> f47341D;

    /* renamed from: E */
    public C7677a<Group> f47342E;

    /* renamed from: H */
    public String f47345H;

    /* renamed from: J */
    public boolean f47347J;

    /* renamed from: L */
    public InterfaceC13828j f47349L;

    /* renamed from: e */
    public int f47350e;

    /* renamed from: f */
    public int f47351f;

    /* renamed from: g */
    public View f47352g;

    /* renamed from: h */
    public Button f47353h;

    /* renamed from: i */
    public TextView f47354i;

    /* renamed from: j */
    public Button f47355j;

    /* renamed from: k */
    public View f47356k;

    /* renamed from: l */
    public ListView f47357l;

    /* renamed from: m */
    public View f47358m;

    /* renamed from: n */
    public View f47359n;

    /* renamed from: o */
    public TextView f47360o;

    /* renamed from: p */
    public int f47361p;

    /* renamed from: q */
    public String f47362q;

    /* renamed from: r */
    public Group f47363r;

    /* renamed from: v */
    public C14124u f47367v;

    /* renamed from: y */
    public Activity f47370y;

    /* renamed from: z */
    public Resource f47371z;

    /* renamed from: s */
    public List<Group> f47364s = new ArrayList();

    /* renamed from: t */
    public List<Topic> f47365t = new ArrayList();

    /* renamed from: u */
    public List<TopicFolder> f47366u = new ArrayList();

    /* renamed from: w */
    public Map<Long, Integer> f47368w = new HashMap();

    /* renamed from: x */
    public List<Group> f47369x = new ArrayList();

    /* renamed from: F */
    public AdapterView.OnItemClickListener f47343F = new C13819a();

    /* renamed from: G */
    public C14124u.d f47344G = new C13820b();

    /* renamed from: I */
    public Handler f47346I = new Handler();

    /* renamed from: K */
    public List<Group> f47348K = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$a */
    public class C13819a implements AdapterView.OnItemClickListener {
        public C13819a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(100L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            Group group = (Group) parent.getItemAtPosition(position);
            if (group.getIsFolder() == 0) {
                GroupSelectorFragment.this.m53225ga(group, view);
            } else if (group.getIsFolder() == 1) {
                GroupSelectorFragment.this.m53192Z9(group, false);
            } else if (group.getIsFolder() == -65409) {
                GroupSelectorFragment.this.m53225ga(group, view);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$b */
    public class C13820b implements C14124u.d {
        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: a */
        public boolean mo53230a(Group item) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: c */
        public boolean mo53232c(Group item) {
            return false;
        }

        public C13820b() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: D */
        public void mo53228D(Group item) {
            GroupSelectorFragment.this.m53191Y9(item);
        }

        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: E */
        public void mo53229E(Group item, boolean checked) {
            if (!checked) {
                GroupSelectorFragment.this.f47369x.remove(item);
                GroupSelectorFragment.this.f47341D.m29045j(item);
            } else {
                if (GroupSelectorFragment.this.f47369x.size() >= GroupSelectorFragment.this.f47351f) {
                    FragmentActivity activity = GroupSelectorFragment.this.getActivity();
                    GroupSelectorFragment groupSelectorFragment = GroupSelectorFragment.this;
                    C6518a.m23606k(activity, groupSelectorFragment.getString(C8207R.string.group_list_select_count, Integer.valueOf(groupSelectorFragment.f47351f))).m23623s();
                    GroupSelectorFragment.this.f47367v.notifyDataSetChanged();
                    return;
                }
                if (GroupSelectorFragment.this.f47369x.size() >= 30) {
                    C6518a.m23606k(GroupSelectorFragment.this.getActivity(), GroupSelectorFragment.this.getString(C8207R.string.group_list_select_count, 30)).m23623s();
                    GroupSelectorFragment.this.f47367v.notifyDataSetChanged();
                    return;
                } else {
                    GroupSelectorFragment.this.f47369x.add(item);
                    GroupSelectorFragment.this.f47341D.m29039c(item);
                }
            }
            GroupSelectorFragment.this.m53196ha();
        }

        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: b */
        public int mo53231b() {
            return GroupSelectorFragment.this.f47350e;
        }

        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: z */
        public boolean mo53233z(Group item) {
            return GroupSelectorFragment.this.f47369x.contains(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$c */
    public class C13821c implements GroupManager.InterfaceC13811j {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$c$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                GroupSelectorFragment.this.m53188V9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C13821c() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        /* renamed from: a */
        public void mo53164a(boolean result, String message) {
            GroupSelectorFragment.this.f47358m.setVisibility(8);
            if (!result) {
                GroupSelectorFragment.this.f47359n.setVisibility(0);
                GroupSelectorFragment.this.f47359n.setOnClickListener(new a());
            } else {
                GroupSelectorFragment groupSelectorFragment = GroupSelectorFragment.this;
                groupSelectorFragment.f47363r = GroupManager.m53092I(groupSelectorFragment.getActivity()).m53113G();
                GroupSelectorFragment groupSelectorFragment2 = GroupSelectorFragment.this;
                groupSelectorFragment2.m53192Z9(groupSelectorFragment2.f47363r, true);
            }
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        public void onStart() {
            GroupSelectorFragment.this.f47359n.setVisibility(8);
            GroupSelectorFragment.this.f47358m.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$d */
    public class C13822d implements GroupManager.InterfaceC13813l {
        public C13822d() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13813l
        /* renamed from: a */
        public void mo51402a(boolean isResourceGroup) {
            if (isResourceGroup) {
                GroupSelectorFragment.this.m53227ja();
            } else {
                GroupSelectorFragment.this.m53220R9();
            }
            GroupSelectorFragment.this.f47339B.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13813l
        public void onError(String msg) {
            GroupSelectorFragment.this.m53220R9();
            GroupSelectorFragment.this.f47339B.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13813l
        public void onStart() {
            GroupSelectorFragment.this.f47339B.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$e */
    public class RunnableC13823e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13823e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C2994b c2994bM4529l = C2994b.m4529l(GroupSelectorFragment.this.f47370y.getApplicationContext());
            C0163c c0163cM4533j = c2994bM4529l.m4533j(2, GroupSelectorFragment.this.f47345H);
            if (c0163cM4533j != null) {
                c0163cM4533j.m920f(c0163cM4533j.m915a() + 1);
                c0163cM4533j.m923i(System.currentTimeMillis());
                c2994bM4529l.m4538p(c0163cM4533j);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(GroupSelectorFragment.this.f47345H);
            c0163c.m924j(2);
            c2994bM4529l.m4536n(c0163c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$f */
    public class C13824f implements C14103d.f {
        public C13824f() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14103d.f
        /* renamed from: a */
        public void mo51393a() {
            GroupSelectorFragment.this.m53219Q9();
        }

        @Override // com.chaoxing.mobile.group.branch.C14103d.f
        /* renamed from: b */
        public void mo51394b() {
            GroupSelectorFragment.this.m53220R9();
        }

        @Override // com.chaoxing.mobile.group.branch.C14103d.f
        public void onDismiss() {
            GroupSelectorFragment.this.f47369x.clear();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$g */
    public class RunnableC13825g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ String val$keyword;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                GroupSelectorFragment.this.f47347J = false;
                GroupSelectorFragment.this.m53195fa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$g$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$results;

            public b(final List val$results) {
                this.val$results = val$results;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                GroupSelectorFragment.this.f47347J = false;
                if (GroupSelectorFragment.this.isAdded()) {
                    GroupSelectorFragment.this.f47360o.setVisibility(8);
                    GroupSelectorFragment.this.f47364s.clear();
                    GroupSelectorFragment.this.f47364s.addAll(this.val$results);
                    GroupSelectorFragment.this.f47367v.notifyDataSetChanged();
                    RunnableC13825g runnableC13825g = RunnableC13825g.this;
                    if (!C26117w.m106852d(runnableC13825g.val$keyword, GroupSelectorFragment.this.f47345H)) {
                        GroupSelectorFragment.this.m53195fa();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC13825g(final Context val$appContext, final String val$keyword) {
            this.val$appContext = val$appContext;
            this.val$keyword = val$keyword;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (GroupSelectorFragment.this.f47348K.isEmpty()) {
                GroupSelectorFragment.this.f47348K.addAll(GroupManager.m53092I(this.val$appContext).m53109C());
            }
            ArrayList arrayList = new ArrayList();
            for (Group group : GroupSelectorFragment.this.f47348K) {
                if (group.getIsFolder() != 1) {
                    if (!C26117w.m106852d(this.val$keyword, GroupSelectorFragment.this.f47345H)) {
                        GroupSelectorFragment.this.f47346I.post(new a());
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    } else if (group.getName().toUpperCase().contains(this.val$keyword.toUpperCase())) {
                        arrayList.add(group);
                    }
                }
            }
            GroupSelectorFragment.this.f47346I.post(new b(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$h */
    public class C13826h implements Comparator<Topic> {
        public C13826h() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Topic a11, Topic b11) {
            return String.valueOf(a11.getId()).compareTo(String.valueOf(b11.getId()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$i */
    public class C13827i implements Comparator<TopicFolder> {
        public C13827i() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TopicFolder a11, TopicFolder b11) {
            return String.valueOf(a11.getId()).compareTo(String.valueOf(b11.getId()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorFragment$j */
    public interface InterfaceC13828j {
        /* renamed from: a */
        void mo53236a(List<Group> selectedList);
    }

    /* renamed from: N9 */
    public final void m53217N9() {
        m53218O9(true);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: K9 */
    private void m53183K9() {
        m53192Z9(this.f47363r.getParent(), true);
    }

    /* renamed from: L9 */
    private boolean m53184L9() {
        Group group = this.f47363r;
        return (group == null || group.getParent() == null) ? false : true;
    }

    /* renamed from: P9 */
    private Group m53185P9() {
        Group group = new Group();
        group.setIsFolder(1);
        group.setId("0");
        group.setFolderId(0L);
        group.setName(getString(C8207R.string.comment_root_folder));
        group.setList(new ArrayList());
        return group;
    }

    /* renamed from: S9 */
    private int m53186S9() {
        Group group;
        Integer num;
        Map<Long, Integer> map = this.f47368w;
        if (map == null || (group = this.f47363r) == null || (num = map.get(Long.valueOf(C14125v.m54288c(group)))) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: U9 */
    private boolean m53187U9() {
        return this.f47361p == 1;
    }

    /* renamed from: W9 */
    private void m53189W9() {
        Group group;
        Map<Long, Integer> map = this.f47368w;
        if (map == null || (group = this.f47363r) == null || this.f47357l == null) {
            return;
        }
        map.put(Long.valueOf(C14125v.m54288c(group)), Integer.valueOf(this.f47357l.getFirstVisiblePosition()));
    }

    /* renamed from: X9 */
    public static GroupSelectorFragment m53190X9(Bundle args) {
        GroupSelectorFragment groupSelectorFragment = new GroupSelectorFragment();
        groupSelectorFragment.setArguments(args);
        return groupSelectorFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m53191Y9(Group folder) {
        int firstVisiblePosition = this.f47357l.getFirstVisiblePosition();
        this.f47363r = folder;
        if (folder.getList() == null) {
            folder.setList(new ArrayList());
        }
        this.f47364s.clear();
        folder.getList();
        this.f47364s.addAll(folder.getList());
        this.f47367v.notifyDataSetChanged();
        if (this.f47364s.isEmpty()) {
            this.f47360o.setVisibility(0);
        } else {
            this.f47360o.setVisibility(8);
        }
        int iM53186S9 = m53186S9();
        if (iM53186S9 != firstVisiblePosition) {
            this.f47357l.setAdapter((ListAdapter) this.f47367v);
            this.f47357l.setSelection(iM53186S9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m53192Z9(Group folder, boolean back) {
        if (folder == null) {
            return;
        }
        if (back) {
            m53194ea();
        } else {
            m53189W9();
        }
        m53191Y9(folder);
    }

    /* renamed from: ca */
    private List<Topic> m53193ca(List<Topic> orderList) {
        TreeSet treeSet = new TreeSet(new C13826h());
        treeSet.addAll(orderList);
        return new ArrayList(treeSet);
    }

    /* renamed from: ea */
    private void m53194ea() {
        Group group;
        Map<Long, Integer> map = this.f47368w;
        if (map == null || (group = this.f47363r) == null) {
            return;
        }
        map.remove(Long.valueOf(C14125v.m54288c(group)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m53195fa() {
        if (this.f47347J) {
            return;
        }
        this.f47347J = true;
        String str = this.f47345H;
        if (C26117w.m106865q(str)) {
            this.f47364s.clear();
            this.f47367v.notifyDataSetChanged();
            this.f47347J = false;
        }
        new Thread(new RunnableC13825g(getActivity().getApplicationContext(), str)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m53196ha() {
        int i11 = this.f47350e;
        if (i11 != 0) {
            if (i11 == 1) {
                this.f47355j.setVisibility(8);
                return;
            }
            return;
        }
        List<Topic> list = this.f47365t;
        if (list != null && list.size() > 0) {
            this.f47365t = m53193ca(this.f47365t);
        }
        List<TopicFolder> list2 = this.f47366u;
        if (list2 != null && list2.size() > 0) {
            this.f47366u = m53224da(this.f47366u);
        }
        boolean z11 = this.f47365t.isEmpty() && this.f47366u.isEmpty();
        if (this.f47369x.isEmpty() && z11) {
            this.f47355j.setEnabled(false);
            this.f47355j.setText(getString(C8207R.string.comment_done));
            this.f47355j.setTextColor(-6710887);
        } else {
            int size = this.f47369x.size() + this.f47365t.size() + this.f47366u.size();
            this.f47355j.setEnabled(true);
            this.f47355j.setText(getString(C8207R.string.comment_done) + "(" + size + ")");
            this.f47355j.setTextColor(-16737793);
        }
        this.f47355j.setVisibility(0);
        InterfaceC13828j interfaceC13828j = this.f47349L;
        if (interfaceC13828j != null) {
            interfaceC13828j.mo53236a(this.f47369x);
        }
    }

    private void initView(View rootView) {
        this.f47352g = rootView.findViewById(C8207R.id.toolbar);
        if (m53187U9()) {
            this.f47352g.setVisibility(8);
        }
        Button button = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f47353h = button;
        button.setOnClickListener(this);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f47354i = textView;
        String str = this.f47362q;
        if (str != null) {
            textView.setText(str);
        } else if (this.f47361p == 2) {
            textView.setText(getString(C8207R.string.menu_group_list_transfer));
        } else {
            textView.setText(getString(C8207R.string.group_message_select));
        }
        Button button2 = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f47355j = button2;
        button2.setOnClickListener(this);
        m53196ha();
        this.f47357l = (ListView) rootView.findViewById(C8207R.id.lv_group);
        if (!m53187U9()) {
            View viewInflate = LayoutInflater.from(getActivity()).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            this.f47356k = viewInflate;
            viewInflate.setOnClickListener(this);
            this.f47357l.addHeaderView(this.f47356k);
        }
        C14124u c14124u = new C14124u(getActivity(), this.f47364s, GroupManager.m53092I(getActivity()));
        this.f47367v = c14124u;
        c14124u.m54285h(this.f47344G);
        this.f47367v.m54284g(this.f47338A);
        this.f47357l.setOnItemClickListener(this.f47343F);
        this.f47357l.setAdapter((ListAdapter) this.f47367v);
        View viewFindViewById = rootView.findViewById(C8207R.id.loading_transparent);
        this.f47358m = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.reload);
        this.f47359n = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView2 = (TextView) rootView.findViewById(C8207R.id.tv_prompt_message);
        this.f47360o = textView2;
        if (this.f47361p == 0) {
            textView2.setText(C8207R.string.folder_empty_tip);
        } else {
            textView2.setText(C8207R.string.find_group_nodata_tip);
        }
        this.f47360o.setVisibility(8);
        View viewFindViewById3 = rootView.findViewById(C8207R.id.loading);
        this.f47339B = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
    }

    /* renamed from: J9 */
    public final void m53214J9() {
        if (C26117w.m106867s(this.f47345H)) {
            return;
        }
        new Thread(new RunnableC13823e()).start();
    }

    /* renamed from: M9 */
    public final void m53215M9() {
        GroupManager.m53092I(this.f47370y).m53146o(this.f47369x.get(0), new C13822d());
    }

    /* renamed from: Q9 */
    public final void m53219Q9() {
        if (this.f47369x.size() == 1) {
            Group group = this.f47369x.get(0);
            Resource resource = this.f47371z;
            if (resource == null) {
                C6518a.m23606k(this.f47370y, "数据源出错!").m23623s();
            } else {
                C14198p.m54843g(this.f47370y, group, resource, f47335O);
            }
        }
    }

    /* renamed from: T9 */
    public int m53221T9() {
        return this.f47350e;
    }

    /* renamed from: aa */
    public final void m53222aa(Group item) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", item);
        Intent intent = new Intent(getContext(), (Class<?>) FowordTopicFolderListActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: ba */
    public final void m53223ba(Context context, Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        bundle.putBoolean("group_choiceModel", this.f47338A);
        if (this.f47338A) {
            bundle.putParcelableArrayList("fixedGroupList", (ArrayList) this.f47369x);
            bundle.putParcelableArrayList("fixedTopicList", (ArrayList) this.f47365t);
            bundle.putParcelableArrayList("fixedTopicFolderList", (ArrayList) this.f47366u);
        }
        C8107h.m31048c(getActivity(), TopicRootListFragment.class, bundle, f47335O);
    }

    /* renamed from: da */
    public final List<TopicFolder> m53224da(List<TopicFolder> orderList) {
        TreeSet treeSet = new TreeSet(new C13827i());
        treeSet.addAll(orderList);
        return new ArrayList(treeSet);
    }

    /* renamed from: ga */
    public final void m53225ga(Group item, View view) {
        if (this.f47369x.size() >= this.f47351f) {
            C6518a.m23606k(getActivity(), getString(C8207R.string.group_list_select_count, Integer.valueOf(this.f47351f))).m23623s();
            return;
        }
        if (this.f47369x.size() >= 30) {
            C6518a.m23606k(getActivity(), getString(C8207R.string.group_list_select_count, 30)).m23623s();
            return;
        }
        if (this.f47350e == 1) {
            this.f47369x.add(item);
            this.f47367v.notifyDataSetChanged();
            m53196ha();
            m53217N9();
            return;
        }
        C14124u.e eVar = (C14124u.e) view.getTag();
        if (this.f47338A) {
            m53223ba(this.f47370y, item);
        } else {
            eVar.f48487b.setChecked(!r5.isChecked());
        }
    }

    /* renamed from: ia */
    public void m53226ia(InterfaceC13828j onSelectedChangedListener) {
        this.f47349L = onSelectedChangedListener;
    }

    /* renamed from: ja */
    public final void m53227ja() {
        C14103d c14103d = new C14103d(this.f47354i, this.f47370y);
        c14103d.m54186b(new C13824f());
        c14103d.m54187c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m53188V9() {
        GroupManager.m53092I(getActivity()).m53127X(getActivity(), new C13821c());
    }

    /* renamed from: N8 */
    public void m53216N8(String keyword) {
        this.f47345H = keyword.trim();
        if (isAdded()) {
            m53195fa();
        }
    }

    /* renamed from: O9 */
    public void m53218O9(boolean commit) {
        if (m53187U9()) {
            C14123t.m54263b().m54275m(this.f47369x);
            if (commit) {
                m53214J9();
                getActivity().setResult(-1);
            } else {
                getActivity().setResult(0);
            }
            getActivity().finish();
            return;
        }
        if (this.f47361p == 2 && this.f47369x.size() == 1 && this.f47371z != null && C13436b.m51763g().m51768f(this.f47371z) && this.f47369x.get(0).getGroupAuth().getAddDataFolder() == 1) {
            m53215M9();
        } else {
            m53220R9();
        }
    }

    /* renamed from: R9 */
    public final void m53220R9() {
        C14123t.a aVarM54272d = C14123t.m54263b().m54272d();
        if (aVarM54272d != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f47369x);
            arrayList.isEmpty();
            List<Topic> list = this.f47365t;
            if (list != null && list.size() > 0) {
                this.f47365t = m53193ca(this.f47365t);
            }
            List<TopicFolder> list2 = this.f47366u;
            if (list2 != null && list2.size() > 0) {
                this.f47366u = m53224da(this.f47366u);
            }
            aVarM54272d.mo34963b(arrayList, this.f47365t, this.f47366u, this.f47340C);
        }
        getActivity().finish();
    }

    @Subscribe
    public void completeForward(C40738a event) {
        getActivity().finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 35209) {
            this.f47369x.clear();
            this.f47369x.addAll(C14123t.m54263b().m54271c());
            C14123t.m54263b().m54270a();
            if (resultCode == -1) {
                m53217N9();
                return;
            }
            f47337Q = true;
            this.f47367v.notifyDataSetChanged();
            m53196ha();
            return;
        }
        if (requestCode == 35210) {
            if (resultCode == -1) {
                getActivity().setResult(-1);
                getActivity().finish();
                return;
            }
            if (resultCode == 1 && data != null && (extras = data.getExtras()) != null) {
                ArrayList parcelableArrayList = extras.getParcelableArrayList("selectGroup");
                this.f47340C = parcelableArrayList;
                if (parcelableArrayList == null) {
                    this.f47340C = new ArrayList();
                }
                ArrayList parcelableArrayList2 = extras.getParcelableArrayList("selectTopicList");
                ArrayList parcelableArrayList3 = extras.getParcelableArrayList("selectTopicFolderList");
                if (parcelableArrayList2 != null && parcelableArrayList2.size() > 0) {
                    List<Topic> list = this.f47365t;
                    if (list != null && list.size() > 0) {
                        this.f47365t.clear();
                    }
                    this.f47365t.addAll(parcelableArrayList2);
                } else {
                    this.f47365t.clear();
                }
                if (parcelableArrayList3 != null && parcelableArrayList3.size() > 0) {
                    List<TopicFolder> list2 = this.f47366u;
                    if (list2 != null && list2.size() > 0) {
                        this.f47366u.clear();
                    }
                    this.f47366u.addAll(parcelableArrayList3);
                } else {
                    this.f47366u.clear();
                }
                m53196ha();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f47370y = activity;
        C7678b<Parcelable> c7678bM29038g = C7678b.m29038g();
        this.f47341D = c7678bM29038g;
        if (c7678bM29038g != null && c7678bM29038g.m29048m() > 0) {
            this.f47341D.m29040d();
        }
        C7677a<Group> c7677aM29013g = C7677a.m29013g();
        this.f47342E = c7677aM29013g;
        if (c7677aM29013g != null && c7677aM29013g.m29023m() > 0) {
            this.f47342E.m29015d();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (m53184L9()) {
            m53183K9();
            return false;
        }
        f47337Q = false;
        getActivity().finish();
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m53217N9();
        } else if (v11.equals(this.f47356k)) {
            C14123t.m54263b().m54275m(this.f47369x);
            Intent intent = new Intent(getActivity(), (Class<?>) GroupSelectorSearchActivity.class);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt("from", 1);
            intent.putExtras(arguments);
            startActivityForResult(intent, f47334N);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        EventBus.getDefault().register(this);
        if (AccountManager.m97946E().m98012c0()) {
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f47350e = arguments.getInt(f47336P, 0);
            this.f47351f = arguments.getInt("maxSelectCount", Integer.MAX_VALUE);
            this.f47361p = arguments.getInt("from", 0);
            this.f47362q = arguments.getString("title", null);
            this.f47371z = (Resource) arguments.getParcelable("resource");
            this.f47338A = arguments.getBoolean("group_choiceModel", false);
        }
        if (m53187U9()) {
            this.f47369x.addAll(C14123t.m54263b().m54271c());
        }
        this.f47363r = GroupManager.m53092I(getActivity()).m53113G();
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_selector2, container, false);
        initView(viewInflate);
        if (!m53187U9()) {
            m53188V9();
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        if (!f47337Q) {
            C14123t.m54263b().m54274l();
        }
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
