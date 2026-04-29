package com.liulishuo.okdownload;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.List;
import java.util.Map;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC28851d {
    void connectEnd(@NonNull C28854g c28854g, @IntRange(from = 0) int i11, int i12, @NonNull Map<String, List<String>> map);

    void connectStart(@NonNull C28854g c28854g, @IntRange(from = 0) int i11, @NonNull Map<String, List<String>> map);

    void connectTrialEnd(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map);

    void connectTrialStart(@NonNull C28854g c28854g, @NonNull Map<String, List<String>> map);

    void downloadFromBeginning(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull ResumeFailedCause resumeFailedCause);

    void downloadFromBreakpoint(@NonNull C28854g c28854g, @NonNull C32918c c32918c);

    void fetchEnd(@NonNull C28854g c28854g, @IntRange(from = 0) int i11, @IntRange(from = 0) long j11);

    void fetchProgress(@NonNull C28854g c28854g, @IntRange(from = 0) int i11, @IntRange(from = 0) long j11);

    void fetchStart(@NonNull C28854g c28854g, @IntRange(from = 0) int i11, @IntRange(from = 0) long j11);

    void taskEnd(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc);

    void taskStart(@NonNull C28854g c28854g);
}
