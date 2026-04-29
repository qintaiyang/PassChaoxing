package com.chaoxing.study.contacts.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.bean.Fid2DeptDescription;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import ml.C37777n;
import p693js.C35187a;
import p693js.C35188b;
import p693js.C35192f;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.manager.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24190i extends C10880b {

    /* renamed from: c */
    public static final String f91045c = "UnitDeptCountManager";

    /* renamed from: d */
    public static C24190i f91046d;

    /* renamed from: e */
    public static C35187a f91047e;

    /* renamed from: f */
    public static C35188b f91048f;

    /* renamed from: g */
    public static Set<InterfaceC24187f> f91049g = new HashSet();

    /* renamed from: b */
    public String f91050b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.i$a */
    public class a implements Comparator<Integer> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Integer o12, Integer o22) {
            return Integer.compare(o22.intValue(), o12.intValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.i$b */
    public class b implements Comparator<Fid2DeptDescription> {

        /* renamed from: a */
        public final /* synthetic */ String f91052a;

        /* renamed from: b */
        public final /* synthetic */ ContactPersonInfo f91053b;

        public b(final String val$userFid, final ContactPersonInfo val$contactPersonInfo) {
            this.f91052a = val$userFid;
            this.f91053b = val$contactPersonInfo;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Fid2DeptDescription o12, Fid2DeptDescription o22) {
            if (TextUtils.equals(o12.getFid(), this.f91052a) && !TextUtils.equals(o12.getFid(), o22.getFid())) {
                return -1;
            }
            if (TextUtils.equals(o22.getFid(), this.f91052a) && !TextUtils.equals(o12.getFid(), o22.getFid())) {
                return 1;
            }
            if (TextUtils.equals(o12.getFid(), this.f91053b.getUnitFid()) && !TextUtils.equals(o12.getFid(), o22.getFid()) && !TextUtils.equals(o22.getFid(), this.f91052a)) {
                return -1;
            }
            if (TextUtils.equals(o22.getFid(), this.f91053b.getUnitFid()) && !TextUtils.equals(o12.getFid(), o22.getFid()) && !TextUtils.equals(o12.getFid(), this.f91052a)) {
                return 1;
            }
            if (!TextUtils.equals(o12.getFid(), o22.getFid())) {
                if (Long.parseLong(o12.getFid()) < Long.parseLong(o22.getFid())) {
                    return -1;
                }
                return 1;
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.i$c */
    public class c implements Comparator<ContactPersonInfo> {
        public c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo o12, ContactPersonInfo o22) {
            if (o12.getCata() != o22.getCata()) {
                if (o12.getCata() >= o22.getCata()) {
                    return 1;
                }
                return -1;
            }
            if (o12.getFullpinyin() != null && o22.getFullpinyin() != null && o12.getFullpinyin().compareTo(o22.getFullpinyin()) != 0) {
                if (o12.getFullpinyin().compareTo(o22.getFullpinyin()) >= 0) {
                    return 1;
                }
                return -1;
            }
            if (o12.getName() != null && o22.getName() != null && o12.getName().compareTo(o22.getName()) != 0) {
                if (o12.getName().compareTo(o22.getName()) >= 0) {
                    return 1;
                }
                return -1;
            }
            return 0;
        }
    }

    /* renamed from: c */
    public void m98504c(InterfaceC24187f pUnitDeptCountInterface) {
        f91049g.add(pUnitDeptCountInterface);
    }

    /* renamed from: d */
    public void m98505d(String fid, List<ContactsDepartmentInfo> listDept, boolean isRefresh, long lastUpdateTime, String mcode) {
        C6335d.m22919d().m23008u().mo22909i(f91045c, "calUnitDeptUserCount fid =" + fid + "isRefresh =" + isRefresh + ",listDept--" + listDept.size());
        Map<String, Integer> mapM139969h = C35192f.m139960t(this.f36805a).m139969h(fid);
        ArrayList<ContactsDepartmentInfo> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (listDept.size() > 0) {
            for (int i11 = 0; i11 < listDept.size(); i11++) {
                if (listDept.get(i11).getCustom() == 1 || listDept.get(i11).getOpen() == 2) {
                    arrayList2.add(listDept.get(i11));
                } else {
                    arrayList.add(listDept.get(i11));
                }
            }
            listDept.clear();
        }
        TreeMap treeMap = new TreeMap();
        for (ContactsDepartmentInfo contactsDepartmentInfo : arrayList) {
            int level = contactsDepartmentInfo.getLevel();
            if (treeMap.containsKey(Integer.valueOf(level))) {
                treeMap.get(Integer.valueOf(level)).add(contactsDepartmentInfo);
            } else {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(contactsDepartmentInfo);
                treeMap.put(Integer.valueOf(level), arrayList3);
            }
        }
        if (treeMap.isEmpty()) {
            C6335d.m22919d().m23008u().mo22911w(f91045c, "calUnitDeptUserCount levelMap is empty,return");
            return;
        }
        Map<Integer, List<ContactsDepartmentInfo>> mapM98513m = m98513m(treeMap);
        HashMap map = new HashMap();
        for (Integer num : mapM98513m.keySet()) {
            int iIntValue = num.intValue();
            List<ContactsDepartmentInfo> list = mapM98513m.get(num);
            if (list == null || list.isEmpty()) {
                Map<Integer, List<ContactsDepartmentInfo>> map2 = mapM98513m;
                C6335d.m22919d().m23008u().mo22911w(f91045c, "calUnitDeptUserCount isEmpty key=" + iIntValue);
                mapM98513m = map2;
            } else {
                for (ContactsDepartmentInfo contactsDepartmentInfo2 : list) {
                    String id2 = contactsDepartmentInfo2.getId();
                    if (TextUtils.isEmpty(id2)) {
                        C6335d.m22919d().m23008u().mo22911w(f91045c, "calUnitDeptUserCount isEmpty infoId...");
                    } else {
                        Integer num2 = mapM139969h.get(id2);
                        Map<Integer, List<ContactsDepartmentInfo>> map3 = mapM98513m;
                        if (contactsDepartmentInfo2.getHideUser() == 1) {
                            num2 = 0;
                        }
                        int iM98515o = m98515o(map, id2, num2);
                        String pid = contactsDepartmentInfo2.getPid();
                        if (TextUtils.isEmpty(pid)) {
                            C6335d.m22919d().m23008u().mo22911w(f91045c, "calUnitDeptUserCount isEmpty infoId222...");
                        } else {
                            m98515o(map, pid, Integer.valueOf(iM98515o));
                        }
                        mapM98513m = map3;
                    }
                }
            }
        }
        for (ContactsDepartmentInfo contactsDepartmentInfo3 : arrayList) {
            Integer num3 = map.get(contactsDepartmentInfo3.getId());
            if (num3 != null) {
                contactsDepartmentInfo3.setUsercount(num3.intValue());
                C6335d.m22919d().m23008u().mo22909i(f91045c, "calDeptUsersByUnitRefresh 单位fid：" + fid + ",部门名称：" + contactsDepartmentInfo3.getName() + ",部门人数：" + num3);
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2);
        arrayList4.addAll(arrayList);
        if (arrayList4.size() > 0) {
            boolean zM139819o = f91047e.m139819o(fid);
            boolean zM139807F = f91047e.m139807F(arrayList4);
            C6335d.m22919d().m23008u().mo22909i(f91045c, "calDeptUsersByUnitRefresh insResult = " + zM139807F + ",delResult=" + zM139819o + "," + lastUpdateTime + "," + mcode);
        }
        if (lastUpdateTime > 0) {
            C22775j0.m91371j(this.f36805a, this.f91050b + "_" + fid + C37777n.f139419r, String.valueOf(lastUpdateTime));
        }
        if (TextUtils.isEmpty(mcode)) {
            return;
        }
        C22775j0.m91371j(this.f36805a, this.f91050b + "_" + fid + C24169d.f90917q, mcode);
    }

    /* renamed from: e */
    public void m98506e(String fid, Map<String, Integer> mapDeptUserCount, boolean isRefresh) {
        int iIntValue;
        List<ContactsDepartmentInfo> listM139805C = f91047e.m139805C(fid);
        C6335d.m22919d().m23008u().mo22909i(f91045c, "calUnitDeptUserCount fid =" + fid + "isRefresh =" + isRefresh + ",visDeptsList--" + listM139805C.size());
        TreeMap treeMap = new TreeMap();
        for (ContactsDepartmentInfo contactsDepartmentInfo : listM139805C) {
            int level = contactsDepartmentInfo.getLevel();
            if (treeMap.containsKey(Integer.valueOf(level))) {
                treeMap.get(Integer.valueOf(level)).add(contactsDepartmentInfo);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(contactsDepartmentInfo);
                treeMap.put(Integer.valueOf(level), arrayList);
            }
        }
        if (treeMap.isEmpty()) {
            C6335d.m22919d().m23008u().mo22911w(f91045c, "calUnitDeptUserCount levelMap is empty,return");
            return;
        }
        Map<Integer, List<ContactsDepartmentInfo>> mapM98513m = m98513m(treeMap);
        HashMap map = new HashMap();
        Iterator<Integer> it = mapM98513m.keySet().iterator();
        while (true) {
            iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            Integer next = it.next();
            int iIntValue2 = next.intValue();
            List<ContactsDepartmentInfo> list = mapM98513m.get(next);
            if (list == null || list.isEmpty()) {
                C6335d.m22919d().m23008u().mo22911w(f91045c, "calUnitDeptUserCount isEmpty key=" + iIntValue2);
            } else {
                for (ContactsDepartmentInfo contactsDepartmentInfo2 : list) {
                    String id2 = contactsDepartmentInfo2.getId();
                    if (TextUtils.isEmpty(id2)) {
                        C6335d.m22919d().m23008u().mo22911w(f91045c, "calUnitDeptUserCount isEmpty infoId...");
                    } else {
                        Integer num = mapDeptUserCount.get(id2);
                        if (contactsDepartmentInfo2.getHideUser() == 1) {
                            num = 0;
                        }
                        int iM98515o = m98515o(map, id2, num);
                        String pid = contactsDepartmentInfo2.getPid();
                        if (TextUtils.isEmpty(pid)) {
                            C6335d.m22919d().m23008u().mo22911w(f91045c, "calUnitDeptUserCount isEmpty infoId222...");
                        } else {
                            m98515o(map, pid, Integer.valueOf(iM98515o));
                        }
                    }
                }
            }
        }
        for (ContactsDepartmentInfo contactsDepartmentInfo3 : listM139805C) {
            Integer num2 = map.get(contactsDepartmentInfo3.getId());
            if (num2 != null) {
                contactsDepartmentInfo3.setUsercount(num2.intValue());
                f91047e.m139808G(contactsDepartmentInfo3);
                iIntValue += num2.intValue();
            }
        }
        C6335d.m22919d().m23008u().mo22909i(f91045c, "total person=" + iIntValue + "f=" + fid);
    }

    /* renamed from: f */
    public final boolean m98507f() {
        List<MultipleUnitsInfo> listM98476v = C24184c.m98451m(this.f36805a).m98476v();
        if (listM98476v == null || listM98476v.size() == 0) {
            return false;
        }
        for (MultipleUnitsInfo multipleUnitsInfo : listM98476v) {
            if (multipleUnitsInfo != null && TextUtils.equals(C10882d.f36811a, multipleUnitsInfo.getFid())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<ContactPersonInfo> m98508g(List<ContactPersonInfo> listSearchContact) {
        Map map;
        Map map2;
        ArrayList arrayList = new ArrayList();
        if (listSearchContact == null || listSearchContact.isEmpty()) {
            C6335d.m22919d().m23008u().mo22911w(f91045c, "listSearchAllContact is empty,return");
            return arrayList;
        }
        HashMap map3 = new HashMap();
        for (int i11 = 0; i11 < listSearchContact.size(); i11++) {
            ContactPersonInfo contactPersonInfo = listSearchContact.get(i11);
            String uid = contactPersonInfo.getUid();
            String unitFid = contactPersonInfo.getUnitFid();
            if (!TextUtils.isEmpty(unitFid)) {
                if (TextUtils.equals(unitFid, "-1")) {
                    contactPersonInfo.setCata(2);
                }
                ContactPersonInfo contactPersonInfo2 = (ContactPersonInfo) map3.get(uid);
                if (contactPersonInfo2 == null) {
                    map3.put(uid, contactPersonInfo);
                    if (TextUtils.isEmpty(contactPersonInfo.getDescription())) {
                        contactPersonInfo.getDeptMap().put(unitFid, "");
                    } else {
                        contactPersonInfo.getDeptMap().put(unitFid, contactPersonInfo.getDescription());
                    }
                } else if (contactPersonInfo.getCata() == 1) {
                    map3.put(uid, contactPersonInfo);
                    if (TextUtils.isEmpty(contactPersonInfo.getDescription())) {
                        contactPersonInfo2.getDeptMap().put(unitFid, "");
                    } else {
                        contactPersonInfo2.getDeptMap().put(unitFid, contactPersonInfo.getDescription());
                    }
                    contactPersonInfo.setDeptMap(contactPersonInfo2.getDeptMap());
                } else {
                    map3.put(uid, contactPersonInfo2);
                    if (TextUtils.isEmpty(contactPersonInfo.getDescription())) {
                        contactPersonInfo2.getDeptMap().put(unitFid, "");
                    } else {
                        contactPersonInfo2.getDeptMap().put(unitFid, contactPersonInfo.getDescription());
                    }
                }
            }
        }
        if (map3.isEmpty()) {
            C6335d.m22919d().m23008u().mo22911w(f91045c, "listSearchAllContact is empty22222,return");
            return arrayList;
        }
        Map map4 = new HashMap();
        boolean zMo63249j = C40307a.m163710d().mo63249j();
        C35188b c35188b = f91048f;
        List<MultipleUnitsInfo> listM139835j = c35188b != null ? c35188b.m139835j() : null;
        if (listM139835j != null && !listM139835j.isEmpty()) {
            for (MultipleUnitsInfo multipleUnitsInfo : listM139835j) {
                if (zMo63249j) {
                    map4.put(multipleUnitsInfo.getFid(), "1");
                } else if (TextUtils.equals(multipleUnitsInfo.getIsOpenUnit(), "1")) {
                    map4.put(multipleUnitsInfo.getFid(), "1");
                }
            }
        }
        String fid = AccountManager.m97946E().m97969F().getFid();
        Iterator it = map3.keySet().iterator();
        while (it.hasNext()) {
            ContactPersonInfo contactPersonInfo3 = (ContactPersonInfo) map3.get((String) it.next());
            Map<String, String> deptMap = contactPersonInfo3.getDeptMap();
            if (deptMap == null || deptMap.isEmpty()) {
                map = map4;
                contactPersonInfo3.setDescription("");
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (String str : deptMap.keySet()) {
                    if (TextUtils.equals((String) map4.get(str), "1")) {
                        String str2 = deptMap.get(str);
                        if (TextUtils.isEmpty(str2)) {
                            map2 = map4;
                        } else {
                            Fid2DeptDescription fid2DeptDescription = new Fid2DeptDescription();
                            fid2DeptDescription.setFid(str);
                            fid2DeptDescription.setDeptDescription(str2);
                            arrayList2.add(fid2DeptDescription);
                            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                            StringBuilder sb2 = new StringBuilder();
                            map2 = map4;
                            sb2.append("convertDeptDescription k=");
                            sb2.append(str);
                            sb2.append(",deptDescription=");
                            sb2.append(str2);
                            abstractC6346oM23008u.mo22905d(f91045c, sb2.toString());
                        }
                    }
                    map4 = map2;
                }
                map = map4;
                if (!arrayList2.isEmpty()) {
                    int i12 = 0;
                    boolean z11 = false;
                    while (true) {
                        if (i12 >= arrayList2.size()) {
                            break;
                        }
                        Fid2DeptDescription fid2DeptDescription2 = (Fid2DeptDescription) arrayList2.get(i12);
                        String deptDescription = fid2DeptDescription2.getDeptDescription();
                        if (!TextUtils.isEmpty(deptDescription)) {
                            String fid2 = fid2DeptDescription2.getFid();
                            if (TextUtils.equals(fid2, contactPersonInfo3.getFid())) {
                                contactPersonInfo3.setDescription(deptDescription);
                                z11 = true;
                                break;
                            }
                            if (TextUtils.equals(fid2, fid)) {
                                contactPersonInfo3.setDescription(deptDescription);
                                z11 = true;
                            }
                        }
                        i12++;
                    }
                    if (!z11) {
                        Collections.sort(arrayList2, new Comparator() { // from class: com.chaoxing.study.contacts.manager.g
                            @Override // java.util.Comparator
                            public final int compare(Object obj, Object obj2) {
                                return C24190i.m98501a((Fid2DeptDescription) obj, (Fid2DeptDescription) obj2);
                            }
                        });
                        contactPersonInfo3.setDescription(((Fid2DeptDescription) arrayList2.get(0)).getDeptDescription());
                    }
                }
            }
            arrayList.add(contactPersonInfo3);
            map4 = map;
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.chaoxing.study.contacts.manager.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C24190i.m98502b((ContactPersonInfo) obj, (ContactPersonInfo) obj2);
            }
        });
        return arrayList;
    }

    /* renamed from: h */
    public List<ContactPersonInfo> m98509h(List<ContactPersonInfo> listSearchContact) {
        ArrayList arrayList = new ArrayList();
        if (listSearchContact != null && !listSearchContact.isEmpty()) {
            HashMap map = new HashMap();
            for (int i11 = 0; i11 < listSearchContact.size(); i11++) {
                ContactPersonInfo contactPersonInfo = listSearchContact.get(i11);
                String uid = contactPersonInfo.getUid();
                String unitFid = contactPersonInfo.getUnitFid();
                if (!TextUtils.isEmpty(unitFid)) {
                    if (TextUtils.equals(unitFid, "-1")) {
                        contactPersonInfo.setCata(2);
                    }
                    ContactPersonInfo contactPersonInfo2 = (ContactPersonInfo) map.get(uid);
                    if (contactPersonInfo2 == null) {
                        map.put(uid, contactPersonInfo);
                        if (TextUtils.isEmpty(contactPersonInfo.getDescription())) {
                            contactPersonInfo.getDeptMap().put(unitFid, "");
                        } else {
                            contactPersonInfo.getDeptMap().put(unitFid, contactPersonInfo.getDescription());
                        }
                    } else if (contactPersonInfo.getCata() == 1) {
                        map.put(uid, contactPersonInfo);
                        if (TextUtils.isEmpty(contactPersonInfo.getDescription())) {
                            contactPersonInfo2.getDeptMap().put(unitFid, "");
                        } else {
                            contactPersonInfo2.getDeptMap().put(unitFid, contactPersonInfo.getDescription());
                        }
                        contactPersonInfo.setDeptMap(contactPersonInfo2.getDeptMap());
                    } else {
                        map.put(uid, contactPersonInfo2);
                        if (TextUtils.isEmpty(contactPersonInfo.getDescription())) {
                            contactPersonInfo2.getDeptMap().put(unitFid, "");
                        } else {
                            contactPersonInfo2.getDeptMap().put(unitFid, contactPersonInfo.getDescription());
                        }
                    }
                }
            }
            if (!map.isEmpty()) {
                String fid = AccountManager.m97946E().m97969F().getFid();
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    ContactPersonInfo contactPersonInfo3 = (ContactPersonInfo) map.get((String) it.next());
                    Map<String, String> deptMap = contactPersonInfo3.getDeptMap();
                    if (deptMap == null || deptMap.isEmpty()) {
                        contactPersonInfo3.setDescription("");
                    } else {
                        StringBuffer stringBuffer = new StringBuffer();
                        ArrayList arrayList2 = new ArrayList();
                        boolean zMo63249j = C40307a.m163710d().mo63249j();
                        HashMap map2 = new HashMap();
                        C35188b c35188b = f91048f;
                        List<MultipleUnitsInfo> listM139835j = c35188b != null ? c35188b.m139835j() : null;
                        if (listM139835j != null && !listM139835j.isEmpty()) {
                            for (MultipleUnitsInfo multipleUnitsInfo : listM139835j) {
                                String isOpenUnit = multipleUnitsInfo.getIsOpenUnit();
                                if (zMo63249j) {
                                    map2.put(multipleUnitsInfo.getFid(), "1");
                                } else if (!TextUtils.isEmpty(isOpenUnit) && TextUtils.equals(isOpenUnit, "1")) {
                                    map2.put(multipleUnitsInfo.getFid(), "1");
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (String str : deptMap.keySet()) {
                            String str2 = (String) map2.get(str);
                            if (!TextUtils.isEmpty(str2) && TextUtils.equals(str2, "1")) {
                                arrayList3.add(str);
                            }
                        }
                        for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                            String str3 = (String) arrayList3.get(i12);
                            String str4 = deptMap.get(str3);
                            if (!TextUtils.isEmpty(str4)) {
                                Fid2DeptDescription fid2DeptDescription = new Fid2DeptDescription();
                                fid2DeptDescription.setFid(str3);
                                fid2DeptDescription.setDeptDescription(str4);
                                arrayList2.add(fid2DeptDescription);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            Collections.sort(arrayList2, new b(fid, contactPersonInfo3));
                            Iterator it2 = arrayList2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Fid2DeptDescription fid2DeptDescription2 = (Fid2DeptDescription) it2.next();
                                if (!TextUtils.isEmpty(fid2DeptDescription2.getDeptDescription())) {
                                    stringBuffer.append(fid2DeptDescription2.getDeptDescription() + "；");
                                    break;
                                }
                            }
                            if (stringBuffer.substring(stringBuffer.length() - 1, stringBuffer.length()).equals("；")) {
                                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                            }
                            if (!TextUtils.isEmpty(stringBuffer.toString())) {
                                contactPersonInfo3.setDescription(stringBuffer.toString().trim());
                            }
                        } else if (!TextUtils.isEmpty(stringBuffer.toString())) {
                            contactPersonInfo3.setDescription(stringBuffer.toString().trim());
                        }
                    }
                    arrayList.add(contactPersonInfo3);
                }
            }
            Collections.sort(arrayList, new c());
        }
        return arrayList;
    }

    /* renamed from: k */
    public void m98511k(InterfaceC24187f pUnitDeptCountInterface) {
        f91049g.remove(pUnitDeptCountInterface);
    }

    /* renamed from: l */
    public List<ContactPersonInfo> m98512l(List<ContactPersonInfo> listSearchContact) {
        ArrayList arrayList = new ArrayList();
        if (listSearchContact == null || listSearchContact.isEmpty()) {
            C6335d.m22919d().m23008u().mo22911w(f91045c, "listSearchAllContact is empty,return");
            return arrayList;
        }
        boolean zM98507f = m98507f();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < listSearchContact.size(); i11++) {
            ContactPersonInfo contactPersonInfo = listSearchContact.get(i11);
            String uid = contactPersonInfo.getUid();
            String unitFid = contactPersonInfo.getUnitFid();
            if (zM98507f) {
                ContactPersonInfo contactPersonInfo2 = (ContactPersonInfo) map.get(uid);
                if (contactPersonInfo2 == null) {
                    if (!TextUtils.equals(C10882d.f36811a, unitFid)) {
                        contactPersonInfo.setDescription("");
                    }
                    map.put(uid, contactPersonInfo);
                } else if (TextUtils.isEmpty(contactPersonInfo2.getDescription()) && TextUtils.equals(C10882d.f36811a, unitFid)) {
                    map.put(uid, contactPersonInfo);
                }
            } else {
                contactPersonInfo.setDescription("");
                map.put(uid, contactPersonInfo);
            }
        }
        if (map.isEmpty()) {
            C6335d.m22919d().m23008u().mo22911w(f91045c, "listSearchAllContact is empty22222,return");
            return arrayList;
        }
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((ContactPersonInfo) map.get((String) it.next()));
        }
        return arrayList;
    }

    /* renamed from: m */
    public Map<Integer, List<ContactsDepartmentInfo>> m98513m(Map<Integer, List<ContactsDepartmentInfo>> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        TreeMap treeMap = new TreeMap(new a());
        treeMap.putAll(map);
        return treeMap;
    }

    /* renamed from: n */
    public void m98514n() {
        Set<InterfaceC24187f> set = f91049g;
        if (set == null) {
            C6335d.m22919d().m23008u().mo22911w(f91045c, "updateUnCount is empty,return");
            return;
        }
        Iterator<InterfaceC24187f> it = set.iterator();
        while (it.hasNext()) {
            it.next().mo98500A3();
        }
    }

    /* renamed from: o */
    public final int m98515o(Map<String, Integer> resultMap, String infoId, Integer userCount) {
        if (userCount == null) {
            userCount = 0;
        }
        int iIntValue = resultMap.containsKey(infoId) ? resultMap.get(infoId).intValue() + userCount.intValue() : userCount.intValue();
        resultMap.put(infoId, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    public C24190i(Context mContext, String puid) {
        super(mContext);
        this.f91050b = puid;
        f91047e = C35187a.m139803v(mContext);
        f91048f = C35188b.m139832k(mContext);
    }

    /* renamed from: a */
    public static /* synthetic */ int m98501a(Fid2DeptDescription fid2DeptDescription, Fid2DeptDescription fid2DeptDescription2) throws NumberFormatException {
        long j11 = Long.parseLong(fid2DeptDescription.getFid());
        long j12 = Long.parseLong(fid2DeptDescription2.getFid());
        if (j11 < j12) {
            return -1;
        }
        if (j11 == j12) {
            return 0;
        }
        return 1;
    }

    /* renamed from: b */
    public static /* synthetic */ int m98502b(ContactPersonInfo contactPersonInfo, ContactPersonInfo contactPersonInfo2) {
        if (contactPersonInfo.getCata() != contactPersonInfo2.getCata()) {
            if (contactPersonInfo.getCata() < contactPersonInfo2.getCata()) {
                return -1;
            }
            return 1;
        }
        if (contactPersonInfo.getFullpinyin() != null && contactPersonInfo2.getFullpinyin() != null && contactPersonInfo.getFullpinyin().compareTo(contactPersonInfo2.getFullpinyin()) != 0) {
            if (contactPersonInfo.getFullpinyin().compareTo(contactPersonInfo2.getFullpinyin()) < 0) {
                return -1;
            }
            return 1;
        }
        if (contactPersonInfo.getName() != null && contactPersonInfo2.getName() != null && contactPersonInfo.getName().compareTo(contactPersonInfo2.getName()) != 0) {
            if (contactPersonInfo.getName().compareTo(contactPersonInfo2.getName()) < 0) {
                return -1;
            }
            return 1;
        }
        return 0;
    }

    /* renamed from: i */
    public static C24190i m98503i(Context mContext) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C24190i c24190i = f91046d;
        if (c24190i == null || TextUtils.equals(c24190i.f91050b, puid)) {
            f91046d = new C24190i(mContext.getApplicationContext(), puid);
        }
        return f91046d;
    }

    /* renamed from: j */
    public final boolean m98510j(String pid) {
        List<ContactsDepartmentInfo> listM139822r;
        if (!TextUtils.isEmpty(pid)) {
            listM139822r = f91047e.m139822r(pid);
        } else {
            listM139822r = null;
        }
        if (listM139822r != null && !listM139822r.isEmpty()) {
            Iterator<ContactsDepartmentInfo> it = listM139822r.iterator();
            if (it.hasNext() && it.next().getHideUser() == 1) {
                return true;
            }
        }
        return false;
    }
}
