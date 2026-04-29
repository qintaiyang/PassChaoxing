package com.chaoxing.android.media.audioplayer;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import ba.C2934b;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.media.audioplayer.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6371h {

    /* renamed from: e */
    public static final String f19635e = "DataSourceCallHandler";

    /* renamed from: b */
    public final C6425y f19637b;

    /* renamed from: c */
    public final InterfaceC6366c f19638c;

    /* renamed from: a */
    public final Handler f19636a = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public final AtomicInteger f19639d = new AtomicInteger(0);

    /* renamed from: a */
    public static /* synthetic */ void m23162a(C6371h c6371h, Uri uri) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (c6371h.f19639d.compareAndSet(1, 0)) {
            if (uri != null) {
                if (c6371h.f19637b.m23342D()) {
                    c6371h.f19637b.m23348J(uri);
                }
            } else {
                C2934b.m4126j().m4162i(f19635e).m4165l("DataSource 获取为空");
                if (c6371h.f19637b.m23342D()) {
                    c6371h.f19637b.m23346H("播放失败");
                }
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m23164c(C6371h c6371h, Exception exc) throws IllegalStateException {
        if (c6371h.f19639d.compareAndSet(1, 0)) {
            String message = exc instanceof PlayException ? exc.getMessage() : "DataSource 获取失败";
            C2934b.m4126j().m4162i(f19635e).m4166m(message, exc);
            if (c6371h.f19637b.m23342D()) {
                c6371h.f19637b.m23346H(message);
            }
        }
    }

    /* renamed from: d */
    public void m23165d() {
        this.f19639d.compareAndSet(0, 0);
    }

    /* renamed from: e */
    public void m23166e() {
        if (this.f19639d.compareAndSet(0, 1)) {
            new Thread(new Runnable() { // from class: com.chaoxing.android.media.audioplayer.e
                @Override // java.lang.Runnable
                public final void run() {
                    C6371h.m23163b(this.f19630a);
                }
            }).start();
        }
    }

    public C6371h(@NonNull C6425y c6425y, @NonNull InterfaceC6366c interfaceC6366c) {
        this.f19637b = c6425y;
        this.f19638c = interfaceC6366c;
    }

    /* renamed from: b */
    public static /* synthetic */ void m23163b(final C6371h c6371h) {
        c6371h.getClass();
        try {
            final Uri uriExecute = c6371h.f19638c.execute();
            c6371h.f19636a.post(new Runnable() { // from class: com.chaoxing.android.media.audioplayer.f
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                    C6371h.m23162a(this.f19631a, uriExecute);
                }
            });
        } catch (Exception e11) {
            e11.printStackTrace();
            c6371h.f19636a.post(new Runnable() { // from class: com.chaoxing.android.media.audioplayer.g
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException {
                    C6371h.m23164c(this.f19633a, e11);
                }
            });
        }
    }
}
