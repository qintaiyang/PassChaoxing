package p537e6;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.guide.AiGuideResponse;
import com.chaoxing.aicore.persistent.guide.C5782e;
import com.chaoxing.aicore.platform.star.repository.C5865d;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p956t4.C40175r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e6.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32733e {

    /* renamed from: c */
    public static final C32733e f126311c = new C32733e();

    /* renamed from: a */
    public final List<AiGuideQuestion> f126312a = new ArrayList();

    /* renamed from: b */
    public boolean f126313b;

    /* renamed from: b */
    public static /* synthetic */ void m133111b(C32733e c32733e, AiCallData aiCallData) {
        c32733e.f126312a.clear();
        if (aiCallData == null || aiCallData.getData() == null) {
            return;
        }
        c32733e.f126312a.addAll((Collection) aiCallData.getData());
    }

    /* renamed from: d */
    public static C32733e m133113d() {
        return f126311c;
    }

    /* renamed from: h */
    public static List<AiGuideQuestion> m133114h(Context context) throws IOException {
        List<String> listM133115i = m133115i(context, "ai_assistant/chat/cxai_chat_question");
        ArrayList arrayList = new ArrayList();
        for (String str : listM133115i) {
            if (!TextUtils.isEmpty(str)) {
                AiGuideQuestion aiGuideQuestion = new AiGuideQuestion();
                aiGuideQuestion.setTitle(str);
                arrayList.add(aiGuideQuestion);
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public static List<String> m133115i(Context context, String name) throws IOException {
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
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: e */
    public List<AiGuideQuestion> m133116e(int count) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.f126312a);
        Collections.shuffle(arrayList2);
        if (arrayList2.size() > count) {
            arrayList.addAll(arrayList2.subList(0, count));
            return arrayList;
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* renamed from: g */
    public void m133118g() {
        if (this.f126313b) {
            return;
        }
        this.f126313b = true;
        C5865d.m19647c("-1").observeForever(new Observer() { // from class: e6.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C32733e.m133112c((C40175r) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ List m133110a(Context context) {
        List<AiGuideQuestion> listM19308c = C5782e.m19308c();
        if (listM19308c != null && !listM19308c.isEmpty()) {
            return listM19308c;
        }
        return m133114h(context);
    }

    /* renamed from: c */
    public static /* synthetic */ void m133112c(C40175r c40175r) {
        AiChannelData data;
        try {
            if (c40175r.m163307e() && c40175r.m163305a() != null && (data = ((AiGuideResponse) c40175r.m163305a()).getData()) != null && data.getType() == AiChannelData.Type.guide_question) {
                C5782e.m19310e(data.getGuideQuestions());
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    public void m133117f(Context context) {
        final Context applicationContext = context.getApplicationContext();
        C38902a.m158854c(new InterfaceC38904c() { // from class: e6.b
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C32733e.m133110a(applicationContext);
            }
        }).execute().observeForever(new Observer() { // from class: e6.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C32733e.m133111b(this.f126310a, (AiCallData) obj);
            }
        });
    }
}
