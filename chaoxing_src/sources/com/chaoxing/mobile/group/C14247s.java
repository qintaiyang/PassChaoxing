package com.chaoxing.mobile.group;

import android.content.Context;
import bi.C2977b;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.messagecenter.C17164c;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14247s {
    /* renamed from: a */
    public static TDataList<Group> m55021a(String url, Context mContext) {
        return m55022b(url, mContext, null);
    }

    /* renamed from: b */
    public static TDataList<Group> m55022b(String url, Context mContext, List<GroupFolder> folders) {
        TDataList<Group> tDataList = new TDataList<>();
        try {
            if (C26117w.m106867s(url)) {
                tDataList.setErrorMsg("url为空");
                tDataList.setData(new TList<>());
                tDataList.getData().setList(new ArrayList());
                return tDataList;
            }
            String strM135959g = C33627c.m135959g(url);
            if (C26117w.m106867s(strM135959g)) {
                tDataList.setErrorMsg(m55023c(mContext));
                tDataList.setData(new TList<>());
                tDataList.getData().setList(new ArrayList());
                return tDataList;
            }
            JSONObject jSONObject = new JSONObject(strM135959g);
            int iOptInt = jSONObject.optInt("result");
            tDataList.setResult(iOptInt);
            if (iOptInt == 1) {
                TList<Group> tListM55025e = m55025e(folders, jSONObject.optString("data"));
                if (tListM55025e == null) {
                    tListM55025e = new TList<>();
                }
                if (tListM55025e.getList() == null) {
                    tListM55025e.setList(new ArrayList());
                }
                tDataList.setData(tListM55025e);
                return tDataList;
            }
            String strOptString = jSONObject.optString("errorMsg");
            if (C26117w.m106865q(strOptString)) {
                strOptString = mContext.getString(C25727R.string.exception_data_get_error);
            }
            tDataList.setErrorMsg(strOptString);
            tDataList.setData(new TList<>());
            tDataList.getData().setList(new ArrayList());
            return tDataList;
        } catch (Exception e11) {
            tDataList.setErrorMsg(C26119y.m106895L(mContext, e11));
            tDataList.setData(new TList<>());
            tDataList.getData().setList(new ArrayList());
            e11.printStackTrace();
            return tDataList;
        }
    }

    /* renamed from: d */
    public static Response<Group> m55024d(String jsonString) {
        Response<Group> response = new Response<>();
        if (C26117w.m106867s(jsonString)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            int iOptInt = jSONObject.optInt("result");
            response.setResult(iOptInt == 1);
            if (iOptInt != 1) {
                response.setMsg(jSONObject.optString("errorMsg"));
                return response;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            Group group = new Group();
            group.setBbsid(jSONObjectOptJSONObject.optString("bbsid"));
            group.setName(jSONObjectOptJSONObject.optString("name"));
            group.setId(jSONObjectOptJSONObject.optString("id"));
            group.setMem_count(jSONObjectOptJSONObject.optInt("allMemCount"));
            group.setLogo_img((GroupImage) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.optString(C17164c.c.f61354o), GroupImage.class));
            group.setPhotoList(C2977b.m4395b(jSONObjectOptJSONObject.optString("photoList"), String.class));
            response.setMsg(jSONObject.optString("msg"));
            response.setData(group);
            return response;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return response;
        }
    }

    /* renamed from: c */
    public static String m55023c(Context mContext) {
        if (C33960f.m137136l(mContext)) {
            return mContext.getString(C25727R.string.exception_data_get_error);
        }
        return mContext.getString(C25727R.string.message_no_network);
    }

    /* renamed from: e */
    public static TList<Group> m55025e(List<GroupFolder> folders, String jsonString) {
        TList<Group> tList;
        List listM4395b;
        TList<Group> tList2 = null;
        if (!C26117w.m106867s(jsonString)) {
            try {
                tList = new TList<>();
            } catch (JSONException e11) {
                e = e11;
            }
            try {
                JSONObject jSONObject = new JSONObject(jsonString);
                tList.setAllCount(jSONObject.optInt("allCount"));
                tList.setPage(jSONObject.optInt("page"));
                tList.setPageCount(jSONObject.optInt("pageCount"));
                tList.setPageSize(jSONObject.optInt("pageSize"));
                List<Group> listM4395b2 = C2977b.m4395b(jSONObject.optString("list"), Group.class);
                if (folders != null && (listM4395b = C2977b.m4395b(jSONObject.optString("folder_list"), GroupFolder.class)) != null) {
                    folders.addAll(listM4395b);
                }
                if (listM4395b2 == null) {
                    listM4395b2 = new ArrayList<>();
                }
                tList.setList(listM4395b2);
                return tList;
            } catch (JSONException e12) {
                e = e12;
                tList2 = tList;
                e.printStackTrace();
                return tList2;
            }
        }
        return tList2;
    }
}
