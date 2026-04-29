package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.TrackBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DefaultMp4SampleList extends AbstractList<Sample> {
    private static final long MAX_MAP_SIZE = 268435456;
    ByteBuffer[][] cache;
    int[] chunkNumsStartSampleNum;
    long[] chunkOffsets;
    long[] chunkSizes;
    int lastChunk = 0;
    long[][] sampleOffsetsWithinChunks;
    SampleSizeBox ssb;
    Container topLevel;
    TrackBox trackBox;

    public synchronized int getChunkForSample(int i11) {
        int i12 = i11 + 1;
        int[] iArr = this.chunkNumsStartSampleNum;
        int i13 = this.lastChunk;
        int i14 = iArr[i13];
        if (i12 >= i14 && i12 < iArr[i13 + 1]) {
            return i13;
        }
        if (i12 < i14) {
            this.lastChunk = 0;
            while (true) {
                int[] iArr2 = this.chunkNumsStartSampleNum;
                int i15 = this.lastChunk;
                if (iArr2[i15 + 1] > i12) {
                    return i15;
                }
                this.lastChunk = i15 + 1;
            }
        } else {
            this.lastChunk = i13 + 1;
            while (true) {
                int[] iArr3 = this.chunkNumsStartSampleNum;
                int i16 = this.lastChunk;
                if (iArr3[i16 + 1] > i12) {
                    return i16;
                }
                this.lastChunk = i16 + 1;
            }
        }
    }

    public DefaultMp4SampleList(long j11, Container container) {
        int i11;
        this.trackBox = null;
        this.cache = null;
        char c11 = 0;
        this.topLevel = container;
        for (TrackBox trackBox : ((MovieBox) container.getBoxes(MovieBox.class).get(0)).getBoxes(TrackBox.class)) {
            if (trackBox.getTrackHeaderBox().getTrackId() == j11) {
                this.trackBox = trackBox;
            }
            c11 = 0;
        }
        TrackBox trackBox2 = this.trackBox;
        if (trackBox2 == null) {
            throw new RuntimeException("This MP4 does not contain track " + j11);
        }
        long[] chunkOffsets = trackBox2.getSampleTableBox().getChunkOffsetBox().getChunkOffsets();
        this.chunkOffsets = chunkOffsets;
        this.chunkSizes = new long[chunkOffsets.length];
        this.cache = new ByteBuffer[chunkOffsets.length][];
        this.sampleOffsetsWithinChunks = new long[chunkOffsets.length][];
        this.ssb = this.trackBox.getSampleTableBox().getSampleSizeBox();
        List<SampleToChunkBox.Entry> entries = this.trackBox.getSampleTableBox().getSampleToChunkBox().getEntries();
        SampleToChunkBox.Entry[] entryArr = (SampleToChunkBox.Entry[]) entries.toArray(new SampleToChunkBox.Entry[entries.size()]);
        SampleToChunkBox.Entry entry = entryArr[c11];
        long firstChunk = entry.getFirstChunk();
        int iL2i = CastUtils.l2i(entry.getSamplesPerChunk());
        int size = size();
        int i12 = 0;
        int i13 = 1;
        int i14 = 0;
        int i15 = 1;
        while (true) {
            int i16 = i12 + 1;
            if (i16 == firstChunk) {
                if (entryArr.length > i13) {
                    SampleToChunkBox.Entry entry2 = entryArr[i13];
                    i14 = iL2i;
                    iL2i = CastUtils.l2i(entry2.getSamplesPerChunk());
                    i13++;
                    firstChunk = entry2.getFirstChunk();
                } else {
                    i14 = iL2i;
                    firstChunk = Long.MAX_VALUE;
                    iL2i = -1;
                }
            }
            this.sampleOffsetsWithinChunks[i12] = new long[i14];
            i15 += i14;
            if (i15 > size) {
                break;
            } else {
                i12 = i16;
            }
        }
        this.chunkNumsStartSampleNum = new int[i12 + 2];
        SampleToChunkBox.Entry entry3 = entryArr[c11];
        long firstChunk2 = entry3.getFirstChunk();
        int iL2i2 = CastUtils.l2i(entry3.getSamplesPerChunk());
        int i17 = 0;
        int i18 = 1;
        int i19 = 1;
        int i21 = 0;
        while (true) {
            i11 = i17 + 1;
            this.chunkNumsStartSampleNum[i17] = i18;
            long j12 = firstChunk2;
            if (i11 != j12) {
                firstChunk2 = j12;
            } else if (entryArr.length > i19) {
                SampleToChunkBox.Entry entry4 = entryArr[i19];
                i21 = iL2i2;
                iL2i2 = CastUtils.l2i(entry4.getSamplesPerChunk());
                firstChunk2 = entry4.getFirstChunk();
                i19++;
            } else {
                i21 = iL2i2;
                firstChunk2 = Long.MAX_VALUE;
                iL2i2 = -1;
            }
            i18 += i21;
            if (i18 > size) {
                break;
            } else {
                i17 = i11;
            }
        }
        this.chunkNumsStartSampleNum[i11] = Integer.MAX_VALUE;
        long sampleSizeAtIndex = 0;
        int i22 = 0;
        for (int i23 = 1; i23 <= this.ssb.getSampleCount(); i23++) {
            while (i23 == this.chunkNumsStartSampleNum[i22]) {
                i22++;
                sampleSizeAtIndex = 0;
            }
            long[] jArr = this.chunkSizes;
            int i24 = i22 - 1;
            int i25 = i23 - 1;
            jArr[i24] = jArr[i24] + this.ssb.getSampleSizeAtIndex(i25);
            this.sampleOffsetsWithinChunks[i24][i23 - this.chunkNumsStartSampleNum[i24]] = sampleSizeAtIndex;
            sampleSizeAtIndex += this.ssb.getSampleSizeAtIndex(i25);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Sample get(int i11) {
        final ByteBuffer byteBuffer;
        long[] jArr;
        long j11;
        DefaultMp4SampleList defaultMp4SampleList = this;
        if (i11 >= defaultMp4SampleList.ssb.getSampleCount()) {
            throw new IndexOutOfBoundsException();
        }
        int chunkForSample = getChunkForSample(i11);
        int i12 = defaultMp4SampleList.chunkNumsStartSampleNum[chunkForSample] - 1;
        long j12 = chunkForSample;
        long j13 = defaultMp4SampleList.chunkOffsets[CastUtils.l2i(j12)];
        long[] jArr2 = defaultMp4SampleList.sampleOffsetsWithinChunks[CastUtils.l2i(j12)];
        long j14 = jArr2[i11 - i12];
        ByteBuffer[] byteBufferArr = defaultMp4SampleList.cache[CastUtils.l2i(j12)];
        if (byteBufferArr == null) {
            ArrayList arrayList = new ArrayList();
            long j15 = 0;
            int i13 = 0;
            while (i13 < jArr2.length) {
                try {
                    int i14 = i12;
                    if ((jArr2[i13] + defaultMp4SampleList.ssb.getSampleSizeAtIndex(i13 + i14)) - j15 > MAX_MAP_SIZE) {
                        jArr = jArr2;
                        j11 = j12;
                        arrayList.add(defaultMp4SampleList.topLevel.getByteBuffer(j13 + j15, jArr[i13] - j15));
                        j15 = jArr[i13];
                    } else {
                        jArr = jArr2;
                        j11 = j12;
                    }
                    i13++;
                    jArr2 = jArr;
                    j12 = j11;
                    i12 = i14;
                } catch (IOException e11) {
                    throw new IndexOutOfBoundsException(e11.getMessage());
                }
            }
            arrayList.add(defaultMp4SampleList.topLevel.getByteBuffer(j13 + j15, (-j15) + jArr2[jArr2.length - 1] + defaultMp4SampleList.ssb.getSampleSizeAtIndex((i12 + jArr2.length) - 1)));
            byteBufferArr = (ByteBuffer[]) arrayList.toArray(new ByteBuffer[arrayList.size()]);
            defaultMp4SampleList.cache[CastUtils.l2i(j12)] = byteBufferArr;
        }
        int length = byteBufferArr.length;
        final long jLimit = j14;
        int i15 = 0;
        while (true) {
            if (i15 >= length) {
                byteBuffer = null;
                break;
            }
            byteBuffer = byteBufferArr[i15];
            if (jLimit < byteBuffer.limit()) {
                break;
            }
            jLimit -= byteBuffer.limit();
            i15++;
            defaultMp4SampleList = this;
        }
        final long sampleSizeAtIndex = defaultMp4SampleList.ssb.getSampleSizeAtIndex(i11);
        return new Sample() { // from class: com.googlecode.mp4parser.authoring.samples.DefaultMp4SampleList.1
            @Override // com.googlecode.mp4parser.authoring.Sample
            public ByteBuffer asByteBuffer() {
                return (ByteBuffer) ((ByteBuffer) byteBuffer.position(CastUtils.l2i(jLimit))).slice().limit(CastUtils.l2i(sampleSizeAtIndex));
            }

            @Override // com.googlecode.mp4parser.authoring.Sample
            public long getSize() {
                return sampleSizeAtIndex;
            }

            public String toString() {
                return "DefaultMp4Sample(size:" + sampleSizeAtIndex + ")";
            }

            @Override // com.googlecode.mp4parser.authoring.Sample
            public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                writableByteChannel.write(asByteBuffer());
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return CastUtils.l2i(this.trackBox.getSampleTableBox().getSampleSizeBox().getSampleCount());
    }
}
