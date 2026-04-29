package com.chaoxing.fanya.aphone;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.fanzhou.util.C26117w;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p808ob.InterfaceC38124a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6928a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.a$a */
    public class a implements Observer<C32518b<Clazz>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f21814a;

        public a(final Observer val$observer) {
            this.f21814a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Clazz> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                this.f21814a.onChanged(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.a$b */
    public class b extends AbstractC33340c<Clazz> {
        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Clazz mo879a(ResponseBody responseBody) throws IOException {
            return C6928a.m25599d(responseBody.string());
        }
    }

    /* renamed from: b */
    public static Clazz m25597b(Clazz clazz1, Course course1) {
        Clazz clazz = new Clazz();
        clazz.f23564id = clazz1.f23564id;
        clazz.chatid = clazz1.chatid;
        clazz.name = clazz1.name;
        Course course = new Course();
        course.f23564id = course1.f23564id;
        course.isMirror = course1.isMirror;
        course.teacherfactor = course1.teacherfactor;
        course.name = course1.name;
        course.imageurl = course1.imageurl;
        clazz.course = course;
        return clazz;
    }

    /* renamed from: d */
    public static Clazz m25599d(String ss2) {
        Clazz clazz;
        Clazz clazz2 = null;
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            clazz = new Clazz();
        } catch (JSONException e11) {
            e = e11;
        }
        try {
            Course course = new Course();
            JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
                clazz.f23564id = jSONObject.optString("id");
                clazz.chatid = jSONObject.optString(ChatTableChatsProperty.CHAT_ID);
                clazz.bbsid = jSONObject.optString("bbsid");
                clazz.name = jSONObject.optString("name");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONObject("course").optJSONArray("data");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray2.get(0);
                    course.f23564id = jSONObject2.optString("id");
                    course.imageurl = jSONObject2.optString("imageurl");
                    course.name = jSONObject2.optString("name");
                }
                clazz.course = course;
            }
            return clazz;
        } catch (JSONException e12) {
            e = e12;
            clazz2 = clazz;
            e.printStackTrace();
            return clazz2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static void m25598c(Context context, String clazzId, Observer<Clazz> observer) {
        ((InterfaceC38124a) C32535s.m132429a().m135176k(new b()).m135168c(C40267b.f146614d).m160426g(InterfaceC38124a.class)).m156930b(clazzId, "id,bbsid,classscore,isstart,chatid,name,state,isfiled,course.fields(id,name,imageurl)", "json").observe((LifecycleOwner) context, new a(observer));
    }
}
