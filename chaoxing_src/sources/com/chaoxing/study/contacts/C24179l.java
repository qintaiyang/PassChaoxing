package com.chaoxing.study.contacts;

import android.content.Context;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.AsyncTaskC26059c;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24179l {

    /* renamed from: c */
    public static Executor f90984c = C10881c.m41483c(3, 5, 30, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: a */
    public Context f90985a;

    /* renamed from: b */
    public List<String> f90986b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.l$a */
    public class a extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f90987a;

        /* renamed from: b */
        public final /* synthetic */ b f90988b;

        public a(final InterfaceC26057a val$listener, final b val$loadHolder) {
            this.f90987a = val$listener;
            this.f90988b = val$loadHolder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (this.f90987a != null) {
                b.m98408d(this.f90988b);
                TDataList tDataList = (TDataList) obj;
                if (tDataList.getData() == null) {
                    if (this.f90988b.f90991b >= this.f90988b.f90990a) {
                        this.f90987a.onPostExecute(obj);
                        return;
                    }
                    return;
                }
                List list = tDataList.getData().getList();
                if (list != null) {
                    this.f90988b.f90992c.addAll(list);
                }
                if (this.f90988b.f90991b >= this.f90988b.f90990a) {
                    tDataList.getData().setList(this.f90988b.f90992c);
                    this.f90987a.onPostExecute(obj);
                }
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.l$b */
    public class b {

        /* renamed from: a */
        public int f90990a;

        /* renamed from: b */
        public int f90991b;

        /* renamed from: c */
        public List<FriendFlowerData> f90992c;

        public b() {
            this.f90990a = 0;
            this.f90991b = 0;
            this.f90992c = new ArrayList();
        }

        /* renamed from: b */
        public static /* synthetic */ int m98406b(b bVar) {
            int i11 = bVar.f90990a;
            bVar.f90990a = i11 + 1;
            return i11;
        }

        /* renamed from: d */
        public static /* synthetic */ int m98408d(b bVar) {
            int i11 = bVar.f90991b;
            bVar.f90991b = i11 + 1;
            return i11;
        }

        public /* synthetic */ b(C24179l c24179l, a aVar) {
            this();
        }
    }

    /* renamed from: b */
    public List<ContactPersonInfo> m98399b(List<ContactPersonInfo> mListData) {
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : new ArrayList(mListData)) {
            if (contactPersonInfo.getUserFlowerData() == null) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public void m98400c(InterfaceC26057a listener) {
        List<String> list = this.f90986b;
        if (list == null || list.isEmpty()) {
            return;
        }
        b bVar = new b(this, null);
        int size = this.f90986b.size();
        if (size <= 500) {
            m98398a(listener, this.f90986b, bVar);
            return;
        }
        int i11 = size / 500;
        int i12 = size % 500;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = i13 * 500;
            i13++;
            m98398a(listener, this.f90986b.subList(i14, i13 * 500), bVar);
        }
        if (i12 > 0) {
            int i15 = i11 * 500;
            m98398a(listener, this.f90986b.subList(i15, i12 + i15), bVar);
        }
    }

    /* renamed from: e */
    public void m98402e(List<ContactPersonInfo> list_all_person) {
        if (list_all_person == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (ContactPersonInfo contactPersonInfo : list_all_person) {
            if (!C26117w.m106867s(contactPersonInfo.getPuid())) {
                hashSet.add(contactPersonInfo.getPuid());
            }
        }
        this.f90986b = new ArrayList(hashSet);
    }

    /* renamed from: f */
    public void m98403f(List<String> list_uid) {
        if (list_uid == null) {
            this.f90986b = list_uid;
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<String> it = list_uid.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next());
        }
        this.f90986b = new ArrayList(hashSet);
    }

    /* renamed from: g */
    public void m98404g(List<ContactPersonInfo> mListData, List<FriendFlowerData> listFlowerData) {
        ArrayList<ContactPersonInfo> arrayList = new ArrayList(mListData);
        for (FriendFlowerData friendFlowerData : listFlowerData) {
            for (ContactPersonInfo contactPersonInfo : arrayList) {
                if (C26117w.m106852d(contactPersonInfo.getUid(), friendFlowerData.getUid()) || C26117w.m106852d(contactPersonInfo.getPuid(), friendFlowerData.getPuid())) {
                    if (C26117w.m106865q(contactPersonInfo.getPuid())) {
                        contactPersonInfo.setPuid(friendFlowerData.getPuid());
                    }
                    if (C26117w.m106865q(contactPersonInfo.getUid())) {
                        contactPersonInfo.setUid(friendFlowerData.getUid());
                    }
                    contactPersonInfo.setUserFlowerData(friendFlowerData.getCount());
                }
            }
        }
    }

    public C24179l(Context mContext) {
        this.f90985a = mContext;
    }

    /* renamed from: a */
    public final void m98398a(final InterfaceC26057a listener, List<String> lists, final b loadHolder) {
        String string;
        b.m98406b(loadHolder);
        new HashMap();
        StringBuffer stringBuffer = new StringBuffer();
        if (lists != null) {
            Iterator<String> it = lists.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next());
                stringBuffer.append(",");
            }
            string = stringBuffer.toString();
            if (string.length() >= 1) {
                string = string.substring(0, string.length() - 1);
            }
        } else {
            string = null;
        }
        if (!C26117w.m106867s(string)) {
            Map<String, String> mapM87309w8 = C21883s.m87309w8(new String[]{"puids"}, new String[]{string});
            if (!C33960f.m137136l(this.f90985a)) {
                C6518a.m23606k(this.f90985a, "亲，请检查你的网络连接…").m23623s();
            } else {
                new AsyncTaskC26059c(this.f90985a, C21883s.m87230r4(AccountManager.m97946E().m97969F().getPuid()), mapM87309w8, FriendFlowerData.class, new a(listener, loadHolder)).executeOnExecutor(f90984c, new String[0]);
            }
        }
    }

    /* renamed from: d */
    public void m98401d(List<String> list_puid) {
        m98403f(list_puid);
    }
}
