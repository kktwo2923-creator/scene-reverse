// sub_338b90 at 0x338b90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_338b90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_338d1c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_338bdc:
    stack_58 = x0;
    stack_60 = x1;
    stack_68 = w2;
    stack_40 = x5;
    w3 = *(uint64_t*)0x6bd530;
    if (((w3 >> 0) & 1) != 0) {
        x0 = sub_3596d0();
        x3 = x1;
        x4 = x0;
        x0 = stack_58;
    } else {
        x3 = xzr;
        x4 = xzr;
    }
    sub_339050(x0, 4, 1, x3, x4);
    x0 = stack_30;
    if (x0 != 0) {
        sub_35a4b0(stack_38, x0, stack_58, stack_60);
        x4 = stack_38;
        w5 = *(void*)(x4 + 0x350);
        if (w5 == 0) {
            x3 = x4 + 0x320;
            *(void*)(x3) = wzr;
        } else {
            x3 = x5 - 1;
            *(void*)(x4 + 0x350) = w3;
        }
        x3 = *(void*)(x4 + 0x108);
        x5 = x3 - 1;
        *(void*)(x4 + 0x108) = w5;
        if (w3 == 1) {
            w3 = *(void*)(x28 + 0xb1);
            if (((w3 >> 0) & 1) != 0) {
                x3 = -0x522;
                *(void*)(x28 + 16) = x3;
            }
        }
    }
    x3 = stack_40;
    sub_345470(*(void*)(x3 + 0xd0), stack_58, stack_68);
    sub_3652d0();
    x3 = stack_40;
    x4 = *(void*)(x3 + 0x108);
    x5 = x4 - 1;
    *(void*)(x3 + 0x108) = w5;
    if (w4 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x3 = x0 + 0x90;
    w4 = *(void*)(x3);
    x4 &= -0x1001;
    x5 = *(void*)(x28 + 0x30);
    x6 = *(void*)(x5 + 0x108);
    x6 += 1;
    *(void*)(x5 + 0x108) = w6;
    x5 = *(void*)(x28 + 0x30);
    if (w4 != 4) {
        w2 = *(void*)(x3);
        x27 = *(void*)(x28);
        x2 = x28 + 0x90;
        sub_365130("a power of 2minpc or maxpc invalidargument list too longcannot allocate memoryremote address changedprotocol not availab...", 0x16, *(void*)(x2));
        goto label_338d1c;
    }
    goto label_338bdc;
}

