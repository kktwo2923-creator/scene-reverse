// sub_344c30 at 0x344c30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_344c30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = w0;
    x1 = x0 ^ 1;
    x0 += 0x5a0;
    sub_30b8d0(x0, w1);
    w1 = *(uint64_t*)0x6bd618;
    w2 = stack_23;
    x1 ^= x2;
    if (((w1 >> 0) & 1) == 0) {
        x0 += 0x5a0;
        sub_30bda0();
        x29 = stack_8;
        x30 = stack_0;
        return w0;
    } else {
        *(uint64_t*)0x6bd618 = w2;
        w0 = stack_38;
        if (((w0 >> 0) & 1) == 0) {
            x0 += 0x5a0;
            sub_30bda0();
        } else {
            x1 = *(uint64_t*)0x6bd630;
            stack_24 = w1;
            x27 += 0x620;
            x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
            if (x3 != 0) {
                x4 = x3;
                *(void*)(x3 + 0xa0) = xzr;
                x3 = *(uint64_t*)0x6bd608;
                if (x3 == 0) {
                    *(uint64_t*)0x6bd600 = x2;
                } else {
                    *(void*)(x3 + 0xa0) = x2;
                }
                *(uint64_t*)0x6bd608 = x4;
                x2 = *(uint64_t*)0x6bd610;
                x2 += x1;
                *(uint64_t*)0x6bd610 = w2;
            }
            x27 += 0x620;
            *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
            *(uint64_t*)0x6bd630 = wzr;
            x0 += 0x5a0;
            sub_30bda0();
            x0 = stack_24;
            while (true) {
label_344d74:
                if (w0 == 0) {
                    x3 = xzr;
                } else {
                    x3 += 0x5f0;
                    w3 = *(uint64_t*)0x6bd5f0;
                    __asm("cset x3, ne");
                }
            }
label_344d98:
        }
        x29 = stack_8;
        x30 = stack_0;
        return w0;
    }
label_344d58:
    stack_24 = w0;
    sub_33be00(xzr, xzr, xzr);
    x3 = stack_24;
    x0 = x3 - 1;
    goto label_344d74;
    if (((w3 >> 0) & 1) != 0) {
        goto label_344d58;
    }
    goto label_344d98;
}

