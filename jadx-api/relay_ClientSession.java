package dev.epro.relay;

import dev.epro.go.Seq;
import java.util.Arrays;

/* compiled from: r8-map-id-3419fa2a94ed0a6d5efa0a5b543fb2317c91d28e28d779daab6e8bc1a1f96260 */
/* loaded from: classes4.dex */
public final class ClientSession implements Seq.Proxy {
    private final int refnum;

    static {
        Relay.touch();
    }

    public ClientSession(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public ClientSession(RuntimeHost runtimeHost) {
        int __NewClientSession = __NewClientSession(runtimeHost);
        this.refnum = __NewClientSession;
        Seq.trackGoRef(__NewClientSession, this);
    }

    private static native int __NewClientSession(RuntimeHost runtimeHost);

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ClientSession)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[0]);
    }

    @Override // dev.epro.go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public native int localPort();

    public native void setDestinationObserver(DestinationObserver destinationObserver);

    public native void setServerAddressResolver(ServerAddressResolver serverAddressResolver);

    public native void startConfig(String str);

    public native void stop();

    public String toString() {
        return "ClientSession{}";
    }

    public native void updatePolicy(int i, int i2);
}
