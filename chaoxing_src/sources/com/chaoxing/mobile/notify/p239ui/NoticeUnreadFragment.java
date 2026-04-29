package com.chaoxing.mobile.notify.p239ui;

import am.InterfaceC0162b;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.ReaderList;
import com.chaoxing.mobile.notify.bean.TDataReaderList;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19727c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import p723ks.C37257b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeUnreadFragment extends BaseSearchFragment implements AdapterView.OnItemClickListener, C24467d0.f {

    /* renamed from: K */
    public static final int f71147K = 65091;

    /* renamed from: L */
    public static final int f71148L = 1;

    /* renamed from: M */
    public static final int f71149M = 20;

    /* renamed from: N */
    public static final int f71150N = 2;

    /* renamed from: A */
    public ViewOnClickListenerC19727c f71151A;

    /* renamed from: B */
    public Button f71152B;

    /* renamed from: C */
    public String f71153C;

    /* renamed from: D */
    public String f71154D;

    /* renamed from: E */
    public RelativeLayout f71155E;

    /* renamed from: F */
    public View f71156F;

    /* renamed from: H */
    public NoticeViewModel f71158H;

    /* renamed from: I */
    public String f71159I;

    /* renamed from: h */
    public LoaderManager f71161h;

    /* renamed from: i */
    public ArrayList<ContactPersonInfo> f71162i;

    /* renamed from: l */
    public TextView f71165l;

    /* renamed from: m */
    public View f71166m;

    /* renamed from: n */
    public NoticeInfo f71167n;

    /* renamed from: o */
    public boolean f71168o;

    /* renamed from: p */
    public C19620k0 f71169p;

    /* renamed from: q */
    public int f71170q;

    /* renamed from: r */
    public int f71171r;

    /* renamed from: s */
    public PullToRefreshAndLoadListView f71172s;

    /* renamed from: t */
    public View f71173t;

    /* renamed from: u */
    public String f71174u;

    /* renamed from: v */
    public C24179l f71175v;

    /* renamed from: w */
    public C24183b f71176w;

    /* renamed from: x */
    public InterfaceC0162b f71177x;

    /* renamed from: y */
    public Button f71178y;

    /* renamed from: z */
    public CheckBox f71179z;

    /* renamed from: j */
    public ArrayList<ContactPersonInfo> f71163j = new ArrayList<>();

    /* renamed from: k */
    public ArrayList<ContactPersonInfo> f71164k = new ArrayList<>();

    /* renamed from: G */
    public Handler f71157G = new Handler();

    /* renamed from: J */
    public int f71160J = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$a */
    public class DialogInterfaceOnClickListenerC19436a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19436a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeUnreadFragment.this.m76617ca();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$b */
    public class DialogInterfaceOnClickListenerC19437b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19437b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeUnreadFragment.this.m76618da();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$c */
    public class DialogInterfaceOnClickListenerC19438c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19438c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeUnreadFragment.this.m76614Z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$d */
    public class DialogInterfaceOnClickListenerC19439d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19439d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeUnreadFragment.this.m76613Y9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$e */
    public class DialogInterfaceOnClickListenerC19440e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19440e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeUnreadFragment.this.m76619ea();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$f */
    public class C19441f implements Observer<C32518b<TData<NoticeInfo>>> {
        public C19441f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<NoticeInfo> tData = tDataApiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tData.getMsg()).m23623s();
                        NoticeUnreadFragment.this.getActivity().setResult(-1);
                        NoticeUnreadFragment.this.getActivity().finish();
                        return;
                    }
                    C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && tDataApiResponse.f125856d != null) {
                C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tDataApiResponse.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$g */
    public class C19442g implements Observer<C32518b<TData<NoticeInfo>>> {
        public C19442g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<NoticeInfo> tData = tDataApiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tData.getMsg()).m23623s();
                        NoticeUnreadFragment.this.getActivity().setResult(-1);
                        NoticeUnreadFragment.this.getActivity().finish();
                        return;
                    }
                    C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && tDataApiResponse.f125856d != null) {
                C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tDataApiResponse.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$h */
    public class C19443h implements Observer<C32518b<TData<NoticeInfo>>> {
        public C19443h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<NoticeInfo> tData = tDataApiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tData.getMsg()).m23623s();
                        NoticeUnreadFragment.this.getActivity().setResult(-1);
                        NoticeUnreadFragment.this.getActivity().finish();
                        return;
                    }
                    C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && tDataApiResponse.f125856d != null) {
                C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tDataApiResponse.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$i */
    public class C19444i implements Observer<C32518b<TData<NoticeInfo>>> {
        public C19444i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<NoticeInfo> tData = tDataApiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tData.getMsg()).m23623s();
                        NoticeUnreadFragment.this.getActivity().setResult(-1);
                        NoticeUnreadFragment.this.getActivity().finish();
                        return;
                    }
                    C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && tDataApiResponse.f125856d != null) {
                C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tDataApiResponse.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$j */
    public class C19445j implements Observer<C32518b<TData<NoticeInfo>>> {
        public C19445j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<NoticeInfo> tData = tDataApiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tData.getMsg()).m23623s();
                        NoticeUnreadFragment.this.getActivity().setResult(-1);
                        NoticeUnreadFragment.this.getActivity().finish();
                        return;
                    }
                    C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && tDataApiResponse.f125856d != null) {
                C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tDataApiResponse.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$k */
    public class ViewOnClickListenerC19446k implements View.OnClickListener {
        public ViewOnClickListenerC19446k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            NoticeUnreadFragment.this.f71156F.setVisibility(8);
            NoticeUnreadFragment.this.m76612W9(true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$l */
    public class ViewOnClickListenerC19447l implements View.OnClickListener {
        public ViewOnClickListenerC19447l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("selectedItems", NoticeUnreadFragment.this.f71163j);
            intent.putParcelableArrayListExtra("unselectedItems", NoticeUnreadFragment.this.f71164k);
            NoticeUnreadFragment.this.getActivity().setResult(0, intent);
            NoticeUnreadFragment.this.getActivity().finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$m */
    public class ViewOnClickListenerC19448m implements View.OnClickListener {
        public ViewOnClickListenerC19448m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C26119y.m106911a0(NoticeUnreadFragment.this.getActivity(), NoticeUnreadFragment.this.getView());
            NoticeUnreadFragment.this.m76615aa();
            NoticeUnreadFragment.this.m76594ka();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$n */
    public class C19449n implements CompoundButton.OnCheckedChangeListener {
        public C19449n() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean b11) {
            if (compoundButton.isChecked()) {
                compoundButton.setText("取消全选");
            } else {
                compoundButton.setText("全选");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$o */
    public class ViewOnClickListenerC19450o implements View.OnClickListener {
        public ViewOnClickListenerC19450o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            NoticeUnreadFragment.this.m76616ba();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$p */
    public class ViewOnClickListenerC19451p implements View.OnClickListener {
        public ViewOnClickListenerC19451p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(NoticeUnreadFragment.this.getActivity(), (Class<?>) NoticeUnReadersSearchActivity.class);
            C12265d.m47318b().m47322e("notice", NoticeUnreadFragment.this.f71167n);
            Bundle bundle = new Bundle(NoticeUnreadFragment.this.getArguments());
            bundle.putBoolean("choiceModel", true);
            bundle.putInt(C10883e.f36843a, C10883e.f36825I);
            bundle.putInt("selCount", NoticeUnreadFragment.this.f71163j.size());
            bundle.putParcelableArrayList("selectedItems", NoticeUnreadFragment.this.f71163j);
            bundle.putParcelableArrayList("unselectedItems", NoticeUnreadFragment.this.f71164k);
            bundle.putBoolean("allSelect", NoticeUnreadFragment.this.f71179z.isChecked());
            intent.putExtras(bundle);
            NoticeUnreadFragment.this.startActivityForResult(intent, 2);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$q */
    public class C19452q implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C19452q() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            NoticeUnreadFragment.this.m76612W9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$r */
    public class C19453r implements Observer<C32518b<TDataReaderList>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f71197a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$r$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticeUnreadFragment.this.f71172s.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$r$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticeUnreadFragment.this.f71172s.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19453r(final boolean val$isRefresh) {
            this.f71197a = val$isRefresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataReaderList> response) {
            if (response.m132376g()) {
                if (!C26119y.m106919e0(NoticeUnreadFragment.this.getActivity())) {
                    NoticeUnreadFragment.this.f71166m.setVisibility(8);
                    TDataReaderList tDataReaderList = response.f125855c;
                    if (tDataReaderList == null) {
                        if (NoticeUnreadFragment.this.f71162i == null || NoticeUnreadFragment.this.f71162i.isEmpty()) {
                            NoticeUnreadFragment.this.f71156F.setVisibility(0);
                        }
                        C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), "数据加载失败了").m23623s();
                        return;
                    }
                    if (tDataReaderList.getResult() == 1) {
                        ReaderList data = tDataReaderList.getData();
                        if (data != null) {
                            if (data.getCount_read() > 0) {
                                NoticeUnreadFragment.this.f71170q = data.getCount_read();
                            }
                            if (data.getCount_noread() > 0) {
                                NoticeUnreadFragment.this.f71171r = data.getCount_noread();
                            }
                            if (NoticeUnreadFragment.this.getActivity() instanceof NoticeReadersActivity) {
                                NoticeReadersActivity noticeReadersActivity = (NoticeReadersActivity) NoticeUnreadFragment.this.getActivity();
                                noticeReadersActivity.m76247f5(NoticeUnreadFragment.this.f71170q);
                                noticeReadersActivity.m76248g5(NoticeUnreadFragment.this.f71171r);
                            }
                            if (NoticeUnreadFragment.this.f71162i == null || this.f71197a) {
                                NoticeUnreadFragment.this.f71162i = new ArrayList();
                                NoticeUnreadFragment.this.f71169p = new C19620k0(NoticeUnreadFragment.this.getActivity(), NoticeUnreadFragment.this.f71162i);
                                NoticeUnreadFragment.this.f71169p.m100062g(NoticeUnreadFragment.this.f71176w);
                                NoticeUnreadFragment.this.f71169p.m100064i(NoticeUnreadFragment.this);
                                NoticeUnreadFragment.this.f71169p.m100060e(true);
                                NoticeUnreadFragment.this.f71169p.m100068m(NoticeUnreadFragment.this.f71163j);
                                NoticeUnreadFragment.this.f71172s.setAdapter((BaseAdapter) NoticeUnreadFragment.this.f71169p);
                            }
                            List<ContactPersonInfo> list = data.getList();
                            if (list != null) {
                                for (int size = list.size() - 1; size >= 0; size--) {
                                    ContactPersonInfo contactPersonInfo = list.get(size);
                                    if (contactPersonInfo == null || TextUtils.isEmpty(contactPersonInfo.getUid())) {
                                        list.remove(size);
                                    }
                                }
                                NoticeUnreadFragment.this.f71162i.addAll(list);
                                if (NoticeUnreadFragment.this.f71177x == null && NoticeUnreadFragment.this.f71179z.isChecked()) {
                                    NoticeUnreadFragment.this.f71163j.addAll(list);
                                    Iterator it = NoticeUnreadFragment.this.f71164k.iterator();
                                    while (it.hasNext()) {
                                        NoticeUnreadFragment.this.f71163j.remove((ContactPersonInfo) it.next());
                                    }
                                }
                                NoticeUnreadFragment.this.f71169p.notifyDataSetChanged();
                                NoticeUnreadFragment.this.m76596la();
                                NoticeUnreadFragment.this.m76625ma();
                                NoticeUnreadFragment.this.f71169p.notifyDataSetChanged();
                                NoticeUnreadFragment.this.m76611V9();
                            }
                            if (NoticeUnreadFragment.this.f71162i.size() > 0) {
                                NoticeUnreadFragment.this.f71165l.setVisibility(8);
                            } else {
                                NoticeUnreadFragment.this.f71165l.setVisibility(0);
                            }
                            if (data.getLastPage() == 1) {
                                NoticeUnreadFragment.this.f71172s.setHasMoreData(false);
                            } else {
                                NoticeUnreadFragment.this.f71172s.setHasMoreData(true);
                            }
                            if (NoticeUnreadFragment.this.f71162i.isEmpty()) {
                                NoticeUnreadFragment.this.f71172s.m107125i();
                                C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), NoticeUnreadFragment.this.getString(C8207R.string.groupinfo_noresult_message)).m23623s();
                            } else {
                                NoticeUnreadFragment.this.f71157G.postDelayed(new a(), 100L);
                            }
                            if (NoticeUnreadFragment.this.f71172s.m107122f()) {
                                NoticeUnreadFragment.this.f71172s.m107125i();
                            }
                            NoticeUnreadFragment.this.f71159I = data.getLastValue();
                            NoticeUnreadFragment.this.f71160J++;
                            return;
                        }
                        return;
                    }
                    if (NoticeUnreadFragment.this.f71162i != null && !NoticeUnreadFragment.this.f71162i.isEmpty()) {
                        if (!TextUtils.isEmpty(tDataReaderList.getErrorMsg())) {
                            C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), tDataReaderList.getErrorMsg()).m23623s();
                        } else {
                            C6518a.m23606k(NoticeUnreadFragment.this.getActivity(), "数据加载失败了").m23623s();
                        }
                        if (tDataReaderList.getResult() == 0 && tDataReaderList.getErrorCode() == -1) {
                            NoticeUnreadFragment.this.f71172s.setHasMoreData(false);
                            NoticeUnreadFragment.this.f71157G.postDelayed(new b(), 100L);
                            return;
                        }
                        return;
                    }
                    NoticeUnreadFragment.this.f71156F.setVisibility(0);
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                NoticeUnreadFragment.this.f71166m.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadFragment$s */
    public class C19454s implements ViewOnClickListenerC19727c.b {
        public C19454s() {
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19727c.b
        /* renamed from: b */
        public void mo76633b() {
            NoticeUnreadFragment.this.m76622ha();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19727c.b
        /* renamed from: c */
        public void mo76634c() {
            NoticeUnreadFragment.this.m76623ia();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19727c.b
        /* renamed from: d */
        public void mo76635d() {
            NoticeUnreadFragment.this.m76621ga();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19727c.b
        /* renamed from: e */
        public void mo76636e() {
            NoticeUnreadFragment.this.m76624ja();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19727c.b
        /* renamed from: f */
        public void mo76637f() {
            NoticeUnreadFragment.this.m76620fa();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19727c.b
        /* renamed from: a */
        public void mo76632a() {
        }
    }

    /* renamed from: X9 */
    public static NoticeUnreadFragment m76593X9(Bundle args) {
        NoticeUnreadFragment noticeUnreadFragment = new NoticeUnreadFragment();
        noticeUnreadFragment.setArguments(args);
        return noticeUnreadFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m76594ka() {
        if (this.f71151A == null) {
            ViewOnClickListenerC19727c viewOnClickListenerC19727c = new ViewOnClickListenerC19727c(getActivity());
            this.f71151A = viewOnClickListenerC19727c;
            viewOnClickListenerC19727c.m77706h(new C19454s());
        }
        this.f71151A.showAtLocation(getView(), 80, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m76596la() {
        ArrayList<ContactPersonInfo> arrayList = this.f71163j;
        if (arrayList == null) {
            return;
        }
        mo31676j9(this.f71178y, this.f71177x == null ? this.f71179z.isChecked() ? this.f71171r - this.f71164k.size() : this.f71163j.size() : arrayList.size());
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f71174u = keyword;
        this.f71172s.setSelection(0);
        m76612W9(true);
    }

    /* renamed from: aa */
    public final void m76615aa() {
        if (this.f71163j == null) {
            return;
        }
        int i11 = 0;
        if (!this.f71179z.isChecked()) {
            ArrayList arrayList = new ArrayList();
            while (i11 < this.f71163j.size()) {
                arrayList.add(this.f71163j.get(i11).getPuid());
                i11++;
            }
            String string = arrayList.toString();
            this.f71153C = string.substring(1, string.length() - 1);
            this.f71154D = "";
            return;
        }
        if (this.f71162i.size() - this.f71163j.size() == 0) {
            this.f71153C = "";
            this.f71154D = "";
        } else if (this.f71162i.size() - this.f71163j.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            while (i11 < this.f71164k.size()) {
                arrayList2.add(this.f71164k.get(i11).getPuid());
                i11++;
            }
            String string2 = arrayList2.toString();
            this.f71154D = string2.substring(1, string2.length() - 1);
            this.f71153C = "";
        }
    }

    /* renamed from: ba */
    public final void m76616ba() {
        this.f71164k.clear();
        if (this.f71179z.isChecked()) {
            this.f71163j.clear();
            this.f71163j.addAll(this.f71162i);
        } else {
            this.f71163j.clear();
        }
        this.f71169p.notifyDataSetChanged();
        m76596la();
    }

    /* renamed from: fa */
    public final void m76620fa() {
        ArrayList<ContactPersonInfo> arrayList = this.f71163j;
        if (arrayList == null) {
            return;
        }
        int size = this.f71177x == null ? this.f71179z.isChecked() ? this.f71171r - this.f71164k.size() : this.f71163j.size() : arrayList.size();
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.message_notice_UnreadInAppReminder) + size + getString(C8207R.string.message_notice_Unread));
        customerDialog.m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC19439d());
        customerDialog.show();
    }

    /* renamed from: ga */
    public final void m76621ga() {
        ArrayList<ContactPersonInfo> arrayList = this.f71163j;
        if (arrayList == null) {
            return;
        }
        int size = this.f71177x == null ? this.f71179z.isChecked() ? this.f71171r - this.f71164k.size() : this.f71163j.size() : arrayList.size();
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.message_notice_UnreadCallReminder) + size + getString(C8207R.string.message_notice_Unread));
        customerDialog.m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC19438c());
        customerDialog.show();
    }

    /* renamed from: ha */
    public void m76622ha() {
        ArrayList<ContactPersonInfo> arrayList = this.f71163j;
        if (arrayList == null) {
            return;
        }
        int size = this.f71177x == null ? this.f71179z.isChecked() ? this.f71171r - this.f71164k.size() : this.f71163j.size() : arrayList.size();
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.message_notice_UnreadEmailReminder) + size + getString(C8207R.string.message_notice_Unread));
        customerDialog.m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC19436a());
        customerDialog.show();
    }

    /* renamed from: ia */
    public void m76623ia() {
        ArrayList<ContactPersonInfo> arrayList = this.f71163j;
        if (arrayList == null) {
            return;
        }
        int size = this.f71177x == null ? this.f71179z.isChecked() ? this.f71171r - this.f71164k.size() : this.f71163j.size() : arrayList.size();
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.message_notice_UnreadSmsReminder) + size + getString(C8207R.string.message_notice_Unread));
        customerDialog.m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC19437b());
        customerDialog.show();
    }

    /* renamed from: ja */
    public final void m76624ja() {
        ArrayList<ContactPersonInfo> arrayList = this.f71163j;
        if (arrayList == null) {
            return;
        }
        int size = this.f71177x == null ? this.f71179z.isChecked() ? this.f71171r - this.f71164k.size() : this.f71163j.size() : arrayList.size();
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(String.format(getString(C8207R.string.message_notice_UnreadWxReminder), Integer.valueOf(size)));
        customerDialog.m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC19440e());
        customerDialog.show();
    }

    /* renamed from: ma */
    public final void m76625ma() {
        if (this.f71162i == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f71162i.size(); i11++) {
            ContactPersonInfo contactPersonInfo = this.f71162i.get(i11);
            String pic = contactPersonInfo.getPic();
            if (pic != null && pic.contains("psize=100_100c")) {
                contactPersonInfo.setPic(pic.replace("psize=100_100c", "psize=" + ((int) C6514d.m23592a(C6759c.m24570a(), 60.0f)) + "_" + ((int) C6514d.m23592a(C6759c.m24570a(), 60.0f)) + "c"));
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("selectedItems", this.f71163j);
        intent.putParcelableArrayListExtra("unselectedItems", this.f71164k);
        getActivity().setResult(0, intent);
        return super.onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f71176w.m98438q();
        C12265d.m47318b().m47320c("notice");
        super.onDestroy();
    }

    @Subscribe
    public void onFollowStatusUpdate(C37257b event) {
        C19620k0 c19620k0 = this.f71169p;
        if (c19620k0 != null) {
            c19620k0.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        super.mo926V0(listener);
        this.f71177x = listener;
    }

    /* renamed from: W9 */
    public final void m76612W9(final boolean isRefresh) {
        String str;
        String str2;
        if (C26119y.m106919e0(getContext()) || this.f71167n == null) {
            return;
        }
        this.f71166m.setVisibility(0);
        this.f71156F.setVisibility(8);
        this.f71165l.setVisibility(8);
        if (isRefresh) {
            this.f71160J = 1;
        }
        NoticeViewModel noticeViewModel = this.f71158H;
        String str3 = this.f71167n.getId() + "";
        String uuid = this.f71167n.getUuid();
        String idCode = this.f71167n.getIdCode();
        if (this.f71168o) {
            str = "1";
        } else {
            str = "0";
        }
        String str4 = this.f71174u;
        if (isRefresh) {
            str2 = null;
        } else {
            str2 = this.f71159I;
        }
        noticeViewModel.m77490y(str3, uuid, idCode, str, str4, str2, "20", this.f71160J + "").observe(getViewLifecycleOwner(), new C19453r(isRefresh));
    }

    /* renamed from: Y9 */
    public final void m76613Y9() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        this.f71158H.m77462O(this.f71167n.getId() + "", this.f71167n.getIdCode(), this.f71167n.getUuid(), "0", "0", "0", "1", "0", this.f71153C, this.f71154D).observe(this, new C19442g());
    }

    /* renamed from: Z9 */
    public final void m76614Z9() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        this.f71158H.m77462O(this.f71167n.getId() + "", this.f71167n.getIdCode(), this.f71167n.getUuid(), "0", "0", "1", "0", "0", this.f71153C, this.f71154D).observe(this, new C19443h());
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100023s5(getActivity(), 65091, personInfo.getPuid(), !add);
    }

    /* renamed from: ca */
    public final void m76617ca() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        this.f71158H.m77462O(this.f71167n.getId() + "", this.f71167n.getIdCode(), this.f71167n.getUuid(), "1", "0", "0", "0", "0", this.f71153C, this.f71154D).observe(this, new C19444i());
    }

    /* renamed from: da */
    public final void m76618da() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        this.f71158H.m77462O(this.f71167n.getId() + "", this.f71167n.getIdCode(), this.f71167n.getUuid(), "0", "1", "0", "0", "0", this.f71153C, this.f71154D).observe(this, new C19445j());
    }

    /* renamed from: ea */
    public final void m76619ea() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        this.f71158H.m77462O(this.f71167n.getId() + "", this.f71167n.getIdCode(), this.f71167n.getUuid(), "0", "0", "0", "0", "1", this.f71153C, this.f71154D).observe(this, new C19441f());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f71161h = getLoaderManager();
        this.f71158H = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        this.f71175v = new C24179l(getActivity());
        this.f71176w = new C24183b(getActivity());
        Bundle arguments = getArguments();
        Object objM47321d = C12265d.m47318b().m47321d("notice");
        if (objM47321d != null) {
            this.f71167n = (NoticeInfo) objM47321d;
        }
        this.f71168o = arguments.getBoolean("read");
        this.f71174u = arguments.getString("kw");
        if (this.f71177x == null) {
            this.f71172s.addHeaderView(this.f71173t);
            this.f71179z.setChecked(true);
        } else {
            this.f71155E.setVisibility(8);
            this.f71179z.setChecked(arguments.getBoolean("allSelect"));
            this.f71163j = arguments.getParcelableArrayList("selectedItems");
            this.f71164k = arguments.getParcelableArrayList("unselectedItems");
            m76596la();
        }
        this.f71173t.setOnClickListener(new ViewOnClickListenerC19451p());
        this.f71172s.setLoadNextPageListener(new C19452q());
        this.f71172s.setOnItemClickListener(this);
        this.f71172s.mo107119c();
        this.f71166m.setVisibility(0);
        m76612W9(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65091) {
            if (resultCode == -1) {
                this.f71169p.notifyDataSetChanged();
            }
        } else if (requestCode == 2 && resultCode == 0 && data != null) {
            ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("unselectedItems");
            if (parcelableArrayListExtra != null) {
                this.f71163j.clear();
                this.f71163j.addAll(parcelableArrayListExtra);
            }
            if (parcelableArrayListExtra2 != null) {
                this.f71164k.clear();
                this.f71164k.addAll(parcelableArrayListExtra2);
            }
            m76596la();
            this.f71169p.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notify_unread, (ViewGroup) null);
        this.f71172s = (PullToRefreshAndLoadListView) viewInflate.findViewById(C8207R.id.lvUser);
        this.f71165l = (TextView) viewInflate.findViewById(C8207R.id.tvNoDataTip);
        this.f71166m = viewInflate.findViewById(C8207R.id.viewLoading);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.viewReload);
        this.f71156F = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f71156F.setOnClickListener(new ViewOnClickListenerC19446k());
        this.f71178y = (Button) viewInflate.findViewById(C8207R.id.tv_remind);
        this.f71179z = (CheckBox) viewInflate.findViewById(C8207R.id.cb_select_all);
        this.f71155E = (RelativeLayout) viewInflate.findViewById(C8207R.id.rl_title);
        Button button = (Button) viewInflate.findViewById(C8207R.id.btnLeft);
        this.f71152B = button;
        button.setOnClickListener(new ViewOnClickListenerC19447l());
        this.f71178y.setOnClickListener(new ViewOnClickListenerC19448m());
        this.f71179z.setOnCheckedChangeListener(new C19449n());
        this.f71179z.setOnClickListener(new ViewOnClickListenerC19450o());
        this.f71173t = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
        if (contactPersonInfo != null && this.f71163j != null) {
            int i11 = 0;
            if (this.f71179z.isChecked()) {
                if (this.f71164k.contains(contactPersonInfo)) {
                    while (true) {
                        if (i11 >= this.f71164k.size()) {
                            break;
                        }
                        if (contactPersonInfo.getUid().equals(this.f71164k.get(i11).getUid())) {
                            this.f71164k.remove(i11);
                            this.f71163j.add(contactPersonInfo);
                            break;
                        }
                        i11++;
                    }
                } else {
                    this.f71164k.add(contactPersonInfo);
                    this.f71163j.remove(contactPersonInfo);
                }
            } else if (this.f71163j.contains(contactPersonInfo)) {
                while (true) {
                    if (i11 >= this.f71163j.size()) {
                        break;
                    }
                    if (contactPersonInfo.getUid().equals(this.f71163j.get(i11).getUid())) {
                        this.f71163j.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                this.f71163j.add(contactPersonInfo);
            }
            m76596la();
            this.f71169p.notifyDataSetChanged();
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

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m76615aa();
        m76594ka();
    }

    /* renamed from: V9 */
    public void m76611V9() {
    }
}
