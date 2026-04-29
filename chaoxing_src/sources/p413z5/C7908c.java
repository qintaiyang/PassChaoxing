package p413z5;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7908c implements Comparable<C7908c> {

    /* renamed from: a */
    public String f24699a;

    /* renamed from: b */
    public long f24700b;

    /* renamed from: c */
    public int f24701c;

    /* renamed from: d */
    public int f24702d;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C7908c o9) {
        return (int) (this.f24700b - o9.f24700b);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7908c) {
            return TextUtils.equals(((C7908c) obj).f24699a, this.f24699a);
        }
        return false;
    }

    public C7908c(String msgId, long msgTime) {
        this.f24699a = msgId;
        this.f24700b = msgTime;
    }
}
