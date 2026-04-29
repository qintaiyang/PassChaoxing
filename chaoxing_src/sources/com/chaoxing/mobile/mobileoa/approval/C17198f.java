package com.chaoxing.mobile.mobileoa.approval;

import ae.C0133a;
import android.content.Context;
import android.os.AsyncTask;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.approval.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17198f {

    /* renamed from: a */
    public static Context f61481a;

    /* renamed from: a */
    public static String m66704a(String deptId, String aprvUserId, int aprvId) {
        return "http://support.office.chaoxing.com/api/approve/remind/status?deptId=" + deptId + "&aprvUserId=" + aprvUserId + "&aprvId=" + aprvId + "&sign=officeApp&datetime=" + C17202j.m66713a("yyyyMMddHH") + "&enc=" + C26104j.m106658d("[aprvId=" + aprvId + "][aprvUserId=" + aprvUserId + "][datetime=" + C17202j.m66713a("yyyyMMddHH") + "][deptId=" + deptId + "][sign=officeApp][Ou3xsbXu8_yir2ekEP]");
    }

    /* renamed from: b */
    public static String m66705b(String deptId, String aprvUserId) {
        String str = "http://support.office.chaoxing.com/api/approve/remind/tip?aprvUserId=" + aprvUserId + "&deptId=" + deptId + "&datetime=" + C17202j.m66713a("yyyyMMddHH") + "&enc=" + C26104j.m106658d("[aprvUserId=" + aprvUserId + "][datetime=" + C17202j.m66713a("yyyyMMddHH") + "][deptId=" + deptId + "][sign=officeApp][Ou3xsbXu8_yir2ekEP]") + "&sign=officeApp";
        C6335d.m22919d().mo22909i("aaa", str);
        return str;
    }

    /* renamed from: c */
    public static String m66706c(String deptId, String aprvUserId, int aprvTypeId, int aprvId) {
        return "http://support.office.chaoxing.com/api/approve/remind/tip/read/update?deptId=" + deptId + "&aprvUserId=" + aprvUserId + "&aprvId=" + aprvId + "&aprvTypeId=" + aprvTypeId + "&datetime=" + C17202j.m66713a("yyyyMMddHH") + "&sign=officeApp&enc=" + C26104j.m106658d("[aprvId=" + aprvId + "][aprvTypeId=" + aprvTypeId + "][aprvUserId=" + aprvUserId + "][datetime=" + C17202j.m66713a("yyyyMMddHH") + "][deptId=" + deptId + "][sign=officeApp][Ou3xsbXu8_yir2ekEP]");
    }

    /* renamed from: d */
    public static String m66707d(String deptId, String aprvUserId, int page) {
        String str = "http://support.office.chaoxing.com/api/approve/remind/list?aprvUserId=" + aprvUserId + "&cpage=" + page + "&deptId=" + deptId + "&datetime=" + C17202j.m66713a("yyyyMMddHH") + "&enc=" + C26104j.m106658d("[aprvUserId=" + aprvUserId + "][cpage=" + page + "][datetime=" + C17202j.m66713a("yyyyMMddHH") + "][deptId=" + deptId + "][pageSize=10][sign=officeApp][Ou3xsbXu8_yir2ekEP]") + "&pageSize=10&sign=officeApp";
        C6335d.m22919d().mo22909i("aaa", str);
        return str;
    }

    /* renamed from: f */
    public static C17198f m66708f(Context context) {
        C17198f c17198f = new C17198f();
        f61481a = context;
        return c17198f;
    }

    /* renamed from: g */
    public static LastedApprovalTips m66709g(String resultStr) {
        try {
            JSONObject jSONObject = new JSONObject(resultStr);
            if (jSONObject.has("success") && jSONObject.getBoolean("success")) {
                String string = jSONObject.getString("data");
                if (!C26117w.m106865q(string)) {
                    return (LastedApprovalTips) C0133a.m637b(string, LastedApprovalTips.class);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: e */
    public void m66710e(String deptId, String aprvUserId, int aprvId, final InterfaceC17194b callBack) {
        new AsyncTaskC17195c(callBack, deptId, aprvUserId, aprvId).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
    }

    /* renamed from: h */
    public void m66711h(String deptId, String aprvUserId, int aprvTypeId, int aprvId, final InterfaceC17205m callBack) {
        new AsyncTaskC17206n(callBack, deptId, aprvUserId, aprvTypeId, aprvId).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
    }
}
