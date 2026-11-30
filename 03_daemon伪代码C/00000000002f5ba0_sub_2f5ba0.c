// sub_2f5ba0 at 0x2f5ba0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f5ba0(int64_t x0, int64_t x1)
{
    stack_8 = x0;
    if (x1 != 0) {
        w2 = *(void*)(x0);
        if (w2 == 0x2d) {
label_2f5bbc:
            x1 -= 1;
            x2 = xzr - x1;
            __asm("asr x2, x2, #0x3f");
            x2 &= 1;
            x0 += x2;
        } else {
            if (w2 == 0x2b) {
                goto label_2f5bbc;
            }
        }
    }
    if (x1 < 2) {
        x3 = xzr;
        x2 = xzr;
        x4 = 0x5e;
    } else {
        w2 = *(void*)(x0);
        if (w2 != 0x30) {
            x3 = xzr;
            x2 = xzr;
            x4 = 0x5e;
        } else {
            w2 = *(void*)(x0 + 1);
            x2 |= 0x20;
            __asm("ubfx x2, x2, #0x0, #0x8");
            if (w2 == 0x62) {
label_2f5c08:
                __asm("cset x2, eq");
                x3 = 2;
                x4 = 0x30;
            } else {
                if (w2 == 0x6f) {
                    goto label_2f5c08;
                } else {
                    if (w2 != 0x78) {
                        x3 = xzr;
                        x2 = xzr;
                        x4 = 0x5e;
                    } else {
                        goto label_2f5c08;
                    }
                }
            }
        }
    }
    while (true) {
        if (x3 >= x1) {
            goto label_2f5ccc;
        } else {
            w5 = *(void*)(x0 + x3);
            x6 = x5;
            if (w6 < 0x30 /* unsigned */) {
label_2f5c70:
                if (((w2 >> 0) & 1) == 0) {
label_2f5c94:
                    if (w6 != 0x5f) {
                        if (w4 == 0x5f) {
                            goto label_2f5cc4;
                        } else {
                            x4 = 0x21;
label_2f5c4c:
                            x3 += 1;
                            continue;
                        }
                    } else {
                        if (w4 != 0x30) {
                            break;
                        } else {
                            x4 = 0x5f;
                            goto label_2f5c4c;
                        }
                    }
                } else {
                    x5 |= 0x20;
                    __asm("ubfx x5, x5, #0x0, #0x8");
                    if (w5 < 0x61 /* unsigned */) {
                        goto label_2f5c94;
                    } else {
                        if (w5 > 0x66 /* unsigned */) {
                            goto label_2f5c94;
                        } else {
label_2f5c8c:
                            x4 = 0x30;
                            goto label_2f5c4c;
                        }
                    }
                }
            } else {
                if (w6 <= 0x39 /* unsigned */) {
                    goto label_2f5c8c;
                } else {
                    goto label_2f5c70;
                }
            }
        }
    }
    x0 = xzr;
    return x0;
label_2f5cc4:
    x0 = xzr;
    return x0;
label_2f5ccc:
    __asm("cset x0, ne");
    return x0;
}

