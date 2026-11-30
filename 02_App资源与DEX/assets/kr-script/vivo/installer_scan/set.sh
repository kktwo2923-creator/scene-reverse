#!/system/bin/sh

UID=$(stat -c %u /data/data/com.android.packageinstaller)
virus=com.iqoo.secure/com.iqoo.secure.service.VirusScanService
a="-A"
pm_cmd="disable"
if [[ "$state" == '1' ]]; then
    a="-D"
    pm_cmd="enable"
fi
pm $pm_cmd $virus 2> /dev/null
iptables $a OUTPUT -m owner --uid-owner $UID -j REJECT
ip6tables $a OUTPUT -m owner --uid-owner $UID -j REJECT
iptables $a OUTPUT -m owner --uid-owner $UID -j DROP
ip6tables $a OUTPUT -m owner --uid-owner $UID -j DROP
# 改 /vendor/etc/vivo_config.ini 删 [vivo.software.aivirus] 才能彻底禁止，但麻烦