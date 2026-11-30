// sub_3651c0 at 0x3651c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3651c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_36529c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_19 = w3;
            sub_369b70(x0, x1, w2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            w3 = stack_19;
            x4 = stack_20;
            continue;
        }
    }
label_365214:
    w7 = *(uint64_t*)0x6e6aa0;
    if (w7 != 0) {
        x27 = x5 + 0x2f8;
        x7 = *(void*)(x27)[0]; x8 = *(void*)(x27)[1];
        x0 = sub_36bbf0();
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x8;
        *(void*)(x25 + 16)[0] = x0; *(void*)(x25 + 16)[1] = x7;
    }
    x27 = x5 + 0x2f8;
    *(void*)(x27)[0] = x0; *(void*)(x27)[1] = x1;
    *(void*)(x6 + 0xb0) = w2;
    *(void*)(x5 + 0x310) = w3;
    *(void*)(x5 + 0x308) = x4;
    x1 = *(void*)(x5 + 0x108);
    x2 = x1 - 1;
    *(void*)(x5 + 0x108) = w2;
    if (w1 == 1) {
        w1 = *(void*)(x28 + 0xb1);
        if (((w1 >> 0) & 1) != 0) {
            x1 = -0x522;
            *(void*)(x28 + 16) = x1;
        }
    }
    x0 += 0x348;
    sub_369970();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x5 = *(void*)(x28 + 0x30);
    x6 = *(void*)(x5 + 0x108);
    x6 += 1;
    *(void*)(x5 + 0x108) = w6;
    x5 = *(void*)(x28 + 0x30);
    x6 = *(void*)(x5 + 0xb8);
    x27 = *(void*)(x6);
    x7 = x6 + 0x90;
    w7 = *(void*)(x7);
    x7 |= 0x1000;
    x8 = 0x1002;
    if (w7 != w8) {
        sub_365130(" 未能获取进程ID, /sys/devices/platform/install-bulk-secondaryam get-standby-bucket /available_frequencies/core_ctl/global_stat...", 0x14);
        goto label_36529c;
    }
    goto label_365214;
}

