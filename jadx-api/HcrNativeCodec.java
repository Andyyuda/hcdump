package dev.epro.httpcustom.protocol.ssh;

import h.prnup.fnruxh.szepgyrk;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class HcrNativeCodec {
    public static final int $stable = 0;
    public static final HcrNativeCodec INSTANCE;

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000f. Please report as an issue. */
    static {
        szepgyrk.longktebfdic0(1205);
        Object[] objArr = new Object[3];
        while (true) {
            try {
                int cqbcgozgkzmi = cqbcgozgkzmi(objArr);
                if (cqbcgozgkzmi == 0) {
                    return;
                }
                switch (cqbcgozgkzmi) {
                    case 1:
                        INSTANCE = (HcrNativeCodec) objArr[1];
                    default:
                        throw null;
                }
            } finally {
                Arrays.fill(objArr, (Object) null);
            }
        }
    }

    private HcrNativeCodec() {
        bikgltrptyrn();
    }

    private native void bikgltrptyrn();

    private static native int cqbcgozgkzmi(Object[] objArr);

    public static final native boolean transform(byte[] bArr, byte[] bArr2, int i, long j, boolean z, int i2);
}
