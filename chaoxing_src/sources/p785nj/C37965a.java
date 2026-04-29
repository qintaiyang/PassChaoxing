package p785nj;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: nj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37965a {

    /* renamed from: a */
    public final SpannableStringBuilder f140328a = new SpannableStringBuilder();

    /* renamed from: b */
    public final List<Integer> f140329b = new ArrayList();

    @NonNull
    /* renamed from: g */
    public static C37965a m156414g() {
        return new C37965a();
    }

    @NonNull
    /* renamed from: a */
    public C37965a m156415a(@Nullable String string) {
        return string != null ? m156416b(C37966b.m156423c(string).m156428c()) : this;
    }

    @NonNull
    /* renamed from: b */
    public C37965a m156416b(@Nullable C37966b spanString) {
        if (spanString != null) {
            this.f140328a.append((CharSequence) spanString.m156425b());
            Object[][] objArrM156424a = spanString.m156424a();
            if (objArrM156424a != null) {
                for (Object[] objArr : objArrM156424a) {
                    Object obj = objArr[0];
                    int iIntValue = ((Integer) objArr[1]).intValue();
                    if (obj != null) {
                        this.f140328a.setSpan(obj, this.f140328a.length() - spanString.m156425b().length(), this.f140328a.length(), iIntValue);
                    }
                }
            }
        }
        return this;
    }

    @NonNull
    /* renamed from: c */
    public SpannableString m156417c() {
        return new SpannableString(this.f140328a);
    }

    /* renamed from: d */
    public int m156418d(int index) {
        return this.f140329b.get(index).intValue();
    }

    /* renamed from: e */
    public int m156419e() {
        return this.f140328a.length();
    }

    /* renamed from: f */
    public int m156420f() {
        this.f140329b.add(Integer.valueOf(this.f140328a.length()));
        return this.f140329b.size() - 1;
    }

    @NonNull
    /* renamed from: h */
    public C37965a m156421h(@Nullable Object span, int start, int end) {
        return m156422i(span, 33, start, end);
    }

    @NonNull
    /* renamed from: i */
    public C37965a m156422i(@Nullable Object span, int flags, int start, int end) {
        if (span != null && start < this.f140328a.length() && end > 0 && end <= this.f140328a.length()) {
            this.f140328a.setSpan(span, start, end, flags);
        }
        return this;
    }
}
