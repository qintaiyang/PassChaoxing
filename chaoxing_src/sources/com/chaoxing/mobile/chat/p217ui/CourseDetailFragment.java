package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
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
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.bean.ChatGroupPublicBean;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.C9885f3;
import com.chaoxing.mobile.chat.widget.CourseDetailFooter;
import com.chaoxing.mobile.chat.widget.CourseDetailHeader;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.fanya.p229ui.C13224v0;
import com.chaoxing.mobile.fanya.p229ui.CreateClassActivity;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.flower.C21122e;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeListView;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import p1063wv.C41243d;
import p514df.C32558k;
import p514df.C32571q0;
import p514df.C32572r;
import p638hy.C33716a;
import p693js.C35189c;
import p746lm.InterfaceC37478d;
import p784nh.C37957e;
import p963tb.C40267b;
import p983ub.C40492a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseDetailFragment extends BaseFragment implements CourseDetailHeader.InterfaceC10150c, CourseDetailFooter.InterfaceC10147b {

    /* renamed from: A */
    public static final int f31980A = 65287;

    /* renamed from: B */
    public static final int f31981B = 43777;

    /* renamed from: C */
    public static final int f31982C = 20;

    /* renamed from: D */
    public static final int f31983D = 25;

    /* renamed from: z */
    public static final String f31984z = "CourseDetailFragment";

    /* renamed from: e */
    public TitleBarView f31985e;

    /* renamed from: f */
    public View f31986f;

    /* renamed from: g */
    public ChatCourseInfo f31987g;

    /* renamed from: h */
    public Clazz f31988h;

    /* renamed from: i */
    public EMGroup f31989i;

    /* renamed from: j */
    public SwipeListView f31990j;

    /* renamed from: k */
    public CourseDetailHeader f31991k;

    /* renamed from: l */
    public CourseDetailFooter f31992l;

    /* renamed from: m */
    public ArrayList<ContactPersonInfo> f31993m;

    /* renamed from: n */
    public ArrayList<ContactPersonInfo> f31994n;

    /* renamed from: p */
    public C9885f3 f31996p;

    /* renamed from: q */
    public C21120c f31997q;

    /* renamed from: r */
    public C35189c f31998r;

    /* renamed from: s */
    public LoaderManager f31999s;

    /* renamed from: t */
    public C24183b f32000t;

    /* renamed from: x */
    public FragmentActivity f32004x;

    /* renamed from: o */
    public List<UserFlower> f31995o = null;

    /* renamed from: u */
    public ExecutorService f32001u = Executors.newSingleThreadExecutor();

    /* renamed from: v */
    public int f32002v = 5;

    /* renamed from: w */
    public boolean f32003w = false;

    /* renamed from: y */
    public Handler f32005y = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$a */
    public class C9577a implements InterfaceC40499d<Boolean> {
        public C9577a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            CourseDetailFragment.this.f31986f.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(CourseDetailFragment.this.f32004x, "操作失败！").m23623s();
            } else {
                CourseDetailFragment.this.m36969ma(false);
                CourseDetailFragment.this.f32004x.setResult(-1);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            CourseDetailFragment.this.f31986f.setVisibility(8);
            C6518a.m23606k(CourseDetailFragment.this.f32004x, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$a0 */
    public class DialogInterfaceOnClickListenerC9578a0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9578a0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$b */
    public class C9579b implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32008a;

        /* renamed from: b */
        public final /* synthetic */ boolean f32009b;

        public C9579b(final ContactPersonInfo val$member, final boolean val$add) {
            this.f32008a = val$member;
            this.f32009b = val$add;
        }

        /* renamed from: a */
        public Boolean m37003a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f32008a.getUid());
                if (this.f32009b) {
                    EMClient.getInstance().groupManager().muteGroupMembers(CourseDetailFragment.this.f31989i.getGroupId(), arrayList, 31104000000L);
                } else {
                    EMClient.getInstance().groupManager().unMuteGroupMembers(CourseDetailFragment.this.f31989i.getGroupId(), arrayList);
                }
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM37003a = m37003a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM37003a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$b0 */
    public class DialogInterfaceOnClickListenerC9580b0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32011a;

        public DialogInterfaceOnClickListenerC9580b0(final CustomerDialog val$cd) {
            this.f32011a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32011a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$c */
    public class C9581c implements InterfaceC40499d<Boolean> {
        public C9581c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            CourseDetailFragment.this.f31986f.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(CourseDetailFragment.this.f32004x, "操作失败！").m23623s();
            } else {
                CourseDetailFragment.this.m36969ma(false);
                CourseDetailFragment.this.f32004x.setResult(-1);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            CourseDetailFragment.this.f31986f.setVisibility(8);
            C6518a.m23606k(CourseDetailFragment.this.f32004x, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$c0 */
    public class DialogInterfaceOnClickListenerC9582c0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32014a;

        public DialogInterfaceOnClickListenerC9582c0(final ContactPersonInfo val$member) {
            this.f32014a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseDetailFragment.this.m36948M9(this.f32014a, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$d */
    public class C9583d implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f32016a;

        /* renamed from: b */
        public final /* synthetic */ ContactPersonInfo f32017b;

        public C9583d(final boolean val$add, final ContactPersonInfo val$member) {
            this.f32016a = val$add;
            this.f32017b = val$member;
        }

        /* renamed from: a */
        public Boolean m37005a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (this.f32016a) {
                    EMClient.getInstance().groupManager().addGroupAdmin(CourseDetailFragment.this.f31989i.getGroupId(), this.f32017b.getUid());
                    if (this.f32017b.getMute() == 1) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.f32017b.getUid());
                        EMClient.getInstance().groupManager().unMuteGroupMembers(CourseDetailFragment.this.f31989i.getGroupId(), arrayList);
                    }
                } else {
                    EMClient.getInstance().groupManager().removeGroupAdmin(CourseDetailFragment.this.f31989i.getGroupId(), this.f32017b.getUid());
                }
                CourseDetailFragment courseDetailFragment = CourseDetailFragment.this;
                courseDetailFragment.f31989i = C8717g0.m33300o0(courseDetailFragment.f31989i.getGroupId());
                C8717g0.m33259Y(CourseDetailFragment.this.f31989i);
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM37005a = m37005a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM37005a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$e */
    public class ViewOnClickListenerC9584e implements View.OnClickListener {
        public ViewOnClickListenerC9584e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseDetailFragment.this.m36965ka();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$f */
    public class C9585f implements InterfaceC40499d<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f32020a;

        public C9585f(final List val$list_uid_not_exist) {
            this.f32020a = val$list_uid_not_exist;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<ContactPersonInfo> contactPersonInfos) {
            if (C26119y.m106919e0(CourseDetailFragment.this.getActivity())) {
                return;
            }
            CourseDetailFragment.this.f31994n.clear();
            if (contactPersonInfos != null) {
                CourseDetailFragment.this.f31994n.addAll(contactPersonInfos);
            }
            if (!this.f32020a.isEmpty()) {
                CourseDetailFragment.this.m36959da(this.f32020a);
            }
            CourseDetailFragment.this.m36971na();
            if (CourseDetailFragment.this.f31996p != null) {
                CourseDetailFragment.this.f31996p.notifyDataSetChanged();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$g */
    public class C9586g implements InterfaceC40498c<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f32022a;

        /* renamed from: b */
        public final /* synthetic */ boolean f32023b;

        /* renamed from: c */
        public final /* synthetic */ List f32024c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ArrayList val$arrayList;

            public a(final ArrayList val$arrayList) {
                this.val$arrayList = val$arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(CourseDetailFragment.this.getActivity())) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!this.val$arrayList.isEmpty() && CourseDetailFragment.this.f31994n.size() < this.val$arrayList.size()) {
                    CourseDetailFragment.this.f31994n.clear();
                    CourseDetailFragment.this.f31994n.addAll(this.val$arrayList);
                    if (CourseDetailFragment.this.f31994n.size() <= CourseDetailFragment.this.f32002v) {
                        CourseDetailFragment.this.m36971na();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9586g(final List val$list_uid, final boolean val$reLoadMemberFromWeb, final List val$list_uid_not_exist) {
            this.f32022a = val$list_uid;
            this.f32023b = val$reLoadMemberFromWeb;
            this.f32024c = val$list_uid_not_exist;
        }

        /* renamed from: a */
        public ArrayList<ContactPersonInfo> m37007a() {
            ContactPersonInfo contactPersonInfoM139874Q;
            NBSRunnableInstrumentation.preRunMethod(this);
            List list = this.f32022a;
            if (list != null && !list.isEmpty()) {
                ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
                String owner = CourseDetailFragment.this.f31989i.getOwner();
                boolean z11 = false;
                int i11 = 0;
                for (String str : this.f32022a) {
                    try {
                        contactPersonInfoM139874Q = CourseDetailFragment.this.f31998r.m139874Q(str);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        contactPersonInfoM139874Q = null;
                    }
                    if (contactPersonInfoM139874Q != null) {
                        if (C8717g0.m33269d1(CourseDetailFragment.this.f31989i, str)) {
                            contactPersonInfoM139874Q.setMute(1);
                        } else {
                            contactPersonInfoM139874Q.setMute(0);
                        }
                        if (str.equals(owner)) {
                            contactPersonInfoM139874Q.setManager(5);
                        } else if (C8717g0.m33261Z0(CourseDetailFragment.this.f31989i, str)) {
                            contactPersonInfoM139874Q.setManager(1);
                        } else {
                            contactPersonInfoM139874Q.setManager(0);
                        }
                        if (!z11 && contactPersonInfoM139874Q.isSmartService()) {
                            z11 = true;
                        }
                        arrayList.add(contactPersonInfoM139874Q);
                        if (this.f32023b) {
                            this.f32024c.add(str);
                        }
                    } else {
                        arrayList.add(CourseDetailFragment.this.m36950P9(str));
                        this.f32024c.add(str);
                    }
                    i11++;
                    if (i11 % 5 == 0) {
                        CourseDetailFragment.this.f32005y.post(new a(new ArrayList(arrayList)));
                    }
                }
                if (z11) {
                    C8768q1.m33722A2(arrayList);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayListM37007a = m37007a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM37007a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$h */
    public class RunnableC9587h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9587h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CourseDetailFragment.this.f31990j.getFirstVisiblePosition() > 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                if (CourseDetailFragment.this.f31990j.getChildAt(0).getTop() > 0) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                CourseDetailFragment.this.f31990j.m107074y();
                CourseDetailFragment.this.f31992l.f34031j.setVisibility(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$i */
    public class C9588i extends C26058b {
        public C9588i() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(CourseDetailFragment.this.f32004x) || obj == null) {
                return;
            }
            CourseDetailFragment.this.m36969ma(false);
            CourseDetailFragment.this.f32003w = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$j */
    public class DialogInterfaceOnClickListenerC9589j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9589j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseDetailFragment.this.m36991Z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$k */
    public class C9590k implements C9885f3.i {
        public C9590k() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: a */
        public void mo34783a(ContactPersonInfo delMember) {
            CourseDetailFragment.this.f31990j.m107220N();
            if (delMember == null) {
                return;
            }
            CourseDetailFragment.this.m36963ja(delMember);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: b */
        public void mo34784b(ContactPersonInfo member) {
            CourseDetailFragment.this.m36949N9(member.getUid(), true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: c */
        public void mo34785c(ContactPersonInfo member) {
            CourseDetailFragment.this.m36949N9(member.getUid(), false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: d */
        public void mo34786d(ContactPersonInfo member) {
            CourseDetailFragment.this.f31990j.m107220N();
            if (member == null) {
                return;
            }
            CourseDetailFragment.this.m36954V9(member, true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: e */
        public void mo34787e(ContactPersonInfo member) {
            CourseDetailFragment.this.f31990j.m107220N();
            if (member == null) {
                return;
            }
            CourseDetailFragment.this.m36948M9(member, false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: f */
        public void mo34788f(ContactPersonInfo member) {
            CourseDetailFragment.this.f31990j.m107220N();
            if (member == null) {
                return;
            }
            CourseDetailFragment.this.m36954V9(member, false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: g */
        public void mo34789g(ContactPersonInfo member) {
            CourseDetailFragment.this.f31990j.m107220N();
            if (member == null) {
                return;
            }
            CourseDetailFragment.this.m36961ia(member);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$l */
    public class C9591l implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String[] f32029a;

        public C9591l(final String[] val$msg) {
            this.f32029a = val$msg;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean b11) {
            if (CourseDetailFragment.this.isAdded()) {
                CourseDetailFragment.this.f31986f.setVisibility(8);
                if (b11.booleanValue()) {
                    CourseDetailFragment.this.f32004x.setResult(2);
                    CourseDetailFragment.this.f32004x.finish();
                } else if (TextUtils.isEmpty(this.f32029a[0])) {
                    C6518a.m23606k(CourseDetailFragment.this.f32004x, "退课失败...").m23623s();
                } else {
                    C6518a.m23606k(CourseDetailFragment.this.f32004x, this.f32029a[0]).m23623s();
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            CourseDetailFragment.this.f31986f.setVisibility(8);
            C6518a.m23606k(CourseDetailFragment.this.f32004x, "退课失败...").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$m */
    public class C9592m implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f32031a;

        /* renamed from: b */
        public final /* synthetic */ String[] f32032b;

        public C9592m(final String val$clazzId, final String[] val$msg) {
            this.f32031a = val$clazzId;
            this.f32032b = val$msg;
        }

        /* renamed from: a */
        public Boolean m37009a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<String> c39533e0Execute = ((InterfaceC41629a) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC41629a.class)).m168586n(this.f32031a).execute();
                if (c39533e0Execute != null && !TextUtils.isEmpty(c39533e0Execute.m160413a())) {
                    JSONObject jSONObject = new JSONObject(c39533e0Execute.m160413a());
                    boolean zOptBoolean = jSONObject.optBoolean("succ");
                    this.f32032b[0] = jSONObject.optString("msg");
                    if (zOptBoolean) {
                        EMClient.getInstance().groupManager().leaveGroup(CourseDetailFragment.this.f31989i.getGroupId());
                        ConversationFolderManager.m32731F(CourseDetailFragment.this.f32004x).m32757R(CourseDetailFragment.this.f31989i.getGroupId(), null);
                    }
                    Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return boolValueOf;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM37009a = m37009a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM37009a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$n */
    public class C9593n implements C21097f.e0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$n$a */
        public class a implements EMCallBack {
            public a() {
            }

            @Override // com.hyphenate.EMCallBack
            public void onError(int code, String error) {
                C6335d.m22919d().m23008u().mo22909i("CourseDetailFragment", "leftSlip.asyncLeaveGroup e = " + code + ";" + error);
            }

            @Override // com.hyphenate.EMCallBack
            public /* synthetic */ void onProgress(int i11, String str) {
                C33716a.m136556a(this, i11, str);
            }

            @Override // com.hyphenate.EMCallBack
            public void onSuccess() {
                C6335d.m22919d().m23008u().mo22909i("CourseDetailFragment", "leftSlip..asyncLeaveGroup");
                ConversationFolderManager.m32731F(CourseDetailFragment.this.f32004x).m32757R(CourseDetailFragment.this.f31989i.getGroupId(), null);
                CourseDetailFragment.this.f32004x.setResult(2);
                CourseDetailFragment.this.f32004x.finish();
            }
        }

        public C9593n() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.e0
        /* renamed from: a */
        public void mo37010a(Result result) {
            if (!CourseDetailFragment.this.isAdded() || result == null) {
                return;
            }
            if (result.getStatus() == 1) {
                C21097f.m83252H().m83271K(CourseDetailFragment.this.getContext(), CourseDetailFragment.this);
                EventBus.getDefault().post(new C32572r(CourseDetailFragment.this.f31987g));
                C6335d.m22919d().m23008u().mo22909i("CourseDetailFragment", "leftSlip..STATUS_SUCCESS");
                EMClient.getInstance().groupManager().asyncLeaveGroup(CourseDetailFragment.this.f31989i.getGroupId(), new a());
            }
            C6784m.m24779o(CourseDetailFragment.this.f31986f, false);
            String message = result.getMessage();
            try {
                SimpleData simpleData = (SimpleData) C41243d.m166798a().m107935r(result.getRawData(), SimpleData.class);
                if (simpleData != null) {
                    message = simpleData.getMsg();
                }
            } catch (Exception unused) {
            }
            C6518a.m23606k(CourseDetailFragment.this.getActivity(), message).m23623s();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.e0
        public void onStart() {
            C6784m.m24779o(CourseDetailFragment.this.f31986f, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$o */
    public class DialogInterfaceOnClickListenerC9594o implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9594o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseDetailFragment.this.m36993ea();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$p */
    public class C9595p implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String[] f32037a;

        public C9595p(final String[] val$msg) {
            this.f32037a = val$msg;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean b11) {
            if (CourseDetailFragment.this.isAdded()) {
                CourseDetailFragment.this.f31986f.setVisibility(8);
                if (b11.booleanValue()) {
                    ConversationFolderManager.m32731F(CourseDetailFragment.this.f32004x).m32757R(CourseDetailFragment.this.f31989i.getGroupId(), null);
                    CourseDetailFragment.this.f32004x.setResult(2);
                    CourseDetailFragment.this.f32004x.finish();
                } else if (TextUtils.isEmpty(this.f32037a[0])) {
                    C6518a.m23606k(CourseDetailFragment.this.f32004x, "解散班级失败...").m23623s();
                } else {
                    C6518a.m23606k(CourseDetailFragment.this.f32004x, this.f32037a[0]).m23623s();
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            CourseDetailFragment.this.f31986f.setVisibility(8);
            C6518a.m23606k(CourseDetailFragment.this.f32004x, "解散班级失败...").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$q */
    public class C9596q implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String[] f32039a;

        public C9596q(final String[] val$msg) {
            this.f32039a = val$msg;
        }

        /* renamed from: a */
        public Boolean m37012a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<String> c39533e0Execute = ((InterfaceC41629a) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC41629a.class)).m168596x(CourseDetailFragment.this.f31987g.getCourseid(), CourseDetailFragment.this.f31987g.getClassid(), "1").execute();
                if (c39533e0Execute != null && !TextUtils.isEmpty(c39533e0Execute.m160413a())) {
                    JSONObject jSONObject = new JSONObject(c39533e0Execute.m160413a());
                    boolean zOptBoolean = jSONObject.optBoolean("status");
                    this.f32039a[0] = jSONObject.optString("msg");
                    Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return boolValueOf;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM37012a = m37012a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM37012a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$r */
    public class C9597r implements Observer<C32518b<TData<ChatGroupPublicBean>>> {
        public C9597r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<ChatGroupPublicBean>> apiResponse) {
            if (CourseDetailFragment.this.isAdded()) {
                if (!apiResponse.m132376g()) {
                    if (apiResponse.m132373d()) {
                        CourseDetailFragment.this.m36960ga(null);
                        return;
                    }
                    return;
                }
                TData<ChatGroupPublicBean> tData = apiResponse.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    CourseDetailFragment.this.m36960ga(null);
                } else {
                    CourseDetailFragment.this.m36960ga(tData.getData());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$s */
    public class C9598s implements Observer<C32518b<DataModel>> {
        public C9598s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel dataModel = apiResponse.f125855c;
                    if (dataModel != null) {
                        if (dataModel.getResult() == 1) {
                            C6518a.m23606k(CourseDetailFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                            return;
                        } else {
                            C6518a.m23606k(CourseDetailFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                            return;
                        }
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$t */
    public class C9599t implements InterfaceC22118e {
        public C9599t() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseDetailFragment.this.m36967la();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$u */
    public class C9600u extends AbstractC22114a<DataModel> {
        public C9600u(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public DataModel mo25639c(String json) throws IOException {
            try {
                return (DataModel) C41243d.m166798a().m107935r(json, DataModel.class);
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$v */
    public class C9601v implements AdapterView.OnItemClickListener {
        public C9601v() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
            if (contactPersonInfo == null) {
                NBSActionInstrumentation.onItemClickExit();
            } else if (contactPersonInfo.getMemberType() != 0) {
                NBSActionInstrumentation.onItemClickExit();
            } else {
                CourseDetailFragment.this.m36997j8(contactPersonInfo.getUid());
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$w */
    public class C9602w implements Observer<Course> {
        public C9602w() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                CourseDetailFragment.this.f31991k.m38695s(CourseDetailFragment.this.m36990Y9(course));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$x */
    public class C9603x implements InterfaceC40499d<Void> {
        public C9603x() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            CourseDetailFragment.this.m36969ma(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$y */
    public class C9604y implements InterfaceC40498c<Void> {
        public C9604y() {
        }

        /* renamed from: a */
        public Void m37018a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C8717g0.m33303p0(CourseDetailFragment.this.f31989i.getGroupId(), true);
                C8717g0.m33307r0(CourseDetailFragment.this.f31989i.getGroupId());
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22908e("CourseDetailFragment", "loadGroupInfo error", e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM37018a = m37018a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM37018a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseDetailFragment$z */
    public class DialogInterfaceOnClickListenerC9605z implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32049a;

        public DialogInterfaceOnClickListenerC9605z(final CustomerDialog val$cd) {
            this.f32049a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32049a.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m36948M9(final ContactPersonInfo member, boolean add) {
        this.f31986f.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9583d(add, member)).mo31205b(new C9581c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m36949N9(String uid, boolean add) {
        ValidateFriendActivity.m100022q5(this.f32004x, 65287, uid, !add);
    }

    /* renamed from: Q9 */
    private String m36951Q9(List<ContactPersonInfo> personInfos) {
        String strM83445a;
        if (personInfos == null || personInfos.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this.f31995o) {
            try {
                for (ContactPersonInfo contactPersonInfo : personInfos) {
                    Iterator<UserFlower> it = this.f31995o.iterator();
                    while (it.hasNext() && !TextUtils.equals(it.next().getPuid(), contactPersonInfo.getPuid())) {
                    }
                    if (!arrayList.contains(contactPersonInfo.getPuid())) {
                        arrayList.add(contactPersonInfo.getPuid());
                    }
                }
                strM83445a = C21122e.m83445a(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM83445a;
    }

    /* renamed from: T9 */
    private String m36952T9() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("chatId", this.f31989i.getGroupId());
            ChatCourseInfo chatCourseInfo = this.f31987g;
            jSONObject.put("chatName", chatCourseInfo == null ? "" : chatCourseInfo.getCoursename());
            ContactPersonInfo contactPersonInfoM139874Q = this.f31998r.m139874Q(this.f31989i.getOwner());
            if (contactPersonInfoM139874Q != null) {
                jSONObject.put("groupOwner", contactPersonInfoM139874Q.getShowName());
                jSONObject.put("groupOwnerPuid", contactPersonInfoM139874Q.getPuid());
            }
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: U9 */
    private void m36953U9(String chatID) {
        ((InterfaceC41629a) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168560W(chatID).observeForever(new C9597r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m36954V9(ContactPersonInfo member, boolean add) {
        this.f31986f.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9579b(member, add)).mo31205b(new C9577a());
    }

    /* renamed from: W9 */
    private void m36955W9() {
        ChatCourseInfo chatCourseInfo = this.f31987g;
        if (chatCourseInfo == null || !C33960f.m137137m(chatCourseInfo.getCourseid())) {
            return;
        }
        C6932e.m25629k(getContext(), this.f31987g.getCourseid(), this, new C9602w());
    }

    /* renamed from: X9 */
    private void m36956X9() {
        ChatCourseInfo chatCourseInfo = this.f31987g;
        if (chatCourseInfo == null || !chatCourseInfo.isTeacher()) {
            this.f31985e.f36798c.setText(C8207R.string.pcenter_wechat_GroupChatInfo);
        } else {
            this.f31985e.f36798c.setText(C8207R.string.pcenter_wechat_classes_info);
        }
        m36995ha(this.f31989i, AccountManager.m97946E().m97969F().getUid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m36959da(List<String> uids) {
        C24197p.m98584k(this.f32004x).m98591p("CourseDetailFragment", uids, new C9588i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m36960ga(ChatGroupPublicBean bean) {
        CourseDetailHeader courseDetailHeader = this.f31991k;
        if (courseDetailHeader != null) {
            courseDetailHeader.setTvGroupPublicContent(bean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m36961ia(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f32004x);
        customerDialog.m24858C(getString(C8207R.string.message_chat_group_add_admin, member.getShowName()));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9580b0(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9582c0(member));
        customerDialog.show();
    }

    private void initView(View view) {
        this.f31985e = (TitleBarView) view.findViewById(C8207R.id.viewTitleBar);
        this.f31986f = view.findViewById(C8207R.id.viewLoading);
        this.f31985e.f36796a.setVisibility(0);
        this.f31990j = (SwipeListView) view.findViewById(C8207R.id.lvGroupCourseUser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ja */
    public void m36963ja(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f32004x);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        customerDialog.m24858C(getString(C8207R.string.message_chat_delete_member_tag1) + name + getString(C8207R.string.message_chat_delete_member_tag2));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9605z(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_done), new DialogInterfaceOnClickListenerC9578a0());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m36965ka() {
        this.f32002v += 20;
        m36969ma(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m36967la() {
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) new C33346i().m135176k(new C9600u(this, new C9599t())).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class);
        ChatCourseInfo chatCourseInfo = this.f31987g;
        interfaceC37478d.m154094N(chatCourseInfo.courseid, chatCourseInfo.getClassid()).observe(this, new C9598s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ma */
    public void m36969ma(final boolean reLoadMemberFromWeb) {
        if (this.f31989i != null) {
            ArrayList arrayList = new ArrayList(this.f31989i.getAdminList());
            arrayList.addAll(this.f31989i.getMembers());
            ArrayList arrayList2 = new ArrayList(arrayList);
            EMGroup eMGroup = this.f31989i;
            if (eMGroup != null) {
                String owner = eMGroup.getOwner();
                arrayList2.remove(owner);
                arrayList2.add(0, owner);
            }
            this.f31991k.f34060m.setText(getString(C8207R.string.pcenter_contents_member));
            if (reLoadMemberFromWeb || !this.f32003w) {
                ArrayList arrayList3 = new ArrayList();
                C40496a.m164887c().m31224b(new C9586g(arrayList2, reLoadMemberFromWeb, arrayList3), this.f32001u).mo31205b(new C9585f(arrayList3));
                return;
            }
            this.f31993m.clear();
            if (this.f32002v >= this.f31994n.size()) {
                this.f31993m.addAll(this.f31994n);
                this.f31992l.f34028g.setVisibility(8);
                this.f31992l.f34031j.setVisibility(0);
            } else {
                this.f31993m.addAll(this.f31994n.subList(0, this.f32002v));
                this.f31992l.f34028g.setVisibility(0);
                this.f31992l.f34031j.setVisibility(8);
            }
            m36958ba(this.f31993m);
            this.f31996p.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m36971na() {
        this.f31993m.clear();
        if (this.f32002v >= this.f31989i.getAdminList().size() + this.f31989i.getMembers().size() + 1) {
            this.f31993m.addAll(this.f31994n);
            this.f31992l.f34028g.setVisibility(8);
            this.f31992l.f34031j.setVisibility(0);
        } else {
            this.f31992l.f34028g.setVisibility(0);
            this.f31992l.f34031j.setVisibility(8);
            if (this.f32002v < this.f31994n.size()) {
                this.f31993m.addAll(this.f31994n.subList(0, this.f32002v));
            } else {
                this.f31993m.addAll(this.f31994n);
            }
        }
        m36958ba(this.f31993m);
        if (this.f31989i.getAdminList().size() + this.f31989i.getMembers().size() < 5) {
            this.f32005y.postDelayed(new RunnableC9587h(), 50L);
        }
        C9885f3 c9885f3 = this.f31996p;
        if (c9885f3 != null) {
            c9885f3.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.CourseDetailFooter.InterfaceC10147b
    /* renamed from: G */
    public void mo36984G(EMGroup groupInfo, boolean dismiss) {
        if (dismiss) {
            m36987R9();
        } else {
            m36986O9();
        }
    }

    /* renamed from: O9 */
    public final void m36986O9() {
        new CustomerDialog(this.f32004x).m24858C("退课后，你将删除自己在本课的学习记录和成绩。确认退出课程？").m24867L(C8207R.string.exit_course, new DialogInterfaceOnClickListenerC9589j()).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: R9 */
    public final void m36987R9() {
        new CustomerDialog(this.f32004x).m24858C("您确定要解散班级吗？").m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC9594o()).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: S9 */
    public void m36988S9() {
        if (this.f31987g == null || this.f31988h == null) {
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f31987g.courseid);
        bundle.putString("clazzid", this.f31988h.getId());
        bundle.putString("clazzname", this.f31988h.name);
        bundle.putString("title", getResources().getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: Y9 */
    public final boolean m36990Y9(Course course) {
        return course.charge == 1 || course.isMirror == 1;
    }

    /* renamed from: Z9 */
    public final void m36991Z9() {
        if (this.f31987g == null) {
            C6335d.m22919d().m23008u().mo22909i("CourseDetailFragment", "leftSlip.. e");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("CourseDetailFragment", "leftSlip.." + this.f31987g.courseid + " ;class =" + this.f31987g.classid);
        C21097f.m83252H().m83298u(this.f31987g, new C9593n(), getContext(), this);
    }

    /* renamed from: ca */
    public void m36992ca() {
        if (this.f31989i == null) {
            C6335d.m22919d().m23008u().mo22954v("loadGroupInfo error");
        } else {
            C40496a.m164887c().mo31222a(new C9604y()).mo31204a(this, new C9603x());
        }
    }

    /* renamed from: ea */
    public final void m36993ea() {
        this.f31986f.setVisibility(0);
        String[] strArr = new String[1];
        C40496a.m164887c().mo31222a(new C9596q(strArr)).mo31205b(new C9595p(strArr));
    }

    /* renamed from: fa */
    public final void m36994fa(String clazzId) {
        this.f31986f.setVisibility(0);
        String[] strArr = new String[1];
        C40496a.m164887c().mo31222a(new C9592m(clazzId, strArr)).mo31205b(new C9591l(strArr));
    }

    /* renamed from: ha */
    public final void m36995ha(EMGroup imGroup, String uid) {
        if (imGroup != null) {
            if (this.f31991k == null) {
                CourseDetailHeader courseDetailHeader = new CourseDetailHeader(this.f32004x, this, this.f32001u);
                this.f31991k = courseDetailHeader;
                this.f31990j.addHeaderView(courseDetailHeader);
            }
            if (this.f31992l == null) {
                CourseDetailFooter courseDetailFooter = new CourseDetailFooter(this.f32004x);
                this.f31992l = courseDetailFooter;
                this.f31990j.addFooterView(courseDetailFooter);
                this.f31992l.f34028g.setOnClickListener(new ViewOnClickListenerC9584e());
            }
            this.f31991k.setCourseDetailHeaderListener(this);
            this.f31991k.m38691o(imGroup, this.f31987g, this.f31988h);
            this.f31992l.setCourseDetailFooterListener(this);
            this.f31992l.m38676d(imGroup, this.f31987g);
            m36969ma(false);
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.CourseDetailHeader.InterfaceC10150c
    /* renamed from: j5 */
    public void mo36996j5() {
        Intent intent = new Intent(this.f32004x, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87109j3(this.f31987g.getCourseid(), this.f31987g.getClassid(), 3));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setTitle("课堂活动历史");
        intent.putExtra("webViewerParams", webViewerParams);
        this.f32004x.startActivity(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f32001u.shutdownNow();
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }

    @Override // com.chaoxing.mobile.chat.widget.CourseDetailHeader.InterfaceC10150c
    /* renamed from: r3 */
    public void mo36999r3() {
        Intent intent = new Intent(this.f32004x, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", "groupChat");
        bundle.putString("sourceIdstr", this.f31989i.getGroupId());
        bundle.putString("sourceContent", m36952T9());
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.chat.widget.CourseDetailHeader.InterfaceC10150c
    /* renamed from: s */
    public void mo37000s() {
        Intent intent = new Intent(this.f32004x, (Class<?>) SearchImGroupMemberActivity.class);
        getArguments().putString("imGroupId", this.f31989i.getGroupId());
        intent.putExtras(getArguments());
        intent.putExtra(C10883e.f36845b, C10883e.f36854f0);
        intent.putExtra("clazzData", this.f31987g);
        startActivityForResult(intent, 43777);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateConversation(C32558k updateConversationEvent) {
        EMGroup eMGroup;
        if (this.f31991k == null || (eMGroup = this.f31989i) == null || !TextUtils.equals(eMGroup.getGroupId(), updateConversationEvent.f125917a)) {
            return;
        }
        this.f31991k.setIsNoDisturbing(this.f31989i.getGroupId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public ContactPersonInfo m36950P9(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(uid);
        return contactPersonInfo;
    }

    @Override // com.chaoxing.mobile.chat.widget.CourseDetailHeader.InterfaceC10150c
    /* renamed from: O5 */
    public void mo36985O5() {
        C6934g c6934gM25647g = C6934g.m25647g();
        if (this.f31987g.isTeacher()) {
            c6934gM25647g.m25674q(this.f32004x, "已发放", 2, String.format(C40492a.m164674J2(), this.f31987g.getCourseid()));
        } else {
            c6934gM25647g.m25674q(this.f32004x, getString(C8207R.string.course_exam), 2, String.format(C40492a.m164762e2(), this.f31987g.getCourseid(), this.f31987g.getClassid()));
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.CourseDetailHeader.InterfaceC10150c
    /* renamed from: T7 */
    public void mo36989T7() {
        m36967la();
    }

    /* renamed from: j8 */
    public void m36997j8(String uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId);
        intentM101055b.putExtra("extroInfo", m36952T9());
        intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
        intentM101055b.putExtra("clazzData", this.f31987g);
        startActivity(intentM101055b);
    }

    @Override // com.chaoxing.mobile.chat.widget.CourseDetailHeader.InterfaceC10150c
    /* renamed from: m1 */
    public void mo36998m1(ChatGroupPublicBean bean) {
        C6335d.m22919d().m23008u().mo22935D("onGroupPublic.." + bean);
        if (bean != null && !TextUtils.isEmpty(bean.getUrl())) {
            C22799v0.m91521c(getContext(), getString(C8207R.string.pcenter_wechat_group_public), bean.getUrl(), 0);
        } else {
            C6518a.m23606k(getContext(), "数据加载失败，请稍后再试").m23623s();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f31987g = (ChatCourseInfo) getArguments().getParcelable("courseInfo");
        this.f31988h = (Clazz) getArguments().getParcelable("clazz");
        this.f31998r = C35189c.m139842N(this.f32004x);
        this.f32000t = new C24183b(getContext());
        this.f31997q = C21120c.m83426a();
        this.f31999s = this.f32004x.getSupportLoaderManager();
        this.f31995o = new ArrayList();
        this.f31993m = new ArrayList<>();
        this.f31994n = new ArrayList<>();
        ChatCourseInfo chatCourseInfo = this.f31987g;
        if (chatCourseInfo != null && !TextUtils.isEmpty(chatCourseInfo.getChatid())) {
            this.f31989i = C8717g0.m33298n0(this.f31987g.getChatid());
        }
        if (this.f31989i == null) {
            C6518a.m23606k(getActivity(), "获取详情失败！").m23623s();
            getActivity().finish();
            return;
        }
        EventBus.getDefault().register(this);
        GroupAuth groupAuth = new GroupAuth();
        if (TextUtils.equals(this.f31989i.getOwner(), AccountManager.m97946E().m97969F().getUid())) {
            groupAuth.setShowSignbanSet(1);
            groupAuth.setAddManager(1);
            this.f31990j.m107217F(SwipeListView.f100641V0);
        }
        C9885f3 c9885f3 = new C9885f3(this.f32004x, this.f31993m, groupAuth, (C37957e) null, this.f31987g);
        this.f31996p = c9885f3;
        c9885f3.m37984o(this.f31995o);
        this.f31996p.m37981l(new C9590k());
        m36956X9();
        m36955W9();
        m36992ca();
        this.f31990j.setAdapter((BaseAdapter) this.f31996p);
        this.f31990j.m107073x(false);
        this.f31990j.setOnItemClickListener(new C9601v());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65287) {
            if (resultCode == -1) {
                this.f31996p.notifyDataSetChanged();
            }
        } else if (requestCode == 43777) {
            this.f31996p.notifyDataSetChanged();
        } else if (requestCode == 25 && resultCode == -1) {
            getActivity().setResult(-1);
            getActivity().finish();
            C6335d.m22919d().m23008u().mo22909i("CourseDetailFragment", "onActivityResult updateMembers...finish..");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f32004x = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_course_detail, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        EMGroup eMGroup = this.f31989i;
        if (eMGroup != null) {
            m36953U9(eMGroup.getGroupId());
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUpdateMemberJoinedToGroupEvent(C32571q0 event) {
        EMGroup eMGroup;
        C6335d.m22919d().m23008u().mo22935D("onUpdateMemberJoinedToGroupEvent..=");
        if (event != null && (eMGroup = this.f31989i) != null && TextUtils.equals(eMGroup.getGroupId(), event.m132471a())) {
            m36969ma(true);
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.CourseDetailHeader.InterfaceC10150c
    /* renamed from: v3 */
    public void mo37001v3() {
        String chatid;
        C6335d.m22919d().m23008u().mo22909i("CourseDetailFragment", "onClickClassManager.....");
        Intent intent = new Intent(getActivity(), (Class<?>) CourseClassManagerActivity.class);
        ChatCourseInfo chatCourseInfo = this.f31987g;
        if (chatCourseInfo == null) {
            chatid = "";
        } else {
            chatid = chatCourseInfo.getChatid();
        }
        intent.putExtra(ChatTableChatsProperty.CHAT_ID, chatid);
        intent.putExtra("courseInfo", this.f31987g);
        startActivityForResult(intent, 25);
    }

    /* renamed from: aa */
    private void m36957aa(String puids) {
    }

    /* renamed from: ba */
    private void m36958ba(ArrayList<ContactPersonInfo> personInfos) {
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onClazzNameChanged(C13224v0 event) {
    }
}
