// sub_346d30 at 0x346d30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_346d30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_70 = x30;
    stack_8 = x29;
    x0 += 0x800;
    sub_30b8d0();
    w1 = *(uint64_t*)0x6e6958;
    if (((w1 >> 0) & 1) != 0) {
        sub_334430("", 14);
    }
    x27 += 0x630;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    if (x4 < 16) {
label_346d98:
        x0 += 0x808;
        x1 = 0x20;
        x0 = sub_3329c0(x0, x1, x1);
        if (x0 != 0x20) {
label_346dc0:
            x3 = 1;
            x0 += 0x808;
            x1 = 0x20;
            sub_347060(x0, x1, x1, w3);
        } else {
            x0 = xzr;
            x1 = xzr;
label_346fb4:
            if (x0 < 0x20) {
label_346fa0:
                x3 += 0x808;
                w4 = *(void*)(x3 + x0);
                x1 |= x4;
                x0 += 1;
                goto label_346fb4;
            }
            __asm("ubfx x3, x1, #0x0, #0x8");
            if (w3 == 0) {
                goto label_346dc0;
            } else {
            }
        }
    } else {
        x0 = xzr;
        x1 = xzr;
        while (true) {
            if (x0 < 8) {
                w5 = *(void*)(x3 + x0);
                x1 |= x5;
                x0 += 1;
                continue;
            } else {
                break;
            }
            break;
        }
        __asm("ubfx x5, x1, #0x0, #0x8");
        if (w5 == 0) {
            goto label_346d98;
        } else {
            x5 = x3 + 8;
            x0 = xzr;
            x1 = xzr;
            while (true) {
                if (x0 < 8) {
                    w6 = *(void*)(x5 + x0);
                    x1 |= x6;
                    x0 += 1;
                    continue;
                } else {
                    break;
                }
                break;
            }
            __asm("ubfx x5, x1, #0x0, #0x8");
            if (w5 == 0) {
                goto label_346d98;
            } else {
                x0 = xzr;
                while (true) {
                    if (x0 < x4) {
                        w1 = *(void*)(x3 + x0);
                        x2 = x0 & -0x20;
                        x2 = x0 - x2;
                        x5 += 0x808;
                        w6 = *(void*)(x5 + x2);
                        x1 = x6 ^ x1;
                        *(void*)(x5 + x2) = w1;
                        x0 += 1;
                        continue;
                    } else {
                        break;
                    }
                    break;
                }
            }
        }
    }
    x27 += 0x808;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x27 += 0x818;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    stack_40[0] = x1; stack_40[1] = x2;
    stack_50[0] = x3; stack_50[1] = x4;
    x1 = stack_40[0]; x2 = stack_40[1];
    x3 = stack_50[0]; x4 = stack_50[1];
    stack_8[0] = x1; stack_8[1] = x2;
    stack_18[0] = x3; stack_18[1] = x4;
    x0 += 0x828;
    sub_302d30();
    x1 += 0x808;
    *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
    *(void*)(x1 + 16)[0] = xzr; *(void*)(x1 + 16)[1] = xzr;
    x1 = *(uint64_t*)0x6b9630;
    if (x1 != 0) {
        while (true) {
            x3 = *(uint64_t*)0x6b9638;
            if (x3 == 0) {
                goto label_346f68;
            } else {
                stack_38 = xzr;
                while (true) {
label_346e90:
                    x27 += 0x948;
                    w3 = *(void*)(x27)[0]; w4 = *(void*)(x27)[1];
                    if (w4 > w3 /* unsigned */) {
                        x4 = x3 + 1;
                        *(uint64_t*)0x6e6948 = w4;
                        x3 &= 0x1f;
                        x4 += 0x828;
                        x3 = *(void*)(x4 + (x3 << 3));
                    } else {
                        x3 = xzr;
                    }
                }
label_346ecc:
                __asm("rev x3, x3");
                stack_38 = x3;
                x27 += 0x630;
                x0 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
                x4 = 8;
                __asm("csel x2, x4, x3, gt");
                x1 = sp + 0x38;
                if (x0 != x1) {
                    sub_36c0b0(x0, x1, x2);
                    x2 = stack_60;
                    x4 = 8;
                }
                x27 += 0x630;
                x3 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
                if (x2 > x5 /* unsigned */) {
                    goto label_346f9c;
                } else {
                    x5 -= x2;
                    x6 = *(uint64_t*)0x6b9640;
                    x7 = x2 - x6;
                    x6 -= x2;
                    x27 += 0x638;
                    *(void*)(x27)[0] = x5; *(void*)(x27)[1] = x6;
                    x5 = x2 & ((int64_t)x7 >> 63);
                    x3 += x5;
                    w5 = *(uint64_t*)0x6e5aa0;
                    if (w5 != 0) {
                        sub_36bbd0(x0, x1, x2, x3, x4, *(uint64_t*)0x6b9630);
                        *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x5;
                    }
                    *(uint64_t*)0x6b9630 = x3;
                    continue;
                }
                break;
            }
            break;
        }
    }
label_346e3c:
    x1 = 1;
    x0 += 0x800;
    sub_30bda0(x0, w1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_346e84:
    x0 += 0x828;
    sub_302dc0();
    goto label_346e90;
    if (/* BelowEq */ flags) {
        goto label_346e84;
    }
    goto label_346ecc;
label_346f68:
    x27 += 0x638;
    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        sub_36bbc0(x0, *(uint64_t*)0x6b9630);
        *(void*)(x25) = x1;
    }
    *(uint64_t*)0x6b9630 = xzr;
    goto label_346e3c;
label_346f9c:
    sub_36bea0();
    goto label_346fa0;
}

