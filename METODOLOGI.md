# METODOLOGI — Cara membedah HTTP Custom 8.1.5

Langkah persis yang dipakai untuk menghasilkan seluruh isi repo ini. Semua bisa diulang
di Linux x86_64 dengan `unzip`, `strings`, `openjdk-21`, dan [jadx](https://github.com/skylot/jadx).

## 1. Ekstraksi (file unduhan berformat APKM, bukan APK biasa)

```bash
# APKM = zip berisi base.apk + split APK
unzip -o "HTTP Custom 8.1.5.apk" -d apk_raw        # → apk_raw/base.apk, split_config.arm64_v8a.apk
unzip -o apk_raw/base.apk -d base                  # → 5 dex + resources + assets
unzip -o apk_raw/split_config.arm64_v8a.apk -d arm64  # → lib/arm64-v8a/*.so
```

Identitas: `xyz.easypro.httpcustom`, versionName 8.1.5, versionCode 942
(`apk_raw/apk+.json`).

## 2. Dekompilasi Java

```bash
jadx --no-res --no-debug-info -d out apk_raw/base.apk
```

Kelas penting (API surface, tidak di-obfuscate):

```
out/sources/dev/epro/httpcustom/protocol/shared/slowdns/SlowDns.java   # wrapper JNI (native)
out/sources/dev/epro/slowdns/Slowdns.java                              # gomobile: start*/stop/isReady/kalibrasi
out/sources/dev/epro/relay/{Relay,ClientSession,RuntimeHost}.java      # SSH engine
out/sources/dev/epro/mobile/{Mobile,ClientSession}.java                # session master (runConfig/startConfig)
out/sources/dev/epro/xray/Xray.java                                    # Xray-core Controller
out/sources/dev/epro/httpcustom/protocol/ssh/HcrNativeCodec.java       # codec config (native)
```

Catatan: badan logika app di-obfuscate menjadi dispatcher native
(`h.prnup.fnruxh.szepgyrk.longktebfdic0(<seed>)` + `private static native int
xxxx(Object[])`), sehingga grep logika di Java tidak berguna — kuncinya di binary Go.

## 3. Analisa binary Go (`libaio.so`, 42.8 MB)

Go binary tidak bisa strip symbol type-nya, jadi `strings` langsung membuahkan nama
paket/struct/fungsi:

```bash
SO=arm64/lib/arm64-v8a/libaio.so

# Pemetaan JNI & CGO
strings -a $SO | grep -oE "Java_dev_epro_[A-Za-z_0-9]+" | sort -u
strings -a $SO | grep -oE "_cgoexp_[a-f0-9]+_proxy[a-z]+" | sed -E 's/_cgoexp_[a-f0-9]+_//' | sort | uniq -c

# Identifikasi komponen
strings -a $SO | grep -E "bamsoftware|dnstt\.git|turbotunnel"        # → dnstt (SlowDNS)
strings -a $SO | grep -E "SSH-2.0|chacha20-poly1305@|ssh-userauth"   # → x/crypto/ssh
strings -a $SO | grep -E "xray-core|finalmask|REALITY|fakedns"       # → Xray-core
strings -a $SO | grep -E "hellochrome|hellofirefox|hellosafari"      # → uTLS
strings -a $SO | grep -oE "Noise_[A-Za-z0-9_]+"                      # → wireguard-go
strings -a $SO | grep -E "pkg/tcpip"                                 # → gVisor netstack
```

Output kurasi dari perintah di atas ada di [`evidence/`](evidence/).

## 4. Menelusuri kalibrasi SlowDNS

```bash
strings -a $SO | grep -E "slowdns\.calibration|SlowDNS automatic|calibration largest|EDNS response tier"
# → struct calibrationChoice/Quality/Cache/ResponseEvidence + pesan probe
```

## 5. Codec & obfuscator native (opsional, lanjutan)

- `libcodec.so` (107 KB): punya `JNI_OnLoad` → `RegisterNatives` dinamis untuk
  `HcrNativeCodec.transform`. Tidak ada class-path di string (di-build stripped).
- Jika ingin membaca **config user terenkripsi** (payload/bug/kredensial di SQLCipher),
  pakai alat: https://github.com/kralonur/multi-vpn-decryptor-rs

## 6. Tools

| Tool | Versi | Untuk |
|---|---|---|
| jadx | 1.5.0 (JRE 21) | dekompilasi dex → java |
| binutils `strings` | — | bukti string binary native |
| unzip | — | pembongkaran APKM/APK |
| multi-vpn-decryptor-rs | (opsional) | decrypt config terenkripsi |
