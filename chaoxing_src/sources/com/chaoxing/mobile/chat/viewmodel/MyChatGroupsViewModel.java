package com.chaoxing.mobile.chat.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8724h2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.CommonLiveData;
import com.fanzhou.loader.Result;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import java.util.concurrent.Executor;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MyChatGroupsViewModel extends AndroidViewModel {

    /* renamed from: c */
    public static final String f33598c = "MyChatGroupsViewModel";

    /* renamed from: d */
    public static boolean f33599d = true;

    /* renamed from: e */
    public static Executor f33600e = C10881c.m41487g();

    /* renamed from: a */
    public CommonLiveData<List<ConversationInfo>> f33601a;

    /* renamed from: b */
    public MutableLiveData<Result<String>> f33602b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.viewmodel.MyChatGroupsViewModel$a */
    public class RunnableC10045a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$dismiss;
        final /* synthetic */ String val$groupId;

        public RunnableC10045a(final boolean val$dismiss, final String val$groupId) {
            this.val$dismiss = val$dismiss;
            this.val$groupId = val$groupId;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (this.val$dismiss) {
                    EMClient.getInstance().groupManager().destroyGroup(this.val$groupId);
                } else {
                    EMClient.getInstance().groupManager().leaveGroup(this.val$groupId);
                }
                MyChatGroupsViewModel.this.m38377i(this.val$groupId);
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                Result result = new Result();
                result.setStatus(0);
                result.setMessage("操作失败！");
                MyChatGroupsViewModel.this.f33602b.postValue(result);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.viewmodel.MyChatGroupsViewModel$b */
    public class C10046b implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f33603a;

        public C10046b(final String val$groupId) {
            this.f33603a = val$groupId;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22909i(MyChatGroupsViewModel.f33598c, code + " = asyncExitGroup onError = " + error);
            if (code != 600 && code != 602 && code != 603) {
                Result result = new Result();
                result.setStatus(0);
                result.setMessage("操作失败！");
                MyChatGroupsViewModel.this.f33602b.postValue(result);
                return;
            }
            MyChatGroupsViewModel.this.m38377i(this.f33603a);
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22909i(MyChatGroupsViewModel.f33598c, "asyncExitGroup onSuccess");
            MyChatGroupsViewModel.this.m38377i(this.f33603a);
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.viewmodel.MyChatGroupsViewModel$c */
    public class C10047c implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f33605a;

        public C10047c(final String val$groupId) {
            this.f33605a = val$groupId;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMClient.getInstance().groupManager().loadAllGroups();
                EMClient.getInstance().groupManager().getJoinedGroupsFromServer();
                C8724h2.m33450d().m33454f();
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(MyChatGroupsViewModel.f33598c, "updateGroup e = " + e11);
            }
            MyChatGroupsViewModel.this.m38377i(this.f33605a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* renamed from: d */
    public void m38372d(final String groupId, final boolean dismiss) {
        f33600e.execute(new RunnableC10045a(dismiss, groupId));
    }

    /* renamed from: e */
    public CommonLiveData<List<ConversationInfo>> m38373e() {
        return this.f33601a;
    }

    /* renamed from: f */
    public MutableLiveData<Result<String>> m38374f() {
        return this.f33602b;
    }

    /* renamed from: i */
    public void m38377i(String groupId) {
        if (this.f33601a.getValue() == null || TextUtils.isEmpty(groupId)) {
            return;
        }
        int iM33453e = C8724h2.m33450d().m33453e(groupId);
        C6335d.m22919d().m23008u().mo22909i(f33598c, iM33453e + " = removeGroupFromList = " + groupId);
        C8768q1.m33732N0().m33829M2();
        List<ConversationInfo> value = this.f33601a.getValue();
        for (int i11 = 0; i11 < value.size(); i11++) {
            if (TextUtils.equals(groupId, value.get(i11).getId())) {
                value.remove(i11);
                this.f33601a.postValue(value);
                return;
            }
        }
    }

    /* renamed from: j */
    public final void m38378j(String kw2, boolean withOutCourseChat) {
        this.f33601a.m41415a(C8768q1.m33733O0(getApplication()).m33900q2(kw2, withOutCourseChat));
    }

    public MyChatGroupsViewModel(@NonNull Application application) {
        super(application);
        this.f33601a = new CommonLiveData<>();
        this.f33602b = new MutableLiveData<>();
    }

    /* renamed from: b */
    public final void m38370b(final String groupId, final boolean dismiss, EMCallBack callBack) {
        C6335d.m22919d().m23008u().mo22909i(f33598c, "asyncExitEMGroup = " + dismiss);
        if (dismiss) {
            EMClient.getInstance().groupManager().asyncDestroyGroup(groupId, callBack);
        } else {
            EMClient.getInstance().groupManager().asyncLeaveGroup(groupId, callBack);
        }
    }

    /* renamed from: c */
    public void m38371c(final String groupId, final boolean dismiss) {
        C6335d.m22919d().m23008u().mo22909i(f33598c, "asyncExitGroup = " + groupId + " ; " + dismiss);
        m38370b(groupId, dismiss, new C10046b(groupId));
    }

    /* renamed from: g */
    public void m38375g(String kw2, boolean withOutCourseChat) {
        if (TextUtils.isEmpty(kw2)) {
            m38376h(withOutCourseChat);
        } else {
            m38378j(kw2, withOutCourseChat);
        }
    }

    /* renamed from: h */
    public final void m38376h(boolean withOutCourseChat) {
        boolean z11;
        if (!EMClient.getInstance().isSdkInited()) {
            return;
        }
        List<EMGroup> allGroups = EMClient.getInstance().groupManager().getAllGroups();
        if (allGroups != null && allGroups.size() != 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        C6335d.m22919d().m23008u().mo22909i(f33598c, "loadGroupListloadGroupListloadGroupList = " + z11);
        this.f33601a.m41415a(C8768q1.m33733O0(getApplication()).m33870d0(z11, withOutCourseChat));
    }

    /* renamed from: k */
    public final void m38379k(String groupId) {
        C40496a.m164886b().mo31222a(new C10047c(groupId)).execute();
    }
}
