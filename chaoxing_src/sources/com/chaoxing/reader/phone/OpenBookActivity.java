package com.chaoxing.reader.phone;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.core.util.C6773b;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.pathserver.AbstractHandlerC23484a;
import com.chaoxing.pathserver.PathRequestActivity;
import com.chaoxing.pathserver.PathResponse;
import mm.C37784b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OpenBookActivity extends DefaultActivity {

    /* renamed from: d */
    public static final int f89483d = 1;

    /* renamed from: a */
    public InterfaceC6834g f89484a;

    /* renamed from: b */
    public String f89485b = C37784b.m155439e();

    /* renamed from: c */
    public AbstractHandlerC23484a f89486c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.phone.OpenBookActivity$a */
    public class HandlerC23863a extends AbstractHandlerC23484a {
        public HandlerC23863a() {
        }

        @Override // com.chaoxing.pathserver.AbstractHandlerC23484a
        public void processPathResponse(String bookProtocol, PathResponse response) {
        }
    }

    /* renamed from: Q4 */
    public boolean m96770Q4(String url, int pageType, int pageNo) throws NumberFormatException {
        try {
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter("ssid");
            int i11 = Integer.parseInt(uri.getQueryParameter("usestyle"));
            if (C6782k.m24737l(queryParameter)) {
                return false;
            }
            if (i11 == 2 && this.f89484a.isExist(queryParameter)) {
                C6773b.m24663b(this, "这本书已经存在!");
                return false;
            }
            try {
                C6335d.m22919d().mo22910v("zyl", "--------" + url);
                Intent intent = new Intent();
                intent.setFlags(1073741824);
                intent.setClass(this, PathRequestActivity.class);
                intent.putExtra("bookProtocal", url);
                intent.putExtra("uniqueId", this.f89485b);
                intent.putExtra("page_type", pageType);
                intent.putExtra("page_no", pageNo);
                startActivityForResult(intent, 1);
            } catch (ActivityNotFoundException e11) {
                C6335d.m22919d().mo22908e("OpenBookActivity", "ActivityNotFound", e11);
            }
            return true;
        } catch (Exception e12) {
            e12.printStackTrace();
            return false;
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode != -1) {
            this.f89486c.sendEmptyMessage(resultCode);
        }
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws NumberFormatException {
        super.onCreate(savedInstanceState);
        this.f89484a = new C6619i(this);
        C6335d.m22919d().mo22905d("OpenBookActivity", "onCreate...");
        String dataString = getIntent().getDataString();
        this.f89486c = new HandlerC23863a().setContext(this);
        m96770Q4(dataString, 0, 0);
    }
}
