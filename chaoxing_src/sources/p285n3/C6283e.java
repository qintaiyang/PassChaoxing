package p285n3;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.C4892a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6283e {

    /* renamed from: f */
    public static final String f19346f = "ThumbStreamOpener";

    /* renamed from: g */
    public static final C6279a f19347g = new C6279a();

    /* renamed from: a */
    public final C6279a f19348a;

    /* renamed from: b */
    public final InterfaceC6282d f19349b;

    /* renamed from: c */
    public final InterfaceC4918b f19350c;

    /* renamed from: d */
    public final ContentResolver f19351d;

    /* renamed from: e */
    public final List<ImageHeaderParser> f19352e;

    public C6283e(List<ImageHeaderParser> list, InterfaceC6282d interfaceC6282d, InterfaceC4918b interfaceC4918b, ContentResolver contentResolver) {
        this(list, f19347g, interfaceC6282d, interfaceC4918b, contentResolver);
    }

    public C6283e(List<ImageHeaderParser> list, C6279a c6279a, InterfaceC6282d interfaceC6282d, InterfaceC4918b interfaceC4918b, ContentResolver contentResolver) {
        this.f19348a = c6279a;
        this.f19349b = interfaceC6282d;
        this.f19350c = interfaceC4918b;
        this.f19351d = contentResolver;
        this.f19352e = list;
    }

    /* renamed from: a */
    public int m20984a(Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.f19351d.openInputStream(uri);
                int iM14342b = C4892a.m14342b(this.f19352e, inputStreamOpenInputStream, this.f19350c);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return iM14342b;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (IOException | NullPointerException e10) {
            if (Log.isLoggable(f19346f, 3)) {
                Log.d(f19346f, "Failed to open uri: " + uri, e10);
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
    public final String m20985b(@NonNull Uri uri) throws Throwable {
        Cursor cursorMo20983a;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            try {
                cursorMo20983a = this.f19349b.mo20983a(uri);
                if (cursorMo20983a != null) {
                    try {
                        if (cursorMo20983a.moveToFirst()) {
                            String string = cursorMo20983a.getString(0);
                            cursorMo20983a.close();
                            return string;
                        }
                    } catch (SecurityException e10) {
                        e = e10;
                        if (Log.isLoggable(f19346f, 3)) {
                            Log.d(f19346f, "Failed to query for thumbnail for Uri: " + uri, e);
                        }
                        if (cursorMo20983a != null) {
                            cursorMo20983a.close();
                        }
                        return null;
                    }
                }
                if (cursorMo20983a != null) {
                    cursorMo20983a.close();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SecurityException e11) {
            e = e11;
            cursorMo20983a = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    /* renamed from: c */
    public final boolean m20986c(File file) {
        return this.f19348a.m20971a(file) && 0 < this.f19348a.m20973c(file);
    }

    /* renamed from: d */
    public InputStream m20987d(Uri uri) throws Throwable {
        String strM20985b = m20985b(uri);
        if (TextUtils.isEmpty(strM20985b)) {
            return null;
        }
        File fileM20972b = this.f19348a.m20972b(strM20985b);
        if (!m20986c(fileM20972b)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileM20972b);
        try {
            return this.f19351d.openInputStream(uriFromFile);
        } catch (NullPointerException e10) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e10));
        }
    }
}
