package com.liulishuo.okdownload;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC28852e {
    /* renamed from: c */
    void mo114863c(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @Nullable ResumeFailedCause resumeFailedCause);

    /* renamed from: g */
    void mo114867g(@NonNull C28854g c28854g, @NonNull C32918c c32918c);

    void taskEnd(C28854g c28854g, EndCause endCause, @Nullable Exception exc);

    void taskStart(C28854g c28854g);
}
