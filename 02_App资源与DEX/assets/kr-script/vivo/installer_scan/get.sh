#!/system/bin/sh

UID=$(stat -c %u /data/data/com.android.packageinstaller)
iptables -C OUTPUT -m owner --uid-owner $UID -j REJECT 2>/dev/null && echo 0 || echo 1