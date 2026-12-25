package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.UnsignedKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class QrCode {
    public static final List SPECS = UnsignedKt.listOf((Object[]) new VersionSpec[]{new VersionSpec(1, 26, 7, 1), new VersionSpec(2, 44, 10, 1), new VersionSpec(3, 70, 15, 1), new VersionSpec(4, 100, 20, 1), new VersionSpec(5, 134, 26, 1), new VersionSpec(6, 172, 18, 2)});

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class VersionSpec {
        public final byte blocks;
        public final byte ecPerBlock;
        public final short totalCodewords;
        public final byte version;

        /* JADX WARN: Multi-variable type inference failed */
        public VersionSpec(int i, int i2, int i3, int i4) {
            this.version = i;
            this.totalCodewords = i2;
            this.ecPerBlock = i3;
            this.blocks = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VersionSpec)) {
                return false;
            }
            VersionSpec versionSpec = (VersionSpec) obj;
            return this.version == versionSpec.version && this.totalCodewords == versionSpec.totalCodewords && this.ecPerBlock == versionSpec.ecPerBlock && this.blocks == versionSpec.blocks;
        }

        public final int hashCode() {
            return Integer.hashCode(this.blocks) + ObjectListKt$$ExternalSyntheticOutline0.m((int) this.ecPerBlock, ObjectListKt$$ExternalSyntheticOutline0.m((int) this.totalCodewords, Integer.hashCode(this.version) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sbM = ObjectListKt$$ExternalSyntheticOutline0.m("VersionSpec(version=", this.version, ", totalCodewords=", this.totalCodewords, ", ecPerBlock=");
            sbM.append((int) this.ecPerBlock);
            sbM.append(", blocks=");
            sbM.append((int) this.blocks);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11101. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static android.graphics.Bitmap bitmap$default(java.lang.String r27) throws java.lang.CloneNotSupportedException {
        /*
            Method dump skipped, instruction units count: 1110
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.ui.QrCode.bitmap$default(java.lang.String):android.graphics.Bitmap");
    }

    public static final boolean drawFormatBits$bit(int i, int i2) {
        return ((i >>> i2) & 1) != 0;
    }

    public static final void encodeMatrix$drawFinder(int i, boolean[][] zArr, boolean[][] zArr2, int i2, int i3) {
        int i4 = -1;
        while (i4 < 8) {
            int i5 = -1;
            while (i5 < 8) {
                boolean[][] zArr3 = zArr;
                boolean[][] zArr4 = zArr2;
                int i6 = i;
                encodeMatrix$setFunc(i6, zArr3, zArr4, i2 + i4, i3 + i5, i4 >= 0 && i4 < 7 && i5 >= 0 && i5 < 7 && (i4 == 0 || i4 == 6 || i5 == 0 || i5 == 6 || (2 <= i4 && i4 < 5 && 2 <= i5 && i5 < 5)));
                i5++;
                i = i6;
                zArr = zArr3;
                zArr2 = zArr4;
            }
            i4++;
        }
    }

    public static final void encodeMatrix$pushBits(ArrayList arrayList, int i, int i2) {
        for (int i3 = i2 - 1; -1 < i3; i3--) {
            arrayList.add(Boolean.valueOf(((i >>> i3) & 1) != 0));
        }
    }

    public static final void encodeMatrix$setFunc(int i, boolean[][] zArr, boolean[][] zArr2, int i2, int i3, boolean z) {
        if (i2 < 0 || i2 >= i || i3 < 0 || i3 >= i) {
            return;
        }
        zArr[i2][i3] = z;
        zArr2[i2][i3] = true;
    }

    public static int gfMul(int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < 8; i4++) {
            if ((i2 & 1) != 0) {
                i3 ^= i;
            }
            boolean z = (i & 128) != 0;
            i = (i << 1) & 255;
            if (z) {
                i ^= 29;
            }
            i2 >>>= 1;
        }
        return i3;
    }

    public static byte[] reedSolomonRemainder(int i, byte[] bArr) {
        int[] iArr = new int[i];
        int i2 = i - 1;
        int iGfMul = 1;
        iArr[i2] = 1;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (i4 < i) {
                int iGfMul2 = gfMul(iArr[i4], iGfMul);
                iArr[i4] = iGfMul2;
                int i5 = i4 + 1;
                if (i5 < i) {
                    iArr[i4] = iGfMul2 ^ iArr[i5];
                }
                i4 = i5;
            }
            iGfMul = gfMul(iGfMul, 2);
        }
        int[] iArr2 = new int[i];
        for (byte b : bArr) {
            int i6 = (b & 255) ^ iArr2[0];
            int i7 = 0;
            while (i7 < i2) {
                int i8 = i7 + 1;
                iArr2[i7] = iArr2[i8] ^ gfMul(iArr[i7], i6);
                i7 = i8;
            }
            iArr2[i2] = gfMul(iArr[i2], i6);
        }
        byte[] bArr2 = new byte[i];
        for (int i9 = 0; i9 < i; i9++) {
            bArr2[i9] = (byte) iArr2[i9];
        }
        return bArr2;
    }
}
