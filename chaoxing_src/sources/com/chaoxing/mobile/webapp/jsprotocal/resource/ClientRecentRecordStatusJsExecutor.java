package com.chaoxing.mobile.webapp.jsprotocal.resource;

import ae.C0133a;
import android.app.Activity;
import android.os.Parcel;
import android.os.Parcelable;
import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import ml.C37771h;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_RECENT_RECORD_STATUS")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ClientRecentRecordStatusJsExecutor extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class JsResourceLog implements Parcelable {
        public static final Parcelable.Creator<JsResourceLog> CREATOR = new C23155a();
        public String cataid;
        public String key;
        public int topsign;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.ClientRecentRecordStatusJsExecutor$JsResourceLog$a */
        public class C23155a implements Parcelable.Creator<JsResourceLog> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public JsResourceLog createFromParcel(Parcel in2) {
                return new JsResourceLog(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public JsResourceLog[] newArray(int size) {
                return new JsResourceLog[size];
            }
        }

        public JsResourceLog() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public JsResourceLog(Parcel in2) {
            this.cataid = in2.readString();
            this.key = in2.readString();
            this.topsign = in2.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.cataid);
            dest.writeString(this.key);
            dest.writeInt(this.topsign);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.ClientRecentRecordStatusJsExecutor$a */
    public class C23156a implements InterfaceC40499d<String> {
        public C23156a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            if (C33960f.m137137m(s11)) {
                ClientRecentRecordStatusJsExecutor.this.m91916q(s11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable t11) {
            t11.printStackTrace();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.ClientRecentRecordStatusJsExecutor$b */
    public class C23157b extends C2815a<List<JsResourceLog>> {
        public C23157b() {
        }
    }

    /* renamed from: H */
    public final List<JsResourceLog> m92930H(String value) {
        try {
            return (List) C41243d.m166798a().m107936s(new JSONObject(value).optString("resinfos"), new C23157b().m2969g());
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    public ClientRecentRecordStatusJsExecutor(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public static /* synthetic */ String m92929G(ClientRecentRecordStatusJsExecutor clientRecentRecordStatusJsExecutor, String str, Account account) {
        int i11;
        List<JsResourceLog> listM92930H = clientRecentRecordStatusJsExecutor.m92930H(str);
        if (listM92930H != null && !listM92930H.isEmpty()) {
            List<ResourceLog> listM155394x = C37771h.m155367z(C8104e.m30969l().m30979m()).m155394x(account.getUid(), -1);
            if (listM155394x != null && !listM155394x.isEmpty()) {
                for (JsResourceLog jsResourceLog : listM92930H) {
                    Iterator<ResourceLog> it = listM155394x.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ResourceLog next = it.next();
                            if (Objects.equals(jsResourceLog.cataid, next.getCataid()) && Objects.equals(jsResourceLog.key, next.getKey())) {
                                if (next.getTopSign() > 0) {
                                    i11 = 1;
                                } else {
                                    i11 = 0;
                                }
                                jsResourceLog.topsign = i11;
                            }
                        }
                    }
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", new JSONArray(C0133a.m642g(listM92930H)));
                return jSONObject.toString();
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        final Account accountM97969F;
        if (!C33960f.m137127c(value) && (accountM97969F = AccountManager.m97946E().m97969F()) != null && !C33960f.m137127c(accountM97969F.getUid())) {
            C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.webapp.jsprotocal.resource.b
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return ClientRecentRecordStatusJsExecutor.m92929G(this.f85536a, value, accountM97969F);
                }
            }).mo31204a(m91910k(), new C23156a());
        }
    }
}
