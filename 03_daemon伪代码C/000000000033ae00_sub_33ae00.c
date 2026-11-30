// sub_33ae00 at 0x33ae00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_33ae00(int64_t x0)
{
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = w0;
    w1 = *(uint64_t*)0x697346;
    if (((w1 >> 0) & 1) != 0) {
        w1 = *(uint64_t*)0x6e55ad;
        if (((w1 >> 0) & 1) == 0) {
            x0 = 1;
            sub_36c4a0(w0);
        }
    }
    stack_28 = xzr;
    x0 = 2;
    stack_8 = w0;
    x0 = sp + 0x28;
    stack_10[0] = xzr; stack_10[1] = x0;
    x0 = 8;
    sub_36c890(w0);
    sub_34cb00(xzr);
    w0 = sub_33b6e0();
    stack_40 = x0;
    *(void*)(x0 + 0x120) = w1;
    x1 = stack_28;
    x0 = *(void*)(x0);
    sub_36bb70(x0, x1);
    sub_3043a0(stack_40, sp + 0x50, stack_58);
    x0 = stack_40;
    *(void*)(x0 + 0x11a) = wzr;
    sub_369930();
    sub_332a70();
    w0 = stack_58;
    if (((w0 >> 0) & 1) == 0) {
        w3 = *(uint64_t*)0x6bd530;
        if (((w3 >> 0) & 1) != 0) {
            w0 = sub_3596d0();
            x2 = x0;
            w0 = stack_58;
        } else {
            x1 = xzr;
            x2 = xzr;
        }
    } else {
        x1 = xzr;
        x2 = xzr;
    }
    stack_38 = x2;
    stack_30 = x1;
    x3 = stack_40;
    sub_339050(*(void*)(x3 + 0xb8), 11, 3);
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = -1;
        x4 += 0x5e0;
        while (true) {
            __asm("ldaxr w5, [x4]");
            x5 += x3;
            __asm("stlxr w27, w5, [x4]");
            if (x27 == 0) break;
        }
    } else {
        x3 = -1;
        x4 += 0x5e0;
        __asm("ldaddal w3, w5, [x4]");
        x5 += x3;
    }
    x3 = stack_40;
    w4 = *(void*)(x3 + 0x11a);
    if (((w4 >> 0) & 1) == 0) {
        w4 = *(uint64_t*)0x6e55b0;
        if (((w4 >> 0) & 1) == 0) {
            x4 = 1;
            x5 += 0x5e4;
            while (true) {
                __asm("ldaxr w6, [x5]");
                x6 += x4;
                __asm("stlxr w27, w6, [x5]");
                if (x27 == 0) break;
            }
        } else {
            x4 = 1;
            x5 += 0x5e4;
            __asm("ldaddal w4, w6, [x5]");
            x6 += x4;
        }
    }
    w0 = stack_58;
    if (((w0 >> 0) & 1) == 0) {
        x1 = stack_30;
        if (x1 != 0) {
            sub_35ab80(stack_38, x1, *(void*)(x3 + 0xb8));
            x3 = stack_38;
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
            w0 = stack_58;
            x3 = stack_40;
        }
    }
    *(void*)(x3 + 0x11b) = w0;
    x29 = stack_8;
    x30 = stack_0;
    return w0;
}

