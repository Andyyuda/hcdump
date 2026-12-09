package dev.epro.slowdns;

import dev.epro.go.Seq;
import java.util.Arrays;

/* compiled from: r8-map-id-3419fa2a94ed0a6d5efa0a5b543fb2317c91d28e28d779daab6e8bc1a1f96260 */
/* loaded from: classes4.dex */
public final class HTTPPacketConn implements Seq.Proxy {
    private final int refnum;

    static {
        Slowdns.touch();
    }

    public HTTPPacketConn(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public native void close();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof HTTPPacketConn)) {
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

    public String toString() {
        return "HTTPPacketConn{}";
    }
}
