package dev.epro.httpcustom.protocol.shared.slowdns;

import dev.epro.slowdns.DestinationObserver;
import h.prnup.fnruxh.szepgyrk;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class SlowDns {
    public static final int $stable = 0;
    public static final SlowDns INSTANCE;

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000f. Please report as an issue. */
    static {
        szepgyrk.longktebfdic0(76);
        Object[] objArr = new Object[3];
        while (true) {
            try {
                int otpozsoskddy = otpozsoskddy(objArr);
                if (otpozsoskddy == 0) {
                    return;
                }
                switch (otpozsoskddy) {
                    case 1:
                        INSTANCE = (SlowDns) objArr[1];
                    default:
                        throw null;
                }
            } finally {
                Arrays.fill(objArr, (Object) null);
            }
        }
    }

    private SlowDns() {
        ylbngdhlyecr();
    }

    public static final native boolean isReady(String str);

    private static native int otpozsoskddy(Object[] objArr);

    public static final native int start(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6);

    public static native /* synthetic */ int startConfiguredObserved$app$default(SlowDns slowDns, String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, DestinationObserver destinationObserver, String str7, String str8, int i3, boolean z, int i4, int i5, boolean z2, int i6, Object obj);

    public static final native void stop();

    public static final native void stopByListen(String str);

    private native void ylbngdhlyecr();

    public final native boolean isCalibrationPending$app(String str);

    public final native int startConfiguredObserved$app(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, DestinationObserver destinationObserver, String str7, String str8, int i3, boolean z, int i4, int i5, boolean z2);

    public final native int startObserved$app(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, DestinationObserver destinationObserver);

    public final native boolean takeStartupTimeout$app(String str, String str2);
}
