package com.baidu.platform.base;

import com.baidu.mapapi.search.core.SearchResult;
import org.json.JSONException;
import org.json.JSONObject;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.base.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4612b {

    /* renamed from: a */
    protected SearchType f12854a;

    /* renamed from: a */
    public abstract SearchResult mo12737a(String str);

    /* renamed from: a */
    public abstract void mo12739a(SearchResult searchResult, Object obj);

    /* renamed from: a */
    public void m12740a(SearchType searchType) {
        this.f12854a = searchType;
    }

    /* renamed from: a */
    public SearchType m12738a() {
        return this.f12854a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0069 A[Catch: JSONException -> 0x001a, TryCatch #0 {JSONException -> 0x001a, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0012, B:32:0x0048, B:33:0x004b, B:34:0x0050, B:35:0x0055, B:36:0x005a, B:37:0x005f, B:38:0x0064, B:39:0x0069, B:12:0x001c, B:43:0x0070), top: B:47:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m12741a(String str, SearchResult searchResult, boolean z9) {
        int iOptInt;
        if (str != null) {
            try {
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    if (z9) {
                        iOptInt = jSONObject.optInt("status");
                    } else {
                        iOptInt = jSONObject.optInt("status_sp");
                    }
                    if (iOptInt == 0) {
                        return false;
                    }
                    if (iOptInt == 2) {
                        searchResult.error = SearchResult.ERRORNO.NO_ADVANCED_PERMISSION;
                    } else if (iOptInt == 200 || iOptInt == 230) {
                        searchResult.error = SearchResult.ERRORNO.KEY_ERROR;
                    } else if (iOptInt == 10 || iOptInt == 11) {
                        searchResult.error = SearchResult.ERRORNO.PARAMER_ERROR;
                    } else if (iOptInt == 40) {
                        searchResult.error = SearchResult.ERRORNO.INVALID_DISTRICT_ID;
                    } else if (iOptInt == 41 || iOptInt == 44) {
                        searchResult.error = SearchResult.ERRORNO.NO_DATA_FOR_LATLNG;
                    } else if (iOptInt != 45) {
                        switch (iOptInt) {
                            case 104:
                            case InterfaceC5687r.f17523Y /* 105 */:
                            case 106:
                            case 107:
                            case 108:
                                searchResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                                break;
                            default:
                                searchResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                                break;
                        }
                    }
                    return true;
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                searchResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return true;
            }
        }
        searchResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
        return true;
    }
}
