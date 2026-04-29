package p1146z5;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41876c implements Comparable<C41876c> {

    /* renamed from: a */
    public String f151976a;

    /* renamed from: b */
    public long f151977b;

    /* renamed from: c */
    public int f151978c;

    /* renamed from: d */
    public int f151979d;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C41876c o11) {
        return (int) (this.f151977b - o11.f151977b);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C41876c) {
            return TextUtils.equals(((C41876c) obj).f151976a, this.f151976a);
        }
        return false;
    }

    public C41876c(String msgId, long msgTime) {
        this.f151976a = msgId;
        this.f151977b = msgTime;
    }
}
