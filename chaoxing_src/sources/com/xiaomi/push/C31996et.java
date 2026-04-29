package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.service.C32159am;
import com.xiaomi.push.service.C32164ar;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.et */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31996et {

    /* renamed from: a */
    private C32001ey f122641a;

    /* renamed from: a */
    private InputStream f122642a;

    /* renamed from: a */
    private volatile boolean f122645a;

    /* renamed from: a */
    private byte[] f122646a;

    /* renamed from: a */
    private ByteBuffer f122643a = ByteBuffer.allocate(2048);

    /* renamed from: b */
    private ByteBuffer f122647b = ByteBuffer.allocate(4);

    /* renamed from: a */
    private Adler32 f122644a = new Adler32();

    /* renamed from: a */
    private C31999ew f122640a = new C31999ew();

    /* renamed from: c */
    private void m129596c() throws IOException {
        boolean z11 = false;
        this.f122645a = false;
        C31994er c31994erM129597a = m129597a();
        if ("CONN".equals(c31994erM129597a.m129566a())) {
            C31965dp.f fVarM129337a = C31965dp.f.m129337a(c31994erM129597a.m129577a());
            if (fVarM129337a.m129342a()) {
                this.f122641a.m129649a(fVarM129337a.m129341a());
                z11 = true;
            }
            if (fVarM129337a.m129346c()) {
                C31965dp.b bVarM129338a = fVarM129337a.m129338a();
                C31994er c31994er = new C31994er();
                c31994er.m129573a("SYNC", "CONF");
                c31994er.m129575a(bVarM129338a.m129471a(), (String) null);
                this.f122641a.m129621a(c31994er);
            }
            AbstractC31818b.m128227a("[Slim] CONN: host = " + fVarM129337a.m129344b());
        }
        if (!z11) {
            AbstractC31818b.m128227a("[Slim] Invalid CONN");
            throw new IOException("Invalid Connection");
        }
        this.f122646a = this.f122641a.m129628a();
        while (!this.f122645a) {
            C31994er c31994erM129597a2 = m129597a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f122641a.m129660c();
            short sM129568a = c31994erM129597a2.m129568a();
            if (sM129568a == 1) {
                this.f122641a.m129621a(c31994erM129597a2);
            } else if (sM129568a != 2) {
                if (sM129568a != 3) {
                    AbstractC31818b.m128227a("[Slim] unknow blob type " + ((int) c31994erM129597a2.m129568a()));
                } else {
                    try {
                        this.f122641a.m129630b(this.f122640a.m129615a(c31994erM129597a2.m129577a(), this.f122641a));
                    } catch (Exception e11) {
                        AbstractC31818b.m128227a("[Slim] Parse packet from Blob chid=" + c31994erM129597a2.m129564a() + "; Id=" + c31994erM129597a2.m129590e() + " failure:" + e11.getMessage());
                    }
                }
            } else if ("SECMSG".equals(c31994erM129597a2.m129566a()) && ((c31994erM129597a2.m129564a() == 2 || c31994erM129597a2.m129564a() == 3) && TextUtils.isEmpty(c31994erM129597a2.m129581b()))) {
                try {
                    AbstractC32018fo abstractC32018foM129615a = this.f122640a.m129615a(c31994erM129597a2.m129578a(C32159am.m130833a().m130836a(Integer.valueOf(c31994erM129597a2.m129564a()).toString(), c31994erM129597a2.m129592g()).f123987h), this.f122641a);
                    abstractC32018foM129615a.f122772a = jCurrentTimeMillis;
                    this.f122641a.m129630b(abstractC32018foM129615a);
                } catch (Exception e12) {
                    AbstractC31818b.m128227a("[Slim] Parse packet from Blob chid=" + c31994erM129597a2.m129564a() + "; Id=" + c31994erM129597a2.m129590e() + " failure:" + e12.getMessage());
                }
            } else {
                this.f122641a.m129621a(c31994erM129597a2);
            }
        }
    }

    /* renamed from: a */
    public void m129598a() throws IOException {
        try {
            m129596c();
        } catch (IOException e11) {
            if (!this.f122645a) {
                throw e11;
            }
        }
    }

    /* renamed from: b */
    public void m129599b() {
        this.f122645a = true;
    }

    public C31996et(InputStream inputStream, C32001ey c32001ey) {
        this.f122642a = new BufferedInputStream(inputStream);
        this.f122641a = c32001ey;
    }

    /* renamed from: a */
    private ByteBuffer m129594a() throws IOException {
        this.f122643a.clear();
        m129595a(this.f122643a, 8);
        short s11 = this.f122643a.getShort(0);
        short s12 = this.f122643a.getShort(2);
        if (s11 == -15618 && s12 == 5) {
            int i11 = this.f122643a.getInt(4);
            int iPosition = this.f122643a.position();
            if (i11 <= 32768) {
                if (i11 + 4 > this.f122643a.remaining()) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i11 + 2048);
                    byteBufferAllocate.put(this.f122643a.array(), 0, this.f122643a.arrayOffset() + this.f122643a.position());
                    this.f122643a = byteBufferAllocate;
                } else if (this.f122643a.capacity() > 4096 && i11 < 2048) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(2048);
                    byteBufferAllocate2.put(this.f122643a.array(), 0, this.f122643a.arrayOffset() + this.f122643a.position());
                    this.f122643a = byteBufferAllocate2;
                }
                m129595a(this.f122643a, i11);
                this.f122647b.clear();
                m129595a(this.f122647b, 4);
                this.f122647b.position(0);
                int i12 = this.f122647b.getInt();
                this.f122644a.reset();
                this.f122644a.update(this.f122643a.array(), 0, this.f122643a.position());
                if (i12 == ((int) this.f122644a.getValue())) {
                    byte[] bArr = this.f122646a;
                    if (bArr != null) {
                        C32164ar.m130879a(bArr, this.f122643a.array(), true, iPosition, i11);
                    }
                    return this.f122643a;
                }
                AbstractC31818b.m128227a("CRC = " + ((int) this.f122644a.getValue()) + " and " + i12);
                throw new IOException("Corrupted Blob bad CRC");
            }
            throw new IOException("Blob size too large");
        }
        throw new IOException("Malformed Input");
    }

    /* renamed from: a */
    public C31994er m129597a() throws IOException {
        int iPosition;
        C31994er c31994erM129562a;
        try {
            ByteBuffer byteBufferM129594a = m129594a();
            iPosition = byteBufferM129594a.position();
            try {
                byteBufferM129594a.flip();
                byteBufferM129594a.position(8);
                if (iPosition == 8) {
                    c31994erM129562a = new C32000ex();
                } else {
                    c31994erM129562a = C31994er.m129562a(byteBufferM129594a.slice());
                }
                AbstractC31818b.m128239c("[Slim] Read {cmd=" + c31994erM129562a.m129566a() + ";chid=" + c31994erM129562a.m129564a() + ";len=" + iPosition + C37850f.f139769d);
                return c31994erM129562a;
            } catch (IOException e11) {
                e = e11;
                if (iPosition == 0) {
                    iPosition = this.f122643a.position();
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[Slim] read Blob [");
                byte[] bArrArray = this.f122643a.array();
                if (iPosition > 128) {
                    iPosition = 128;
                }
                sb2.append(C31870ab.m128572a(bArrArray, 0, iPosition));
                sb2.append("] Err:");
                sb2.append(e.getMessage());
                AbstractC31818b.m128227a(sb2.toString());
                throw e;
            }
        } catch (IOException e12) {
            e = e12;
            iPosition = 0;
        }
    }

    /* renamed from: a */
    private void m129595a(ByteBuffer byteBuffer, int i11) throws IOException {
        int iPosition = byteBuffer.position();
        do {
            int i12 = this.f122642a.read(byteBuffer.array(), iPosition, i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 -= i12;
            iPosition += i12;
        } while (i11 > 0);
        byteBuffer.position(iPosition);
    }
}
