package com.chaoxing.mobile.study.home.search;

import androidx.lifecycle.LiveData;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.ResponseBody;
import om.InterfaceC38256a;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.search.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22652d {

    /* renamed from: a */
    public static volatile C22652d f83700a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.d$a */
    public class a extends AbstractC33340c<List<String>> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<String> mo879a(ResponseBody responseBody) throws IOException {
            return C22652d.m90710d(responseBody.string());
        }
    }

    /* renamed from: b */
    public static C22652d m90709b() {
        if (f83700a == null) {
            synchronized (C22652d.class) {
                try {
                    if (f83700a == null) {
                        f83700a = new C22652d();
                    }
                } finally {
                }
            }
        }
        return f83700a;
    }

    /* renamed from: d */
    public static List<String> m90710d(String ss2) {
        ArrayList arrayList = new ArrayList();
        try {
            if (!C26117w.m106865q(ss2)) {
                JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("values");
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i11));
                }
            }
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: c */
    public LiveData<C32518b<List<String>>> m90711c(String searchWord) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuffer stringBuffer = new StringBuffer("https://relt1.duxiu.com/swjson.jsp?");
        stringBuffer.append("sw=");
        stringBuffer.append(searchWord);
        stringBuffer.append("&t=");
        stringBuffer.append(jCurrentTimeMillis);
        stringBuffer.append("&type=1");
        return ((InterfaceC38256a) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, InterfaceC38256a.f141169b).m160426g(InterfaceC38256a.class)).m157947A(stringBuffer.toString());
    }
}
