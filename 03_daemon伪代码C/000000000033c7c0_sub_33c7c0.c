// sub_33c7c0 at 0x33c7c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33c7c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_60 = w1;
    x5 = *(void*)(x28 + 0x30);
    stack_40 = x5;
    w6 = *(uint64_t*)0x6aa484;
    if (((w6 >> 0) & 1) != 0) {
        x4 += 0x340;
        sub_32f190(x0, xzr, xzr, xzr);
        x0 = stack_58;
        w1 = stack_60;
        x5 = stack_40;
    }
    x27 = *(void*)(x5);
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        x0 = sub_36bbd0(x0, x1, x2, *(void*)(x5 + 0xb8));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
    }
    *(void*)(x5 + 0xb8) = x0;
    x27 = *(void*)(x0);
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbd0(x0, x1, x2, *(void*)(x0 + 0x30));
        *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x3;
    }
    *(void*)(x0 + 0xdb) = wzr;
    sub_339050(x0, 1, 2, x3, x4, x5);
    x3 = stack_58;
    *(void*)(x3 + 0xa8) = xzr;
    *(void*)(x3 + 0xb1) = wzr;
    x4 = *(void*)(x3);
    x4 += 0x3a0;
    *(void*)(x3 + 16) = x4;
    w0 = stack_60;
    if (((w0 >> 0) & 1) == 0) {
        x2 = stack_40;
        x4 = *(void*)(x2 + 0xd0);
        w5 = *(void*)(x4 + 16);
        x5 += 1;
        *(void*)(x4 + 16) = w5;
    } else {
        x2 = stack_40;
    }
    w4 = *(uint64_t*)0x6e55cb;
    if (((w4 >> 0) & 1) != 0) {
        x4 = *(uint64_t*)0x6e6108;
        if (w4 != 1) {
            w4 = *(void*)(x3 + 0xda);
            if (((w4 >> 0) & 1) == 0) {
label_33c8f4:
                w4 = *(void*)(x2 + 0x2a0);
                if (((w4 >> 0) & 1) != 0) {
                    sub_2f34c0();
                    x0 = stack_40;
                    *(void*)(x0 + 0x2a0) = wzr;
                    x2 = x0;
                    x3 = stack_58;
                }
            } else {
                w5 = *(void*)(x2 + 0x2a0);
                if (((w5 >> 0) & 1) == 0) {
                    sub_2f3490();
                    x0 = 1;
                    x1 = stack_40;
                    *(void*)(x1 + 0x2a0) = w0;
                    x2 = x1;
                    x3 = stack_58;
                } else {
                    if (((w4 >> 0) & 1) == 0) {
                        goto label_33c8f4;
                    }
                }
            }
        }
    }
    x0 = *(uint64_t*)0x6bd6c0;
    x2 = *(void*)(x2 + 0x110);
    if (w2 != w0) {
        sub_332c60();
        x3 = stack_58;
    }
    w2 = *(uint64_t*)0x6bd530;
    if (((w2 >> 0) & 1) != 0) {
        sub_3596d0();
        x3 = stack_58;
    } else {
        x1 = xzr;
        x0 = xzr;
    }
    if (x1 != 0) {
        sub_35a150(x0);
        x2 = stack_38;
        w3 = *(void*)(x2 + 0x350);
        if (w3 == 0) {
            x0 = x2 + 0x320;
            *(void*)(x0) = wzr;
        } else {
            x0 = x3 - 1;
            *(void*)(x2 + 0x350) = w0;
        }
        x0 = *(void*)(x2 + 0x108);
        x1 = x0 - 1;
        *(void*)(x2 + 0x108) = w1;
        if (w0 == 1) {
            w0 = *(void*)(x28 + 0xb1);
            if (((w0 >> 0) & 1) != 0) {
                x0 = -0x522;
                *(void*)(x28 + 16) = x0;
            }
        }
        x3 = stack_58;
    }
    x0 = x3 + 0x38;
    sub_369960(x0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

