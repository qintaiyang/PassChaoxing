package p1125yk;

import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.main.branch.model.UserUnit;
import com.chaoxing.mobile.main.branch.model.UserUnitItem;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UnitConfigInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41644b {
    /* renamed from: a */
    public static List<UserUnitItem> m168635a(UserUnit unitPrivacyConfig) {
        ArrayList arrayList = new ArrayList();
        List<UserUnitItem> configList = unitPrivacyConfig != null ? unitPrivacyConfig.getConfigList() : null;
        if (configList != null && !configList.isEmpty()) {
            List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
            if (unitConfigInfos == null) {
                unitConfigInfos = new ArrayList<>();
            }
            for (UserUnitItem userUnitItem : configList) {
                Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (userUnitItem.getFid() == it.next().getFid()) {
                            arrayList.add(userUnitItem);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static Map<String, List<UserUnitClass>> m168636b(List<UserUnitClass> unitClazzList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (unitClazzList != null) {
            for (UserUnitClass userUnitClass : unitClazzList) {
                String schoolid = userUnitClass.getSchoolid();
                List arrayList = (List) linkedHashMap.get(schoolid);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList.add(userUnitClass);
                        break;
                    }
                    UserUnitClass userUnitClass2 = (UserUnitClass) it.next();
                    if (Objects.equals(userUnitClass2.getGroup1Name(), userUnitClass.getGroup1Name()) && Objects.equals(userUnitClass2.getGroup2Name(), userUnitClass.getGroup2Name()) && Objects.equals(userUnitClass2.getGroup3Name(), userUnitClass.getGroup3Name())) {
                        break;
                    }
                }
                if (!arrayList.isEmpty()) {
                    linkedHashMap.put(schoolid, arrayList);
                }
            }
        }
        return linkedHashMap;
    }
}
