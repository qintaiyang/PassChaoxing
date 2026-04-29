package p740le;

import android.content.Context;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import java.util.ArrayList;
import java.util.List;
import me.C37736a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1161zl.C41953f;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: le.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37440e {

    /* renamed from: a */
    public boolean f138168a = false;

    /* renamed from: h */
    public static int m153783h(String jsonString, List<AppInfo> webApps) {
        AppInfo appInfoM153781b;
        int i11 = 0;
        if (jsonString == null) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            int iOptInt = jSONObject.optInt("result");
            if (iOptInt == 1) {
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("msg");
                    if (jSONArrayOptJSONArray != null) {
                        while (i11 < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                            if (jSONObjectOptJSONObject != null && (appInfoM153781b = C37439d.m153781b(jSONObjectOptJSONObject)) != null) {
                                webApps.add(appInfoM153781b);
                            }
                            i11++;
                        }
                    }
                } catch (JSONException e11) {
                    e = e11;
                    i11 = iOptInt;
                    e.printStackTrace();
                    return i11;
                }
            }
            return iOptInt;
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: a */
    public final boolean m153784a(Context context, List<AppInfo> onlineApps, List<AppInfo> localApps, String cataId) {
        boolean z11;
        Account accountM97969F = AccountManager.m97946E().m97969F();
        Context context2 = context;
        C37736a c37736aM155211o = C37736a.m155211o(context2, cataId);
        boolean z12 = false;
        int i11 = 0;
        while (i11 < localApps.size()) {
            AppInfo appInfo = localApps.get(i11);
            int i12 = 0;
            while (true) {
                if (i12 >= onlineApps.size()) {
                    z11 = false;
                    break;
                }
                AppInfo appInfo2 = onlineApps.get(i12);
                if (appInfo.getAid().equals(appInfo2.getAid())) {
                    if (!appInfo2.equals(appInfo)) {
                        appInfo2.setOwner(accountM97969F.getUid());
                        appInfo2.setUnitId(accountM97969F.getFid());
                        appInfo2.setOrder(c37736aM155211o.m155215j(appInfo.getAid(), accountM97969F.getUid(), accountM97969F.getFid()).getOrder());
                        c37736aM155211o.m155225u(appInfo2);
                        z12 = true;
                    }
                    onlineApps.remove(i12);
                    z11 = true;
                } else {
                    i12++;
                }
            }
            if (!z11 && (!AccountManager.m97946E().m98012c0() || appInfo.getFocus() == 1)) {
                if (!m153785b(context2, appInfo.getAid(), null, accountM97969F.getUid(), 1, 0)) {
                    c37736aM155211o.m155213h(appInfo.getAid(), accountM97969F.getUid(), accountM97969F.getFid());
                }
                z12 = true;
            }
            i11++;
            context2 = context;
        }
        if (onlineApps.size() <= 0) {
            return z12;
        }
        for (AppInfo appInfo3 : onlineApps) {
            if (!m153785b(context, appInfo3.getAid(), null, accountM97969F.getUid(), 2, 0)) {
                appInfo3.setOwner(accountM97969F.getUid());
                appInfo3.setUnitId(accountM97969F.getFid());
                if (!c37736aM155211o.m155222r(appInfo3.getAid(), appInfo3.getOwner(), appInfo3.getUnitId())) {
                    c37736aM155211o.m155221q(appInfo3);
                }
            }
        }
        onlineApps.clear();
        return true;
    }

    /* renamed from: c */
    public List<AppInfo> m153786c(Context context) {
        return m153787d(context, "0");
    }

    /* renamed from: d */
    public List<AppInfo> m153787d(Context context, String cataId) {
        ArrayList arrayList = new ArrayList();
        int iM153789f = m153789f(context, arrayList, cataId);
        Account accountM97969F = AccountManager.m97946E().m97969F();
        List<AppInfo> listM153788e = m153788e(context, accountM97969F.getFid(), accountM97969F.getUid(), cataId);
        if (iM153789f == 0) {
            return listM153788e;
        }
        this.f138168a = m153784a(context, arrayList, listM153788e, cataId);
        return arrayList;
    }

    /* renamed from: g */
    public boolean m153790g() {
        return this.f138168a;
    }

    /* renamed from: b */
    public final boolean m153785b(Context context, String uuid, String dxid, String owner, int action, int actionType) {
        return C41953f.m169905g(context.getApplicationContext()).m169909d(uuid, owner, action);
    }

    /* renamed from: e */
    public List<AppInfo> m153788e(Context context, String unitId, String uId, String cataId) {
        return C37736a.m155211o(context, cataId).m155217l(uId, unitId);
    }

    /* renamed from: f */
    public int m153789f(Context context, List<AppInfo> apps, String cataId) {
        String strM135959g;
        try {
            strM135959g = C33627c.m135959g(C21883s.m87078h2(context, cataId));
        } catch (Exception e11) {
            e11.printStackTrace();
            strM135959g = null;
        }
        if (strM135959g != null) {
            return m153783h(strM135959g, apps);
        }
        return 0;
    }
}
