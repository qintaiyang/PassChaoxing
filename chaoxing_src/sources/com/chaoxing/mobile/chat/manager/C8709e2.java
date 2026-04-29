package com.chaoxing.mobile.chat.manager;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import bf.C2964q;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.ConversationNewGroupChatDetailActivity;
import com.chaoxing.mobile.chat.p217ui.ConversationNewGroupDetailActivity;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.chat.widget.DialogC10208e0;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.notify.widget.VerifyPwdInputView;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import com.vivo.push.PushClientConstants;
import de.C32535s;
import es.C32890h;
import es.C32898p;
import ge.C33346i;
import ie.C33964j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p693js.C35189c;
import p693js.C35198l;
import p921rh.C39569b;
import p951t.C40111a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8709e2 {

    /* renamed from: h */
    public static final String f28564h = "CreateChatOrAddMemberManager";

    /* renamed from: i */
    public static final int f28565i = 1;

    /* renamed from: j */
    public static final int f28566j = 2;

    /* renamed from: k */
    public static final int f28567k = 3;

    /* renamed from: a */
    public Context f28568a;

    /* renamed from: b */
    public InterfaceC26057a f28569b;

    /* renamed from: c */
    public SelPersonInfo f28570c;

    /* renamed from: d */
    public Bundle f28571d;

    /* renamed from: e */
    public Handler f28572e = new Handler();

    /* renamed from: f */
    public String f28573f;

    /* renamed from: g */
    public b0 f28574g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$a */
    public class a implements InterfaceC40498c<TData<EMGroup>> {

        /* renamed from: a */
        public final /* synthetic */ String f28575a;

        /* renamed from: b */
        public final /* synthetic */ String f28576b;

        public a(final String val$pcode, final String val$invite) {
            this.f28575a = val$pcode;
            this.f28576b = val$invite;
        }

        /* renamed from: a */
        public TData<EMGroup> m33099a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                HashMap map = new HashMap();
                String uid = AccountManager.m97946E().m97969F().getUid();
                String puid = AccountManager.m97946E().m97969F().getPuid();
                if (!TextUtils.isEmpty(puid)) {
                    map.put("puid", puid + "");
                } else {
                    map.put("uid", uid + "");
                }
                String id2 = C8709e2.this.f28570c.list_group.get(0).getId();
                String bbsid = C8709e2.this.f28570c.list_group.get(0).getBbsid();
                if (!TextUtils.isEmpty(bbsid)) {
                    map.put("bbsid", bbsid + "");
                } else {
                    map.put("circleId", id2 + "");
                }
                map.put("pcode", this.f28575a + "");
                map.put(C10256w.f34845x, this.f28576b + "");
                C39533e0<String> c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41629a.class)).m168594v(map).execute();
                if (c39533e0Execute != null && !TextUtils.isEmpty(c39533e0Execute.m160413a())) {
                    TData<EMGroup> tDataM33084V = C8709e2.this.m33084V(c39533e0Execute.m160413a());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return tDataM33084V;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            } catch (IOException e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<EMGroup> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<EMGroup> tDataM33099a = m33099a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM33099a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$a0 */
    public class a0 implements InterfaceC40499d<TData<EMGroup>> {

        /* renamed from: a */
        public final /* synthetic */ String f28578a;

        /* renamed from: b */
        public final /* synthetic */ int f28579b;

        /* renamed from: c */
        public final /* synthetic */ int f28580c;

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<EMGroup> result) {
            EMGroup data;
            if (C26119y.m106919e0(C8709e2.this.f28568a)) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C8709e2.f28564h, "CreateGroupChatFromGroup onComplete");
            if (result != null) {
                C6335d.m22919d().m23008u().mo22909i(C8709e2.f28564h, "CreateGroupChatFromGroup res= " + result.getResult());
                if (result.getResult() == 1) {
                    data = result.getData();
                } else {
                    if (result.getResult() == -1) {
                        C8709e2.this.m33093c0(this.f28578a, this.f28579b, result.getErrorMsg());
                        return;
                    }
                    if (result.getResult() == -2) {
                        C8709e2.this.m33090a0(this.f28578a, this.f28579b);
                        return;
                    }
                    data = null;
                }
            } else {
                data = null;
            }
            String errorMsg = "操作失败";
            if (this.f28580c == 2) {
                if (data != null) {
                    if (C8709e2.this.f28574g != null) {
                        C8709e2.this.f28574g.mo33102a(data);
                    }
                    if (C8709e2.this.f28569b != null) {
                        C8709e2.this.f28569b.onPostExecute(1);
                        return;
                    }
                    return;
                }
                if (result != null && !TextUtils.isEmpty(result.getErrorMsg())) {
                    errorMsg = result.getErrorMsg();
                }
                C6518a.m23606k(C8709e2.this.f28568a, errorMsg).m23623s();
                if (C8709e2.this.f28569b != null) {
                    C8709e2.this.f28569b.onPostExecute(0);
                    return;
                }
                return;
            }
            if (data != null) {
                if (this.f28579b != 1) {
                    C8709e2.this.m33095e0(data);
                    return;
                } else {
                    if (C8709e2.this.f28569b != null) {
                        C8709e2.this.f28569b.onPostExecute(1);
                        return;
                    }
                    return;
                }
            }
            if (result != null && !TextUtils.isEmpty(result.getErrorMsg())) {
                errorMsg = result.getErrorMsg();
            }
            C6518a.m23606k(C8709e2.this.f28568a, errorMsg).m23623s();
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(0);
            }
        }

        public a0(final String val$groupName, final int val$chatCreateFrom, final int val$groupSet) {
            this.f28578a = val$groupName;
            this.f28579b = val$chatCreateFrom;
            this.f28580c = val$groupSet;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(C8709e2.this.f28568a, "操作失败").m23623s();
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$b */
    public class b implements InterfaceC40499d<TData<EMGroup>> {
        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<EMGroup> result) {
            String errorMsg;
            if (C26119y.m106919e0(C8709e2.this.f28568a)) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C8709e2.f28564h, "CreateGroupChatFromSyncGroup onComplete");
            errorMsg = "同步失败";
            if (result == null) {
                if (result != null && !TextUtils.isEmpty(result.getErrorMsg())) {
                    errorMsg = result.getErrorMsg();
                }
                C6518a.m23606k(C8709e2.this.f28568a, errorMsg).m23623s();
                if (C8709e2.this.f28569b != null) {
                    C8709e2.this.f28569b.onPostExecute(0);
                    return;
                }
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C8709e2.f28564h, "CreateGroupChatFromSyncGroup res= " + result.getResult());
            if (result.getResult() == 1) {
                if (C8709e2.this.f28569b != null) {
                    C8709e2.this.f28569b.onPostExecute(1);
                }
            } else {
                if (result.getResult() == -1) {
                    C8709e2.this.m33093c0(null, 1, result.getErrorMsg());
                    return;
                }
                if (result.getResult() == -2) {
                    C8709e2.this.m33090a0(null, 1);
                    return;
                }
                C6518a.m23606k(C8709e2.this.f28568a, TextUtils.isEmpty(result.getErrorMsg()) ? "同步失败" : result.getErrorMsg()).m23623s();
                if (C8709e2.this.f28569b != null) {
                    C8709e2.this.f28569b.onPostExecute(0);
                }
            }
        }

        public b() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(C8709e2.this.f28568a, "同步失败").m23623s();
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$b0 */
    public interface b0 {
        /* renamed from: a */
        void mo33102a(EMGroup emGroup);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$c */
    public class c implements InterfaceC40498c<TData<EMGroup>> {

        /* renamed from: a */
        public final /* synthetic */ String f28583a;

        /* renamed from: b */
        public final /* synthetic */ String f28584b;

        public c(final String val$pcode, final String val$invite) {
            this.f28583a = val$pcode;
            this.f28584b = val$invite;
        }

        /* renamed from: a */
        public TData<EMGroup> m33103a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                HashMap map = new HashMap();
                String uid = AccountManager.m97946E().m97969F().getUid();
                String puid = AccountManager.m97946E().m97969F().getPuid();
                if (!TextUtils.isEmpty(puid)) {
                    map.put("puid", puid + "");
                } else {
                    map.put("uid", uid + "");
                }
                String id2 = C8709e2.this.f28570c.list_group.get(0).getId();
                String bbsid = C8709e2.this.f28570c.list_group.get(0).getBbsid();
                if (!TextUtils.isEmpty(bbsid)) {
                    map.put("bbsid", bbsid + "");
                } else {
                    map.put("circleId", id2 + "");
                }
                map.put("pcode", this.f28583a + "");
                map.put(C10256w.f34845x, this.f28584b + "");
                C39533e0<String> c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41629a.class)).m168594v(map).execute();
                if (c39533e0Execute != null && !TextUtils.isEmpty(c39533e0Execute.m160413a())) {
                    TData<EMGroup> tDataM33084V = C8709e2.this.m33084V(c39533e0Execute.m160413a());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return tDataM33084V;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            } catch (IOException e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<EMGroup> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<EMGroup> tDataM33103a = m33103a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM33103a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$d */
    public class d implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String[] f28586a;

        /* renamed from: b */
        public final /* synthetic */ int f28587b;

        /* renamed from: c */
        public final /* synthetic */ String[] f28588c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.e2$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!TextUtils.isEmpty(d.this.f28586a[0])) {
                    C6518a.m23606k(C8709e2.this.f28568a, d.this.f28586a[0]).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public d(final String[] val$text, final int val$chatCreateFrom, final String[] val$errorMsg) {
            this.f28586a = val$text;
            this.f28587b = val$chatCreateFrom;
            this.f28588c = val$errorMsg;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            if (C26119y.m106919e0(C8709e2.this.f28568a)) {
                return;
            }
            if (emGroup == null) {
                C6518a.m23606k(C8709e2.this.f28568a, !TextUtils.isEmpty(this.f28588c[0]) ? this.f28588c[0] : "操作失败").m23623s();
                if (C8709e2.this.f28569b != null) {
                    C8709e2.this.f28569b.onPostExecute(0);
                    return;
                }
                return;
            }
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(emGroup.getGroupId());
            if (conversation == null || conversation.getAllMsgCount() == 0) {
                EMMessage eMMessageM38346a = C10041z.m38346a();
                eMMessageM38346a.setTo(emGroup.getGroupId());
                C8717g0.m33237I0(eMMessageM38346a);
            }
            C8709e2.this.f28572e.postDelayed(new a(), 100L);
            if (this.f28587b != 1) {
                C8709e2.this.m33095e0(emGroup);
            } else if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(1);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(C8709e2.this.f28568a, "操作失败").m23623s();
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$e */
    public class e implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f28590a;

        /* renamed from: b */
        public final /* synthetic */ String f28591b;

        /* renamed from: c */
        public final /* synthetic */ int f28592c;

        /* renamed from: d */
        public final /* synthetic */ String[] f28593d;

        /* renamed from: e */
        public final /* synthetic */ String[] f28594e;

        public e(final String val$deptName, final String val$invite, final int val$chatCreateFrom, final String[] val$text, final String[] val$errorMsg) {
            this.f28590a = val$deptName;
            this.f28591b = val$invite;
            this.f28592c = val$chatCreateFrom;
            this.f28593d = val$text;
            this.f28594e = val$errorMsg;
        }

        /* renamed from: a */
        public EMGroup m33105a() {
            int i11;
            C39533e0<String> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ContactsDepartmentInfo contactsDepartmentInfo = C8709e2.this.f28570c.list_dept.get(0);
                int creatorid = contactsDepartmentInfo.getCreatorid();
                ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(C8709e2.this.f28568a).m139874Q(creatorid + "");
                String str = contactPersonInfoM139874Q != null ? "[\"" + contactPersonInfoM139874Q.getPic() + "\"]" : null;
                HashMap map = new HashMap();
                map.put("owner", creatorid + "");
                map.put("groupname", this.f28590a + "");
                map.put("public", C40111a.f146200j);
                map.put("maxusers", "2000");
                map.put("approval", "false");
                map.put(C35198l.f133005g, contactsDepartmentInfo.getId() + "");
                map.put(C10256w.f34845x, this.f28591b + "");
                if (!TextUtils.isEmpty(str)) {
                    map.put("chatLogo", str);
                }
                if (!TextUtils.isEmpty(C8709e2.this.f28573f)) {
                    map.put("code", C8709e2.this.f28573f);
                }
                if (this.f28592c == 2) {
                    c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168543F(map).execute();
                } else {
                    map.put(SocialConstants.PARAM_APP_DESC, "{\"groupType\":103}");
                    c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168575f0(map).execute();
                }
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                if (e11.getErrorCode() == 201) {
                    C8717g0.m33312u0(C8709e2.this.f28568a.getApplicationContext()).m33363q1();
                }
            } catch (IOException e12) {
                e = e12;
                e.printStackTrace();
            } catch (JSONException e13) {
                e = e13;
                e.printStackTrace();
            }
            if (c39533e0Execute != null && !TextUtils.isEmpty(c39533e0Execute.m160413a())) {
                JSONObject jSONObject = new JSONObject(c39533e0Execute.m160413a());
                if (jSONObject.optInt("result", 0) == 1) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                    if (jSONObjectOptJSONObject == null) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("groupid", null);
                    this.f28593d[0] = jSONObjectOptJSONObject.optString("text");
                    if (!TextUtils.isEmpty(strOptString)) {
                        EMGroup eMGroupM33300o0 = null;
                        for (i11 = 0; i11 < 5 && (eMGroupM33300o0 = C8717g0.m33300o0(strOptString)) == null; i11++) {
                            SystemClock.sleep(C23470c.f86893b);
                        }
                        if (eMGroupM33300o0 != null) {
                            C8717g0.m33259Y(eMGroupM33300o0);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return eMGroupM33300o0;
                    }
                } else {
                    this.f28594e[0] = jSONObject.optString("errorMsg");
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM33105a = m33105a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM33105a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$f */
    public class f implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f28596a;

        /* renamed from: b */
        public final /* synthetic */ String[] f28597b;

        /* renamed from: c */
        public final /* synthetic */ String f28598c;

        /* renamed from: d */
        public final /* synthetic */ String[] f28599d;

        public f(final String val$selfId, final String[] val$resultParam, final String val$groupName, final String[] val$errorMsg) {
            this.f28596a = val$selfId;
            this.f28597b = val$resultParam;
            this.f28598c = val$groupName;
            this.f28599d = val$errorMsg;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            if (emGroup == null) {
                C6518a.m23606k(C8709e2.this.f28568a, !TextUtils.isEmpty(this.f28599d[0]) ? this.f28599d[0] : "操作失败").m23623s();
                if (C8709e2.this.f28569b != null) {
                    C8709e2.this.f28569b.onPostExecute(0);
                    return;
                }
                return;
            }
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(emGroup.getGroupId(), EMConversation.EMConversationType.GroupChat, true);
            EMLog.m113212i(C8709e2.f28564h, "createIfNotExists createGroupChat4Class = " + emGroup.getGroupId());
            if (conversation == null || conversation.getAllMsgCount() == 0) {
                EMMessage eMMessageM38346a = C10041z.m38346a();
                eMMessageM38346a.setFrom(this.f28596a);
                eMMessageM38346a.setTo(emGroup.getGroupId());
                C8717g0.m33237I0(eMMessageM38346a);
            }
            C8709e2.this.m33096f0(C8768q1.m33733O0(C8709e2.this.f28568a), emGroup, this.f28597b, this.f28598c);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(C8709e2.this.f28568a, "操作失败").m23623s();
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$g */
    public class g implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f28601a;

        /* renamed from: b */
        public final /* synthetic */ String[] f28602b;

        /* renamed from: c */
        public final /* synthetic */ String[] f28603c;

        public g(final String val$groupName, final String[] val$resultParam, final String[] val$errorMsg) {
            this.f28601a = val$groupName;
            this.f28602b = val$resultParam;
            this.f28603c = val$errorMsg;
        }

        /* renamed from: a */
        public EMGroup m33107a() {
            C39533e0<String> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                HashMap map = new HashMap();
                map.put(PushClientConstants.TAG_CLASS_NAME, this.f28601a + "");
                c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168547J(map).execute();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (c39533e0Execute != null && !TextUtils.isEmpty(c39533e0Execute.m160413a())) {
                JSONObject jSONObject = new JSONObject(c39533e0Execute.m160413a());
                int iOptInt = jSONObject.optInt("result", 0);
                String strOptString = jSONObject.optString("msg");
                if (iOptInt == 1) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C39569b.a.f143600m);
                    String strOptString2 = jSONObjectOptJSONObject.optString("chatId");
                    this.f28602b[0] = jSONObjectOptJSONObject.optString("courseid");
                    this.f28602b[1] = jSONObjectOptJSONObject.optString("clazzid");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        EMGroup eMGroupM33300o0 = null;
                        for (int i11 = 0; i11 < 5 && (eMGroupM33300o0 = C8717g0.m33300o0(strOptString2)) == null; i11++) {
                            SystemClock.sleep(C23470c.f86893b);
                        }
                        if (eMGroupM33300o0 != null) {
                            C8717g0.m33259Y(eMGroupM33300o0);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return eMGroupM33300o0;
                    }
                } else {
                    this.f28603c[0] = strOptString;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM33107a = m33107a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM33107a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$h */
    public class h extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f28605a;

        /* renamed from: b */
        public final /* synthetic */ String[] f28606b;

        /* renamed from: c */
        public final /* synthetic */ String f28607c;

        public h(final EMGroup val$emGroup, final String[] val$resultParam, final String val$groupName) {
            this.f28605a = val$emGroup;
            this.f28606b = val$resultParam;
            this.f28607c = val$groupName;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            Intent intent = new Intent(C8709e2.this.f28568a, (Class<?>) ConversationNewGroupDetailActivity.class);
            ChatCourseInfo chatCourseInfo = new ChatCourseInfo();
            chatCourseInfo.setChatid(this.f28605a.getGroupId());
            chatCourseInfo.setCourseid(this.f28606b[0]);
            chatCourseInfo.setClassid(this.f28606b[1]);
            chatCourseInfo.setCoursename(this.f28607c);
            chatCourseInfo.setIsTeacher(true);
            intent.putExtra("imGroupName", this.f28605a.getGroupId());
            intent.putExtra("courseInfo", chatCourseInfo);
            C8709e2.this.f28568a.startActivity(intent);
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$i */
    public class i implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f28609a;

        /* renamed from: b */
        public final /* synthetic */ boolean f28610b;

        /* renamed from: c */
        public final /* synthetic */ String[] f28611c;

        public i(final String val$selfId, final boolean val$isEmptyGroup, final String[] val$errorMsg) {
            this.f28609a = val$selfId;
            this.f28610b = val$isEmptyGroup;
            this.f28611c = val$errorMsg;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            if (emGroup == null) {
                C6518a.m23606k(C8709e2.this.f28568a, !TextUtils.isEmpty(this.f28611c[0]) ? this.f28611c[0] : "操作失败").m23623s();
                if (C8709e2.this.f28569b != null) {
                    C8709e2.this.f28569b.onPostExecute(0);
                    return;
                }
                return;
            }
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(emGroup.getGroupId(), EMConversation.EMConversationType.GroupChat, true);
            EMLog.m113212i(C8709e2.f28564h, "createIfNotExists createGroupChatFromCommon = " + emGroup.getGroupId());
            if (conversation == null || conversation.getAllMsgCount() == 0) {
                EMMessage eMMessageM38346a = C10041z.m38346a();
                eMMessageM38346a.setFrom(this.f28609a);
                eMMessageM38346a.setTo(emGroup.getGroupId());
                C8717g0.m33237I0(eMMessageM38346a);
            }
            if (this.f28610b) {
                C8709e2.this.m33065C(C8768q1.m33733O0(C8709e2.this.f28568a), emGroup);
            } else {
                C8709e2.this.m33095e0(emGroup);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(C8709e2.this.f28568a, "操作失败").m23623s();
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$j */
    public class j implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f28613a;

        /* renamed from: b */
        public final /* synthetic */ int f28614b;

        /* renamed from: c */
        public final /* synthetic */ String f28615c;

        /* renamed from: d */
        public final /* synthetic */ String[] f28616d;

        public j(final String val$selfId, final int val$from, final String val$groupName, final String[] val$errorMsg) {
            this.f28613a = val$selfId;
            this.f28614b = val$from;
            this.f28615c = val$groupName;
            this.f28616d = val$errorMsg;
        }

        /* renamed from: a */
        public EMGroup m33109a() {
            C39533e0<String> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                HashMap map = new HashMap();
                map.put("owner", this.f28613a + "");
                map.put("public", C40111a.f146200j);
                map.put("maxusers", "2000");
                map.put("approval", "false");
                if (this.f28614b == 2) {
                    map.put("vs", "0");
                } else {
                    map.put("vs", "1");
                }
                if (!TextUtils.isEmpty(this.f28615c)) {
                    map.put("groupname", this.f28615c);
                }
                map.put("deptids", C8709e2.this.m33077O());
                map.put("circleIds", C8709e2.this.m33078P());
                map.put(C2964q.f3067f, C8709e2.this.m33080R());
                map.put("users", C8709e2.this.m33081S());
                ArrayList arrayList = new ArrayList();
                arrayList.add(AccountManager.m97946E().m97969F().getPic());
                map.put("chatLogo", C41243d.m166798a().m107913D(arrayList));
                c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168584l(map).execute();
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                if (e11.getErrorCode() == 201) {
                    C8717g0.m33312u0(C8709e2.this.f28568a.getApplicationContext()).m33363q1();
                }
            } catch (IOException e12) {
                e = e12;
                e.printStackTrace();
            } catch (JSONException e13) {
                e = e13;
                e.printStackTrace();
            }
            if (c39533e0Execute != null && !TextUtils.isEmpty(c39533e0Execute.m160413a())) {
                JSONObject jSONObject = new JSONObject(c39533e0Execute.m160413a());
                if (jSONObject.optInt("result", 0) == 1) {
                    String strOptString = jSONObject.optJSONObject("msg").optString("groupid");
                    if (!TextUtils.isEmpty(strOptString)) {
                        EMGroup eMGroupM33300o0 = null;
                        for (int i11 = 0; i11 < 5 && (eMGroupM33300o0 = C8717g0.m33300o0(strOptString)) == null; i11++) {
                            SystemClock.sleep(C23470c.f86893b);
                        }
                        if (eMGroupM33300o0 != null) {
                            C8717g0.m33259Y(eMGroupM33300o0);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return eMGroupM33300o0;
                    }
                } else {
                    this.f28616d[0] = jSONObject.optString("errorMsg");
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM33109a = m33109a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM33109a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$k */
    public class k implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f28618a;

        public k(final CustomerDialog val$dialog) {
            this.f28618a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dlg, int which) {
            String strM24873o = this.f28618a.m24873o();
            C8709e2 c8709e2 = C8709e2.this;
            c8709e2.m33083U((Activity) c8709e2.f28568a, this.f28618a.m24874p());
            C8709e2.this.m33073K(strM24873o, true, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$l */
    public class l implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String[] f28620a;

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            if (emGroup == null) {
                C6518a.m23606k(C8709e2.this.f28568a, !TextUtils.isEmpty(this.f28620a[0]) ? this.f28620a[0] : "操作失败").m23623s();
                if (C8709e2.this.f28569b != null) {
                    C8709e2.this.f28569b.onPostExecute(0);
                    return;
                }
                return;
            }
            if (!TextUtils.isEmpty(this.f28620a[0])) {
                C6518a.m23606k(C8709e2.this.f28568a, this.f28620a[0]).m23623s();
            }
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(1);
            }
        }

        public l(final String[] val$errorMsg) {
            this.f28620a = val$errorMsg;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(C8709e2.this.f28568a, "操作失败").m23623s();
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$m */
    public class m implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ List f28622a;

        /* renamed from: b */
        public final /* synthetic */ String f28623b;

        /* renamed from: c */
        public final /* synthetic */ boolean f28624c;

        /* renamed from: d */
        public final /* synthetic */ String[] f28625d;

        public m(final List val$selectedMessages, final String val$groupId, final boolean val$classChat, final String[] val$errorMsg) {
            this.f28622a = val$selectedMessages;
            this.f28623b = val$groupId;
            this.f28624c = val$classChat;
            this.f28625d = val$errorMsg;
        }

        /* renamed from: a */
        public EMGroup m33111a() {
            C39533e0<TData<String>> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                HashMap map = new HashMap();
                map.put("deptids", C8709e2.this.m33077O());
                map.put("circleIds", C8709e2.this.m33078P());
                map.put(C2964q.f3067f, C8709e2.this.m33080R());
                map.put("users", C8709e2.this.m33081S());
                C8709e2.m33040A(map, this.f28622a);
                List listM33079Q = C8709e2.this.m33079Q(this.f28623b);
                if (listM33079Q != null && !listM33079Q.isEmpty()) {
                    map.put("chatLogo", C41243d.m166798a().m107913D(listM33079Q));
                }
                if (this.f28624c) {
                    HashMap map2 = new HashMap();
                    map2.put("chatId", this.f28623b + "");
                    String strM33082T = C8709e2.this.m33082T();
                    map2.put("userIds", strM33082T);
                    map2.put("opUser", AccountManager.m97946E().m97969F().getPuid());
                    map2.put("role", "3");
                    map2.put("enc", C33964j.m137169c(this.f28623b + strM33082T + "3uhZxJkJmck"));
                    C8709e2.m33040A(map2, this.f28622a);
                    C39533e0<String> c39533e0Execute2 = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168580i(map2).execute();
                    if (c39533e0Execute2 != null && c39533e0Execute2.m160413a() != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(c39533e0Execute2.m160413a());
                            if (jSONObject.optInt("result", 0) == 1) {
                                C33346i c33346iM132429a = C32535s.m132429a();
                                Pair<String, String> pair = C32898p.f126770a;
                                c39533e0Execute = ((InterfaceC41629a) c33346iM132429a.m135166a(new C32890h((String) pair.first, (String) pair.second)).m135168c("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168565a0(this.f28623b, "1", map).execute();
                            } else {
                                this.f28625d[0] = jSONObject.optString("msg");
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return null;
                            }
                        } catch (JSONException unused) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return null;
                        }
                    } else {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                } else {
                    C33346i c33346iM132429a2 = C32535s.m132429a();
                    Pair<String, String> pair2 = C32898p.f126770a;
                    c39533e0Execute = ((InterfaceC41629a) c33346iM132429a2.m135166a(new C32890h((String) pair2.first, (String) pair2.second)).m135168c("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168557T(this.f28623b, "1", map).execute();
                }
            } catch (HyphenateException e11) {
                e = e11;
                e.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            } catch (IOException e12) {
                e = e12;
                e.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (c39533e0Execute != null && c39533e0Execute.m160413a() != null) {
                TData<String> tDataM160413a = c39533e0Execute.m160413a();
                int result = tDataM160413a.getResult();
                if (result != 1 && result != 2) {
                    this.f28625d[0] = tDataM160413a.getErrorMsg();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                EMGroup eMGroupM33300o0 = null;
                for (int i11 = 0; i11 < 5; i11++) {
                    SystemClock.sleep(1000L);
                    eMGroupM33300o0 = C8717g0.m33300o0(this.f28623b);
                    if (eMGroupM33300o0 != null) {
                        break;
                    }
                }
                if (eMGroupM33300o0 != null) {
                    C8717g0.m33259Y(eMGroupM33300o0);
                }
                if (result == 2) {
                    this.f28625d[0] = tDataM160413a.getMsg();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return eMGroupM33300o0;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM33111a = m33111a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM33111a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$n */
    public class n implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String[] f28627a;

        public n(final String[] val$errorMsg) {
            this.f28627a = val$errorMsg;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            TData tData = new TData();
            if (emGroup != null) {
                if (!TextUtils.isEmpty(this.f28627a[0])) {
                    C6518a.m23606k(C8709e2.this.f28568a, this.f28627a[0]).m23617m(1).m23623s();
                }
                tData.setResult(1);
                if (C8709e2.this.f28569b != null) {
                    C8709e2.this.f28569b.onPostExecute(tData);
                    return;
                }
                return;
            }
            String str = !TextUtils.isEmpty(this.f28627a[0]) ? this.f28627a[0] : "操作失败";
            tData.setResult(0);
            tData.setErrorMsg(str);
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(tData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            TData tData = new TData();
            tData.setResult(0);
            tData.setErrorMsg("操作失败");
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(tData);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$o */
    public class o implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f28629a;

        /* renamed from: b */
        public final /* synthetic */ String[] f28630b;

        public o(final String val$groupId, final String[] val$errorMsg) {
            this.f28629a = val$groupId;
            this.f28630b = val$errorMsg;
        }

        /* renamed from: a */
        public EMGroup m33113a() {
            C39533e0<TData<String>> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168574f(this.f28629a).execute();
            } catch (HyphenateException e11) {
                e = e11;
                e.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            } catch (IOException e12) {
                e = e12;
                e.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (c39533e0Execute != null && c39533e0Execute.m160413a() != null) {
                TData<String> tDataM160413a = c39533e0Execute.m160413a();
                int result = tDataM160413a.getResult();
                if (result != 1 && result != 2) {
                    this.f28630b[0] = tDataM160413a.getErrorMsg();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                EMGroup eMGroupM33300o0 = null;
                for (int i11 = 0; i11 < 5 && (eMGroupM33300o0 = C8717g0.m33300o0(this.f28629a)) == null; i11++) {
                    SystemClock.sleep(C23470c.f86893b);
                }
                if (eMGroupM33300o0 != null) {
                    C8717g0.m33259Y(eMGroupM33300o0);
                }
                if (result == 2) {
                    this.f28630b[0] = tDataM160413a.getMsg();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return eMGroupM33300o0;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM33113a = m33113a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM33113a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$p */
    public class p extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C8739k2 f28632a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == 1) {
                new C15932u().m61537e(C8709e2.this.f28568a, this.f28632a.m33508n());
                C6518a.m23606k(C8709e2.this.f28568a, C8709e2.this.f28568a.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(C8709e2.this.f28568a, C8709e2.this.f28568a.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(C8709e2.this.f28568a, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(C8709e2.this.f28568a, "不能跟自己聊天").m23623s();
            }
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(1);
            }
        }

        public p(final C8739k2 val$forwardToMessageManger) {
            this.f28632a = val$forwardToMessageManger;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$q */
    public class q extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f28634a;

        public q(final EMGroup val$emGroup) {
            this.f28634a = val$emGroup;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C8709e2.this.f28571d.getInt(C10883e.f36843a) == C10883e.f36838V) {
                return;
            }
            C8709e2.this.m33094d0(this.f28634a);
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$r */
    public class r extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C8739k2 f28636a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                new C15932u().m61537e(C8709e2.this.f28568a, this.f28636a.m33508n());
                C6518a.m23606k(C8709e2.this.f28568a, C8709e2.this.f28568a.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(C8709e2.this.f28568a, C8709e2.this.f28568a.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(C8709e2.this.f28568a, "转发失败,该群聊已禁言").m23623s();
            }
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(1);
            }
        }

        public r(final C8739k2 val$forwardToMessageManger) {
            this.f28636a = val$forwardToMessageManger;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$s */
    public class s extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C8739k2 f28638a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                new C15932u().m61537e(C8709e2.this.f28568a, this.f28638a.m33508n());
                C6518a.m23606k(C8709e2.this.f28568a, C8709e2.this.f28568a.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(C8709e2.this.f28568a, C8709e2.this.f28568a.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(C8709e2.this.f28568a, "转发失败,该群聊已禁言").m23623s();
            }
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(1);
            }
        }

        public s(final C8739k2 val$forwardToMessageManger) {
            this.f28638a = val$forwardToMessageManger;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$t */
    public class t implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f28640a;

        /* renamed from: b */
        public final /* synthetic */ int f28641b;

        public t(final String val$groupName, final int val$from) {
            this.f28640a = val$groupName;
            this.f28641b = val$from;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C8709e2.this.m33090a0(this.f28640a, this.f28641b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$u */
    public class u implements DialogInterface.OnClickListener {
        public u() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$v */
    public class v implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f28644a;

        /* renamed from: b */
        public final /* synthetic */ String f28645b;

        public v(final int val$from, final String val$groupName) {
            this.f28644a = val$from;
            this.f28645b = val$groupName;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dlg, int which) {
            int i11 = this.f28644a;
            if (i11 == 1) {
                C8709e2.this.m33089a("", this.f28645b, i11, "1", 0);
            } else if (i11 == 2) {
                C8709e2.this.m33074L(this.f28645b, i11, "");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$w */
    public class w implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f28647a;

        public w(final EditText val$etInput) {
            this.f28647a = val$etInput;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C8709e2 c8709e2 = C8709e2.this;
            c8709e2.m33083U((Activity) c8709e2.f28568a, this.f28647a);
            if (C8709e2.this.f28569b != null) {
                C8709e2.this.f28569b.onPostExecute(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$x */
    public class x implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f28649a;

        /* renamed from: b */
        public final /* synthetic */ VerifyPwdInputView f28650b;

        /* renamed from: c */
        public final /* synthetic */ DialogC10208e0 f28651c;

        /* renamed from: d */
        public final /* synthetic */ String f28652d;

        public x(final int val$from, final VerifyPwdInputView val$view_input, final DialogC10208e0 val$dialog, final String val$name) {
            this.f28649a = val$from;
            this.f28650b = val$view_input;
            this.f28651c = val$dialog;
            this.f28652d = val$name;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dlg, int which) {
            int i11 = this.f28649a;
            if (i11 == 1) {
                String inputText = this.f28650b.getInputText();
                if (inputText.length() < 6) {
                    this.f28651c.m38986t(false);
                    return;
                } else {
                    this.f28651c.m38986t(true);
                    C8709e2.this.m33089a(inputText, this.f28652d, this.f28649a, "0", 0);
                    return;
                }
            }
            if (i11 == 2) {
                if (this.f28650b.getInputText().length() < 6) {
                    this.f28651c.m38986t(false);
                } else {
                    this.f28651c.m38986t(true);
                    C8709e2.this.m33074L(this.f28652d, this.f28649a, "");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$y */
    public class y implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ VerifyPwdInputView f28654a;

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            if (count == 1) {
                this.f28654a.m77582c(s11.subSequence(start, start + 1).toString());
            } else if (before == 1) {
                this.f28654a.m77584e();
            }
        }

        public y(final VerifyPwdInputView val$view_input) {
            this.f28654a = val$view_input;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.e2$z */
    public class z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EditText val$etInput;

        public z(final EditText val$etInput) {
            this.val$etInput = val$etInput;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8709e2 c8709e2 = C8709e2.this;
            c8709e2.m33092b0((Activity) c8709e2.f28568a, this.val$etInput);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: D */
    public void m33066D() {
        m33067E(null, 0);
    }

    /* renamed from: V */
    public final TData<EMGroup> m33084V(String jsonString) {
        return m33085W(jsonString, 0);
    }

    /* renamed from: A */
    public static void m33040A(HashMap<String, Object> paramMap, List<String> selectedMessages) {
        if (selectedMessages == null || selectedMessages.size() <= 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("count", selectedMessages.size());
            jSONObject.put("startMessageId", selectedMessages.get(0));
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = selectedMessages.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("messageIds", jSONArray);
            paramMap.put("inviteExt", jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    /* renamed from: C */
    public final void m33065C(C8768q1 conversationManager, final EMGroup emGroup) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("showQRCode", 1);
            conversationManager.m33891l0(emGroup.getGroupId(), jSONObject, new q(emGroup));
        } catch (JSONException e11) {
            e11.printStackTrace();
            InterfaceC26057a interfaceC26057a = this.f28569b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(0);
            }
        }
    }

    /* renamed from: E */
    public void m33067E(String gorupName, int chatCreateFrom) {
        if (this.f28570c.getSize() == 0) {
            m33071I();
        } else {
            if (m33070H()) {
                return;
            }
            m33069G(gorupName, chatCreateFrom, 0);
        }
    }

    /* renamed from: F */
    public void m33068F(String gorupName, int chatCreateFrom, int groupSet) {
        if (this.f28570c.getSize() == 0) {
            m33071I();
        } else {
            if (m33070H()) {
                return;
            }
            m33069G(gorupName, chatCreateFrom, groupSet);
        }
    }

    /* renamed from: G */
    public final void m33069G(String groupName, int chatCreateFrom, int groupSet) {
        if (this.f28570c.getSize() == 0) {
            InterfaceC26057a interfaceC26057a = this.f28569b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(0);
                return;
            }
            return;
        }
        if (chatCreateFrom == 1) {
            m33089a("", groupName, chatCreateFrom, "0", groupSet);
            return;
        }
        if (chatCreateFrom == 2) {
            m33074L(groupName, chatCreateFrom, "");
        } else if (chatCreateFrom == 3) {
            m33074L(groupName, chatCreateFrom, "");
        } else {
            m33073K(groupName, false, chatCreateFrom);
        }
    }

    /* renamed from: H */
    public final boolean m33070H() {
        if (!this.f28570c.list_dept.isEmpty() || !this.f28570c.list_group.isEmpty() || this.f28570c.list_person.isEmpty() || this.f28570c.list_person.size() > 2) {
            return false;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (this.f28570c.list_person.size() > 1) {
            for (int i11 = 0; i11 < this.f28570c.list_person.size(); i11++) {
                if (uid.equals(this.f28570c.list_person.get(i11).getUid())) {
                    this.f28570c.list_person.remove(i11);
                }
            }
        }
        if (this.f28570c.list_person.size() > 1) {
            return false;
        }
        m33097g0(this.f28570c.list_person.get(0));
        return true;
    }

    /* renamed from: I */
    public void m33071I() {
        CustomerDialog customerDialog = new CustomerDialog(this.f28568a);
        customerDialog.m24879v("输入群聊名称");
        customerDialog.m24881x(null);
        customerDialog.m24867L(C8207R.string.ok_button, new k(customerDialog)).m24862G(C8207R.string.cancel, null);
        customerDialog.show();
    }

    /* renamed from: L */
    public final void m33074L(final String deptName, final int chatCreateFrom, String invite) {
        if (this.f28570c.list_dept.isEmpty()) {
            InterfaceC26057a interfaceC26057a = this.f28569b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(0);
                return;
            }
            return;
        }
        InterfaceC26057a interfaceC26057a2 = this.f28569b;
        if (interfaceC26057a2 != null) {
            interfaceC26057a2.onPreExecute();
        }
        String[] strArr = new String[1];
        String[] strArr2 = new String[1];
        C40496a.m164887c().mo31222a(new e(deptName, invite, chatCreateFrom, strArr2, strArr)).mo31205b(new d(strArr2, chatCreateFrom, strArr));
    }

    /* renamed from: M */
    public final void m33075M(EMGroup emGroup) {
        ArrayList parcelableArrayList = this.f28571d.getParcelableArrayList("chatMessageBodyList");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this.f28568a);
            c8739k2.m33511q(emGroup);
            c8739k2.m33507m(parcelableArrayList, new r(c8739k2));
        }
        ArrayList parcelableArrayList2 = this.f28571d.getParcelableArrayList("attachmentList");
        if (parcelableArrayList2 == null || parcelableArrayList2.isEmpty()) {
            return;
        }
        C8739k2 c8739k22 = new C8739k2(this.f28568a);
        c8739k22.m33511q(emGroup);
        c8739k22.m33503i(parcelableArrayList2, new s(c8739k22));
    }

    /* renamed from: N */
    public final String m33076N() {
        Iterator<ContactsDepartmentInfo> it = this.f28570c.list_dept.iterator();
        String id2 = "";
        while (it.hasNext()) {
            id2 = it.next().getId();
        }
        return id2;
    }

    /* renamed from: O */
    public final JSONArray m33077O() {
        JSONArray jSONArray = new JSONArray();
        Iterator<ContactsDepartmentInfo> it = this.f28570c.list_dept.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    /* renamed from: P */
    public final JSONArray m33078P() {
        JSONArray jSONArray = new JSONArray();
        Iterator<Group> it = this.f28570c.list_group.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    /* renamed from: R */
    public final JSONArray m33080R() {
        JSONArray jSONArray = new JSONArray();
        Iterator<ContactPersonInfo> it = this.f28570c.list_person.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (next.getType() != 4 && !TextUtils.isEmpty(next.getUid())) {
                jSONArray.put(next.getUid());
            }
        }
        return jSONArray;
    }

    /* renamed from: S */
    public final JSONArray m33081S() {
        JSONArray jSONArray = new JSONArray();
        Iterator<ContactPersonInfo> it = this.f28570c.list_person.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (next.getType() == 4 || TextUtils.isEmpty(next.getUid()) || "-1".equals(next.getUid())) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("email", next.getEmail());
                    jSONObject.put("phone", next.getPhone());
                    jSONObject.put("name", next.getName());
                    jSONObject.put("nick", next.getName());
                    jSONArray.put(jSONObject);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: T */
    public final String m33082T() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<ContactPersonInfo> it = this.f28570c.list_person.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (next.getType() != 4 && !TextUtils.isEmpty(next.getUid())) {
                sb2.append(next.getPuid());
                sb2.append(",");
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: U */
    public void m33083U(Activity activity, View view) {
        if (view != null) {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
    }

    /* renamed from: W */
    public final TData<EMGroup> m33085W(String jsonString, int count) {
        JSONObject jSONObject;
        int iOptInt;
        TData<EMGroup> tData = new TData<>();
        if (count > 2) {
            tData.setResult(0);
            return tData;
        }
        try {
            jSONObject = new JSONObject(jsonString);
            iOptInt = jSONObject.optInt("result", 0);
            tData.setResult(iOptInt);
        } catch (HyphenateException e11) {
            tData.setResult(0);
            e11.printStackTrace();
            if (e11.getErrorCode() == 201) {
                C8717g0.m33312u0(this.f28568a.getApplicationContext()).m33363q1();
            } else if (e11.getErrorCode() == 602) {
                try {
                    EMClient.getInstance().groupManager().getJoinedGroupsFromServer();
                    return m33085W(jsonString, count + 1);
                } catch (HyphenateException e12) {
                    e12.printStackTrace();
                }
            }
        } catch (JSONException e13) {
            tData.setResult(0);
            e13.printStackTrace();
        }
        if (iOptInt != 1) {
            tData.setErrorMsg(jSONObject.optString("errorMsg"));
            return tData;
        }
        String strOptString = jSONObject.optJSONObject("data").optString("groupChatId");
        if (!TextUtils.isEmpty(strOptString)) {
            EMGroup eMGroupM33300o0 = null;
            for (int i11 = 0; i11 < 5 && (eMGroupM33300o0 = C8717g0.m33300o0(strOptString)) == null; i11++) {
                SystemClock.sleep(C23470c.f86893b);
            }
            if (eMGroupM33300o0 == null) {
                tData.setResult(0);
                return tData;
            }
            C8717g0.m33259Y(eMGroupM33300o0);
            tData.setData(eMGroupM33300o0);
            return tData;
        }
        return tData;
    }

    /* renamed from: X */
    public final InterfaceC26057a m33086X(final C8739k2 forwardToMessageManger) {
        return new p(forwardToMessageManger);
    }

    /* renamed from: Y */
    public void m33087Y(b0 listener) {
        this.f28574g = listener;
    }

    /* renamed from: Z */
    public void m33088Z(String password) {
        this.f28573f = password;
    }

    /* renamed from: b */
    public void m33091b(String pcode, String invite) {
        if (this.f28570c.list_group.isEmpty()) {
            InterfaceC26057a interfaceC26057a = this.f28569b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(0);
                return;
            }
            return;
        }
        InterfaceC26057a interfaceC26057a2 = this.f28569b;
        if (interfaceC26057a2 != null) {
            interfaceC26057a2.onPreExecute();
        }
        C40496a.m164887c().mo31222a(new c(pcode, invite)).mo31205b(new b());
    }

    /* renamed from: b0 */
    public void m33092b0(Activity activity, View view) {
        ((InputMethodManager) activity.getSystemService("input_method")).showSoftInput(view, 1);
    }

    /* renamed from: e0 */
    public final void m33095e0(EMGroup emGroup) {
        if (this.f28571d.getInt(C10883e.f36845b) == C10883e.f36861j) {
            m33075M(emGroup);
            return;
        }
        Intent intent = new Intent(this.f28568a, (Class<?>) ChattingActivity.class);
        this.f28571d.putString("imGroupName", emGroup.getGroupId());
        intent.putExtras(this.f28571d);
        b0 b0Var = this.f28574g;
        if (b0Var != null) {
            b0Var.mo33102a(emGroup);
        }
        InterfaceC26057a interfaceC26057a = this.f28569b;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(1);
        }
        if (!Activity.class.isInstance(this.f28568a)) {
            intent.addFlags(268435456);
        }
        this.f28568a.startActivity(intent);
    }

    /* renamed from: g0 */
    public final void m33097g0(ContactPersonInfo personInfo) {
        int i11 = this.f28571d.getInt(C10883e.f36845b);
        int i12 = this.f28571d.getInt(C10883e.f36843a);
        int i13 = C10883e.f36861j;
        if (i11 == i13 || i12 == i13) {
            ArrayList parcelableArrayList = this.f28571d.getParcelableArrayList("chatMessageBodyList");
            ArrayList parcelableArrayList2 = this.f28571d.getParcelableArrayList("attachmentList");
            if (parcelableArrayList2 == null || parcelableArrayList2.isEmpty()) {
                C8739k2 c8739k2 = new C8739k2(this.f28568a);
                c8739k2.m33512r(personInfo);
                c8739k2.m33507m(parcelableArrayList, m33086X(c8739k2));
                return;
            } else {
                C8739k2 c8739k22 = new C8739k2(this.f28568a);
                c8739k22.m33512r(personInfo);
                c8739k22.m33504j(parcelableArrayList2, parcelableArrayList, m33086X(c8739k22));
                return;
            }
        }
        Intent intent = new Intent(this.f28568a, (Class<?>) ChattingActivity.class);
        if (!TextUtils.isEmpty(personInfo.getUid()) && !TextUtils.equals(personInfo.getUid(), "-1")) {
            this.f28571d.putParcelable("personInfo", personInfo);
        }
        intent.putExtras(this.f28571d);
        if (!Activity.class.isInstance(this.f28568a)) {
            intent.addFlags(268435456);
        }
        this.f28568a.startActivity(intent);
        InterfaceC26057a interfaceC26057a = this.f28569b;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(1);
        }
    }

    /* renamed from: z */
    public void m33098z(final String groupId, List<String> selectedMessages, boolean classChat) {
        InterfaceC26057a interfaceC26057a = this.f28569b;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
        String[] strArr = new String[1];
        C40496a.m164887c().mo31222a(new m(selectedMessages, groupId, classChat, strArr)).mo31205b(new l(strArr));
    }

    public C8709e2(Context mContext, SelPersonInfo selPersonInfo, InterfaceC26057a listener) {
        this.f28568a = mContext;
        this.f28569b = listener;
        this.f28570c = selPersonInfo;
        selPersonInfo.updateData(true);
        if (mContext instanceof Activity) {
            this.f28571d = ((Activity) mContext).getIntent().getExtras();
        }
        if (this.f28571d == null) {
            this.f28571d = new Bundle();
        }
    }

    /* renamed from: B */
    public void m33064B(final String groupId) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        InterfaceC26057a interfaceC26057a = this.f28569b;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
        String[] strArr = new String[1];
        C40496a.m164887c().mo31222a(new o(groupId, strArr)).mo31205b(new n(strArr));
    }

    /* renamed from: J */
    public void m33072J(String groupName) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        InterfaceC26057a interfaceC26057a = this.f28569b;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
        String[] strArr = new String[2];
        String[] strArr2 = new String[1];
        C40496a.m164887c().mo31222a(new g(groupName, strArr, strArr2)).mo31205b(new f(uid, strArr, groupName, strArr2));
    }

    /* renamed from: K */
    public void m33073K(String groupName, final boolean isEmptyGroup, int from) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        InterfaceC26057a interfaceC26057a = this.f28569b;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
        String[] strArr = new String[1];
        C40496a.m164887c().mo31222a(new j(uid, from, groupName, strArr)).mo31205b(new i(uid, isEmptyGroup, strArr));
    }

    /* renamed from: Q */
    public final List<String> m33079Q(String groupid) {
        EMGroup eMGroupM33298n0 = C8717g0.m33298n0(groupid);
        if (eMGroupM33298n0 == null) {
            return null;
        }
        return C8768q1.m33733O0(this.f28568a).m33821K0(eMGroupM33298n0, new ArrayList());
    }

    /* renamed from: a */
    public final void m33089a(String pcode, final String groupName, final int chatCreateFrom, String invite, int groupSet) {
        C6335d.m22919d().m23008u().mo22909i(f28564h, "CreateGroupChatFromGroup = " + groupSet);
        if (this.f28570c.list_group.isEmpty()) {
            InterfaceC26057a interfaceC26057a = this.f28569b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(0);
                return;
            }
            return;
        }
        InterfaceC26057a interfaceC26057a2 = this.f28569b;
        if (interfaceC26057a2 != null) {
            interfaceC26057a2.onPreExecute();
        }
        C40496a.m164887c().mo31222a(new a(pcode, invite)).mo31205b(new a0(groupName, chatCreateFrom, groupSet));
    }

    /* renamed from: a0 */
    public final void m33090a0(final String name, final int from) {
        C6335d.m22919d().m23008u().mo22909i(f28564h, "showInputPwdDialog");
        DialogC10208e0 dialogC10208e0 = new DialogC10208e0(this.f28568a);
        dialogC10208e0.m38985s("密码建群聊");
        dialogC10208e0.m38983q("密码领取请联系学习通管理员");
        dialogC10208e0.m38990x(true);
        dialogC10208e0.setCanceledOnTouchOutside(false);
        VerifyPwdInputView verifyPwdInputViewM38978l = dialogC10208e0.m38978l();
        EditText editTextM38974h = dialogC10208e0.m38974h();
        dialogC10208e0.m38992z(C8207R.string.ok_button, new x(from, verifyPwdInputViewM38978l, dialogC10208e0, name)).m38987u(C8207R.string.cancel, new w(editTextM38974h));
        dialogC10208e0.show();
        editTextM38974h.addTextChangedListener(new y(verifyPwdInputViewM38978l));
        this.f28572e.postDelayed(new z(editTextM38974h), 200L);
    }

    /* renamed from: c0 */
    public final void m33093c0(final String groupName, final int from, String str) {
        C6335d.m22919d().m23008u().mo22909i(f28564h, "showPwdDialogTip");
        DialogC10208e0 dialogC10208e0 = new DialogC10208e0(this.f28568a);
        dialogC10208e0.m38985s("温馨提示");
        if (TextUtils.isEmpty(str)) {
            str = "一键群聊超过限制，需要被邀请人同意才能加入，确定发送邀请？";
        }
        dialogC10208e0.m38981o(str);
        dialogC10208e0.m38990x(false);
        dialogC10208e0.setCanceledOnTouchOutside(false);
        dialogC10208e0.m38991y(new t(groupName, from));
        dialogC10208e0.m38992z(C8207R.string.ok_button, new v(from, groupName)).m38987u(C8207R.string.cancel, new u());
        dialogC10208e0.show();
    }

    /* renamed from: d0 */
    public final void m33094d0(final EMGroup emGroup) {
        Intent intent;
        C6335d.m22919d().mo22935D("startEmptyGroupActivity..");
        if (this.f28571d.getInt(C10883e.f36845b) == C10883e.f36861j) {
            m33075M(emGroup);
            return;
        }
        if (C8768q1.m33757l1(emGroup)) {
            intent = new Intent(this.f28568a, (Class<?>) ConversationNewGroupDetailActivity.class);
        } else {
            intent = new Intent(this.f28568a, (Class<?>) ConversationNewGroupChatDetailActivity.class);
        }
        intent.putExtra("imGroupName", emGroup.getGroupId());
        if (!Activity.class.isInstance(this.f28568a)) {
            intent.addFlags(268435456);
        }
        this.f28568a.startActivity(intent);
    }

    /* renamed from: f0 */
    public final void m33096f0(C8768q1 conversationManager, EMGroup emGroup, String[] resultParam, String groupName) {
        C6335d.m22919d().m23008u().mo22935D("startNewGroupChatActivity..");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("showQRCode", 1);
            conversationManager.m33891l0(emGroup.getGroupId(), jSONObject, new h(emGroup, resultParam, groupName));
        } catch (JSONException e11) {
            e11.printStackTrace();
            InterfaceC26057a interfaceC26057a = this.f28569b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(0);
            }
        }
    }
}
