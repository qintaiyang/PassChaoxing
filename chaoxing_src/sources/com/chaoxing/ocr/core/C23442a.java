package com.chaoxing.ocr.core;

import ae.C0133a;
import android.graphics.Rect;
import ax.C2815a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.ocr.core.bean.ImageOcrData;
import com.chaoxing.ocr.core.bean.ImageOcrItem;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1119yd.C41628a;
import p554eq.InterfaceC32878a;
import p678j9.C35095f;
import p711k9.InterfaceC35290d;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.ocr.core.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23442a {

    /* renamed from: a */
    public static volatile C23442a f86718a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.core.a$a */
    public class a implements InterfaceC35290d<DataModel<List<ImageOcrData>>> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DataModel<List<ImageOcrData>> mo19124b(ResponseBody responseBody) throws IOException {
            return C23442a.this.m94079d(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.core.a$b */
    public class b extends C2815a<List<ImageOcrItem>> {
        public b() {
        }
    }

    /* renamed from: c */
    public static C23442a m94077c() {
        if (f86718a == null) {
            synchronized (C23442a.class) {
                try {
                    if (f86718a == null) {
                        f86718a = new C23442a();
                    }
                } finally {
                }
            }
        }
        return f86718a;
    }

    /* renamed from: d */
    public final DataModel<List<ImageOcrData>> m94079d(String str) {
        DataModel<List<ImageOcrData>> dataModel = new DataModel<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("code", 0);
            String strOptString = jSONObject.optString("msg");
            if (iOptInt == 200) {
                dataModel.setResult(1);
            } else {
                dataModel.setResult(0);
                dataModel.setErrorMsg("[" + iOptInt + "]" + strOptString);
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    Object obj = jSONArrayOptJSONArray.get(i11);
                    if (obj instanceof JSONArray) {
                        ImageOcrData imageOcrData = new ImageOcrData();
                        List<ImageOcrItem> list = (List) C0133a.m638c(obj.toString(), new b().m2969g());
                        if (list != null) {
                            for (ImageOcrItem imageOcrItem : list) {
                                imageOcrItem.setLocation(m94078b(imageOcrItem.getPolygon()));
                            }
                        }
                        imageOcrData.setItemList(list);
                        arrayList.add(imageOcrData);
                    }
                }
            }
            dataModel.setData(arrayList);
            return dataModel;
        } catch (Exception e11) {
            e11.printStackTrace();
            dataModel.setErrorMsg(C41628a.m168537a(e11));
            return dataModel;
        }
    }

    /* renamed from: e */
    public InterfaceC39530d<DataModel<List<ImageOcrData>>> m94080e(RequestBody requestBody, String str) {
        return ((InterfaceC32878a) C35095f.m139223e(InterfaceC32878a.f126708a).m140463p(new a()).m140462o(InterfaceC32878a.class)).m133678a(requestBody, str);
    }

    /* renamed from: b */
    public final Rect m94078b(String str) {
        Rect rect = null;
        if (C33960f.m137137m(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                Rect rect2 = new Rect();
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    try {
                        JSONArray jSONArray2 = (JSONArray) jSONArray.get(i11);
                        if (i11 == 0) {
                            rect2.left = ((Integer) jSONArray2.get(0)).intValue();
                            rect2.top = ((Integer) jSONArray2.get(1)).intValue();
                        } else if (i11 == 2) {
                            rect2.right = ((Integer) jSONArray2.get(0)).intValue();
                            rect2.bottom = ((Integer) jSONArray2.get(1)).intValue();
                        }
                    } catch (JSONException e11) {
                        e = e11;
                        rect = rect2;
                        e.printStackTrace();
                        return rect;
                    }
                }
                return rect2;
            } catch (JSONException e12) {
                e = e12;
            }
        }
        return rect;
    }
}
