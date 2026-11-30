// sub_3209b0 at 0x3209b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3209b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    *(void*)(x0 + 0x98) = x1;
    x3 = x0 + 0x68;
    x4 = x0 + 0xa0;
    x5 = x0 + 0x70;
    x6 = x0 + 0xa8;
    x7 = x0 + 0x80;
    *(void*)(x3) = x1;
    x3 = *(void*)(x4);
    *(void*)(x5) = x3;
    x3 = *(void*)(x4);
    *(void*)(x0 + 0x78) = x3;
    x3 = *(void*)(x6);
    *(void*)(x7) = x3;
    x3 = -1;
    *(void*)(x0 + 0x58) = x3;
    w3 = *(uint64_t*)0x6bd530;
    if (((w3 >> 0) & 1) != 0) {
        x0 = sub_3596d0(x0, x1);
        x2 = x0;
        x0 = x1;
        x1 = stack_40;
    } else {
        x0 = xzr;
        x2 = xzr;
    }
    if (x0 != 0) {
        stack_20 = x2;
        x3 = x0;
        x4 = x1;
        sub_35aa60(x2, x3, x4);
        x3 = stack_20;
        w4 = *(void*)(x3 + 0x350);
        if (w4 == 0) {
            x0 = x3 + 0x320;
            *(void*)(x0) = wzr;
        } else {
            x0 = x4 - 1;
            *(void*)(x3 + 0x350) = w0;
        }
        x0 = *(void*)(x3 + 0x108);
        x1 = x0 - 1;
        *(void*)(x3 + 0x108) = w1;
        if (w0 == 1) {
            w0 = *(void*)(x28 + 0xb1);
            if (((w0 >> 0) & 1) != 0) {
                x0 = -0x522;
                *(void*)(x28 + 16) = x0;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

