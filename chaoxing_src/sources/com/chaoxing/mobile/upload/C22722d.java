package com.chaoxing.mobile.upload;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.bookshelf.imports.C6654l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.upload.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22722d extends C6654l {
    @Override // com.chaoxing.bookshelf.imports.C6654l
    /* renamed from: o */
    public Intent mo24201o() {
        return new Intent(this.f20668a, (Class<?>) UplaodScanResultActivity.class);
    }

    @Override // com.chaoxing.bookshelf.imports.C6654l
    /* renamed from: r */
    public void mo24204r(Context context, Intent intent) {
        ((Activity) context).startActivityForResult(intent, 65281);
    }

    public C22722d(Context context, String path, int scanType) {
        super(context, path, scanType);
    }
}
