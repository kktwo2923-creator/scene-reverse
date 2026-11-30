// sub_320c20 at 0x320c20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_320c20()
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
    stack_30 = x30;
    stack_8 = x29;
    if (x1 != 0) {
        stack_38 = x0;
        stack_48 = x2;
        w3 = *(uint64_t*)0x6bd530;
        if (((w3 >> 0) & 1) != 0) {
            x0 = sub_3596d0(x0, x1);
            x2 = stack_48;
            x3 = x1;
            x4 = x0;
            x0 = stack_38;
            x1 = stack_40;
        } else {
            x3 = xzr;
            x4 = xzr;
        }
        w5 = *(uint64_t*)0x6e55b0;
        if (((w5 >> 0) & 1) == 0) {
            x5 += 0x9c8;
            while (true) {
                __asm("ldaxr x6, [x5]");
                x6 += x1;
                __asm("stlxr w27, x6, [x5]");
                if (x27 == 0) break;
            }
        } else {
            x5 += 0x9c8;
            __asm("ldaddal x1, x6, [x5]");
            x6 += x1;
        }
        if (x3 != 0) {
            stack_20 = x4;
            sub_35aa60(x4, x3, x6);
            x3 = stack_20;
            w4 = *(void*)(x3 + 0x350);
            if (w4 == 0) {
                x1 = x3 + 0x320;
                *(void*)(x1) = wzr;
            } else {
                x1 = x4 - 1;
                *(void*)(x3 + 0x350) = w1;
            }
            x1 = *(void*)(x3 + 0x108);
            x2 = x1 - 1;
            *(void*)(x3 + 0x108) = w2;
            if (w1 == 1) {
                w1 = *(void*)(x28 + 0xb1);
                if (((w1 >> 0) & 1) != 0) {
                    x1 = -0x522;
                    *(void*)(x28 + 16) = x1;
                }
            }
            x0 = stack_38;
            x2 = stack_48;
        }
    }
    w1 = *(uint64_t*)0x6e5604;
    if (w1 != 0) {
        sub_31ff30();
    } else {
        if (x2 != 0) {
            w0 = *(uint64_t*)0x6e55b0;
            if (((w0 >> 0) & 1) == 0) {
                x0 += 0x9d0;
                while (true) {
                    __asm("ldaxr x1, [x0]");
                    x1 += x2;
                    __asm("stlxr w27, x1, [x0]");
                    if (x27 == 0) break;
                }
            } else {
                x0 += 0x9d0;
                __asm("ldaddal x2, x1, [x0]");
                x1 += x2;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

