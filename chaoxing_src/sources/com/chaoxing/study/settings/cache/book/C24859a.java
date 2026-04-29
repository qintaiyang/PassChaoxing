package com.chaoxing.study.settings.cache.book;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import at.C2804e;
import at.InterfaceC2800a;
import at.InterfaceC2801b;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.bookshelf.C6661n;
import com.chaoxing.bookshelf.dao.C6616f;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6833f;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6857d;
import ie.C33960f;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import p012ab.C0120c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.settings.cache.book.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24859a implements InterfaceC2801b {

    /* renamed from: a */
    public Context f94510a;

    /* renamed from: b */
    public Book f94511b;

    /* renamed from: c */
    public InterfaceC6831d f94512c;

    /* renamed from: d */
    public InterfaceC6834g f94513d;

    /* renamed from: e */
    public InterfaceC6833f f94514e;

    /* renamed from: f */
    public InterfaceC2800a f94515f;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    @Override // at.InterfaceC2801b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo2937a(@Nullable MutableLiveData<C2804e> progress) throws Throwable {
        long jM101643c;
        InterfaceC2800a interfaceC2800a;
        Book book = this.f94511b;
        C6857d.m25087g(book.getSsid());
        int i11 = book.book_source;
        if (i11 == 13) {
            Book book2 = this.f94512c.get(book.ssid, SqliteBookDao.BOOK_INFO_MAPPER);
            if (book2 != null) {
                C6660m.m24253m().m24268f(this.f94510a, book2);
            }
        } else {
            if (i11 != 12) {
                this.f94513d.updateCompletedFlag(book.getSsid(), 2);
                book.completed = 2;
                jM101643c = m101643c(book);
                this.f94513d.delete(book.ssid);
                this.f94514e.delete(book.ssid);
                C0120c.m598f(this.f94510a).m599a(book.ssid);
                ArrayList arrayList = new ArrayList();
                arrayList.add(C24861c.m101646a(this.f94510a, book));
                C6661n.m24289c().m24297j(this.f94510a, arrayList);
                interfaceC2800a = this.f94515f;
                if (interfaceC2800a != null) {
                    interfaceC2800a.mo2936a();
                }
                if (progress != null) {
                    progress.postValue(progress.getValue().m2939a(jM101643c));
                }
                return jM101643c;
            }
            Book book3 = this.f94512c.get(book.ssid, SqliteBookDao.BOOK_INFO_MAPPER);
            if (book3 != null) {
                C6660m.m24253m().m24267e(this.f94510a, book3);
            }
        }
        jM101643c = 0;
        this.f94513d.delete(book.ssid);
        this.f94514e.delete(book.ssid);
        C0120c.m598f(this.f94510a).m599a(book.ssid);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(C24861c.m101646a(this.f94510a, book));
        C6661n.m24289c().m24297j(this.f94510a, arrayList2);
        interfaceC2800a = this.f94515f;
        if (interfaceC2800a != null) {
        }
        if (progress != null) {
        }
        return jM101643c;
    }

    /* renamed from: b */
    public final long m101642b(File file) {
        long length = 0;
        if (file != null && file.exists()) {
            if (file.isFile()) {
                try {
                    if (file.delete()) {
                        return file.length();
                    }
                    return 0L;
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } else {
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.add(file);
                while (!arrayDeque.isEmpty()) {
                    File file2 = (File) arrayDeque.poll();
                    File[] fileArrListFiles = file2.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file3 : fileArrListFiles) {
                            try {
                                if (file3.delete()) {
                                    length += file3.length();
                                }
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        }
                    }
                    try {
                        file2.delete();
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                }
            }
        }
        return length;
    }

    /* renamed from: c */
    public final long m101643c(Book book) {
        File file = new File(C6606a.m24016a(this.f94510a).getDirectory(), book.getSsid());
        String bookPath = book.getBookPath();
        File file2 = !C33960f.m137127c(bookPath) ? new File(bookPath) : null;
        if (file.exists() || (file2 != null && file2.exists())) {
            return m101642b(file2) + m101642b(file);
        }
        return 0L;
    }

    /* renamed from: d */
    public void m101644d(InterfaceC2800a deletedCallback) {
        this.f94515f = deletedCallback;
    }

    public C24859a(Context context, Book book) {
        this.f94510a = context.getApplicationContext();
        this.f94511b = book;
        this.f94512c = new SqliteBookDao(context);
        this.f94513d = new SqliteShelfDao(context);
        this.f94514e = new C6616f(context);
    }
}
