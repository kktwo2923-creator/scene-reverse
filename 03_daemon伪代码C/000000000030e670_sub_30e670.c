// sub_30e670 at 0x30e670, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30e670()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_78 = x4;
    x6 = *(void*)(x0);
    x7 = *(void*)(x0 + 16);
    x6 += x2;
    x6 -= 1;
    x8 = xzr - x2;
    x6 = x8 & x6;
    x8 = x1 + x6;
    if (x7 < x8 /* unsigned */) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        *(void*)(x0) = x8;
        x7 = *(uint64_t*)0x6e5748;
        x9 = *(void*)(x0 + 8);
        x8 = x7 + x8;
        x8 -= 2;
        x7 = xzr - x7;
        x7 &= x8;
        if (x9 < x7 /* unsigned */) {
            w8 = *(void*)(x0 + 0x18);
            if (((w8 >> 0) & 1) != 0) {
                stack_58 = x0;
                stack_30 = x7;
                x1 = x7 - x9;
                sub_312ec0(x9, x1, x3, x4, x5, x5, x6);
                x5 = stack_58;
                x0 = *(void*)(x5 + 8);
                w6 = *(uint64_t*)0x6e55b0;
                if (((w6 >> 0) & 1) == 0) {
                    x1 = stack_40;
                    x2 += 0xa98;
                    while (true) {
                        __asm("ldaxr x3, [x2]");
                        x3 += x1;
                        __asm("stlxr w27, x3, [x2]");
                        if (x27 == 0) break;
                    }
                } else {
                    x1 = stack_40;
                    x2 += 0xa98;
                    __asm("ldaddal x1, x3, [x2]");
                    x3 += x1;
                }
                sub_313190();
                x0 = stack_58;
                x6 = stack_38;
                x7 = stack_30;
            }
            *(void*)(x0 + 8) = x7;
        }
        x0 = x6;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

