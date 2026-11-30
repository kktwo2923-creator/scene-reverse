// sub_350110 at 0x350110, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_350110()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3502d4:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_3501dc:
    x2 = x3 + (x5 << 4);
    x0 = *(void*)(x2)[0]; x1 = *(void*)(x2)[1];
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    stack_80 = x1;
    x3 = x1;
    x4 = xzr;
    x5 = xzr;
    x6 = xzr;
    x7 = xzr;
    while (true) {
        if (x2 <= x4) {
            break;
        } else {
            x8 = x1;
            x9 = *(void*)(x1 + 8);
            if (x9 != 0) {
                x5 = x6 + x9;
                if (x6 > x5) {
                    goto label_3502c0;
                } else {
                    x7 += 1;
                    x1 = x4;
label_350144:
                    x8 += 16;
                    x9 = x1 + 1;
                    x6 = x5;
                    x1 = x8;
                    x5 = x4;
                    x4 = x9;
                    continue;
                }
            } else {
                x1 = x4;
                x4 = x5;
                x5 = x6;
                goto label_350144;
            }
        }
        break;
    }
    if (x7 == 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_88 = x2;
        stack_60 = x3;
        if (x7 != 1) {
label_3501f0:
            x0 = sub_3509e0(x0, x6);
            stack_48 = x0;
            stack_20 = x1;
            x5 = stack_60;
            x6 = stack_88;
            x7 = xzr;
            while (true) {
                if (x6 <= x7) {
                    break;
                } else {
                    x8 = *(void*)(x5)[0]; x9 = *(void*)(x5)[1];
                    __asm("csel x9, x9, x3, gt");
                    if (x2 != x8) {
                        stack_50 = x2;
                        stack_28 = x9;
                        sub_36c0b0(x2, x8, x9, x3, x4, x5, x6, x7);
                        x0 = stack_48;
                        x1 = stack_20;
                        x2 = stack_50;
                        x3 = stack_30;
                        x4 = stack_38;
                        x5 = stack_58;
                        x6 = stack_88;
                        x7 = stack_40;
                        x9 = stack_28;
                    }
                    x8 = x9 - x4;
                    x8 = x9 & ((int64_t)x8 >> 63);
                    x5 += 16;
                    x4 -= x9;
                    x2 += x8;
                    x3 -= x9;
                    x7 += 1;
                    continue;
                }
                break;
            }
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (x0 != 0) {
label_3501d4:
                if (x2 <= x5 /* unsigned */) {
                    sub_36bea0();
label_3502bc:
                    sub_36bea0();
label_3502c0:
                    sub_365130("", 0x1d);
                    goto label_3502d4;
                } else {
                    goto label_3501dc;
                }
            } else {
                if (x2 <= x5 /* unsigned */) {
                    goto label_3502bc;
                } else {
                    x4 = x3 + (x5 << 4);
                    x4 = *(void*)(x4);
                    x7 = *(void*)(x28)[0]; x8 = *(void*)(x28)[1];
                    if (x4 < x7 /* unsigned */) {
                        goto label_3501d4;
                    } else {
                        if (x4 < x8 /* unsigned */) {
                            goto label_3501f0;
                        } else {
                            goto label_3501d4;
                        }
                    }
                }
            }
        }
    }
}

