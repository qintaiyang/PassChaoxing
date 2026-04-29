package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.note.C17358m;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.manager.C17372n;
import com.chaoxing.mobile.note.manager.C17373o;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26119y;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.g3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8720g3 {

    /* renamed from: c */
    public static ArrayList<C17358m> f28847c = new ArrayList<>();

    /* renamed from: d */
    public static C8720g3 f28848d;

    /* renamed from: a */
    public Context f28849a;

    /* renamed from: b */
    public Set<b> f28850b = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g3$a */
    public class a implements C17372n.d {

        /* renamed from: a */
        public final /* synthetic */ C17358m f28851a;

        public a(final C17358m val$uploadImage) {
            this.f28851a = val$uploadImage;
        }

        @Override // com.chaoxing.mobile.note.manager.C17372n.d
        /* renamed from: a */
        public void mo33433a(TData<C17358m> result) {
            if (C26119y.m106919e0(C8720g3.this.f28849a)) {
                return;
            }
            C8720g3.f28847c.remove(this.f28851a);
            if (result == null) {
                for (b bVar : C8720g3.this.f28850b) {
                    if (bVar != null) {
                        bVar.mo33437d(this.f28851a);
                    }
                }
                return;
            }
            int result2 = result.getResult();
            if (result2 == 1) {
                C17373o.m67576n(C8720g3.this.f28849a).m67579j(this.f28851a.m67445a(), null);
                for (b bVar2 : C8720g3.this.f28850b) {
                    if (bVar2 != null) {
                        bVar2.mo33436c(this.f28851a);
                    }
                }
                return;
            }
            if (result2 == 0) {
                for (b bVar3 : C8720g3.this.f28850b) {
                    if (bVar3 != null) {
                        bVar3.mo33437d(this.f28851a);
                    }
                }
                return;
            }
            if (result2 == 2) {
                for (b bVar4 : C8720g3.this.f28850b) {
                    if (bVar4 != null) {
                        bVar4.mo33435b(this.f28851a);
                    }
                }
            }
        }

        @Override // com.chaoxing.mobile.note.manager.C17372n.d
        public void onProgress(long upload, long total) {
            long j11;
            long j12;
            for (b bVar : C8720g3.this.f28850b) {
                if (bVar != null) {
                    j11 = upload;
                    j12 = total;
                    bVar.mo33434a(this.f28851a, j11, j12);
                } else {
                    j11 = upload;
                    j12 = total;
                }
                upload = j11;
                total = j12;
            }
        }

        @Override // com.chaoxing.mobile.note.manager.C17372n.d
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g3$b */
    public interface b {
        /* renamed from: a */
        void mo33434a(C17358m noteImage, long upload, long total);

        /* renamed from: b */
        void mo33435b(C17358m noteImage);

        /* renamed from: c */
        void mo33436c(C17358m noteImage);

        /* renamed from: d */
        void mo33437d(C17358m noteImage);

        /* renamed from: e */
        void mo33438e(C17358m noteImage);

        /* renamed from: f */
        void mo33439f(C17358m noteImage);
    }

    /* renamed from: g */
    public boolean m33429g(C17358m noteUploadImage) {
        if (noteUploadImage == null || noteUploadImage.m67446b() == null) {
            return false;
        }
        Iterator<C17358m> it = f28847c.iterator();
        while (it.hasNext()) {
            C17358m next = it.next();
            if (TextUtils.equals(next.m67446b().getLocalPath(), noteUploadImage.m67446b().getLocalPath()) && TextUtils.equals(next.f62155a, noteUploadImage.f62155a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public boolean m33430h(C17358m noteUploadImage) {
        if (noteUploadImage == null || noteUploadImage.m67446b() == null) {
            return false;
        }
        Iterator<C17358m> it = f28847c.iterator();
        while (it.hasNext()) {
            C17358m next = it.next();
            if (TextUtils.equals(next.f62155a, noteUploadImage.f62155a) && TextUtils.equals(next.m67446b().getLocalPath(), noteUploadImage.m67446b().getLocalPath())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static void m33424c(C17358m noteUploadImage) {
        if (noteUploadImage == null || noteUploadImage.m67446b() == null) {
            return;
        }
        Iterator<C17358m> it = f28847c.iterator();
        while (it.hasNext()) {
            C17358m next = it.next();
            if (TextUtils.equals(next.m67446b().getLocalPath(), noteUploadImage.m67446b().getLocalPath()) && TextUtils.equals(next.f62155a, noteUploadImage.f62155a)) {
                return;
            }
        }
        f28847c.add(noteUploadImage);
    }

    /* renamed from: f */
    public static synchronized C8720g3 m33425f(Context context) {
        try {
            if (f28848d == null) {
                f28848d = new C8720g3(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28848d;
    }

    /* renamed from: i */
    public static void m33426i(C17358m noteUploadImage) {
        if (noteUploadImage == null || noteUploadImage.m67446b() == null) {
            return;
        }
        Iterator<C17358m> it = f28847c.iterator();
        while (it.hasNext()) {
            C17358m next = it.next();
            if (TextUtils.equals(next.m67446b().getLocalPath(), noteUploadImage.m67446b().getLocalPath()) && TextUtils.equals(next.f62155a, noteUploadImage.f62155a)) {
                f28847c.remove(noteUploadImage);
                return;
            }
        }
    }

    /* renamed from: e */
    public void m33428e(b listener) {
        this.f28850b.add(listener);
    }

    /* renamed from: j */
    public void m33431j(b listener) {
        this.f28850b.remove(listener);
    }

    /* renamed from: k */
    public void m33432k(ArrayList<C17358m> uploadImages) {
        if (uploadImages == null || uploadImages.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < uploadImages.size(); i11++) {
            C17358m c17358m = uploadImages.get(i11);
            if (c17358m != null) {
                NoteImage noteImageM67446b = c17358m.m67446b();
                if (TextUtils.isEmpty(noteImageM67446b.getImgUrl())) {
                    if (new File(noteImageM67446b.getLocalPath()).exists()) {
                        for (b bVar : this.f28850b) {
                            if (bVar != null) {
                                bVar.mo33438e(c17358m);
                            }
                        }
                        new C17372n(c17358m, this.f28849a).m67564e(new a(c17358m));
                    } else {
                        f28847c.remove(c17358m);
                        for (b bVar2 : this.f28850b) {
                            if (bVar2 != null) {
                                bVar2.mo33439f(c17358m);
                            }
                        }
                    }
                }
            }
        }
    }

    public C8720g3(Context mContext) {
        this.f28849a = mContext;
    }

    /* renamed from: d */
    public void m33427d(C17358m noteUploadImage) {
        if (noteUploadImage.m67446b() != null && TextUtils.isEmpty(noteUploadImage.m67446b().getImgUrl())) {
            Iterator<C17358m> it = f28847c.iterator();
            while (it.hasNext()) {
                C17358m next = it.next();
                if (TextUtils.equals(noteUploadImage.m67446b().getLocalPath(), next.m67446b().getLocalPath()) && TextUtils.equals(noteUploadImage.f62155a, next.f62155a)) {
                    return;
                }
            }
            f28847c.add(noteUploadImage);
            ArrayList<C17358m> arrayList = new ArrayList<>();
            arrayList.add(noteUploadImage);
            m33432k(arrayList);
        }
    }
}
