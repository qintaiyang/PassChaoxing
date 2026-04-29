package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterCardFragment;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONArray;
import org.json.JSONObject;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_RICHEIDTOR_CREATE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23126t extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85289k = 7191;

    /* renamed from: l */
    public static final int f85290l = 34049;

    /* renamed from: m */
    public static final int f85291m = 34050;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws UnsupportedEncodingException {
        String str;
        String str2;
        String strEncode;
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (jSONObject.has("from")) {
                int iOptInt = jSONObject.optInt("from");
                if (iOptInt == 1) {
                    String strOptString = jSONObject.optString("stuId");
                    String strOptString2 = jSONObject.optString("activeId");
                    int iOptInt2 = jSONObject.optInt("mode");
                    int iOptInt3 = jSONObject.optInt("groupActive");
                    Bundle bundle = new Bundle();
                    bundle.putInt("from", 1);
                    bundle.putString("stuId", strOptString);
                    bundle.putInt("mode", iOptInt2);
                    bundle.putInt("groupActive", iOptInt3);
                    bundle.putString("aid", strOptString2);
                    C8107h.m31051f(this.f84531b, EditorForTaskFragment.class, bundle, f85290l, false);
                    return;
                }
                if (iOptInt == 2) {
                    String strOptString3 = jSONObject.optString("activeId");
                    int iOptInt4 = jSONObject.optInt("mode");
                    int iOptInt5 = jSONObject.optInt("editType");
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("mode", iOptInt4);
                    bundle2.putInt("editType", iOptInt5);
                    bundle2.putString("aid", strOptString3);
                    bundle2.putInt("from", 0);
                    C8107h.m31051f(this.f84531b, EditorForTaskFragment.class, bundle2, f85291m, false);
                    return;
                }
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            int iOptInt6 = jSONObject.optInt("isMirror", 0);
            String strOptString4 = jSONObject.optString("fid");
            String strOptString5 = jSONObject.optString("mirrorConfig", "");
            JSONObject jSONObject2 = new JSONObject();
            Activity activity = this.f84530a;
            if ((activity == null || !(activity instanceof ChapterDetailActivity)) && (m91910k() == null || !(m91910k() instanceof ChapterCardFragment))) {
                jSONObject2.put("nojob", true);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("image");
            jSONArray.put("camera");
            jSONArray.put("audio");
            jSONArray.put("cloud");
            jSONArray.put("file");
            jSONArray.put("note");
            jSONArray.put("qa");
            jSONArray.put("cx_copy_link");
            jSONArray.put("bbs");
            jSONArray.put("chapter");
            jSONArray.put("work");
            jSONArray.put("experience");
            jSONObject2.put("tools", jSONArray);
            String string = jSONObject2.toString();
            if (TextUtils.isEmpty(string)) {
                str = "";
            } else {
                str = string;
                string = URLEncoder.encode(string, "utf-8");
            }
            String strOptString6 = jSONObject.optString("params", "");
            if (TextUtils.isEmpty(strOptString6)) {
                str2 = "";
                strEncode = strOptString6;
            } else {
                strEncode = URLEncoder.encode(strOptString6, "utf-8");
                str2 = strOptString6;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str3 = string;
            StringBuilder sb2 = new StringBuilder();
            try {
                sb2.append(C40267b.f146632v);
                sb2.append("ananas/editor-inner.html?conf=%s&params=%s&t=%s");
                webViewerParams.setUrl(String.format(sb2.toString(), str3, strEncode, jCurrentTimeMillis + ""));
                webViewerParams.setTitle(jSONObject.optString("title"));
                if (TextUtils.isEmpty(webViewerParams.getTitle())) {
                    webViewerParams.setTitle("新建章节");
                }
                webViewerParams.setUseClientTool(1);
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable("webViewerParams", webViewerParams);
                bundle3.putString("params", str2);
                bundle3.putString("conf", str);
                bundle3.putInt("isMirror", iOptInt6);
                bundle3.putString("fid", strOptString4);
                bundle3.putString("mirrorConfig", strOptString5);
                try {
                    C8107h.m31051f(this.f84531b, EditorForHtmlFragment.class, bundle3, f85289k, false);
                } catch (Exception e11) {
                    e = e11;
                    e.printStackTrace();
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Exception e13) {
            e = e13;
        }
    }

    public C23126t(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == f85289k) {
            if (m91909j() instanceof ChapterDetailActivity) {
                ((ChapterDetailActivity) this.f84530a).m25867d6();
                return;
            } else {
                this.f84533d.m106541k().reload();
                return;
            }
        }
        if (requestCode == 34050 && resultCode == -1) {
            m91909j().finish();
        }
    }
}
