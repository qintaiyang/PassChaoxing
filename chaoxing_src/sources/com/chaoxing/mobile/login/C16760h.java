package com.chaoxing.mobile.login;

import android.content.Context;
import android.content.SharedPreferences;
import ax.C2815a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.resource.InviteUnit;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsgNew;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import ie.C33960f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;
import p1063wv.C41243d;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.login.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16760h extends MyAsyncTask<String, Void, TMsgNew<ValidInvitationCodeResult>> {

    /* renamed from: j */
    public static final String f59648j = "h";

    /* renamed from: h */
    public Context f59649h;

    /* renamed from: i */
    public InterfaceC26057a f59650i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.h$a */
    public class a extends C2815a<ArrayList<InviteUnit>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.h$b */
    public class b implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f59652a;

        /* renamed from: b */
        public final /* synthetic */ Class f59653b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public b(final Type[] val$args, final Class val$raw) {
            this.f59652a = val$args;
            this.f59653b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f59652a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f59653b;
        }
    }

    /* renamed from: y */
    public static ParameterizedType m64959y(final Class raw, final Type... args) {
        return new b(args, raw);
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: i */
    public InterfaceC26057a mo64960i() {
        return this.f59650i;
    }

    /* renamed from: w */
    public final TMsgNew<ValidInvitationCodeResult> m64963w(String jsonStr) {
        JSONObject jSONObjectOptJSONObject;
        TMsgNew<ValidInvitationCodeResult> tMsgNew = new TMsgNew<>();
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            int iOptInt = jSONObject.optInt("result");
            tMsgNew.setResult(iOptInt);
            if (iOptInt == 1) {
                tMsgNew.setMsgOK(jSONObject.optString("msg"));
            } else if (iOptInt == 2) {
                tMsgNew.setMsgOK(jSONObject.optString("msg"));
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("homeConfig")) != null) {
                    InviteUnit inviteUnit = (InviteUnit) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), InviteUnit.class);
                    SharedPreferences sharedPreferences = this.f59649h.getSharedPreferences("inviteUnit", 0);
                    String string = jSONObjectOptJSONObject.toString();
                    tMsgNew.setInviteUnitJson(string);
                    sharedPreferences.edit().putString("json", string).commit();
                    InviteUnit inviteUnit2 = null;
                    try {
                        String string2 = sharedPreferences.getString("list", null);
                        if (!C26117w.m106865q(string2)) {
                            ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(string2, new a().m2969g());
                            Iterator it = arrayList.iterator();
                            InviteUnit inviteUnit3 = null;
                            while (it.hasNext()) {
                                InviteUnit inviteUnit4 = (InviteUnit) it.next();
                                if (inviteUnit4.getIsActive() == 1) {
                                    inviteUnit2 = inviteUnit4;
                                }
                                if (C26117w.m106852d(inviteUnit4.getDwcode(), inviteUnit.getDwcode())) {
                                    inviteUnit3 = inviteUnit4;
                                }
                                if (inviteUnit2 != null && inviteUnit3 != null) {
                                    break;
                                }
                            }
                            if (inviteUnit2 != null) {
                                inviteUnit2.setIsActive(0);
                            }
                            if (inviteUnit3 != null) {
                                inviteUnit3.setIsActive(1);
                            }
                            sharedPreferences.edit().putString("list", new Gson().m107913D(arrayList)).commit();
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            } else if (iOptInt == 3) {
                tMsgNew.setMsgOK(jSONObject.optString("msg"));
            } else if (iOptInt == 4) {
                tMsgNew.setMsg((ValidInvitationCodeResult) C41243d.m166798a().m107935r(jSONObject.optString("data"), ValidInvitationCodeResult.class));
            } else if (iOptInt == 5 || iOptInt == 6) {
                tMsgNew.setMsgOK(jSONObject.optString("msg"));
                tMsgNew.setMsg((ValidInvitationCodeResult) C41243d.m166798a().m107935r(jSONObject.optString("data"), ValidInvitationCodeResult.class));
            } else {
                tMsgNew.setErrorCode(jSONObject.optString(Constants.KEY_ERROR_CODE));
                tMsgNew.setErrorMsg(jSONObject.optString("errorMsg"));
                tMsgNew.setMsg((ValidInvitationCodeResult) C41243d.m166798a().m107935r(jSONObject.optString("msg"), ValidInvitationCodeResult.class));
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            tMsgNew.setResult(0);
            tMsgNew.setErrorMsg("解析异常");
        }
        return tMsgNew;
    }

    /* renamed from: x */
    public void m64964x(C26058b asyncTaskListenerImpl) {
        this.f59650i = asyncTaskListenerImpl;
    }

    public C16760h(Context mContext) {
        this.f59649h = mContext.getApplicationContext();
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ TMsgNew<ValidInvitationCodeResult> mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        TMsgNew<ValidInvitationCodeResult> tMsgNewM64961u = m64961u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tMsgNewM64961u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        InterfaceC26057a interfaceC26057a = this.f59650i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: u */
    public TMsgNew<ValidInvitationCodeResult> m64961u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair(C40304w.f146843w, params[0]));
        if (params.length > 1 && Integer.parseInt(params[1]) > 0) {
            arrayList.add(new BasicNameValuePair("loginId", params[1]));
        }
        if (params.length > 2 && !C26117w.m106867s(params[2])) {
            arrayList.add(new BasicNameValuePair("completeValue", params[2]));
        }
        if (params.length > 3 && !C26117w.m106867s(params[3])) {
            arrayList.add(new BasicNameValuePair("mustBindHome", params[3]));
        }
        arrayList.add(new BasicNameValuePair("version", C26108n.f100229c));
        String strM106675h = C26107m.m106675h(C21883s.m87190o9(arrayList));
        TMsgNew<ValidInvitationCodeResult> tMsgNew = new TMsgNew<>();
        if (C26115u.m106829l(strM106675h)) {
            tMsgNew.setResult(0);
            if (!C33960f.m137136l(this.f59649h)) {
                tMsgNew.setErrorMsg(this.f59649h.getString(C25727R.string.message_no_network));
            } else {
                tMsgNew.setErrorMsg("网络出错了，请稍后重试吧");
            }
        } else {
            tMsgNew = m64963w(strM106675h);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tMsgNew;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(TMsgNew<ValidInvitationCodeResult> result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f59650i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f59650i = null;
    }
}
