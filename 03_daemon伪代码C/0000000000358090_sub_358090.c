// sub_358090 at 0x358090, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_358090()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35816c:
            sub_369af0(x0, x1, x2, x30);
            continue;
        }
    }
label_3580e8:
    *(void*)(x1 + 0x18) = x2;
    x1 = *(void*)(x2);
    x0 += 0xbc0;
    sub_30bda0(x0, x1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8);
    x0 += 0xbc0;
    sub_30b8d0(x0, x1);
    x1 = stack_30;
    x0 = *(void*)(x1 + 0x18);
    if (x0 != 0) {
        sub_358220(x0, *(void*)(x1 + 8));
        x1 = stack_30;
    }
    x2 = *(uint64_t*)0x6bdbd0;
    if (x2 == 0) {
        x0 += 0xbc0;
        sub_30bda0();
        x1 += 0xba8;
        x0 = sub_312ca0(0x10000, x1, "", 12);
        x1 = stack_30;
        *(void*)(x1 + 0x18) = x0;
        if (x0 == 0) {
            sub_365130("core_ctl/global_state/proc/mali/dvfs_enable/dev/memcg/system/uid_/walt/up_rate_limit_us/adaptive_hispeed_freq 0 mtk-cl-k...", 0x14);
            goto label_35816c;
        }
    } else {
        goto label_3580e8;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

