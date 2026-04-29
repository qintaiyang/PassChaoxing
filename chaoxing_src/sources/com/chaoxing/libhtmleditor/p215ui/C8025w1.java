package com.chaoxing.libhtmleditor.p215ui;

import ae.C0133a;
import android.app.Activity;
import android.webkit.JavascriptInterface;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.bean.OpenImage;
import com.chaoxing.libhtmleditor.bean.PastedImage;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.note.NoteImage;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import ne.C37914j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p951t.C40111a;
import tg.C40302u;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.ui.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8025w1 extends C8000o0 {

    /* renamed from: b */
    public Activity f26091b;

    /* renamed from: c */
    public C8019u1 f26092c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.w1$a */
    public class a extends C2815a<LinkedHashMap<String, String>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.w1$b */
    public class b extends C2815a<ArrayList<PastedImage>> {
        public b() {
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.C8000o0
    /* renamed from: b */
    public void mo30389b() {
        this.f26092c = null;
    }

    @JavascriptInterface
    public String commonMessage(String str, String[] strArr) {
        String str2;
        OpenImage openImage;
        C8019u1 c8019u1;
        Attachment attachmentM156009a;
        C8019u1 c8019u12;
        C6335d.m22919d().mo22909i("console", "----commonMessage----name----" + str);
        if (C26117w.m106852d(str, "addNoteHeji")) {
            C8019u1 c8019u13 = this.f26092c;
            if (c8019u13 != null) {
                c8019u13.m30506S();
            }
        } else {
            if (C26117w.m106852d(str, "dealPasteTitle")) {
                if (strArr != null && strArr.length > 0 && (c8019u12 = this.f26092c) != null) {
                    c8019u12.m30610s0(strArr[0]);
                }
            } else if (C26117w.m106852d(str, "showacopyPrompt")) {
                if (strArr != null && strArr.length > 0) {
                    String str3 = strArr[0];
                    int iM106649t = strArr.length > 1 ? C26103i.m106649t(strArr[1]) : 0;
                    iM106649t = strArr.length > 2 ? C26103i.m106649t(strArr[2]) : 0;
                    C8019u1 c8019u14 = this.f26092c;
                    if (c8019u14 != null) {
                        c8019u14.m30633x3(str3, iM106649t, iM106649t);
                    }
                }
            } else if (C26117w.m106852d(str, "showimageForward")) {
                if (strArr != null && strArr.length > 0) {
                    String str4 = strArr[0];
                    if (!C26117w.m106867s(str4)) {
                        try {
                            JSONObject jSONObject = new JSONObject(str4);
                            String strOptString = jSONObject.optString("html");
                            int iOptInt = jSONObject.optInt("y");
                            String strOptString2 = jSONObject.optString("addr");
                            int iOptInt2 = jSONObject.optInt("position");
                            String string = jSONObject.getString("id");
                            if (C26117w.m106867s(string)) {
                                C8019u1 c8019u15 = this.f26092c;
                                if (c8019u15 != null) {
                                    c8019u15.m30641z3(strOptString, iOptInt, strOptString2, iOptInt2);
                                }
                            } else {
                                C8019u1 c8019u16 = this.f26092c;
                                if (c8019u16 != null) {
                                    c8019u16.m30436A3(strOptString, iOptInt, strOptString2, iOptInt2, string);
                                }
                            }
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            } else if (C26117w.m106852d(str, "onClickFullscreen")) {
                if (strArr != null && strArr.length > 0) {
                    String str5 = strArr[0];
                    if (this.f26092c != null && !C26117w.m106867s(str5)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(str5);
                            String strOptString3 = jSONObject2.optString("url");
                            long j11 = jSONObject2.getLong("playtime");
                            String string2 = jSONObject2.getString("attachment");
                            if (!C26117w.m106867s(string2) && (attachmentM156009a = C37914j.m156009a(string2)) != null && attachmentM156009a.getAtt_video() != null) {
                                attachmentM156009a.getAtt_video().setUrl(strOptString3);
                                this.f26092c.m30498Q1(attachmentM156009a, j11 * 1000);
                            }
                        } catch (JSONException e12) {
                            e12.printStackTrace();
                        }
                    }
                }
            } else if (C26117w.m106852d(str, "sendClassStatus")) {
                if (strArr != null && strArr.length > 0) {
                    String str6 = strArr[0];
                    C8019u1 c8019u17 = this.f26092c;
                    if (c8019u17 != null) {
                        c8019u17.m30509S2(str6);
                    }
                }
            } else if (C26117w.m106852d(str, "onEditingItemStatusChanged")) {
                if (strArr != null && strArr.length > 0) {
                    String str7 = strArr[0];
                    C8019u1 c8019u18 = this.f26092c;
                    if (c8019u18 != null) {
                        c8019u18.m30512T1(str7);
                    }
                }
            } else if (C26117w.m106852d(str, "isExistContent")) {
                if (strArr != null && strArr.length > 0) {
                    String str8 = strArr[0];
                    C8019u1 c8019u19 = this.f26092c;
                    if (c8019u19 != null) {
                        c8019u19.m30450E1(C26117w.m106852d(str8, C40111a.f146200j));
                    }
                }
            } else if (!C26117w.m106852d(str, "isFocusTitle")) {
                str2 = "";
                if (C26117w.m106852d(str, "onClickBtn")) {
                    String str9 = strArr[0];
                    if (strArr.length > 0 && strArr.length > 1) {
                        str2 = strArr[1];
                    }
                    C8019u1 c8019u110 = this.f26092c;
                    if (c8019u110 != null) {
                        c8019u110.m30494P1(str9, str2);
                    }
                } else if (C26117w.m106852d(str, "onClickVideoAttachment")) {
                    if (strArr != null && strArr.length > 0) {
                        String str10 = strArr[0];
                        C8019u1 c8019u111 = this.f26092c;
                        if (c8019u111 != null) {
                            c8019u111.m30508S1(str10);
                        }
                    }
                } else if (C26117w.m106852d(str, "refreshContent")) {
                    C8019u1 c8019u112 = this.f26092c;
                    if (c8019u112 != null) {
                        c8019u112.m30632x2();
                    }
                } else if (C26117w.m106852d(str, "onClickAttachment")) {
                    if (strArr != null && strArr.length > 0) {
                        String str11 = strArr[0];
                        C8019u1 c8019u113 = this.f26092c;
                        if (c8019u113 != null) {
                            c8019u113.m30490O1(this.f26091b, str11);
                        }
                    }
                } else if (C26117w.m106852d(str, "openLabelPage")) {
                    if (strArr != null && strArr.length > 0) {
                        String str12 = strArr[0];
                        C8019u1 c8019u114 = this.f26092c;
                        if (c8019u114 != null) {
                            c8019u114.m30576j2(str12);
                        }
                    }
                } else if (C26117w.m106852d(str, "reuploadFile")) {
                    if (strArr != null && strArr.length > 0) {
                        String str13 = strArr[0];
                        C8019u1 c8019u115 = this.f26092c;
                        if (c8019u115 != null) {
                            c8019u115.m30471J2(str13);
                        }
                    }
                } else if (C26117w.m106852d(str, "showiframeForward")) {
                    if (strArr != null && strArr.length > 0) {
                        try {
                            JSONObject jSONObject3 = new JSONObject(strArr[0]);
                            String strOptString4 = jSONObject3.optString("name");
                            int iOptInt3 = jSONObject3.optInt("y");
                            String strOptString5 = jSONObject3.optString("id");
                            C8019u1 c8019u116 = this.f26092c;
                            if (c8019u116 != null) {
                                c8019u116.m30637y3(strOptString4, iOptInt3, strOptString5);
                            }
                        } catch (JSONException e13) {
                            e13.printStackTrace();
                        }
                    }
                } else if (C26117w.m106852d(str, "onImageClick")) {
                    if (strArr != null && strArr.length > 0) {
                        String str14 = strArr[0];
                        int iM106649t2 = strArr.length > 1 ? C26103i.m106649t(strArr[1]) : 0;
                        String str15 = strArr.length > 2 ? strArr[2] : "";
                        ArrayList<OpenImage> arrayList = new ArrayList<>();
                        if (!C26117w.m106867s(str14)) {
                            try {
                                JSONArray jSONArray = new JSONArray(str14);
                                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                                    String strOptString6 = jSONArray.optString(i11);
                                    OpenImage openImage2 = new OpenImage();
                                    if (C26117w.m106867s(strOptString6)) {
                                        openImage2.setUrl("");
                                    } else {
                                        openImage2.setUrl(strOptString6);
                                    }
                                    arrayList.add(openImage2);
                                }
                            } catch (JSONException e14) {
                                e14.printStackTrace();
                            }
                        }
                        if (!C26117w.m106867s(str15)) {
                            try {
                                JSONArray jSONArray2 = new JSONArray(str15);
                                while (iM106649t < jSONArray2.length()) {
                                    String strOptString7 = jSONArray2.optString(iM106649t);
                                    if (iM106649t <= arrayList.size() - 1 && (openImage = arrayList.get(iM106649t)) != null) {
                                        openImage.setId(strOptString7);
                                    }
                                    iM106649t++;
                                }
                            } catch (JSONException e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (arrayList.size() > 0 && (c8019u1 = this.f26092c) != null) {
                            c8019u1.m30516U1(arrayList, iM106649t2);
                        }
                    }
                } else if (C26117w.m106852d(str, "removeIframeEnd")) {
                    if (strArr != null && strArr.length > 0) {
                        String str16 = strArr[0];
                        C8019u1 c8019u117 = this.f26092c;
                        if (c8019u117 != null) {
                            c8019u117.m30640z2(str16);
                        }
                    }
                } else if (C26117w.m106852d(str, "allAnnexLoaded")) {
                    C8019u1 c8019u118 = this.f26092c;
                    if (c8019u118 != null) {
                        c8019u118.m30518V();
                    }
                } else if (C26117w.m106852d(str, "clickPartComment")) {
                    if (strArr != null && strArr.length > 0) {
                        String str17 = strArr[0];
                        ArrayList<String> arrayList2 = new ArrayList<>();
                        if (strArr.length > 1) {
                            String str18 = strArr[1];
                            if (!C26117w.m106867s(str18)) {
                                try {
                                    JSONArray jSONArray3 = new JSONArray(str18);
                                    while (iM106649t < jSONArray3.length()) {
                                        String strOptString8 = jSONArray3.optString(iM106649t);
                                        if (!C26117w.m106867s(strOptString8)) {
                                            arrayList2.add(strOptString8);
                                        }
                                        iM106649t++;
                                    }
                                } catch (JSONException e16) {
                                    e16.printStackTrace();
                                }
                            }
                        }
                        C8019u1 c8019u119 = this.f26092c;
                        if (c8019u119 != null) {
                            c8019u119.m30566h0(str17, arrayList2);
                        }
                    }
                } else if (C26117w.m106852d(str, "ydocFinishedRender")) {
                    C8019u1 c8019u120 = this.f26092c;
                    if (c8019u120 != null) {
                        c8019u120.m30505R3();
                    }
                } else if (C26117w.m106852d(str, "editorContentFinishedRender")) {
                    C8019u1 c8019u121 = this.f26092c;
                    if (c8019u121 != null) {
                        c8019u121.m30618u0();
                    }
                } else if (C26117w.m106852d(str, "onMarktimeClick")) {
                    if (strArr != null && strArr.length > 0) {
                        String str19 = strArr[0];
                        String str20 = strArr.length > 2 ? strArr[2] : "";
                        str2 = strArr.length > 3 ? strArr[3] : "";
                        C8019u1 c8019u122 = this.f26092c;
                        if (c8019u122 != null) {
                            c8019u122.m30524W1(C26103i.m106649t(str19), null, str20, str2);
                        }
                    }
                } else if (C26117w.m106852d(str, "revoiceTit")) {
                    if (strArr != null && strArr.length > 0) {
                        String str21 = strArr[0];
                        if (!C26117w.m106867s(str21)) {
                            try {
                                JSONObject jSONObject4 = new JSONObject(str21);
                                String strOptString9 = jSONObject4.optString("attachment");
                                if (strOptString9 != null) {
                                    String strOptString10 = jSONObject4.optString("title");
                                    C8019u1 c8019u123 = this.f26092c;
                                    if (c8019u123 != null) {
                                        c8019u123.m30479L2(strOptString9.toString(), strOptString10);
                                    }
                                }
                            } catch (JSONException e17) {
                                e17.printStackTrace();
                            }
                        }
                    }
                } else if (C26117w.m106852d(str, "changeScreenLockControl")) {
                    if (strArr != null && strArr.length > 0) {
                        if (C26117w.m106852d(strArr[0], C40111a.f146200j)) {
                            C8019u1 c8019u124 = this.f26092c;
                            if (c8019u124 != null) {
                                c8019u124.m30550d0(true);
                            }
                        } else {
                            C8019u1 c8019u125 = this.f26092c;
                            if (c8019u125 != null) {
                                c8019u125.m30550d0(false);
                            }
                        }
                    }
                } else if (C26117w.m106852d(str, "checkPastedImages")) {
                    if (strArr != null && strArr.length > 0) {
                        String str22 = strArr[0];
                        if (!C26117w.m106867s(str22)) {
                            try {
                                ArrayList<PastedImage> arrayList3 = (ArrayList) C41243d.m166798a().m107936s(str22, new b().m2969g());
                                if (this.f26092c != null && arrayList3 != null && !arrayList3.isEmpty()) {
                                    this.f26092c.m30558f0(arrayList3);
                                }
                            } catch (Exception e18) {
                                e18.printStackTrace();
                            }
                        }
                    }
                } else if (C26117w.m106852d(str, "openfocusPos")) {
                    if (strArr != null && strArr.length > 0) {
                        str2 = strArr[0];
                    }
                    C8019u1 c8019u126 = this.f26092c;
                    if (c8019u126 != null) {
                        c8019u126.m30600p2(str2);
                    }
                } else if (C26117w.m106852d(str, "focusEditor")) {
                    C8019u1 c8019u127 = this.f26092c;
                    if (c8019u127 != null) {
                        c8019u127.m30465I0();
                    }
                } else if (C26117w.m106852d(str, "beginCreateDraft")) {
                    if (strArr != null && strArr.length > 0) {
                        str2 = strArr[0];
                    }
                    C6335d.m22919d().mo22909i("console", "----beginCreateDraft----json=" + str2);
                    C8019u1 c8019u128 = this.f26092c;
                    if (c8019u128 != null) {
                        c8019u128.m30526X(str2);
                    }
                } else if (C26117w.m106852d(str, "saveDrafNoteData")) {
                    if (strArr != null && strArr.length > 0) {
                        str2 = strArr[0];
                    }
                    C6335d.m22919d().mo22909i("console", "-----saveDrafNoteData----json=" + str2);
                    C8019u1 c8019u129 = this.f26092c;
                    if (c8019u129 != null) {
                        c8019u129.m30483M2(str2);
                    }
                } else if (C26117w.m106852d(str, "reuploadImage")) {
                    if (strArr != null && strArr.length > 0) {
                        str2 = strArr[0];
                    }
                    if (!C26117w.m106867s(str2)) {
                        NoteImage noteImageM163666m = C40302u.m163653k(this.f26091b).m163666m(str2);
                        C8019u1 c8019u130 = this.f26092c;
                        if (c8019u130 != null && noteImageM163666m != null) {
                            c8019u130.m30612s2(noteImageM163666m);
                        }
                    }
                } else if (C26117w.m106852d(str, "onPasteEvent")) {
                    C8019u1 c8019u131 = this.f26092c;
                    if (c8019u131 != null) {
                        return c8019u131.m30532Y1();
                    }
                } else if (C26117w.m106852d(str, "updateUIAttachment")) {
                    if (strArr != null && strArr.length > 0) {
                        str2 = strArr[0];
                    }
                    C8019u1 c8019u132 = this.f26092c;
                    if (c8019u132 != null) {
                        c8019u132.m30488N3(str2);
                    }
                } else if (C26117w.m106852d(str, "openLink")) {
                    if (strArr != null && strArr.length > 0) {
                        str2 = strArr[0];
                    }
                    if (this.f26092c != null && !C26117w.m106867s(str2)) {
                        this.f26092c.m30580k2(str2);
                    }
                } else if (C26117w.m106852d(str, "iframeScrollx")) {
                    C8019u1 c8019u133 = this.f26092c;
                    if (c8019u133 != null) {
                        c8019u133.m30579k1();
                    }
                } else if (C26117w.m106852d(str, "iframeCanScrollx")) {
                    C8019u1 c8019u134 = this.f26092c;
                    if (c8019u134 != null) {
                        c8019u134.m30575j1();
                    }
                } else if (C26117w.m106852d(str, "readBlobImage")) {
                    String str23 = (strArr == null || strArr.length <= 0) ? "" : strArr[0];
                    if (strArr != null && strArr.length > 1) {
                        str2 = strArr[1];
                    }
                    if (this.f26092c != null && !C26117w.m106867s(str23) && !C26117w.m106867s(str2)) {
                        this.f26092c.m30616t2(str23, str2);
                    }
                } else if (C26117w.m106852d(str, "showHint")) {
                    if (strArr != null && strArr.length > 0) {
                        str2 = strArr[0];
                    }
                    if (this.f26092c != null && !C26117w.m106867s(str2)) {
                        this.f26092c.m30629w3(str2);
                    }
                }
            } else if (strArr != null && strArr.length > 0) {
                String str24 = strArr[0];
                C8019u1 c8019u135 = this.f26092c;
                if (c8019u135 != null) {
                    c8019u135.m30454F1(C26117w.m106852d(str24, C40111a.f146200j));
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public void m30645c(C8019u1 c8019u1) {
        this.f26092c = c8019u1;
    }

    @JavascriptInterface
    public void onResult(String str, String str2) {
        C8019u1 c8019u1 = this.f26092c;
        if (c8019u1 != null) {
            c8019u1.m30544b2(str, str2);
        }
    }

    public C8025w1(Activity activity, String str) {
        super(str);
        this.f26091b = activity;
    }

    @JavascriptInterface
    public void commonRequest(String str, String str2) {
        LinkedHashMap<String, String> linkedHashMap;
        C6335d.m22919d().mo22909i("console", "---commonRequest---json=" + str + "----callBack==" + str2);
        if (!C26117w.m106867s(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("method", C40592d.f148095f);
                String string = jSONObject.getString("url");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    linkedHashMap = (LinkedHashMap) C0133a.m638c(jSONObjectOptJSONObject.toString(), new a().m2969g());
                } else {
                    linkedHashMap = null;
                }
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                C8019u1 c8019u1 = this.f26092c;
                if (c8019u1 != null) {
                    c8019u1.m30590n0(strOptString, string, linkedHashMap, str2);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
