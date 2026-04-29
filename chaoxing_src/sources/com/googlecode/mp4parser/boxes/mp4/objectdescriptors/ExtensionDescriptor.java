package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import com.coremedia.iso.Hex;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.AR_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.REF_AR_DO;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.joda.time.DateTimeConstants;
import p501d1.C32362k;
import p501d1.C32365n;
import p501d1.InterfaceC32369r;
import p732l3.C37313d;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Descriptor(tags = {19, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, InterfaceC32369r.f125218l0, 125, 126, 127, 128, InterfaceC32369r.f125233q0, 130, 131, InterfaceC32369r.f125242t0, 133, 134, 135, InterfaceC32369r.f125245u0, 137, 138, InterfaceC32369r.f125248v0, 140, 141, InterfaceC32369r.f125250w0, InterfaceC32369r.f125252x0, 144, 145, 146, InterfaceC32369r.f125133A0, 148, InterfaceC32369r.f125137C0, 150, InterfaceC32369r.f125141E0, 152, 153, InterfaceC32369r.f125147H0, InterfaceC32369r.f125149I0, InterfaceC32369r.f125151J0, 157, InterfaceC32369r.f125155L0, InterfaceC32369r.f125157M0, 160, 161, 162, InterfaceC32369r.f125165Q0, InterfaceC32369r.f125167R0, InterfaceC32369r.f125169S0, InterfaceC32369r.f125171T0, 167, DateTimeConstants.HOURS_PER_WEEK, InterfaceC32369r.f125175V0, InterfaceC32369r.f125177W0, InterfaceC32369r.f125179X0, InterfaceC32369r.f125181Y0, InterfaceC32369r.f125183Z0, InterfaceC32369r.f125186a1, InterfaceC32369r.f125189b1, InterfaceC32369r.f125192c1, InterfaceC32369r.f125195d1, InterfaceC32369r.f125198e1, InterfaceC32369r.f125201f1, 180, InterfaceC32369r.f125207h1, InterfaceC32369r.f125210i1, InterfaceC32369r.f125213j1, InterfaceC32369r.f125216k1, 185, 186, InterfaceC32369r.f125222m1, 188, 189, InterfaceC32369r.f125225n1, InterfaceC32369r.f125228o1, 192, 193, InterfaceC32369r.f125237r1, InterfaceC32369r.f125240s1, C32362k.f125020i, 197, 198, InterfaceC32369r.f125246u1, 200, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 223, 224, 225, REF_AR_DO._TAG, AR_DO._TAG, 228, 229, 230, 231, 232, 233, 234, 235, 236, 237, 238, 239, 240, 241, OneKeyOperationActivity.f53343q, 243, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 245, 246, C32365n.f125065l, C32365n.f125066m, C37313d.f137844j, 250, C32365n.f125067n, C32365n.f125068o, 253})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ExtensionDescriptor extends BaseDescriptor {
    private static Logger log = Logger.getLogger(ExtensionDescriptor.class.getName());
    byte[] bytes;

    public static int[] allTags() {
        int[] iArr = new int[148];
        for (int i11 = 106; i11 < 254; i11++) {
            int i12 = i11 - 106;
            log.finest("pos:" + i12);
            iArr[i12] = i11;
        }
        return iArr;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ExtensionDescriptor");
        sb2.append("{bytes=");
        byte[] bArr = this.bytes;
        sb2.append(bArr == null ? "null" : Hex.encodeHex(bArr));
        sb2.append('}');
        return sb2.toString();
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public void parseDetail(ByteBuffer byteBuffer) throws IOException {
        if (getSize() > 0) {
            byte[] bArr = new byte[this.sizeOfInstance];
            this.bytes = bArr;
            byteBuffer.get(bArr);
        }
    }
}
