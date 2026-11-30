// sub_304660 at 0x304660, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_304660()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x50;
        if (x17 <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_d0 = x30;
    stack_8 = x29;
    stack_b8[0] = xzr; stack_b8[1] = xzr;
    stack_d8 = x0;
    stack_e0 = x1;
    stack_e8 = x2;
    stack_5f = wzr;
    stack_80 = x28;
    x5 = *(void*)(x28 + 0x30);
    w5 = *(void*)(x5 + 0x120);
    if (((w5 >> 0) & 1) != 0) {
label_3046b0:
        x0 = stack_80;
        x0 = *(void*)(x0 + 0x30);
        *(void*)(x0 + 0x120) = wzr;
        x0 += 0x338;
        sub_3699f0(x0);
        x0 = stack_d8;
        x1 = stack_e0;
        x2 = stack_e8;
    } else {
        x5 += 0x624;
        w5 = *(uint64_t*)0x6e5624;
        if (w5 != 0) {
            goto label_3046b0;
        }
    }
    if (x2 == 0) {
        x5 = stack_80;
        x2 = xzr;
label_3047bc:
        stack_5e = w2;
        x3 = *(void*)(x5 + 0x30);
        x3 = *(void*)(x3 + 0x148);
        if (w3 == 0) {
            sub_306850(*(uint64_t*)0x6b8b38, xzr);
            x0 = stack_d8;
            x1 = stack_e0;
            w2 = stack_5e;
            x5 = stack_80;
        }
        x3 = *(uint64_t*)0x6bd6c0;
        x4 = *(void*)(x5 + 0x30);
        x4 = *(void*)(x4 + 0x110);
        if (w4 != w3) {
            sub_332c60(x3);
            x0 = stack_d8;
            x1 = stack_e0;
            w2 = stack_5e;
            x5 = stack_80;
        }
        x3 = 1;
        stack_5b = w3;
        x2 |= 2;
        stack_5e = w2;
        x3 = &sub_3049e0;
        x4 = sp + 0x5b;
        stack_90[0] = x3; stack_90[1] = x4;
        x3 = sp + 0x90;
        stack_c0 = x3;
        stack_5f = w2;
        x3 = *(uint64_t*)0x6e6108;
        if (w3 != 1) {
label_304880:
            w3 = *(uint64_t*)0x6e55cb;
            if (((w3 >> 0) & 1) == 0) {
                x3 = xzr;
                x4 = xzr;
            } else {
                if (/* Ne */ flags) {
                    x0 = *(void*)(x5 + 0x30);
                    w0 = *(void*)(x0 + 0x2a0);
                    stack_5c = w0;
                    w0 = *(void*)(x5 + 0xda);
                    sub_2f34b0(w0);
                    w0 = stack_8;
                    x1 = stack_80;
                    *(void*)(x1 + 0xda) = w0;
                    x2 = *(void*)(x1 + 0x30);
                    *(void*)(x2 + 0x2a0) = w0;
                    x0 = stack_d8;
                    x1 = stack_e0;
                    w2 = stack_5e;
                    x5 = stack_80;
                    w3 = stack_5c;
                    w4 = stack_5d;
                } else {
                    x3 = xzr;
                    x4 = xzr;
                }
            }
        } else {
            x3 = *(void*)(x5 + 0x30);
            w3 = *(void*)(x3 + 0x119);
            if (((w3 >> 0) & 1) == 0) {
                goto label_304880;
            } else {
                sub_2f3490();
                w0 = stack_8;
                x1 = stack_e0;
                x3 = x0;
                x4 = xzr;
                x0 = stack_d8;
            }
        }
        stack_70 = x0;
        x26 = sp + 0x70;
        (*x2)(x1, x1, x0, w3, w4);
        x1 = *(uint64_t*)0x6e6108;
        if (w1 != 1) {
            w0 = stack_5c;
label_30492c:
            w1 = *(uint64_t*)0x6e55cb;
            if (((w1 >> 0) & 1) != 0) {
                if (!(/* Eq */ flags)) {
                    w1 = stack_5d;
                    x2 = stack_80;
                    *(void*)(x2 + 0xda) = w1;
                    x1 = *(void*)(x2 + 0x30);
                    *(void*)(x1 + 0x2a0) = w0;
                    if (((w0 >> 0) & 1) == 0) {
                        sub_2f34c0();
                    }
                }
            }
        } else {
            w0 = stack_5c;
            if (((w0 >> 0) & 1) != 0) {
                goto label_30492c;
            } else {
                sub_2f34c0();
            }
        }
        stack_5b = wzr;
        w0 = stack_5e;
        if (((w0 >> 1) & 1) != 0) {
            x0 &= -3;
            stack_5e = w0;
            stack_5f = w0;
            x26 = stack_c0;
            (*x0)(*(void*)(x26));
            w0 = stack_5e;
        }
        if (((w0 >> 0) & 1) != 0) {
            x0 &= -2;
            stack_5f = w0;
            x26 = stack_b8;
            (*x0)(*(void*)(x26));
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x5 = stack_80;
        x6 = *(void*)(x5 + 0x158);
        x7 = *(void*)(x5 + 0x148)[0]; x8 = *(void*)(x5 + 0x148)[1];
        x8 += 1;
        if (x6 < x8 /* unsigned */) {
            x4 += 0x320;
            x0 = sub_366eb0(x7, x8, x6, 1);
            x5 = stack_80;
            x8 = x1;
            x7 = x0;
            x6 = x2;
            x0 = stack_d8;
            x1 = stack_e0;
            x2 = stack_e8;
        }
        x3 = x8 - 1;
        *(void*)(x7 + (x3 << 3)) = x2;
        if (x8 == 0) {
            sub_36bea0();
            sub_333a00();
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x2 = x5 + 0x148;
            w3 = *(uint64_t*)0x6e5aa0;
            if (((w3 >> 0) & 1) != 0) {
                stack_78 = x7;
                stack_60 = x8;
                stack_88 = x2;
                sub_362490(x2, x7, x2, x3, x4, x5, x6);
                x0 = stack_d8;
                x1 = stack_e0;
                x2 = stack_88;
                x5 = stack_80;
                x6 = stack_68;
                x7 = stack_78;
                x8 = stack_60;
            }
            *(void*)(x2) = x7;
            *(void*)(x5 + 0x150)[0] = x8; *(void*)(x5 + 0x150)[1] = x6;
            x2 = &sub_304a20;
            stack_a0 = x2;
            x2 += 0xff0;
            stack_a8[0] = x2; stack_a8[1] = x5;
            x2 = sp + 0xa0;
            stack_b8 = x2;
            x2 = 1;
            stack_5f = w2;
            goto label_3047bc;
        }
    }
}

