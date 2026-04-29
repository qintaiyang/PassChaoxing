package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.alipay.sdk.widget.C4504d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.ContactsFragment;
import com.chaoxing.study.contacts.p267ui.PersonGroupFragment;
import com.chaoxing.study.contacts.p267ui.SystemContactsActivity;
import com.fanzhou.p295ui.WebClient;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CONTACTS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23236p extends AbstractC22898a {

    /* renamed from: k */
    public final int f85707k;

    /* renamed from: G */
    private void m93126G(String value) {
        int iOptInt;
        boolean zOptBoolean = false;
        try {
            JSONObject jSONObject = new JSONObject(value);
            iOptInt = jSONObject.optInt("showType", 0);
            try {
                zOptBoolean = jSONObject.optBoolean(C4504d.f9769w);
            } catch (JSONException e11) {
                e = e11;
                e.printStackTrace();
                if (iOptInt != 1) {
                }
                Intent intent = new Intent(this.f84530a, (Class<?>) ContactsFragment.class);
                intent.putExtra(C10883e.f36843a, C10883e.f36883u);
                intent.putExtra(C4504d.f9769w, zOptBoolean);
                m91905E(intent);
                return;
            }
        } catch (JSONException e12) {
            e = e12;
            iOptInt = 0;
        }
        if (iOptInt != 1 || iOptInt == 2) {
            Intent intent2 = new Intent(this.f84530a, (Class<?>) ContactsFragment.class);
            intent2.putExtra(C10883e.f36843a, C10883e.f36883u);
            intent2.putExtra(C4504d.f9769w, zOptBoolean);
            m91905E(intent2);
            return;
        }
        if (iOptInt != 3) {
            m91910k().startActivityForResult(new Intent(m91909j(), (Class<?>) SystemContactsActivity.class), this.f85707k);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        Intent intent3 = new Intent(this.f84530a, (Class<?>) PersonGroupFragment.class);
        intent3.putExtras(bundle);
        m91905E(intent3);
    }

    /* renamed from: H */
    public final void m93127H(ArrayList<ContactPersonInfo> selectedContacts) {
        if (selectedContacts == null || selectedContacts.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<ContactPersonInfo> it = selectedContacts.iterator();
            while (it.hasNext()) {
                ContactPersonInfo next = it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", next.getName());
                jSONObject2.put("phone", next.getPhone());
                jSONObject2.put("email", next.getEmail());
                jSONObject2.put("photo", next.getPic());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("contacts", jSONArray);
            m91916q(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23236p(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85707k = m91908i(SystemContactsActivity.class.getName());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == this.f85707k && resultCode == -1 && data != null) {
            m93127H(data.getParcelableArrayListExtra("selectedItems"));
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93126G(value);
    }
}
