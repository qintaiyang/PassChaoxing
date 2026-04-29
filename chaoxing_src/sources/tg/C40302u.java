package tg;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.note.NoteImage;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tg.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40302u extends C40300s {

    /* renamed from: b */
    public static C40302u f146799b;

    /* renamed from: c */
    public static final InterfaceC6764d<NoteImage> f146800c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tg.u$a */
    public class a extends AbstractC6762b<NoteImage> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoteImage mo4261a(Cursor cursor) throws SQLiteException {
            NoteImage noteImage = new NoteImage();
            noteImage.setCode(m24593h(cursor, "id"));
            noteImage.setImgUrl(m24593h(cursor, C40303v.f146803f));
            noteImage.setLitimg(m24593h(cursor, C40303v.f146804g));
            noteImage.setWidth(m24590e(cursor, "width"));
            noteImage.setHeight(m24590e(cursor, "height"));
            noteImage.setLitWidth(m24590e(cursor, C40303v.f146808k));
            noteImage.setLitHeight(m24590e(cursor, C40303v.f146807j));
            noteImage.setLocalPath(m24593h(cursor, "local_path"));
            noteImage.setUploadOriginal(m24590e(cursor, C40303v.f146811n) == 1);
            noteImage.setLocalFileTime(m24591f(cursor, C40303v.f146812o));
            return noteImage;
        }
    }

    /* renamed from: E */
    public boolean m163660E(NoteImage noteImg, SQLiteDatabase db2) {
        if (db2 == null) {
            return false;
        }
        if (noteImg.getLocalFileTime() == 0 && !TextUtils.isEmpty(noteImg.getLocalPath())) {
            File file = new File(noteImg.getLocalPath());
            if (file.isFile()) {
                noteImg.setLocalFileTime(file.lastModified());
            }
        }
        return NBSSQLiteInstrumentation.update(db2, C40303v.f146801d, m163661g(noteImg), m163655u(), new String[]{noteImg.getCode()}) > 0;
    }

    /* renamed from: n */
    public NoteImage m163667n(String id2, SQLiteDatabase db2) {
        if (db2 == null) {
            return null;
        }
        NoteImage noteImage = (NoteImage) get(NBSSQLiteInstrumentation.query(db2, C40303v.f146801d, null, m163655u(), new String[]{id2}, null, null, null), f146800c);
        if (noteImage != null && noteImage.getLocalFileTime() != 0 && !TextUtils.isEmpty(noteImage.getLocalPath())) {
            File file = new File(noteImage.getLocalPath());
            if (file.isFile() && file.lastModified() != noteImage.getLocalFileTime()) {
                m163656A(noteImage.getCode());
                return null;
            }
        }
        return noteImage;
    }

    /* renamed from: o */
    public List<NoteImage> m163668o(List<NoteImage> noteImages) {
        synchronized (this) {
            if (noteImages != null) {
                try {
                    if (!noteImages.isEmpty()) {
                        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
                        StringBuilder sb2 = new StringBuilder();
                        for (int i11 = 0; i11 < noteImages.size(); i11++) {
                            NoteImage noteImage = noteImages.get(i11);
                            if (noteImage != null && !TextUtils.isEmpty(noteImage.getCode())) {
                                sb2.append("'");
                                sb2.append(noteImage.getCode());
                                sb2.append("'");
                                if (i11 < noteImages.size() - 1) {
                                    sb2.append(",");
                                }
                            }
                        }
                        C6335d.m22919d().mo22909i("convertFromMyNote", "------getNoteImageByIds------stb====" + sb2.toString());
                        String str = "id in (" + sb2.toString() + ")";
                        String[] strArr = new String[0];
                        List listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C40303v.f146801d, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C40303v.f146801d, null, str, strArr, null, null, null), f146800c);
                        if (listQuery != null && !listQuery.isEmpty()) {
                            C6335d.m22919d().mo22909i("convertFromMyNote", "------getNoteImageByIds------imageList====" + listQuery.size());
                            ArrayList arrayList = new ArrayList();
                            for (int size = listQuery.size() + (-1); size >= 0; size--) {
                                NoteImage noteImage2 = (NoteImage) listQuery.get(size);
                                if (noteImage2 != null && noteImage2.getLocalFileTime() != 0 && !TextUtils.isEmpty(noteImage2.getLocalPath())) {
                                    File file = new File(noteImage2.getLocalPath());
                                    if (file.isFile() && file.lastModified() != noteImage2.getLocalFileTime()) {
                                        C6335d.m22919d().mo22909i("convertFromMyNote", "------getNoteImageByIds------file.lastModified() != noteImage.getLocalFileTime()--------");
                                        listQuery.remove(noteImage2);
                                        arrayList.add(noteImage2);
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                m163658C(arrayList);
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (NoteImage noteImage3 : noteImages) {
                                if (noteImage3 != null && !TextUtils.isEmpty(noteImage3.getCode())) {
                                    Iterator it = listQuery.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        NoteImage noteImage4 = (NoteImage) it.next();
                                        if (noteImage4 != null && !TextUtils.isEmpty(noteImage4.getCode()) && TextUtils.equals(noteImage4.getCode(), noteImage3.getCode())) {
                                            arrayList2.add(noteImage4);
                                            break;
                                        }
                                    }
                                }
                            }
                            noteImages.clear();
                            noteImages.addAll(arrayList2);
                        }
                        return noteImages;
                    }
                } finally {
                }
            }
            return noteImages;
        }
    }

    /* renamed from: w */
    public boolean m163674w(NoteImage noteImg, SQLiteDatabase db2) {
        if (db2 == null) {
            return false;
        }
        if (noteImg.getLocalFileTime() == 0 && !TextUtils.isEmpty(noteImg.getLocalPath())) {
            File file = new File(noteImg.getLocalPath());
            if (file.isFile()) {
                noteImg.setLocalFileTime(file.lastModified());
            }
        }
        return NBSSQLiteInstrumentation.insert(db2, C40303v.f146801d, null, m163661g(noteImg)) > 0;
    }

    /* renamed from: y */
    public boolean m163676y(NoteImage noteImg) {
        synchronized (this) {
            try {
                if (exist(noteImg.getCode())) {
                    return m163659D(noteImg);
                }
                m163657B(noteImg);
                return m163673v(noteImg);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public static synchronized C40302u m163653k(Context context) {
        try {
            if (f146799b == null) {
                f146799b = new C40302u(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f146799b;
    }

    /* renamed from: t */
    private String m163654t() {
        return C40303v.f146801d;
    }

    /* renamed from: u */
    private String m163655u() {
        return "id = ?";
    }

    /* renamed from: A */
    public boolean m163656A(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM163655u = m163655u();
        String[] strArr = {id2};
        return (!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.delete(C40303v.f146801d, strM163655u, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C40303v.f146801d, strM163655u, strArr)) > 0;
    }

    /* renamed from: B */
    public boolean m163657B(NoteImage noteImage) throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!TextUtils.isEmpty(noteImage.getImgUrl())) {
            arrayList.add("img_url=?");
            arrayList2.add(noteImage.getImgUrl());
        }
        if (!TextUtils.isEmpty(noteImage.getLocalPath())) {
            arrayList.add("local_path=?");
            arrayList2.add(noteImage.getLocalPath());
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id");
        sb2.append(" is null and ");
        if (arrayList.size() > 1) {
            sb2.append("(");
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            String str = (String) arrayList.get(i11);
            if (i11 > 0) {
                sb2.append(" or ");
            }
            sb2.append(str);
        }
        if (arrayList.size() > 1) {
            sb2.append(")");
        }
        String string = sb2.toString();
        String[] strArr = (String[]) arrayList2.toArray(new String[0]);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C40303v.f146801d, string, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C40303v.f146801d, string, strArr)) > 0;
    }

    /* renamed from: C */
    public boolean m163658C(List<NoteImage> noteImages) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id");
        sb2.append(" in (");
        for (int i11 = 0; i11 < noteImages.size(); i11++) {
            NoteImage noteImage = noteImages.get(i11);
            if (noteImage != null && !TextUtils.isEmpty(noteImage.getCode())) {
                sb2.append("'");
                sb2.append(noteImage.getCode());
                sb2.append("'");
                if (i11 < noteImages.size() - 1) {
                    sb2.append(",");
                }
            }
        }
        sb2.append(")");
        String string = sb2.toString();
        return (!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.delete(C40303v.f146801d, string, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C40303v.f146801d, string, null)) > 0;
    }

    /* renamed from: D */
    public boolean m163659D(NoteImage noteImg) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        if (noteImg.getLocalFileTime() == 0 && !TextUtils.isEmpty(noteImg.getLocalPath())) {
            File file = new File(noteImg.getLocalPath());
            if (file.isFile()) {
                noteImg.setLocalFileTime(file.lastModified());
            }
        }
        ContentValues contentValuesM163661g = m163661g(noteImg);
        String strM163655u = m163655u();
        String[] strArr = {noteImg.getCode()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C40303v.f146801d, contentValuesM163661g, strM163655u, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C40303v.f146801d, contentValuesM163661g, strM163655u, strArr)) > 0;
    }

    /* renamed from: g */
    public final ContentValues m163661g(NoteImage noteImg) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", noteImg.getCode());
        contentValues.put(C40303v.f146803f, noteImg.getImgUrl());
        contentValues.put(C40303v.f146804g, noteImg.getLitimg());
        contentValues.put("width", Integer.valueOf(noteImg.getWidth()));
        contentValues.put("height", Integer.valueOf(noteImg.getHeight()));
        contentValues.put(C40303v.f146808k, Integer.valueOf(noteImg.getLitWidth()));
        contentValues.put(C40303v.f146807j, Integer.valueOf(noteImg.getLitHeight()));
        if (!TextUtils.isEmpty(noteImg.getLocalPath())) {
            contentValues.put("local_path", noteImg.getLocalPath());
        }
        contentValues.put(C40303v.f146811n, Boolean.valueOf(noteImg.isUploadOriginal()));
        contentValues.put(C40303v.f146812o, Long.valueOf(noteImg.getLocalFileTime()));
        return contentValues;
    }

    /* renamed from: h */
    public boolean m163662h() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C40303v.f146801d, null, null);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C40303v.f146801d, null, null);
        return true;
    }

    /* renamed from: j */
    public List<NoteImage> m163664j() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C40303v.f146801d, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C40303v.f146801d, null, null, null, null, null, null), f146800c);
    }

    /* renamed from: l */
    public NoteImage m163665l(String fileUri) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {fileUri};
        NoteImage noteImage = (NoteImage) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C40303v.f146801d, null, "file_Uri =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C40303v.f146801d, null, "file_Uri =?", strArr, null, null, null), f146800c);
        if (noteImage == null || noteImage.getLocalFileTime() == 0 || TextUtils.isEmpty(noteImage.getFileUri().getPath())) {
            return noteImage;
        }
        File file = new File(noteImage.getFileUri().getPath());
        if (!file.isFile() || file.lastModified() == noteImage.getLocalFileTime()) {
            return noteImage;
        }
        m163656A(noteImage.getCode());
        return null;
    }

    /* renamed from: p */
    public NoteImage m163669p(String localPath) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {localPath};
        NoteImage noteImage = (NoteImage) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C40303v.f146801d, null, "local_path =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C40303v.f146801d, null, "local_path =?", strArr, null, null, null), f146800c);
        if (noteImage == null || noteImage.getLocalFileTime() == 0 || TextUtils.isEmpty(noteImage.getLocalPath())) {
            return noteImage;
        }
        File file = new File(noteImage.getLocalPath());
        if (!file.isFile() || file.lastModified() == noteImage.getLocalFileTime()) {
            return noteImage;
        }
        m163656A(noteImage.getCode());
        return null;
    }

    /* renamed from: r */
    public NoteImage m163671r(String url) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {url};
        NoteImage noteImage = (NoteImage) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C40303v.f146801d, null, "img_url =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C40303v.f146801d, null, "img_url =?", strArr, null, null, null), f146800c);
        if (noteImage == null || noteImage.getLocalFileTime() == 0 || TextUtils.isEmpty(noteImage.getLocalPath())) {
            return noteImage;
        }
        File file = new File(noteImage.getLocalPath());
        if (!file.isFile() || file.lastModified() == noteImage.getLocalFileTime()) {
            return noteImage;
        }
        m163656A(noteImage.getCode());
        return null;
    }

    /* renamed from: s */
    public List<NoteImage> m163672s(List<String> stringList) throws InterruptedException {
        if (stringList == null || stringList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        Iterator<String> it = stringList.iterator();
        while (it.hasNext()) {
            NoteImage noteImageM163670q = m163670q(it.next(), sQLiteDatabaseM163641i);
            if (noteImageM163670q != null) {
                arrayList.add(noteImageM163670q);
            }
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
        return arrayList;
    }

    /* renamed from: v */
    public boolean m163673v(NoteImage noteImg) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        if (noteImg.getLocalFileTime() == 0 && !TextUtils.isEmpty(noteImg.getLocalPath())) {
            File file = new File(noteImg.getLocalPath());
            if (file.isFile()) {
                noteImg.setLocalFileTime(file.lastModified());
            }
        }
        ContentValues contentValuesM163661g = m163661g(noteImg);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C40303v.f146801d, null, contentValuesM163661g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C40303v.f146801d, null, contentValuesM163661g)) > 0;
    }

    /* renamed from: x */
    public boolean m163675x(List<NoteImage> list_noteInfo) throws InterruptedException {
        boolean z11;
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        Iterator<NoteImage> it = list_noteInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = true;
                break;
            }
            if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C40303v.f146801d, null, m163661g(it.next())) <= 0) {
                z11 = false;
                break;
            }
        }
        if (z11) {
            sQLiteDatabaseM163641i.setTransactionSuccessful();
        }
        sQLiteDatabaseM163641i.endTransaction();
        return z11;
    }

    /* renamed from: z */
    public boolean m163677z(NoteImage noteImg, SQLiteDatabase db2) {
        if (db2 == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(noteImg.getCode());
        sb2.append("");
        return m163663i(sb2.toString(), db2) ? m163660E(noteImg, db2) : m163674w(noteImg, db2);
    }

    public C40302u(Context context) {
        super(context);
    }

    public boolean exist(String id2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM163654t = m163654t();
        String strM163655u = m163655u();
        String[] strArr = {id2};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM163654t, null, strM163655u, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM163654t, null, strM163655u, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: i */
    public boolean m163663i(String id2, SQLiteDatabase db2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        String strM163654t = m163654t();
        String strM163655u = m163655u();
        String[] strArr = {id2};
        if (!C0264s.m968a(db2)) {
            cursorQuery = db2.query(strM163654t, null, strM163655u, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(db2, strM163654t, null, strM163655u, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: m */
    public NoteImage m163666m(String id2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return null;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM163655u = m163655u();
        String[] strArr = {id2};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C40303v.f146801d, null, strM163655u, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C40303v.f146801d, null, strM163655u, strArr, null, null, null);
        }
        NoteImage noteImage = (NoteImage) get(cursorQuery, f146800c);
        if (noteImage != null && noteImage.getLocalFileTime() != 0 && !TextUtils.isEmpty(noteImage.getLocalPath())) {
            File file = new File(noteImage.getLocalPath());
            if (file.isFile() && file.lastModified() != noteImage.getLocalFileTime()) {
                m163656A(noteImage.getCode());
                return null;
            }
        }
        return noteImage;
    }

    /* renamed from: q */
    public NoteImage m163670q(String localPath, SQLiteDatabase db2) {
        Cursor cursorQuery;
        String[] strArr = {localPath, localPath};
        if (!C0264s.m968a(db2)) {
            cursorQuery = db2.query(C40303v.f146801d, null, "local_path =? or img_url =?", strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(db2, C40303v.f146801d, null, "local_path =? or img_url =?", strArr, null, null, null);
        }
        NoteImage noteImage = (NoteImage) get(cursorQuery, f146800c);
        if (noteImage != null && noteImage.getLocalFileTime() != 0 && !TextUtils.isEmpty(noteImage.getLocalPath())) {
            File file = new File(noteImage.getLocalPath());
            if (file.isFile() && file.lastModified() != noteImage.getLocalFileTime()) {
                m163656A(noteImage.getCode());
                return null;
            }
            return noteImage;
        }
        return noteImage;
    }
}
