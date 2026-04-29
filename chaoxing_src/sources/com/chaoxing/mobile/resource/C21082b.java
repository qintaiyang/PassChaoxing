package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.provider.ContextProvider;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6843b;
import com.chaoxing.download.error.FileAlreadyExistException;
import com.fanzhou.upload.book.AlertDialogActivity;
import com.liulishuo.okdownload.core.download.C28841g;
import ie.C33960f;
import p012ab.C0120c;
import p064cb.C3170a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21082b extends C6843b {

    /* renamed from: a */
    public Book f77342a;

    /* renamed from: a */
    public String m83147a(long bytes) {
        long j11 = bytes / 1024;
        if (j11 <= 0) {
            return "" + bytes + "b";
        }
        long j12 = bytes / 1048576;
        if (j12 > 0) {
            return "" + j12 + C3734b.f7400h + (((bytes % 1048576) * 10) / 1048576) + "M";
        }
        return "" + j11 + C3734b.f7400h + (((bytes % 1024) * 10) / 1024) + "k";
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: b */
    public void mo23738b(String id2) {
        this.f77342a.completed = 2;
        C0120c.m598f(ContextProvider.m23416a()).m599a(id2);
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: d */
    public void mo23739d(String id2) {
        this.f77342a.completed = 1;
    }

    public int hashCode() {
        return this.f77342a.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo23744i(final String id2, Context context, long existLength, long totalLength) {
        String str;
        boolean z11;
        if (C3170a.f3819d == 3) {
            str = "下载《%s》将耗费您%s流量，是否继续？";
        } else {
            if (!C33960f.m137135k(context) || C3170a.f3819d != 1 || totalLength <= C28841g.f108546e) {
                str = "";
                z11 = false;
                if (z11) {
                    String str2 = String.format(str, this.f77342a.title, m83147a(totalLength - existLength));
                    Intent intent = new Intent(context, (Class<?>) AlertDialogActivity.class);
                    intent.setFlags(268435456);
                    intent.putExtra("id", id2);
                    intent.putExtra("msg", str2);
                    if (!Activity.class.isInstance(context)) {
                        intent.addFlags(268435456);
                    }
                    context.startActivity(intent);
                }
                return z11;
            }
            str = "您使用的是手机移动网络，下载《%s》将耗费您%s流量，是否继续？";
        }
        z11 = true;
        if (z11) {
        }
        return z11;
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: j */
    public void mo23745j(String id2, Throwable error) {
        if (error instanceof FileAlreadyExistException) {
            mo23739d(id2);
        } else {
            mo23738b(id2);
        }
    }

    public C21082b(Book book) {
        this.f77342a = book;
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: f */
    public void mo23741f(String id2) {
        mo23740e(id2);
    }
}
