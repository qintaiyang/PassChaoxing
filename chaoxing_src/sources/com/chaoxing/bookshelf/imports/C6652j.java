package com.chaoxing.bookshelf.imports;

import android.content.Context;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.router.reader.bean.BookFormat;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.Comparator;
import p584ft.C33161u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.imports.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6652j extends MyAsyncTask<String, ImportFileInfo, Void> {

    /* renamed from: h */
    public Context f20657h;

    /* renamed from: i */
    public FileFilter f20658i;

    /* renamed from: j */
    public Comparator<File> f20659j;

    /* renamed from: k */
    public InterfaceC26057a f20660k;

    /* renamed from: l */
    public InterfaceC6834g f20661l;

    /* renamed from: m */
    public InterfaceC6831d f20662m;

    /* renamed from: n */
    public boolean f20663n = false;

    /* renamed from: A */
    public final void m24169A(File dirFile) {
        File[] fileArrListFiles = dirFile.listFiles(this.f20658i);
        if (fileArrListFiles == null) {
            return;
        }
        Comparator<File> comparator = this.f20659j;
        if (comparator != null) {
            Arrays.sort(fileArrListFiles, 0, fileArrListFiles.length, comparator);
        }
        for (File file : fileArrListFiles) {
            if (m106460k()) {
                return;
            }
            if (!m24183z(file.getAbsolutePath()) && !file.isHidden()) {
                ImportFileInfo importFileInfo = new ImportFileInfo(file.getAbsolutePath());
                if (file.isDirectory()) {
                    if (this.f20663n) {
                        m24169A(file);
                    } else {
                        File[] fileArrListFiles2 = file.listFiles(this.f20658i);
                        if (fileArrListFiles2 != null) {
                            importFileInfo.setChildCount(fileArrListFiles2.length);
                        }
                    }
                } else if ((this.f20658i instanceof C6644b) && m24182y(file)) {
                    importFileInfo.setImported(true);
                }
                m106464s(importFileInfo);
            }
        }
    }

    /* renamed from: D */
    public void m24172D(InterfaceC6831d bookDao) {
        this.f20662m = bookDao;
    }

    /* renamed from: E */
    public void m24173E(Comparator<File> comparator) {
        this.f20659j = comparator;
    }

    /* renamed from: F */
    public void m24174F(boolean isDFS) {
        this.f20663n = isDFS;
    }

    /* renamed from: G */
    public void m24175G(FileFilter filter) {
        this.f20658i = filter;
    }

    /* renamed from: H */
    public void m24176H(InterfaceC26057a listener) {
        this.f20660k = listener;
    }

    /* renamed from: I */
    public void m24177I(InterfaceC6834g shelfDao) {
        this.f20661l = shelfDao;
    }

    /* renamed from: v */
    public Comparator<File> m24179v() {
        return this.f20659j;
    }

    /* renamed from: w */
    public FileFilter m24180w() {
        return this.f20658i;
    }

    /* renamed from: x */
    public InterfaceC26057a m24181x() {
        return this.f20660k;
    }

    /* renamed from: y */
    public final boolean m24182y(File bookFile) {
        String name = bookFile.getName();
        try {
            if (name.toLowerCase().lastIndexOf(BookFormat.FORMAT_PDZX) <= -1 && name.toLowerCase().lastIndexOf(BookFormat.FORMAT_PDZ) <= -1) {
                return this.f20662m.existPath(bookFile.getAbsolutePath());
            }
            String strSubstring = name.toLowerCase().lastIndexOf(BookFormat.FORMAT_PDZX) > -1 ? name.substring(0, name.toLowerCase().lastIndexOf(BookFormat.FORMAT_PDZX)) : name.substring(0, name.toLowerCase().lastIndexOf(BookFormat.FORMAT_PDZ));
            return bookFile.getParentFile().equals(C33161u.m134736q(this.f20657h, strSubstring)) ? this.f20661l.isExist(strSubstring) : this.f20662m.existPath(bookFile.getAbsolutePath());
        } catch (NumberFormatException unused) {
            return this.f20662m.existPath(bookFile.getAbsolutePath());
        }
    }

    /* renamed from: z */
    public final boolean m24183z(String filePath) {
        return filePath.indexOf("ssreader/online_cache") > -1;
    }

    public C6652j(Context context) {
        this.f20657h = context.getApplicationContext();
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        if (this.f20660k != null && !m106460k()) {
            this.f20660k.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void mo889q(ImportFileInfo... values) {
        InterfaceC26057a interfaceC26057a;
        super.mo889q(values);
        if (values != null && values.length > 0 && (interfaceC26057a = this.f20660k) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM24178u = m24178u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM24178u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        InterfaceC26057a interfaceC26057a = this.f20660k;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: u */
    public Void m24178u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m24169A(new File(params[0]));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }
}
