package p196e6;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.guide.AiGuideResponse;
import com.chaoxing.aicore.persistent.guide.C5256e;
import com.chaoxing.aicore.platform.star.repository.C5339d;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p352t4.C7271r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e6.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5802e {

    /* renamed from: c */
    public static final C5802e f18208c = new C5802e();

    /* renamed from: a */
    public final List<AiGuideQuestion> f18209a = new ArrayList();

    /* renamed from: b */
    public boolean f18210b;

    /* renamed from: b */
    public static /* synthetic */ void m19536b(C5802e c5802e, AiCallData aiCallData) {
        c5802e.f18209a.clear();
        if (aiCallData == null || aiCallData.getData() == null) {
            return;
        }
        c5802e.f18209a.addAll((Collection) aiCallData.getData());
    }

    /* renamed from: d */
    public static C5802e m19538d() {
        return f18208c;
    }

    /* renamed from: h */
    public static List<AiGuideQuestion> m19539h(Context context) throws IOException {
        List<String> listM19540i = m19540i(context, "ai_assistant/chat/cxai_chat_question");
        ArrayList arrayList = new ArrayList();
        for (String str : listM19540i) {
            if (!TextUtils.isEmpty(str)) {
                AiGuideQuestion aiGuideQuestion = new AiGuideQuestion();
                aiGuideQuestion.setTitle(str);
                arrayList.add(aiGuideQuestion);
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public static List<String> m19540i(Context context, String name) throws IOException {
        ArrayList arrayList = new ArrayList();
        try {
            InputStream inputStreamOpen = context.getAssets().open(name);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayList.add(line);
                    } finally {
                    }
                }
                bufferedReader.close();
                if (inputStreamOpen == null) {
                    return arrayList;
                }
                inputStreamOpen.close();
                return arrayList;
            } finally {
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: e */
    public List<AiGuideQuestion> m19541e(int count) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.f18209a);
        Collections.shuffle(arrayList2);
        if (arrayList2.size() > count) {
            arrayList.addAll(arrayList2.subList(0, count));
            return arrayList;
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* renamed from: g */
    public void m19543g() {
        if (this.f18210b) {
            return;
        }
        this.f18210b = true;
        C5339d.m16387c("-1").observeForever(new Observer() { // from class: e6.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C5802e.m19537c((C7271r) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ List m19535a(Context context) {
        List<AiGuideQuestion> listM16048c = C5256e.m16048c();
        if (listM16048c != null && !listM16048c.isEmpty()) {
            return listM16048c;
        }
        return m19539h(context);
    }

    /* renamed from: c */
    public static /* synthetic */ void m19537c(C7271r c7271r) {
        AiChannelData data;
        try {
            if (c7271r.m24407e() && c7271r.m24405a() != null && (data = ((AiGuideResponse) c7271r.m24405a()).getData()) != null && data.getType() == AiChannelData.Type.guide_question) {
                C5256e.m16050e(data.getGuideQuestions());
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    public void m19542f(Context context) {
        final Context applicationContext = context.getApplicationContext();
        C6610a.m21747c(new InterfaceC6612c() { // from class: e6.b
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C5802e.m19535a(applicationContext);
            }
        }).execute().observeForever(new Observer() { // from class: e6.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C5802e.m19536b(this.f18207a, (AiCallData) obj);
            }
        });
    }
}
