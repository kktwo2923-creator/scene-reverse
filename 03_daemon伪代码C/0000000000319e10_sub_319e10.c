// sub_319e10 at 0x319e10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_319e10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31a078:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x3 = x0 + 0x38;
    x4 = *(void*)(x3);
    if (x4 > x1) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = x1 - x4;
        x5 = *(void*)(x0 + 0x44);
        x6 = x0 + 0x20;
        x4 *= x5;
        *(void*)(x3) = x1;
        x3 = *(void*)(x6);
        if (x3 != 0) {
            x5 = xzr - x3;
            w7 = *(uint64_t*)0x6e55b0;
            if (((w7 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x7, [x6]");
                    x7 += x5;
                    __asm("stlxr w27, x7, [x6]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldaddal x5, x7, [x6]");
                x7 += x5;
            }
        }
        x5 = x0 + 0x30;
        x6 = *(void*)(x5);
        if (x6 != 0) {
            x7 = xzr - x6;
            w8 = *(uint64_t*)0x6e55b0;
            if (((w8 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x8, [x5]");
                    x8 += x7;
                    __asm("stlxr w27, x8, [x5]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldaddal x7, x8, [x5]");
                x8 += x7;
            }
        }
        w5 = *(void*)(x0 + 7);
        if (((w5 >> 0) & 1) != 0) {
label_319f20:
            w5 = *(void*)(x0 + 5);
            if (((w5 >> 0) & 1) != 0) {
                __asm("scvtf d0, x4");
                __asm("fmov d1, #0.25");
                __asm("fmul d0, d0, d1");
                __asm("fcvtzs x5, d0");
                x3 = x5 + x3;
            }
            x5 = x3 + x6;
            sub_31a090(x0, x4 - x5, x3);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            stack_68 = x0;
            stack_70 = x1;
            stack_20 = x4;
            x5 = *(void*)(x28 + 0x30);
            x7 = *(void*)(x5 + 0x108);
            x7 += 1;
            *(void*)(x5 + 0x108) = w7;
            x27 += 0x6d0;
            x5 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
            stack_40 = x7;
            stack_50 = x5;
            x8 = *(void*)(x28 + 0x30);
            stack_48 = x8;
            x2 = xzr;
            while (true) {
                if (x2 >= x7) {
                    break;
                } else {
                    stack_38 = x2;
                    stack_30 = x3;
                    x2 = *(void*)(x5 + (x2 << 3));
                    x27 = *(void*)(x2);
                    x3 = 0x1238;
                    x0 = sub_31a2a0(x2 + x3, x1, x2, x3, x4, x5, x6);
                    __asm("ubfx x2, x0, #0x0, #0x8");
                    if (w2 > 1 /* unsigned */) {
                        if (w2 > 3 /* unsigned */) {
                            if (w2 != 4) {
                                goto label_31a064;
                            } else {
                                w3 = *(uint64_t*)0x6e55b0;
                                if (((w3 >> 0) & 1) == 0) {
                                    x3 += 0xbf8;
                                    while (true) {
                                        __asm("ldaxr x4, [x3]");
                                        x4 += x1;
                                        __asm("stlxr w27, x4, [x3]");
                                        if (x27 == 0) break;
                                    }
                                } else {
                                    x3 += 0xbf8;
                                    __asm("ldaddal x1, x4, [x3]");
                                    x4 += x1;
                                }
                                x4 = stack_28;
                                x6 = x4 + x1;
                                x3 = stack_30;
label_319f58:
                                x9 = stack_38;
                                x2 = x9 + 1;
                                x0 = stack_68;
                                x1 = stack_70;
                                x4 = stack_20;
                                x5 = stack_50;
                                x7 = stack_40;
                                x8 = stack_48;
                                continue;
                            }
                        } else {
                            x4 = stack_30;
                            x3 = x4 + x1;
                            x6 = stack_28;
                            goto label_319f58;
                        }
                    } else {
                        if (w2 != 0) {
                            x4 = stack_28;
                            x6 = x4 + x1;
                            x3 = stack_30;
                        } else {
                            x6 = stack_28;
                            x3 = stack_30;
                        }
                        goto label_319f58;
                    }
                }
            }
            x5 = *(void*)(x8 + 0x108);
            x7 = x5 - 1;
            *(void*)(x8 + 0x108) = w7;
            if (w5 == 1) {
                w5 = *(void*)(x28 + 0xb1);
                if (((w5 >> 0) & 1) != 0) {
                    x5 = -0x522;
                    *(void*)(x28 + 16) = x5;
                }
            }
            goto label_319f20;
        }
    }
label_31a064:
    sub_365130("lid hash state functionscalar has high bit set illegally/dev/cpuset/system-background/cpus/proc/sys/walt/sched_asymcap_b...", 0x20);
    goto label_31a078;
}

