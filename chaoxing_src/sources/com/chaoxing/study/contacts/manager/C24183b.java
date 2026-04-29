package com.chaoxing.study.contacts.manager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.bean.AttactionBase;
import com.chaoxing.mobile.group.bean.AttactionItem;
import com.chaoxing.mobile.group.bean.RewardListUserBean;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import p1063wv.C41243d;
import p624he.C33627c;
import p723ks.C37257b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.manager.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24183b extends C10880b {

    /* renamed from: e */
    public static final int f91004e = 100;

    /* renamed from: g */
    public static final int f91006g = 2000;

    /* renamed from: i */
    public static final int f91008i = 1;

    /* renamed from: j */
    public static C24183b f91009j;

    /* renamed from: b */
    public List<ContactPersonInfo> f91010b;

    /* renamed from: c */
    public InterfaceC26057a f91011c;

    /* renamed from: d */
    public Handler f91012d;

    /* renamed from: f */
    public static List<AttactionItem> f91005f = new ArrayList();

    /* renamed from: h */
    public static Executor f91007h = C10881c.m41487g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.manager.b$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                C24183b.this.m98437p();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.b$b */
    public class b implements InterfaceC40499d<AttactionBase> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91013a;

        public b(final InterfaceC26057a val$listener) {
            this.f91013a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            InterfaceC26057a interfaceC26057a = this.f91013a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(AttactionBase data) {
            if (data.getResult() == 1) {
                C24183b.this.m98426d(data.getData());
                InterfaceC26057a interfaceC26057a = this.f91013a;
                if (interfaceC26057a != null) {
                    interfaceC26057a.onPostExecute(C24183b.f91005f);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.manager.b$c */
    public class c implements InterfaceC40498c<AttactionBase> {

        /* renamed from: a */
        public final /* synthetic */ String f91015a;

        /* renamed from: b */
        public final /* synthetic */ Map f91016b;

        public c(final String val$url, final Map val$listParms) {
            this.f91015a = val$url;
            this.f91016b = val$listParms;
        }

        /* renamed from: a */
        public AttactionBase m98444a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AttactionBase attactionBase = new AttactionBase();
            attactionBase.setResult(0);
            attactionBase.setErrorMsg("访问网络出错！！");
            attactionBase.setData(new ArrayList());
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (this.f91015a.isEmpty()) {
                attactionBase.setErrorMsg("url为空");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return attactionBase;
            }
            String strM135960h = C33627c.m135960h(this.f91015a, this.f91016b);
            if (C26117w.m106865q(strM135960h)) {
                attactionBase.setErrorMsg("服务端返回结果为空!!");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return attactionBase;
            }
            AttactionBase attactionBase2 = (AttactionBase) C41243d.m166798a().m107935r(strM135960h, AttactionBase.class);
            if (attactionBase2 != null) {
                List<AttactionItem> data = attactionBase2.getData();
                if (data != null && !data.isEmpty()) {
                    attactionBase2.setData(C24183b.this.m98432k(data));
                } else {
                    attactionBase2.setData(new ArrayList());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return attactionBase2;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return attactionBase;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ AttactionBase doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AttactionBase attactionBaseM98444a = m98444a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return attactionBaseM98444a;
        }
    }

    /* renamed from: d */
    public final synchronized void m98426d(List<AttactionItem> list1) {
        try {
            if (f91005f.size() > 2000) {
                f91005f = f91005f.subList(r0.size() - 1500, f91005f.size());
            }
            f91005f.addAll(list1);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: j */
    public static C24183b m98425j(Context mContext) {
        if (f91009j == null) {
            f91009j = new C24183b(mContext.getApplicationContext());
        }
        return f91009j;
    }

    /* renamed from: e */
    public final void m98427e(String puid, String uid) {
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setPuid(puid);
        contactPersonInfo.setUid(uid);
        Iterator<ContactPersonInfo> it = this.f91010b.iterator();
        while (it.hasNext()) {
            if (m98429g(contactPersonInfo, it.next())) {
                return;
            }
        }
        this.f91010b.add(contactPersonInfo);
        this.f91012d.removeMessages(1);
        this.f91012d.sendEmptyMessageDelayed(1, 1000L);
    }

    /* renamed from: f */
    public void m98428f() {
        f91005f.clear();
    }

    /* renamed from: k */
    public final List m98432k(List<AttactionItem> temp) {
        if (temp != null && !temp.isEmpty()) {
            Iterator<AttactionItem> it = temp.iterator();
            while (it.hasNext()) {
                it.next().updateUserAttactState();
            }
        }
        return temp;
    }

    /* renamed from: l */
    public void m98433l(List<String> listPuid, List<String> listUid, InterfaceC26057a listener) {
        int i11;
        if (listPuid == null && listUid == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(f91005f);
        StringBuilder sb2 = new StringBuilder();
        if (listPuid != null) {
            i11 = 0;
            for (String str : listPuid) {
                if (i11 >= 100) {
                    break;
                }
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList.size()) {
                        sb2.append(str);
                        sb2.append(",");
                        break;
                    } else {
                        if (TextUtils.equals(str, ((AttactionItem) arrayList.get(i12)).getPuid())) {
                            arrayList.remove(i12);
                            break;
                        }
                        i12++;
                    }
                }
                i11++;
            }
        } else {
            i11 = 0;
        }
        StringBuilder sb3 = new StringBuilder();
        if (listUid != null) {
            for (String str2 : listUid) {
                if (i11 >= 100) {
                    break;
                }
                int i13 = 0;
                while (true) {
                    if (i13 >= arrayList.size()) {
                        sb3.append(str2);
                        sb3.append(",");
                        break;
                    } else {
                        if (TextUtils.equals(str2, ((AttactionItem) arrayList.get(i13)).getUid())) {
                            arrayList.remove(i13);
                            break;
                        }
                        i13++;
                    }
                }
                i11++;
            }
        }
        if (sb2.length() == 0 && sb3.length() == 0) {
            return;
        }
        String strM87220q9 = C21883s.m87220q9(AccountManager.m97946E().m97969F().getUid());
        HashMap map = new HashMap();
        if (sb2.length() > 0) {
            map.put("puids", sb2.toString());
        }
        if (sb3.length() > 0) {
            map.put("uids", sb3.toString());
        }
        C40496a.m164887c().mo31222a(new c(strM87220q9, map)).mo31205b(new b(listener));
    }

    /* renamed from: m */
    public void m98434m(List<GroupMember> listPersonInfo, InterfaceC26057a listener) {
        if (listPersonInfo == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (GroupMember groupMember : listPersonInfo) {
            if (!TextUtils.isEmpty(groupMember.getPuid())) {
                arrayList.add(groupMember.getPuid());
            } else if (!TextUtils.isEmpty(groupMember.getUid())) {
                arrayList2.add(groupMember.getUid());
            }
        }
        m98433l(arrayList, arrayList2, listener);
    }

    /* renamed from: n */
    public void m98435n(List<ContactPersonInfo> listPersonInfo, InterfaceC26057a listener) {
        if (listPersonInfo == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : listPersonInfo) {
            if (contactPersonInfo != null) {
                if (!TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                    arrayList.add(contactPersonInfo.getPuid());
                } else if (!TextUtils.isEmpty(contactPersonInfo.getUid())) {
                    arrayList2.add(contactPersonInfo.getUid());
                }
            }
        }
        m98433l(arrayList, arrayList2, listener);
    }

    /* renamed from: o */
    public void m98436o(List<RewardListUserBean> listPersonInfo, InterfaceC26057a listener) {
        if (listPersonInfo == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (RewardListUserBean rewardListUserBean : listPersonInfo) {
            if (TextUtils.isEmpty(rewardListUserBean.getPuid())) {
                if (!TextUtils.isEmpty(rewardListUserBean.getUid() + "")) {
                    arrayList2.add(rewardListUserBean.getUid() + "");
                }
            } else {
                arrayList.add(rewardListUserBean.getPuid());
            }
        }
        m98433l(arrayList, arrayList2, listener);
    }

    /* renamed from: p */
    public void m98437p() {
        List<ContactPersonInfo> arrayList = new ArrayList<>(this.f91010b);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f91010b.clear();
        if (arrayList.size() > 100) {
            arrayList = arrayList.subList(arrayList.size() - 100, arrayList.size());
        }
        m98435n(arrayList, this.f91011c);
    }

    public C24183b(Context mContext) {
        super(mContext);
        this.f91010b = new ArrayList();
        this.f91012d = new a(Looper.getMainLooper());
    }

    /* renamed from: g */
    public final boolean m98429g(ContactPersonInfo personInfo1, ContactPersonInfo personInfo2) {
        if (!TextUtils.isEmpty(personInfo1.getPuid())) {
            return personInfo1.getPuid().equals(personInfo2.getPuid());
        }
        return personInfo1.getUid().equals(personInfo2.getUid());
    }

    /* renamed from: h */
    public int m98430h(String puid) {
        if (TextUtils.isEmpty(puid)) {
            return 0;
        }
        for (int i11 = 0; i11 < f91005f.size(); i11++) {
            AttactionItem attactionItem = f91005f.get(i11);
            if (TextUtils.equals(puid, attactionItem.getPuid())) {
                return attactionItem.getState();
            }
        }
        m98427e(puid, null);
        return 0;
    }

    /* renamed from: i */
    public int m98431i(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return 0;
        }
        for (int i11 = 0; i11 < f91005f.size(); i11++) {
            AttactionItem attactionItem = f91005f.get(i11);
            if (TextUtils.equals(uid, attactionItem.getUid())) {
                return attactionItem.getState();
            }
        }
        m98427e(null, uid);
        return 0;
    }

    /* renamed from: r */
    public final void m98439r(AttactionItem item, boolean addFollow) {
        item.setFollowedByMe(addFollow);
        item.updateUserAttactState();
        EventBus.getDefault().post(new C37257b(item));
    }

    /* renamed from: s */
    public final void m98440s(AttactionItem item, boolean addFollow, boolean attentMe) {
        item.setFollowedByMe(addFollow);
        item.setMyFollower(attentMe);
        item.updateUserAttactState();
        EventBus.getDefault().post(new C37257b(item));
    }

    /* renamed from: t */
    public void m98441t(String uid, String puid, boolean addFollow) {
        if (!TextUtils.isEmpty(puid)) {
            for (AttactionItem attactionItem : f91005f) {
                if (TextUtils.equals(attactionItem.getPuid(), puid)) {
                    m98439r(attactionItem, addFollow);
                }
            }
            return;
        }
        if (!TextUtils.isEmpty(uid)) {
            for (AttactionItem attactionItem2 : f91005f) {
                if (TextUtils.equals(attactionItem2.getUid(), uid)) {
                    m98439r(attactionItem2, addFollow);
                }
            }
        }
    }

    /* renamed from: u */
    public void m98442u(String uid, String puid, boolean addFollow, boolean attentMe) {
        if (!TextUtils.isEmpty(puid)) {
            for (AttactionItem attactionItem : f91005f) {
                if (TextUtils.equals(attactionItem.getPuid(), puid)) {
                    m98440s(attactionItem, addFollow, attentMe);
                }
            }
            return;
        }
        if (!TextUtils.isEmpty(uid)) {
            for (AttactionItem attactionItem2 : f91005f) {
                if (TextUtils.equals(attactionItem2.getUid(), uid)) {
                    m98440s(attactionItem2, addFollow, attentMe);
                }
            }
        }
    }

    /* renamed from: q */
    public void m98438q() {
    }
}
