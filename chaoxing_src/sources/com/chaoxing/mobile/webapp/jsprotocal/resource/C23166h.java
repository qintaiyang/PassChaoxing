package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.Observer;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.recent.C20742j;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.concurrent.Executor;
import ml.C37771h;
import org.json.JSONException;
import org.json.JSONObject;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p748lo.C37487b0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_DEL_RECENTLY")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23166h extends AbstractC22898a {

    /* renamed from: k */
    public static final Executor f85551k = C10881c.m41487g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.h$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f85552a;

        public a(final String val$json) {
            this.f85552a = val$json;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            try {
                JSONObject jSONObject = new JSONObject(this.f85552a);
                jSONObject.put("status", 0);
                C23166h.this.m91916q(jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.h$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f85554a;

        /* renamed from: b */
        public final /* synthetic */ String f85555b;

        /* renamed from: c */
        public final /* synthetic */ String f85556c;

        public b(final String val$json, final String val$cataId, final String val$key) {
            this.f85554a = val$json;
            this.f85555b = val$cataId;
            this.f85556c = val$key;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23166h.this.m92950M(this.f85554a, this.f85555b, this.f85556c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.h$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("clearAll", 0);
                C23166h.this.m91916q(jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.h$d */
    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23166h.this.m92949L();
        }
    }

    /* renamed from: N */
    private void m92948N() {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24858C("是否清空记录");
        customerDialog.setCancelable(false);
        customerDialog.m24869N("清空", new d()).m24862G(C8207R.string.cancel, new c());
        customerDialog.show();
    }

    /* renamed from: O */
    public final void m92951O(String json, String cataId, String key) {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24858C("确认删除？");
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C25727R.string.delete, new b(json, cataId, key)).m24862G(C8207R.string.cancel, new a(json));
        customerDialog.show();
    }

    public C23166h(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public static /* synthetic */ void m92943G(C23166h c23166h, String str, CallData callData) {
        c23166h.getClass();
        if (callData != null && callData.isSuccess()) {
            c23166h.m91916q((String) callData.getData());
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("status", 0);
            c23166h.m91916q(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H */
    public static /* synthetic */ void m92944H(C23166h c23166h, Boolean bool) {
        int i11;
        c23166h.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            if (bool == Boolean.TRUE) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            jSONObject.put("clearAll", i11);
            c23166h.m91916q(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: I */
    public static /* synthetic */ String m92945I(Context context, String str, String str2, String str3) throws JSONException, InterruptedException {
        int i11;
        int iM155382l = C37771h.m155367z(context).m155382l(AccountManager.m97946E().m97969F().getUid(), str, str2);
        C20742j.m82062g().m82063e(str, str2);
        JSONObject jSONObject = new JSONObject(str3);
        if (iM155382l > 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        jSONObject.put("status", i11);
        return jSONObject.toString();
    }

    /* renamed from: L */
    public final void m92949L() {
        C37487b0.m154230T().m154270N(m91909j().getApplicationContext()).observe(m91910k(), new Observer() { // from class: com.chaoxing.mobile.webapp.jsprotocal.resource.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C23166h.m92944H(this.f85544a, (Boolean) obj);
            }
        });
    }

    /* renamed from: M */
    public final void m92950M(final String json, final String cataid, final String key) {
        if (!C33960f.m137127c(cataid) && !C33960f.m137127c(key)) {
            final Context applicationContext = m91909j().getApplicationContext();
            C40729a.m165575a(new InterfaceC40731c() { // from class: com.chaoxing.mobile.webapp.jsprotocal.resource.f
                @Override // p1015vd.InterfaceC40731c
                public final Object doInBackground() {
                    return C23166h.m92945I(applicationContext, cataid, key, json);
                }
            }, f85551k).execute().observe(m91910k(), new Observer() { // from class: com.chaoxing.mobile.webapp.jsprotocal.resource.g
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C23166h.m92943G(this.f85549a, json, (CallData) obj);
                }
            });
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("clearAll", 0);
            String strOptString = jSONObject.optString("cataid");
            String strOptString2 = jSONObject.optString("key");
            if (iOptInt == 1) {
                m92948N();
            } else {
                m92951O(value, strOptString, strOptString2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
