package com.chaoxing.mobile.webapp.jsprotocal.book;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.weixin.WeiXinLoadingActivity;
import com.fanzhou.bookstore.p292ui.OpdsBookDetailActivity;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.scholarship.p293ui.BookDetailActivity;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_BOOK_DETAIL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22901a extends AbstractC22898a {
    /* renamed from: G */
    public final void m91926G(String bookInfoJsonString) {
        try {
            JSONObject jSONObject = new JSONObject(bookInfoJsonString);
            String strOptString = jSONObject.optString("d", "");
            String strOptString2 = jSONObject.optString("dxNumber", "");
            if (C26117w.m106865q(strOptString2)) {
                strOptString2 = jSONObject.optString("bookuid", "");
            }
            String strOptString3 = jSONObject.optString("languageType", "");
            int iOptInt = jSONObject.optInt("source");
            if (iOptInt != 0 && iOptInt != 2) {
                if (iOptInt != 1 && iOptInt != 6 && iOptInt != 7 && iOptInt != 8 && iOptInt != 10) {
                    return;
                }
                Intent intent = new Intent(m91909j(), (Class<?>) OpdsBookDetailActivity.class);
                intent.putExtra(OpdsBookDetailActivity.f98531f, strOptString2);
                m91909j().startActivity(intent);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putCharSequence(BookDetailActivity.f99072o, strOptString);
            bundle.putCharSequence(BookDetailActivity.f99071n, strOptString2);
            bundle.putBoolean(BookDetailActivity.f99073p, strOptString3.equals("0"));
            bundle.putInt(WeiXinLoadingActivity.f86184k, 1);
            Intent intent2 = new Intent();
            intent2.putExtras(bundle);
            intent2.setClass(m91909j(), WeiXinLoadingActivity.class);
            m91909j().startActivity(intent2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C22901a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m91926G(value);
    }
}
