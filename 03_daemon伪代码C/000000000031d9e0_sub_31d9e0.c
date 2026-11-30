// sub_31d9e0 at 0x31d9e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31d9e0()
{
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e55b3;
    if (((w2 >> 0) & 1) != 0) {
        sub_365130("", 0x2c);
    } else {
        w2 = *(uint64_t*)0x6e5600;
        if (w2 == 2) {
label_31dbbc:
            sub_365130("", 0x32);
            sub_365130("", 0x2c);
        } else {
            x2 = *(void*)(x0 + 0x68);
            x3 = *(void*)(x0 + 0x18);
            x1 -= x3;
            w4 = *(void*)(x0 + 0x5c);
            x2 -= 16;
            x1 *= x4;
            if (x2 > 0x1f0 /* unsigned */) {
                x3 = *(void*)(x0 + 0x48);
                x27 = *(void*)(x3);
                x2 = x3 + ((uint64_t)x1 >> 35);
label_31da64:
                __asm("ubfx x3, x1, #0x20, #0x3");
                x4 = 1;
                __asm("lsl x3, x4, x3");
                w5 = *(uint64_t*)0x6e55b0;
                if (((w5 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxrb w6, [x2]");
                        x5 = x6 | x3;
                        __asm("stlxrb w27, w5, [x2]");
                        if (x27 == 0) break;
                    }
                } else {
                    __asm("ldsetalb w3, w5, [x2]");
                }
                x2 = *(void*)(x0 + 0x68);
                x2 -= 16;
                if (x2 > 0x1f0 /* unsigned */) {
label_31dafc:
                    x1 = *(void*)(x0 + 0x18);
                    x2 = *(uint64_t*)0x6d8f78;
                    x27 = *(void*)(x2);
                    __asm("lsr x3, x1, #0x1a");
                    if (x3 >= 0x400000 /* unsigned */) {
                        sub_36bea0(0x400000);
label_31dbac:
                        sub_36bea0(0x3f);
label_31dbb4:
                        sub_36bea0(0x3f);
                        goto label_31dbbc;
                    } else {
                        x2 = *(void*)(x2 + (x3 << 3));
                        x27 = *(void*)(x2);
                        x3 = 0x10400;
                        x2 += x3;
                        __asm("ubfx x3, x1, #0x10, #0xa");
                        w5 = *(void*)(x2 + x3);
                        __asm("ubfx x1, x1, #0xd, #0x3");
                        __asm("lsl x1, x4, x1");
                        x4 = x5 & x1;
                        x2 += x3;
                        __asm("ubfx x3, x4, #0x0, #0x8");
                        if (w3 == 0) {
                            w3 = *(uint64_t*)0x6e55b0;
                            if (((w3 >> 0) & 1) == 0) {
                                while (true) {
                                    __asm("ldaxrb w4, [x2]");
                                    x3 = x4 | x1;
                                    __asm("stlxrb w27, w3, [x2]");
                                    if (x27 == 0) break;
                                }
                            } else {
                                __asm("ldsetalb w1, w3, [x2]");
                            }
                        }
                        x1 = *(void*)(x28 + 0x30);
                        x1 = *(void*)(x1 + 0xd0);
                        x0 = *(void*)(x0 + 0x68);
                        x27 = *(void*)(x1);
                        x2 = *(void*)(x1 + 0x1a98);
                        x0 = x2 + x0;
                        *(void*)(x1 + 0x1a98) = x0;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                } else {
                    __asm("lsr x2, x1, #0x23");
                    x5 = *(void*)(x0 + 0x18);
                    x6 = 0x1f80;
                    x5 += x6;
                    x27 = *(void*)(x5);
                    if (x2 >= 0x3f /* unsigned */) {
                        goto label_31dbac;
                    } else {
                        x1 = x5 + ((uint64_t)x1 >> 35);
                        w2 = *(uint64_t*)0x6e55b0;
                        if (((w2 >> 0) & 1) == 0) {
                            while (true) {
                                __asm("ldaxrb w5, [x1]");
                                x2 = x5 | x3;
                                __asm("stlxrb w27, w2, [x1]");
                                if (x27 == 0) break;
                            }
                        } else {
                            __asm("ldsetalb w3, w2, [x1]");
                        }
                        goto label_31dafc;
                    }
                }
            } else {
                __asm("lsr x2, x1, #0x23");
                x4 = 0x1f80;
                x3 += x4;
                x27 = *(void*)(x3);
                if (x2 >= 0x3f /* unsigned */) {
                    goto label_31dbb4;
                } else {
                    x2 = x3 + 0x40;
                    x2 += ((uint64_t)x1 >> 35);
                    goto label_31da64;
                }
            }
        }
    }
}

