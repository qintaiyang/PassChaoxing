package com.unicom.online.account.shield;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.umeng.analytics.pro.C30761bd;
import com.unicom.online.account.kernel.C31523a;
import com.unicom.online.account.kernel.C31527ac;
import com.unicom.online.account.kernel.C31540b;
import com.unicom.online.account.kernel.C31547i;
import com.unicom.online.account.kernel.C31548j;
import com.unicom.online.account.kernel.C31562x;
import com.unicom.online.account.kernel.InterfaceC31546h;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UniAccountHelper {
    private static final int CU_GET_TOKEN_GM = 3;
    private static final int CU_GET_TOKEN_IT = 2;
    private static final int CU_GET_TOKEN_LOOP = 32;
    private static final int CU_GET_UAID_GM = 25;
    private static final int CU_GET_UAID_IT = 24;
    private static final int CU_GET_UAID_LOOP = 33;
    private static final int CU_MOBILE_AUTH_GM = 5;
    private static final int CU_MOBILE_AUTH_IT = 4;
    private static final int ID_0_STOP_ONCE_SUCCESS = 0;
    private static final int ID_1_STOP_ALL_SEND = 1;
    private static final int LOOP_TYPE_TOKEN = 1;
    private static final int LOOP_TYPE_UAID = 2;
    private static final int LoopMaxNum = 5;
    private static int LoopTypeFlag = 0;
    private static final int SUCCESS = 100;
    private static final boolean enableToken = true;
    private static final boolean enableUAID = false;
    private static int loopNumCommon;
    private static int loopNumToken;
    private static int loopNumUaid;
    private static volatile UniAccountHelper s_instance;
    private Context mContext = null;
    Handler mainHandler;

    private static int clrLoopTypeFlag() {
        LoopTypeFlag = 0;
        return 0;
    }

    private void cuGetTokenLoop(int i11, int i12, int i13, ResultListener resultListener) throws Throwable {
        C31523a.m127308a("cuGetTokenLoop ---> " + System.currentTimeMillis());
        if (isInUaidLoop()) {
            initFail(i12, resultListener, 410023, "取号服务中，勿重复调用", i13);
            return;
        }
        if (isInTokenLoop()) {
            initFail(i12, resultListener, 410023, "取号服务中，勿重复调用", i13);
            return;
        }
        setLoopTypeFlag(1);
        int iLoopNumAdd = loopNumToken + loopNumAdd(i11);
        loopNumToken = iLoopNumAdd;
        loopNumCommon = iLoopNumAdd;
        cuGetTokenUaidLoopCommon(0, i12, i13, resultListener);
    }

    private void cuGetUaidLoop(int i11, int i12, int i13, ResultListener resultListener) {
        initFail(i12, resultListener, 410022, "不支持该服务", i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cuResetLoopSrc() {
        loopNumCommon = 0;
        loopNumToken = 0;
        loopNumUaid = 0;
        clrLoopTypeFlag();
    }

    private void initFail(int i11, ResultListener resultListener, int i12, String str, int i13) {
        C31523a.m127310b("type:" + i11 + "\nmsg:" + str);
        try {
            String strM127450g = C31547i.m127450g();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractC30272b.JSON_ERRORCODE, i12);
            jSONObject.put("resultMsg", str);
            jSONObject.put("resultData", "");
            jSONObject.put("seq", strM127450g);
            cuResetLoopSrc();
            if (resultListener != null) {
                resultListener.onResult(jSONObject.toString());
            }
            C31547i.m127433a();
            if (C31547i.m127444c()) {
                C31547i.m127433a();
                C31547i.m127433a().m127456b(C31547i.m127435a(1, 1, strM127450g, i12, i13, i12, str));
            }
        } catch (Exception e11) {
            C31523a.m127307a(e11);
        }
    }

    private int loopNumAdd(int i11) {
        if (i11 >= 5) {
            return 5;
        }
        if (i11 <= 1) {
            return 1;
        }
        return i11;
    }

    public UniAccountHelper init(Context context, String str) {
        return init(context, str, false);
    }

    private UniAccountHelper clearCache_one(int i11) {
        if (this.mContext != null) {
            C31540b.m127420a();
            C31547i.m127433a().m127452a(this.mContext, i11);
            return s_instance;
        }
        C31523a.m127308a("clearCache sdk未初始化 ---> " + System.currentTimeMillis());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cuGetTokenUaidLoopCommon(final int i11, final int i12, final int i13, final ResultListener resultListener) throws Throwable {
        if (loopNumCommon == 0) {
            cuResetLoopSrc();
        } else if (i11 != 1) {
            cuPreGetToken(i13, i12, "cuPreGetToken", new ResultListener() { // from class: com.unicom.online.account.shield.UniAccountHelper.1
                @Override // com.unicom.online.account.shield.ResultListener
                public void onResult(String str) throws Throwable {
                    try {
                        UniAccountHelper.this.loopNumCommonMinus();
                        JSONObject jSONObject = new JSONObject(str);
                        C31540b.m127426d(jSONObject.optString("seq"));
                        int i14 = jSONObject.getInt(AbstractC30272b.JSON_ERRORCODE);
                        jSONObject.put("type", i12);
                        if (i14 == 100 || UniAccountHelper.loopNumCommon == 0) {
                            UniAccountHelper.cuResetLoopSrc();
                            resultListener.onResult(str);
                        } else if (UniAccountHelper.loopNumCommon > 0) {
                            UniAccountHelper.this.cuGetTokenUaidLoopCommon(i11, i12, i13, resultListener);
                        }
                    } catch (JSONException e11) {
                        C31523a.m127307a(e11);
                    }
                }
            });
        } else {
            cuPreGetToken(i13, i12, "cuPreGetToken", new ResultListener() { // from class: com.unicom.online.account.shield.UniAccountHelper.2
                @Override // com.unicom.online.account.shield.ResultListener
                public void onResult(String str) throws Throwable {
                    try {
                        UniAccountHelper.this.loopNumCommonMinus();
                        JSONObject jSONObject = new JSONObject(str);
                        C31540b.m127426d(jSONObject.optString("seq"));
                        jSONObject.put("type", i12);
                        resultListener.onResult(str);
                        if (UniAccountHelper.loopNumCommon == 0) {
                            UniAccountHelper.cuResetLoopSrc();
                        } else if (UniAccountHelper.loopNumCommon > 0) {
                            UniAccountHelper.this.cuGetTokenUaidLoopCommon(i11, i12, i13, resultListener);
                        }
                    } catch (JSONException e11) {
                        C31523a.m127307a(e11);
                    }
                }
            });
        }
    }

    private void cuGetUaidLoop(int i11, int i12, ResultListener resultListener) {
        initFail(0, resultListener, 410022, "不支持该服务", i12);
    }

    private void cuPreGetToken(final int i11, final int i12, final String str, final ResultListener resultListener) throws Throwable {
        String strM127458a;
        Context context = this.mContext;
        if (context == null) {
            initFail(i12, resultListener, "sdk未初始化", i11);
            return;
        }
        if (!C31547i.m127441b(context.getApplicationContext())) {
            initFail(i12, resultListener, 410004, "数据网络未开启", i11);
            return;
        }
        if (getUseCacheFlag()) {
            C31547i c31547iM127433a = C31547i.m127433a();
            Context context2 = this.mContext;
            if (str.equals(c31547iM127433a.f121078b)) {
                strM127458a = C31548j.m127458a(context2, C31547i.m127434a(i12), str + c31547iM127433a.f121079c);
            } else {
                strM127458a = "";
            }
            if (C31540b.m127427e(strM127458a).booleanValue()) {
                try {
                    JSONObject jSONObject = new JSONObject(strM127458a);
                    int i13 = jSONObject.getInt(AbstractC30272b.JSON_ERRORCODE);
                    try {
                        jSONObject.getInt("type");
                    } catch (Exception unused) {
                    }
                    if (cuIsToken(2)) {
                        long j11 = jSONObject.getJSONObject("resultData").getLong(C30761bd.f117863b);
                        if (i13 == 100 && j11 > System.currentTimeMillis()) {
                            resultListener.onResult(strM127458a);
                            return;
                        }
                    } else if (cuIsUaid(2)) {
                        long j12 = jSONObject.getLong(C30761bd.f117863b);
                        if (i13 == 100 && j12 > System.currentTimeMillis()) {
                            resultListener.onResult(strM127458a);
                            return;
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        }
        C31547i.m127433a();
        if (!C31547i.m127438a(this.mContext)) {
            initFail(i12, resultListener, 410025, "操作频繁,请稍后再试", i11);
            return;
        }
        if (!str.equals("cuPreGetToken")) {
            initFail(i12, resultListener, "sdk参数错误", i11);
            return;
        }
        if (i12 == 2 || i12 == 3 || i12 == 4 || i12 == 5) {
            C31547i c31547iM127433a2 = C31547i.m127433a();
            InterfaceC31546h interfaceC31546h = new InterfaceC31546h() { // from class: com.unicom.online.account.shield.UniAccountHelper.4
                @Override // com.unicom.online.account.kernel.InterfaceC31546h
                public void onResult(String str2) {
                    C31547i.m127433a();
                    boolean zM127444c = C31547i.m127444c();
                    try {
                        final JSONObject jSONObject2 = new JSONObject(str2);
                        String strOptString = jSONObject2.optString("seq");
                        C31540b.m127426d(strOptString);
                        int i14 = jSONObject2.getInt(AbstractC30272b.JSON_ERRORCODE);
                        String string = jSONObject2.getString("resultMsg");
                        String strM127435a = "";
                        if (i14 == 100) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("resultData");
                            C31540b.m127424b(jSONObject3.optString("fakeMobile"));
                            C31540b.m127425c(jSONObject3.optString("accessCode"));
                            C31540b.m127423b(jSONObject3.getLong(C30761bd.f117863b));
                            C31540b.m127421a(System.currentTimeMillis());
                            String strOptString2 = jSONObject2.optString("operator");
                            if (!TextUtils.isEmpty(strOptString2)) {
                                C31540b.m127422a(strOptString2);
                            }
                            int i15 = i12;
                            if (4 == i15 || 5 == i15) {
                                jSONObject3.put("fakeMobile", (Object) null);
                            }
                            if (UniAccountHelper.this.getUseCacheFlag()) {
                                C31547i.m127433a().m127452a(UniAccountHelper.this.mContext, i12);
                                C31547i.m127433a().m127453a(UniAccountHelper.this.mContext, i12, str, jSONObject2.toString());
                            }
                            if (zM127444c) {
                                C31547i.m127433a();
                                strM127435a = C31547i.m127435a(0, 0, strOptString, i14, i11, i14, string);
                            }
                        } else if (zM127444c) {
                            int i16 = i14 == 410000 ? 2 : 3;
                            C31547i.m127433a();
                            strM127435a = C31547i.m127435a(1, i16, strOptString, i14, i11, i14, string);
                        }
                        C31523a.m127310b(jSONObject2.toString());
                        Handler handler = UniAccountHelper.this.mainHandler;
                        if (handler == null || !C31527ac.f120977f) {
                            resultListener.onResult(jSONObject2.toString());
                        } else {
                            handler.post(new Runnable() { // from class: com.unicom.online.account.shield.UniAccountHelper.4.1
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                @Override // java.lang.Runnable
                                public void run() {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    resultListener.onResult(jSONObject2.toString());
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            });
                        }
                        if (zM127444c) {
                            C31547i.m127433a().m127456b(strM127435a);
                        }
                    } catch (JSONException e11) {
                        C31523a.m127307a(e11);
                    }
                }
            };
            if (c31547iM127433a2.m127455a("cuPreGetToken", i11, i12, interfaceC31546h)) {
                new C31562x().m127498a(c31547iM127433a2.f121077a, i11, i12, interfaceC31546h);
                return;
            }
            return;
        }
        if (i12 != 24 && i12 != 25) {
            initFail(i12, resultListener, "sdk type 参数错误", i11);
            return;
        }
        C31547i c31547iM127433a3 = C31547i.m127433a();
        InterfaceC31546h interfaceC31546h2 = new InterfaceC31546h() { // from class: com.unicom.online.account.shield.UniAccountHelper.3
            @Override // com.unicom.online.account.kernel.InterfaceC31546h
            public void onResult(String str2) {
                try {
                    final JSONObject jSONObject2 = new JSONObject(str2);
                    C31540b.m127426d(jSONObject2.optString("seq"));
                    if (jSONObject2.getInt(AbstractC30272b.JSON_ERRORCODE) == 100 && UniAccountHelper.this.getUseCacheFlag()) {
                        C31547i.m127433a().m127452a(UniAccountHelper.this.mContext, i12);
                        C31547i.m127433a().m127453a(UniAccountHelper.this.mContext, i12, str, jSONObject2.toString());
                    }
                    C31523a.m127310b(jSONObject2.toString());
                    Handler handler = UniAccountHelper.this.mainHandler;
                    if (handler == null || !C31527ac.f120977f) {
                        resultListener.onResult(jSONObject2.toString());
                    } else {
                        handler.post(new Runnable() { // from class: com.unicom.online.account.shield.UniAccountHelper.3.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                resultListener.onResult(jSONObject2.toString());
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    }
                } catch (JSONException e11) {
                    C31523a.m127307a(e11);
                }
            }
        };
        if (c31547iM127433a3.m127455a("cuPreGetUAID", i11, i12, interfaceC31546h2)) {
            new C31562x().m127498a(c31547iM127433a3.f121077a, i11, i12, interfaceC31546h2);
        }
    }

    public static String getCertFingerType() {
        return C31527ac.f120976e;
    }

    public static UniAccountHelper getInstance() {
        if (s_instance == null) {
            synchronized (UniAccountHelper.class) {
                try {
                    if (s_instance == null) {
                        s_instance = new UniAccountHelper();
                    }
                } finally {
                }
            }
        }
        return s_instance;
    }

    private static int getLoopTypeFlag() {
        return LoopTypeFlag;
    }

    private void initFail(int i11, ResultListener resultListener, String str, int i12) {
        initFail(i11, resultListener, 410021, str, i12);
    }

    private static boolean isInTokenLoop() {
        return (LoopTypeFlag & 1) != 0;
    }

    private static boolean isInUaidLoop() {
        return (LoopTypeFlag & 2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loopNumCommonMinus() {
        int i11 = loopNumCommon;
        loopNumCommon = i11 > 5 ? 4 : i11 > 0 ? i11 - 1 : 0;
    }

    private static int setLoopTypeFlag(int i11) {
        int i12 = i11 | LoopTypeFlag;
        LoopTypeFlag = i12;
        return i12;
    }

    public UniAccountHelper clearCache() {
        if (this.mContext == null) {
            C31523a.m127308a("clearCache sdk未初始化 ---> " + System.currentTimeMillis());
            return null;
        }
        C31540b.m127420a();
        C31547i.m127433a();
        C31547i.m127443c(this.mContext);
        return s_instance;
    }

    public String cuDebugInfo(String str) {
        return this.mContext == null ? "sdk 未初始化, context 为空" : C31547i.m127433a().m127451a(str);
    }

    public void cuGetToken(int i11, ResultListener resultListener) throws Throwable {
        cuPreGetToken(i11, C31527ac.f120972a ? 3 : 2, "cuPreGetToken", resultListener);
    }

    public void cuGetTokenLoop(int i11, int i12, ResultListener resultListener) throws Throwable {
        cuGetTokenLoop(i11, C31527ac.f120972a ? 3 : 2, i12, resultListener);
    }

    public void cuMobileAuth(int i11, ResultListener resultListener) throws Throwable {
        cuPreGetToken(i11, C31527ac.f120972a ? 5 : 4, "cuPreGetToken", resultListener);
    }

    public boolean getUseCacheFlag() {
        return C31527ac.f120975d;
    }

    public UniAccountHelper init(Context context, String str, boolean z11) {
        String str2;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str)) {
            str2 = "初始化参数不能为空";
        } else if (this.mContext != null) {
            str2 = "重复初始化";
        } else {
            this.mContext = context.getApplicationContext();
            if (C31547i.m127433a().m127454a(context, str, str, z11)) {
                C31540b.f121043a = str;
                this.mainHandler = new Handler(Looper.getMainLooper());
                return s_instance;
            }
            str2 = "UniAuthHelper.getInstance().init 初始化错误";
        }
        C31523a.m127310b(str2);
        return null;
    }

    public UniAccountHelper setCBinMainThread(boolean z11) {
        C31527ac.f120977f = z11;
        return s_instance;
    }

    public UniAccountHelper setCertFingerType(String str) {
        if (!str.equalsIgnoreCase("MD5") && !str.equalsIgnoreCase("SHA1") && !str.equalsIgnoreCase("SHA256") && !str.equalsIgnoreCase("sm3")) {
            return null;
        }
        C31527ac.f120976e = str.toLowerCase();
        return s_instance;
    }

    public UniAccountHelper setCryptoGM(boolean z11) {
        C31527ac.f120972a = z11;
        return s_instance;
    }

    public UniAccountHelper setUseCacheFlag(boolean z11) {
        C31527ac.f120975d = z11;
        return s_instance;
    }

    private UniAccountHelper() {
    }

    private void cuGetUaid(int i11, ResultListener resultListener) {
        initFail(0, resultListener, 410022, "不支持该服务", i11);
    }

    private static boolean cuIsToken(int i11) {
        return C31527ac.m127320a(i11);
    }

    private static boolean cuIsUaid(int i11) {
        return C31527ac.m127323b(i11);
    }

    private String getHostName() {
        C31547i.m127433a();
        return C31547i.m127446d();
    }

    private String getSdkVersion() {
        C31547i.m127433a();
        return C31547i.m127439b();
    }

    private UniAccountHelper initCustmType(int i11) {
        C31547i.m127433a();
        C31547i.m127440b(i11);
        return s_instance;
    }

    private UniAccountHelper initHostName(String str) {
        C31547i.m127433a();
        if (!C31547i.m127445c(str)) {
            C31523a.m127310b("初始化参数错误");
            return null;
        }
        return s_instance;
    }

    public void releaseNetwork() {
        C31547i.m127433a();
        C31547i.m127449f();
    }

    public void setLogEnable(boolean z11) {
        C31523a.m127309a(z11);
        C31547i.m127433a();
        C31547i.m127437a(z11);
    }
}
