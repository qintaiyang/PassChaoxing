package com.chaoxing.reader;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chaoxing.reader.epub.EpubActivity;
import com.chaoxing.reader.pdz.PdzActivity;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.router.reader.bean.CBookOnline;
import com.chaoxing.router.reader.services.IReaderService;
import sr.C40089a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Route(path = C40089a.f146116e)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReaderService implements IReaderService {
    @Override // com.chaoxing.router.reader.services.IReaderService
    public void startPdg(Context context, Uri uri) {
        Intent intent = new Intent(context, (Class<?>) PdzActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(uri);
        context.startActivity(intent);
    }

    @Override // com.chaoxing.router.reader.services.IReaderService
    public void startEpub(Context context, Uri uri) {
        Intent intent = new Intent(context, (Class<?>) EpubActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(uri);
        context.startActivity(intent);
    }

    @Override // com.chaoxing.router.reader.services.IReaderService
    public void startPdgOnline(Context context, CBookOnline cBookOnline) {
        Intent intent = new Intent(context, (Class<?>) PdzActivity.class);
        intent.putExtra(CReader.ARGS_CBOOK_ONLINE, cBookOnline);
        context.startActivity(intent);
    }

    @Override // com.chaoxing.router.reader.services.IReaderService
    public Intent getOpenIntent(Context context, CBook book) {
        return CReader.getOpenBookIntent(context, book);
    }

    @Override // com.chaoxing.router.reader.services.IReaderService
    public void startPdg(Context context, CBook cBook) {
        Intent intent = new Intent(context, (Class<?>) PdzActivity.class);
        intent.putExtra(CReader.ARGS_CBOOK, cBook);
        context.startActivity(intent);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
