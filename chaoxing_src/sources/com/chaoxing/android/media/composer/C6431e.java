package com.chaoxing.android.media.composer;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.media.composer.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6431e {

    /* renamed from: a */
    public static final String f19831a = "composer";

    /* renamed from: b */
    public static final C6430d f19832b = new C6430d();

    @Nullable
    /* renamed from: a */
    public static AbstractC6427a m23382a(@NonNull String tag) {
        if (tag == null) {
            return null;
        }
        Iterator<AbstractC6427a> it = f19832b.f19829a.iterator();
        while (it.hasNext()) {
            AbstractC6427a next = it.next();
            if (Objects.equals(next.m23372b(), tag)) {
                return next;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static ComposerManager m23383b(@NonNull Context context) {
        return new ComposerManager(context, context instanceof LifecycleOwner ? (LifecycleOwner) context : null, f19832b);
    }

    /* renamed from: c */
    public static ComposerManager m23384c(@NonNull AppCompatActivity activity) {
        return new ComposerManager(activity, activity, f19832b);
    }

    /* renamed from: d */
    public static ComposerManager m23385d(@NonNull Fragment fragment) {
        return new ComposerManager(fragment.requireContext(), fragment, f19832b);
    }
}
