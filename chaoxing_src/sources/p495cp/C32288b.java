package p495cp;

import android.text.TextUtils;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.widget.C24545q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p693js.C35189c;
import p958t6.AbstractC40203g;
import p958t6.InterfaceC40201e;
import p958t6.InterfaceC40209m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32288b extends AbstractC40203g<List<ContactPersonInfo>> implements InterfaceC40201e {
    /* renamed from: j */
    public final void m131619j(List<ContactPersonInfo> list, List<ContactPersonInfo> listData) {
        m131618i(null, list, listData);
    }

    @Override // p958t6.InterfaceC40201e
    /* renamed from: e */
    public boolean mo131617e(Object params) {
        return (params instanceof List) && !((List) params).isEmpty();
    }

    /* renamed from: i */
    public final void m131618i(StringBuilder pinyin, List<ContactPersonInfo> list, List<ContactPersonInfo> listData) {
        if (pinyin != null) {
            for (ContactPersonInfo contactPersonInfo : m131621l(pinyin, listData)) {
                if (!m131620k(list, contactPersonInfo)) {
                    list.add(contactPersonInfo);
                }
            }
            return;
        }
        for (ContactPersonInfo contactPersonInfo2 : listData) {
            if (!m131620k(list, contactPersonInfo2)) {
                list.add(contactPersonInfo2);
            }
        }
    }

    /* renamed from: l */
    public final List<ContactPersonInfo> m131621l(StringBuilder pinyin, List<ContactPersonInfo> listData) {
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : listData) {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            ArrayList<C24545q.a> arrayListM100378c = C24545q.m100376d().m100378c(TextUtils.isEmpty(contactPersonInfo.getName()) ? contactPersonInfo.getNick() : contactPersonInfo.getName());
            for (C24545q.a aVar : arrayListM100378c) {
                if (arrayListM100378c.indexOf(aVar) == 0) {
                    sb2.append(aVar.f93455c);
                    sb3.append(aVar.f93455c);
                } else {
                    sb3.append(aVar.f93455c.charAt(0));
                    sb2.append(aVar.f93455c);
                }
            }
            if (Objects.equals(pinyin.toString().toLowerCase(), sb2.toString().toLowerCase()) || Objects.equals(pinyin.toString().toLowerCase(), sb3.toString().toLowerCase())) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    @Override // p958t6.AbstractC40203g
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public List<ContactPersonInfo> mo131611g(Object params) throws Throwable {
        List<String> list = (List) params;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List<ContactPersonInfo> listM139894i0 = C35189c.m139842N(C8104e.m30969l().m30979m()).m139894i0((String) it.next());
            if (listM139894i0 != null) {
                m131619j(arrayList, listM139894i0);
            }
        }
        if (arrayList.isEmpty()) {
            for (String str : list) {
                StringBuilder sb2 = new StringBuilder();
                Iterator<C24545q.a> it2 = C24545q.m100376d().m100378c(str).iterator();
                while (it2.hasNext()) {
                    sb2.append(it2.next().f93455c);
                }
                List<ContactPersonInfo> listM139892h0 = C35189c.m139842N(C8104e.m30969l().m30979m()).m139892h0(sb2.toString());
                if (listM139892h0 != null) {
                    m131618i(sb2, arrayList, listM139892h0);
                }
            }
            if (arrayList.isEmpty()) {
                for (String str2 : list) {
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb4 = new StringBuilder();
                    ArrayList<C24545q.a> arrayListM100378c = C24545q.m100376d().m100378c(str2);
                    for (C24545q.a aVar : arrayListM100378c) {
                        sb3.append(aVar.f93455c.charAt(0));
                        if (arrayListM100378c.indexOf(aVar) == 0) {
                            sb4.append(aVar.f93455c);
                        } else {
                            sb4.append(aVar.f93455c.charAt(0));
                        }
                    }
                    List<ContactPersonInfo> listM139892h02 = C35189c.m139842N(C8104e.m30969l().m30979m()).m139892h0(sb3.toString());
                    if (listM139892h02 != null && !listM139892h02.isEmpty()) {
                        m131618i(sb4, arrayList, listM139892h02);
                    }
                }
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    List<ContactPersonInfo> listM139892h03 = C35189c.m139842N(C8104e.m30969l().m30979m()).m139892h0((String) it3.next());
                    if (listM139892h03 != null) {
                        m131619j(arrayList, listM139892h03);
                    }
                }
            }
        }
        return arrayList;
    }

    public C32288b(InterfaceC40209m taskGroup) {
        super(taskGroup);
    }

    /* renamed from: k */
    public final boolean m131620k(List<ContactPersonInfo> list, ContactPersonInfo listDatum) {
        Iterator<ContactPersonInfo> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getPuid().equals(listDatum.getPuid())) {
                return true;
            }
        }
        return false;
    }
}
