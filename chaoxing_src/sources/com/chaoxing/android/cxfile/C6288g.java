package com.chaoxing.android.cxfile;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import androidx.annotation.NonNull;
import androidx.documentfile.provider.DocumentFile;
import androidx.lifecycle.LiveData;
import com.chaoxing.android.cxfile.C6288g;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.mediastore.Media;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33906l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxfile.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6288g implements InterfaceC6237a<CxFile> {

    /* renamed from: a */
    public final Context f19355a;

    /* renamed from: b */
    public final Uri f19356b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.g$a */
    public class a extends LiveData<CxFile> {

        /* renamed from: a */
        public final AtomicBoolean f19357a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f19357a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: com.chaoxing.android.cxfile.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6288g.a aVar = this.f19190a;
                        aVar.postValue(C6288g.this.create());
                    }
                }).start();
            }
        }
    }

    /* renamed from: b */
    public InterfaceC6237a<LiveData<CxFile>> m22756b() {
        return new InterfaceC6237a() { // from class: com.chaoxing.android.cxfile.e
            @Override // com.chaoxing.android.cxfile.InterfaceC6237a
            public final Object create() {
                return C6288g.m22755a(this.f19189a);
            }
        };
    }

    @Override // com.chaoxing.android.cxfile.InterfaceC6237a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public CxFile create() {
        Media mediaM137045c;
        if (C6289h.m22764f(this.f19356b)) {
            String path = this.f19356b.getPath();
            if (path != null) {
                return CxFile.fromFile(new File(path));
            }
        } else if (DocumentFile.isDocumentUri(this.f19355a, this.f19356b)) {
            DocumentFile documentFileFromSingleUri = (Build.VERSION.SDK_INT < 24 || !DocumentsContract.isTreeUri(this.f19356b)) ? DocumentFile.isDocumentUri(this.f19355a, this.f19356b) ? DocumentFile.fromSingleUri(this.f19355a, this.f19356b) : null : DocumentFile.fromTreeUri(this.f19355a, this.f19356b);
            if (documentFileFromSingleUri != null) {
                return CxFile.fromFile(documentFileFromSingleUri);
            }
        } else if (C6289h.m22766h(this.f19356b) && (mediaM137045c = C33906l.m136994h(this.f19355a).m137000f(this.f19356b).execute()) != null) {
            return new CxFile.C6229b(mediaM137045c.toUri()).m22552l(mediaM137045c.getDisplayName()).m22549i(mediaM137045c.getDateModified()).m22550j(mediaM137045c.getSize()).m22548h(false).m22551k(mediaM137045c.getMimeType()).m22547g();
        }
        return null;
    }

    public C6288g(@NonNull Context context, @NonNull Uri uri) {
        this.f19355a = context;
        this.f19356b = uri;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m22755a(C6288g c6288g) {
        c6288g.getClass();
        return c6288g.new a();
    }
}
