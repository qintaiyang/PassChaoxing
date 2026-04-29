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
/* renamed from: com.chaoxing.mobile.group.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14248t {

    /* renamed from: a */
    public static final int f49147a = 1;

    /* renamed from: b */
    public static final int f49148b = 2;

    /* renamed from: a */
    public static TDataList<Group> m55026a(String url, Context mContext) {
        return m55027b(url, mContext, null);
    }

    /* renamed from: b */
    public static TDataList<Group> m55027b(String url, Context mContext, List<GroupFolder> folders) {
        return m55028c(url, mContext, folders, 1);
    }

    /* renamed from: d */
    public static TDataList<Group> m55029d(String url, Context mContext) {
        return m55028c(url, mContext, null, 2);
    }

    /* renamed from: c */
    public static TDataList<Group> m55028c(String url, Context mContext, List<GroupFolder> folders, int groupType) {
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
                tDataList.setErrorMsg(m55030e(mContext));
                tDataList.setData(new TList<>());
                tDataList.getData().setList(new ArrayList());
                return tDataList;
            }
            JSONObject jSONObject = new JSONObject(strM135959g);
            int iOptInt = jSONObject.optInt("result");
            tDataList.setResult(iOptInt);
            if (iOptInt == 1) {
                TList<Group> tListM55033h = groupType == 2 ? m55033h(jSONObject.optString("data")) : m55032g(folders, strM135959g);
                if (tListM55033h == null) {
                    tListM55033h = new TList<>();
                }
                if (tListM55033h.getList() == null) {
                    tListM55033h.setList(new ArrayList());
                }
                tDataList.setData(tListM55033h);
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

    /* renamed from: f */
    public static Response<Group> m55031f(String jsonString) {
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

    /* renamed from: e */
    public static String m55030e(Context mContext) {
        if (C33960f.m137136l(mContext)) {
            return mContext.getString(C25727R.string.exception_data_get_error);
        }
        return mContext.getString(C25727R.string.message_no_network);
    }

    /* renamed from: g */
    public static TList<Group> m55032g(List<GroupFolder> folders, String jsonString) {
        JSONException jSONException;
        TList<Group> tList = null;
        if (!C26117w.m106867s(jsonString)) {
            try {
                TList<Group> tList2 = new TList<>();
                try {
                    JSONObject jSONObject = new JSONObject(jsonString);
                    tList2.setAllCount(jSONObject.optInt("allCount"));
                    tList2.setPage(jSONObject.optInt("page"));
                    tList2.setPageCount(jSONObject.optInt("pageCount"));
                    tList2.setPageSize(jSONObject.optInt("pageSize"));
                    List<Group> listM4395b = C2977b.m4395b(jSONObject.optString("data"), Group.class);
                    if (listM4395b == null) {
                        listM4395b = new ArrayList<>();
                    }
                    if (folders != null) {
                        ArrayList arrayList = new ArrayList();
                        int i11 = 0;
                        while (i11 < listM4395b.size()) {
                            Group group = listM4395b.get(i11);
                            if (group.getIsFolder() == 1) {
                                arrayList.add(new GroupFolder(Long.parseLong(group.getId()), group.getIsFolder(), group.getName(), group.getSort().intValue(), group.getList()));
                                listM4395b.remove(group);
                                i11--;
                            }
                            i11++;
                        }
                        folders.addAll(arrayList);
                    }
                    tList2.setList(listM4395b);
                    return tList2;
                } catch (JSONException e11) {
                    jSONException = e11;
                    tList = tList2;
                    jSONException.printStackTrace();
                    return tList;
                }
            } catch (JSONException e12) {
                jSONException = e12;
            }
        }
        return tList;
    }

    /* renamed from: h */
    public static TList<Group> m55033h(String jsonString) {
        TList<Group> tList;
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
                List<Group> listM4395b = C2977b.m4395b(jSONObject.optString("list"), Group.class);
                if (listM4395b == null) {
                    listM4395b = new ArrayList<>();
                }
                tList.setList(listM4395b);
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
