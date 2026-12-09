package dev.epro.xray;

import dev.epro.go.Seq;
import dev.epro.session.Session;

/* compiled from: r8-map-id-3419fa2a94ed0a6d5efa0a5b543fb2317c91d28e28d779daab6e8bc1a1f96260 */
/* loaded from: classes4.dex */
public abstract class Xray {

    /* compiled from: r8-map-id-3419fa2a94ed0a6d5efa0a5b543fb2317c91d28e28d779daab6e8bc1a1f96260 */
    /* loaded from: classes4.dex */
    public static final class proxyConnectionDestinationListener implements Seq.Proxy, ConnectionDestinationListener {
        private final int refnum;

        public proxyConnectionDestinationListener(int i) {
            this.refnum = i;
            Seq.trackGoRef(i, this);
        }

        @Override // dev.epro.xray.ConnectionDestinationListener
        public native boolean canReportDestination();

        @Override // dev.epro.go.Seq.GoObject
        public final int incRefnum() {
            Seq.incGoRef(this.refnum, this);
            return this.refnum;
        }

        @Override // dev.epro.xray.ConnectionDestinationListener
        public native void onConnectionDestination(String str, long j);
    }

    /* compiled from: r8-map-id-3419fa2a94ed0a6d5efa0a5b543fb2317c91d28e28d779daab6e8bc1a1f96260 */
    /* loaded from: classes4.dex */
    public static final class proxyRuntimeCallback implements Seq.Proxy, RuntimeCallback {
        private final int refnum;

        public proxyRuntimeCallback(int i) {
            this.refnum = i;
            Seq.trackGoRef(i, this);
        }

        @Override // dev.epro.go.Seq.GoObject
        public final int incRefnum() {
            Seq.incGoRef(this.refnum, this);
            return this.refnum;
        }

        @Override // dev.epro.xray.RuntimeCallback
        public native long onStarted();

        @Override // dev.epro.xray.RuntimeCallback
        public native long onStatus(long j, String str);

        @Override // dev.epro.xray.RuntimeCallback
        public native long onStopped();
    }

    /* compiled from: r8-map-id-3419fa2a94ed0a6d5efa0a5b543fb2317c91d28e28d779daab6e8bc1a1f96260 */
    /* loaded from: classes4.dex */
    public static final class proxyServerAddressResolver implements Seq.Proxy, ServerAddressResolver {
        private final int refnum;

        public proxyServerAddressResolver(int i) {
            this.refnum = i;
            Seq.trackGoRef(i, this);
        }

        @Override // dev.epro.go.Seq.GoObject
        public final int incRefnum() {
            Seq.incGoRef(this.refnum, this);
            return this.refnum;
        }

        @Override // dev.epro.xray.ServerAddressResolver
        public native String lookup(String str);
    }

    /* compiled from: r8-map-id-3419fa2a94ed0a6d5efa0a5b543fb2317c91d28e28d779daab6e8bc1a1f96260 */
    /* loaded from: classes4.dex */
    public static final class proxySocketProtector implements Seq.Proxy, SocketProtector {
        private final int refnum;

        public proxySocketProtector(int i) {
            this.refnum = i;
            Seq.trackGoRef(i, this);
        }

        @Override // dev.epro.go.Seq.GoObject
        public final int incRefnum() {
            Seq.incGoRef(this.refnum, this);
            return this.refnum;
        }

        @Override // dev.epro.xray.SocketProtector, dev.epro.slowdns.SocketProtector
        public native boolean protect(long j);
    }

    static {
        Seq.touch();
        Session.touch();
        _init();
    }

    private Xray() {
    }

    private static native void _init();

    public static native void clearSocketProtector();

    public static native void initEnvironment(String str, String str2);

    public static native long measureOutboundDelay(String str, String str2);

    public static native long measureOutboundDelayWithResolver(String str, String str2, ServerAddressResolver serverAddressResolver);

    public static native Controller newController(RuntimeCallback runtimeCallback);

    public static native void setSocketProtector(SocketProtector socketProtector);

    public static void touch() {
    }

    public static native String validateConfig(String str);
}
