package com.chaoxing.study.contacts.manager;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.study.contacts.C24200p;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.manager.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24185d extends C10880b {

    /* renamed from: b */
    public static List<ContactPersonInfo> f91036b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.d$a */
    public class a implements InterfaceC40499d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91037a;

        public a(final InterfaceC26057a val$listener) {
            this.f91037a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object obj) {
            if (obj instanceof List) {
                List unused = C24185d.f91036b = (List) obj;
            }
            InterfaceC26057a interfaceC26057a = this.f91037a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(obj);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            InterfaceC26057a interfaceC26057a = this.f91037a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* renamed from: d */
    public void m98486d(InterfaceC26057a listener) {
        m98487e(null, listener);
    }

    /* renamed from: e */
    public void m98487e(String kw2, final InterfaceC26057a listener) {
        if (f91036b.isEmpty() || TextUtils.isEmpty(kw2)) {
            C24200p c24200p = new C24200p(this.f36805a);
            if (listener != null) {
                listener.onPreExecute();
            }
            c24200p.m98623f((LifecycleOwner) this.f36805a, kw2, new a(listener));
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<ContactPersonInfo> list = f91036b;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ContactPersonInfo contactPersonInfo = list.get(i11);
            if (m98484b(contactPersonInfo, kw2)) {
                arrayList.add(contactPersonInfo);
            }
        }
        if (listener != null) {
            listener.onPostExecute(arrayList);
        }
    }

    public C24185d(Context mContext) {
        super(mContext);
    }

    /* renamed from: b */
    public final boolean m98484b(ContactPersonInfo contactPersonInfo, String keywords) {
        if (!m98485c(contactPersonInfo.getName(), keywords) && !m98485c(contactPersonInfo.getPhone(), keywords) && !m98485c(contactPersonInfo.getEmail(), keywords) && !m98485c(contactPersonInfo.getShowDesc(), keywords)) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public final boolean m98485c(String src, String kw2) {
        if (C26117w.m106867s(src)) {
            return false;
        }
        return src.toLowerCase().contains(kw2.toLowerCase());
    }
}
