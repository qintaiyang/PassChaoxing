package p807oa;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: oa.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38122a {

    /* renamed from: a */
    public final SpannableStringBuilder f140733a = new SpannableStringBuilder();

    /* renamed from: b */
    public final List<Integer> f140734b = new ArrayList();

    @NonNull
    /* renamed from: g */
    public static C38122a m156914g() {
        return new C38122a();
    }

    @NonNull
    /* renamed from: a */
    public C38122a m156915a(@Nullable String string) {
        return string != null ? m156916b(C38123b.m156923c(string).m156928c()) : this;
    }

    @NonNull
    /* renamed from: b */
    public C38122a m156916b(@Nullable C38123b spanString) {
        if (spanString != null) {
            this.f140733a.append((CharSequence) spanString.m156925b());
            Object[][] objArrM156924a = spanString.m156924a();
            if (objArrM156924a != null) {
                for (Object[] objArr : objArrM156924a) {
                    Object obj = objArr[0];
                    int iIntValue = ((Integer) objArr[1]).intValue();
                    if (obj != null) {
                        this.f140733a.setSpan(obj, this.f140733a.length() - spanString.m156925b().length(), this.f140733a.length(), iIntValue);
                    }
                }
            }
        }
        return this;
    }

    @NonNull
    /* renamed from: c */
    public SpannableString m156917c() {
        return new SpannableString(this.f140733a);
    }

    /* renamed from: d */
    public int m156918d(int index) {
        return this.f140734b.get(index).intValue();
    }

    /* renamed from: e */
    public int m156919e() {
        return this.f140733a.length();
    }

    /* renamed from: f */
    public int m156920f() {
        this.f140734b.add(Integer.valueOf(this.f140733a.length()));
        return this.f140734b.size() - 1;
    }

    @NonNull
    /* renamed from: h */
    public C38122a m156921h(@Nullable Object span, int start, int end) {
        return m156922i(span, 33, start, end);
    }

    @NonNull
    /* renamed from: i */
    public C38122a m156922i(@Nullable Object span, int flags, int start, int end) {
        if (span != null && start < this.f140733a.length() && end > 0 && end <= this.f140733a.length()) {
            this.f140733a.setSpan(span, start, end, flags);
        }
        return this;
    }
}
