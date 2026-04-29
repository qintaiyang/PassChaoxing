package com.chaoxing.mobile.notify;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.bean.AllowConfig;
import com.chaoxing.study.contacts.bean.C24157d;
import com.chaoxing.study.contacts.bean.C24158e;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.manager.C24190i;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.p294to.TList;
import com.fanzhou.p294to.TMsgList2;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p1063wv.C41243d;
import p624he.C33627c;
import p693js.C35187a;
import p693js.C35189c;
import p790ns.C38007b;
import sd.C40045b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19074n {

    /* renamed from: l */
    public static final String f69778l = "n";

    /* renamed from: m */
    public static C19074n f69779m;

    /* renamed from: a */
    public Context f69780a;

    /* renamed from: b */
    public C35189c f69781b;

    /* renamed from: c */
    public C35187a f69782c;

    /* renamed from: d */
    public C8768q1 f69783d;

    /* renamed from: e */
    public C24184c f69784e;

    /* renamed from: f */
    public boolean f69785f;

    /* renamed from: g */
    public boolean f69786g;

    /* renamed from: h */
    public String f69787h;

    /* renamed from: i */
    public String f69788i;

    /* renamed from: j */
    public String f69789j;

    /* renamed from: k */
    public int f69790k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.n$a */
    public class a extends C2815a<TMsgList2<TList<ContactPersonInfo>>> {
        public a() {
        }
    }

    /* renamed from: b */
    public final void m75117b(int fromPick) {
        if (fromPick == 1) {
            this.f69787h = this.f69784e.m98471q();
            this.f69788i = this.f69784e.m98472r();
        } else if (fromPick == 2) {
            this.f69787h = this.f69784e.m98468n();
            this.f69788i = this.f69784e.m98469o();
        }
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str = f69778l;
        abstractC6346oM23008u.mo22909i(str, "handleFromPick --" + this.f69787h + ";" + this.f69788i);
        if (!TextUtils.isEmpty(this.f69787h)) {
            this.f69786g = true;
        }
        if (!TextUtils.isEmpty(this.f69788i)) {
            this.f69785f = true;
        }
        C6335d.m22919d().m23008u().mo22909i(str, "loadContact=" + this.f69786g + ",loadStructureyd=" + this.f69785f + ",fromPick=" + fromPick);
    }

    /* renamed from: i */
    public final void m75124i(List<Parcelable> listAllData) {
        if (C33960f.m137131g(listAllData)) {
            return;
        }
        for (int i11 = 0; i11 < listAllData.size(); i11++) {
            Parcelable parcelable = listAllData.get(i11);
            if (parcelable instanceof MultipleUnitsInfo) {
                MultipleUnitsInfo multipleUnitsInfo = (MultipleUnitsInfo) parcelable;
                CommonReceiver commonReceiver = new CommonReceiver();
                commonReceiver.setId(multipleUnitsInfo.getFid());
                commonReceiver.setName(multipleUnitsInfo.getName());
                if (C26117w.m106867s(multipleUnitsInfo.getFid()) || !C26117w.m106867s(multipleUnitsInfo.getServiceId())) {
                    commonReceiver.setType(15);
                } else {
                    commonReceiver.setType(14);
                }
                C6335d.m22919d().m23008u().mo22935D("MultipleUnitsInfo onItemClick fromPick=" + this.f69790k);
                AllowConfig allowConfigM98474t = C24184c.m98451m(this.f69780a).m98474t(multipleUnitsInfo.getFid(), this.f69790k);
                if (allowConfigM98474t != null) {
                    C6335d.m22919d().m23008u().mo22935D("MultipleUnitsInfo onItemClick Contacts=" + allowConfigM98474t.getContacts() + " Structure= " + allowConfigM98474t.getStructure());
                    if (allowConfigM98474t.getContacts() == 1 && allowConfigM98474t.getStructure() == 1) {
                        commonReceiver.setType(18);
                    } else if (allowConfigM98474t.getContacts() == 1) {
                        commonReceiver.setType(17);
                    } else if (allowConfigM98474t.getStructure() == 1) {
                        commonReceiver.setType(14);
                    }
                }
                commonReceiver.setExt(multipleUnitsInfo.getServiceId());
                listAllData.set(i11, commonReceiver);
            }
        }
    }

    /* renamed from: k */
    public final void m75126k(List<ContactPersonInfo> infoList) {
        for (int i11 = 0; i11 < infoList.size(); i11++) {
            ContactPersonInfo contactPersonInfo = infoList.get(i11);
            if (TextUtils.isEmpty(contactPersonInfo.getPic()) && !TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                contactPersonInfo.setPic(String.format("https://photo.chaoxing.com/p/%s_80", contactPersonInfo.getPuid()));
            }
        }
    }

    /* renamed from: a */
    public static C19074n m75116a(Context context) {
        if (f69779m == null) {
            f69779m = new C19074n(context.getApplicationContext());
        }
        return f69779m;
    }

    /* renamed from: c */
    public final void m75118c(List<Parcelable> listAllData) {
        List<ContactsDepartmentInfo> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(this.f69789j)) {
            arrayList = TextUtils.equals(this.f69789j, "职能部门") ? this.f69782c.m139825u("") : this.f69782c.m139825u(this.f69789j);
        }
        List<ContactsDepartmentInfo> listM139804A = this.f69782c.m139804A(this.f69789j, false);
        List<Group> listM75122g = m75122g(GroupManager.m53092I(this.f69780a).m53112F());
        List<MultipleUnitsInfo> arrayList2 = new ArrayList<>();
        List<MultipleUnitsInfo> list = (List) C38007b.m156584b().m156587d(C38007b.f140419c);
        int i11 = this.f69790k;
        if (i11 == 1) {
            if (C24158e.f90879c && C24158e.f90886j) {
                C6335d.m22919d().m23008u().mo22935D(" loadOtherData fromPick=1 ");
                arrayList2 = m75123h(list, 1);
            }
        } else if (i11 == 2 && C24157d.f90842c && C24157d.f90849j) {
            C6335d.m22919d().m23008u().mo22935D(" loadOtherData fromPick=2 ");
            arrayList2 = m75123h(list, 2);
        }
        C6335d.m22919d().m23008u().mo22909i(f69778l, "loadOtherData listAllData=" + listAllData.size() + ",listFunc=" + arrayList.size() + ",listTeam=" + listM139804A.size() + ",listGroup=" + listM75122g.size() + ",listUnit=" + arrayList2.size());
        if (!C33960f.m137131g(arrayList2)) {
            listAllData.addAll(arrayList2);
        }
        if (!C33960f.m137131g(arrayList)) {
            listAllData.addAll(arrayList);
        }
        if (!C33960f.m137131g(listM139804A)) {
            listAllData.addAll(listM139804A);
        }
        if (C33960f.m137131g(listM75122g)) {
            return;
        }
        listAllData.addAll(listM75122g);
    }

    /* renamed from: d */
    public final List<ContactPersonInfo> m75119d(String fids) throws Exception {
        List<ContactPersonInfo> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        listSynchronizedList.clear();
        TMsgList2 tMsgList2 = (TMsgList2) C41243d.m166798a().m107936s(C33627c.m135962j(C21883s.m86697Gb(this.f69780a, fids, this.f69789j), new C40045b().mo132436a()), new a().m2969g());
        if (tMsgList2.getResult() == 1 && tMsgList2.getData() != null && !((TList) tMsgList2.getData()).getList().isEmpty()) {
            List<ContactPersonInfo> list = ((TList) tMsgList2.getData()).getList();
            m75126k(list);
            listSynchronizedList.addAll(list);
        }
        return listSynchronizedList;
    }

    /* renamed from: e */
    public final List<ContactPersonInfo> m75120e(List<ContactPersonInfo> listAllData) {
        if (listAllData == null) {
            listAllData = new ArrayList<>();
        }
        List<ContactPersonInfo> listM139887d0 = this.f69781b.m139887d0(this.f69789j, false);
        if (!C33960f.m137131g(listM139887d0)) {
            for (int size = listM139887d0.size() - 1; size >= 0; size--) {
                ContactPersonInfo contactPersonInfo = listM139887d0.get(size);
                if (!C33960f.m137131g(listAllData)) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= listAllData.size()) {
                            break;
                        }
                        if ((listAllData.get(i11) instanceof ContactPersonInfo) && TextUtils.equals(listAllData.get(i11).getPuid(), contactPersonInfo.getPuid())) {
                            listM139887d0.remove(size);
                            break;
                        }
                        i11++;
                    }
                }
            }
            listAllData.addAll(listM139887d0);
        }
        return listAllData;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<Parcelable> m75121f(String key, int from) {
        List<ContactPersonInfo> listM75120e;
        List<ContactPersonInfo> listM75125j;
        this.f69789j = key;
        this.f69790k = from;
        m75117b(from);
        List<Parcelable> arrayList = new ArrayList<>();
        boolean z11 = this.f69786g;
        List<ContactPersonInfo> listM75120e2 = null;
        if (z11) {
            try {
                if (this.f69785f) {
                    try {
                        listM75125j = m75125j(this.f69789j, this.f69781b.m139885b0(this.f69789j, this.f69787h), m75119d(this.f69788i));
                        listM75120e2 = m75120e(listM75125j);
                    } catch (Exception e11) {
                        C6335d.m22919d().m23008u().mo22908e(f69778l, "PickFilter CandS --", e11);
                        List<ContactPersonInfo> listM75125j2 = m75125j(this.f69789j, this.f69781b.m139885b0(this.f69789j, this.f69787h), null);
                        listM75120e2 = m75120e(listM75125j2);
                        if (listM75125j2 != null) {
                        }
                    }
                    if (listM75125j != null) {
                        arrayList.addAll(listM75120e2);
                    }
                } else if (this.f69785f) {
                    List<ContactPersonInfo> arrayList2 = new ArrayList<>();
                    try {
                        try {
                            listM75120e = m75120e(m75125j(this.f69789j, null, m75119d(this.f69788i)));
                        } catch (Exception e12) {
                            C6335d.m22919d().m23008u().mo22907e(f69778l, "PickFilter loadStruct --" + e12);
                            listM75120e = m75120e(arrayList2);
                            if (listM75120e != null) {
                            }
                        }
                        if (listM75120e != null) {
                            arrayList.addAll(listM75120e);
                        }
                    } catch (Throwable th2) {
                        List<ContactPersonInfo> listM75120e3 = m75120e(arrayList2);
                        if (listM75120e3 != null) {
                            arrayList.addAll(listM75120e3);
                        }
                        throw th2;
                    }
                } else if (z11) {
                    List<ContactPersonInfo> listM75125j3 = m75125j(this.f69789j, this.f69781b.m139885b0(this.f69789j, this.f69787h), null);
                    if (!C33960f.m137131g(listM75125j3)) {
                        arrayList.addAll(listM75125j3);
                    }
                } else {
                    C6335d.m22919d().m23008u().mo22911w(f69778l, " no contact & struct data!!");
                }
            } catch (Throwable th3) {
                List<ContactPersonInfo> listM75125j4 = m75125j(this.f69789j, this.f69781b.m139885b0(this.f69789j, this.f69787h), listM75120e2);
                Collection<? extends Parcelable> collectionM75120e = m75120e(listM75125j4);
                if (listM75125j4 != null) {
                    arrayList.addAll(collectionM75120e);
                }
                throw th3;
            }
        }
        m75118c(arrayList);
        m75124i(arrayList);
        return arrayList;
    }

    /* renamed from: g */
    public final List<Group> m75122g(List<Group> list) {
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137131g(list)) {
            for (Group group : list) {
                if (group.getIsFolder() == 0 && group.getName().contains(this.f69789j)) {
                    arrayList.add(group);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public final List<MultipleUnitsInfo> m75123h(List<MultipleUnitsInfo> list, int fromPick) {
        AllowConfig allowConfigM98474t;
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137131g(list)) {
            for (MultipleUnitsInfo multipleUnitsInfo : list) {
                if (multipleUnitsInfo.getName().contains(this.f69789j) && (allowConfigM98474t = C24184c.m98451m(this.f69780a).m98474t(multipleUnitsInfo.getFid(), fromPick)) != null) {
                    C6335d.m22919d().m23008u().mo22909i(f69778l, " searchKeywordUnits Contacts= " + allowConfigM98474t.getContacts() + " Structure= " + allowConfigM98474t.getStructure() + " type= " + multipleUnitsInfo.getType());
                    if (allowConfigM98474t.getContacts() == 1 && allowConfigM98474t.getStructure() == 1) {
                        if (TextUtils.equals(multipleUnitsInfo.getType(), "3")) {
                            arrayList.add(multipleUnitsInfo);
                        }
                    } else if (allowConfigM98474t.getContacts() == 1) {
                        if (TextUtils.equals(multipleUnitsInfo.getType(), "3") || TextUtils.equals(multipleUnitsInfo.getType(), "1")) {
                            arrayList.add(multipleUnitsInfo);
                        }
                    } else if (allowConfigM98474t.getStructure() == 1 && (TextUtils.equals(multipleUnitsInfo.getType(), "3") || TextUtils.equals(multipleUnitsInfo.getType(), "2"))) {
                        arrayList.add(multipleUnitsInfo);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public final List<ContactPersonInfo> m75125j(String kw2, List<ContactPersonInfo> listContact, List<ContactPersonInfo> listSt) {
        int i11;
        if (listContact == null) {
            listContact = new ArrayList<>();
        }
        if (listSt == null) {
            listSt = new ArrayList<>();
        }
        List<ContactPersonInfo> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        new ArrayList();
        int i12 = this.f69790k;
        List<ContactPersonInfo> listM98512l = (i12 == 1 || i12 == 2) ? C24190i.m98503i(this.f69780a).m98512l(listContact) : C24190i.m98503i(this.f69780a).m98509h(listContact);
        ArrayList arrayList = new ArrayList();
        if (listM98512l != null && !listM98512l.isEmpty()) {
            arrayList.addAll(listM98512l);
            listSynchronizedList.addAll(listM98512l);
        }
        for (int i13 = 0; i13 < listSt.size(); i13++) {
            ContactPersonInfo contactPersonInfo = listSt.get(i13);
            int i14 = 0;
            while (true) {
                if (i14 >= arrayList.size()) {
                    listSynchronizedList.add(contactPersonInfo);
                    break;
                }
                if (TextUtils.equals(((ContactPersonInfo) arrayList.get(i14)).getPuid(), contactPersonInfo.getPuid())) {
                    break;
                }
                i14++;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (listM98512l != null) {
            arrayList2.addAll(listSynchronizedList);
        }
        C24197p.m98584k(this.f69780a).m98594u(listSynchronizedList, this.f69789j);
        List<ContactPersonInfo> listM33888j2 = this.f69783d.m33888j2(kw2);
        if (listM33888j2 != null && !listM33888j2.isEmpty()) {
            listSynchronizedList2.addAll(listM33888j2);
        }
        if (listSynchronizedList2 != null && !listSynchronizedList2.isEmpty()) {
            for (int i15 = 0; i15 < listSynchronizedList.size(); i15++) {
                ContactPersonInfo contactPersonInfo2 = listSynchronizedList.get(i15);
                while (true) {
                    if (i11 >= listSynchronizedList2.size()) {
                        listSynchronizedList2.add(listSynchronizedList.get(i15));
                        break;
                    }
                    i11 = ((listSynchronizedList2.get(i11) instanceof ContactPersonInfo) && TextUtils.equals(((ContactPersonInfo) listSynchronizedList2.get(i11)).getPuid(), contactPersonInfo2.getPuid())) ? 0 : i11 + 1;
                }
            }
            listSynchronizedList.clear();
            listSynchronizedList.addAll(listSynchronizedList2);
        }
        return listSynchronizedList;
    }

    public C19074n(Context context) {
        this.f69780a = context;
        this.f69781b = C35189c.m139842N(context);
        this.f69782c = C35187a.m139803v(context);
        this.f69783d = C8768q1.m33733O0(context);
        this.f69784e = C24184c.m98451m(context);
    }
}
