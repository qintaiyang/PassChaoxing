package p559ez;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ez.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32925j {

    /* renamed from: a */
    @NonNull
    public final HashMap<String, Integer> f126870a;

    /* renamed from: b */
    @NonNull
    public final SparseArray<String> f126871b;

    public C32925j() {
        this(new HashMap(), new SparseArray());
    }

    public C32925j(@NonNull HashMap<String, Integer> map, @NonNull SparseArray<String> sparseArray) {
        this.f126870a = map;
        this.f126871b = sparseArray;
    }

    /* renamed from: b */
    public String m133918b(@NonNull C28854g c28854g) {
        return c28854g.mo115046h() + c28854g.m115276O() + c28854g.mo115042b();
    }

    @Nullable
    /* renamed from: c */
    public Integer m133919c(@NonNull C28854g c28854g) {
        Integer num = this.f126870a.get(m133918b(c28854g));
        if (num != null) {
            return num;
        }
        return null;
    }

    /* renamed from: d */
    public void m133920d(int i11) {
        String str = this.f126871b.get(i11);
        if (str != null) {
            this.f126870a.remove(str);
            this.f126871b.remove(i11);
        }
    }

    /* renamed from: a */
    public void m133917a(@NonNull C28854g c28854g, int i11) {
        String strM133918b = m133918b(c28854g);
        this.f126870a.put(strM133918b, Integer.valueOf(i11));
        this.f126871b.put(i11, strM133918b);
    }
}
