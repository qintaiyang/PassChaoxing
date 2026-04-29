package com.liulishuo.filedownloader.message;

import android.os.Parcel;
import java.util.Locale;
import p971ty.InterfaceC40388a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class MessageSnapshot implements InterfaceC40388a {

    /* renamed from: a */
    public final int f108418a;

    /* renamed from: b */
    public boolean f108419b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NoFieldException extends IllegalStateException {
        public NoFieldException(String str, MessageSnapshot messageSnapshot) {
            super(String.format(Locale.ENGLISH, "There isn't a field for '%s' in this message %d %d %s", str, Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(messageSnapshot.getStatus()), messageSnapshot.getClass().getName()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.message.MessageSnapshot$a */
    public interface InterfaceC28816a {
        /* renamed from: a */
        MessageSnapshot m114895a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.message.MessageSnapshot$b */
    public static class C28817b extends MessageSnapshot {
        public C28817b(int i11) {
            super(i11);
        }

        @Override // p971ty.InterfaceC40388a
        public byte getStatus() {
            return (byte) 6;
        }

        public C28817b(Parcel parcel) {
            super(parcel);
        }
    }

    public MessageSnapshot(int i11) {
        this.f108418a = i11;
    }

    @Override // p971ty.InterfaceC40388a
    /* renamed from: a */
    public boolean mo114886a() {
        throw new NoFieldException("isResuming", this);
    }

    @Override // p971ty.InterfaceC40388a
    /* renamed from: b */
    public boolean mo114887b() {
        return this.f108419b;
    }

    @Override // p971ty.InterfaceC40388a
    /* renamed from: c */
    public int mo114888c() {
        throw new NoFieldException("getRetryingTimes", this);
    }

    @Override // p971ty.InterfaceC40388a
    /* renamed from: d */
    public String mo114889d() {
        throw new NoFieldException("getEtag", this);
    }

    @Override // p971ty.InterfaceC40388a
    /* renamed from: e */
    public int mo114890e() {
        throw new NoFieldException("getSmallSofarBytes", this);
    }

    @Override // p971ty.InterfaceC40388a
    /* renamed from: f */
    public long mo114891f() {
        throw new NoFieldException("getLargeTotalBytes", this);
    }

    @Override // p971ty.InterfaceC40388a
    /* renamed from: g */
    public long mo114892g() {
        throw new NoFieldException("getLargeSofarBytes", this);
    }

    @Override // p971ty.InterfaceC40388a
    public String getFileName() {
        throw new NoFieldException("getFileName", this);
    }

    @Override // p971ty.InterfaceC40388a
    public int getId() {
        return this.f108418a;
    }

    @Override // p971ty.InterfaceC40388a
    public Throwable getThrowable() {
        throw new NoFieldException("getThrowable", this);
    }

    @Override // p971ty.InterfaceC40388a
    /* renamed from: h */
    public boolean mo114893h() {
        throw new NoFieldException("isReusedDownloadedFile", this);
    }

    @Override // p971ty.InterfaceC40388a
    /* renamed from: i */
    public int mo114894i() {
        throw new NoFieldException("getSmallTotalBytes", this);
    }

    public MessageSnapshot(Parcel parcel) {
        this.f108418a = parcel.readInt();
    }
}
