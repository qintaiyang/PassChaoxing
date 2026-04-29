package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.bean.GroupAdMapBean;
import com.chaoxing.mobile.group.bean.GroupAdMapList;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import n30.InterfaceC37865b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupHDManagerFragment extends HubFragment implements View.OnClickListener {

    /* renamed from: y */
    public static final String f51598y = "GroupHDManagerFragment";

    /* renamed from: z */
    public static final int f51599z = 1;

    /* renamed from: f */
    public TopicDetailViewModel f51600f;

    /* renamed from: g */
    public CToolbar f51601g;

    /* renamed from: h */
    public SwipeRecyclerView f51602h;

    /* renamed from: i */
    public SwipeRecyclerView f51603i;

    /* renamed from: j */
    public View f51604j;

    /* renamed from: k */
    public ImageView f51605k;

    /* renamed from: l */
    public ImageView f51606l;

    /* renamed from: m */
    public TextView f51607m;

    /* renamed from: n */
    public TextView f51608n;

    /* renamed from: o */
    public GroupAdmapAdapter f51609o;

    /* renamed from: p */
    public GroupAdmapAdapter f51610p;

    /* renamed from: q */
    public String f51611q;

    /* renamed from: r */
    public List<GroupAdMapBean> f51612r = new ArrayList();

    /* renamed from: s */
    public List<GroupAdMapBean> f51613s = new ArrayList();

    /* renamed from: t */
    public InterfaceC37626h f51614t = new InterfaceC37626h() { // from class: com.chaoxing.mobile.group.ui.a0
        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public final void mo23860a(C37624f c37624f, C37624f c37624f2, int i11) {
            GroupHDManagerFragment.m57378r9(this.f55707a, c37624f, c37624f2, i11);
        }
    };

    /* renamed from: u */
    public InterfaceC37626h f51615u = new InterfaceC37626h() { // from class: com.chaoxing.mobile.group.ui.b0
        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public final void mo23860a(C37624f c37624f, C37624f c37624f2, int i11) {
            GroupHDManagerFragment.m57377q9(this.f55745a, c37624f, c37624f2, i11);
        }
    };

    /* renamed from: v */
    public CToolbar.InterfaceC8173c f51616v = new C14841a();

    /* renamed from: w */
    public InterfaceC37623e f51617w = new InterfaceC37623e() { // from class: com.chaoxing.mobile.group.ui.c0
        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public final void mo23861a7(C37625g c37625g, int i11) {
            GroupHDManagerFragment.m57375o9(this.f55766a, c37625g, i11);
        }
    };

    /* renamed from: x */
    public InterfaceC37623e f51618x = new InterfaceC37623e() { // from class: com.chaoxing.mobile.group.ui.d0
        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public final void mo23861a7(C37625g c37625g, int i11) {
            GroupHDManagerFragment.m57376p9(this.f55781a, c37625g, i11);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupHDManagerFragment$a */
    public class C14841a implements CToolbar.InterfaceC8173c {
        public C14841a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == toolbar.getLeftAction()) {
                GroupHDManagerFragment.this.getActivity().onBackPressed();
                return;
            }
            if (view == toolbar.getRightAction()) {
                CharSequence text = toolbar.getRightAction().getText();
                if (text == null || C26117w.m106867s(text.toString())) {
                    GroupHDManagerFragment.this.m57373O9(view);
                } else if (GroupHDManagerFragment.this.f51612r != null && GroupHDManagerFragment.this.f51612r.size() != 0) {
                    GroupHDManagerFragment.this.m57394P9(true);
                    GroupHDManagerFragment.this.m57395Q9();
                } else {
                    C6518a.m23606k(GroupHDManagerFragment.this.getContext(), "当前没有已上线宣传图，不可排序").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupHDManagerFragment$b */
    public class C14842b implements InterfaceC37865b {
        public C14842b() {
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: a */
        public boolean mo27100a(RecyclerView.ViewHolder srcHolder, RecyclerView.ViewHolder targetHolder) {
            int adapterPosition = srcHolder.getAdapterPosition();
            int adapterPosition2 = targetHolder.getAdapterPosition();
            Collections.swap(GroupHDManagerFragment.this.f51612r, adapterPosition, adapterPosition2);
            GroupHDManagerFragment.this.f51609o.notifyItemMoved(adapterPosition, adapterPosition2);
            return true;
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: b */
        public void mo27101b(RecyclerView.ViewHolder srcHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupHDManagerFragment$c */
    public class C14843c implements Observer<C32518b<TMsg<TData<GroupAdMapList>>>> {
        public C14843c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TMsg<TData<GroupAdMapList>>> tDataApiResponse) {
            if (tDataApiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "getCircleActivityList isError");
                return;
            }
            if (tDataApiResponse.m132376g()) {
                TMsg<TData<GroupAdMapList>> tMsg = tDataApiResponse.f125855c;
                if (tMsg == null) {
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "getCircleActivityList tMsg is null");
                    return;
                }
                if (tMsg.getResult() != 1) {
                    C6518a.m23606k(GroupHDManagerFragment.this.getContext(), tMsg.getErrorMsg()).m23623s();
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "getCircleActivityList tMsg error-" + tMsg.getErrorMsg());
                    return;
                }
                TData<GroupAdMapList> msg = tMsg.getMsg();
                if (msg == null) {
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "getCircleActivityList tData is null");
                    return;
                }
                if (msg.getResult() == 1) {
                    GroupAdMapList data = msg.getData();
                    if (data != null) {
                        List<GroupAdMapBean> listON = data.getListON();
                        if (listON != null) {
                            C6335d.m22919d().m23008u().mo22905d(GroupHDManagerFragment.f51598y, "getCircleActivityList tData listON-" + listON.size());
                            if (listON.size() != 0) {
                                GroupHDManagerFragment.this.f51607m.setVisibility(8);
                            } else {
                                GroupHDManagerFragment.this.f51607m.setVisibility(0);
                            }
                            GroupHDManagerFragment.this.f51602h.m131421s();
                            GroupHDManagerFragment.this.f51612r.clear();
                            GroupHDManagerFragment.this.f51612r.addAll(listON);
                            GroupHDManagerFragment.this.f51609o.notifyDataSetChanged();
                        }
                        List<GroupAdMapBean> listOFF = data.getListOFF();
                        if (listOFF != null) {
                            C6335d.m22919d().m23008u().mo22905d(GroupHDManagerFragment.f51598y, "getCircleActivityList tData listOFF-" + listOFF.size());
                            if (listOFF.size() != 0) {
                                GroupHDManagerFragment.this.f51608n.setVisibility(8);
                            } else {
                                GroupHDManagerFragment.this.f51608n.setVisibility(0);
                            }
                            GroupHDManagerFragment.this.f51603i.m131421s();
                            GroupHDManagerFragment.this.f51613s.clear();
                            GroupHDManagerFragment.this.f51613s.addAll(listOFF);
                            GroupHDManagerFragment.this.f51610p.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                    return;
                }
                C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "getCircleActivityList tData-" + msg.getErrorMsg());
                C6518a.m23606k(GroupHDManagerFragment.this.getContext(), msg.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupHDManagerFragment$d */
    public class C14844d implements Observer<C32518b<TMsg<TData<String>>>> {
        public C14844d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TMsg<TData<String>>> tDataApiResponse) {
            if (tDataApiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "checkCircleActivity isError");
                C6518a.m23606k(GroupHDManagerFragment.this.getContext(), "操作失败").m23623s();
                return;
            }
            if (tDataApiResponse.m132376g()) {
                TMsg<TData<String>> tMsg = tDataApiResponse.f125855c;
                if (tMsg == null) {
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "checkCircleActivity tMsg is null");
                    return;
                }
                if (tMsg.getResult() != 1) {
                    C6518a.m23606k(GroupHDManagerFragment.this.getContext(), tMsg.getErrorMsg()).m23623s();
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "checkCircleActivity tMsg error-" + tMsg.getErrorMsg());
                    return;
                }
                TData<String> msg = tMsg.getMsg();
                if (msg == null) {
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "checkCircleActivity tData is null");
                    return;
                }
                if (msg.getResult() == 1) {
                    C6335d.m22919d().m23008u().mo22909i(GroupHDManagerFragment.f51598y, "checkCircleActivity...Result 1111");
                    GroupHDManagerFragment.this.m57389G9();
                    return;
                }
                C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "checkCircleActivity tData -" + msg.getErrorMsg());
                C6518a.m23606k(GroupHDManagerFragment.this.getContext(), msg.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupHDManagerFragment$e */
    public class C14845e implements Observer<C32518b<TMsg<TData<String>>>> {
        public C14845e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TMsg<TData<String>>> tDataApiResponse) {
            if (tDataApiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "sortCircleActivity isError");
                C6518a.m23606k(GroupHDManagerFragment.this.getContext(), "操作失败").m23623s();
                return;
            }
            if (tDataApiResponse.m132376g()) {
                TMsg<TData<String>> tMsg = tDataApiResponse.f125855c;
                if (tMsg == null) {
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "sortCircleActivity tMsg is null");
                    return;
                }
                if (tMsg.getResult() != 1) {
                    C6518a.m23606k(GroupHDManagerFragment.this.getContext(), tMsg.getErrorMsg()).m23623s();
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "sortCircleActivity tMsg error-" + tMsg.getErrorMsg());
                    return;
                }
                TData<String> msg = tMsg.getMsg();
                if (msg == null) {
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "sortCircleActivity tData is null");
                    return;
                }
                if (msg.getResult() == 1) {
                    C6335d.m22919d().m23008u().mo22909i(GroupHDManagerFragment.f51598y, "sortCircleActivity...Result 1111");
                    C6518a.m23606k(GroupHDManagerFragment.this.getContext(), msg.getData()).m23623s();
                    return;
                }
                C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "sortCircleActivity tData -" + msg.getErrorMsg());
                C6518a.m23606k(GroupHDManagerFragment.this.getContext(), msg.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupHDManagerFragment$f */
    public class C14846f implements Observer<C32518b<TMsg<TData<String>>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f51624a;

        /* renamed from: b */
        public final /* synthetic */ GroupAdMapBean f51625b;

        public C14846f(final boolean val$isOnLine, final GroupAdMapBean val$groupAdMapBean) {
            this.f51624a = val$isOnLine;
            this.f51625b = val$groupAdMapBean;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TMsg<TData<String>>> tDataApiResponse) {
            if (tDataApiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "deleteActivity isError");
                C6518a.m23606k(GroupHDManagerFragment.this.getContext(), "操作失败").m23623s();
                return;
            }
            if (tDataApiResponse.m132376g()) {
                TMsg<TData<String>> tMsg = tDataApiResponse.f125855c;
                if (tMsg == null) {
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "deleteActivity tMsg is null");
                    return;
                }
                if (tMsg.getResult() != 1) {
                    C6518a.m23606k(GroupHDManagerFragment.this.getContext(), tMsg.getErrorMsg()).m23623s();
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "deleteActivity tMsg error-" + tMsg.getErrorMsg());
                    return;
                }
                TData<String> msg = tMsg.getMsg();
                if (msg == null) {
                    C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "deleteActivity tData is null");
                    return;
                }
                if (msg.getResult() == 1) {
                    try {
                        if (this.f51624a) {
                            GroupHDManagerFragment.this.f51612r.remove(GroupHDManagerFragment.this.f51612r.indexOf(this.f51625b));
                            GroupHDManagerFragment.this.f51609o.notifyDataSetChanged();
                            return;
                        } else {
                            GroupHDManagerFragment.this.f51613s.remove(GroupHDManagerFragment.this.f51613s.indexOf(this.f51625b));
                            GroupHDManagerFragment.this.f51610p.notifyDataSetChanged();
                            return;
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        GroupHDManagerFragment.this.m57389G9();
                        return;
                    }
                }
                C6335d.m22919d().m23008u().mo22911w(GroupHDManagerFragment.f51598y, "deleteActivity tData -" + msg.getErrorMsg());
                C6518a.m23606k(GroupHDManagerFragment.this.getContext(), msg.getErrorMsg()).m23623s();
            }
        }
    }

    /* renamed from: H9 */
    private C37627i m57370H9(int icon) {
        return new C37627i(getContext()).m154667p(icon).m154677z(-2).m154666o(-2);
    }

    /* renamed from: N9 */
    public static GroupHDManagerFragment m57372N9(Bundle args) {
        GroupHDManagerFragment groupHDManagerFragment = new GroupHDManagerFragment();
        groupHDManagerFragment.setArguments(args);
        return groupHDManagerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m57373O9(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C8207R.string.group_create_hd));
        arrayList.add(getString(C8207R.string.group_sort_btn));
        final C26167c c26167c = new C26167c();
        c26167c.m107249c(getActivity(), arrayList);
        c26167c.m107259m(view, 8388693, (int) C6514d.m23592a(getContext(), 7.0f), (int) C6514d.m23592a(getContext(), 1.0f));
        c26167c.m107256j(new C26167c.e() { // from class: com.chaoxing.mobile.group.ui.z
            @Override // com.fanzhou.widget.C26167c.e
            public final void onClickItem(String str) {
                GroupHDManagerFragment.m57374n9(this.f56790a, c26167c, str);
            }
        });
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m57375o9(GroupHDManagerFragment groupHDManagerFragment, C37625g c37625g, int i11) {
        GroupAdMapBean groupAdMapBeanM57288n = groupHDManagerFragment.f51609o.m57288n(i11);
        String uuid = groupAdMapBeanM57288n.getUuid();
        int iM154651c = c37625g.m154651c();
        C6335d.m22919d().m23008u().mo22909i(f51598y, "OnItemClick ...pos=" + iM154651c);
        if (iM154651c == 0) {
            groupHDManagerFragment.m57387E9(uuid, "1");
        } else if (iM154651c == 1) {
            groupHDManagerFragment.m57396R9(groupAdMapBeanM57288n);
        } else if (iM154651c == 2) {
            groupHDManagerFragment.m57388F9(groupAdMapBeanM57288n, true);
        }
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m57376p9(GroupHDManagerFragment groupHDManagerFragment, C37625g c37625g, int i11) {
        GroupAdMapBean groupAdMapBeanM57288n = groupHDManagerFragment.f51610p.m57288n(i11);
        String uuid = groupAdMapBeanM57288n.getUuid();
        int iM154651c = c37625g.m154651c();
        C6335d.m22919d().m23008u().mo22909i(f51598y, "OffItemClick ...pos=" + iM154651c);
        if (iM154651c == 0) {
            groupHDManagerFragment.m57387E9(uuid, "2");
        } else if (iM154651c == 1) {
            groupHDManagerFragment.m57396R9(groupAdMapBeanM57288n);
        } else if (iM154651c == 2) {
            groupHDManagerFragment.m57388F9(groupAdMapBeanM57288n, false);
        }
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m57377q9(GroupHDManagerFragment groupHDManagerFragment, C37624f c37624f, C37624f c37624f2, int i11) {
        c37624f2.m154641a(groupHDManagerFragment.m57370H9(C8207R.drawable.group_ad_online));
        c37624f2.m154641a(groupHDManagerFragment.m57370H9(C8207R.drawable.group_ad_edit));
        c37624f2.m154641a(groupHDManagerFragment.m57370H9(C8207R.drawable.group_ad_delete));
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m57378r9(GroupHDManagerFragment groupHDManagerFragment, C37624f c37624f, C37624f c37624f2, int i11) {
        c37624f2.m154641a(groupHDManagerFragment.m57370H9(C8207R.drawable.group_ad_offline));
        c37624f2.m154641a(groupHDManagerFragment.m57370H9(C8207R.drawable.group_ad_edit));
        c37624f2.m154641a(groupHDManagerFragment.m57370H9(C8207R.drawable.group_ad_delete));
    }

    /* renamed from: I9 */
    public final String[] m57390I9() {
        List<GroupAdMapBean> list = this.f51612r;
        if (list == null || list.size() == 0) {
            C6335d.m22919d().m23008u().mo22909i(f51598y, "getUUidsByOnlineAdList...onlineAdMapList--return empty");
            return new String[2];
        }
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (int i11 = 0; i11 < this.f51612r.size(); i11++) {
            GroupAdMapBean groupAdMapBean = this.f51612r.get(i11);
            if (!C26117w.m106867s(groupAdMapBean.getUuid())) {
                sb2.append(groupAdMapBean.getUuid());
                sb2.append(",");
                sb3.append(i11 + 1);
                sb3.append(",");
            }
        }
        return new String[]{sb2.length() == 0 ? "" : sb2.substring(0, sb2.length() - 1), sb3.length() != 0 ? sb3.substring(0, sb3.length() - 1) : ""};
    }

    /* renamed from: J9 */
    public final void m57391J9(View view) {
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.img_line_admap_arrow_Off);
        this.f51606l = imageView;
        imageView.setOnClickListener(this);
        this.f51608n = (TextView) view.findViewById(C8207R.id.offline_no_data_text);
        this.f51604j = view.findViewById(C8207R.id.contentViewOff);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_line_admap_Off);
        this.f51603i = swipeRecyclerView;
        swipeRecyclerView.setSwipeMenuCreator(this.f51615u);
        this.f51603i.setOnItemMenuClickListener(this.f51618x);
        this.f51603i.setLayoutManager(new LinearLayoutManager(getContext()));
        GroupAdmapAdapter groupAdmapAdapter = new GroupAdmapAdapter(getContext(), this.f51613s);
        this.f51610p = groupAdmapAdapter;
        this.f51603i.setAdapter(groupAdmapAdapter);
    }

    /* renamed from: K9 */
    public final void m57392K9(View view) {
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.img_line_admap_arrow);
        this.f51605k = imageView;
        imageView.setOnClickListener(this);
        this.f51607m = (TextView) view.findViewById(C8207R.id.online_no_data_text);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_line_admap);
        this.f51602h = swipeRecyclerView;
        swipeRecyclerView.setSwipeMenuCreator(this.f51614t);
        this.f51602h.setOnItemMenuClickListener(this.f51617w);
        this.f51602h.setLayoutManager(new LinearLayoutManager(getContext()));
        GroupAdmapAdapter groupAdmapAdapter = new GroupAdmapAdapter(getContext(), this.f51612r);
        this.f51609o = groupAdmapAdapter;
        this.f51602h.setAdapter(groupAdmapAdapter);
    }

    /* renamed from: M9 */
    public final void m57393M9(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f51601g = cToolbar;
        cToolbar.getTitleView().setText(C8207R.string.group_profile_hd_manager);
        this.f51601g.getLeftAction().setContentDescription(getString(C8207R.string.accessibility_back_content_description));
        this.f51601g.setOnActionClickListener(this.f51616v);
        this.f51601g.getRightAction().setActionIcon(this.f51601g.getIconPlus());
    }

    /* renamed from: L9 */
    private void m57371L9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            C6335d.m22919d().m23008u().mo22909i(f51598y, "initParams empty..finish...");
            getActivity().finish();
        } else {
            this.f51611q = arguments.getString("bbsid");
        }
    }

    private void initView(View view) {
        m57393M9(view);
        m57392K9(view);
        m57391J9(view);
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m57374n9(GroupHDManagerFragment groupHDManagerFragment, C26167c c26167c, String str) {
        groupHDManagerFragment.getClass();
        if (!CommonUtils.isFastClick()) {
            c26167c.m107252f();
            if (C26117w.m106852d(str, groupHDManagerFragment.getString(C8207R.string.group_create_hd))) {
                C6335d.m22919d().m23008u().mo22909i(f51598y, "pwMenu onClickItem add...");
                groupHDManagerFragment.m57396R9(null);
            } else if (C26117w.m106852d(str, groupHDManagerFragment.getString(C8207R.string.group_sort_btn))) {
                C6335d.m22919d().m23008u().mo22909i(f51598y, "pwMenu onClickItem sort...");
                groupHDManagerFragment.m57394P9(false);
            }
        }
    }

    /* renamed from: E9 */
    public final void m57387E9(String uuid, String online) {
        C6335d.m22919d().m23008u().mo22909i(f51598y, "checkCircleActivity ...");
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C6335d.m22919d().m23008u().mo22911w(f51598y, "checkCircleActivity --!NetworkAvailable.");
            C6518a.m23606k(getContext(), "网络不可用-").m23623s();
            return;
        }
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("bbsid", this.f51611q);
        map.put("uuid", uuid);
        map.put("onlineOrNot", online);
        map.put("moduleType", "1");
        this.f51600f.m61665k(map, this.f51611q).observe(this, new C14844d());
    }

    /* renamed from: F9 */
    public final void m57388F9(GroupAdMapBean groupAdMapBean, boolean isOnLine) {
        C6335d.m22919d().m23008u().mo22909i(f51598y, "deleteActivity...isOnLine--" + isOnLine);
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C6335d.m22919d().m23008u().mo22911w(f51598y, "deleteActivity --!NetworkAvailable.");
            C6518a.m23606k(getContext(), "网络不可用-").m23623s();
            return;
        }
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("bbsid", this.f51611q);
        map.put("uuid", groupAdMapBean.getUuid());
        this.f51600f.m61670p(map, this.f51611q).observe(this, new C14846f(isOnLine, groupAdMapBean));
    }

    /* renamed from: G9 */
    public final void m57389G9() {
        C6335d.m22919d().m23008u().mo22909i(f51598y, "getCircleActivityList...");
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C6335d.m22919d().m23008u().mo22911w(f51598y, "getCircleActivityList --!NetworkAvailable.");
            C6518a.m23606k(getContext(), "网络不可用-").m23623s();
            return;
        }
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("bbsid", this.f51611q);
        map.put("moduleType", "1");
        map.put("onlineOrNot", "");
        map.put("pageSize", "");
        map.put("lastValue", "");
        this.f51600f.m61678x(map, this.f51611q).observe(getViewLifecycleOwner(), new C14843c());
    }

    /* renamed from: P9 */
    public final void m57394P9(boolean sortDone) {
        C6335d.m22919d().m23008u().mo22909i(f51598y, "refreshSortView sortDone..." + sortDone);
        if (sortDone) {
            this.f51609o.m57290p(8);
            this.f51609o.notifyDataSetChanged();
            this.f51601g.getRightAction().setText("");
            this.f51601g.getRightAction().setActionIcon(this.f51601g.getIconPlus());
            this.f51601g.getRightAction().setVisibility(0);
            this.f51604j.setVisibility(0);
            this.f51602h.setLongPressDragEnabled(false);
            this.f51602h.setOnItemMoveListener(null);
            return;
        }
        this.f51609o.m57290p(0);
        this.f51609o.notifyDataSetChanged();
        this.f51601g.getRightAction().setActionIcon((Drawable) null);
        this.f51601g.getRightAction().setText(C8207R.string.commen_done);
        this.f51601g.getRightAction().setTextColor(-16737793);
        this.f51601g.getRightAction().setVisibility(0);
        this.f51604j.setVisibility(8);
        this.f51602h.m131421s();
        this.f51602h.setLongPressDragEnabled(true);
        this.f51602h.setOnItemMoveListener(new C14842b());
    }

    /* renamed from: Q9 */
    public final void m57395Q9() {
        C6335d.m22919d().m23008u().mo22909i(f51598y, "sortCircleActivity ...");
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C6335d.m22919d().m23008u().mo22911w(f51598y, "sortCircleActivity --!NetworkAvailable.");
            C6518a.m23606k(getContext(), "网络不可用-").m23623s();
            return;
        }
        String[] strArrM57390I9 = m57390I9();
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("bbsid", this.f51611q);
        map.put("uuids", strArrM57390I9[0]);
        map.put("sortValues", strArrM57390I9[1]);
        this.f51600f.m61643N(map, this.f51611q).observe(this, new C14845e());
    }

    /* renamed from: R9 */
    public final void m57396R9(GroupAdMapBean adMapBean) {
        C6335d.m22919d().m23008u().mo22909i(f51598y, "startEditAdMapItemPage...");
        Intent intent = new Intent(getContext(), (Class<?>) EditHDItemActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("adMapBean", adMapBean);
        bundle.putString("bbsId", this.f51611q);
        intent.putExtras(bundle);
        startActivityForResult(intent, 1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        C6335d.m22919d().m23008u().mo22909i(f51598y, "onActivityResult ...req=" + requestCode + ",rel=" + resultCode);
        if (requestCode == 1 && resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("data")) != null) {
            boolean z11 = bundleExtra.getBoolean("isNeedUpdate", false);
            C6335d.m22919d().m23008u().mo22909i(f51598y, "onActivityResult ...isNeedUpdate=" + z11);
            if (z11) {
                m57389G9();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.img_line_admap_arrow) {
            if (this.f51602h.getVisibility() == 0) {
                this.f51602h.setVisibility(8);
                this.f51607m.setVisibility(8);
                this.f51605k.setImageDrawable(getContext().getDrawable(C8207R.drawable.group_arrow_down));
            } else {
                List<GroupAdMapBean> list = this.f51612r;
                if (list == null || list.size() == 0) {
                    this.f51607m.setVisibility(0);
                }
                this.f51602h.setVisibility(0);
                this.f51605k.setImageDrawable(getContext().getDrawable(C8207R.drawable.group_arrow_up));
            }
        } else if (id2 == C8207R.id.img_line_admap_arrow_Off) {
            if (this.f51603i.getVisibility() == 0) {
                this.f51603i.setVisibility(8);
                this.f51608n.setVisibility(8);
                this.f51606l.setImageDrawable(getContext().getDrawable(C8207R.drawable.group_arrow_down));
            } else {
                List<GroupAdMapBean> list2 = this.f51613s;
                if (list2 == null || list2.size() == 0) {
                    this.f51608n.setVisibility(0);
                }
                this.f51603i.setVisibility(0);
                this.f51606l.setImageDrawable(getContext().getDrawable(C8207R.drawable.group_arrow_up));
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        C6335d.m22919d().m23008u().mo22909i(f51598y, "onCreateView...");
        this.f51600f = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_hd_manager, container, false);
        m57371L9();
        initView(viewInflate);
        m57389G9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
