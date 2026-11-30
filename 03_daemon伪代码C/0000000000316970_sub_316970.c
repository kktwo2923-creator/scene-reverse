// sub_316970 at 0x316970, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_316970()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0xa0;
        if (x17 <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    x20 = sp - 0x120;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    stack_110 = xzr;
    stack_42 = wzr;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    x4 += 1;
    *(void*)(x3 + 0x108) = w4;
    x3 = *(void*)(x28 + 0x30);
    stack_b8 = x28;
    x4 = *(void*)(x3);
    if (x28 == x4) {
label_316a54:
        x0 = *(void*)(x3 + 0x108);
        x1 = x0 - 1;
        *(void*)(x3 + 0x108) = w1;
        if (w0 == 1) {
            x0 = stack_b8;
            w1 = *(void*)(x0 + 0xb1);
            if (((w1 >> 0) & 1) != 0) {
                x1 = -0x522;
                *(void*)(x0 + 16) = x1;
            }
        }
        return x0;
    } else {
        x4 = *(void*)(x3 + 0x108);
        if (w4 > 1) {
            goto label_316a54;
        } else {
            x5 = *(void*)(x3 + 0x100);
            if (x5 != 0) {
                goto label_316a54;
            } else {
                x4 -= 1;
                *(void*)(x3 + 0x108) = w4;
                if (!(/* Ne */ flags)) {
                    w3 = *(void*)(x28 + 0xb1);
                    if (((w3 >> 0) & 1) != 0) {
                        x3 = -0x522;
                        *(void*)(x28 + 16) = x3;
                    }
                }
                x3 = *(void*)(x28 + 0x188);
                if (x3 != 0) {
                    stack_b0 = x28;
                    w4 = *(uint64_t*)0x6e5aa0;
                    if (w4 != 0) {
                        sub_36bbc0(x0, x1, x2, x3, *(void*)(x28 + 0x188));
                        *(void*)(x25) = x4;
                    }
                    x4 = stack_b0;
                    *(void*)(x4 + 0x188) = xzr;
                    x5 = &sub_317150;
                    stack_c0 = x5;
                    stack_c8[0] = x4; stack_c8[1] = x3;
                    x4 = sp + 0xc0;
                    stack_110 = x4;
                    x4 = 1;
                    stack_42 = w4;
                }
                stack_108 = x3;
                stack_44 = w2;
                stack_90 = x1;
                stack_88 = x0;
                while (true) {
label_316a98:
                    x0 = sub_316820();
                    if (((w0 >> 0) & 1) != 0) {
                        x0 = sub_323c20();
                        xzr = x0 + 1;
                        __asm("cset x0, ne");
                    } else {
                        x0 = xzr;
                    }
                }
label_316ab8:
                x0 += 0xb20;
                sub_349f00(x0, xzr, xzr, xzr, 13);
                x5 = stack_108;
                __asm("cset x5, ne");
                x0 = sub_316820(stack_88, stack_90, stack_44, x3, x4, w5);
                if (((w0 >> 0) & 1) == 0) {
                    x0 += 0xb20;
                    sub_34a270(x0, xzr, xzr);
                    w0 = stack_43;
                    if (((w0 >> 0) & 1) != 0) {
                        stack_42 = wzr;
                        x26 = stack_110;
                        (*x0)(*(void*)(x26));
                    }
                    return x0;
                } else {
                    x5 = *(uint64_t*)0x6e60c8;
                    if (w5 != 1) {
                        x5 = 2;
                        __asm("csel x5, x5, xzr, eq");
                    } else {
                        x5 = 1;
                    }
                    x0 += 0x380;
                    sub_349f00(x0, xzr, xzr, xzr, 13, x5);
                    x0 += 0x37c;
                    sub_349f00(x0, xzr, xzr, xzr, 13);
                    x5 = stack_88;
                    __asm("cset x6, eq");
                    *(uint64_t*)0x6bbb38 = w6;
                    w6 = *(uint64_t*)0x6bd530;
                    if (((w6 >> 0) & 1) != 0) {
                        sub_3596d0();
                        x5 = stack_88;
                    } else {
                        x1 = xzr;
                        x0 = xzr;
                    }
                    if (x1 != 0) {
                        sub_359a40(x0);
                        x2 = stack_98;
                        w3 = *(void*)(x2 + 0x350);
                        if (w3 == 0) {
                            x3 = x2 + 0x320;
                            *(void*)(x3) = wzr;
                        } else {
                            x3 -= 1;
                            *(void*)(x2 + 0x350) = w3;
                        }
                        x3 = *(void*)(x2 + 0x108);
                        x4 = x3 - 1;
                        *(void*)(x2 + 0x108) = w4;
                        if (w3 == 1) {
                            w3 = *(void*)(x28 + 0xb1);
                            if (((w3 >> 0) & 1) != 0) {
                                x3 = -0x522;
                                *(void*)(x28 + 16) = x3;
                            }
                        }
                        x5 = stack_88;
                    }
                    x27 += 0x6d0;
                    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
                    stack_80 = x4;
                    stack_100 = x3;
                    x0 = xzr;
                    while (true) {
                        if (x0 >= x4) {
                            break;
                        } else {
                            x6 = *(void*)(x3 + (x0 << 3));
                            x7 = *(void*)(x6 + 0x38);
                            x27 = *(void*)(x7);
                            x7 += 0x8f0;
                            w7 = *(void*)(x7);
                            w8 = *(uint64_t*)0x6d8ea0;
                            if (w7 != w8) {
                                goto label_317018;
                            } else {
                                x7 = *(void*)(x6 + 0x1a90);
                                if (x7 == 0) {
                                    stack_78 = x0;
                                    x2 += 0xba0;
                                    sub_30e2d0(0x2000, 8, x2, x3, x4, x5, x6);
                                    w3 = *(uint64_t*)0x6e5aa0;
                                    if (w3 != 0) {
                                        x3 = stack_a0;
                                        x0 = sub_36bbd0(x0, x1, x2, x3, *(void*)(x3 + 0x1a90));
                                        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x4;
                                    } else {
                                        x3 = stack_a0;
                                    }
                                    *(void*)(x3 + 0x1a90) = x0;
                                    x0 = stack_78;
                                    x3 = stack_100;
                                    x4 = stack_80;
                                    x5 = stack_88;
                                }
                                x0 += 1;
                                continue;
                            }
                        }
                    }
                    sub_3188a0();
                    x0 += 0x90;
                    sub_3699f0(x0);
                    x0 = *(uint64_t*)0x6e5630;
                    x27 += 0xbac;
                    *(void*)(x27)[0] = w0; *(void*)(x27)[1] = w0;
                    x1 = *(uint64_t*)0x6e5634;
                    if (w1 < w0) {
                        *(uint64_t*)0x6bbbac = w1;
                    }
                    x0 += 0x9c8;
                    x0 = *(uint64_t*)0x6e69c8;
                    x27 += 0xbd8;
                    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = x0;
                    x0 = stack_70;
                    sub_36c7b0(x0);
                    x0 = stack_8;
                    stack_68 = x0;
                    *(uint64_t*)0x6bbbb8 = x0;
                    stack_48 = wzr;
                    stack_50 = xzr;
                    stack_58[0] = xzr; stack_58[1] = xzr;
                    x0 = &sub_317100;
                    x1 = sp + 0x48;
                    stack_f0[0] = x0; stack_f0[1] = x1;
                    x0 = sp + 0xf0;
                    sub_3699f0(x0);
                    x0 = stack_60;
                    x1 = *(uint64_t*)0x6bbc10;
                    x1 = x0 + x1;
                    *(uint64_t*)0x6bbc10 = x1;
                    x1 = *(uint64_t*)0x6bbc18;
                    x0 += x1;
                    *(uint64_t*)0x6bbc18 = x0;
                    x0 += 0xa0;
                    sub_3699f0(x0);
                    sub_319740();
                    w0 = *(uint64_t*)0x6e55b0;
                    if (((w0 >> 0) & 1) == 0) {
                        x6 = 1;
                        x7 += 0xba8;
                        while (true) {
                            __asm("ldaxr w8, [x7]");
                            x8 += x6;
                            __asm("stlxr w27, w8, [x7]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x6 = 1;
                        x7 += 0xba8;
                        __asm("ldaddal w6, w8, [x7]");
                        x8 += x6;
                    }
                    x0 += 0x960;
                    sub_31fd00(x0, stack_68, *(uint64_t*)0x6e5630, stack_88, stack_90, stack_44);
                    x0 += 0xe00;
                    sub_319b40(x0, 1, stack_68);
                    x0 = stack_70;
                    if (x0 != 0) {
                        sub_344c30(xzr);
                        x0 = stack_70;
                    }
                    x1 += 0xae0;
                    w2 = *(uint64_t*)0x6bbae0;
                    __asm("ubfx x2, x2, #0x0, #0x8");
                    if (w2 != 0) {
                        x2 = 1;
                        *(void*)(x1) = wzr;
                        x0 += 0xa8;
                        sub_338140(x0, x1, w2);
                        x0 = stack_70;
                    }
                    x1 = 1;
                    x2 += 0x600;
                    *(uint64_t*)0x6e5600 = w1;
                    w1 = *(uint64_t*)0x6e5600;
                    if (w1 != 1) {
                        __asm("cset x1, eq");
                    } else {
                        x1 = 1;
                    }
                    x0 = -1;
                    *(uint64_t*)0x6bbaa0 = w0;
                    sub_31a6f0(w0, w1);
                    sub_31dbe0();
                    x0 = 1;
                    x1 += 0x604;
                    *(uint64_t*)0x6e5604 = w0;
                    x0 = *(void*)(x28 + 0x30);
                    x1 = *(void*)(x0 + 0x108);
                    x1 += 1;
                    x0 = *(void*)(x28 + 0x30);
                    sub_36c7b0(x0, w1);
                    x0 = stack_58;
                    x1 = *(uint64_t*)0x6bbbb0;
                    x2 = stack_8;
                    x0 = x2 - x0;
                    x0 *= x1;
                    x1 = *(uint64_t*)0x6bbc10;
                    x1 = x0 + x1;
                    *(uint64_t*)0x6bbc10 = x1;
                    x1 = *(uint64_t*)0x6bbc18;
                    x0 += x1;
                    *(uint64_t*)0x6bbc18 = x0;
                    x0 = &sub_317060;
                    stack_d8 = x0;
                    x0 = sp + 0x68;
                    x1 = sp + 0x48;
                    stack_e0[0] = x0; stack_e0[1] = x1;
                    x0 = sp + 0xd8;
                    sub_3699f0(x0);
                    x0 += 0x37c;
                    sub_34a270(x0, xzr, xzr);
                    x0 = stack_a8;
                    x1 = *(void*)(x0 + 0x108);
                    x2 = x1 - 1;
                    *(void*)(x0 + 0x108) = w2;
                    if (w1 == 1) {
                        w3 = *(void*)(x28 + 0xb1);
                        if (((w3 >> 0) & 1) != 0) {
                            x3 = -0x522;
                            *(void*)(x28 + 16) = x3;
                        }
                    }
                    x0 = stack_70;
                    if (x0 != 0) {
                        x0 += 0xc0;
                        sub_369970();
                    }
                    x0 += 0xb20;
                    sub_34a270(x0, xzr, xzr);
                    w0 = stack_43;
                    if (((w0 >> 0) & 1) != 0) {
                        stack_42 = wzr;
                        x26 = stack_110;
                        (*x0)(*(void*)(x26));
                    }
                    return x0;
                }
            }
        }
    }
label_316a8c:
    x0 = stack_88;
    x1 = stack_90;
    w2 = stack_44;
    goto label_316a98;
    if (((w0 >> 0) & 1) != 0) {
        goto label_316a8c;
    }
    goto label_316ab8;
label_317018:
    sub_365130(" %wSchedulerImport Error Import File Not Found![sched_ext]rejected，不含钉核目标 cpu/sys/fs/cgroup/system/FreqExpr Parser Error...", 0x14);
    sub_333a00();
    return x0;
}

