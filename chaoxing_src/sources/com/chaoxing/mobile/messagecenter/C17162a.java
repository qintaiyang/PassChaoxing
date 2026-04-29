package com.chaoxing.mobile.messagecenter;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.task.InterfaceC26057a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;
import p1161zl.C41948a;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.messagecenter.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17162a {

    /* renamed from: a */
    public Context f61316a;

    /* renamed from: b */
    public MessageProfile f61317b;

    /* renamed from: c */
    public String f61318c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.a$a */
    public class a implements InterfaceC40499d<MessageBody> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f61319a;

        public a(final InterfaceC26057a val$listener) {
            this.f61319a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(MessageBody messageBody) {
            InterfaceC26057a interfaceC26057a = this.f61319a;
            if (interfaceC26057a != null) {
                if (messageBody != null) {
                    interfaceC26057a.onPostExecute(messageBody);
                } else {
                    interfaceC26057a.onPostExecute(C17162a.this.f61318c);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.a$b */
    public class b implements InterfaceC40498c<MessageBody> {
        public b() {
        }

        /* renamed from: a */
        public MessageBody m66552a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MessageBody messageBodyM66545b = C17162a.this.m66545b();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return messageBodyM66545b;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ MessageBody doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MessageBody messageBodyM66552a = m66552a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return messageBodyM66552a;
        }
    }

    /* renamed from: b */
    public MessageBody m66545b() {
        try {
            String strM135959g = C33627c.m135959g(C21883s.m87321x5(this.f61317b.getId()));
            if (TextUtils.isEmpty(strM135959g)) {
                this.f61318c = m66548e(C25727R.string.loading_failed);
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM135959g);
            if (jSONObject.optInt("result", 0) != 1) {
                this.f61318c = jSONObject.optString("errorMsg", m66548e(C25727R.string.loading_failed));
                return null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
            if (jSONObjectOptJSONObject == null) {
                this.f61318c = m66548e(C8207R.string.no_data);
                return null;
            }
            String string = jSONObjectOptJSONObject.getString("body");
            if (this.f61317b.getTypeid() == 6) {
                if (TextUtils.isEmpty(string)) {
                    this.f61318c = m66548e(C8207R.string.no_data);
                    return null;
                }
                String strOptString = new JSONObject(string).optString(C41948a.c.f152355i);
                if (TextUtils.isEmpty(strOptString)) {
                    this.f61318c = m66548e(C8207R.string.no_data);
                    return null;
                }
                String strM87291v5 = C21883s.m87291v5(strOptString);
                if (TextUtils.isEmpty(strM87291v5)) {
                    this.f61318c = m66548e(C25727R.string.loading_failed);
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject(strM87291v5);
                if (jSONObject2.optInt("result") != 1) {
                    this.f61318c = jSONObject.optString("errorMsg", m66548e(C25727R.string.loading_failed));
                    return null;
                }
                string = jSONObject2.optString("msg");
            }
            if (string != null && !string.trim().equals("")) {
                MessageBody messageBody = new MessageBody();
                messageBody.setCateId(this.f61317b.getCataid());
                messageBody.setMsgId(this.f61317b.getId());
                messageBody.setTypeId(this.f61317b.getTypeid());
                messageBody.setBody(string);
                return messageBody;
            }
            this.f61318c = m66548e(C8207R.string.no_data);
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f61318c = m66548e(C25727R.string.loading_failed);
            return null;
        }
    }

    /* renamed from: c */
    public String m66546c() {
        return this.f61318c;
    }

    /* renamed from: d */
    public MessageProfile m66547d() {
        return this.f61317b;
    }

    /* renamed from: e */
    public final String m66548e(int resId) {
        return this.f61316a.getString(resId);
    }

    /* renamed from: g */
    public void m66550g(MessageProfile message) {
        this.f61317b = message;
    }

    public C17162a(Context context, MessageProfile message) {
        this.f61316a = context;
        this.f61317b = message;
    }

    /* renamed from: f */
    public void m66549f(InterfaceC26057a listener) {
        C40496a.m164887c().mo31222a(new b()).mo31205b(new a(listener));
    }
}
