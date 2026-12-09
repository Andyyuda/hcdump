package dev.epro.relay;

import dev.epro.mobile.RetryHandler;
import dev.epro.xray.SocketProtector;

/* compiled from: r8-map-id-3419fa2a94ed0a6d5efa0a5b543fb2317c91d28e28d779daab6e8bc1a1f96260 */
/* loaded from: classes4.dex */
public interface RuntimeHost extends SocketProtector, RetryHandler, dev.epro.slowdns.SocketProtector {
    void onActive(String str);

    void onClientRegion(String str);

    void onDialing(String str);

    void onError(String str);

    void onListening(int i);

    void onReconnectLimitReached(int i);

    void onRetry(int i, int i2);

    void onState(String str);

    void onTrafficRateLimits(long j, long j2);

    @Override // dev.epro.xray.SocketProtector, dev.epro.slowdns.SocketProtector
    boolean protect(long j);
}
