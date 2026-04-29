package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import p1140z.C41807l;
import p1140z.InterfaceC41798c;
import p531e0.InterfaceC32672c;
import p641i0.C33735f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MergePaths implements InterfaceC32672c {

    /* renamed from: a */
    public final String f7058a;

    /* renamed from: b */
    public final MergePathsMode f7059b;

    /* renamed from: c */
    public final boolean f7060c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MergePathsMode {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static MergePathsMode forId(int i11) {
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    /* renamed from: b */
    public MergePathsMode m9412b() {
        return this.f7059b;
    }

    /* renamed from: c */
    public String m9413c() {
        return this.f7058a;
    }

    /* renamed from: d */
    public boolean m9414d() {
        return this.f7060c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f7059b + '}';
    }

    public MergePaths(String str, MergePathsMode mergePathsMode, boolean z11) {
        this.f7058a = str;
        this.f7059b = mergePathsMode;
        this.f7060c = z11;
    }

    @Override // p531e0.InterfaceC32672c
    @Nullable
    /* renamed from: a */
    public InterfaceC41798c mo9411a(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a) {
        if (!lottieDrawable.m9277H()) {
            C33735f.m136628e("Animation contains merge paths but they are disabled.");
            return null;
        }
        return new C41807l(this);
    }
}
