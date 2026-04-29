package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8730i3;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.p229ui.TeacherCourseActivity;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.C14131c0;
import com.chaoxing.mobile.group.ResponseResult;
import com.chaoxing.mobile.group.bean.AttactionBase;
import com.chaoxing.mobile.group.bean.AttactionItem;
import com.chaoxing.mobile.group.bean.CateBean;
import com.chaoxing.mobile.group.bean.CommentValudateBean;
import com.chaoxing.mobile.group.bean.ValudateBean;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.C15871g;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshListView;
import com.google.gson.JsonSyntaxException;
import com.hyphenate.chat.EMClient;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CommentValudateMsgFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: D */
    public static final String f50705D = "CommentValudateMsgFragment";

    /* renamed from: E */
    public static final int f50706E = 0;

    /* renamed from: F */
    public static final int f50707F = 1;

    /* renamed from: G */
    public static final int f50708G = 2;

    /* renamed from: H */
    public static final int f50709H = 3;

    /* renamed from: I */
    public static final int f50710I = 4;

    /* renamed from: J */
    public static final String f50711J = "from";

    /* renamed from: K */
    public static final String f50712K = "chatGroupFrom";

    /* renamed from: L */
    public static final int f50713L = 0;

    /* renamed from: M */
    public static final int f50714M = 1;

    /* renamed from: N */
    public static final int f50715N = 2;

    /* renamed from: O */
    public static final int f50716O = 10;

    /* renamed from: P */
    public static final int f50717P = 65297;

    /* renamed from: Q */
    public static final int f50718Q = 65298;

    /* renamed from: R */
    public static final int f50719R = 65299;

    /* renamed from: S */
    public static final String f50720S = "from_valuate";

    /* renamed from: A */
    public View f50721A;

    /* renamed from: e */
    public Activity f50724e;

    /* renamed from: f */
    public LoaderManager f50725f;

    /* renamed from: g */
    public PullToRefreshListView f50726g;

    /* renamed from: h */
    public View f50727h;

    /* renamed from: i */
    public View f50728i;

    /* renamed from: j */
    public View f50729j;

    /* renamed from: n */
    public C21120c f50733n;

    /* renamed from: o */
    public C15871g f50734o;

    /* renamed from: r */
    public ViewTopicListFooter f50737r;

    /* renamed from: s */
    public TextView f50738s;

    /* renamed from: u */
    public CToolbar f50740u;

    /* renamed from: v */
    public TextView f50741v;

    /* renamed from: k */
    public ArrayList<UserFlower> f50730k = new ArrayList<>();

    /* renamed from: l */
    public ArrayList<CommentValudateBean> f50731l = new ArrayList<>();

    /* renamed from: m */
    public ArrayList<CateBean> f50732m = new ArrayList<>();

    /* renamed from: p */
    public int f50735p = 1;

    /* renamed from: q */
    public int f50736q = 1;

    /* renamed from: t */
    public List<AttactionItem> f50739t = new ArrayList();

    /* renamed from: w */
    public int f50742w = 0;

    /* renamed from: x */
    public int f50743x = 0;

    /* renamed from: y */
    public int f50744y = 0;

    /* renamed from: z */
    public boolean f50745z = false;

    /* renamed from: B */
    public Handler f50722B = new Handler();

    /* renamed from: C */
    public CToolbar.InterfaceC8173c f50723C = new C14647l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$a */
    public class RunnableC14636a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14636a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CommentValudateMsgFragment.this.f50734o != null) {
                CommentValudateMsgFragment.this.f50734o.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$b */
    public class C14637b implements InterfaceC40499d<AttactionBase> {
        public C14637b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(AttactionBase data) {
            if (CommentValudateMsgFragment.this.isAdded()) {
                if (data.getResult() != 1) {
                    C6518a.m23606k(CommentValudateMsgFragment.this.getActivity(), data.getErrorMsg()).m23623s();
                    return;
                }
                CommentValudateMsgFragment.this.f50739t.addAll(data.getData());
                CommentValudateMsgFragment.this.f50734o.notifyDataSetChanged();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$c */
    public class C14638c implements InterfaceC40498c<AttactionBase> {

        /* renamed from: a */
        public final /* synthetic */ String f50747a;

        public C14638c(final String val$url) {
            this.f50747a = val$url;
        }

        /* renamed from: a */
        public AttactionBase m56570a() {
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            AttactionBase attactionBase = new AttactionBase();
            attactionBase.setResult(0);
            attactionBase.setErrorMsg("访问网络出错！！");
            attactionBase.setData(new ArrayList());
            try {
                if (this.f50747a.isEmpty()) {
                    attactionBase.setErrorMsg("url为空");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return attactionBase;
                }
                try {
                    strM135959g = C33627c.m135959g(this.f50747a);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    strM135959g = null;
                }
                if (C26117w.m106865q(strM135959g)) {
                    attactionBase.setErrorMsg("服务端返回结果为空!!");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return attactionBase;
                }
                AttactionBase attactionBase2 = (AttactionBase) C41243d.m166798a().m107935r(strM135959g, AttactionBase.class);
                if (attactionBase2 != null) {
                    List<AttactionItem> data = attactionBase2.getData();
                    if (data != null && !data.isEmpty()) {
                        attactionBase2.setData(CommentValudateMsgFragment.this.m56557ma(data));
                    } else {
                        attactionBase2.setData(new ArrayList());
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return attactionBase2;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return attactionBase;
            } catch (JsonSyntaxException e12) {
                e12.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return attactionBase;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ AttactionBase doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AttactionBase attactionBaseM56570a = m56570a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return attactionBaseM56570a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$d */
    public class ViewOnClickListenerC14639d implements View.OnClickListener {
        public ViewOnClickListenerC14639d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CommentValudateMsgFragment.this.m56552fa();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$e */
    public class C14640e implements PullToRefreshListView.InterfaceC26152c {
        public C14640e() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            CommentValudateMsgFragment.this.f50735p = 1;
            CommentValudateMsgFragment.this.f50744y = 0;
            CommentValudateMsgFragment.this.m56559pa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$f */
    public class C14641f implements ViewTopicListFooter.InterfaceC15833c {
        public C14641f() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            if (CommentValudateMsgFragment.this.f50736q > CommentValudateMsgFragment.this.f50735p) {
                CommentValudateMsgFragment.m56528n9(CommentValudateMsgFragment.this);
                CommentValudateMsgFragment.this.m56559pa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$g */
    public class C14642g implements AbsListView.OnScrollListener {
        public C14642g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (CommentValudateMsgFragment.this.f50737r.m61057f()) {
                return;
            }
            if (totalItemCount > visibleItemCount) {
                CommentValudateMsgFragment.this.f50737r.m61059h(false, true);
            } else {
                CommentValudateMsgFragment.this.f50737r.m61059h(false, false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && CommentValudateMsgFragment.this.f50737r.getState() == 0 && CommentValudateMsgFragment.this.f50737r.m61057f()) {
                CommentValudateMsgFragment.this.f50737r.m61060i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$h */
    public class C14643h implements C15871g.t0 {
        public C14643h() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15871g.t0
        /* renamed from: a */
        public void mo56571a(final CommentValudateBean item) {
            CommentValudateMsgFragment.this.m56550da(item);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15871g.t0
        /* renamed from: b */
        public void mo56572b(CommentValudateBean item, int state) {
            CommentValudateMsgFragment.this.m56549ca(item, state);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15871g.t0
        /* renamed from: c */
        public void mo56573c(CommentValudateBean commentValudateBean, int agree) {
            if (commentValudateBean == null) {
                return;
            }
            C24204b.m98714e0();
            CommentValudateMsgFragment.this.m56568za(commentValudateBean, agree);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15871g.t0
        /* renamed from: d */
        public void mo56574d(int uid, CommentValudateBean validMsg) {
            CommentValudateMsgFragment.this.m56563ua(uid, validMsg);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15871g.t0
        /* renamed from: e */
        public void mo56575e(CommentValudateBean item) {
            if (item == null) {
                return;
            }
            if (item.getStatus() == 1) {
                CommentValudateMsgFragment.this.m56562ta(item);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(CommentValudateMsgFragment.f50705D, "onOpenChat = " + item.getStatus());
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15871g.t0
        /* renamed from: h */
        public void mo56578h(CommentValudateBean item) {
            if (item == null) {
                return;
            }
            if (item.getMsgtype() == 1) {
                CommentValudateMsgFragment.this.m56553ga(item);
                return;
            }
            if (item.getMsgtype() == 3) {
                CommentValudateMsgFragment.this.m56554ha(item);
            } else if (item.getMsgtype() == 4) {
                CommentValudateMsgFragment.this.m56553ga(item);
            } else if (item.getMsgtype() == 2) {
                CommentValudateMsgFragment.this.m56554ha(item);
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15871g.t0
        /* renamed from: f */
        public void mo56576f(CommentValudateBean commentValudateBean, int refule) {
            C24204b.m98716f0();
            CommentValudateMsgFragment.this.m56568za(commentValudateBean, refule);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15871g.t0
        /* renamed from: g */
        public void mo56577g(CommentValudateBean item) {
            if (item.getStatus() == 1 || item.getStatus() == 2) {
                CommentValudateMsgFragment.this.m56555ia(item);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$i */
    public class C14644i implements AdapterView.OnItemClickListener {
        public C14644i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            CommentValudateBean commentValudateBean = (CommentValudateBean) parent.getItemAtPosition(position);
            if (commentValudateBean == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (commentValudateBean.getMsgtype() != 0) {
                if (commentValudateBean.getCataid() == 2) {
                    if (commentValudateBean.getStatus() == 1 || commentValudateBean.getStatus() == 2) {
                        C14125v.m54296k(CommentValudateMsgFragment.this.getActivity(), commentValudateBean.getGid() + "", null, null);
                    }
                } else if (commentValudateBean.getCataid() == 3) {
                    if (commentValudateBean.getStatus() != 0) {
                        if (commentValudateBean.getMsgtype() == 1) {
                            CommentValudateMsgFragment.this.m56553ga(commentValudateBean);
                        } else if (commentValudateBean.getMsgtype() == 3) {
                            CommentValudateMsgFragment.this.m56554ha(commentValudateBean);
                        } else if (commentValudateBean.getMsgtype() == 4) {
                            CommentValudateMsgFragment.this.m56553ga(commentValudateBean);
                        } else if (commentValudateBean.getMsgtype() == 2) {
                            CommentValudateMsgFragment.this.m56554ha(commentValudateBean);
                        }
                    }
                } else if (commentValudateBean.getCataid() == 4 && (commentValudateBean.getStatus() == 1 || commentValudateBean.getStatus() == 2)) {
                    CommentValudateMsgFragment.this.m56555ia(commentValudateBean);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$j */
    public class C14645j implements Observer<Clazz> {
        public C14645j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Clazz clazz) {
            if (clazz != null) {
                if (clazz.course.isMirror == 1) {
                    C8528c.m32295b();
                } else {
                    C40267b.m163477b(null, null, null, null, null, null);
                }
                Intent intent = new Intent(CommentValudateMsgFragment.this.f50724e, (Class<?>) StudentCourseActivity.class);
                intent.putExtra("clazz", (Parcelable) clazz);
                intent.putExtra("knowledgeId", clazz.knowledgeId);
                intent.putExtra("from", clazz.comeFrom);
                CommentValudateMsgFragment.this.f50724e.startActivity(intent);
            }
            CommentValudateMsgFragment.this.f50745z = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$k */
    public class C14646k implements Observer<Course> {
        public C14646k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                Intent intent = new Intent(CommentValudateMsgFragment.this.f50724e, (Class<?>) TeacherCourseActivity.class);
                if (course.isMirror == 1) {
                    C8528c.m32295b();
                } else {
                    C40267b.m163477b(null, null, null, null, null, null);
                }
                C12265d.m47318b().m47322e("course", course);
                CommentValudateMsgFragment.this.f50724e.startActivity(intent);
            }
            CommentValudateMsgFragment.this.f50745z = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$l */
    public class C14647l implements CToolbar.InterfaceC8173c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$l$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                CommentValudateMsgFragment.this.m56545Y9();
            }
        }

        public C14647l() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == toolbar.getLeftAction()) {
                CommentValudateMsgFragment.this.f50724e.onBackPressed();
                return;
            }
            if (actionView == toolbar.getRightAction()) {
                CustomerDialog customerDialog = new CustomerDialog(CommentValudateMsgFragment.this.f50724e);
                if (CommentValudateMsgFragment.this.f50742w == 0) {
                    customerDialog.m24858C(CommentValudateMsgFragment.this.f50724e.getString(C8207R.string.validate_cleanall_content));
                } else {
                    customerDialog.m24858C(CommentValudateMsgFragment.this.f50724e.getString(C8207R.string.validate_cleanall_attachment_content));
                }
                customerDialog.m24869N(CommentValudateMsgFragment.this.f50724e.getString(C8207R.string.comment_clear), new a()).m24864I(CommentValudateMsgFragment.this.f50724e.getString(C8207R.string.comment_cancle), null);
                customerDialog.show();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$m */
    public class C14648m implements LoaderManager.LoaderCallbacks<TData<ResponseResult>> {
        public C14648m() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ResponseResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 3) {
                return new DepDataLoader(CommentValudateMsgFragment.this.f50724e, args, ResponseResult.class);
            }
            return null;
        }

        public /* synthetic */ C14648m(CommentValudateMsgFragment commentValudateMsgFragment, ViewOnClickListenerC14639d viewOnClickListenerC14639d) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ResponseResult>> loader, TData<ResponseResult> data) {
            CommentValudateMsgFragment.this.f50728i.setVisibility(8);
            CommentValudateMsgFragment.this.f50725f.destroyLoader(3);
            if (data.getResult() == 1) {
                CommentValudateMsgFragment.this.f50731l.clear();
                CommentValudateMsgFragment.this.m56565wa();
                C6518a.m23606k(CommentValudateMsgFragment.this.f50724e, data.getMsg()).m23623s();
                CommentValudateMsgFragment.this.f50737r.m61059h(false, false);
                CommentValudateMsgFragment.this.m56544X9();
            } else {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "清除失败";
                }
                C6518a.m23606k(CommentValudateMsgFragment.this.f50724e, errorMsg).m23623s();
            }
            CommentValudateMsgFragment.this.f50734o.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ResponseResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$n */
    public class C14649n implements LoaderManager.LoaderCallbacks<TData<ResponseResult>> {

        /* renamed from: a */
        public CommentValudateBean f50760a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ResponseResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 2) {
                return new DepDataLoader(CommentValudateMsgFragment.this.f50724e, args, ResponseResult.class);
            }
            return null;
        }

        public C14649n(CommentValudateBean message) {
            this.f50760a = message;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ResponseResult>> loader, TData<ResponseResult> data) {
            CommentValudateMsgFragment.this.f50728i.setVisibility(8);
            CommentValudateMsgFragment.this.f50725f.destroyLoader(2);
            if (data.getResult() == 1) {
                CommentValudateMsgFragment.this.f50731l.remove(this.f50760a);
                CommentValudateMsgFragment.this.m56544X9();
                C6518a.m23606k(CommentValudateMsgFragment.this.f50724e, data.getMsg()).m23623s();
                if (CommentValudateMsgFragment.this.m56558oa()) {
                    CommentValudateMsgFragment.this.f50737r.m61059h(false, false);
                }
            } else {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "删除失败";
                }
                C6518a.m23606k(CommentValudateMsgFragment.this.f50724e, errorMsg).m23623s();
            }
            CommentValudateMsgFragment.this.f50734o.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ResponseResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$o */
    public class C14650o implements LoaderManager.LoaderCallbacks<TData<ResponseResult>> {

        /* renamed from: a */
        public CommentValudateBean f50762a;

        /* renamed from: b */
        public int f50763b;

        /* renamed from: b */
        public final boolean m56584b(CommentValudateBean bean) {
            boolean z11 = false;
            if (bean == null) {
                return false;
            }
            if (bean.getCataid() == 2 && bean.getMsgtype() == 1) {
                z11 = true;
            }
            C6335d.m22919d().m23008u().mo22909i(CommentValudateMsgFragment.f50705D, "openGroup = " + z11);
            return z11;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ResponseResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 1) {
                return new DepDataLoader(CommentValudateMsgFragment.this.f50724e, args, ResponseResult.class);
            }
            return null;
        }

        public C14650o(CommentValudateBean message, int response) {
            this.f50762a = message;
            this.f50763b = response;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ResponseResult>> loader, TData<ResponseResult> data) {
            CommentValudateMsgFragment.this.f50728i.setVisibility(8);
            CommentValudateMsgFragment.this.f50725f.destroyLoader(1);
            if (data == null) {
                return;
            }
            int result = data.getResult();
            if (result == 1) {
                this.f50762a.setIsread(1);
                CommentValudateMsgFragment.this.m56567ya(this.f50762a);
                C6518a.m23606k(CommentValudateMsgFragment.this.f50724e, data.getMsg()).m23623s();
                int i11 = this.f50763b;
                if (i11 == 1) {
                    this.f50762a.setStatus(1);
                    GroupManager.m53092I(CommentValudateMsgFragment.this.f50724e).m53128Y(CommentValudateMsgFragment.this.getActivity(), GroupManager.LoadMode.SYNC);
                    if (m56584b(this.f50762a)) {
                        C14125v.m54297l(CommentValudateMsgFragment.this.getActivity(), this.f50762a.getGid() + "", null, null, this.f50762a.getId() + "");
                    }
                } else if (i11 == -1) {
                    this.f50762a.setStatus(-1);
                }
            } else {
                if (result == 3) {
                    this.f50762a.setStatus(3);
                    if (this.f50762a.getCataid() == 4) {
                        CommentValudateMsgFragment.this.m56551ea(this.f50762a);
                    }
                }
                String errorMsg = data.getErrorMsg();
                if (!C26117w.m106865q(errorMsg)) {
                    C6518a.m23606k(CommentValudateMsgFragment.this.f50724e, errorMsg).m23623s();
                }
            }
            CommentValudateMsgFragment.this.f50734o.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ResponseResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommentValudateMsgFragment$p */
    public class C14651p implements LoaderManager.LoaderCallbacks<TData<Object>> {
        public C14651p() {
        }

        public /* synthetic */ C14651p(CommentValudateMsgFragment commentValudateMsgFragment, ViewOnClickListenerC14639d viewOnClickListenerC14639d) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<Object>> loader, TData<Object> data) {
            CommentValudateMsgFragment.this.f50725f.destroyLoader(0);
            CommentValudateMsgFragment.this.f50727h.setVisibility(8);
            CommentValudateMsgFragment.this.f50729j.setVisibility(8);
            CommentValudateMsgFragment.this.f50737r.m61058g();
            if (data.getResult() != 1) {
                C6518a.m23606k(CommentValudateMsgFragment.this.f50724e, data.getErrorMsg()).m23623s();
                CommentValudateMsgFragment.this.f50729j.setVisibility(0);
                return;
            }
            try {
                ValudateBean valudateBean = (ValudateBean) C41243d.m166798a().m107935r(new JSONObject(data.getJson()).getString("data"), ValudateBean.class);
                if (valudateBean != null) {
                    CommentValudateMsgFragment.this.f50735p = valudateBean.getPage();
                    CommentValudateMsgFragment.this.f50736q = valudateBean.getPageCount();
                    if (CommentValudateMsgFragment.this.f50735p == 1) {
                        CommentValudateMsgFragment.this.f50731l.clear();
                        CommentValudateMsgFragment.this.f50732m.clear();
                        if (CommentValudateMsgFragment.this.f50742w == 0) {
                            CommentValudateMsgFragment.this.m56564va(valudateBean.getNewFollowMsgCount());
                            CommentValudateMsgFragment.this.f50744y = valudateBean.getNewFollowMsgCount();
                        }
                    }
                    CommentValudateMsgFragment.this.f50731l.addAll(valudateBean.getList());
                    if (CommentValudateMsgFragment.this.f50742w == 1 && CommentValudateMsgFragment.this.f50744y != 0) {
                        CommentValudateMsgFragment.this.m56548ba(0);
                    }
                    CommentValudateMsgFragment.this.f50732m.addAll(valudateBean.getCataList());
                    CommentValudateMsgFragment commentValudateMsgFragment = CommentValudateMsgFragment.this;
                    commentValudateMsgFragment.m56561ra(commentValudateMsgFragment.f50731l);
                    if (CommentValudateMsgFragment.this.f50742w == 1) {
                        CommentValudateMsgFragment.this.m56560qa(valudateBean.getList());
                    }
                    CommentValudateMsgFragment.this.m56544X9();
                }
                if (CommentValudateMsgFragment.this.f50736q > CommentValudateMsgFragment.this.f50735p) {
                    CommentValudateMsgFragment.this.f50737r.m61059h(true, false);
                } else if (CommentValudateMsgFragment.this.f50731l == null || CommentValudateMsgFragment.this.f50731l.size() == 0 || CommentValudateMsgFragment.this.m56558oa()) {
                    CommentValudateMsgFragment.this.f50737r.m61059h(false, false);
                } else {
                    CommentValudateMsgFragment.this.f50737r.m61059h(false, true);
                }
                if (CommentValudateMsgFragment.this.f50726g.m107122f()) {
                    CommentValudateMsgFragment.this.f50726g.m107125i();
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<Object>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 0) {
                return new DepDataLoader(CommentValudateMsgFragment.this.f50724e, args, Object.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<Object>> loader) {
        }
    }

    /* renamed from: ea */
    public final void m56551ea(CommentValudateBean message) {
        for (int i11 = 0; i11 < this.f50731l.size(); i11++) {
            if (this.f50731l.get(i11).getId() == message.getId()) {
                this.f50731l.remove(i11);
                return;
            }
        }
    }

    /* renamed from: oa */
    public boolean m56558oa() {
        return false;
    }

    private void initView(View rootView) {
        CToolbar cToolbar = (CToolbar) rootView.findViewById(C8207R.id.titleBar);
        this.f50740u = cToolbar;
        cToolbar.setOnActionClickListener(this.f50723C);
        this.f50740u.setClickable(true);
        this.f50726g = (PullToRefreshListView) rootView.findViewById(C8207R.id.listview);
        this.f50727h = rootView.findViewById(C8207R.id.viewLoading);
        this.f50728i = rootView.findViewById(C8207R.id.viewLoading2);
        this.f50729j = rootView.findViewById(C8207R.id.viewReload);
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(getActivity());
        this.f50737r = viewTopicListFooter;
        viewTopicListFooter.m61059h(false, false);
        this.f50738s = (TextView) rootView.findViewById(C8207R.id.tvShowNoting);
    }

    /* renamed from: ka */
    private void m56524ka() {
        if (this.f50743x == 2) {
            this.f50740u.getTitleView().setText("小组邀请");
            this.f50738s.setText(getString(C8207R.string.validate_listview_no_invitations));
        } else if (this.f50742w == 1) {
            this.f50740u.getTitleView().setText(getString(C8207R.string.menu_book_room_newfollews));
            this.f50738s.setText("当前还没有关注信息哦");
        } else {
            this.f50740u.getTitleView().setText(this.f50724e.getString(C8207R.string.menu_book_room_validateinfo));
            this.f50738s.setText(getString(C8207R.string.validate_listview_shownothing));
        }
        this.f50740u.getRightAction().setVisibility(0);
        this.f50740u.getRightAction().setBackgroundColor(0);
        this.f50740u.getRightAction().setText(this.f50724e.getString(C8207R.string.validate_cleanall));
        this.f50740u.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
        this.f50740u.getRightAction().setVisibility(0);
        this.f50733n = C21120c.m83426a();
        C15871g c15871g = new C15871g(this.f50731l, this.f50732m, this.f50730k, getActivity(), this.f50739t);
        this.f50734o = c15871g;
        c15871g.m61182C(this.f50742w);
        this.f50726g.mo107119c();
        m56526la();
        this.f50737r.m61055d(this.f50724e.getResources().getString(C8207R.string.list_end));
        this.f50726g.addFooterView(this.f50737r);
        this.f50726g.setAdapter((BaseAdapter) this.f50734o);
        EventBus.getDefault().register(this);
        m56559pa();
    }

    /* renamed from: la */
    private void m56526la() {
        View viewInflate = LayoutInflater.from(this.f50724e).inflate(C8207R.layout.view_valudate_attachhead, (ViewGroup) null);
        this.f50741v = (TextView) viewInflate.findViewById(C8207R.id.tvReadCount);
        this.f50721A = viewInflate.findViewById(C8207R.id.headerBottomDevider);
        this.f50741v.setVisibility(8);
        viewInflate.setOnClickListener(new ViewOnClickListenerC14639d());
    }

    /* renamed from: n9 */
    public static /* synthetic */ int m56528n9(CommentValudateMsgFragment commentValudateMsgFragment) {
        int i11 = commentValudateMsgFragment.f50735p;
        commentValudateMsgFragment.f50735p = i11 + 1;
        return i11;
    }

    /* renamed from: na */
    private void m56529na() {
        this.f50729j.setOnClickListener(this);
        this.f50726g.setOnRefreshListener(new C14640e());
        this.f50737r.setTopicListFooterListener(new C14641f());
        this.f50726g.setOnScrollListener(new C14642g());
        this.f50734o.m61189J(new C14643h());
        this.f50726g.setOnItemClickListener(new C14644i());
    }

    /* renamed from: sa */
    public static CommentValudateMsgFragment m56535sa(Bundle args) {
        CommentValudateMsgFragment commentValudateMsgFragment = new CommentValudateMsgFragment();
        commentValudateMsgFragment.setArguments(args);
        return commentValudateMsgFragment;
    }

    /* renamed from: W9 */
    public final void m56543W9(String uid, boolean remove) {
        Intent intent = new Intent(this.f50724e, (Class<?>) ValidateFriendActivity.class);
        intent.putExtra("friendPid", uid);
        intent.putExtra("removeFriend", remove);
        startActivityForResult(intent, 65298);
    }

    /* renamed from: X9 */
    public final void m56544X9() {
        if (this.f50731l.size() != 0) {
            this.f50738s.setVisibility(8);
            this.f50721A.setVisibility(0);
        } else {
            m56565wa();
            this.f50738s.setVisibility(0);
            this.f50721A.setVisibility(8);
        }
    }

    /* renamed from: Z9 */
    public final String m56546Z9(List<CommentValudateBean> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            CommentValudateBean commentValudateBean = list.get(i11);
            if (commentValudateBean.getCataid() == 5) {
                int sender = commentValudateBean.getSender();
                if (!arrayList.contains(Integer.valueOf(sender))) {
                    arrayList.add(Integer.valueOf(sender));
                }
            }
        }
        if (arrayList.size() > 1) {
            for (int i12 = 0; i12 < arrayList.size() - 1; i12++) {
                sb2.append(arrayList.get(i12) + ",");
            }
            sb2.append(arrayList.get(arrayList.size() - 1));
        } else if (arrayList.size() == 1) {
            sb2.append(arrayList.get(0));
        }
        return sb2.toString();
    }

    /* renamed from: aa */
    public final String m56547aa(List<CommentValudateBean> valudate) {
        String str = "";
        if (valudate != null && !valudate.isEmpty()) {
            int size = valudate.size();
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            while (i11 < size) {
                int msgtype = valudate.get(i11).getMsgtype();
                int sender = valudate.get(i11).getCataid() == 1 ? valudate.get(i11).getSender() : 0;
                if (valudate.get(i11).getCataid() == 4) {
                    sender = valudate.get(i11).getSender();
                }
                if (msgtype == 0 || msgtype == 2 || msgtype == 3 || valudate.get(i11).getCataid() == 1 || valudate.get(i11).getCataid() == 4 || msgtype == 1) {
                    if (msgtype == 0 || msgtype == 2 || msgtype == 3 || msgtype == 1) {
                        sender = valudate.get(i11).getSender();
                    }
                    int i12 = 0;
                    while (true) {
                        if (i12 >= arrayList.size()) {
                            arrayList.add(Integer.valueOf(sender));
                            break;
                        }
                        if (sender == ((Integer) arrayList.get(i12)).intValue()) {
                            break;
                        }
                        i12++;
                    }
                }
                i11++;
            }
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                str = str + arrayList.get(i13) + ",";
            }
            if (!C26117w.m106865q(str)) {
                return str.substring(0, str.length() - 1);
            }
        }
        return str;
    }

    /* renamed from: ba */
    public final void m56548ba(int isRead) {
        int size = this.f50744y > this.f50731l.size() ? this.f50731l.size() : this.f50744y;
        for (int i11 = 0; i11 < size; i11++) {
            this.f50731l.get(i11).setIsread(isRead);
        }
    }

    /* renamed from: ca */
    public final void m56549ca(CommentValudateBean item, int state) {
        if (state != 1) {
            if (state == 2 || state == 3) {
                m56543W9(item.getSender() + "", true);
                return;
            }
            if (state != 4) {
                return;
            }
        }
        m56543W9(item.getSender() + "", false);
    }

    /* renamed from: fa */
    public final void m56552fa() {
        Intent intent = new Intent(getActivity(), (Class<?>) CommentValidateMsgActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 1);
        bundle.putInt("unReadAttachCount", this.f50744y);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65299);
    }

    /* renamed from: ga */
    public final void m56553ga(final CommentValudateBean item) {
        if (this.f50745z) {
            return;
        }
        this.f50745z = true;
        C6932e.m25624f(this.f50724e, item.getGid(), this, new C14645j());
    }

    /* renamed from: ha */
    public final void m56554ha(final CommentValudateBean item) {
        if (this.f50745z) {
            return;
        }
        this.f50745z = true;
        C6932e.m25628j(this.f50724e, item.getGid(), new C14646k());
    }

    /* renamed from: ja */
    public final AttactionItem m56556ja(String sender) {
        for (AttactionItem attactionItem : this.f50739t) {
            if (attactionItem.getPuid().equals(sender)) {
                return attactionItem;
            }
        }
        return null;
    }

    /* renamed from: ma */
    public final List m56557ma(List<AttactionItem> temp) {
        if (temp != null && !temp.isEmpty()) {
            Iterator<AttactionItem> it = temp.iterator();
            while (it.hasNext()) {
                m56566xa(it.next());
            }
        }
        return temp;
    }

    /* renamed from: ta */
    public final void m56562ta(CommentValudateBean item) {
        if (item == null) {
            return;
        }
        C8717g0.m33233F1(getContext(), item.getGid(), item.getGname(), item.getLogos());
    }

    /* renamed from: va */
    public final void m56564va(int newFollowMsgCount) {
        String str;
        TextView textView = this.f50741v;
        if (textView == null) {
            return;
        }
        if (newFollowMsgCount == 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (newFollowMsgCount > 9999) {
            str = "9999+";
        } else {
            str = newFollowMsgCount + "";
        }
        this.f50741v.setText(str);
    }

    /* renamed from: wa */
    public final void m56565wa() {
        this.f50740u.getRightAction().setTextColor(this.f50724e.getResources().getColor(C8207R.color.open_course_gray));
        this.f50740u.getRightAction().setOnClickListener(null);
    }

    /* renamed from: ya */
    public final void m56567ya(CommentValudateBean message) {
        Iterator<CommentValudateBean> it = this.f50731l.iterator();
        while (it.hasNext()) {
            CommentValudateBean next = it.next();
            if (next.getId() == message.getId()) {
                next.setIsread(1);
                return;
            }
        }
    }

    /* renamed from: Y9 */
    public final void m56545Y9() {
        String strM86833Q2;
        C6335d.m22919d().m23008u().mo22909i(f50705D, "cleanAllData.");
        C24204b.m98709c();
        this.f50725f.destroyLoader(3);
        this.f50728i.setVisibility(0);
        if (this.f50743x == 2) {
            strM86833Q2 = C21883s.m86833Q2(this.f50724e, "2");
        } else if (this.f50742w == 0) {
            strM86833Q2 = C21883s.m86833Q2(this.f50724e, "3,4,5,6");
        } else {
            strM86833Q2 = C21883s.m86833Q2(this.f50724e, "5");
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86833Q2);
        this.f50725f.initLoader(3, bundle, new C14648m(this, null));
    }

    /* renamed from: da */
    public final void m56550da(CommentValudateBean item) {
        String strM86904V3;
        C6335d.m22919d().m23008u().mo22909i(f50705D, "deleteItem.");
        this.f50725f.destroyLoader(2);
        this.f50728i.setVisibility(0);
        if (this.f50743x == 2) {
            strM86904V3 = C21883s.m86904V3(this.f50724e, item.getId() + "", "2");
        } else if (this.f50742w == 0) {
            strM86904V3 = C21883s.m86904V3(this.f50724e, item.getId() + "", "3,4,5,6");
        } else {
            strM86904V3 = C21883s.m86904V3(this.f50724e, item.getId() + "", "5");
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86904V3);
        this.f50725f.initLoader(2, bundle, new C14649n(item));
    }

    /* renamed from: ia */
    public final void m56555ia(CommentValudateBean item) {
        if (EMClient.getInstance().groupManager().getGroup(item.getGid()) != null) {
            C8730i3.m33475c(this.f50724e, item.getGid(), true, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        if (requestCode == 65297) {
            if (resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("args")) != null) {
                CommentValudateBean commentValudateBean = (CommentValudateBean) bundleExtra.getParcelable("changeMsg");
                boolean z11 = bundleExtra.getBoolean("isMsgChange", false);
                boolean z12 = bundleExtra.getBoolean("isMyAttent", false);
                if (commentValudateBean != null) {
                    if (z11) {
                        Iterator<CommentValudateBean> it = this.f50731l.iterator();
                        while (it.hasNext()) {
                            CommentValudateBean next = it.next();
                            if (commentValudateBean.getId() == next.getId() && commentValudateBean.getCataid() == next.getCataid()) {
                                next.setStatus(commentValudateBean.getStatus());
                                return;
                            }
                        }
                    }
                    AttactionItem attactionItemM56556ja = m56556ja(commentValudateBean.getSender() + "");
                    if (attactionItemM56556ja != null) {
                        attactionItemM56556ja.setFollowedByMe(z12);
                        m56566xa(attactionItemM56556ja);
                    }
                    this.f50734o.notifyDataSetChanged();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65298) {
            if (resultCode == -1) {
                this.f50734o.m61213h();
                this.f50734o.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 65299 && this.f50742w == 0) {
            m56564va(0);
            m56548ba(1);
            this.f50744y = 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f50724e = activity;
        this.f50725f = getLoaderManager();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.viewReload) {
            m56559pa();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_commentvalidate, (ViewGroup) null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i11 = arguments.getInt("from", 0);
            this.f50742w = i11;
            if (i11 == 1) {
                this.f50744y = arguments.getInt("unReadAttachCount");
            }
            this.f50743x = arguments.getInt(f50712K, 0);
        }
        initView(viewInflate);
        m56524ka();
        m56529na();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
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

    /* renamed from: pa */
    public void m56559pa() {
        String strM86959Z2;
        C6335d.m22919d().m23008u().mo22909i(f50705D, "loadDate.");
        this.f50725f.destroyLoader(0);
        if (this.f50735p == 1) {
            this.f50727h.setVisibility(0);
        }
        this.f50729j.setVisibility(8);
        if (this.f50743x == 2) {
            strM86959Z2 = C21883s.m86959Z2(getActivity(), this.f50735p, 20, "2", "1");
        } else {
            int i11 = this.f50742w;
            if (i11 == 0) {
                strM86959Z2 = C21883s.m86959Z2(getActivity(), this.f50735p, 20, "3,4,5,6", "1");
            } else if (i11 == 1) {
                strM86959Z2 = C21883s.m86959Z2(getActivity(), this.f50735p, 20, "5", "1");
            } else {
                strM86959Z2 = "";
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86959Z2);
        this.f50725f.initLoader(0, bundle, new C14651p(this, null));
    }

    /* renamed from: qa */
    public final void m56560qa(List<CommentValudateBean> list) {
        String strM56546Z9 = m56546Z9(list);
        if (C26117w.m106867s(strM56546Z9)) {
            return;
        }
        C40496a.m164887c().mo31222a(new C14638c(C21883s.m87235r9(strM56546Z9, AccountManager.m97946E().m97969F().getUid()))).mo31205b(new C14637b());
    }

    /* renamed from: ua */
    public final void m56563ua(int uId, CommentValudateBean validMsg) {
        Intent intentM101054a = C24702w.m101054a(getContext(), uId + "");
        if (validMsg != null && validMsg.getMsgtype() != 3) {
            intentM101054a.putExtra("validMsg", validMsg);
        }
        startActivityForResult(intentM101054a, 65297);
    }

    @Subscribe
    public void updateValidateMsg(C14131c0 event) {
        String strM54320a = event.m54320a();
        int iM54321b = event.m54321b();
        Iterator<CommentValudateBean> it = this.f50731l.iterator();
        while (it.hasNext()) {
            CommentValudateBean next = it.next();
            if ((next.getId() + "").equals(strM54320a)) {
                next.setStatus(iM54321b);
            }
        }
        if (iM54321b == 1) {
            CommentValudateBean commentValudateBean = new CommentValudateBean();
            commentValudateBean.setId(Integer.parseInt(strM54320a));
            m56568za(commentValudateBean, 1);
        }
        View view = this.f50727h;
        if (view != null) {
            view.post(new RunnableC14636a());
        }
    }

    /* renamed from: xa */
    public final void m56566xa(AttactionItem attactionItem) {
        boolean zIsMyFollower = attactionItem.isMyFollower();
        boolean zIsFollowedByMe = attactionItem.isFollowedByMe();
        if (zIsMyFollower && zIsFollowedByMe) {
            attactionItem.setState(3);
            return;
        }
        if (zIsMyFollower && !zIsFollowedByMe) {
            attactionItem.setState(1);
        } else if (zIsFollowedByMe && !zIsMyFollower) {
            attactionItem.setState(2);
        } else {
            attactionItem.setState(4);
        }
    }

    /* renamed from: za */
    public final void m56568za(CommentValudateBean commentValudateBean, int status) {
        C6335d.m22919d().m23008u().mo22909i(f50705D, "updateValidateStatus = " + status);
        this.f50725f.destroyLoader(1);
        this.f50728i.setVisibility(0);
        String strM87198p2 = C21883s.m87198p2(getActivity(), commentValudateBean.getId() + "", status + "");
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87198p2);
        this.f50725f.initLoader(1, bundle, new C14650o(commentValudateBean, status));
    }

    /* renamed from: ra */
    public final void m56561ra(List<CommentValudateBean> valudate) {
    }
}
