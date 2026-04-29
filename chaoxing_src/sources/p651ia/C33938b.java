package p651ia;

import androidx.annotation.Nullable;
import com.chaoxing.android.provider.columns.MediaColumns;
import java.util.Arrays;
import p878q9.C39260c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ia.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33938b implements InterfaceC33940d {

    /* renamed from: a */
    public String[] f129385a;

    /* renamed from: b */
    public String[] f129386b;

    public C33938b(@Nullable String[] acceptFileExtensions, @Nullable String[] excludeFileExtensions) {
        String[] strArr;
        if (acceptFileExtensions != null) {
            strArr = (String[]) Arrays.copyOf(acceptFileExtensions, acceptFileExtensions.length);
        } else {
            strArr = null;
        }
        this.f129385a = strArr;
        this.f129386b = excludeFileExtensions != null ? (String[]) Arrays.copyOf(excludeFileExtensions, excludeFileExtensions.length) : null;
    }

    @Override // p651ia.InterfaceC33940d
    /* renamed from: a */
    public boolean mo41023a(MediaColumns columns) {
        String strM159710c = C39260c.m159710c(columns.getDisplay_name());
        String[] strArr = this.f129385a;
        boolean z11 = false;
        if (strArr != null) {
            for (String str : strArr) {
                if (str.equalsIgnoreCase(strM159710c)) {
                    return true;
                }
            }
            return false;
        }
        String[] strArr2 = this.f129386b;
        if (strArr2 == null) {
            return true;
        }
        int length = strArr2.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            if (strArr2[i11].equalsIgnoreCase(strM159710c)) {
                z11 = true;
                break;
            }
            i11++;
        }
        return !z11;
    }
}
