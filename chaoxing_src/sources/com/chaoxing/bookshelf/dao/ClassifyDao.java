package com.chaoxing.bookshelf.dao;

import android.content.Context;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Classify;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ClassifyDao extends C6621k {
    private Context context;
    private InterfaceC6834g shelfDao;

    public ClassifyDao(Context context) {
        super(context);
        this.context = context.getApplicationContext();
        this.shelfDao = new SqliteShelfDao(context.getApplicationContext());
        this.contentResolver = context.getApplicationContext().getContentResolver();
    }

    @Override // com.chaoxing.bookshelf.dao.C6621k, com.chaoxing.dao.InterfaceC6832e
    public boolean delete(String uuid) {
        boolean zDelete = super.delete(uuid);
        if (zDelete) {
            this.shelfDao.changeClassify(uuid, null);
        }
        return zDelete;
    }

    @Override // com.chaoxing.bookshelf.dao.C6621k, com.chaoxing.dao.InterfaceC6832e
    public boolean insert(Classify classify) {
        return super.insert(classify);
    }

    @Override // com.chaoxing.bookshelf.dao.C6621k, com.chaoxing.dao.InterfaceC6832e
    public boolean insertIfNotExist(Classify classify) {
        return super.insertIfNotExist(classify);
    }

    @Override // com.chaoxing.bookshelf.dao.C6621k, com.chaoxing.dao.InterfaceC6832e
    public boolean update(String uuid, String name) {
        return super.update(uuid, name);
    }
}
