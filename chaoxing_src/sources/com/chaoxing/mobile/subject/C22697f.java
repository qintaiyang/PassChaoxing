package com.chaoxing.mobile.subject;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ax.C2815a;
import com.chaoxing.mobile.subject.audioplayer.SubjectAudioProfile;
import java.util.List;
import p678j9.C35095f;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.subject.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22697f {

    /* renamed from: a */
    public final Handler f83834a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final String f83835b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.f$a */
    public class a extends C2815a<List<SubjectAudioProfile>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.f$b */
    public interface b {
        /* renamed from: a */
        void mo90930a(@Nullable String message, @Nullable Throwable tr2);

        /* renamed from: b */
        void mo90931b(@NonNull String playerId, @NonNull List<SubjectAudioProfile> playlist);
    }

    /* renamed from: d */
    public void m90951d(@NonNull final String playlistUrl, @NonNull final b callback) {
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.subject.c
            @Override // java.lang.Runnable
            public final void run() {
                C22697f.m90949b(this.f83826a, playlistUrl, callback);
            }
        }).start();
    }

    public C22697f(@NonNull String playerId) {
        this.f83835b = playerId;
    }

    /* renamed from: b */
    public static /* synthetic */ void m90949b(final C22697f c22697f, String str, final b bVar) {
        c22697f.getClass();
        try {
            final List list = (List) C40262a.m163449b(C35095f.m139230l(str).m139277n().m139179k(), c22697f.new a().m2969g());
            if (list != null && !list.isEmpty()) {
                c22697f.f83834a.post(new Runnable() { // from class: com.chaoxing.mobile.subject.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.mo90931b(this.f83829a.f83835b, list);
                    }
                });
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            c22697f.f83834a.post(new Runnable() { // from class: com.chaoxing.mobile.subject.e
                @Override // java.lang.Runnable
                public final void run() {
                    bVar.mo90930a("获取音频列表失败", e11);
                }
            });
        }
    }
}
