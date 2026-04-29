package h70;

import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h70.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C33597e {
    /* renamed from: a */
    public static final /* synthetic */ <T extends Parcelable> Parcelable.Creator<T> m135895a() throws IllegalAccessException, IllegalArgumentException {
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        Object obj = Parcelable.class.getDeclaredField("CREATOR").get(null);
        Parcelable.Creator<T> creator = obj instanceof Parcelable.Creator ? (Parcelable.Creator) obj : null;
        if (creator != null) {
            return creator;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Could not access CREATOR field in class ");
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        sb2.append(C35661n0.m144339d(Parcelable.class).mo144418E());
        throw new IllegalArgumentException(sb2.toString());
    }
}
