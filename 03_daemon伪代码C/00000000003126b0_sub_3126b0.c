// sub_3126b0 at 0x3126b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3126b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    x27 = *(void*)(x0);
    x1 = x0 + 0x180;
    stack_20 = x1;
    x2 = x0 + 8;
    stack_30 = x2;
    x2 = x0 + 0x198;
    sub_30b8d0(x1, x1, x2);
    x1 = stack_30;
    x1 = *(void*)(x1);
    x2 = stack_28;
    w3 = *(void*)(x2);
    w4 = w3;
    if (x1 <= x4 /* unsigned */) {
        x3 = x1;
        x1 = xzr;
    } else {
        x5 = 0xffffffff;
        if (x1 <= x5 /* unsigned */) {
            x1 -= x4;
        } else {
            x1 = -1;
        }
    }
    if (w1 == 0) {
        x5 = stack_48;
    } else {
        x4 = *(uint64_t*)0x6e5630;
        __asm("sbfx x5, x4, #0x1f, #0x1");
        x4 += ((uint64_t)x5 >> 30);
        __asm("sbfx x4, x4, #0x2, #0x1e");
        x5 = stack_48;
        x6 = x5 + 0x1a0;
        w6 = *(void*)(x6);
        x7 = 1;
        __asm("csel x4, x7, x4, le");
        x4 -= x6;
        __asm("csel x1, x4, x1, hi");
        if (w1 != 0) {
            x4 = x5 + 0x1a4;
            w6 = *(uint64_t*)0x6e55b0;
            if (((w6 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w6, [x4]");
                    x6 += x1;
                    __asm("stlxr w27, w6, [x4]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldaddal w1, w6, [x4]");
                x6 += x1;
            }
        }
    }
    if (w3 == 0) {
        sub_30bda0(stack_20);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = xzr - x3;
        w4 = *(uint64_t*)0x6e55b0;
        if (((w4 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr w4, [x2]");
                x4 += x1;
                __asm("stlxr w27, w4, [x2]");
                if (x27 == 0) break;
            }
        } else {
            __asm("ldaddal w1, w4, [x2]");
            x4 += x1;
        }
        stack_10 = xzr;
        stack_18 = wzr;
        x0 = xzr;
        while (true) {
            if (w0 >= w3 /* unsigned */) {
                break;
            } else {
                x1 = *(void*)(x5 + 0x188);
                if (x1 != 0) {
                    x2 = *(void*)(x1 + 0xa0);
                    *(void*)(x5 + 0x188) = x2;
                    x2 = *(void*)(x5 + 0x190);
                    x2 -= 1;
                    *(void*)(x5 + 0x190) = w2;
                }
                x2 = stack_10;
                *(void*)(x1 + 0xa0) = x2;
                stack_10 = x1;
                x1 = stack_18;
                x1 += 1;
                stack_18 = w1;
                x0 += 1;
                continue;
            }
            break;
        }
        sub_30bda0(stack_20);
        sub_33e830(sp + 16);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

