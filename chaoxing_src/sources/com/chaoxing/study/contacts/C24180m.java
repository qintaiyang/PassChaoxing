package com.chaoxing.study.contacts;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.C10880b;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.task.AsyncTaskC26061e;
import com.fanzhou.task.InterfaceC26057a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24180m extends C10880b {

    /* renamed from: b */
    public static List<FriendGroup> f90994b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.m$a */
    public class a implements InterfaceC26057a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f90995a;

        public a(final InterfaceC26057a val$listener) {
            this.f90995a = val$listener;
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            TMsg tMsg = (TMsg) obj;
            C24180m.this.m98413c(tMsg);
            InterfaceC26057a interfaceC26057a = this.f90995a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(Integer.valueOf(tMsg.getResult()));
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            InterfaceC26057a interfaceC26057a = this.f90995a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPreExecute();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            InterfaceC26057a interfaceC26057a = this.f90995a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onUpdateProgress(obj);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.m$b */
    public class b implements InterfaceC26057a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f90997a;

        public b(final InterfaceC26057a val$listener) {
            this.f90997a = val$listener;
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            TMsg tMsg = (TMsg) obj;
            C24180m.this.m98413c(tMsg);
            InterfaceC26057a interfaceC26057a = this.f90997a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(Integer.valueOf(tMsg.getResult()));
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            InterfaceC26057a interfaceC26057a = this.f90997a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPreExecute();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            InterfaceC26057a interfaceC26057a = this.f90997a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onUpdateProgress(obj);
            }
        }
    }

    /* renamed from: d */
    public static void m98411d(List<FriendGroup> list) {
        if (f90994b == null) {
            f90994b = new ArrayList();
        }
        for (FriendGroup friendGroup : list) {
            if (f90994b.contains(friendGroup)) {
                f90994b.remove(friendGroup);
            }
        }
        f90994b.addAll(list);
    }

    /* renamed from: b */
    public void m98412b(String id2, final InterfaceC26057a listener) {
        new AsyncTaskC26061e(this.f36805a, C21883s.m87017d1(this.f36805a, id2), String.class, new b(listener)).execute(new String[0]);
    }

    /* renamed from: e */
    public void m98414e(String gid, List<ContactPersonInfo> oldList, List<ContactPersonInfo> newList, final InterfaceC26057a listener) {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        if (oldList == null) {
            oldList = new ArrayList<>();
        }
        Iterator<ContactPersonInfo> it = newList.iterator();
        while (true) {
            int i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            ContactPersonInfo next = it.next();
            while (true) {
                if (i11 >= oldList.size()) {
                    sb2.append(next.getUid());
                    sb2.append(",");
                    break;
                } else {
                    if (next.getUid().equals(oldList.get(i11).getUid())) {
                        oldList.remove(i11);
                        break;
                    }
                    i11++;
                }
            }
        }
        Iterator<ContactPersonInfo> it2 = oldList.iterator();
        while (it2.hasNext()) {
            sb3.append(it2.next().getUid());
            sb3.append(",");
        }
        if (sb2.length() != 0 || sb3.length() != 0) {
            new AsyncTaskC26061e(this.f36805a, C21883s.m87195p(this.f36805a, gid, sb2.toString(), sb3.toString()), String.class, new a(listener)).execute(new String[0]);
        } else if (listener != null) {
            listener.onPostExecute(1);
        }
    }

    public C24180m(Context mContext) {
        super(mContext);
    }

    /* renamed from: c */
    public final void m98413c(TMsg<String> tMsg) {
        if (tMsg.getResult() == 1 && !TextUtils.isEmpty(tMsg.getMsg())) {
            C6518a.m23606k(this.f36805a, tMsg.getMsg()).m23623s();
        } else if (tMsg.getResult() == 0 && !TextUtils.isEmpty(tMsg.getErrorMsg())) {
            C6518a.m23606k(this.f36805a, tMsg.getErrorMsg()).m23623s();
        }
    }
}
