package com.chaoxing.mobile.note;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.common.C10880b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17300b extends C10880b {

    /* renamed from: b */
    public ArrayList<c> f61844b;

    /* renamed from: c */
    public AttachmentViewLayout f61845c;

    /* renamed from: d */
    public boolean f61846d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.b$a */
    public class a implements AttachmentViewLayout.InterfaceC8394i {

        /* renamed from: a */
        public final /* synthetic */ d f61847a;

        public a(final d val$dataChangedListener) {
            this.f61847a = val$dataChangedListener;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8394i
        /* renamed from: a */
        public void mo31955a(Attachment attachment) {
            Iterator it = C17300b.this.f61844b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                c cVar = (c) it.next();
                if (cVar.f61849a.equals(attachment)) {
                    C17300b.this.f61844b.remove(cVar);
                    C17300b.this.m66998l(true);
                    break;
                }
            }
            C17300b.this.m66999m(this.f61847a);
            d dVar = this.f61847a;
            if (dVar != null) {
                dVar.mo67001a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.b$b */
    public interface b<T> {
        /* renamed from: a */
        Class<T> mo51565a();

        /* renamed from: b */
        List<Attachment> mo51566b(T t11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.b$c */
    public class c<T> {

        /* renamed from: a */
        public Attachment f61849a;

        /* renamed from: b */
        public T f61850b;

        /* renamed from: c */
        public int f61851c = 0;

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.b$d */
    public interface d {
        /* renamed from: a */
        void mo67001a();
    }

    /* renamed from: b */
    public <T extends Parcelable> void m66988b(T t11, b<T> attachmentConvert) {
        if (t11 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(t11);
        m66989c(arrayList, attachmentConvert);
    }

    /* renamed from: c */
    public <T extends Parcelable> void m66989c(List<T> list, b<T> attachmentConvert) {
        T next;
        List<Attachment> listMo51566b;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext() && (listMo51566b = attachmentConvert.mo51566b((next = it.next()))) != null) {
            for (Attachment attachment : listMo51566b) {
                c cVarM66992f = m66992f(attachment);
                if (cVarM66992f == null) {
                    c cVar = new c();
                    cVar.f61849a = attachment;
                    cVar.f61850b = next;
                    this.f61844b.add(cVar);
                    this.f61846d = true;
                } else {
                    cVarM66992f.f61849a = attachment;
                    cVarM66992f.f61850b = next;
                    cVarM66992f.f61851c = 0;
                }
            }
        }
    }

    /* renamed from: d */
    public void m66990d() {
        this.f61844b.clear();
    }

    /* renamed from: e */
    public ArrayList<Attachment> m66991e() {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        if (!this.f61844b.isEmpty()) {
            Iterator<c> it = this.f61844b.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f61849a);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public <T extends Parcelable> ArrayList<T> m66993g(Class<T> cls, int i11) {
        ContentItems contentItems = (ArrayList<T>) new ArrayList();
        Iterator<c> it = this.f61844b.iterator();
        while (it.hasNext()) {
            c next = it.next();
            T t11 = next.f61850b;
            if (t11 != 0 && cls.isAssignableFrom(t11.getClass()) && next.f61849a.getAttachmentType() == i11) {
                contentItems.add((Parcelable) next.f61850b);
            }
        }
        return contentItems;
    }

    /* renamed from: h */
    public ArrayList<Parcelable> m66994h() {
        ArrayList<Parcelable> arrayList = new ArrayList<>();
        Iterator<c> it = this.f61844b.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f61850b != 0 && (next.f61849a.getAttachmentType() == 2 || next.f61849a.getAttachmentType() == 10)) {
                arrayList.add((Parcelable) next.f61850b);
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public boolean m66995i() {
        return this.f61846d;
    }

    /* renamed from: j */
    public boolean m66996j() {
        return this.f61844b.isEmpty();
    }

    /* renamed from: k */
    public void m66997k(AttachmentViewLayout attachmentViewLayout) {
        this.f61845c = attachmentViewLayout;
    }

    /* renamed from: l */
    public void m66998l(boolean changed) {
        this.f61846d = changed;
    }

    /* renamed from: m */
    public void m66999m(final d dataChangedListener) {
        ArrayList<c> arrayList;
        if (this.f61845c == null || (arrayList = this.f61844b) == null || arrayList.isEmpty()) {
            return;
        }
        this.f61845c.setAttachmentList(m66991e());
        this.f61845c.setOnItemRemovedListener(new a(dataChangedListener));
    }

    /* renamed from: n */
    public <T extends Parcelable> void m67000n(List<T> list, b<T> attachmentConvert) {
        if (list == null) {
            return;
        }
        Iterator<c> it = this.f61844b.iterator();
        while (it.hasNext()) {
            c next = it.next();
            T t11 = next.f61850b;
            if (t11 != 0 && t11.getClass() == attachmentConvert.mo51565a()) {
                next.f61851c = 1;
            }
        }
        for (T t12 : list) {
            List<Attachment> listMo51566b = attachmentConvert.mo51566b(t12);
            if (listMo51566b == null) {
                return;
            }
            for (Attachment attachment : listMo51566b) {
                c cVarM66992f = m66992f(attachment);
                if (cVarM66992f == null) {
                    c cVar = new c();
                    cVar.f61849a = attachment;
                    cVar.f61850b = t12;
                    this.f61844b.add(cVar);
                    this.f61846d = true;
                } else {
                    cVarM66992f.f61849a = attachment;
                    cVarM66992f.f61850b = t12;
                    cVarM66992f.f61851c = 0;
                }
            }
        }
        for (int size = this.f61844b.size() - 1; size >= 0; size--) {
            if (this.f61844b.get(size).f61851c == 1) {
                this.f61844b.remove(size);
                this.f61846d = true;
            }
        }
    }

    public C17300b(Context mContext) {
        super(mContext);
        this.f61844b = new ArrayList<>();
        this.f61846d = false;
    }

    /* renamed from: f */
    public <T extends Parcelable> c m66992f(Attachment attachment) {
        String strM31746a = C8280a.m31746a(attachment);
        if (TextUtils.isEmpty(strM31746a)) {
            return null;
        }
        for (int i11 = 0; i11 < this.f61844b.size(); i11++) {
            c cVar = this.f61844b.get(i11);
            if (cVar.f61849a.getAttachmentType() == attachment.getAttachmentType() && (TextUtils.equals(strM31746a, C8280a.m31746a(cVar.f61849a)) || (attachment.getAttachmentType() == 26 && TextUtils.isEmpty(C8280a.m31746a(attachment)) && TextUtils.equals(attachment.getAtt_voice().getLocal_Path(), cVar.f61849a.getAtt_voice().getLocal_Path())))) {
                return cVar;
            }
        }
        return null;
    }
}
