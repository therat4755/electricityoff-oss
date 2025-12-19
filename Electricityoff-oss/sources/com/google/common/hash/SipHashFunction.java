package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import javax.annotation.CheckForNull;

@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: classes2.dex */
final class SipHashFunction extends AbstractHashFunction implements Serializable {
    static final HashFunction SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* renamed from: c */
    private final int f451c;

    /* renamed from: d */
    private final int f452d;

    /* renamed from: k0 */
    private final long f453k0;

    /* renamed from: k1 */
    private final long f454k1;

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return 64;
    }

    SipHashFunction(int i, int i2, long j, long j2) {
        Preconditions.checkArgument(i > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i);
        Preconditions.checkArgument(i2 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i2);
        this.f451c = i;
        this.f452d = i2;
        this.f453k0 = j;
        this.f454k1 = j2;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        return new SipHasher(this.f451c, this.f452d, this.f453k0, this.f454k1);
    }

    public String toString() {
        int i = this.f451c;
        int i2 = this.f452d;
        long j = this.f453k0;
        return new StringBuilder(81).append("Hashing.sipHash").append(i).append(i2).append("(").append(j).append(", ").append(this.f454k1).append(")").toString();
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof SipHashFunction) {
            SipHashFunction sipHashFunction = (SipHashFunction) obj;
            if (this.f451c == sipHashFunction.f451c && this.f452d == sipHashFunction.f452d && this.f453k0 == sipHashFunction.f453k0 && this.f454k1 == sipHashFunction.f454k1) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (int) ((((getClass().hashCode() ^ this.f451c) ^ this.f452d) ^ this.f453k0) ^ this.f454k1);
    }

    private static final class SipHasher extends AbstractStreamingHasher {
        private static final int CHUNK_SIZE = 8;

        /* renamed from: b */
        private long f455b;

        /* renamed from: c */
        private final int f456c;

        /* renamed from: d */
        private final int f457d;
        private long finalM;

        /* renamed from: v0 */
        private long f458v0;

        /* renamed from: v1 */
        private long f459v1;

        /* renamed from: v2 */
        private long f460v2;

        /* renamed from: v3 */
        private long f461v3;

        SipHasher(int i, int i2, long j, long j2) {
            super(8);
            this.f455b = 0L;
            this.finalM = 0L;
            this.f456c = i;
            this.f457d = i2;
            this.f458v0 = 8317987319222330741L ^ j;
            this.f459v1 = 7237128888997146477L ^ j2;
            this.f460v2 = 7816392313619706465L ^ j;
            this.f461v3 = 8387220255154660723L ^ j2;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void process(ByteBuffer byteBuffer) {
            this.f455b += 8;
            processM(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void processRemaining(ByteBuffer byteBuffer) {
            this.f455b += byteBuffer.remaining();
            int i = 0;
            while (byteBuffer.hasRemaining()) {
                this.finalM ^= (byteBuffer.get() & 255) << i;
                i += 8;
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected HashCode makeHash() {
            long j = this.finalM ^ (this.f455b << 56);
            this.finalM = j;
            processM(j);
            this.f460v2 ^= 255;
            sipRound(this.f457d);
            return HashCode.fromLong(((this.f458v0 ^ this.f459v1) ^ this.f460v2) ^ this.f461v3);
        }

        private void processM(long j) {
            this.f461v3 ^= j;
            sipRound(this.f456c);
            this.f458v0 = j ^ this.f458v0;
        }

        private void sipRound(int i) {
            for (int i2 = 0; i2 < i; i2++) {
                long j = this.f458v0;
                long j2 = this.f459v1;
                this.f458v0 = j + j2;
                this.f460v2 += this.f461v3;
                this.f459v1 = Long.rotateLeft(j2, 13);
                long jRotateLeft = Long.rotateLeft(this.f461v3, 16);
                long j3 = this.f459v1;
                long j4 = this.f458v0;
                this.f459v1 = j3 ^ j4;
                this.f461v3 = jRotateLeft ^ this.f460v2;
                long jRotateLeft2 = Long.rotateLeft(j4, 32);
                long j5 = this.f460v2;
                long j6 = this.f459v1;
                this.f460v2 = j5 + j6;
                this.f458v0 = jRotateLeft2 + this.f461v3;
                this.f459v1 = Long.rotateLeft(j6, 17);
                long jRotateLeft3 = Long.rotateLeft(this.f461v3, 21);
                long j7 = this.f459v1;
                long j8 = this.f460v2;
                this.f459v1 = j7 ^ j8;
                this.f461v3 = jRotateLeft3 ^ this.f458v0;
                this.f460v2 = Long.rotateLeft(j8, 32);
            }
        }
    }
}
