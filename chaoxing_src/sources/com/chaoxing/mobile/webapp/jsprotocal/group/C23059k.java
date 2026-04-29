package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import bf.C2967t;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.group.branch.TopicUploadActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1083xe.C41381a;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_VIDEO_EDIT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23059k extends AbstractC22898a {

    /* renamed from: l */
    public static final int f85137l = 20633;

    /* renamed from: k */
    public Activity f85138k;

    /* renamed from: G */
    private void m92537G(String value) {
        String strOptString;
        String strOptString2;
        String str;
        String string;
        String str2;
        JSONArray jSONArray;
        String str3 = ";";
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
            String strOptString3 = jSONObject.optString("creatorPuid", "");
            String strOptString4 = jSONObject.optString("bbsid", "");
            String strOptString5 = jSONObject.optString(C41948a.c.f152356j, "");
            String strOptString6 = jSONObject.optString("title", "");
            String strOptString7 = jSONObject.optString("introduce", "");
            String strOptString8 = jSONObject.optString("uuid", "");
            String strOptString9 = jSONObject.optString("videoPack", "");
            if (TextUtils.isEmpty(strOptString9)) {
                strOptString = "";
                strOptString2 = strOptString;
            } else {
                JSONObject jSONObject2 = new JSONObject(strOptString9);
                strOptString = jSONObject2.optString("uuid", "");
                strOptString2 = jSONObject2.optString("title", "");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("label");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                str = strOptString7;
                string = "";
            } else {
                StringBuilder sb2 = new StringBuilder();
                int i11 = 0;
                while (true) {
                    str = strOptString7;
                    if (jSONArrayOptJSONArray.length() <= i11) {
                        break;
                    }
                    String strOptString10 = jSONArrayOptJSONArray.optString(i11);
                    if (TextUtils.isEmpty(strOptString10) || !strOptString10.contains(str3)) {
                        str2 = str3;
                        jSONArray = jSONArrayOptJSONArray;
                        sb2.append(strOptString10 + ",");
                    } else {
                        String[] strArrSplit = strOptString10.split(str3);
                        if (strArrSplit != null) {
                            str2 = str3;
                            jSONArray = jSONArrayOptJSONArray;
                            if (strArrSplit.length > 0) {
                                int i12 = 0;
                                while (i12 < strArrSplit.length) {
                                    StringBuilder sb3 = new StringBuilder();
                                    int i13 = i12;
                                    sb3.append(strArrSplit[i13]);
                                    sb3.append(",");
                                    sb2.append(sb3.toString());
                                    i12 = i13 + 1;
                                }
                            }
                        } else {
                            str2 = str3;
                            jSONArray = jSONArrayOptJSONArray;
                        }
                    }
                    i11++;
                    strOptString7 = str;
                    str3 = str2;
                    jSONArrayOptJSONArray = jSONArray;
                }
                if (!TextUtils.isEmpty(sb2.toString()) && sb2.substring(sb2.length() - 1, sb2.length()).equals(",")) {
                    sb2.deleteCharAt(sb2.length() - 1);
                }
                string = sb2.toString();
            }
            String strOptString11 = jSONObject.optString(C2967t.f3099j, "");
            String strOptString12 = jSONObject.optString("content", "");
            if (!TextUtils.isEmpty(strOptString12)) {
                JSONObject jSONObject3 = new JSONObject(strOptString12);
                jSONObject3.optString(C41381a.f150575i, "");
                cloudDiskFile1.setObjectId(jSONObject3.optString("objectId2", ""));
                cloudDiskFile1.setSize(jSONObject3.optString("fileLength", ""));
                String strOptString13 = jSONObject3.optString("type", "");
                cloudDiskFile1.setSuffix(strOptString13);
                cloudDiskFile1.setResid(jSONObject3.optString("resid", ""));
                cloudDiskFile1.setName(strOptString6 + C3734b.f7400h + strOptString13);
                cloudDiskFile1.setDuration(Long.parseLong(jSONObject3.optString("videoLength", "")));
            }
            cloudDiskFile1.setPuid(strOptString3);
            cloudDiskFile1.setIsfile(true);
            cloudDiskFile1.setThumbnail(strOptString5);
            if (!TextUtils.isEmpty(strOptString11)) {
                try {
                    if (TextUtils.equals(strOptString11, LessonOnlineManager.f37117C2)) {
                        m92539I(strOptString11, strOptString4);
                        return;
                    }
                } catch (JSONException e11) {
                    e = e11;
                    e.printStackTrace();
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(cloudDiskFile1);
            m92538H(arrayList, strOptString4, str, strOptString8, string, strOptString, strOptString2);
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: H */
    public final void m92538H(List<CloudDiskFile1> chooseCloudDiskFile1, String bbsid, String introduce, String uuid, String tagUuid, String packUid, String packTitle) {
        Intent intent = new Intent(this.f85138k, (Class<?>) TopicUploadActivity.class);
        Bundle bundle = new Bundle();
        if (chooseCloudDiskFile1 != null && !chooseCloudDiskFile1.isEmpty()) {
            bundle.putSerializable("selectCloudDiskFile1", (Serializable) chooseCloudDiskFile1);
        }
        bundle.putString("bbsid", bbsid);
        bundle.putString("introduce", introduce);
        bundle.putInt("videoEdit", 1);
        bundle.putString("uuid", uuid);
        bundle.putString("tagUuid", tagUuid);
        bundle.putString("packUid", packUid);
        bundle.putString("packTitle", packTitle);
        intent.putExtras(bundle);
        m91904D(intent, 20633);
    }

    /* renamed from: I */
    public final void m92539I(String operateType, String bbsid) {
        Intent intent = new Intent(this.f85138k, (Class<?>) TopicUploadActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("bbsid", bbsid);
        bundle.putString(C2967t.f3099j, operateType);
        intent.putExtras(bundle);
        m91904D(intent, 20633);
    }

    public C23059k(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85138k = activity;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 20633 && resultCode == -1) {
            m91916q("");
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92537G(value);
    }
}
