package com.chaoxing.libhtmleditor.p215ui;

import android.app.Activity;
import android.webkit.JavascriptInterface;
import com.chaoxing.mobile.attachment.Attachment;
import com.fanzhou.util.C26117w;
import ne.C37914j;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.ui.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7997n0 extends C8000o0 {

    /* renamed from: b */
    public Activity f26017b;

    /* renamed from: c */
    public C7988k0 f26018c;

    @Override // com.chaoxing.libhtmleditor.p215ui.C8000o0
    /* renamed from: b */
    public void mo30389b() {
        this.f26018c = null;
    }

    @JavascriptInterface
    public void onImageClick(String[] strArr, int i11) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30316m1(strArr, i11);
        }
    }

    @JavascriptInterface
    public void showimageForward(String str, int i11, String str2, int i12) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30356z2(str, i11, str2, i12);
        }
    }

    @JavascriptInterface
    public void addNoteHeji() {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30239N();
        }
    }

    /* renamed from: c */
    public void m30390c(C7988k0 c7988k0) {
        this.f26018c = c7988k0;
    }

    @JavascriptInterface
    public void clientscrollToCursorPos(int i11, int i12) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30261U(i11, i12);
        }
    }

    @JavascriptInterface
    public void connectURL(String str, String str2) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30267W(str, str2);
        }
    }

    @JavascriptInterface
    public void dealPasteTitle(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30273Y(str);
        }
    }

    @JavascriptInterface
    public void executeParentJs(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30297g0(str);
        }
    }

    @JavascriptInterface
    public int getScrollTop() {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            return c7988k0.m30348x0();
        }
        return 0;
    }

    @JavascriptInterface
    public void iframeCanScrollx() {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30218G0();
        }
    }

    @JavascriptInterface
    public void iframeScrollx() {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30221H0();
        }
    }

    @JavascriptInterface
    public void isExistContent(boolean z11) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30274Y0(z11);
        }
    }

    @JavascriptInterface
    public void isFocusTitle(boolean z11) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30277Z0(z11);
        }
    }

    @JavascriptInterface
    public void onClickAttachment(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30298g1(this.f26017b, str);
        }
    }

    @JavascriptInterface
    public void onClickBtn(String str, String str2) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30301h1(str, str2);
        }
    }

    @JavascriptInterface
    public void onClickFullscreen(String str) {
        Attachment attachmentM156009a;
        if (this.f26018c == null || C26117w.m106867s(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            long j11 = jSONObject.getLong("playtime");
            String string = jSONObject.getString("attachment");
            if (C26117w.m106867s(string) || (attachmentM156009a = C37914j.m156009a(string)) == null || attachmentM156009a.getAtt_video() == null) {
                return;
            }
            attachmentM156009a.getAtt_video().setUrl(strOptString);
            this.f26018c.m30304i1(attachmentM156009a, j11 * 1000);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @JavascriptInterface
    public void onClickVideoAttachment(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30310k1(str);
        }
    }

    @JavascriptInterface
    public void onEditingItemStatusChanged(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30313l1(str);
        }
    }

    @JavascriptInterface
    public void onMarkaddClick(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30322o1(str);
        }
    }

    @JavascriptInterface
    public void onMarktimeClick(int i11, int[] iArr, String str, String str2) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30325p1(i11, iArr, str, str2);
        }
    }

    @JavascriptInterface
    public String onPasteEvent() {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            return c7988k0.m30331r1();
        }
        return null;
    }

    @JavascriptInterface
    public void onReplyImageClick(String[] strArr, int i11) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30337t1(strArr, i11);
        }
    }

    @JavascriptInterface
    public void onResult(String str, String str2) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30340u1(str, str2);
        }
    }

    @JavascriptInterface
    public void onResults(String str, String... strArr) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30343v1(str, strArr);
        }
    }

    @JavascriptInterface
    public void onSelectionChanged(int i11, int i12) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30346w1(i11, i12);
        }
    }

    @JavascriptInterface
    public void onVideoMarktimeClick(int i11, String str, String str2) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30349x1(i11, str, str2);
        }
    }

    @JavascriptInterface
    public void onWebContentHeightChanged(int i11) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30352y1(i11);
        }
    }

    @JavascriptInterface
    public void openLabelPage(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30204B1(str);
        }
    }

    @JavascriptInterface
    public void openLink(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30207C1(str);
        }
    }

    @JavascriptInterface
    public void openReplyEvent(String str, String str2, String str3) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30210D1(str, str2, str3);
        }
    }

    @JavascriptInterface
    public void openfocusPos(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30219G1(str);
        }
    }

    @JavascriptInterface
    public void readyDom() {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30228J1();
        }
    }

    @JavascriptInterface
    public void refreshContent() {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30237M1();
        }
    }

    @JavascriptInterface
    public void removeIframeEnd(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30241N1(str);
        }
    }

    @JavascriptInterface
    public void reuploadFile(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30260T1(str);
        }
    }

    @JavascriptInterface
    public void revideoTit(String str, String str2) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30263U1(str, str2);
        }
    }

    @JavascriptInterface
    public void revoiceTit(String str, String str2) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30266V1(str, str2);
        }
    }

    @JavascriptInterface
    public void scrollMarkTimePos(int i11) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30269W1(i11);
        }
    }

    @JavascriptInterface
    public void sendClassStatus(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30278Z1(str);
        }
    }

    @JavascriptInterface
    public void sendCoursePPTData(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30281a2(str);
        }
    }

    @JavascriptInterface
    public void showHint(String str) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30347w2(str);
        }
    }

    @JavascriptInterface
    public void showacopyPrompt(String str, int i11, int i12) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30350x2(str, i12, i11);
        }
    }

    @JavascriptInterface
    public void showiframeForward(String str, int i11) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30353y2(str, i11);
        }
    }

    @JavascriptInterface
    public void updateHeight(int i11) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30214E2(i11);
        }
    }

    @JavascriptInterface
    public void updateVoiceTime(String str, int i11, int[] iArr) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30235L2(str, i11, iArr);
        }
    }

    @JavascriptInterface
    public void wordSaveCloud(String str, String str2) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30242N2(str, str2);
        }
    }

    public C7997n0(Activity activity, String str) {
        super(str);
        this.f26017b = activity;
    }

    @JavascriptInterface
    public void onImageClick(String[] strArr, int i11, int[] iArr) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30319n1(strArr, i11, iArr);
        }
    }

    @JavascriptInterface
    public void showimageForward(String str, int i11) {
        C7988k0 c7988k0 = this.f26018c;
        if (c7988k0 != null) {
            c7988k0.m30356z2(str, i11, null, 0);
        }
    }
}
