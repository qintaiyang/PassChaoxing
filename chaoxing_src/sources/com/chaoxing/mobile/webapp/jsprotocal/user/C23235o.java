package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.p267ui.ContactPersonFragment;
import com.chaoxing.study.contacts.p267ui.SystemContactsActivity;
import com.fanzhou.p295ui.WebClient;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CONTACTSDEPARTMENT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23235o extends AbstractC22898a {

    /* renamed from: k */
    public final int f85706k;

    public C23235o(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85706k = m91908i(SystemContactsActivity.class.getName());
    }

    /* renamed from: G */
    public final void m93125G(String value) {
        ContactsDepartmentInfo contactsDepartmentInfo;
        if (!TextUtils.isEmpty(value) && (contactsDepartmentInfo = (ContactsDepartmentInfo) C41243d.m166798a().m107935r(value, ContactsDepartmentInfo.class)) != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("dept", contactsDepartmentInfo);
            bundle.putInt("newTeamDept", 2);
            bundle.putInt(C10883e.f36847c, C10883e.f36889x);
            Intent intent = new Intent(this.f84530a, (Class<?>) ContactPersonFragment.class);
            intent.putExtras(bundle);
            m91905E(intent);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93125G(value);
    }
}
