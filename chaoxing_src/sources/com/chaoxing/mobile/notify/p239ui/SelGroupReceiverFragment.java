package com.chaoxing.mobile.notify.p239ui;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.chat.p217ui.CreateChatOrAddMemberActivity;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.C14185m;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.C14124u;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.C24469e0;
import com.chaoxing.study.contacts.p267ui.GroupMemberFragment;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import hk.C33665n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p578fh.C33064b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SelGroupReceiverFragment extends BaseSearchFragment implements View.OnClickListener, C24469e0.b {

    /* renamed from: U */
    public static final int f71315U = 65281;

    /* renamed from: V */
    public static final int f71316V = 15;

    /* renamed from: W */
    public static final int f71317W = 2;

    /* renamed from: X */
    public static final int f71318X = 1;

    /* renamed from: Y */
    public static final int f71319Y = 17;

    /* renamed from: Z */
    public static final int f71320Z = 5;

    /* renamed from: a0 */
    public static final int f71321a0 = 6;

    /* renamed from: b0 */
    public static final int f71322b0 = 11;

    /* renamed from: C */
    public int f71325C;

    /* renamed from: D */
    public int f71326D;

    /* renamed from: E */
    public int f71327E;

    /* renamed from: J */
    public LoaderManager f71332J;

    /* renamed from: K */
    public FragmentActivity f71333K;

    /* renamed from: L */
    public int f71334L;

    /* renamed from: M */
    public String f71335M;

    /* renamed from: N */
    public String f71336N;

    /* renamed from: O */
    public int f71337O;

    /* renamed from: P */
    public NoticeViewModel f71338P;

    /* renamed from: Q */
    public boolean f71339Q;

    /* renamed from: h */
    public PullToRefreshAndLoadListView f71343h;

    /* renamed from: i */
    public View f71344i;

    /* renamed from: l */
    public Group f71347l;

    /* renamed from: m */
    public C14124u f71348m;

    /* renamed from: n */
    public ImageView f71349n;

    /* renamed from: o */
    public View f71350o;

    /* renamed from: p */
    public View f71351p;

    /* renamed from: q */
    public TextView f71352q;

    /* renamed from: s */
    public InputMethodManager f71354s;

    /* renamed from: u */
    public TextView f71356u;

    /* renamed from: v */
    public View f71357v;

    /* renamed from: w */
    public Button f71358w;

    /* renamed from: x */
    public Button f71359x;

    /* renamed from: y */
    public NoDataTipView f71360y;

    /* renamed from: j */
    public ArrayList<Group> f71345j = new ArrayList<>();

    /* renamed from: k */
    public ArrayList<Group> f71346k = new ArrayList<>();

    /* renamed from: r */
    public String f71353r = "";

    /* renamed from: t */
    public boolean f71355t = true;

    /* renamed from: z */
    public boolean f71361z = false;

    /* renamed from: A */
    public boolean f71323A = false;

    /* renamed from: B */
    public boolean f71324B = false;

    /* renamed from: F */
    public ArrayList<ContactPersonInfo> f71328F = new ArrayList<>();

    /* renamed from: G */
    public ArrayList<Group> f71329G = new ArrayList<>();

    /* renamed from: H */
    public ArrayList<Group> f71330H = new ArrayList<>();

    /* renamed from: I */
    public String f71331I = "";

    /* renamed from: R */
    public boolean f71340R = false;

    /* renamed from: S */
    public C14185m f71341S = new C19475b();

    /* renamed from: T */
    public C14124u.d f71342T = new C19479f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$a */
    public class C19474a implements AdapterView.OnItemClickListener {
        public C19474a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            Group group = (Group) parent.getItemAtPosition(position);
            if (group == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (group.getIsFolder() == 1) {
                SelGroupReceiverFragment.this.m76816K9(group);
                EventBus.getDefault().post(new C33064b(SelGroupReceiverFragment.this.getContext()));
            } else if (!SelGroupReceiverFragment.this.f71361z || ((!SelGroupReceiverFragment.this.f71324B && (SelGroupReceiverFragment.this.f71323A || !SelGroupReceiverFragment.this.m76788M9(group))) || SelGroupReceiverFragment.this.f71336N.equals("contrast"))) {
                SelGroupReceiverFragment.this.m76787L9(group);
            } else {
                SelGroupReceiverFragment.this.mo76813G7(group);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$b */
    public class C19475b extends C14185m {
        public C19475b() {
        }

        @Override // com.chaoxing.mobile.group.C14185m
        /* renamed from: e */
        public void mo54799e(Group groupInfo) {
            SelGroupReceiverFragment.this.m76790O9(groupInfo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$c */
    public class C19476c implements Observer<C32518b<TDataList<Group>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SelGroupReceiverFragment.this.f71343h.m107074y();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$c$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SelGroupReceiverFragment.this.f71343h.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19476c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<Group>> tDataListApiResponse) {
            if (tDataListApiResponse.m132376g()) {
                if (!C26119y.m106919e0(SelGroupReceiverFragment.this.f71333K)) {
                    SelGroupReceiverFragment.this.f71344i.setVisibility(8);
                    if (SelGroupReceiverFragment.this.f71343h.m107122f()) {
                        SelGroupReceiverFragment.this.f71343h.m107125i();
                    }
                    TDataList<Group> tDataList = tDataListApiResponse.f125855c;
                    if (tDataList != null) {
                        if (tDataList.getResult() == 1) {
                            List<Group> list = tDataList.getData().getList();
                            SelGroupReceiverFragment.this.f71346k.clear();
                            if (list != null) {
                                SelGroupReceiverFragment.this.f71346k.addAll(list);
                            }
                            if (SelGroupReceiverFragment.this.f71346k.isEmpty()) {
                                SelGroupReceiverFragment.this.f71360y.setVisibility(0);
                                SelGroupReceiverFragment.this.f71343h.postDelayed(new a(), 500L);
                            } else {
                                SelGroupReceiverFragment.this.f71360y.setVisibility(8);
                                SelGroupReceiverFragment.this.f71343h.postDelayed(new b(), 500L);
                            }
                            SelGroupReceiverFragment.this.f71348m.notifyDataSetChanged();
                            return;
                        }
                        SelGroupReceiverFragment.this.f71350o.setVisibility(0);
                        String errorMsg = tDataList.getErrorMsg();
                        if (C26117w.m106865q(errorMsg)) {
                            errorMsg = "数据加载失败";
                        }
                        C6518a.m23606k(SelGroupReceiverFragment.this.f71333K, errorMsg).m23623s();
                        return;
                    }
                    return;
                }
                return;
            }
            if (tDataListApiResponse.m132373d()) {
                SelGroupReceiverFragment.this.f71344i.setVisibility(8);
                if (SelGroupReceiverFragment.this.f71343h.m107122f()) {
                    SelGroupReceiverFragment.this.f71343h.m107125i();
                }
                if (tDataListApiResponse.f125856d != null) {
                    C6518a.m23606k(SelGroupReceiverFragment.this.f71333K, tDataListApiResponse.f125856d.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$d */
    public class C19477d implements GroupManager.InterfaceC13811j {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SelGroupReceiverFragment.this.f71343h.m107074y();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$d$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SelGroupReceiverFragment.this.f71343h.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19477d() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        /* renamed from: a */
        public void mo53164a(boolean result, String message) {
            SelGroupReceiverFragment.this.f71344i.setVisibility(8);
            if (SelGroupReceiverFragment.this.f71343h.m107122f()) {
                SelGroupReceiverFragment.this.f71343h.m107125i();
            }
            if (!result) {
                SelGroupReceiverFragment.this.f71350o.setVisibility(0);
                if (TextUtils.isEmpty(message)) {
                    message = "数据加载失败";
                }
                C6518a.m23606k(SelGroupReceiverFragment.this.f71333K, message).m23623s();
                return;
            }
            List<Group> listM53109C = GroupManager.m53092I(SelGroupReceiverFragment.this.getActivity()).m53109C();
            if (SelGroupReceiverFragment.this.f71346k != null && SelGroupReceiverFragment.this.f71346k.size() > 0) {
                SelGroupReceiverFragment.this.f71346k.clear();
            }
            if (listM53109C != null && listM53109C.size() > 0) {
                if (TextUtils.isEmpty(SelGroupReceiverFragment.this.f71331I)) {
                    SelGroupReceiverFragment.this.f71346k.addAll(listM53109C);
                } else {
                    for (int i11 = 0; i11 < listM53109C.size(); i11++) {
                        String id2 = listM53109C.get(i11).getId();
                        if (listM53109C.get(i11).getIsFolder() == 1) {
                            SelGroupReceiverFragment.this.f71346k.add(listM53109C.get(i11));
                        } else if (!id2.equals(SelGroupReceiverFragment.this.f71331I)) {
                            SelGroupReceiverFragment.this.f71346k.add(listM53109C.get(i11));
                        }
                    }
                }
            }
            if (SelGroupReceiverFragment.this.f71346k.isEmpty()) {
                SelGroupReceiverFragment.this.f71360y.setVisibility(0);
                SelGroupReceiverFragment.this.f71343h.postDelayed(new a(), 500L);
            } else {
                SelGroupReceiverFragment.this.f71360y.setVisibility(8);
                SelGroupReceiverFragment.this.f71343h.postDelayed(new b(), 500L);
            }
            SelGroupReceiverFragment.this.f71348m.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        public void onStart() {
            SelGroupReceiverFragment.this.f71350o.setVisibility(8);
            SelGroupReceiverFragment.this.f71344i.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$e */
    public class C19478e implements GroupManager.InterfaceC13811j {
        public C19478e() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        /* renamed from: a */
        public void mo53164a(boolean result, String message) {
            SelGroupReceiverFragment.this.f71344i.setVisibility(8);
            if (SelGroupReceiverFragment.this.f71343h.m107122f()) {
                SelGroupReceiverFragment.this.f71343h.m107125i();
            }
            if (result) {
                SelGroupReceiverFragment.this.m76796W9(GroupManager.m53092I(SelGroupReceiverFragment.this.getActivity()).m53109C());
            }
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        public void onStart() {
            SelGroupReceiverFragment.this.f71350o.setVisibility(8);
            SelGroupReceiverFragment.this.f71344i.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$f */
    public class C19479f implements C14124u.d {
        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: c */
        public boolean mo53232c(Group item) {
            return false;
        }

        public C19479f() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: E */
        public void mo53229E(Group item, boolean checked) {
            SelGroupReceiverFragment.this.mo76813G7(item);
        }

        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: a */
        public boolean mo53230a(Group item) {
            if (SelGroupReceiverFragment.this.f71329G == null && SelGroupReceiverFragment.this.f71329G.isEmpty()) {
                return false;
            }
            for (int i11 = 0; i11 < SelGroupReceiverFragment.this.f71329G.size(); i11++) {
                Group group = (Group) SelGroupReceiverFragment.this.f71329G.get(i11);
                if (item != null && C26117w.m106852d(group.getId(), item.getId())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: b */
        public int mo53231b() {
            return !SelGroupReceiverFragment.this.f71361z ? 1 : 0;
        }

        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: z */
        public boolean mo53233z(Group item) {
            if (SelGroupReceiverFragment.this.f71330H == null) {
                return false;
            }
            for (int i11 = 0; i11 < SelGroupReceiverFragment.this.f71330H.size(); i11++) {
                if (C26117w.m106852d(((Group) SelGroupReceiverFragment.this.f71330H.get(i11)).getId(), item.getId())) {
                    return true;
                }
            }
            return SelGroupReceiverFragment.this.f71330H.contains(item);
        }

        @Override // com.chaoxing.mobile.group.branch.C14124u.d
        /* renamed from: D */
        public void mo53228D(Group item) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelGroupReceiverFragment$g */
    public class C19480g implements PullToRefreshListView.InterfaceC26152c {
        public C19480g() {
        }

        public /* synthetic */ C19480g(SelGroupReceiverFragment selGroupReceiverFragment, C19474a c19474a) {
            this();
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            if (C26119y.m106919e0(SelGroupReceiverFragment.this.getActivity()) || !SelGroupReceiverFragment.this.isAdded()) {
                return;
            }
            if (AccountManager.m97946E().m97969F().getFid().equals(C10882d.f36811a) || SelGroupReceiverFragment.this.f71325C != C10883e.f36822F) {
                SelGroupReceiverFragment.this.m76793S9();
            } else {
                SelGroupReceiverFragment.this.m76791P9();
            }
        }
    }

    /* renamed from: H9 */
    public boolean m76814H9() {
        return true;
    }

    /* renamed from: J9 */
    private void m76786J9(Group group) {
        ArrayList<Group> arrayList;
        ArrayList<Group> arrayList2;
        Iterator<Group> it = this.f71329G.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equals(group.getId())) {
                return;
            }
        }
        Iterator<Group> it2 = this.f71330H.iterator();
        while (it2.hasNext()) {
            Group next = it2.next();
            if (next.getId().equals(group.getId())) {
                this.f71330H.remove(next);
                return;
            }
        }
        if (this.f71334L < 0 || (arrayList2 = this.f71330H) == null || arrayList2.size() < this.f71334L) {
            if (this.f71336N.equals("contrast") && (arrayList = this.f71330H) != null && arrayList.size() > 0) {
                this.f71330H.clear();
            }
            this.f71330H.add(group);
            return;
        }
        C6518a.m23606k(this.f71333K, "" + this.f71335M).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public boolean m76788M9(Group group) {
        Iterator<Group> it = this.f71330H.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equals(group.getId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: N9 */
    private void m76789N9() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        selPersonInfo.list_person.addAll(this.f71328F);
        selPersonInfo.list_group.addAll(this.f71330H);
        if (selPersonInfo.getSize() == 0) {
            C6518a.m23606k(getActivity(), "请选择联系人").m23623s();
            return;
        }
        Intent intent = new Intent(this.f71333K, (Class<?>) CreateChatOrAddMemberActivity.class);
        Bundle arguments = getArguments();
        arguments.putParcelable(C33665n.f128666z, selPersonInfo);
        intent.putExtras(arguments);
        startActivityForResult(intent, 15);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m76790O9(Group group) {
        Iterator<Group> it = this.f71346k.iterator();
        while (it.hasNext()) {
            Group next = it.next();
            if (next instanceof Group) {
                Group group2 = next;
                if (group2.getBbsid().equals(group.getBbsid()) && group2.getStatus_join() != group.getStatus_join()) {
                    group2.setStatus_join(group.getStatus_join());
                    group2.setMem_count(group.getMem_count());
                    this.f71348m.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m76791P9() {
        this.f71344i.setVisibility(0);
        this.f71338P.m77478m(100, 0, this.f71353r, 1, 20).observe(this, new C19476c());
    }

    /* renamed from: R9 */
    private void m76792R9(View view) {
        this.f71352q = (TextView) view.findViewById(C8207R.id.tvTitle);
        NoDataTipView noDataTipView = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
        this.f71360y = noDataTipView;
        noDataTipView.setTipText(getString(C8207R.string.has_no_data));
        this.f71360y.m41461a();
        PullToRefreshAndLoadListView pullToRefreshAndLoadListView = (PullToRefreshAndLoadListView) view.findViewById(C8207R.id.listView);
        this.f71343h = pullToRefreshAndLoadListView;
        pullToRefreshAndLoadListView.mo107119c();
        this.f71343h.setOnRefreshListener(new C19480g(this, null));
        this.f71343h.setOnItemClickListener(new C19474a());
        View viewFindViewById = view.findViewById(C8207R.id.pbWait);
        this.f71344i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.ivLoad);
        this.f71349n = imageView;
        imageView.setOnClickListener(this);
        this.f71351p.setOnClickListener(this);
        View viewFindViewById2 = view.findViewById(C8207R.id.rl_selected_member);
        this.f71357v = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_add_member);
        this.f71356u = textView;
        textView.setOnClickListener(this);
        this.f71359x = (Button) view.findViewById(C8207R.id.btnRight);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f71358w = button;
        button.setVisibility(0);
        View viewFindViewById3 = view.findViewById(C8207R.id.viewReload);
        this.f71350o = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        if (this.f27009e) {
            view.findViewById(C8207R.id.f152666top).setVisibility(8);
        }
        if (this.f71361z) {
            this.f71359x.setVisibility(0);
        }
        this.f71358w.setOnClickListener(this);
        this.f71359x.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m76793S9() {
        if (!C26117w.m106867s(this.f71353r)) {
            m76795V9();
        } else {
            if (this.f27009e) {
                return;
            }
            if (this.f71347l != null) {
                m76818T9();
            } else {
                m76794U9();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m76796W9(List<Group> groups) {
        if (C26117w.m106867s(this.f71353r)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (arrayList.size() > 0) {
            arrayList.clear();
        }
        arrayList.addAll(groups);
        ArrayList<Group> arrayList2 = this.f71346k;
        if (arrayList2 != null && arrayList2.size() > 0) {
            this.f71346k.clear();
        }
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Group group = (Group) ((Parcelable) it.next());
                if (group.getName().contains(this.f71353r)) {
                    this.f71346k.add(group);
                }
            }
            this.f71348m.notifyDataSetChanged();
            this.f71343h.m107125i();
            if (!this.f71346k.isEmpty()) {
                this.f71360y.setVisibility(8);
            } else {
                this.f71360y.setTipText(getString(C25727R.string.common_no_search_result));
                this.f71360y.setVisibility(0);
            }
        }
    }

    /* renamed from: Z9 */
    private void m76797Z9() {
        ArrayList<Group> arrayList = this.f71329G;
        if (arrayList == null || arrayList.size() <= 0) {
            mo31676j9(this.f71359x, this.f71330H.size());
        } else if (this.f71340R) {
            mo31676j9(this.f71359x, this.f71330H.size());
        } else {
            mo31676j9(this.f71359x, this.f71330H.size() - this.f71329G.size());
        }
    }

    /* renamed from: I9 */
    public final void m76815I9(Group resultInfo) {
        Iterator<Group> it = this.f71346k.iterator();
        while (it.hasNext()) {
            Group next = it.next();
            if (next instanceof Group) {
                Group group = next;
                if (group.getBbsid().equals(resultInfo.getBbsid()) && !group.getName().equals(resultInfo.getName())) {
                    group.setName(resultInfo.getName());
                    this.f71348m.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    /* renamed from: Q9 */
    public final void m76817Q9() {
        Button button;
        if (this.f27010f == null) {
            this.f71343h.addHeaderView(this.f71351p);
        }
        boolean z11 = this.f71323A;
        if (this.f71326D == C10883e.f36870n0) {
            z11 = true;
        }
        C14124u c14124u = new C14124u(this.f71333K, this.f71346k, GroupManager.m53092I(getActivity()), z11);
        this.f71348m = c14124u;
        c14124u.m54282e(this.f71327E);
        this.f71348m.m54285h(this.f71342T);
        this.f71348m.m54284g(this.f71324B);
        this.f71343h.setAdapter((BaseAdapter) this.f71348m);
        this.f71343h.m107127k();
        if (!this.f71323A || (button = this.f71359x) == null) {
            return;
        }
        button.setVisibility(8);
    }

    /* renamed from: T9 */
    public final void m76818T9() {
        ArrayList<Group> arrayList = this.f71346k;
        if (arrayList != null && arrayList.size() > 0) {
            this.f71346k.clear();
        }
        ArrayList<Group> arrayList2 = this.f71345j;
        if (arrayList2 != null) {
            this.f71346k.addAll(arrayList2);
        }
        this.f71348m.notifyDataSetChanged();
        this.f71343h.m107125i();
        if (!this.f71346k.isEmpty()) {
            this.f71360y.setVisibility(8);
        } else {
            this.f71360y.setTipText(getString(C8207R.string.subjectfolder_no_data));
            this.f71360y.setVisibility(0);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        Intent intent = new Intent();
        intent.putExtras(getArguments());
        this.f71333K.setResult(11, intent);
        this.f71333K.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m76787L9(Group group) {
        Bundle arguments = getArguments();
        arguments.putString("groupId", group.getId());
        arguments.putParcelable("group", group);
        arguments.putString("groupTitle", group.getName());
        arguments.putString("contrastFrom", this.f71336N);
        if (this.f71326D == C10883e.f36872o0) {
            arguments.putBoolean("choiceModel", true);
        } else {
            arguments.putBoolean("choiceModel", this.f71361z);
        }
        arguments.putBoolean("choosePersonisShow", this.f71339Q);
        arguments.putParcelableArrayList("selectedItems", this.f71328F);
        arguments.putParcelableArrayList("selectedGroupItems", this.f71330H);
        arguments.remove("kw");
        C8107h.m31050e(this, GroupMemberFragment.class, arguments, 5);
    }

    /* renamed from: U9 */
    private void m76794U9() {
        GroupManager.m53092I(getActivity()).m53127X(getActivity(), new C19477d());
    }

    /* renamed from: V9 */
    private void m76795V9() {
        List<Group> listM53109C = GroupManager.m53092I(getActivity()).m53109C();
        if (listM53109C != null && listM53109C.size() > 0) {
            m76796W9(listM53109C);
        } else {
            GroupManager.m53092I(getActivity()).m53127X(getActivity(), new C19478e());
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24469e0.b
    /* renamed from: G7 */
    public void mo76813G7(Group group) {
        m76786J9(group);
        this.f71348m.notifyDataSetChanged();
        m76797Z9();
    }

    /* renamed from: K9 */
    public final void m76816K9(Group groupFolder) {
        Bundle arguments = getArguments();
        arguments.putParcelable("groupFolder", groupFolder);
        arguments.putParcelableArrayList("groupList", new ArrayList<>(groupFolder.getList()));
        arguments.putParcelableArrayList("selectedItems", this.f71328F);
        arguments.putParcelableArrayList("selectedGroupItems", this.f71330H);
        arguments.putString("title", groupFolder.getName());
        arguments.remove("kw");
        C8107h.m31050e(this, SelGroupReceiverFragment.class, arguments, 5);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        this.f71353r = keyword;
        m76795V9();
    }

    /* renamed from: X9 */
    public final void m76819X9(int rId) {
        if (isAdded()) {
            C6518a.m23606k(getActivity(), getResources().getString(rId)).m23623s();
        }
    }

    /* renamed from: Y9 */
    public final void m76820Y9(String text) {
        if (isAdded()) {
            C6518a.m23606k(getActivity(), text).m23623s();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C14183l.m54785a().registerObserver(this.f71341S);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281) {
            Bundle bundleExtra = data.getBundleExtra("args");
            if (bundleExtra != null) {
                Group group = (Group) bundleExtra.getParcelable(CreateTopicActivityNew.f51311b1);
                if (group.getStatus_join() == 1) {
                    m76790O9(group);
                }
                if (!C26117w.m106867s(group.getBbsid())) {
                    m76815I9(group);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode != 5 && requestCode != 6) {
            if (requestCode == 15 && resultCode == -1) {
                getActivity().setResult(-1, new Intent());
                getActivity().finish();
                return;
            }
            return;
        }
        if (resultCode == 11 && data != null) {
            ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedGroupItems");
            if (parcelableArrayListExtra != null) {
                this.f71328F.clear();
                this.f71328F.addAll(parcelableArrayListExtra);
                parcelableArrayListExtra.clear();
            }
            if (parcelableArrayListExtra2 != null) {
                this.f71330H.clear();
                this.f71330H.addAll(parcelableArrayListExtra2);
                parcelableArrayListExtra2.clear();
            }
            this.f71348m.notifyDataSetChanged();
            m76797Z9();
            return;
        }
        if (resultCode == -1) {
            getActivity().setResult(-1, data);
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context activity) {
        super.onAttach(activity);
        FragmentActivity activity2 = getActivity();
        this.f71333K = activity2;
        this.f71354s = (InputMethodManager) activity2.getApplicationContext().getSystemService("input_method");
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"StringFormatMatches"})
    public void onClick(View v11) {
        int mem_count;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f71358w) {
            getActivity().onBackPressed();
        } else if (v11.equals(this.f71350o)) {
            this.f71343h.m107127k();
        } else if (v11.equals(this.f71351p)) {
            Intent intent = new Intent(this.f71333K, (Class<?>) SelGroupSearchActivity.class);
            Bundle arguments = getArguments();
            arguments.putParcelableArrayList("selectedGroupItems", this.f71330H);
            arguments.putParcelableArrayList("selectedItems", this.f71328F);
            arguments.putBoolean("choiceModel", this.f71361z);
            if (this.f71323A) {
                arguments.putBoolean("selectedListGroup", true);
            }
            arguments.putInt("selCount", this.f71330H.size() + this.f71328F.size());
            arguments.remove("groupFolder");
            intent.putExtras(arguments);
            startActivityForResult(intent, 6);
            getActivity().overridePendingTransition(R.anim.fade_in, C6447R.anim.cx_empty);
        } else if (v11 == this.f71359x) {
            if (this.f71325C == C10883e.f36857h) {
                m76789N9();
            } else {
                if (this.f71336N.equals("contrast")) {
                    ArrayList<Group> arrayList = this.f71330H;
                    if (arrayList != null && arrayList.size() > 0) {
                        mem_count = this.f71330H.get(0).getMem_count();
                    } else {
                        mem_count = 0;
                    }
                    if (mem_count > this.f71337O) {
                        C6518a.m23606k(getActivity(), getResources().getString(C8207R.string.pcenter_contents_contrasthint, Integer.valueOf(this.f71337O), "小组")).m23623s();
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                }
                Intent intent2 = new Intent();
                ArrayList<Group> arrayList2 = this.f71330H;
                if (arrayList2 != null && this.f71346k != null) {
                    Iterator<Group> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Group next = it.next();
                        Iterator<Group> it2 = this.f71346k.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Parcelable next2 = it2.next();
                                if (next2 instanceof Group) {
                                    Group group = (Group) next2;
                                    if (next.getId().equals(group.getId())) {
                                        next.setName(group.getName());
                                        break;
                                    }
                                } else {
                                    List<Group> list = ((GroupFolder) next2).getList();
                                    if (list != null) {
                                        Iterator<Group> it3 = list.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                Group next3 = it3.next();
                                                if (next.getId().equals(next3.getId())) {
                                                    next.setName(next3.getName());
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                intent2.putParcelableArrayListExtra("selectedGroupItems", this.f71330H);
                intent2.putParcelableArrayListExtra("selectedItems", this.f71328F);
                getActivity().setResult(-1, intent2);
                getActivity().finish();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f71351p = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        View viewInflate = inflater.inflate(C24133R.layout.fragment_sel_groups_receiver, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C14183l.m54785a().unregisterObserver(this.f71341S);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        C14124u c14124u = this.f71348m;
        if (c14124u != null) {
            c14124u.notifyDataSetChanged();
        }
        m76797Z9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.f71332J = getLoaderManager();
        this.f71338P = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        Bundle arguments = getArguments();
        this.f71331I = arguments.getString("choiceGroupId", "");
        this.f71361z = arguments.getBoolean("choiceModel", false);
        this.f71339Q = arguments.getBoolean("choosePersonisShow", false);
        this.f71323A = arguments.getBoolean("onlyChoicePerson", false);
        this.f71324B = arguments.getBoolean("onlyChoiceGroup", false);
        this.f71353r = arguments.getString("kw");
        this.f71325C = arguments.getInt(C10883e.f36843a);
        this.f71326D = arguments.getInt(C10883e.f36845b);
        this.f71327E = arguments.getInt(C10883e.f36847c);
        if (this.f71325C == C10883e.f36859i) {
            this.f71361z = false;
        }
        ArrayList<ContactPersonInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
        ArrayList<Group> parcelableArrayList2 = arguments.getParcelableArrayList("selectedGroupItems");
        this.f71329G = arguments.getParcelableArrayList("fixedSelGroupItems");
        this.f71340R = arguments.getBoolean("isClientChoose", false);
        this.f71347l = (Group) arguments.getParcelable("groupFolder");
        this.f71345j = arguments.getParcelableArrayList("groupList");
        if (parcelableArrayList != null) {
            this.f71328F = parcelableArrayList;
        }
        if (parcelableArrayList2 != null) {
            this.f71330H = parcelableArrayList2;
            if (this.f71329G == null && !this.f71340R) {
                ArrayList<Group> arrayList = new ArrayList<>(parcelableArrayList2);
                this.f71329G = arrayList;
                arguments.putParcelableArrayList("fixedSelGroupItems", arrayList);
            }
        }
        if (this.f71329G == null) {
            ArrayList<Group> arrayList2 = new ArrayList<>();
            this.f71329G = arrayList2;
            arguments.putParcelableArrayList("fixedSelGroupItems", arrayList2);
        }
        this.f71334L = arguments.getInt("selectmaxCount", -1);
        this.f71335M = arguments.getString("selectmaxCountTips", "");
        this.f71336N = arguments.getString("contrastFrom", "");
        this.f71337O = arguments.getInt("maxPerson", 0);
        String string = arguments.getString("title");
        m76792R9(view);
        if (!C26117w.m106867s(string)) {
            this.f71352q.setText(string);
        } else if (this.f71361z) {
            this.f71352q.setText(getString(C8207R.string.pcenter_message_SelectGroup));
        } else {
            this.f71352q.setText("小组");
        }
        m76817Q9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        super.mo927t0();
        if (this.f71325C == C10883e.f36857h) {
            m76789N9();
            return;
        }
        Intent intent = new Intent();
        ArrayList<Group> arrayList = this.f71330H;
        if (arrayList != null && this.f71346k != null) {
            Iterator<Group> it = arrayList.iterator();
            while (it.hasNext()) {
                Group next = it.next();
                Iterator<Group> it2 = this.f71346k.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Parcelable next2 = it2.next();
                        if (next2 instanceof Group) {
                            Group group = (Group) next2;
                            if (next.getId().equals(group.getId())) {
                                next.setName(group.getName());
                                break;
                            }
                        } else {
                            List<Group> list = ((GroupFolder) next2).getList();
                            if (list != null) {
                                Iterator<Group> it3 = list.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        Group next3 = it3.next();
                                        if (next.getId().equals(next3.getId())) {
                                            next.setName(next3.getName());
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        intent.putParcelableArrayListExtra("selectedGroupItems", this.f71330H);
        intent.putParcelableArrayListExtra("selectedItems", this.f71328F);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }
}
