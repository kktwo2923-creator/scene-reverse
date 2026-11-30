// sub_32c310 at 0x32c310, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32c310()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32c410:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_32c330:
    x2 = *(void*)(x0);
    if (((x2 >> 63) & 1) == 0) {
        x4 = x2 & 0x1fffff;
        __asm("ubfx x5, x2, #0x15, #0x15");
        __asm("ubfx x2, x2, #0x2a, #0x15");
    } else {
        x4 = 0x200000;
        x5 = 0x200000;
        x2 = 0x200000;
    }
    x6 = 1;
    while (true) {
        if (x1 <= x6) {
            break;
        } else {
            x7 = *(void*)(x0 + (x6 << 3));
            if (((x7 >> 63) & 1) == 0) {
                x8 = x7 & 0x1fffff;
                __asm("ubfx x9, x7, #0x15, #0x15");
                __asm("ubfx x7, x7, #0x2a, #0x15");
            } else {
                x8 = 0x200000;
                x9 = 0x200000;
                x7 = 0x200000;
            }
            __asm("lsl x10, x6, x3");
            x11 = x4 + x8;
            x8 = x2 + x8;
            x12 = 1;
            __asm("lsl x13, x12, x3");
            x6 += 1;
            __asm("csel x10, x10, xzr, lo");
            __asm("csel x13, x13, xzr, lo");
            x14 = x13 + x2;
            __asm("csel x4, x11, x4, eq");
            __asm("csel x8, x8, x5, lo");
            __asm("csel x5, x9, x8, hi");
            __asm("csel x2, x14, x7, eq");
            continue;
        }
        break;
    }
    if (x5 != 0x200000) {
        x1 = x4 & 0x1fffff;
        x3 = x5 & 0x1fffff;
        x1 |= (x3 << 21);
        x2 &= 0x1fffff;
        x1 |= (x2 << 42);
    } else {
        x1 = -0x8000000000000000;
    }
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    stack_18 = x0;
    if (x1 == 0) {
        sub_36bea0();
        goto label_32c410;
    }
    goto label_32c330;
}

