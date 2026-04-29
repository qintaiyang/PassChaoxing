package p392x4;

import androidx.annotation.Nullable;
import com.chaoxing.aicommon.provider.columns.MediaColumns;
import java.util.Arrays;
import p342s4.C7182d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7752b implements InterfaceC7754d {

    /* renamed from: a */
    public String[] f23802a;

    /* renamed from: b */
    public String[] f23803b;

    public C7752b(@Nullable String[] acceptFileExtensions, @Nullable String[] excludeFileExtensions) {
        String[] strArr;
        if (acceptFileExtensions != null) {
            strArr = (String[]) Arrays.copyOf(acceptFileExtensions, acceptFileExtensions.length);
        } else {
            strArr = null;
        }
        this.f23802a = strArr;
        this.f23803b = excludeFileExtensions != null ? (String[]) Arrays.copyOf(excludeFileExtensions, excludeFileExtensions.length) : null;
    }

    @Override // p392x4.InterfaceC7754d
    /* renamed from: a */
    public boolean mo25378a(MediaColumns columns) {
        String strM24082c = C7182d.m24082c(columns.getDisplay_name());
        String[] strArr = this.f23802a;
        boolean z9 = false;
        if (strArr != null) {
            for (String str : strArr) {
                if (str.equalsIgnoreCase(strM24082c)) {
                    return true;
                }
            }
            return false;
        }
        String[] strArr2 = this.f23803b;
        if (strArr2 == null) {
            return true;
        }
        int length = strArr2.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                break;
            }
            if (strArr2[i9].equalsIgnoreCase(strM24082c)) {
                z9 = true;
                break;
            }
            i9++;
        }
        return !z9;
    }
}
