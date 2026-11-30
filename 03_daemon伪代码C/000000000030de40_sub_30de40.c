// sub_30de40 at 0x30de40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30de40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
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
    stack_40 = x30;
    stack_8 = x29;
    w4 = *(uint64_t*)0x6e5c60;
    if (((w4 >> 0) & 1) != 0) {
        x4 = *(uint64_t*)0x6e5c68;
        x5 = *(void*)(x28 + 0x98);
        if (x5 == x4) {
            x4 = *(uint64_t*)0x6e5c78;
            x4 += x1;
            *(uint64_t*)0x6e5c78 = x4;
        }
    }
    w4 = *(uint64_t*)0x6bd531;
    if (((w4 >> 0) & 1) != 0) {
        stack_48 = x0;
        stack_50 = x1;
        w4 = *(uint64_t*)0x6bd530;
        if (((w4 >> 0) & 1) != 0) {
            x0 = sub_3596d0(x0, x1, x2);
            x2 = stack_58;
            x3 = x1;
            x4 = x0;
            x0 = stack_48;
            x1 = stack_50;
        } else {
            x3 = xzr;
            x4 = xzr;
        }
        if (x3 != 0) {
            stack_30 = x4;
            sub_3565c0(x4, x3, x0, x2);
            x4 = stack_30;
            w5 = *(void*)(x4 + 0x350);
            if (w5 == 0) {
                x1 = x4 + 0x320;
                *(void*)(x1) = wzr;
            } else {
                x1 = x5 - 1;
                *(void*)(x4 + 0x350) = w1;
            }
            x1 = *(void*)(x4 + 0x108);
            x2 = x1 - 1;
            *(void*)(x4 + 0x108) = w2;
            if (w1 == 1) {
                w1 = *(void*)(x28 + 0xb1);
                if (((w1 >> 0) & 1) != 0) {
                    x1 = -0x522;
                    *(void*)(x28 + 16) = x1;
                }
            }
            x0 = stack_48;
            x1 = stack_50;
        }
    }
    x2 = *(uint64_t*)0x6e6118;
    if (w2 != 0) {
        if (x1 == 0) {
            x0 &= -16;
            sub_329640();
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

