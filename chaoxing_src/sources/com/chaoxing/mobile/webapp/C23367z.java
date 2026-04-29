package com.chaoxing.mobile.webapp;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.fanya.ClazzInfo;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.fanzhou.scholarship.document.NPCatalogInfo;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import ng.C37952a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1161zl.C41948a;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23367z {
    /* renamed from: a */
    public static int m93670a(NPCatalogInfo info) {
        info.setDate("网络连接失败，请稍后重试");
        String strM106675h = C26107m.m106675h(info.getUrl());
        int iOptInt = -1;
        if (C6782k.m24737l(strM106675h)) {
            return -1;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            iOptInt = jSONObject.optInt("result", -1);
            if (iOptInt >= 1) {
                return iOptInt;
            }
            info.setDate(jSONObject.optString("errorMsg"));
            return iOptInt;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return iOptInt;
        }
    }

    /* renamed from: b */
    public static String m93671b(String jsonString) {
        try {
            return new JSONObject(jsonString).optString("backurl");
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: d */
    public static WebViewerParams m93673d(String jsonString) {
        WebViewerParams webViewerParams = new WebViewerParams();
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            webViewerParams.setTitle(jSONObject.optString("title"));
            webViewerParams.setUrl(jSONObject.optString("url"));
            return webViewerParams;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return webViewerParams;
        }
    }

    /* renamed from: e */
    public static ArrayList<ClazzInfo> m93674e(String jsonString) {
        ArrayList<ClazzInfo> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(jsonString).optJSONArray("clazzList");
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                ClazzInfo clazzInfo = new ClazzInfo();
                clazzInfo.setClazzID(jSONObjectOptJSONObject.optString("clazzID"));
                clazzInfo.setClazzBBSid(jSONObjectOptJSONObject.optString("clazzBBSid"));
                clazzInfo.setClazzName(jSONObjectOptJSONObject.optString("clazzName"));
                clazzInfo.setClazzWebUrl(jSONObjectOptJSONObject.optString("clazzWebUrl"));
                arrayList.add(clazzInfo);
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: f */
    public static void m93675f(C35200b pageInfo, JSONObject json) {
        pageInfo.m139993e(json.optInt("allCount"));
        pageInfo.m139994f(json.optInt("page"));
        pageInfo.m139995g(json.optInt("pageSize"));
        pageInfo.m139996h(json.optInt("pageCount"));
    }

    /* renamed from: g */
    public static String m93676g(JSONObject postObject) {
        if (postObject == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator itKeys = postObject.keys();
        while (itKeys.hasNext()) {
            String str = (String) itKeys.next();
            if (!C26117w.m106865q(str)) {
                Object objOpt = postObject.opt(str);
                if (objOpt == null) {
                    if (itKeys.hasNext()) {
                        sb2.append(str + "=&");
                    } else {
                        sb2.append(str + "=");
                    }
                } else if (itKeys.hasNext()) {
                    sb2.append(str + "=" + objOpt + "&");
                } else {
                    sb2.append(str + "=" + objOpt);
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: h */
    public static Book m93677h(String jsonString) throws NoSuchAlgorithmException {
        JSONObject jSONObject;
        Book book;
        Book book2 = null;
        try {
            jSONObject = new JSONObject(jsonString);
            book = new Book();
        } catch (JSONException e11) {
            e = e11;
        }
        try {
            String strOptString = jSONObject.optString("type");
            String strOptString2 = jSONObject.optString("uniqueID");
            String strOptString3 = jSONObject.optString("remoteUrl");
            String strOptString4 = jSONObject.optString("bookName");
            jSONObject.optString("message");
            String strOptString5 = jSONObject.optString(C41948a.c.f152356j);
            String strOptString6 = jSONObject.optString("referenceUrl");
            String strOptString7 = jSONObject.optString("author");
            String strOptString8 = jSONObject.optString("publisher");
            String strOptString9 = jSONObject.optString("publishdate");
            int iOptInt = jSONObject.optInt("pageNum");
            int iOptInt2 = jSONObject.optInt("specifyPage", -1);
            if (strOptString != null) {
                if (strOptString.contains("/path")) {
                    strOptString = strOptString.replace("/path", "");
                    if (C26117w.m106871w(strOptString3)) {
                        strOptString3 = strOptString3.replaceFirst("http://", "book://");
                    }
                }
                book.bookType = Book.getBookType(C3734b.f7400h + strOptString);
            }
            book.cover = strOptString5;
            book.title = strOptString4;
            book.bookProtocol = strOptString3;
            book.startPage = iOptInt2;
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = C26104j.m106658d(strOptString3);
            }
            book.ssid = strOptString2;
            book.pageUrl = strOptString6;
            book.author = strOptString7;
            book.publisher = strOptString8;
            book.publishdate = strOptString9;
            book.pageNum = iOptInt;
            book.book_source = 4;
            book.extras = jsonString;
            return book;
        } catch (JSONException e12) {
            e = e12;
            book2 = book;
            e.printStackTrace();
            return book2;
        }
    }

    /* renamed from: c */
    public static C35200b m93672c(String url, List<UploadFileInfo> upFileInfos) {
        JSONObject jSONObject;
        int iOptInt;
        C35200b c35200b;
        int i11;
        String strM106675h = C26107m.m106675h(url);
        C35200b c35200b2 = null;
        if (strM106675h == null) {
            return null;
        }
        try {
            jSONObject = new JSONObject(strM106675h);
            iOptInt = jSONObject.optInt("result");
            c35200b = new C35200b();
        } catch (JSONException e11) {
            e = e11;
        }
        try {
            if (iOptInt == 0) {
                c35200b.m139996h(0);
                return c35200b;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("results");
            for (i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                UploadFileInfo uploadFileInfo = new UploadFileInfo();
                uploadFileInfo.setTitle(jSONObject2.optString("showname"));
                uploadFileInfo.setAutor(jSONObject2.optString("author"));
                uploadFileInfo.setUploadTime(jSONObject2.optLong("inserttime"));
                upFileInfos.add(uploadFileInfo);
            }
            c35200b.m139993e(jSONObjectOptJSONObject.optInt("totalCount"));
            c35200b.m139996h(jSONObjectOptJSONObject.optInt("pageCount"));
            c35200b.m139994f(jSONObjectOptJSONObject.optInt("cpage"));
            c35200b.m139995g(jSONObjectOptJSONObject.optInt("pageSize"));
            return c35200b;
        } catch (JSONException e12) {
            e = e12;
            c35200b2 = c35200b;
            e.printStackTrace();
            return c35200b2;
        }
    }

    /* renamed from: i */
    public static WebViewerParams m93678i(String jsonString) {
        JSONObject jSONObject;
        WebViewerParams webViewerParams;
        WebViewerParams webViewerParams2 = null;
        if (TextUtils.isEmpty(jsonString)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(jsonString);
            webViewerParams = new WebViewerParams();
        } catch (Exception e11) {
            e = e11;
        }
        try {
            webViewerParams.setCheckLogin(jSONObject.optInt("checkLogin"));
            webViewerParams.setLoadType(jSONObject.optInt("loadType"));
            webViewerParams.setTitle(jSONObject.optString("title"));
            webViewerParams.setUrl(jSONObject.optString(C37952a.f140201d));
            webViewerParams.setAccountType(jSONObject.optInt("loginId"));
            webViewerParams.setNoreferrer(jSONObject.optInt("noreferrer"));
            webViewerParams.setCurriculumJSInsertFlag(jSONObject.optInt("curriculumJSInsertFlag"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("postData");
            if (jSONObjectOptJSONObject != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String str = (String) itKeys.next();
                    String strOptString = jSONObjectOptJSONObject.optString(str);
                    if (!C33960f.m137127c(str)) {
                        linkedHashMap.put(str.trim(), strOptString);
                    }
                }
                webViewerParams.setPostFields(linkedHashMap);
            }
            webViewerParams.setToolbarType(jSONObject.optInt("toolbarType", 2));
            if (webViewerParams.getToolbarType() >= 0) {
                webViewerParams.setUseClientTool(webViewerParams.getToolbarType());
            }
            webViewerParams.setIsOffline(jSONObject.optInt("isOffline", 0));
            webViewerParams.setAutoRotateFlag(jSONObject.optInt("autoRotateFlag", 0));
            webViewerParams.setReqHeader(jSONObject.optString("reqHeader"));
            webViewerParams.setRequestMethod(jSONObject.optString("requestMethod"));
            webViewerParams.setDefaultFullScreen(jSONObject.optInt("defaultFullScreen", 0));
            return webViewerParams;
        } catch (Exception e12) {
            e = e12;
            webViewerParams2 = webViewerParams;
            e.printStackTrace();
            return webViewerParams2;
        }
    }

    /* renamed from: j */
    public static WebViewerParams m93679j(String jsonString) {
        if (TextUtils.isEmpty(jsonString)) {
            return null;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            webViewerParams.setUrl(jSONObject.optString("url"));
            webViewerParams.setImgUrl(jSONObject.optString("imgUrl"));
            webViewerParams.setLoadType(jSONObject.optInt("type"));
            webViewerParams.setContent(jSONObject.optString("content"));
            webViewerParams.setTitle(jSONObject.optString("title"));
            return webViewerParams;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return webViewerParams;
        }
    }
}
