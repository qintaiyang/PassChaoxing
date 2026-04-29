package p1073x4;

import androidx.annotation.Nullable;
import com.chaoxing.aicommon.provider.columns.MediaColumns;
import java.util.Arrays;
import p941s4.C39982d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41302b implements InterfaceC41304d {

    /* renamed from: a */
    public String[] f150024a;

    /* renamed from: b */
    public String[] f150025b;

    public C41302b(@Nullable String[] acceptFileExtensions, @Nullable String[] excludeFileExtensions) {
        String[] strArr;
        if (acceptFileExtensions != null) {
            strArr = (String[]) Arrays.copyOf(acceptFileExtensions, acceptFileExtensions.length);
        } else {
            strArr = null;
        }
        this.f150024a = strArr;
        this.f150025b = excludeFileExtensions != null ? (String[]) Arrays.copyOf(excludeFileExtensions, excludeFileExtensions.length) : null;
    }

    @Override // p1073x4.InterfaceC41304d
    /* renamed from: a */
    public boolean mo167090a(MediaColumns columns) {
        String strM162594c = C39982d.m162594c(columns.getDisplay_name());
        String[] strArr = this.f150024a;
        boolean z11 = false;
        if (strArr != null) {
            for (String str : strArr) {
                if (str.equalsIgnoreCase(strM162594c)) {
                    return true;
                }
            }
            return false;
        }
        String[] strArr2 = this.f150025b;
        if (strArr2 == null) {
            return true;
        }
        int length = strArr2.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            if (strArr2[i11].equalsIgnoreCase(strM162594c)) {
                z11 = true;
                break;
            }
            i11++;
        }
        return !z11;
    }
}
