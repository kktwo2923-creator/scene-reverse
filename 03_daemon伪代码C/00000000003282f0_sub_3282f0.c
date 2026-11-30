// sub_3282f0 at 0x3282f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3282f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_328678:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_3285c0:
    x2 = x1 + 0xdd0;
    x3 = stack_50;
    *(void*)(x2 + (x0 << 3)) = x3;
    x0 = *(void*)(x1 + 0xdc8);
    x0 += 1;
    *(void*)(x1 + 0xdc8) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    stack_58 = w2;
    x27 = *(void*)(x1);
    x27 = *(void*)(x0);
    x3 = x1 + 0x63;
    stack_30 = x3;
    w4 = *(void*)(x3);
    __asm("ubfx x4, x4, #0x0, #0x8");
    if (w4 != 1) {
        if (w4 != 2) {
label_32863c:
            sub_365130("", 0x29);
label_32864c:
            sub_36bea0(0x400000);
label_328654:
            sub_365130("nger 1039 i32 SetGpuMaxFreq Unsupported processor!\nSetGpuMinFreq Unsupported processor!\ncmd package compile -m speed-pro...", 0x23);
label_328664:
            sub_365130("", 0x37);
            goto label_328678;
        } else {
            w4 = *(void*)(x1 + 0x60);
            if (w4 != 0) {
label_32862c:
                sub_365130("", 0x29);
                goto label_32863c;
            }
        }
    } else {
        w4 = *(void*)(x1 + 0x65);
        if (((w4 >> 0) & 1) != 0) {
            goto label_328664;
        } else {
            w4 = *(void*)(x1 + 0x60);
            if (w4 != 0) {
                goto label_328654;
            } else {
                w4 = *(void*)(x1 + 0x58);
                x27 = x0 + 0x10000;
                w5 = *(void*)(x27 + 0x140);
                if (w5 != w4) {
                    goto label_328654;
                } else {
                    x4 = *(void*)(x1 + 0x20);
                    x4 = xzr - x4;
                    x5 = 0x10160;
                    x5 = x0 + x5;
                    w6 = *(uint64_t*)0x6e65b0;
                    if (((w6 >> 0) & 1) == 0) {
                        while (true) {
                            __asm("ldaxr x6, [x5]");
                            x6 += x4;
                            __asm("stlxr w27, x6, [x5]");
                            if (x27 == 0) break;
                        }
                    } else {
                        __asm("ldaddal x4, x6, [x5]");
                        x6 += x4;
                    }
                    x4 = *(void*)(x1 + 0x18);
                    x5 = *(uint64_t*)0x6d9f78;
                    x27 = *(void*)(x5);
                    __asm("lsr x6, x4, #0x1a");
                    if (x6 >= 0x400000 /* unsigned */) {
                        goto label_32864c;
                    } else {
                        x5 = *(void*)(x5 + (x6 << 3));
                        x27 = *(void*)(x5);
                        x6 = x5 + 0x10000;
                        __asm("ubfx x7, x4, #0x10, #0xa");
                        __asm("ubfx x4, x4, #0xd, #0x3");
                        x8 = 1;
                        __asm("lsl x4, x8, x4");
                        x6 += x7;
                        __asm("mvn x4, x4");
                        w8 = *(uint64_t*)0x6e65b0;
                        if (((w8 >> 0) & 1) == 0) {
                            while (true) {
                                __asm("ldaxrb w9, [x6]");
                                x8 = x9 & x4;
                                __asm("stlxrb w27, w8, [x6]");
                                if (x27 == 0) break;
                            }
                        } else {
                            __asm("mvn x27, x4");
                            __asm("ldclralb w27, w8, [x6]");
                        }
                        x6 = *(void*)(x1 + 0x68);
                        x6 -= 16;
                        if (x6 <= 0x1f0 /* unsigned */) {
                            x6 = 0x10c00;
                            x5 += x6;
                            x5 += x7;
                            w6 = *(uint64_t*)0x6e65b0;
                            if (((w6 >> 0) & 1) == 0) {
                                while (true) {
                                    __asm("ldaxrb w7, [x5]");
                                    x6 = x7 & x4;
                                    __asm("stlxrb w27, w6, [x5]");
                                    if (x27 == 0) break;
                                }
                            } else {
                                __asm("mvn x27, x4");
                                __asm("ldclralb w27, w6, [x5]");
                            }
                        }
                    }
                }
            }
        }
    }
    stack_50 = x1;
    x2 = *(void*)(x1 + 0x20);
    stack_28 = x2;
    __asm("lsl x1, x2, #0xd");
    x0 += 0xa80;
    sub_330740();
    w2 = stack_58;
    stack_24 = w2;
    if (w2 == 0) {
        x2 = stack_28;
        x0 += 0xa70;
        sub_330740(x0, xzr - (x2 << 13));
    }
    x0 += 0xdc0;
    sub_3307c0();
    w1 = stack_24;
    if (w1 != 0) {
        if (w1 != 1) {
            if (w1 == 2) {
                x27 = *(void*)(x0);
                x1 = x0 + 0x20;
                x2 = stack_28;
                x2 = xzr - (x2 << 13);
                w3 = *(uint64_t*)0x6e65b0;
                if (((w3 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr x3, [x1]");
                        x3 += x2;
                        __asm("stlxr w27, x3, [x1]");
                        if (x27 == 0) break;
                    }
                } else {
                    __asm("ldaddal x2, x3, [x1]");
                    x3 += x2;
                }
            }
        } else {
            x27 = *(void*)(x0);
            x1 = x0 + 0x18;
            x2 = stack_28;
            x2 = xzr - (x2 << 13);
            w3 = *(uint64_t*)0x6e65b0;
            if (((w3 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x3, [x1]");
                    x3 += x2;
                    __asm("stlxr w27, x3, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldaddal x2, x3, [x1]");
                x3 += x2;
            }
        }
    } else {
        x27 = *(void*)(x0);
        x1 = x0 + 16;
        x2 = stack_28;
        x2 = xzr - (x2 << 13);
        w3 = *(uint64_t*)0x6e65b0;
        if (((w3 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr x3, [x1]");
                x3 += x2;
                __asm("stlxr w27, x3, [x1]");
                if (x27 == 0) break;
            }
        } else {
            __asm("ldaddal x2, x3, [x1]");
            x3 += x2;
        }
    }
    x0 += 0xdc0;
    sub_330890();
    x1 = stack_48;
    x1 = stack_50;
    x1 = *(void*)(x1 + 0x18)[0]; x2 = *(void*)(x1 + 0x18)[1];
    sub_32bd20(x1 + 8);
    x1 = stack_30;
    *(void*)(x1) = wzr;
    x1 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x1 + 0xd0);
    if (x1 == 0) {
label_3285dc:
        x0 = stack_48;
        x27 = x0 + 0x18000;
        x1 = *(void*)(x27 + 0xb10);
        x27 = x0 + 0x18000;
        x2 = *(void*)(x27 + 0xae0);
        x1 -= x2;
        x27 = x0 + 0x18000;
        *(void*)(x27 + 0xb10) = x1;
        x27 = x0 + 0x18000;
        x1 = *(void*)(x27 + 0xaf8);
        x2 = stack_50;
        *(void*)(x2) = x1;
        x27 = x0 + 0x18000;
        *(void*)(x27 + 0xaf8) = x2;
    } else {
        x0 = *(void*)(x1 + 0xdc8);
        if (x0 >= 0x80) {
            goto label_3285dc;
        } else {
            if (/* AboveEq */ flags) {
                sub_36bea0(x0, 0x80);
                goto label_32862c;
            } else {
                goto label_3285c0;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

