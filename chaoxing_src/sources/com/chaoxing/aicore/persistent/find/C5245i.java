package com.chaoxing.aicore.persistent.find;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestion;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestionTab;
import com.chaoxing.aicore.persistent.find.bean.AiQuickCommend;
import com.chaoxing.aicore.persistent.find.bean.AiSkillStrategy;
import com.chaoxing.aicore.request.model.AiDataModel;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p323q6.C6694a;
import p412z4.C7905a;
import q50.l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.find.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5245i {

    /* renamed from: a */
    public static final String f15272a = "ai_assistant/find";

    /* renamed from: b */
    public static final String f15273b = "cxai_find_question_channel.json";

    /* renamed from: c */
    public static final String f15274c = "cxai_find_question_%s.json";

    /* renamed from: d */
    public static final String f15275d = "cxai_find_skill.json";

    /* renamed from: e */
    public static final String f15276e = "cxai_find_commend";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.find.i$a */
    public class a extends ax.a<AiDataModel<List<AiCommonQuestionTab>>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.find.i$b */
    public class b extends ax.a<AiDataModel<List<AiCommonQuestion>>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.find.i$c */
    public class c extends ax.a<AiDataModel<List<AiSkillStrategy>>> {
    }

    /* renamed from: a */
    public static /* synthetic */ AiDataModel m16007a(String str, Context context) throws IOException {
        String strM16019m = m16019m(context, "ai_assistant/find/" + String.format(f15274c, str));
        if (TextUtils.isEmpty(strM16019m)) {
            return null;
        }
        return (AiDataModel) C7905a.m26114b(strM16019m, new b().g());
    }

    /* renamed from: b */
    public static /* synthetic */ List m16008b(Context context) throws IOException {
        List<String> listM16020n = m16020n(context, "ai_assistant/find/cxai_find_commend");
        ArrayList arrayList = new ArrayList();
        for (String str : listM16020n) {
            AiQuickCommend aiQuickCommend = new AiQuickCommend();
            aiQuickCommend.setTitle(str);
            arrayList.add(aiQuickCommend);
        }
        return arrayList;
    }

    /* renamed from: g */
    public static /* synthetic */ AiDataModel m16013g(Context context) throws IOException {
        String strM16019m = m16019m(context, "ai_assistant/find/cxai_find_question_channel.json");
        if (TextUtils.isEmpty(strM16019m)) {
            return null;
        }
        return (AiDataModel) C7905a.m26114b(strM16019m, new a().g());
    }

    /* renamed from: h */
    public static /* synthetic */ AiDataModel m16014h(Context context) throws IOException {
        String strM16019m = m16019m(context, "ai_assistant/find/cxai_find_skill.json");
        if (TextUtils.isEmpty(strM16019m)) {
            return null;
        }
        return (AiDataModel) C7905a.m26114b(strM16019m, new c().g());
    }

    /* renamed from: i */
    public static LiveData<C6694a<AiDataModel<List<AiCommonQuestionTab>>>> m16015i(final Context context) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: com.chaoxing.aicore.persistent.find.a
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C5245i.m16013g(context);
            }
        }).execute(), new l() { // from class: com.chaoxing.aicore.persistent.find.b
            public final Object invoke(Object obj) {
                return C5245i.m16011e((AiCallData) obj);
            }
        });
    }

    /* renamed from: j */
    public static LiveData<C6694a<AiDataModel<List<AiCommonQuestion>>>> m16016j(final Context context, final String channel) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: com.chaoxing.aicore.persistent.find.c
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C5245i.m16007a(channel, context);
            }
        }).execute(), new l() { // from class: com.chaoxing.aicore.persistent.find.d
            public final Object invoke(Object obj) {
                return C5245i.m16010d((AiCallData) obj);
            }
        });
    }

    /* renamed from: k */
    public static LiveData<List<AiQuickCommend>> m16017k(final Context context) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: com.chaoxing.aicore.persistent.find.e
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C5245i.m16008b(context);
            }
        }).execute(), new l() { // from class: com.chaoxing.aicore.persistent.find.f
            public final Object invoke(Object obj) {
                return C5245i.m16012f((AiCallData) obj);
            }
        });
    }

    /* renamed from: l */
    public static LiveData<C6694a<AiDataModel<List<AiSkillStrategy>>>> m16018l(final Context context) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: com.chaoxing.aicore.persistent.find.g
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C5245i.m16014h(context);
            }
        }).execute(), new l() { // from class: com.chaoxing.aicore.persistent.find.h
            public final Object invoke(Object obj) {
                return C5245i.m16009c((AiCallData) obj);
            }
        });
    }

    /* renamed from: n */
    public static List<String> m16020n(Context context, String name) throws IOException {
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

    /* renamed from: c */
    public static /* synthetic */ C6694a m16009c(AiCallData aiCallData) {
        if (aiCallData.isSuccess() && aiCallData.getData() != null) {
            return C6694a.m22077k((AiDataModel) aiCallData.getData());
        }
        return C6694a.m22072b(aiCallData.getThrowable(), null);
    }

    /* renamed from: d */
    public static /* synthetic */ C6694a m16010d(AiCallData aiCallData) {
        if (aiCallData.isSuccess() && aiCallData.getData() != null) {
            return C6694a.m22077k((AiDataModel) aiCallData.getData());
        }
        return C6694a.m22072b(aiCallData.getThrowable(), null);
    }

    /* renamed from: e */
    public static /* synthetic */ C6694a m16011e(AiCallData aiCallData) {
        if (aiCallData.isSuccess() && aiCallData.getData() != null) {
            return C6694a.m22077k((AiDataModel) aiCallData.getData());
        }
        return C6694a.m22072b(aiCallData.getThrowable(), null);
    }

    /* renamed from: f */
    public static /* synthetic */ List m16012f(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (List) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* renamed from: m */
    public static String m16019m(Context context, String name) throws IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open(name);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i9 = inputStreamOpen.read(bArr);
                        if (i9 != -1) {
                            byteArrayOutputStream.write(bArr, 0, i9);
                        } else {
                            String string = byteArrayOutputStream.toString();
                            byteArrayOutputStream.close();
                            inputStreamOpen.close();
                            return string;
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }
}
