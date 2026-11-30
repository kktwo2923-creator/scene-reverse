// sub_33f150 at 0x33f150, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33f150()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33f3ac:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
label_33f1c8:
    stack_20 = x2;
    stack_28 = x4;
    if (x2 != 0) {
        if (((w1 >> 0) & 1) == 0) {
            sub_35a2c0(x4, x2, 1);
        } else {
            sub_35a2c0(x4, x2, 2);
        }
        x0 = stack_48;
    }
    sub_339050(x0, 2, 1);
    x0 = stack_20;
    if (x0 != 0) {
        x3 = stack_28;
        w4 = *(void*)(x3 + 0x350);
        if (w4 == 0) {
            x4 = x3 + 0x320;
            *(void*)(x4) = wzr;
        } else {
            x4 -= 1;
            *(void*)(x3 + 0x350) = w4;
        }
        x4 = *(void*)(x3 + 0x108);
        x5 = x4 - 1;
        *(void*)(x3 + 0x108) = w5;
        if (w4 == 1) {
            w3 = *(void*)(x28 + 0xb1);
            if (((w3 >> 0) & 1) != 0) {
                x3 = -0x522;
                *(void*)(x28 + 16) = x3;
            }
        }
    }
    x3 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x3 + 0xb8);
    x4 = xzr;
    *(void*)(x3 + 0x30) = x4;
    x3 = *(void*)(x28 + 0x30);
    x4 = xzr;
    *(void*)(x3 + 0xb8) = x4;
    w0 = stack_50;
    if (((w0 >> 0) & 1) == 0) {
        x3 = xzr;
    } else {
        x3 += 0x688;
        w3 = *(uint64_t*)0x6be688;
        __asm("ubfx x3, x3, #0x0, #0x8");
        __asm("cset x3, ne");
    }
    if (((w3 >> 0) & 1) == 0) {
        x0 += 0x5a0;
        sub_30b8d0();
        x1 = stack_48;
        *(void*)(x1 + 0xa0) = xzr;
        x2 = *(uint64_t*)0x6be608;
        if (x2 == 0) {
            x2 = x1;
            *(uint64_t*)0x6be600 = x1;
            x3 = x2;
        } else {
            x3 = x1;
            *(void*)(x2 + 0xa0) = x1;
        }
        x1 = *(uint64_t*)0x6be610;
        x1 += 1;
        x0 += 0x5a0;
        sub_30bda0(x0, w1, x2, x3);
    } else {
        sub_345470(stack_30, stack_48, 1);
    }
    w0 = *(uint64_t*)0x6e65b8;
    if (((w0 >> 0) & 1) != 0) {
        sub_3652d0();
    }
    sub_33ec10();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    stack_50 = w1;
    x3 = *(void*)(x0 + 0x30);
    x3 = *(void*)(x3 + 0xd0);
    stack_30 = x3;
    w4 = *(uint64_t*)0x6be530;
    if (((w4 >> 0) & 1) != 0) {
        x0 = sub_3596d0();
        x3 = stack_30;
        x2 = x1;
        x4 = x0;
        x0 = stack_48;
        w1 = stack_50;
    } else {
        x2 = xzr;
        x4 = xzr;
    }
    x5 = x0 + 0x90;
    w6 = *(void*)(x5);
    x6 &= -0x1001;
    if (w6 != 2) {
        w2 = *(void*)(x5);
        x27 = *(void*)(x28);
        x2 = x28 + 0x90;
        sub_365130("", 12, *(void*)(x2));
        goto label_33f3ac;
    }
    goto label_33f1c8;
}

