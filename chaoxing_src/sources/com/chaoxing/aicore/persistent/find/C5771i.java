package com.chaoxing.aicore.persistent.find;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import ax.C2815a;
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
import p1145z4.C41869a;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p875q6.C39223a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.find.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5771i {

    /* renamed from: a */
    public static final String f16999a = "ai_assistant/find";

    /* renamed from: b */
    public static final String f17000b = "cxai_find_question_channel.json";

    /* renamed from: c */
    public static final String f17001c = "cxai_find_question_%s.json";

    /* renamed from: d */
    public static final String f17002d = "cxai_find_skill.json";

    /* renamed from: e */
    public static final String f17003e = "cxai_find_commend";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.find.i$a */
    public class a extends C2815a<AiDataModel<List<AiCommonQuestionTab>>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.find.i$b */
    public class b extends C2815a<AiDataModel<List<AiCommonQuestion>>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.find.i$c */
    public class c extends C2815a<AiDataModel<List<AiSkillStrategy>>> {
    }

    /* renamed from: a */
    public static /* synthetic */ AiDataModel m19267a(String str, Context context) throws IOException {
        String strM19279m = m19279m(context, "ai_assistant/find/" + String.format(f17001c, str));
        if (TextUtils.isEmpty(strM19279m)) {
            return null;
        }
        return (AiDataModel) C41869a.m169302b(strM19279m, new b().m2969g());
    }

    /* renamed from: b */
    public static /* synthetic */ List m19268b(Context context) throws IOException {
        List<String> listM19280n = m19280n(context, "ai_assistant/find/cxai_find_commend");
        ArrayList arrayList = new ArrayList();
        for (String str : listM19280n) {
            AiQuickCommend aiQuickCommend = new AiQuickCommend();
            aiQuickCommend.setTitle(str);
            arrayList.add(aiQuickCommend);
        }
        return arrayList;
    }

    /* renamed from: g */
    public static /* synthetic */ AiDataModel m19273g(Context context) throws IOException {
        String strM19279m = m19279m(context, "ai_assistant/find/cxai_find_question_channel.json");
        if (TextUtils.isEmpty(strM19279m)) {
            return null;
        }
        return (AiDataModel) C41869a.m169302b(strM19279m, new a().m2969g());
    }

    /* renamed from: h */
    public static /* synthetic */ AiDataModel m19274h(Context context) throws IOException {
        String strM19279m = m19279m(context, "ai_assistant/find/cxai_find_skill.json");
        if (TextUtils.isEmpty(strM19279m)) {
            return null;
        }
        return (AiDataModel) C41869a.m169302b(strM19279m, new c().m2969g());
    }

    /* renamed from: i */
    public static LiveData<C39223a<AiDataModel<List<AiCommonQuestionTab>>>> m19275i(final Context context) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.aicore.persistent.find.a
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C5771i.m19273g(context);
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.aicore.persistent.find.b
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C5771i.m19271e((AiCallData) obj);
            }
        });
    }

    /* renamed from: j */
    public static LiveData<C39223a<AiDataModel<List<AiCommonQuestion>>>> m19276j(final Context context, final String channel) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.aicore.persistent.find.c
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C5771i.m19267a(channel, context);
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.aicore.persistent.find.d
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C5771i.m19270d((AiCallData) obj);
            }
        });
    }

    /* renamed from: k */
    public static LiveData<List<AiQuickCommend>> m19277k(final Context context) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.aicore.persistent.find.e
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C5771i.m19268b(context);
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.aicore.persistent.find.f
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C5771i.m19272f((AiCallData) obj);
            }
        });
    }

    /* renamed from: l */
    public static LiveData<C39223a<AiDataModel<List<AiSkillStrategy>>>> m19278l(final Context context) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.aicore.persistent.find.g
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C5771i.m19274h(context);
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.aicore.persistent.find.h
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C5771i.m19269c((AiCallData) obj);
            }
        });
    }

    /* renamed from: n */
    public static List<String> m19280n(Context context, String name) throws IOException {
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

    /* renamed from: c */
    public static /* synthetic */ C39223a m19269c(AiCallData aiCallData) {
        if (aiCallData.isSuccess() && aiCallData.getData() != null) {
            return C39223a.m159627k((AiDataModel) aiCallData.getData());
        }
        return C39223a.m159622b(aiCallData.getThrowable(), null);
    }

    /* renamed from: d */
    public static /* synthetic */ C39223a m19270d(AiCallData aiCallData) {
        if (aiCallData.isSuccess() && aiCallData.getData() != null) {
            return C39223a.m159627k((AiDataModel) aiCallData.getData());
        }
        return C39223a.m159622b(aiCallData.getThrowable(), null);
    }

    /* renamed from: e */
    public static /* synthetic */ C39223a m19271e(AiCallData aiCallData) {
        if (aiCallData.isSuccess() && aiCallData.getData() != null) {
            return C39223a.m159627k((AiDataModel) aiCallData.getData());
        }
        return C39223a.m159622b(aiCallData.getThrowable(), null);
    }

    /* renamed from: f */
    public static /* synthetic */ List m19272f(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (List) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* renamed from: m */
    public static String m19279m(Context context, String name) throws IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open(name);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i11 = inputStreamOpen.read(bArr);
                        if (i11 != -1) {
                            byteArrayOutputStream.write(bArr, 0, i11);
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
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }
}
