// sub_333740 at 0x333740, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_333740()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3339e4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    x1 = *(void*)(x0 + 0x28);
    x27 = *(void*)(x1);
    w5 = *(uint64_t*)0x6e5aa0;
    if (w5 != 0) {
        sub_36bbc0(x0, x1, x2, x3, x4, *(void*)(x1 + 0x18));
        *(void*)(x25) = x5;
    }
    *(void*)(x1 + 0x18) = xzr;
    x5 = *(void*)(x1 + 0x20);
    w6 = *(uint64_t*)0x6e5aa0;
    if (w6 != 0) {
        sub_36bbe0(x0, x1, x2, x3, x4, x5, *(void*)(x0 + 0x28), *(void*)(x1 + 0x20));
        *(void*)(x25) = x5;
        *(void*)(x25 + 8)[0] = x6; *(void*)(x25 + 8)[1] = x7;
    }
    *(void*)(x0 + 0x28) = x5;
    *(void*)(x1 + 0x20) = xzr;
    w5 = *(void*)(x1);
    if (((w5 >> 0) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x1;
        x5 = *(void*)(x28 + 0x30);
        x6 = *(void*)(x5 + 0x108);
        x6 += 1;
        *(void*)(x5 + 0x108) = w6;
        x5 = *(void*)(x28 + 0x30);
        stack_50 = x5;
        x6 = *(void*)(x5 + 0xd0);
        stack_70 = x6;
        x7 = *(void*)(x6 + 0x70)[0]; x8 = *(void*)(x6 + 0x70)[1];
        if (x7 != x8) {
label_3337fc:
            w7 = *(uint64_t*)0x6e5aa0;
            if (w7 != 0) {
                x0 += 0xf00;
                sub_30e8b0();
                x1 = stack_68;
                x5 = stack_50;
                x6 = stack_70;
            }
            *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
            *(void*)(x1 + 16)[0] = xzr; *(void*)(x1 + 16)[1] = xzr;
            *(void*)(x1 + 0x20)[0] = xzr; *(void*)(x1 + 0x20)[1] = xzr;
            x0 = *(void*)(x6 + 0x68)[0]; x7 = *(void*)(x6 + 0x68)[1];
            x7 += 1;
            x2 = *(void*)(x6 + 0x78);
            if (x2 < x7 /* unsigned */) {
                x4 += 0x7e0;
                sub_366eb0(x0, x7, x2, 1);
                x5 = stack_70;
                *(void*)(x5 + 0x78) = x2;
                w6 = *(uint64_t*)0x6e5aa0;
                if (w6 != 0) {
                    x0 = sub_36bbd0(x0, x1, *(void*)(x5 + 0x68));
                    *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
                }
                *(void*)(x5 + 0x68) = x0;
                x6 = x5;
                x7 = x1;
                x1 = stack_68;
                x5 = stack_50;
            }
            *(void*)(x6 + 0x70) = x7;
            x2 = x7 - 1;
            w3 = *(uint64_t*)0x6e5aa0;
            if (w3 != 0) {
                sub_36bbd0(x0, x1, x2, *(void*)(x0 + (x2 << 3)));
                *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x3;
            }
            *(void*)(x0 + (x2 << 3)) = x1;
            x0 = *(void*)(x5 + 0x108);
            x1 = x0 - 1;
            *(void*)(x5 + 0x108) = w1;
            if (w0 == 1) {
                w0 = *(void*)(x28 + 0xb1);
                if (((w0 >> 0) & 1) != 0) {
                    x0 = -0x522;
                    *(void*)(x28 + 16) = x0;
                }
            }
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 = xzr;
            x2 = xzr;
            while (true) {
                x3 = *(void*)(x6 + 0x68)[0]; x4 = *(void*)(x6 + 0x68)[1];
                x7 = *(void*)(x6 + 0x78);
                if (x4 <= ((uint64_t)x7 >> 1)) {
                    break;
                } else {
                    x4 -= 1;
                    x7 = *(void*)(x3 + (x4 << 3));
                    w8 = *(uint64_t*)0x6e5aa0;
                    if (w8 != 0) {
                        x8 = *(void*)(x3 + (x4 << 3));
                        sub_36bbc0();
                        *(void*)(x25) = x8;
                    }
                    *(void*)(x3 + (x4 << 3)) = xzr;
                    x3 = *(void*)(x6 + 0x78);
                    if (x3 < x4 /* unsigned */) {
                        goto label_3339dc;
                    } else {
                        *(void*)(x6 + 0x70) = x4;
                        if (x0 == 0) {
                            x0 = x7;
                        } else {
                            x27 = *(void*)(x2);
                            w3 = *(uint64_t*)0x6e5aa0;
                            if (w3 != 0) {
                                sub_36bbd0(x0, x1, x2, *(void*)(x2 + 0x20));
                                *(void*)(x25)[0] = x7; *(void*)(x25)[1] = x3;
                            }
                            *(void*)(x2 + 0x20) = x7;
                        }
                        x2 = x7;
                        continue;
                    }
                }
            }
            stack_60 = x0;
            x0 += 0x670;
            sub_30b8d0(x0, x1, x2);
            x1 = stack_58;
            x27 = *(void*)(x1);
            x2 = *(uint64_t*)0x6bd678;
            w3 = *(uint64_t*)0x6e5aa0;
            if (w3 != 0) {
                sub_36bbf0(x0, x1, x2, *(void*)(x1 + 0x20), *(uint64_t*)0x6bd678);
                *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x3;
                x3 = stack_60;
                *(void*)(x25 + 16)[0] = x3; *(void*)(x25 + 16)[1] = x4;
            } else {
                x3 = stack_60;
            }
            x0 += 0x670;
            sub_30bda0(x0, x1, x2, x3);
            x1 = stack_68;
            x5 = stack_50;
            x6 = stack_70;
            goto label_3337fc;
        }
    }
label_3339dc:
    sub_36bea0();
    goto label_3339e4;
}

