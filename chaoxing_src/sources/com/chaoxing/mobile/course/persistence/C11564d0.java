package com.chaoxing.mobile.course.persistence;

import ae.C0133a;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p684jg.InterfaceC35144c;
import p746lm.InterfaceC37476b;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11564d0 {

    /* renamed from: a */
    public Context f39588a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d0$a */
    public class a extends AbstractC33340c<Result> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            Result result = new Result();
            result.setRawData(responseBody.string());
            DataParser.parseObject(C11564d0.this.f39588a, result, ClassTask.class);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d0$b */
    public class b extends AbstractC22114a<Result<Course>> {
        public b(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result<Course> mo25639c(String json) throws IOException {
            return C11564d0.this.m44392e(json);
        }
    }

    /* renamed from: c */
    public LiveData<C32518b<Result>> m44390c(String courseId, String clazzId, String chapterData) {
        return ((InterfaceC37476b) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, "https://study-api.chaoxing.com/").m160426g(InterfaceC37476b.class)).m154034a(courseId, clazzId, chapterData);
    }

    /* renamed from: d */
    public LiveData<C32518b<Result<Course>>> m44391d(LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35144c) new C33346i().m135176k(new b(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139438y();
    }

    /* renamed from: e */
    public final Result<Course> m44392e(String json) {
        Result<Course> result = new Result<>();
        result.setRawData(json);
        try {
            JSONObject jSONObject = new JSONObject(json);
            result.setResult(jSONObject.optInt("result"));
            if (C33960f.m137129e(jSONObject.optString("msg"))) {
                result.setMessage(jSONObject.optString("errorMsg"));
            } else {
                result.setMessage(jSONObject.optString("msg"));
            }
            String strOptString = jSONObject.optString("data");
            if (!C26117w.m106867s(strOptString)) {
                Course course = (Course) C0133a.m637b(strOptString, Course.class);
                course.clazzList = new ArrayList<>();
                JSONArray jSONArrayOptJSONArray = new JSONObject(strOptString).optJSONArray("list");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
                        Clazz clazz = new Clazz();
                        clazz.f23564id = jSONObject2.optString("clazzId");
                        clazz.name = jSONObject2.optString("clazzName");
                        clazz.chatid = jSONObject2.optString(ChatTableChatsProperty.CHAT_ID);
                        clazz.studentcount = jSONObject2.optInt("clazzStudentCount");
                        course.clazzList.add(clazz);
                    }
                }
                result.setData(course);
            }
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    public C11564d0(Context context) {
        this.f39588a = context;
    }
}
