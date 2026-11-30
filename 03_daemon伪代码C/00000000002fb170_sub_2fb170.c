// sub_2fb170 at 0x2fb170, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fb170()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fb454:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_2fb280:
    sub_2f9cd0(stack_78, 0x80000, xzr);
    if (x1 == 0) {
        x1 = stack_50;
        x2 = x0;
        x3 = xzr;
        x4 = xzr;
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x27 += 0xac0;
        x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    if (x1 != 0x11000) {
label_2fb3fc:
        sub_336a30(x0, x1);
        sub_336fb0("", 0x1e);
        sub_336d80(stack_80);
        sub_336fb0("", 6);
        sub_336d80(0x11000);
        sub_336c50();
        sub_336ab0();
        sub_3650f0("", 0x25);
        goto label_2fb454;
    }
    stack_78 = x0;
    sub_2fb720(x0, 0x1000, x2, x0 + 0x1000, 0x10000, x2 - 0x1000);
    if (x2 != 0) {
        x0 = xzr;
        x1 = xzr;
        x4 = x3;
        x3 = x2;
        x2 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_48 = x0;
        if (x1 != 1) {
            if (x1 != 2) {
label_2fb3dc:
                sub_3650f0("", 0x19);
label_2fb3ec:
                sub_36bea0();
label_2fb3f0:
                sub_36bea0();
label_2fb3f4:
                sub_36bea0(x0, 0x1000);
                goto label_2fb3fc;
            } else {
                if (x0 > 0x1000 /* unsigned */) {
label_2fb3d4:
                    sub_36bea0(x0, 0x1000);
                    goto label_2fb3dc;
                } else {
                    x3 = 0x1000;
                    x3 -= x0;
                    x4 = stack_78;
                    x5 = x4 + x0;
                    x6 = 9;
                    __asm("csel x2, x6, x3, gt");
                    x1 = "ZLTaQ9sLp";
                    if (x1 != x5) {
                        sub_36c0b0(x5, x1, x2);
                        x0 = stack_48;
                        x2 = stack_38;
                        x4 = stack_78;
                    }
                    xzr = x2 + x0;
                    if (xzr == 0) {
                        sub_36bea0();
                        goto label_2fb3d4;
                    } else {
                        sub_2f9cd0(x4, 0x80000, xzr);
                        if (x1 == 0) {
                            x1 = x0;
                            x2 = -1;
                            x3 = xzr;
                            x4 = xzr;
                            x0 = 2;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            x27 += 0xac0;
                            x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
                            x0 = xzr;
                            x1 = xzr;
                            x2 = xzr;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    }
                }
            }
        } else {
            if (x0 > 0x1000 /* unsigned */) {
                goto label_2fb3f4;
            } else {
                x3 = 0x1000;
                x3 -= x0;
                stack_58 = x3;
                x4 = stack_78;
                x5 = x4 + x0;
                stack_60 = x5;
                x6 = 0x12;
                __asm("csel x2, x6, x3, gt");
                x1 = "uMaxFreqByExpr /dev/memcg/apps/uid_memory.use_hierarchymin_freq_limit_level 0 mtktspmic-sysrst cm_mgr_perf_enable 1cm_mg...";
                if (x1 != x5) {
                    sub_36c0b0(x5, x1, x2);
                    x0 = stack_48;
                    x2 = stack_40;
                    x3 = stack_58;
                    x4 = stack_78;
                    x5 = stack_60;
                }
                xzr = x2 + x0;
                if (xzr == 0) {
                    goto label_2fb3f0;
                } else {
                    sub_2f9cd0(x4, 0x80000, xzr);
                    if (x1 != 0) {
                        x27 += 0xac0;
                        x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
                        x0 = xzr;
                        x1 = xzr;
                        x2 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        stack_50 = x0;
                        x3 = stack_58;
                        x4 = 0x13;
                        __asm("csel x2, x4, x3, gt");
                        x1 = "go_unsetenv missing";
                        x3 = stack_60;
                        if (x1 != x3) {
                            sub_36c0b0(x3, x1, x2);
                            x0 = stack_50;
                            x2 = stack_40;
                        }
                        x3 = stack_48;
                        xzr = x2 + x3;
                        if (xzr == 0) {
                            goto label_2fb3ec;
                        } else {
                            goto label_2fb280;
                        }
                    }
                }
            }
        }
    }
}

