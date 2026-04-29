package com.chaoxing.mobile.player.course.danmu;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.live.C16605b;
import com.chaoxing.mobile.live.voicelive.DanmakuTagModel;
import com.chaoxing.videoplayer.danmu.C24975b;
import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import m70.C37691c;
import o70.AbstractC38110a;
import o70.InterfaceC38111b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p70.C38953b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.course.danmu.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20552c extends AbstractC38110a {

    /* renamed from: k */
    public Context f75611k;

    /* renamed from: l */
    public C37691c f75612l = new C37691c();

    @Override // o70.AbstractC38110a
    /* renamed from: f */
    public InterfaceC37403m mo64728f() {
        InterfaceC38111b<?> interfaceC38111b = this.f140693a;
        if (interfaceC38111b != null && (interfaceC38111b instanceof C38953b)) {
            m81375m(((C38953b) interfaceC38111b).data());
            this.f140694b.m153657c(0L);
        }
        return this.f75612l;
    }

    /* renamed from: m */
    public final void m81375m(JSONArray jsonArray) {
        AbstractC37394d abstractC37394dM102404d;
        this.f75612l.clear();
        if (jsonArray == null || jsonArray.length() == 0) {
            return;
        }
        int length = jsonArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            try {
                JSONObject jSONObject = jsonArray.getJSONObject(i11);
                if (jSONObject != null) {
                    long j11 = jSONObject.getLong("time");
                    String string = jSONObject.getString("message");
                    String string2 = jSONObject.getString("messageId");
                    String string3 = jSONObject.getString("sendUid");
                    String[] strArrSplit = string.split("：");
                    if (strArrSplit.length == 2 && C16605b.m64568e(strArrSplit[1])) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) strArrSplit[0]).append((CharSequence) "：").append((CharSequence) C16605b.m64567d(this.f75611k, strArrSplit[1]));
                        abstractC37394dM102404d = C24975b.m102404d(this.f140701i, this.f75611k, spannableStringBuilder, j11);
                        abstractC37394dM102404d.f137998c = spannableStringBuilder;
                    } else if (C20551b.m81372e(string)) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append((CharSequence) C20551b.m81371d(this.f75611k, string));
                        abstractC37394dM102404d = C24975b.m102404d(this.f140701i, this.f75611k, spannableStringBuilder2, j11);
                        abstractC37394dM102404d.f137998c = spannableStringBuilder2;
                    } else {
                        Spannable smiledText = SmileUtils.getSmiledText(this.f75611k, string);
                        abstractC37394dM102404d = C24975b.m102404d(this.f140701i, this.f75611k, smiledText, j11);
                        abstractC37394dM102404d.f137998c = smiledText;
                    }
                    abstractC37394dM102404d.m153627I(this.f140694b);
                    DanmakuTagModel danmakuTagModel = new DanmakuTagModel();
                    danmakuTagModel.setMessageId(string2);
                    danmakuTagModel.setMessage(string);
                    danmakuTagModel.setSendUid(string3);
                    abstractC37394dM102404d.m153623E(1, danmakuTagModel);
                    this.f75612l.mo153671b(abstractC37394dM102404d);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    public C20552c(Context context) {
        this.f75611k = context;
    }
}
