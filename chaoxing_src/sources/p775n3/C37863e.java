package p775n3;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.C5418a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37863e {

    /* renamed from: f */
    public static final String f139818f = "ThumbStreamOpener";

    /* renamed from: g */
    public static final C37859a f139819g = new C37859a();

    /* renamed from: a */
    public final C37859a f139820a;

    /* renamed from: b */
    public final InterfaceC37862d f139821b;

    /* renamed from: c */
    public final InterfaceC5444b f139822c;

    /* renamed from: d */
    public final ContentResolver f139823d;

    /* renamed from: e */
    public final List<ImageHeaderParser> f139824e;

    public C37863e(List<ImageHeaderParser> list, InterfaceC37862d interfaceC37862d, InterfaceC5444b interfaceC5444b, ContentResolver contentResolver) {
        this(list, f139819g, interfaceC37862d, interfaceC5444b, contentResolver);
    }

    public C37863e(List<ImageHeaderParser> list, C37859a c37859a, InterfaceC37862d interfaceC37862d, InterfaceC5444b interfaceC5444b, ContentResolver contentResolver) {
        this.f139820a = c37859a;
        this.f139821b = interfaceC37862d;
        this.f139822c = interfaceC5444b;
        this.f139823d = contentResolver;
        this.f139824e = list;
    }

    /* renamed from: a */
    public int m155826a(Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.f139823d.openInputStream(uri);
                int iM17612b = C5418a.m17612b(this.f139824e, inputStreamOpenInputStream, this.f139822c);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return iM17612b;
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th2;
            }
        } catch (IOException | NullPointerException e11) {
            if (Log.isLoggable(f139818f, 3)) {
                Log.d(f139818f, "Failed to open uri: " + uri, e11);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                inputStreamOpenInputStream.close();
                return -1;
            } catch (IOException unused3) {
                return -1;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x001c: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:28), block:B:11:0x001c */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    @Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m155827b(@NonNull Uri uri) throws Throwable {
        Cursor cursorMo155825a;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            try {
                cursorMo155825a = this.f139821b.mo155825a(uri);
                if (cursorMo155825a != null) {
                    try {
                        if (cursorMo155825a.moveToFirst()) {
                            String string = cursorMo155825a.getString(0);
                            cursorMo155825a.close();
                            return string;
                        }
                    } catch (SecurityException e11) {
                        e = e11;
                        if (Log.isLoggable(f139818f, 3)) {
                            Log.d(f139818f, "Failed to query for thumbnail for Uri: " + uri, e);
                        }
                        if (cursorMo155825a != null) {
                            cursorMo155825a.close();
                        }
                        return null;
                    }
                }
                if (cursorMo155825a != null) {
                    cursorMo155825a.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SecurityException e12) {
            e = e12;
            cursorMo155825a = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    /* renamed from: c */
    public final boolean m155828c(File file) {
        return this.f139820a.m155813a(file) && 0 < this.f139820a.m155815c(file);
    }

    /* renamed from: d */
    public InputStream m155829d(Uri uri) throws Throwable {
        String strM155827b = m155827b(uri);
        if (TextUtils.isEmpty(strM155827b)) {
            return null;
        }
        File fileM155814b = this.f139820a.m155814b(strM155827b);
        if (!m155828c(fileM155814b)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileM155814b);
        try {
            return this.f139823d.openInputStream(uriFromFile);
        } catch (NullPointerException e11) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e11));
        }
    }
}
