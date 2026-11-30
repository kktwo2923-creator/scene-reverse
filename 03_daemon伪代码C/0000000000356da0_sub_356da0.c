// sub_356da0 at 0x356da0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_356da0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_356fc4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_356e04:
    x4 = stack_40;
    w5 = *(void*)(x4 + 0x28);
    if (w5 == 0x14) {
label_356e1c:
        x5 = 1;
    } else {
        if (w5 != 3) {
            __asm("cset x5, eq");
        } else {
            goto label_356e1c;
        }
    }
    if (((w5 >> 0) & 1) == 0) {
        w6 = *(void*)(x3 + 0x59);
        x6 &= -5;
        *(void*)(x3 + 0x59) = w6;
    } else {
        w6 = *(void*)(x3 + 0x59);
        x6 |= 4;
        *(void*)(x3 + 0x59) = w6;
    }
    w4 = *(void*)(x4 + 0x28);
    *(void*)(x3 + 0x58) = w4;
    *(void*)(x3)[0] = x0; *(void*)(x3)[1] = x1;
    x4 = *(void*)(x3 + 0x20);
    *(void*)(x3 + 16) = x4;
    *(void*)(x3 + 0x20) = xzr;
    x4 = *(void*)(x3 + 0x30);
    *(void*)(x3 + 0x28)[0] = x4; *(void*)(x3 + 0x28)[1] = xzr;
    if (((w5 >> 0) & 1) != 0) {
        x1 = x4;
        x1 += 16;
        x2 = *(void*)(x4);
        x0 = sub_367bd0(*(void*)(x3 + 16), x1, x2);
        x2 = stack_68;
        *(void*)(x2)[0] = x0; *(void*)(x2)[1] = x1;
        if (x0 != 0) {
            x0 = sub_352240(x0, x1, *(void*)(x0 + 16), *(void*)(x2 + 16), 1);
            if (w0 != 0) {
                x0 = stack_68;
            } else {
                x3 = stack_38;
                x0 = stack_68;
                *(void*)(x0 + 0x20) = x3;
            }
            x2 = x0;
        } else {
            x3 = stack_38;
            *(void*)(x2 + 16) = x3;
        }
        x3 = x2;
    }
    sub_356a80(x3, xzr, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x1 = *(void*)(x0)[0]; x2 = *(void*)(x0)[1];
    x3 = *(void*)(x0 + 0x20);
    if (x3 == 0) {
        sub_356fe0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x0;
        stack_40 = x1;
        x1 = *(void*)(x0 + 0x48);
        x0 = sub_367bd0(x3, x1, x2);
        if (x0 == 0) {
            x0 = stack_68;
            w2 = *(void*)(x0 + 0x59);
            __asm("cset x3, eq");
            if (((w2 >> 1) & 1) != 0) {
                x4 = stack_50;
                x5 = stack_40;
            } else {
                x4 = stack_50;
                x5 = *(void*)(x4 + 0x30);
                w5 = *(void*)(x5 + 0x118);
                if (((w5 >> 0) & 1) == 0) {
                    x5 = stack_40;
                } else {
                    x5 = stack_40;
                    w6 = *(void*)(x5 + 0x28);
                    if (w6 == 0x14) {
                        x3 = xzr;
                    }
                }
            }
            if ((w2 & 3) == 0) {
label_356f48:
                if (x5 != 0) {
                    sub_352000(stack_48, *(void*)(x5 + 4), w2);
                    w2 = stack_37;
                    x0 = stack_68;
                    x4 = stack_50;
                }
                x27 = *(void*)(x4);
            } else {
                if (((w3 >> 0) & 1) != 0) {
                    goto label_356f48;
                }
            }
            if (/* Eq */ flags) {
                sub_365130("", 0x11);
label_356fa8:
                x2 = stack_50;
                x27 = *(void*)(x2);
                sub_365130("", 15);
                goto label_356fc4;
            } else {
                *(void*)(x0 + 0x20) = xzr;
                sub_356fe0();
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        } else {
            x3 = stack_68;
            x4 = *(void*)(x3 + 16);
            x5 = *(void*)(x3 + 0x20);
            if (x5 != x4) {
                goto label_356e04;
            } else {
                x4 = *(void*)(x3 + 0x28)[0]; x5 = *(void*)(x3 + 0x28)[1];
                if (x5 == x4) {
                    goto label_356fa8;
                } else {
                    goto label_356e04;
                }
            }
        }
    }
}

