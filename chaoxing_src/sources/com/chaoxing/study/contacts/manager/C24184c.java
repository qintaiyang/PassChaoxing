package com.chaoxing.study.contacts.manager;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.bean.AllowConfig;
import com.chaoxing.study.contacts.bean.C24154a;
import com.chaoxing.study.contacts.bean.C24155b;
import com.chaoxing.study.contacts.bean.C24157d;
import com.chaoxing.study.contacts.bean.C24158e;
import com.chaoxing.study.contacts.bean.ChatAuth;
import com.chaoxing.study.contacts.bean.ContactsAuth;
import com.chaoxing.study.contacts.bean.CourseAuth;
import com.chaoxing.study.contacts.bean.GroupAuth;
import com.chaoxing.study.contacts.bean.SecondAuths;
import com.chaoxing.study.contacts.bean.ServicePickConfig;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.util.C26117w;
import com.rongkecloud.chat.TipMessage;
import com.tencent.connect.common.Constants;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ls.InterfaceC37554b;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p790ns.C38007b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.manager.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24184c extends C10880b {

    /* renamed from: n */
    public static final String f91018n = "PickConfigManager";

    /* renamed from: o */
    public static final String f91019o = "sp_pick_config";

    /* renamed from: p */
    public static volatile C24184c f91020p;

    /* renamed from: b */
    public List<MultipleUnitsInfo> f91021b;

    /* renamed from: c */
    public List<MultipleUnitsInfo> f91022c;

    /* renamed from: d */
    public List<MultipleUnitsInfo> f91023d;

    /* renamed from: e */
    public List<MultipleUnitsInfo> f91024e;

    /* renamed from: f */
    public List<ServicePickConfig> f91025f;

    /* renamed from: g */
    public int f91026g;

    /* renamed from: h */
    public String f91027h;

    /* renamed from: i */
    public String f91028i;

    /* renamed from: j */
    public String f91029j;

    /* renamed from: k */
    public String f91030k;

    /* renamed from: l */
    public String f91031l;

    /* renamed from: m */
    public String f91032m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.c$a */
    public class a implements Observer<C32518b<TDataListNew<MultipleUnitsInfo>>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TDataListNew<MultipleUnitsInfo>> apiResponse) {
            String strSubstring;
            if (apiResponse.m132376g()) {
                C6335d.m22919d().m23008u().mo22909i(C24184c.f91018n, "loadData...isSuccessful");
                TDataListNew<MultipleUnitsInfo> tDataListNew = apiResponse.f125855c;
                if (tDataListNew != null) {
                    if (tDataListNew.getResult() == 1) {
                        C24184c.this.f91021b = tDataListNew.getData();
                        if (C24184c.this.f91021b != null && C24184c.this.f91021b.size() != 0) {
                            C38007b.m156584b().m156588e(C38007b.f140419c, C24184c.this.f91021b);
                            StringBuilder sb2 = new StringBuilder();
                            for (MultipleUnitsInfo multipleUnitsInfo : C24184c.this.f91021b) {
                                if (multipleUnitsInfo != null) {
                                    sb2.append(multipleUnitsInfo.getFid());
                                    sb2.append(",");
                                }
                            }
                            if (sb2.length() == 0) {
                                strSubstring = "";
                            } else {
                                strSubstring = sb2.substring(0, sb2.length() - 1);
                            }
                            C24184c.this.m98456E(strSubstring);
                            return;
                        }
                        C6335d.m22919d().m23008u().mo22911w(C24184c.f91018n, "loadData...pickUnitList is empty");
                        return;
                    }
                    C6335d.m22919d().m23008u().mo22909i(C24184c.f91018n, "loadData...data.getResult() != 1");
                    return;
                }
                C6335d.m22919d().m23008u().mo22911w(C24184c.f91018n, " loadData...data==null ");
                return;
            }
            if (apiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22909i(C24184c.f91018n, "loadData isError e:" + C41628a.m168537a(apiResponse.f125856d));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.c$b */
    public class b implements Observer<C32518b<String>> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    C24184c.this.m98461J(C24184c.this.m98450k(apiResponse.f125855c));
                } else if (apiResponse.m132373d()) {
                    C6335d.m22919d().m23008u().mo22909i(C24184c.f91018n, "loadPickConfigData isError e:" + C41628a.m168537a(apiResponse.f125856d));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.c$c */
    public class c extends C2815a<List<ServicePickConfig>> {
        public c() {
        }
    }

    /* renamed from: C */
    public boolean m98454C(String fid, int fromPick) {
        List<SecondAuths> list = fromPick == 1 ? C24158e.f90892p : fromPick == 2 ? C24157d.f90855p : fromPick == 3 ? C24154a.f90774p : null;
        boolean zM106852d = fromPick != 1;
        if (list != null) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                String showAllDept = list.get(i11).getShowAllDept();
                if (!C26117w.m106867s(showAllDept)) {
                    String strValueOf = String.valueOf(list.get(i11).getFid());
                    if (C26117w.m106852d(strValueOf, "-1")) {
                        zM106852d = C26117w.m106852d(showAllDept, "0");
                    } else if (C26117w.m106852d(strValueOf, fid)) {
                        return C26117w.m106852d(showAllDept, "0");
                    }
                }
            }
        }
        return zM106852d;
    }

    /* renamed from: F */
    public void m98457F() {
        f91020p = null;
    }

    /* renamed from: i */
    public boolean m98465i(int fromPick) {
        if (fromPick == 1) {
            return C24158e.f90889m;
        }
        if (fromPick == 2) {
            return C24157d.f90852m;
        }
        return false;
    }

    /* renamed from: j */
    public int m98466j(String fid, int fromPick) {
        List<SecondAuths> list = fromPick == 1 ? C24158e.f90892p : fromPick == 2 ? C24157d.f90855p : null;
        if (list != null) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (C26117w.m106852d(String.valueOf(list.get(i11).getFid()), fid)) {
                    return list.get(i11).getChooseRoleGroup();
                }
            }
        }
        return 0;
    }

    /* renamed from: t */
    public AllowConfig m98474t(String fid, int fromPick) {
        AllowConfig allowConfig = null;
        List<SecondAuths> list = fromPick == 1 ? C24158e.f90892p : fromPick == 2 ? C24157d.f90855p : fromPick == 3 ? C24154a.f90774p : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Iterator<SecondAuths> it = list.iterator();
        AllowConfig allowConfig2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SecondAuths next = it.next();
            if (next != null) {
                int fid2 = next.getFid();
                if (fid2 == -1) {
                    allowConfig2 = next.getAllowConfig();
                } else if (C26117w.m106852d(String.valueOf(fid2), fid)) {
                    allowConfig = next.getAllowConfig();
                    break;
                }
            }
        }
        return allowConfig != null ? allowConfig : allowConfig2;
    }

    /* renamed from: w */
    public final ServicePickConfig m98477w(List<ServicePickConfig> pickList, String appid) {
        for (int i11 = 0; i11 < pickList.size(); i11++) {
            ServicePickConfig servicePickConfig = pickList.get(i11);
            if (servicePickConfig != null && C26117w.m106852d(appid, servicePickConfig.getAppid())) {
                return servicePickConfig;
            }
        }
        return null;
    }

    /* renamed from: x */
    public int m98478x(String fid, int fromPick) {
        List<SecondAuths> list = fromPick == 1 ? C24158e.f90892p : fromPick == 2 ? C24157d.f90855p : null;
        if (list != null) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (C26117w.m106852d(String.valueOf(list.get(i11).getFid()), fid)) {
                    return list.get(i11).getShowRoleGroup();
                }
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public String m98450k(String json) {
        try {
            JSONObject jSONObject = new JSONObject(json);
            if (jSONObject.optInt("result") == 1) {
                return jSONObject.optString("data");
            }
            C6335d.m22919d().m23008u().mo22909i(f91018n, " getConfigString result != 1");
            return "";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: m */
    public static C24184c m98451m(final Context context) {
        if (f91020p == null) {
            synchronized (C24184c.class) {
                try {
                    if (f91020p == null) {
                        f91020p = new C24184c(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f91020p;
    }

    /* renamed from: A */
    public final void m98452A(ServicePickConfig pickConfig) {
        if (pickConfig == null) {
            C6335d.m22919d().m23008u().mo22911w(f91018n, "initMailPickConfig pickConfig is empty");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91018n, "initMailPickConfig...");
        C24157d.f90840a = pickConfig.getAppid();
        C24157d.f90841b = pickConfig.getFid();
        CourseAuth courseAuth = pickConfig.getCourseAuth();
        if (courseAuth != null) {
            C24157d.f90844e = courseAuth.getShow() == 1;
            C24157d.f90839K = courseAuth.getTitle();
            C24157d.f90835G = courseAuth.getChooseAll() == 1;
            C24157d.f90836H = courseAuth.getChoosePerson() == 1;
            C24157d.f90834F = courseAuth.getMultiple() == 1;
            C24157d.f90833E = courseAuth.getChooseCata() == 1;
            C24157d.f90837I = courseAuth.getChooseCourseClazz() == 1;
            C24157d.f90838J = courseAuth.getManageRange();
        }
        GroupAuth groupAuth = pickConfig.getGroupAuth();
        if (groupAuth != null) {
            C24157d.f90845f = groupAuth.getShow() == 1;
            C24157d.f90832D = groupAuth.getTitle();
            C24157d.f90829A = groupAuth.getChooseAll() == 1;
            C24157d.f90830B = groupAuth.getChoosePerson() == 1;
            C24157d.f90865z = groupAuth.getMultiple() == 1;
            C24157d.f90864y = groupAuth.getChooseCata() == 1;
            C24157d.f90831C = groupAuth.getManageRange();
        }
        ChatAuth chatAuth = pickConfig.getChatAuth();
        if (chatAuth != null) {
            C24157d.f90843d = chatAuth.getShow() == 1;
            C24157d.f90863x = chatAuth.getTitle();
            C24157d.f90860u = chatAuth.getChooseAll() == 1;
            C24157d.f90861v = chatAuth.getChoosePerson() == 1;
            C24157d.f90859t = chatAuth.getMultiple() == 1;
            C24157d.f90858s = chatAuth.getChooseCata() == 1;
            C24157d.f90862w = chatAuth.getManageRange();
        }
        ContactsAuth contactsAuth = pickConfig.getContactsAuth();
        if (contactsAuth != null) {
            C24157d.f90842c = contactsAuth.getShow() == 1;
            C24157d.f90854o = contactsAuth.getManageRange();
            C24157d.f90847h = contactsAuth.getChooseContact() == 1;
            C24157d.f90846g = contactsAuth.getChooseTeam() == 1;
            C24157d.f90856q = contactsAuth.getTitle();
            C24157d.f90853n = contactsAuth.getChooseAll() == 1;
            C24157d.f90852m = contactsAuth.getChoosePerson() == 1;
            C24157d.f90851l = contactsAuth.getMultiple() == 1;
            C24157d.f90850k = contactsAuth.getChooseCata() == 1;
            C24157d.f90849j = contactsAuth.getChooseUnit() == 1;
            C24157d.f90848i = contactsAuth.getChooseStruct() == 1;
            C24157d.f90855p = contactsAuth.getSecondAuths();
            C24157d.f90857r = contactsAuth.getShowAllDept();
        }
    }

    /* renamed from: B */
    public final void m98453B(ServicePickConfig pickConfig) {
        if (pickConfig == null) {
            C6335d.m22919d().m23008u().mo22911w(f91018n, "initNoticePickConfig pickConfig is empty");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91018n, "initNoticePickConfig...");
        C24158e.f90877a = pickConfig.getAppid();
        C24158e.f90878b = pickConfig.getFid();
        CourseAuth courseAuth = pickConfig.getCourseAuth();
        if (courseAuth != null) {
            C24158e.f90881e = courseAuth.getShow() == 1;
            C24158e.f90876K = courseAuth.getTitle();
            C24158e.f90872G = courseAuth.getChooseAll() == 1;
            C24158e.f90873H = courseAuth.getChoosePerson() == 1;
            C24158e.f90871F = courseAuth.getMultiple() == 1;
            C24158e.f90870E = courseAuth.getChooseCata() == 1;
            C24158e.f90874I = courseAuth.getChooseCourseClazz() == 1;
            C24158e.f90875J = courseAuth.getManageRange();
        }
        GroupAuth groupAuth = pickConfig.getGroupAuth();
        if (groupAuth != null) {
            C24158e.f90882f = groupAuth.getShow() == 1;
            C24158e.f90869D = groupAuth.getTitle();
            C24158e.f90866A = groupAuth.getChooseAll() == 1;
            C24158e.f90867B = groupAuth.getChoosePerson() == 1;
            C24158e.f90902z = groupAuth.getMultiple() == 1;
            C24158e.f90901y = groupAuth.getChooseCata() == 1;
            C24158e.f90868C = groupAuth.getManageRange();
        }
        ChatAuth chatAuth = pickConfig.getChatAuth();
        if (chatAuth != null) {
            C24158e.f90880d = chatAuth.getShow() == 1;
            C24158e.f90900x = chatAuth.getTitle();
            C24158e.f90897u = chatAuth.getChooseAll() == 1;
            C24158e.f90898v = chatAuth.getChoosePerson() == 1;
            C24158e.f90896t = chatAuth.getMultiple() == 1;
            C24158e.f90895s = chatAuth.getChooseCata() == 1;
            C24158e.f90899w = chatAuth.getManageRange();
        }
        ContactsAuth contactsAuth = pickConfig.getContactsAuth();
        if (contactsAuth != null) {
            C24158e.f90879c = contactsAuth.getShow() == 1;
            C24158e.f90891o = contactsAuth.getManageRange();
            C24158e.f90884h = contactsAuth.getChooseContact() == 1;
            C24158e.f90883g = contactsAuth.getChooseTeam() == 1;
            C24158e.f90893q = contactsAuth.getTitle();
            C24158e.f90890n = contactsAuth.getChooseAll() == 1;
            C24158e.f90889m = contactsAuth.getChoosePerson() == 1;
            C24158e.f90888l = contactsAuth.getMultiple() == 1;
            C24158e.f90887k = contactsAuth.getChooseCata() == 1;
            C24158e.f90886j = contactsAuth.getChooseUnit() == 1;
            C24158e.f90885i = contactsAuth.getChooseStruct() == 1;
            C24158e.f90892p = contactsAuth.getSecondAuths();
            C24158e.f90894r = contactsAuth.getShowAllDept();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0096 A[PHI: r17
  0x0096: PHI (r17v7 java.lang.StringBuilder) = (r17v5 java.lang.StringBuilder), (r17v5 java.lang.StringBuilder), (r17v8 java.lang.StringBuilder) binds: [B:24:0x0094, B:22:0x008e, B:17:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019f  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m98459H(final List<MultipleUnitsInfo> showUnitList) {
        int i11;
        String strSubstring;
        StringBuilder sb2;
        StringBuilder sb3;
        Iterator<MultipleUnitsInfo> it;
        StringBuilder sb4;
        StringBuilder sb5;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (showUnitList == null || showUnitList.size() == 0) {
            C6335d.m22919d().m23008u().mo22911w(f91018n, "setShowUnitList showUnitList,return");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91018n, "setShowUnitList...");
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        StringBuilder sb8 = new StringBuilder();
        StringBuilder sb9 = new StringBuilder();
        StringBuilder sb10 = new StringBuilder();
        StringBuilder sb11 = new StringBuilder();
        Iterator<MultipleUnitsInfo> it2 = showUnitList.iterator();
        while (it2.hasNext()) {
            MultipleUnitsInfo next = it2.next();
            if (next != null) {
                String fid = next.getFid();
                String type = next.getType();
                AllowConfig allowConfigM98474t = m98474t(fid, 1);
                it = it2;
                if (allowConfigM98474t != null) {
                    int contacts = allowConfigM98474t.getContacts();
                    sb4 = sb10;
                    int structure = allowConfigM98474t.getStructure();
                    if (C26117w.m106852d(type, "1")) {
                        sb5 = sb11;
                        i15 = 1;
                        if (contacts == 1) {
                            this.f91022c.add(next);
                            if (C26117w.m106852d(fid, C10882d.f36811a)) {
                                if (C26117w.m106852d(type, "1")) {
                                    i16 = 1;
                                    if (contacts == 1) {
                                        sb6.append(fid);
                                        sb6.append(",");
                                    }
                                } else {
                                    i16 = 1;
                                }
                                if (C26117w.m106852d(type, "2") && structure == i16) {
                                    sb7.append(fid);
                                    sb7.append(",");
                                } else if (C26117w.m106852d(type, "3")) {
                                    if (contacts == i16 && structure == i16) {
                                        sb6.append(fid);
                                        sb6.append(",");
                                        sb7.append(fid);
                                        sb7.append(",");
                                    } else if (contacts == i16) {
                                        sb6.append(fid);
                                        sb6.append(",");
                                    } else if (structure == i16) {
                                        sb7.append(fid);
                                        sb7.append(",");
                                    }
                                }
                            } else {
                                sb7.append(fid);
                                sb7.append(",");
                            }
                        }
                    } else {
                        sb5 = sb11;
                        i15 = 1;
                    }
                    if ((C26117w.m106852d(type, "2") && structure == i15) || C26117w.m106852d(type, "3")) {
                    }
                    if (C26117w.m106852d(fid, C10882d.f36811a)) {
                    }
                } else {
                    sb4 = sb10;
                    sb5 = sb11;
                }
                AllowConfig allowConfigM98474t2 = m98474t(fid, 2);
                if (allowConfigM98474t2 != null) {
                    int contacts2 = allowConfigM98474t2.getContacts();
                    int structure2 = allowConfigM98474t2.getStructure();
                    if (C26117w.m106852d(type, "1")) {
                        i13 = 1;
                        if (contacts2 == 1) {
                            this.f91023d.add(next);
                            if (C26117w.m106852d(fid, C10882d.f36811a)) {
                                if (C26117w.m106852d(type, "1")) {
                                    i14 = 1;
                                    if (contacts2 == 1) {
                                        sb8.append(fid);
                                        sb8.append(",");
                                    }
                                } else {
                                    i14 = 1;
                                }
                                if (C26117w.m106852d(type, "2") && structure2 == i14) {
                                    sb9.append(fid);
                                    sb9.append(",");
                                } else if (C26117w.m106852d(type, "3")) {
                                    if (contacts2 == i14 && structure2 == i14) {
                                        sb8.append(fid);
                                        sb8.append(",");
                                        sb9.append(fid);
                                        sb9.append(",");
                                    } else if (contacts2 == i14) {
                                        sb8.append(fid);
                                        sb8.append(",");
                                    } else if (structure2 == i14) {
                                        sb9.append(fid);
                                        sb9.append(",");
                                    }
                                }
                            } else {
                                sb9.append(fid);
                                sb9.append(",");
                            }
                        }
                    } else {
                        i13 = 1;
                    }
                    if ((C26117w.m106852d(type, "2") && structure2 == i13) || C26117w.m106852d(type, "3")) {
                    }
                    if (C26117w.m106852d(fid, C10882d.f36811a)) {
                    }
                }
                AllowConfig allowConfigM98474t3 = m98474t(fid, 3);
                if (allowConfigM98474t3 != null) {
                    int contacts3 = allowConfigM98474t3.getContacts();
                    int structure3 = allowConfigM98474t3.getStructure();
                    if (C26117w.m106852d(type, "1")) {
                        i12 = 1;
                        if (contacts3 == 1) {
                            this.f91024e.add(next);
                            if (C26117w.m106852d(fid, C10882d.f36811a)) {
                                sb3 = sb5;
                                if (C26117w.m106852d(type, "1")) {
                                    sb2 = sb4;
                                    if (contacts3 == 1) {
                                        sb2.append(fid);
                                        sb2.append(",");
                                    }
                                } else {
                                    sb2 = sb4;
                                }
                                if (C26117w.m106852d(type, "2") && structure3 == 1) {
                                    sb3.append(fid);
                                    sb3.append(",");
                                } else if (C26117w.m106852d(type, "3")) {
                                    if (contacts3 == 1 && structure3 == 1) {
                                        sb2.append(fid);
                                        sb2.append(",");
                                        sb3.append(fid);
                                        sb3.append(",");
                                    } else if (contacts3 == 1) {
                                        sb2.append(fid);
                                        sb2.append(",");
                                    } else if (structure3 == 1) {
                                        sb3.append(fid);
                                        sb3.append(",");
                                    }
                                }
                            } else {
                                sb3 = sb5;
                                sb3.append(fid);
                                sb3.append(",");
                            }
                        }
                    } else {
                        i12 = 1;
                    }
                    if ((C26117w.m106852d(type, "2") && structure3 == i12) || C26117w.m106852d(type, "3")) {
                    }
                    if (C26117w.m106852d(fid, C10882d.f36811a)) {
                    }
                } else {
                    sb3 = sb5;
                }
                sb2 = sb4;
            } else {
                sb2 = sb10;
                sb3 = sb11;
                it = it2;
            }
            sb11 = sb3;
            sb10 = sb2;
            it2 = it;
        }
        StringBuilder sb12 = sb10;
        StringBuilder sb13 = sb11;
        if (sb6.length() == 0) {
            strSubstring = "";
            i11 = 1;
        } else {
            i11 = 1;
            strSubstring = sb6.substring(0, sb6.length() - 1);
        }
        this.f91027h = strSubstring;
        this.f91028i = sb7.length() == 0 ? "" : sb7.substring(0, sb7.length() - i11);
        this.f91029j = sb8.length() == 0 ? "" : sb8.substring(0, sb8.length() - i11);
        this.f91030k = sb9.length() == 0 ? "" : sb9.substring(0, sb9.length() - i11);
        this.f91031l = sb12.length() == 0 ? "" : sb12.substring(0, sb12.length() - i11);
        this.f91032m = sb13.length() != 0 ? sb13.substring(0, sb13.length() - i11) : "";
    }

    /* renamed from: I */
    public void m98460I(int fromPick) {
        this.f91026g = fromPick;
    }

    /* renamed from: f */
    public String m98462f() {
        return this.f91031l;
    }

    /* renamed from: g */
    public String m98463g() {
        return this.f91032m;
    }

    /* renamed from: h */
    public List<MultipleUnitsInfo> m98464h() {
        return this.f91024e;
    }

    /* renamed from: l */
    public int m98467l() {
        return this.f91026g;
    }

    /* renamed from: n */
    public String m98468n() {
        return this.f91029j;
    }

    /* renamed from: o */
    public String m98469o() {
        return this.f91030k;
    }

    /* renamed from: p */
    public List<MultipleUnitsInfo> m98470p() {
        return this.f91023d;
    }

    /* renamed from: q */
    public String m98471q() {
        return this.f91027h;
    }

    /* renamed from: r */
    public String m98472r() {
        return this.f91028i;
    }

    /* renamed from: s */
    public List<MultipleUnitsInfo> m98473s() {
        return this.f91022c;
    }

    /* renamed from: u */
    public final List<ServicePickConfig> m98475u() {
        List<ServicePickConfig> list = this.f91025f;
        if (list != null && list.size() > 0) {
            return this.f91025f;
        }
        m98461J(C22775j0.m91367f(this.f36805a, f91019o, ""));
        return this.f91025f;
    }

    /* renamed from: v */
    public List<MultipleUnitsInfo> m98476v() {
        return this.f91021b;
    }

    /* renamed from: y */
    public final void m98479y(ServicePickConfig pickConfig) {
        if (pickConfig == null) {
            C6335d.m22919d().m23008u().mo22911w(f91018n, "initChatPickConfig pickConfig is empty");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91018n, "initChatPickConfig...");
        C24154a.f90759a = pickConfig.getAppid();
        C24154a.f90760b = pickConfig.getFid();
        CourseAuth courseAuth = pickConfig.getCourseAuth();
        if (courseAuth != null) {
            C24154a.f90763e = courseAuth.getShow() == 1;
            C24154a.f90758K = courseAuth.getTitle();
            C24154a.f90754G = courseAuth.getChooseAll() == 1;
            C24154a.f90755H = courseAuth.getChoosePerson() == 1;
            C24154a.f90753F = courseAuth.getMultiple() == 1;
            C24154a.f90752E = courseAuth.getChooseCata() == 1;
            C24154a.f90756I = courseAuth.getChooseCourseClazz() == 1;
            C24154a.f90757J = courseAuth.getManageRange();
        }
        GroupAuth groupAuth = pickConfig.getGroupAuth();
        if (groupAuth != null) {
            C24154a.f90764f = groupAuth.getShow() == 1;
            C24154a.f90751D = groupAuth.getTitle();
            C24154a.f90748A = groupAuth.getChooseAll() == 1;
            C24154a.f90749B = groupAuth.getChoosePerson() == 1;
            C24154a.f90784z = groupAuth.getMultiple() == 1;
            C24154a.f90783y = groupAuth.getChooseCata() == 1;
            C24154a.f90750C = groupAuth.getManageRange();
        }
        ChatAuth chatAuth = pickConfig.getChatAuth();
        if (chatAuth != null) {
            C24154a.f90762d = chatAuth.getShow() == 1;
            C24154a.f90782x = chatAuth.getTitle();
            C24154a.f90779u = chatAuth.getChooseAll() == 1;
            C24154a.f90780v = chatAuth.getChoosePerson() == 1;
            C24154a.f90778t = chatAuth.getMultiple() == 1;
            C24154a.f90777s = chatAuth.getChooseCata() == 1;
            C24154a.f90781w = chatAuth.getManageRange();
        }
        ContactsAuth contactsAuth = pickConfig.getContactsAuth();
        if (contactsAuth != null) {
            C24154a.f90761c = contactsAuth.getShow() == 1;
            C24154a.f90773o = contactsAuth.getManageRange();
            C24154a.f90766h = contactsAuth.getChooseContact() == 1;
            C24154a.f90765g = contactsAuth.getChooseTeam() == 1;
            C24154a.f90775q = contactsAuth.getTitle();
            C24154a.f90772n = contactsAuth.getChooseAll() == 1;
            C24154a.f90771m = contactsAuth.getChoosePerson() == 1;
            C24154a.f90770l = contactsAuth.getMultiple() == 1;
            C24154a.f90769k = contactsAuth.getChooseCata() == 1;
            C24154a.f90768j = contactsAuth.getChooseUnit() == 1;
            C24154a.f90767i = contactsAuth.getChooseStruct() == 1;
            C24154a.f90774p = contactsAuth.getSecondAuths();
            C24154a.f90776r = contactsAuth.getShowAllDept();
        }
    }

    /* renamed from: z */
    public final void m98480z(ServicePickConfig pickConfig) {
        if (pickConfig == null) {
            C6335d.m22919d().m23008u().mo22911w(f91018n, "initGroupPickConfig pickConfig is empty");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91018n, "initGroupPickConfig...");
        C24155b.f90796a = pickConfig.getAppid();
        C24155b.f90797b = pickConfig.getFid();
        CourseAuth courseAuth = pickConfig.getCourseAuth();
        if (courseAuth != null) {
            C24155b.f90800e = courseAuth.getShow() == 1;
            C24155b.f90795K = courseAuth.getTitle();
            C24155b.f90791G = courseAuth.getChooseAll() == 1;
            C24155b.f90792H = courseAuth.getChoosePerson() == 1;
            C24155b.f90790F = courseAuth.getMultiple() == 1;
            C24155b.f90789E = courseAuth.getChooseCata() == 1;
            C24155b.f90793I = courseAuth.getChooseCourseClazz() == 1;
            C24155b.f90794J = courseAuth.getManageRange();
        }
        GroupAuth groupAuth = pickConfig.getGroupAuth();
        if (groupAuth != null) {
            C24155b.f90801f = groupAuth.getShow() == 1;
            C24155b.f90788D = groupAuth.getTitle();
            C24155b.f90785A = groupAuth.getChooseAll() == 1;
            C24155b.f90786B = groupAuth.getChoosePerson() == 1;
            C24155b.f90821z = groupAuth.getMultiple() == 1;
            C24155b.f90820y = groupAuth.getChooseCata() == 1;
            C24155b.f90787C = groupAuth.getManageRange();
        }
        ChatAuth chatAuth = pickConfig.getChatAuth();
        if (chatAuth != null) {
            C24155b.f90799d = chatAuth.getShow() == 1;
            C24155b.f90819x = chatAuth.getTitle();
            C24155b.f90816u = chatAuth.getChooseAll() == 1;
            C24155b.f90817v = chatAuth.getChoosePerson() == 1;
            C24155b.f90815t = chatAuth.getMultiple() == 1;
            C24155b.f90814s = chatAuth.getChooseCata() == 1;
            C24155b.f90818w = chatAuth.getManageRange();
        }
        ContactsAuth contactsAuth = pickConfig.getContactsAuth();
        if (contactsAuth != null) {
            C24155b.f90798c = contactsAuth.getShow() == 1;
            C24155b.f90810o = contactsAuth.getManageRange();
            C24155b.f90803h = contactsAuth.getChooseContact() == 1;
            C24155b.f90802g = contactsAuth.getChooseTeam() == 1;
            C24155b.f90812q = contactsAuth.getTitle();
            C24155b.f90809n = contactsAuth.getChooseAll() == 1;
            C24155b.f90808m = contactsAuth.getChoosePerson() == 1;
            C24155b.f90807l = contactsAuth.getMultiple() == 1;
            C24155b.f90806k = contactsAuth.getChooseCata() == 1;
            C24155b.f90805j = contactsAuth.getChooseUnit() == 1;
            C24155b.f90804i = contactsAuth.getChooseStruct() == 1;
            C24155b.f90811p = contactsAuth.getSecondAuths();
            C24155b.f90813r = contactsAuth.getShowAllDept();
        }
    }

    public C24184c(Context mContext) {
        super(mContext);
        this.f91021b = new ArrayList();
        this.f91022c = new ArrayList();
        this.f91023d = new ArrayList();
        this.f91024e = new ArrayList();
        this.f91025f = new ArrayList();
        m98455D();
    }

    /* renamed from: D */
    public void m98455D() {
        m98458G();
        ((InterfaceC37554b) C32535s.m132432d("https://structureyd.chaoxing.com/", true).m160426g(InterfaceC37554b.class)).m154425e(AccountManager.m97946E().m97969F().getPuid(), "3").observeForever(new a());
    }

    /* renamed from: E */
    public final void m98456E(String fids) {
        if (C26117w.m106867s(fids)) {
            C6335d.m22919d().mo22911w(f91018n, "loadPickConfigData fids is empty");
            return;
        }
        String fid = AccountManager.m97946E().m97969F().getFid();
        if (fids.contains(C10882d.f36811a)) {
            fid = C10882d.f36811a;
        }
        ((InterfaceC37554b) C32535s.m132432d("https://structureyd.chaoxing.com/", true).m160426g(InterfaceC37554b.class)).m154421a("1000,3000,5000,6000", fid, fids).observeForever(new b());
    }

    /* renamed from: G */
    public final void m98458G() {
        C24157d.m98284a();
        C24158e.m98285a();
        C24155b.m98258a();
        C24154a.m98257a();
        this.f91021b = null;
        this.f91022c.clear();
        this.f91023d.clear();
        this.f91024e.clear();
        this.f91027h = "";
        this.f91028i = "";
        this.f91029j = "";
        this.f91030k = "";
        this.f91031l = "";
        this.f91032m = "";
    }

    /* renamed from: J */
    public final void m98461J(String pickString) {
        if (C33960f.m137127c(pickString)) {
            C6335d.m22919d().m23008u().mo22911w(f91018n, "updateConfig isBlank,return");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91018n, "updatePickConfig...");
        try {
            C22775j0.m91371j(this.f36805a, f91019o, pickString);
            this.f91025f = (List) C41243d.m166798a().m107936s(pickString, new c().m2969g());
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22911w(f91018n, "updatePickConfig e=" + e11);
        }
        List<ServicePickConfig> list = this.f91025f;
        if (list != null && list.size() > 0) {
            m98453B(m98477w(this.f91025f, Constants.DEFAULT_UIN));
            m98480z(m98477w(this.f91025f, "3000"));
            m98452A(m98477w(this.f91025f, TipMessage.FLAG_ATIVE_LEAVE_GROUP));
            m98479y(m98477w(this.f91025f, "6000"));
            m98459H(this.f91021b);
            return;
        }
        C6335d.m22919d().m23008u().mo22911w(f91018n, "updatePickConfig pickList is empty");
    }
}
