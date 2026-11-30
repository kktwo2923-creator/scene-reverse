// sub_3377c0 at 0x3377c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3377c0()
{
    stack_70 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0x108);
    x3 += 1;
    *(void*)(x2 + 0x108) = w3;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0xd0);
    x4 = *(void*)(x3 + 0x9b8);
    if (x4 == 0) {
        x0 += 0x660;
        sub_30b8d0(x0, x1, x2, x3);
        x1 = stack_60;
label_3378ac:
        x27 = x1 + 0x9b8;
        x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
        if (x5 < ((uint64_t)x6 >> 1)) {
            x5 = *(uint64_t*)0x6bd668;
            if (x5 != 0) {
                x6 = *(void*)(x5 + 8);
                w7 = *(uint64_t*)0x6e5aa0;
                if (w7 != 0) {
                    x8 = *(void*)(x5 + 8);
                    sub_36bbe0(x0, x1, x2, x3, x4, x5, x6, *(uint64_t*)0x6bd668);
                    *(void*)(x25) = x6;
                    *(void*)(x25 + 8)[0] = x7; *(void*)(x25 + 8)[1] = x8;
                }
                *(uint64_t*)0x6bd668 = x6;
                *(void*)(x5 + 8) = xzr;
                x27 = x1 + 0x9b0;
                x0 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
                x6 += 1;
                x2 = *(void*)(x1 + 0x9c0);
                if (x2 < x6 /* unsigned */) {
                    x4 += 0xae0;
                    sub_366eb0(x0, x6, x2, 1, x4, x5);
                    x5 = stack_60;
                    *(void*)(x5 + 0x9c0) = x2;
                    w6 = *(uint64_t*)0x6e5aa0;
                    if (w6 != 0) {
                        x0 = sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x5 + 0x9b0));
                        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x6;
                    }
                    *(void*)(x5 + 0x9b0) = x0;
                    x5 = stack_58;
                    x6 = x1;
                    x1 = stack_60;
                }
                *(void*)(x1 + 0x9b8) = x6;
                x6 -= 1;
                w7 = *(uint64_t*)0x6e5aa0;
                if (w7 != 0) {
                    sub_36bbd0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x0 + (x6 << 3)));
                    *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x7;
                }
label_3378a8:
                *(void*)(x0 + (x6 << 3)) = x5;
                goto label_3378ac;
            }
        }
        x0 += 0x660;
        sub_30bda0();
        x1 = stack_60;
        x2 = *(void*)(x1 + 0x9b8);
        if (x2 == 0) {
            x0 += 0x260;
            sub_30e0a0();
            x1 = stack_60;
            x27 = x1 + 0x9b0;
            x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
            x4 = *(void*)(x1 + 0x9c0);
            x3 += 1;
            if (x4 < x3 /* unsigned */) {
                stack_58 = x0;
                x4 += 0xae0;
                sub_366eb0(x2, x3, x4, 1);
                x5 = stack_60;
                *(void*)(x5 + 0x9c0) = x2;
                w6 = *(uint64_t*)0x6e5aa0;
                if (w6 != 0) {
                    x0 = sub_36bbd0(x0, x1, *(void*)(x5 + 0x9b0));
                    *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
                }
                *(void*)(x5 + 0x9b0) = x0;
                x3 = x1;
                x2 = x0;
                x0 = stack_58;
                x1 = x5;
            }
            *(void*)(x1 + 0x9b8) = x3;
            x3 -= 1;
            w4 = *(uint64_t*)0x6e5aa0;
            if (w4 != 0) {
                x0 = sub_36bbd0(x0, x1, x2, x3, *(void*)(x2 + (x3 << 3)));
                *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x4;
            }
            *(void*)(x2 + (x3 << 3)) = x0;
        }
        x2 = stack_50;
        x3 = x1;
    }
    x27 = x3 + 0x9b0;
    x4 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
    x6 = x5 - 1;
    if (x5 <= x6 /* unsigned */) {
label_3378a4:
        sub_36bea0();
        goto label_3378a8;
    }
    x0 = *(void*)(x4 + (x6 << 3));
    w5 = *(uint64_t*)0x6e5aa0;
    if (w5 != 0) {
        sub_36bbc0(x0, x1, x2, x3, x4, *(void*)(x4 + (x6 << 3)));
        *(void*)(x25) = x5;
    }
    *(void*)(x4 + (x6 << 3)) = xzr;
    x4 = *(void*)(x3 + 0x9c0);
    if (x4 < x6 /* unsigned */) {
label_3378a0:
        sub_36bea0();
        goto label_3378a4;
    }
    *(void*)(x3 + 0x9b8) = x6;
    x3 = *(void*)(x0 + 0x20);
    if (x3 != 0) {
        sub_365130("", 0x2a);
        goto label_3378a0;
    }
    x1 = *(void*)(x2 + 0x108);
    x3 = x1 - 1;
    *(void*)(x2 + 0x108) = w3;
    if (w1 == 1) {
        w1 = *(void*)(x28 + 0xb1);
        if (((w1 >> 0) & 1) != 0) {
            x1 = -0x522;
            *(void*)(x28 + 16) = x1;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

