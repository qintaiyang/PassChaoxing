package p650i9;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33906l {

    /* renamed from: a */
    public final Context f129305a;

    /* renamed from: h */
    public static C33906l m136994h(@NonNull Context context) {
        return new C33906l(context);
    }

    /* renamed from: a */
    public C33907l0 m136995a(@NonNull Uri uri) {
        return new C33907l0(this.f129305a, uri);
    }

    /* renamed from: b */
    public C33902j m136996b(@NonNull Bitmap bitmap) {
        return new C33902j(this.f129305a, bitmap);
    }

    /* renamed from: c */
    public C33909m0 m136997c(@NonNull Uri uri) {
        return new C33909m0(this.f129305a, uri);
    }

    /* renamed from: d */
    public C33909m0 m136998d(@NonNull File file) {
        return new C33909m0(this.f129305a, Uri.fromFile(file));
    }

    /* renamed from: e */
    public C33911n0 m136999e() {
        return new C33911n0(this.f129305a);
    }

    /* renamed from: f */
    public C33927v0 m137000f(@NonNull Uri uri) {
        return new C33927v0(this.f129305a, uri);
    }

    /* renamed from: g */
    public C33917q0 m137001g(@NonNull Uri uri, @NonNull ContentValues contentValues) {
        return new C33917q0(this.f129305a, uri, contentValues);
    }

    public C33906l(Context context) {
        this.f129305a = context.getApplicationContext();
    }
}
