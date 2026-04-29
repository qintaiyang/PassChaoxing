package com.chaoxing.router.reader.services;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.router.reader.bean.CBookOnline;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface IReaderService extends IProvider {
    Intent getOpenIntent(Context context, CBook cBook);

    void startEpub(Context context, Uri uri);

    void startPdg(Context context, Uri uri);

    void startPdg(Context context, CBook cBook);

    void startPdgOnline(Context context, CBookOnline cBookOnline);
}
