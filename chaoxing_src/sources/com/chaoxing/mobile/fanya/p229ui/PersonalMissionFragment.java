package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.course.bean.MissionLibListData;
import com.chaoxing.mobile.course.persistence.C11576f0;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.C12262a;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.FilterItemBean;
import com.chaoxing.mobile.fanya.FilterLabelBean;
import com.chaoxing.mobile.fanya.PersonalMissionAdapter;
import com.chaoxing.mobile.fanya.p229ui.C13233y0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;
import p514df.C32548f;
import p808ob.InterfaceC38124a;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PersonalMissionFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: H */
    public static final int f44358H = 20;

    /* renamed from: I */
    public static final int f44359I = 13057;

    /* renamed from: J */
    public static final int f44360J = 13058;

    /* renamed from: K */
    public static final int f44361K = 13059;

    /* renamed from: L */
    public static final int f44362L = 13314;

    /* renamed from: M */
    public static final int f44363M = 13315;

    /* renamed from: N */
    public static List<ClassTask> f44364N = new ArrayList();

    /* renamed from: h */
    public TextView f44375h;

    /* renamed from: i */
    public SwipeRecyclerView f44376i;

    /* renamed from: j */
    public View f44377j;

    /* renamed from: k */
    public TextView f44378k;

    /* renamed from: l */
    public CToolbar f44379l;

    /* renamed from: m */
    public LoadMoreFooter f44380m;

    /* renamed from: n */
    public TextView f44381n;

    /* renamed from: s */
    public PersonalMissionAdapter f44386s;

    /* renamed from: t */
    public Course f44387t;

    /* renamed from: u */
    public Clazz f44388u;

    /* renamed from: v */
    public C13233y0 f44389v;

    /* renamed from: w */
    public View f44390w;

    /* renamed from: x */
    public int f44391x;

    /* renamed from: y */
    public String f44392y;

    /* renamed from: e */
    public int f44372e = 0;

    /* renamed from: f */
    public int f44373f = 0;

    /* renamed from: g */
    public int f44374g = f44359I;

    /* renamed from: o */
    public List<ClassTask> f44382o = new ArrayList();

    /* renamed from: p */
    public List<ClassTask> f44383p = new ArrayList();

    /* renamed from: q */
    public List<ClassTask> f44384q = new ArrayList();

    /* renamed from: r */
    public List<FilterLabelBean> f44385r = new ArrayList();

    /* renamed from: z */
    public String f44393z = "";

    /* renamed from: A */
    public SwipeRecyclerView.InterfaceC32249g f44365A = new C12936j();

    /* renamed from: B */
    public InterfaceC37626h f44366B = new C12937k();

    /* renamed from: C */
    public InterfaceC37623e f44367C = new C12938l();

    /* renamed from: D */
    public Paint f44368D = new Paint();

    /* renamed from: E */
    public InterfaceC37621c f44369E = new C12939m();

    /* renamed from: F */
    public PersonalMissionAdapter.InterfaceC12247b f44370F = new C12941o();

    /* renamed from: G */
    public CToolbar.InterfaceC8173c f44371G = new C12930d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$a */
    public class DialogInterfaceOnClickListenerC12927a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassTask f44394a;

        public DialogInterfaceOnClickListenerC12927a(final ClassTask val$classTask) {
            this.f44394a = val$classTask;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            PersonalMissionFragment.this.m49972Q9(this.f44394a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$b */
    public class C12928b implements Observer<C32518b<SimpleData>> {

        /* renamed from: a */
        public final /* synthetic */ ClassTask f44396a;

        public C12928b(final ClassTask val$classTask) {
            this.f44396a = val$classTask;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SimpleData> apiResponse) {
            if (apiResponse.m132375f()) {
                PersonalMissionFragment.this.f44377j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                PersonalMissionFragment.this.f44377j.setVisibility(8);
                SimpleData simpleData = apiResponse.f125855c;
                if (simpleData != null) {
                    if (simpleData.getResult() == 1) {
                        C6518a.m23606k(PersonalMissionFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                        PersonalMissionFragment.this.m49987oa(this.f44396a);
                        return;
                    } else {
                        C6518a.m23606k(PersonalMissionFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                        return;
                    }
                }
                return;
            }
            apiResponse.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$c */
    public class C12929c extends AbstractC33340c<SimpleData> {
        public C12929c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public SimpleData mo879a(ResponseBody responseBody) throws IOException {
            return (SimpleData) C41243d.m166798a().m107935r(responseBody.string(), SimpleData.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$d */
    public class C12930d implements CToolbar.InterfaceC8173c {
        public C12930d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == PersonalMissionFragment.this.f44379l.getLeftAction()) {
                PersonalMissionFragment.this.getActivity().onBackPressed();
                C12262a.m47290b();
            } else if (view == PersonalMissionFragment.this.f44379l.getRightAction()) {
                PersonalMissionFragment.this.f44374g = PersonalMissionFragment.f44361K;
                PersonalMissionFragment.this.m49990ra();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$e */
    public class C12931e implements C13233y0.e {
        public C12931e() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13233y0.e
        /* renamed from: a */
        public void mo49994a(List<FilterLabelBean> selectList) {
            if (!PersonalMissionFragment.this.f44385r.isEmpty()) {
                PersonalMissionFragment.this.f44385r.clear();
            }
            PersonalMissionFragment.this.f44385r.addAll(selectList);
            if (!PersonalMissionFragment.this.f44383p.isEmpty()) {
                PersonalMissionFragment.this.f44383p.clear();
            }
            PersonalMissionFragment.this.f44372e = 0;
            PersonalMissionFragment.this.f44373f = 0;
            if (PersonalMissionFragment.this.f44365A != null) {
                PersonalMissionFragment.this.f44365A.mo26576b();
            }
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13233y0.e
        public void onDismiss() {
            PersonalMissionFragment.this.f44379l.getRightAction().setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$f */
    public class C12932f implements Observer<C32518b<Result>> {
        public C12932f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                PersonalMissionFragment.this.f44377j.setVisibility(0);
                PersonalMissionFragment.this.f44378k.setText(PersonalMissionFragment.this.getResources().getString(C8207R.string.loading_data_please_wait));
            } else if (apiResponse.m132376g()) {
                PersonalMissionFragment.this.f44377j.setVisibility(8);
                PersonalMissionFragment.this.m49980ba(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                PersonalMissionFragment.this.f44377j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$g */
    public class C12933g implements Observer<C32518b<Result>> {
        public C12933g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                PersonalMissionFragment.this.f44377j.setVisibility(0);
                PersonalMissionFragment.this.f44378k.setText(PersonalMissionFragment.this.getResources().getString(C8207R.string.loading_data_please_wait));
            } else if (apiResponse.m132376g()) {
                PersonalMissionFragment.this.f44377j.setVisibility(8);
                PersonalMissionFragment.this.m49979Z9(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                PersonalMissionFragment.this.f44377j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$h */
    public class C12934h implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f44403a;

        public C12934h(final boolean val$refresh) {
            this.f44403a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                PersonalMissionFragment.this.f44377j.setVisibility(0);
                PersonalMissionFragment.this.f44378k.setText(PersonalMissionFragment.this.getResources().getString(C8207R.string.loading_data_please_wait));
            } else if (apiResponse.m132376g()) {
                PersonalMissionFragment.this.f44377j.setVisibility(8);
                PersonalMissionFragment.this.m49948aa(apiResponse.f125855c, this.f44403a);
            } else if (apiResponse.m132373d()) {
                PersonalMissionFragment.this.f44377j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$i */
    public class C12935i extends RecyclerView.OnScrollListener {
        public C12935i() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            PersonalMissionFragment.this.m49950ga();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$j */
    public class C12936j implements SwipeRecyclerView.InterfaceC32249g {
        public C12936j() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            if (PersonalMissionFragment.this.f44374g == 13057) {
                PersonalMissionFragment.this.m49983ea(false);
                return;
            }
            if (PersonalMissionFragment.this.f44374g == 13059) {
                PersonalMissionFragment.this.m49982da();
            } else if (PersonalMissionFragment.this.f44374g == 13058) {
                PersonalMissionFragment personalMissionFragment = PersonalMissionFragment.this;
                personalMissionFragment.m49991sa(false, personalMissionFragment.f44392y);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$k */
    public class C12937k implements InterfaceC37626h {
        public C12937k() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            PersonalMissionFragment personalMissionFragment = PersonalMissionFragment.this;
            swipeRightMenu.m154641a(personalMissionFragment.m49947S9(personalMissionFragment.getString(C25727R.string.common_delete), PersonalMissionFragment.this.getResources().getColor(C8207R.color.common_delete)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$l */
    public class C12938l implements InterfaceC37623e {
        public C12938l() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            PersonalMissionFragment.this.m49989qa(PersonalMissionFragment.this.f44386s.m47253o(position));
            menuBridge.m154649a();
            PersonalMissionFragment.this.f44386s.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$m */
    public class C12939m implements InterfaceC37621c {
        public C12939m() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            PersonalMissionFragment.this.m49984ia(PersonalMissionFragment.this.f44386s.m47253o(adapterPosition));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$n */
    public class C12940n implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ ClassTask f44410a;

        public C12940n(final ClassTask val$classTask) {
            this.f44410a = val$classTask;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            if (this.f44410a.getActiveType() == 35) {
                PersonalMissionFragment.this.m49985ka(this.f44410a);
                return;
            }
            if (this.f44410a.getActiveType() == 5) {
                PersonalMissionFragment.this.m49951ha(this.f44410a);
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            String extraInfo = this.f44410a.getExtraInfo();
            if (C26117w.m106867s(extraInfo)) {
                return;
            }
            String strOptString = new JSONObject(extraInfo).optString("url");
            if (!C26117w.m106867s(PersonalMissionFragment.this.f44393z)) {
                webViewerParams.setPostFields(PersonalMissionFragment.this.m49973T9());
            }
            webViewerParams.setUrl(strOptString);
            webViewerParams.setUseClientTool(2);
            Intent intent = new Intent(PersonalMissionFragment.this.getActivity(), (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams);
            PersonalMissionFragment.this.startActivityForResult(intent, PersonalMissionFragment.f44363M);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$o */
    public class C12941o implements PersonalMissionAdapter.InterfaceC12247b {
        public C12941o() {
        }

        @Override // com.chaoxing.mobile.fanya.PersonalMissionAdapter.InterfaceC12247b
        /* renamed from: a */
        public boolean mo47257a(ClassTask classTask) {
            return PersonalMissionFragment.this.m49981ca(classTask);
        }

        @Override // com.chaoxing.mobile.fanya.PersonalMissionAdapter.InterfaceC12247b
        /* renamed from: b */
        public void mo47258b(boolean selected, ClassTask classTask) {
            if (!selected) {
                PersonalMissionFragment.this.m49986na(classTask);
            } else {
                if (PersonalMissionFragment.f44364N.size() >= 10) {
                    C6518a.m23606k(PersonalMissionFragment.this.getContext(), PersonalMissionFragment.this.getResources().getString(C8207R.string.max_select) + "10 " + PersonalMissionFragment.this.getResources().getString(C8207R.string.max_select_size)).m23623s();
                    PersonalMissionFragment.this.f44386s.notifyDataSetChanged();
                    return;
                }
                PersonalMissionFragment.f44364N.add(classTask);
            }
            PersonalMissionFragment.this.m49956la();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PersonalMissionFragment$p */
    public class DialogInterfaceOnClickListenerC12942p implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12942p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateMission(C32548f event) {
        m49983ea(true);
    }

    /* renamed from: P9 */
    private void m49945P9() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f44380m = loadMoreFooter;
        this.f44376i.m131409b(loadMoreFooter);
        this.f44376i.setLoadMoreView(this.f44380m);
        this.f44376i.setAutoLoadMore(true);
        this.f44380m.mo31679a(this.f44365A);
        this.f44376i.setLoadMoreListener(this.f44365A);
        this.f44380m.m31681c();
    }

    /* renamed from: R9 */
    private void m49946R9() {
        Intent intent = new Intent(getActivity(), (Class<?>) PersonalMissionSearchActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f44387t);
        bundle.putSerializable("clazz", this.f44388u);
        intent.putExtras(bundle);
        startActivityForResult(intent, f44362L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public C37627i m49947S9(String menu, int backgroundColor) {
        this.f44368D.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f44368D.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: fa */
    public static PersonalMissionFragment m49949fa(Bundle args) {
        PersonalMissionFragment personalMissionFragment = new PersonalMissionFragment();
        personalMissionFragment.setArguments(args);
        return personalMissionFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m49950ga() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f44376i.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f44386s.getItemCount() - 1 <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition <= 1) {
            this.f44380m.m31681c();
        } else {
            this.f44380m.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m49951ha(ClassTask classTask) {
        Intent intent = new Intent(getActivity(), (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f44387t);
        bundle.putParcelable("curClazz", this.f44388u);
        bundle.putString("extraInfo", this.f44393z);
        bundle.putParcelable("editClassTask", classTask);
        intent.putExtras(bundle);
        startActivityForResult(intent, f44363M);
    }

    private void initView(View rootView) {
        CToolbar cToolbar = (CToolbar) rootView.findViewById(C8207R.id.toolBar);
        this.f44379l = cToolbar;
        cToolbar.setOnActionClickListener(this.f44371G);
        this.f44379l.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        this.f44379l.getRightAction().setText(getResources().getString(C8207R.string.course_mission_filter));
        this.f44379l.getRightAction().setVisibility(0);
        this.f44379l.getTitleView().setText(getResources().getString(C8207R.string.history_mission));
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tv_save);
        this.f44375h = textView;
        textView.setOnClickListener(this);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) rootView.findViewById(C8207R.id.lv_personal_mission);
        this.f44376i = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f44376i.setOnItemClickListener(this.f44369E);
        this.f44376i.setSwipeMenuCreator(this.f44366B);
        this.f44376i.setOnItemMenuClickListener(this.f44367C);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f44390w = viewInflate;
        viewInflate.setOnClickListener(this);
        if (this.f44391x != 1) {
            this.f44379l.setVisibility(0);
            this.f44376i.m131410c(this.f44390w);
            this.f44375h.setVisibility(0);
        } else {
            this.f44375h.setVisibility(8);
            this.f44379l.setVisibility(8);
        }
        m49945P9();
        this.f44376i.addOnScrollListener(new C12935i());
        PersonalMissionAdapter personalMissionAdapter = new PersonalMissionAdapter(getActivity(), this.f44382o);
        this.f44386s = personalMissionAdapter;
        this.f44376i.setAdapter(personalMissionAdapter);
        this.f44386s.m47256r(this.f44370F);
        View viewFindViewById = rootView.findViewById(C8207R.id.loading_transparent);
        this.f44377j = viewFindViewById;
        this.f44378k = (TextView) viewFindViewById.findViewById(C8207R.id.tvLoading);
        this.f44377j.setVisibility(8);
        this.f44381n = (TextView) rootView.findViewById(C8207R.id.tvTip);
        m49956la();
    }

    /* renamed from: ja */
    private void m49953ja(AttChatCourse chatCourse, int from) {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putString("courseId", this.f44387t.f23564id);
        bundle.putString("classId", this.f44388u.f23564id);
        bundle.putInt("from", from);
        bundle.putString("aid", chatCourse.getAid() + "");
        C8107h.m31046a(getContext(), EditorForTaskFragment.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m49956la() {
        this.f44375h.setVisibility(0);
        if (f44364N.isEmpty()) {
            this.f44375h.setText(getResources().getString(C8207R.string.positive));
            this.f44375h.setBackground(getResources().getDrawable(C8207R.drawable.bg_rect_eff0f2));
            this.f44375h.setTextColor(Color.parseColor("#727375"));
            return;
        }
        this.f44375h.setText(getResources().getString(C8207R.string.class_mission_positive) + " " + f44364N.size() + ")");
        this.f44375h.setBackground(getResources().getDrawable(C8207R.drawable.bg_rect_0099ff));
        this.f44375h.setTextColor(getResources().getColor(C8207R.color.white));
    }

    /* renamed from: ma */
    private void m49958ma() {
        if (!this.f44382o.isEmpty()) {
            this.f44381n.setVisibility(8);
            return;
        }
        this.f44381n.setVisibility(0);
        if (this.f44374g == 13058) {
            this.f44381n.setText(C25727R.string.common_no_search_result);
        } else {
            this.f44381n.setText(getString(C8207R.string.mission_lib_empty_tips));
        }
    }

    /* renamed from: T9 */
    public final HashMap<String, String> m49973T9() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject(this.f44393z);
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                if (C33960f.m137137m(str)) {
                    linkedHashMap.put(str, jSONObject.optString(str));
                }
            }
            return linkedHashMap;
        } catch (Exception e11) {
            e11.printStackTrace();
            return linkedHashMap;
        }
    }

    /* renamed from: W9 */
    public ArrayList<ClassTask> m49976W9() {
        return (ArrayList) f44364N;
    }

    /* renamed from: X9 */
    public final String m49977X9(List<FilterLabelBean> selectList) {
        String str = "";
        if (selectList != null && !selectList.isEmpty()) {
            for (FilterLabelBean filterLabelBean : selectList) {
                if (filterLabelBean.getType() == 2) {
                    for (int i11 = 0; i11 < filterLabelBean.getFilterList().size(); i11++) {
                        FilterItemBean filterItemBean = filterLabelBean.getFilterList().get(i11);
                        if (filterItemBean.isChecked()) {
                            str = filterItemBean.getTimeType() == -1 ? str + "0," : str + filterItemBean.getTimeType() + ",";
                        }
                    }
                }
            }
        }
        return !C26117w.m106865q(str) ? str.substring(0, str.lastIndexOf(",")) : str;
    }

    /* renamed from: Y9 */
    public final String m49978Y9(ClassTask classTask) {
        return classTask.getAid() + "";
    }

    /* renamed from: ca */
    public final boolean m49981ca(ClassTask classTask) {
        Iterator<ClassTask> it = f44364N.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(it.next().getAid(), classTask.getAid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: da */
    public final void m49982da() {
        int size = (this.f44383p.size() / 20) + 1;
        this.f44373f = size;
        int i11 = this.f44372e;
        if (size <= i11 || i11 == 0) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("uid", AccountManager.m97946E().m97969F().getPuid());
            map.put("courseId", m49975V9(this.f44385r));
            map.put("courseid", this.f44387t.f23564id);
            map.put("activeType", m49974U9(this.f44385r));
            map.put("timeType", m49977X9(this.f44385r));
            map.put("pageSize", "20");
            map.put("page", this.f44373f + "");
            map.put("classId", this.f44388u.f23564id);
            C11576f0.m44454c().m44455b(map, C21883s.m87185o4()).observe(this, new C12933g());
        }
    }

    /* renamed from: ea */
    public final void m49983ea(boolean refresh) {
        int size;
        this.f44374g = f44359I;
        if (refresh) {
            this.f44372e = 0;
            size = 1;
        } else {
            size = 1 + (this.f44382o.size() / 20);
        }
        this.f44373f = size;
        int i11 = this.f44372e;
        if (size <= i11 || i11 == 0) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            String str = this.f44388u.f23564id;
            String str2 = this.f44387t.f23564id;
            C11576f0.m44454c().m44456d(C21883s.m86851R6(puid, 20, size, str, str2, str2)).observe(getViewLifecycleOwner(), new C12934h(refresh));
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        C13233y0 c13233y0 = this.f44389v;
        return c13233y0 != null && c13233y0.m50878p();
    }

    /* renamed from: ia */
    public final void m49984ia(ClassTask classTask) {
        C33968n.m137221b(new C12940n(classTask));
    }

    /* renamed from: ka */
    public final void m49985ka(ClassTask chatCourse) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C40492a.m164744b(chatCourse.getAid() + "", this.f44387t.f23564id, this.f44388u.f23564id));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        if (!C26117w.m106867s(this.f44393z)) {
            webViewerParams.setPostFields(m49973T9());
        }
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f44363M);
    }

    /* renamed from: na */
    public final void m49986na(ClassTask classTask) {
        Iterator<ClassTask> it = f44364N.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(it.next().getAid(), classTask.getAid())) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: oa */
    public final void m49987oa(ClassTask classTask) {
        Iterator<ClassTask> it = this.f44382o.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (C26117w.m106852d(it.next().getAid(), classTask.getAid())) {
                it.remove();
                break;
            }
        }
        Iterator<ClassTask> it2 = f44364N.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (C26117w.m106852d(it2.next().getAid(), classTask.getAid())) {
                it2.remove();
                break;
            }
        }
        m49956la();
        this.f44386s.notifyDataSetChanged();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        C13233y0 c13233y0 = this.f44389v;
        if (c13233y0 == null || !c13233y0.m50878p()) {
            return false;
        }
        this.f44389v.m50872j();
        return true;
    }

    /* renamed from: pa */
    public final void m49988pa() {
        if (f44364N.isEmpty()) {
            return;
        }
        C12262a.m47291c(f44364N);
        getActivity().setResult(-1);
        getActivity().finish();
    }

    /* renamed from: qa */
    public final void m49989qa(ClassTask classTask) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24879v(getResources().getString(C8207R.string.course_task_delete));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC12942p());
        customerDialog.m24869N(getResources().getString(C25727R.string.delete), new DialogInterfaceOnClickListenerC12927a(classTask));
        customerDialog.show();
    }

    /* renamed from: ra */
    public final void m49990ra() {
        this.f44379l.getRightAction().setVisibility(8);
        if (this.f44389v == null) {
            this.f44389v = new C13233y0(getActivity(), this.f44387t.f23564id);
        }
        this.f44389v.m50883u(this.f44385r, this.f44379l);
        this.f44389v.m50882t(new C12931e());
    }

    /* renamed from: sa */
    public void m49991sa(boolean isSearch, String keyword) {
        this.f44392y = keyword;
        if (isSearch) {
            if (!this.f44384q.isEmpty()) {
                this.f44384q.clear();
            }
            this.f44372e = 0;
            this.f44373f = 0;
        }
        int size = (this.f44384q.size() / 20) + 1;
        this.f44373f = size;
        int i11 = this.f44372e;
        if (size <= i11 || i11 == 0) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("uid", AccountManager.m97946E().m97969F().getPuid());
            map.put("courseId", this.f44387t.f23564id);
            map.put("courseid", this.f44387t.f23564id);
            map.put("activeType", m49974U9(this.f44385r));
            map.put("timeType", m49977X9(this.f44385r));
            map.put("pageSize", "20");
            map.put("page", this.f44373f + "");
            map.put("classId", this.f44388u.f23564id);
            map.put("keyword", keyword);
            C11576f0.m44454c().m44455b(map, C21883s.m87185o4()).observe(this, new C12932f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m49948aa(Result result, boolean refresh) {
        MissionLibListData missionLibListData = (MissionLibListData) result.getData();
        if (missionLibListData != null && missionLibListData.getResult() == 1) {
            this.f44372e = missionLibListData.getTotalPage();
            List<ClassTask> data = missionLibListData.getData();
            if (this.f44373f == 1 || refresh) {
                this.f44382o.clear();
            }
            this.f44382o.addAll(data);
            this.f44386s.notifyDataSetChanged();
            if (data.size() < 20) {
                this.f44376i.m131417o(false, false);
                this.f44380m.mo31685g(false, false);
            } else {
                this.f44373f++;
                this.f44376i.m131417o(false, true);
                this.f44380m.mo31685g(false, true);
            }
            m49950ga();
            m49958ma();
            return;
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* renamed from: Q9 */
    public final void m49972Q9(ClassTask classTask) {
        ((InterfaceC38124a) C32535s.m132429a().m135176k(new C12929c()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC38124a.class)).m156932d(m49978Y9(classTask)).observe(this, new C12928b(classTask));
    }

    /* renamed from: U9 */
    public final String m49974U9(List<FilterLabelBean> selectList) {
        Iterator<FilterLabelBean> it = selectList.iterator();
        String str = "";
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            FilterLabelBean next = it.next();
            if (next.getType() == 0 && !next.getFilterList().isEmpty()) {
                for (int i11 = 0; i11 < next.getFilterList().size(); i11++) {
                    FilterItemBean filterItemBean = next.getFilterList().get(i11);
                    if (filterItemBean.isChecked() && filterItemBean.getActiveType() != -1) {
                        str = str + filterItemBean.getActiveType() + ",";
                    }
                }
            }
        }
        if (!C26117w.m106865q(str)) {
            return str.substring(0, str.lastIndexOf(","));
        }
        return str;
    }

    /* renamed from: V9 */
    public final String m49975V9(List<FilterLabelBean> selectList) {
        Iterator<FilterLabelBean> it = selectList.iterator();
        String str = "";
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            FilterLabelBean next = it.next();
            if (next.getType() == 1 && !next.getFilterList().isEmpty()) {
                for (int i11 = 0; i11 < next.getFilterList().size(); i11++) {
                    FilterItemBean filterItemBean = next.getFilterList().get(i11);
                    if (filterItemBean.isChecked() && !Objects.equals(filterItemBean.getCourseId(), "-1")) {
                        str = str + filterItemBean.getCourseId() + ",";
                    }
                }
            }
        }
        if (!C26117w.m106865q(str)) {
            return str.substring(0, str.lastIndexOf(","));
        }
        return str;
    }

    /* renamed from: Z9 */
    public final void m49979Z9(Result result) {
        MissionLibListData missionLibListData = (MissionLibListData) result.getData();
        if (missionLibListData != null && missionLibListData.getResult() == 1) {
            this.f44372e = missionLibListData.getTotalPage();
            List<ClassTask> data = missionLibListData.getData();
            if (this.f44373f == 1) {
                this.f44383p.clear();
                this.f44382o.clear();
            }
            this.f44383p.addAll(data);
            if (data.size() < 20) {
                this.f44376i.m131417o(false, false);
                this.f44380m.mo31685g(false, false);
            } else {
                this.f44373f++;
                this.f44376i.m131417o(false, true);
                this.f44380m.mo31685g(false, true);
            }
            this.f44382o.addAll(data);
            this.f44386s.notifyDataSetChanged();
            m49950ga();
            m49958ma();
            return;
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* renamed from: ba */
    public final void m49980ba(Result result) {
        MissionLibListData missionLibListData = (MissionLibListData) result.getData();
        if (missionLibListData != null && missionLibListData.getResult() == 1) {
            this.f44372e = missionLibListData.getTotalPage();
            List<ClassTask> data = missionLibListData.getData();
            if (this.f44373f == 1) {
                this.f44384q.clear();
                this.f44382o.clear();
            }
            this.f44384q.addAll(data);
            if (data.size() < 20) {
                this.f44376i.m131417o(false, false);
                this.f44380m.mo31685g(false, false);
            } else {
                this.f44373f++;
                this.f44376i.m131417o(false, true);
                this.f44380m.mo31685g(false, true);
            }
            this.f44382o.addAll(data);
            this.f44386s.notifyDataSetChanged();
            m49950ga();
            m49958ma();
            return;
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 13314) {
            if (resultCode == -1) {
                getActivity().setResult(resultCode, data);
                getActivity().finish();
                return;
            }
            return;
        }
        if (requestCode == 13315 && resultCode == -1) {
            getActivity().setResult(resultCode, data);
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        EventBus.getDefault().register(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.tv_save) {
            m49988pa();
        } else if (v11.equals(this.f44390w)) {
            m49946R9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.activity_personal_mission_library, (ViewGroup) null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f44387t = (Course) arguments.getParcelable("course");
            this.f44388u = (Clazz) arguments.getSerializable("clazz");
            this.f44391x = arguments.getInt("from");
            this.f44393z = arguments.getString("extraInfo");
        }
        initView(viewInflate);
        if (this.f44391x == 1) {
            this.f44374g = arguments.getInt("type");
            if (!this.f44384q.isEmpty()) {
                this.f44384q.clear();
            }
            this.f44372e = 0;
            this.f44373f = 0;
        } else {
            m49983ea(false);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        f44364N.clear();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C13233y0 c13233y0 = this.f44389v;
        if (c13233y0 != null) {
            c13233y0.m50881s();
        }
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
