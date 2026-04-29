package com.liulishuo.filedownloader;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bz.C3037c;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.InterfaceC28852e;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.filedownloader.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28814l {

    /* renamed from: a */
    public static a f108404a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.l$a */
    public static final class a implements InterfaceC28852e, b {

        /* renamed from: a */
        @NonNull
        public final b f108405a;

        @Override // com.liulishuo.okdownload.InterfaceC28852e
        /* renamed from: g */
        public void mo114867g(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
            mo114863c(c28854g, c32918c, null);
        }

        @Override // com.liulishuo.filedownloader.C28814l.b
        /* renamed from: a */
        public void mo114861a(InterfaceC28803a interfaceC28803a) {
            this.f108405a.mo114861a(interfaceC28803a);
        }

        @Override // com.liulishuo.filedownloader.C28814l.b
        /* renamed from: b */
        public void mo114862b(int i11, boolean z11, AbstractC28813k abstractC28813k) {
            this.f108405a.mo114862b(i11, z11, abstractC28813k);
        }

        @Override // com.liulishuo.filedownloader.C28814l.b
        /* renamed from: d */
        public void mo114864d(InterfaceC28803a interfaceC28803a) {
            this.f108405a.mo114864d(interfaceC28803a);
        }

        @Override // com.liulishuo.filedownloader.C28814l.b
        /* renamed from: e */
        public void mo114865e(InterfaceC28803a interfaceC28803a) {
            this.f108405a.mo114865e(interfaceC28803a);
        }

        @Override // com.liulishuo.filedownloader.C28814l.b
        /* renamed from: f */
        public void mo114866f(InterfaceC28803a interfaceC28803a) {
            this.f108405a.mo114866f(interfaceC28803a);
        }

        public a(b bVar) {
            this.f108405a = bVar;
        }

        @Override // com.liulishuo.okdownload.InterfaceC28852e
        /* renamed from: c */
        public void mo114863c(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @Nullable ResumeFailedCause resumeFailedCause) {
            C28807e c28807eM4804g = C3037c.m4804g(c28854g);
            if (c28807eM4804g != null) {
                mo114864d(c28807eM4804g);
                mo114861a(c28807eM4804g);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28852e
        public void taskEnd(C28854g c28854g, EndCause endCause, @Nullable Exception exc) {
            C28807e c28807eM4804g = C3037c.m4804g(c28854g);
            if (c28807eM4804g != null) {
                mo114865e(c28807eM4804g);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28852e
        public void taskStart(C28854g c28854g) {
            C28807e c28807eM4804g = C3037c.m4804g(c28854g);
            if (c28807eM4804g != null) {
                mo114866f(c28807eM4804g);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.l$b */
    public interface b {
        /* renamed from: a */
        void mo114861a(InterfaceC28803a interfaceC28803a);

        /* renamed from: b */
        void mo114862b(int i11, boolean z11, AbstractC28813k abstractC28813k);

        /* renamed from: d */
        void mo114864d(InterfaceC28803a interfaceC28803a);

        /* renamed from: e */
        void mo114865e(InterfaceC28803a interfaceC28803a);

        /* renamed from: f */
        void mo114866f(InterfaceC28803a interfaceC28803a);
    }

    /* renamed from: d */
    public static void m114859d() {
        f108404a = null;
    }

    /* renamed from: a */
    public static InterfaceC28852e m114856a() {
        return f108404a;
    }

    /* renamed from: b */
    public static b m114857b() {
        return f108404a.f108405a;
    }

    /* renamed from: e */
    public static void m114860e(@NonNull b bVar) {
        f108404a = new a(bVar);
    }

    /* renamed from: c */
    public static boolean m114858c() {
        if (m114856a() != null && m114857b() != null) {
            return true;
        }
        return false;
    }
}
