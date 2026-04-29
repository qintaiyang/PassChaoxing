package com.chaoxing.bookshelf.dao;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.core.dao.AbstractC6766f;
import com.chaoxing.core.dao.AbstractC6767g;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BooksProviderMgr extends AbstractC6766f {
    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6766f
    public void addProviderModel(List<AbstractC6767g> models) {
        models.add(new C6613c());
        models.add(new C6620j());
        models.add(new C6614d());
        models.add(new C6618h());
    }

    @Override // com.chaoxing.core.dao.AbstractC6766f
    public SQLiteDatabase createDatabase() throws SQLiteException {
        return new C6615e(getContext(), "ssreader_db_sqlite.sqlite", null, 15).getWritableDatabase();
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String mode) throws IOException {
        InputStream inputStreamOpen;
        InterfaceC38226m interfaceC38226mM157769d;
        InterfaceC38198g1 interfaceC38198g1M157786u;
        String strReplaceFirst = uri.getPath().replaceFirst("^/", "");
        File file = new File(C6606a.m24016a(getContext()).getDirectory(), strReplaceFirst);
        if (!file.exists()) {
            try {
                inputStreamOpen = getContext().getAssets().open(strReplaceFirst);
            } catch (IOException e11) {
                e11.printStackTrace();
                inputStreamOpen = null;
            }
            if (inputStreamOpen != null) {
                try {
                    interfaceC38226mM157769d = C38239s0.m157769d(C38239s0.m157779n(file));
                    try {
                        interfaceC38198g1M157786u = C38239s0.m157786u(inputStreamOpen);
                    } finally {
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                try {
                    File parentFile = file.getParentFile();
                    if (parentFile != null && !parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    interfaceC38226mM157769d.mo157239X(interfaceC38198g1M157786u);
                    interfaceC38226mM157769d.flush();
                    if (interfaceC38198g1M157786u != null) {
                        interfaceC38198g1M157786u.close();
                    }
                    interfaceC38226mM157769d.close();
                    return ParcelFileDescriptor.open(file, 268435456);
                } finally {
                }
            }
            return super.openFile(uri, mode);
        }
        return ParcelFileDescriptor.open(file, 268435456);
    }
}
