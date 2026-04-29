package com.hyphenate.chat;

import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMUserInfo;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAUserInfoManager;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMUserInfoManager {
    static final String TAG = "EMUserInfoManager";
    EMAUserInfoManager emaObject;
    private ExecutorService executorService = Executors.newCachedThreadPool();

    public void fetchUserInfoByAttribute(final String[] strArr, final EMUserInfo.EMUserInfoType[] eMUserInfoTypeArr, final EMValueCallBack<Map<String, EMUserInfo>> eMValueCallBack) {
        EMLog.m113210d(TAG, "start fetchUserInfoByAttribute");
        if (strArr == null || strArr.length == 0) {
            EMLog.m113210d(TAG, "fetchUserInfoByUserId userIds is empty");
            eMValueCallBack.onError(205, "userIds is empty");
        } else if (eMUserInfoTypeArr != null && eMUserInfoTypeArr.length != 0) {
            this.executorService.execute(new Runnable() { // from class: com.hyphenate.chat.EMUserInfoManager.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMAError eMAError = new EMAError();
                    ArrayList arrayList = new ArrayList();
                    Collections.addAll(arrayList, strArr);
                    ArrayList arrayList2 = new ArrayList();
                    for (EMUserInfo.EMUserInfoType eMUserInfoType : eMUserInfoTypeArr) {
                        arrayList2.add(eMUserInfoType.getDesc());
                    }
                    EMLog.m113210d(EMUserInfoManager.TAG, "fetchUserInfoByAttribute param: " + arrayList.toString() + "  " + arrayList2.toString());
                    String strFetchUserInfoByAttribute = EMUserInfoManager.this.emaObject.fetchUserInfoByAttribute(arrayList, arrayList2, eMAError);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("fetchUserInfoByAttribute response: ");
                    sb2.append(strFetchUserInfoByAttribute);
                    EMLog.m113210d(EMUserInfoManager.TAG, sb2.toString());
                    if (eMValueCallBack == null) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (eMAError.errCode() == 0) {
                        EMLog.m113210d(EMUserInfoManager.TAG, "fetchUserInfoByAttribute success");
                        HashMap map = new HashMap();
                        if (strFetchUserInfoByAttribute != null && strFetchUserInfoByAttribute.length() > 0) {
                            try {
                                JSONObject jSONObject = new JSONObject(strFetchUserInfoByAttribute);
                                for (String str : strArr) {
                                    JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                                    if (jSONObject2 != null) {
                                        EMUserInfo eMUserInfo = new EMUserInfo();
                                        eMUserInfo.setNickName(jSONObject2.optString(EMUserInfo.EMUserInfoType.NICKNAME.getDesc()));
                                        String strOptString = jSONObject2.optString(EMUserInfo.EMUserInfoType.GENDER.getDesc());
                                        if (strOptString != null && strOptString.length() > 0) {
                                            eMUserInfo.setGender(Integer.valueOf(strOptString).intValue());
                                        }
                                        eMUserInfo.setEmail(jSONObject2.optString(EMUserInfo.EMUserInfoType.EMAIL.getDesc()));
                                        eMUserInfo.setPhoneNumber(jSONObject2.optString(EMUserInfo.EMUserInfoType.PHONE.getDesc()));
                                        eMUserInfo.setSignature(jSONObject2.optString(EMUserInfo.EMUserInfoType.SIGN.getDesc()));
                                        eMUserInfo.setAvatarUrl(jSONObject2.optString(EMUserInfo.EMUserInfoType.AVATAR_URL.getDesc()));
                                        eMUserInfo.setExt(jSONObject2.optString(EMUserInfo.EMUserInfoType.EXT.getDesc()));
                                        eMUserInfo.setBirth(jSONObject2.optString(EMUserInfo.EMUserInfoType.BIRTH.getDesc()));
                                        eMUserInfo.setUserId(str);
                                        map.put(str, eMUserInfo);
                                    }
                                }
                            } catch (JSONException unused) {
                                eMAError.errMsg();
                            }
                            eMValueCallBack.onSuccess(map);
                        } else {
                            EMLog.m113210d(EMUserInfoManager.TAG, "fetchUserInfoByAttribute response is null ");
                            eMValueCallBack.onSuccess(null);
                        }
                    } else {
                        eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                        EMLog.m113211e(EMUserInfoManager.TAG, "fetchUserInfoByAttribute failed error:" + eMAError.errCode() + "  errorMessage:" + eMAError.errMsg());
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else {
            EMLog.m113210d(TAG, "fetchUserInfoByUserId attributes is empty");
            eMValueCallBack.onError(205, "attributes is empty");
        }
    }

    public void fetchUserInfoByUserId(final String[] strArr, final EMValueCallBack<Map<String, EMUserInfo>> eMValueCallBack) {
        EMLog.m113210d(TAG, "start fetchUserInfoByUserId");
        if (strArr != null && strArr.length != 0) {
            this.executorService.execute(new Runnable() { // from class: com.hyphenate.chat.EMUserInfoManager.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMAError eMAError = new EMAError();
                    ArrayList arrayList = new ArrayList();
                    Collections.addAll(arrayList, strArr);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(EMUserInfo.EMUserInfoType.NICKNAME.getDesc());
                    arrayList2.add(EMUserInfo.EMUserInfoType.EMAIL.getDesc());
                    arrayList2.add(EMUserInfo.EMUserInfoType.PHONE.getDesc());
                    arrayList2.add(EMUserInfo.EMUserInfoType.GENDER.getDesc());
                    arrayList2.add(EMUserInfo.EMUserInfoType.AVATAR_URL.getDesc());
                    arrayList2.add(EMUserInfo.EMUserInfoType.SIGN.getDesc());
                    arrayList2.add(EMUserInfo.EMUserInfoType.BIRTH.getDesc());
                    arrayList2.add(EMUserInfo.EMUserInfoType.EXT.getDesc());
                    EMLog.m113210d(EMUserInfoManager.TAG, "fetchUserInfoByUserId param: " + arrayList.toString() + "  " + arrayList2.toString());
                    String strFetchUserInfoByAttribute = EMUserInfoManager.this.emaObject.fetchUserInfoByAttribute(arrayList, arrayList2, eMAError);
                    if (eMValueCallBack == null) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    EMLog.m113210d(EMUserInfoManager.TAG, "fetchUserInfoByUserId response: " + strFetchUserInfoByAttribute);
                    if (eMAError.errCode() == 0) {
                        EMLog.m113210d(EMUserInfoManager.TAG, "fetchUserInfoByUserId success");
                        HashMap map = new HashMap();
                        if (strFetchUserInfoByAttribute != null && strFetchUserInfoByAttribute.length() > 0) {
                            try {
                                JSONObject jSONObject = new JSONObject(strFetchUserInfoByAttribute);
                                for (String str : strArr) {
                                    JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                                    if (jSONObject2 != null) {
                                        EMUserInfo eMUserInfo = new EMUserInfo();
                                        eMUserInfo.setNickName(jSONObject2.optString(EMUserInfo.EMUserInfoType.NICKNAME.getDesc()));
                                        String strOptString = jSONObject2.optString(EMUserInfo.EMUserInfoType.GENDER.getDesc());
                                        if (strOptString != null && strOptString.length() > 0) {
                                            try {
                                                eMUserInfo.setGender(Integer.parseInt(strOptString));
                                            } catch (Exception unused) {
                                                eMUserInfo.setGender(0);
                                            }
                                        }
                                        eMUserInfo.setEmail(jSONObject2.optString(EMUserInfo.EMUserInfoType.EMAIL.getDesc()));
                                        eMUserInfo.setPhoneNumber(jSONObject2.optString(EMUserInfo.EMUserInfoType.PHONE.getDesc()));
                                        eMUserInfo.setSignature(jSONObject2.optString(EMUserInfo.EMUserInfoType.SIGN.getDesc()));
                                        eMUserInfo.setAvatarUrl(jSONObject2.optString(EMUserInfo.EMUserInfoType.AVATAR_URL.getDesc()));
                                        eMUserInfo.setExt(jSONObject2.optString(EMUserInfo.EMUserInfoType.EXT.getDesc()));
                                        eMUserInfo.setBirth(jSONObject2.optString(EMUserInfo.EMUserInfoType.BIRTH.getDesc()));
                                        eMUserInfo.setUserId(str);
                                        map.put(str, eMUserInfo);
                                    }
                                }
                            } catch (JSONException unused2) {
                                eMAError.errMsg();
                            }
                            eMValueCallBack.onSuccess(map);
                        } else {
                            EMLog.m113211e(EMUserInfoManager.TAG, "fetchUserInfoByUserId response is null");
                            eMValueCallBack.onSuccess(null);
                        }
                    } else {
                        eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                        EMLog.m113211e(EMUserInfoManager.TAG, "fetchUserInfoByUserId failed error:" + eMAError.errCode() + "  errorMessage:" + eMAError.errMsg());
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else {
            EMLog.m113210d(TAG, "fetchUserInfoByUserId userIds is empty");
            eMValueCallBack.onError(205, "userIds is empty");
        }
    }

    public void updateOwnInfo(final EMUserInfo eMUserInfo, final EMValueCallBack<String> eMValueCallBack) {
        EMLog.m113210d(TAG, "start updateOwnInfo");
        if (eMUserInfo != null) {
            this.executorService.execute(new Runnable() { // from class: com.hyphenate.chat.EMUserInfoManager.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMAError eMAError = new EMAError();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (eMUserInfo != null) {
                            jSONObject.putOpt(EMUserInfo.EMUserInfoType.NICKNAME.getDesc(), eMUserInfo.getNickName());
                            jSONObject.putOpt(EMUserInfo.EMUserInfoType.AVATAR_URL.getDesc(), eMUserInfo.getAvatarUrl());
                            jSONObject.putOpt(EMUserInfo.EMUserInfoType.EMAIL.getDesc(), eMUserInfo.getEmail());
                            jSONObject.putOpt(EMUserInfo.EMUserInfoType.GENDER.getDesc(), Integer.valueOf(eMUserInfo.getGender()));
                            jSONObject.putOpt(EMUserInfo.EMUserInfoType.BIRTH.getDesc(), eMUserInfo.getBirth());
                            jSONObject.putOpt(EMUserInfo.EMUserInfoType.PHONE.getDesc(), eMUserInfo.getPhoneNumber());
                            jSONObject.putOpt(EMUserInfo.EMUserInfoType.SIGN.getDesc(), eMUserInfo.getSignature());
                            jSONObject.putOpt(EMUserInfo.EMUserInfoType.EXT.getDesc(), eMUserInfo.getExt());
                        }
                        EMLog.m113210d(EMUserInfoManager.TAG, "updateOwnInfo param: " + jSONObject.toString());
                        EMUserInfoManager.this.emaObject.updateOwnInfo(jSONObject.toString(), eMAError);
                    } catch (Exception e11) {
                        e11.getStackTrace();
                    }
                    if (eMValueCallBack == null) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (eMAError.errCode() == 0) {
                        EMLog.m113210d(EMUserInfoManager.TAG, "updateOwnInfo success");
                        eMValueCallBack.onSuccess(eMAError.toString());
                    } else {
                        EMLog.m113211e(EMUserInfoManager.TAG, "updateOwnInfo failed error:" + eMAError.errCode() + "  errorMessage:" + eMAError.errMsg());
                        eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else {
            EMLog.m113210d(TAG, "fetchUserInfoByUserId userInfo is empty");
            eMValueCallBack.onError(205, "userInfo is empty");
        }
    }

    public void updateOwnInfoByAttribute(final EMUserInfo.EMUserInfoType eMUserInfoType, final String str, final EMValueCallBack<String> eMValueCallBack) {
        EMLog.m113210d(TAG, "start updateOwnInfoByAttribute");
        if (eMUserInfoType != null) {
            this.executorService.execute(new Runnable() { // from class: com.hyphenate.chat.EMUserInfoManager.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    String strUpdateOwnInfo;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMAError eMAError = new EMAError();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt(eMUserInfoType.getDesc(), str);
                        EMLog.m113210d(EMUserInfoManager.TAG, "updateOwnInfoByAttribute param: " + jSONObject.toString());
                        strUpdateOwnInfo = EMUserInfoManager.this.emaObject.updateOwnInfo(jSONObject.toString(), eMAError);
                        EMLog.m113210d(EMUserInfoManager.TAG, "updateOwnInfoByAttribute response: " + strUpdateOwnInfo);
                    } catch (Exception e11) {
                        e11.getStackTrace();
                    }
                    if (eMValueCallBack == null) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (eMAError.errCode() == 0) {
                        EMLog.m113210d(EMUserInfoManager.TAG, "updateOwnInfoByAttribute success");
                        eMValueCallBack.onSuccess(strUpdateOwnInfo);
                    } else {
                        EMLog.m113211e(EMUserInfoManager.TAG, "updateOwnInfoByAttribute failed error:" + eMAError.errCode() + "  errorMessage:" + eMAError.errMsg());
                        eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else {
            EMLog.m113210d(TAG, "fetchUserInfoByUserId attribute is null");
            eMValueCallBack.onError(205, "attribute is null");
        }
    }

    public EMUserInfoManager(EMAUserInfoManager eMAUserInfoManager) {
        this.emaObject = eMAUserInfoManager;
    }
}
