# hcdump — Dump & Analisa HTTP Custom 8.1.5

Hasil bedah reverse-engineering **HTTP Custom (xyz.easypro.httpcustom) v8.1.5**
(versionCode 942) untuk riset interoperabilitas & referensi pengembangan **KlmpkVPN**.

> Laporan lengkap: **[ANALISIS-SLOWDNS-SSH.md](ANALISIS-SLOWDNS-SSH.md)**
> Analisa versi awal juga tersedia di repo [Andyyuda/KlmpkVPN](https://github.com/Andyyuda/KlmpkVPN) (`docs/reverse/`).

## Temuan utama (TL;DR)

- Seluruh engine inti dikompilasi menjadi **satu monolith Go** `libaio.so` (42,8 MB):
  **dnstt** (bamsoftware) untuk SlowDNS + **x/crypto/ssh** untuk SSH + **Xray-core** +
  wireguard-go + netstack gVisor + quic-go (fork Psiphon) + **uTLS**.
- **SlowDNS** = dnstt asli dengan 3 carrier (`DNSPacketConn` UDP-53 / `HTTPPacketConn` /
  `TLSPacketConn`) + **kalibrasi otomatis** (probe EDNS tier, cache, evidence, pilih mode).
  Multi-session (bonded/limited/configured) + startup timeout adaptif.
- **SSH** = client Go modern (`SSH-2.0-OpenSSH_8.9p1`), cipher `chacha20-poly1305`,
  `curve25519`, **ML-KEM-768 (post-quantum)**, keepalive `ping@openssh.com`,
  retry/reconnect policy dinamis, rate-limit dari server, payload & CONNECT + mode SSL
  dengan **fingerprint browser palsu (uTLS)**: chrome/safari/firefox/ios/360/qq.
- Lapisan Java hanya shell (gomobile bind `dev.epro.*` + obfuscator native
  `szepgyrk.*`); codec config = `libcodec.so` (`HcrNativeCodec.transform`,
  RegisterNatives dinamis); DB profil = SQLCipher.

## Struktur repo

| Path | Isi |
|---|---|
| `ANALISIS-SLOWDNS-SSH.md` | Laporan analisa lengkap (arsitektur, bukti, tabel pelajaran untuk KlmpkVPN) |
| `evidence/*.txt` | Bukti string mentah dari `libaio.so` (grep terkurasi — lihat tabel di bawah) |
| `jadx-api/*.java` | File hasil dekompilasi jadx: API surface gomobile & JNI (nama kelas/method asli) |
| `METODOLOGI.md` | Perintah persis yang dipakai untuk membedah — bisa diulang sendiri |

### Daftar evidence

| File | Isi |
|---|---|
| `libs-inventory.txt` | Daftar 11 library native (ukuran) + SHA256 base.apk & split |
| `cgo-slowdns-exports.txt` | 21 ekspor CGO `proxyslowdns_*` (Start/Stop/kalibrasi/multi-session) |
| `jni-gomobile-exports.txt` | 95 ekspor JNI `Java_dev_epro_*` (mobile/relay/slowdns/xray/session) |
| `slowdns-evidence.txt` | Path paket dnstt, struct kalibrasi, pesan "SlowDNS automatic session", dst |
| `ssh-evidence.txt` | Banner, cipher, KEX, MAC, keepalive, pesan error SSH |
| `payload-evidence.txt` | GET/CONNECT/407/Upgrade — penanganan payload & fronting di Go |
| `utls-evidence.txt` | Fingerprint uTLS yang tersedia (chrome/safari/ios/360/qq/...) |
| `xray-evidence.txt` | Paket & transport Xray-core tertanam (vless/vmess/trojan/finalmask/REALITY) |

## Catatan hukum

Dump ini hanya memuat **artefak analisa** (potongan string, API surface hasil dekompilasi
yang bersifat faktual-teknis, dan laporan) — **bukan** redistribusi APK atau binary
milik EasyPro. Analisa dilakukan atas APK yang di-upload sendiri oleh pemilik repo,
untuk keperluan interoperabilitas dan riset keamanan pribadi.
