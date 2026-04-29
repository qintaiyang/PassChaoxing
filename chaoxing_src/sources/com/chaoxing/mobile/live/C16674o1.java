package com.chaoxing.mobile.live;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.live.voicelive.DanmakuTagModel;
import java.util.Random;
import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import m70.C37691c;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import o70.AbstractC38110a;
import o70.InterfaceC38111b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p70.C38953b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C16674o1 extends AbstractC38110a {

    /* renamed from: m */
    public static final String[] f59441m = {"#E93B01", "#FF8B00", "#FFD200", "#A1DC37", "#2EDAF6", "#EF69C7", "#9B7BF2", "#2FCD8B", "#9ADF66"};

    /* renamed from: k */
    public Context f59442k;

    /* renamed from: l */
    public final Random f59443l = new Random();

    @Override // o70.AbstractC38110a
    /* renamed from: f */
    public InterfaceC37403m mo64728f() {
        InterfaceC38111b<?> interfaceC38111b = this.f140693a;
        return (interfaceC38111b == null || !(interfaceC38111b instanceof C38953b)) ? new C37691c() : m64729m(((C38953b) interfaceC38111b).data());
    }

    /* renamed from: m */
    public final C37691c m64729m(JSONArray jsonArray) {
        C37691c c37691c = new C37691c();
        if (jsonArray != null && jsonArray.length() != 0) {
            int length = jsonArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                try {
                    JSONObject jSONObject = jsonArray.getJSONObject(i11);
                    if (jSONObject != null) {
                        long j11 = jSONObject.getLong("time");
                        String string = jSONObject.getString("message");
                        String string2 = jSONObject.getString("messageId");
                        String string3 = jSONObject.getString("sendUid");
                        DanmakuContext danmakuContext = this.f140701i;
                        AbstractC37394d abstractC37394dM154795f = danmakuContext.f138984A.m154795f(1, danmakuContext);
                        if (abstractC37394dM154795f != null) {
                            abstractC37394dM154795f.m153625G(j11);
                            String[] strArrSplit = string.split("：");
                            if (strArrSplit.length == 2 && C16605b.m64568e(strArrSplit[1])) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                spannableStringBuilder.append((CharSequence) strArrSplit[0]).append((CharSequence) "：").append((CharSequence) C16605b.m64567d(this.f59442k, strArrSplit[1]));
                                abstractC37394dM154795f.f137998c = spannableStringBuilder;
                            } else {
                                abstractC37394dM154795f.f137998c = SmileUtils.getSmiledText(this.f59442k, string);
                            }
                            abstractC37394dM154795f.f138007l = C6514d.m23595d(this.f59442k, 16.0f);
                            abstractC37394dM154795f.f138002g = Color.parseColor(f59441m[this.f59443l.nextInt(9)]);
                            abstractC37394dM154795f.m153627I(this.f140694b);
                            abstractC37394dM154795f.f137992I = this.f140701i.f139012y;
                            DanmakuTagModel danmakuTagModel = new DanmakuTagModel();
                            danmakuTagModel.setMessageId(string2);
                            danmakuTagModel.setMessage(string);
                            danmakuTagModel.setSendUid(string3);
                            abstractC37394dM154795f.m153623E(1, danmakuTagModel);
                            c37691c.mo153671b(abstractC37394dM154795f);
                        }
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
        return c37691c;
    }

    public C16674o1(Context context) {
        this.f59442k = context;
    }
}
