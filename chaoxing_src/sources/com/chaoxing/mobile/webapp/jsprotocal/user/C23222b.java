package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.p230ui.AddLeaveGroupMemberActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.p267ui.AddGroupMemberActivity;
import com.fanzhou.p295ui.WebClient;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHOOSE_CONTACT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23222b extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85685k = 65330;

    /* renamed from: l */
    public static final int f85686l = 65331;

    /* renamed from: G */
    public final void m93104G(JSONObject jsonObject) {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this.f84530a, (Class<?>) AddGroupMemberActivity.class);
        C38006a.m156581c(new ArrayList());
        bundle.putParcelableArrayList("selectedDeptItems", new ArrayList<>());
        bundle.putInt("NEWJSP", 1);
        boolean zOptBoolean = jsonObject.optBoolean("multiple", true);
        boolean zOptBoolean2 = jsonObject.optBoolean("chooseDept", false);
        int iOptInt = jsonObject.optInt("deptType");
        bundle.putString("fid_mu", jsonObject.optString("fid", ""));
        bundle.putString("topTitle", jsonObject.optString("unitName", ""));
        if (iOptInt == 2 || iOptInt == 1) {
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        } else {
            bundle.putBoolean("onlyChoicePerson", false);
        }
        int i11 = C10883e.f36869n;
        if (!zOptBoolean) {
            i11 = C10883e.f36871o;
        } else if (zOptBoolean2) {
            i11 = C10883e.f36867m;
        }
        bundle.putInt(C10883e.f36843a, i11);
        intent.putExtras(bundle);
        m91910k().startActivityForResult(intent, 65330);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            m91913n();
            if (!value.contains("choosePerson")) {
                m93104G(jSONObject);
                return;
            }
            if (jSONObject.optBoolean("choosePerson", false)) {
                m93104G(jSONObject);
                return;
            }
            Intent intent = new Intent(this.f84530a, (Class<?>) AddLeaveGroupMemberActivity.class);
            intent.putParcelableArrayListExtra("DeptItemsData", new ArrayList<>());
            intent.putExtra("fid_mu", jSONObject.optString("fid", ""));
            m91910k().startActivityForResult(intent, 65331);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23222b(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65330 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra == null) {
                parcelableArrayListExtra = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
            try {
                JSONObject jSONObject = new JSONObject();
                Gson gsonM166798a = C41243d.m166798a();
                if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<ContactPersonInfo> it = parcelableArrayListExtra.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(new JSONObject(gsonM166798a.m107913D(it.next())));
                    }
                    jSONObject.put("personList", jSONArray);
                }
                if (parcelableArrayListExtra2 != null && !parcelableArrayListExtra2.isEmpty()) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it2 = parcelableArrayListExtra2.iterator();
                    while (it2.hasNext()) {
                        jSONArray2.put(new JSONObject(gsonM166798a.m107913D((ContactsDepartmentInfo) it2.next())));
                    }
                    jSONObject.put("deptList", jSONArray2);
                }
                if (jSONObject.length() > 0) {
                    m91917r("CLIENT_CHOOSE_CONTACT_RESULT", jSONObject.toString());
                    return;
                }
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (requestCode == 65331 && resultCode == -1 && data != null) {
            ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedDeptItems");
            try {
                JSONObject jSONObject2 = new JSONObject();
                Gson gsonM166798a2 = C41243d.m166798a();
                if (parcelableArrayListExtra3 != null && !parcelableArrayListExtra3.isEmpty()) {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it3 = parcelableArrayListExtra3.iterator();
                    while (it3.hasNext()) {
                        jSONArray3.put(new JSONObject(gsonM166798a2.m107913D((ContactsDepartmentInfo) it3.next())));
                    }
                    jSONObject2.put("deptList", jSONArray3);
                }
                if (jSONObject2.length() > 0) {
                    m91917r("CLIENT_CHOOSE_CONTACT_RESULT", jSONObject2.toString());
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }
}
