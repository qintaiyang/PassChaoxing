package com.chaoxing.study.contacts;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.study.contacts.widget.C24545q;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24200p {

    /* renamed from: a */
    public Context f91172a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.p$a */
    public class a implements InterfaceC40498c<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f91173a;

        public a(final String val$url) {
            this.f91173a = val$url;
        }

        /* renamed from: a */
        public List<ContactPersonInfo> m98624a() {
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str2 = this.f91173a;
            if (str2 != null && str2.length() > 0) {
                str = this.f91173a;
            } else {
                str = null;
            }
            ArrayList arrayListM98619b = C24200p.this.m98619b(str);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM98619b;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactPersonInfo> listM98624a = m98624a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM98624a;
        }
    }

    /* renamed from: b */
    public final ArrayList<ContactPersonInfo> m98619b(String keywords) {
        Cursor cursorQuery;
        ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
        try {
            cursorQuery = this.f91172a.getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_id", "mimetype", "data1"}, null, null, "contact_id ASC");
        } catch (Exception e11) {
            e11.printStackTrace();
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            return arrayList;
        }
        if (cursorQuery.moveToNext()) {
            do {
                ContactPersonInfo contactPersonInfoM98620c = m98620c(cursorQuery);
                contactPersonInfoM98620c.setUid("sys_" + contactPersonInfoM98620c.getUid());
                if ((C26117w.m106867s(keywords) || m98622e(contactPersonInfoM98620c.getName(), keywords) || m98622e(contactPersonInfoM98620c.getPhone(), keywords) || m98622e(contactPersonInfoM98620c.getEmail(), keywords)) && !C26117w.m106867s(contactPersonInfoM98620c.getPhone())) {
                    arrayList.add(contactPersonInfoM98620c);
                }
            } while (!cursorQuery.isAfterLast());
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: c */
    public final ContactPersonInfo m98620c(Cursor cursor) {
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        int columnIndex = cursor.getColumnIndex("contact_id");
        int columnIndex2 = cursor.getColumnIndex("mimetype");
        int columnIndex3 = cursor.getColumnIndex("data1");
        contactPersonInfo.setUid(cursor.getString(columnIndex));
        contactPersonInfo.setType(4);
        while (cursor.getString(columnIndex).equals(contactPersonInfo.getUid())) {
            String string = cursor.getString(columnIndex2);
            if (string.equals("vnd.android.cursor.item/phone_v2")) {
                String string2 = cursor.getString(columnIndex3);
                if (!C26117w.m106867s(string2)) {
                    string2 = string2.replaceAll("[ ,-]", "");
                    if (string2.startsWith("+86")) {
                        string2 = string2.substring(3).trim();
                    }
                }
                if (C26117w.m106867s(contactPersonInfo.getPhone()) && C26109o.m106684d(string2)) {
                    contactPersonInfo.setPhone(string2);
                }
            } else if (string.equals("vnd.android.cursor.item/email_v2")) {
                String string3 = cursor.getString(columnIndex3);
                if (C26117w.m106867s(contactPersonInfo.getEmail()) && C26109o.m106681a(string3)) {
                    contactPersonInfo.setEmail(string3);
                }
                contactPersonInfo.setEmail(cursor.getString(columnIndex3));
            } else if (string.equals("vnd.android.cursor.item/name")) {
                contactPersonInfo.setName(cursor.getString(columnIndex3));
                contactPersonInfo.setFullpinyin(m98621d(contactPersonInfo.getName()));
            }
            if (!cursor.moveToNext()) {
                break;
            }
        }
        return contactPersonInfo;
    }

    public C24200p(Context context) {
        this.f91172a = context;
    }

    /* renamed from: d */
    public final String m98621d(String str) {
        ArrayList<C24545q.a> arrayListM100378c = C24545q.m100376d().m100378c(str);
        StringBuilder sb2 = new StringBuilder();
        if (arrayListM100378c != null && arrayListM100378c.size() > 0) {
            Iterator<C24545q.a> it = arrayListM100378c.iterator();
            while (it.hasNext()) {
                C24545q.a next = it.next();
                if (2 == next.f93453a) {
                    sb2.append(next.f93455c);
                    sb2.append(" ");
                } else {
                    sb2.append(next.f93454b);
                    sb2.append(" ");
                }
            }
        }
        return sb2.toString().toLowerCase();
    }

    /* renamed from: e */
    public final boolean m98622e(String src, String kw2) {
        if (C26117w.m106867s(src)) {
            return false;
        }
        return src.toLowerCase().contains(kw2.toLowerCase());
    }

    /* renamed from: f */
    public void m98623f(LifecycleOwner owner, String url, InterfaceC40499d callback) {
        C40496a.m164887c().mo31222a(new a(url)).mo31204a(owner, callback);
    }
}
