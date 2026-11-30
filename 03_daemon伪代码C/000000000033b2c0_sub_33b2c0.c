// sub_33b2c0 at 0x33b2c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33b2c0()
{
    stack_60 = x30;
    stack_8 = x29;
    x3 = *(void*)(x28 + 0x30);
    stack_50 = x3;
    w4 = *(void*)(x3 + 0x11b);
    if (((w4 >> 0) & 1) == 0) {
        w4 = *(uint64_t*)0x6be530;
        if (((w4 >> 0) & 1) != 0) {
            sub_3596d0();
            x3 = stack_50;
        } else {
            x1 = xzr;
            x0 = xzr;
        }
    } else {
        x1 = xzr;
        x0 = xzr;
    }
    stack_40 = x1;
    stack_48 = x0;
    sub_339050(*(void*)(x3 + 0xb8), 3, 11);
    x3 = stack_50;
    x4 = *(void*)(x3 + 0xb8);
    *(void*)(x4 + 0xb2) = wzr;
    w4 = *(uint64_t*)0x6e65b0;
    if (((w4 >> 0) & 1) == 0) {
        x2 = 1;
        x4 += 0x5e0;
        while (true) {
            __asm("ldaxr w5, [x4]");
            x5 += x2;
            __asm("stlxr w27, w5, [x4]");
            if (x27 == 0) break;
        }
    } else {
        x2 = 1;
        x4 += 0x5e0;
        __asm("ldaddal w2, w5, [x4]");
        x5 += x2;
    }
    w2 = *(void*)(x3 + 0x11a);
    if (((w2 >> 0) & 1) == 0) {
        w2 = *(uint64_t*)0x6e65b0;
        if (((w2 >> 0) & 1) == 0) {
            x2 = -1;
            x4 += 0x5e4;
            while (true) {
                __asm("ldaxr w5, [x4]");
                x5 += x2;
                __asm("stlxr w27, w5, [x4]");
                if (x27 == 0) break;
            }
        } else {
            x2 = -1;
            x4 += 0x5e4;
            __asm("ldaddal w2, w5, [x4]");
            x5 += x2;
        }
    }
    w2 = *(void*)(x3 + 0x11b);
    if (((w2 >> 0) & 1) == 0) {
        x0 = stack_40;
        if (x0 != 0) {
            sub_35ac10(stack_48, x0);
            x2 = stack_48;
            w3 = *(void*)(x2 + 0x350);
            if (w3 == 0) {
                x1 = x2 + 0x320;
                *(void*)(x1) = wzr;
            } else {
                x1 = x3 - 1;
                *(void*)(x2 + 0x350) = w1;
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
            x3 = stack_50;
        }
    }
    w1 = *(void*)(x3 + 0x314);
    x1 -= 1;
    *(void*)(x3 + 0x314) = w1;
    x1 = *(void*)(x3 + 0xb8);
    *(void*)(x1 + 0x1a8)[0] = xzr; *(void*)(x1 + 0x1a8)[1] = xzr;
    w1 = *(uint64_t*)0x6be530;
    if (((w1 >> 0) & 1) != 0) {
label_33b46c:
        x0 += 0x5a0;
        sub_30b8d0();
        sub_35ada0(stack_50);
        x0 += 0x5a0;
        sub_30bda0();
        x3 = stack_50;
    } else {
        x1 += 0x548;
        w1 = *(uint64_t*)0x6be548;
        __asm("ubfx x1, x1, #0x0, #0x8");
        if (w1 != 0) {
            goto label_33b46c;
        }
    }
    *(void*)(x3 + 0x11b) = wzr;
    x1 = *(void*)(x3 + 0x78);
    sub_34cb00(xzr, x1);
    sub_34ce50();
    x1 = *(void*)(x28 + 0x30);
    *(void*)(x1 + 0x40) = xzr;
    stack_8 = xzr;
    sub_36bb70();
    x0 = stack_50;
    x1 = *(void*)(x0);
    *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
    *(void*)(x1 + 16)[0] = xzr; *(void*)(x1 + 16)[1] = xzr;
    *(void*)(x0 + 0x121) = wzr;
    w1 = *(uint64_t*)0x6e65b0;
    if (((w1 >> 0) & 1) == 0) {
        x1 = -1;
        x2 += 0x66c;
        while (true) {
            __asm("ldaxr w3, [x2]");
            x3 += x1;
            __asm("stlxr w27, w3, [x2]");
            if (x27 == 0) break;
        }
    } else {
        x1 = -1;
        x2 += 0x66c;
        __asm("ldaddal w1, w3, [x2]");
        x3 += x1;
    }
    sub_33b7b0();
    x1 = stack_38;
    stack_30 = x1;
    x1 = 2;
    stack_8 = w1;
    x1 = sp + 0x30;
    stack_10[0] = x1; stack_10[1] = xzr;
    x1 = 8;
    sub_36c890(x0, w1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

