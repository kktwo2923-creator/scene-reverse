// sub_30f310 at 0x30f310, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30f310(int64_t x0, int64_t x1, int64_t x2)
{
    stack_70 = x30;
    stack_8 = x29;
    x4 = x1 | x0;
    x4 = x2 | x4;
    if ((x4 & 7) != 0) {
        sub_365130("", 0x28);
    } else {
        w4 = *(uint64_t*)0x6e6aa0;
        if (((w4 >> 0) & 1) == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x4 = *(void*)(x28 + 0x30);
            x4 = *(void*)(x4 + 0xd0);
            x27 = *(void*)(x4);
            __asm("lsr x5, x0, #0x1a");
            if (x5 < 0x400000 /* unsigned */) {
                x6 = *(uint64_t*)0x6d9f78;
                x27 = *(void*)(x6);
                x5 = *(void*)(x6 + (x5 << 3));
                if (x5 == 0) {
                    x5 = xzr;
                } else {
                    __asm("lsr x6, x0, #0xa");
                    x6 &= 0xfff8;
                    x5 = *(void*)(x5 + x6);
                }
            } else {
                x5 = xzr;
            }
            stack_78 = x0;
            stack_80 = x1;
            stack_88 = x2;
            stack_60 = x4;
            if (x3 == 0) {
                sub_30ea60(x5, x0);
            } else {
                sub_30ebe0(x5, x3, x0);
            }
            while (true) {
                x5 = stack_88;
                x6 = stack_78;
                sub_30ec60(x0, x1, x2, x3, x5 + x6);
                if (x4 == 0) {
                    break;
                } else {
                    x5 = stack_78;
                    x6 = x4 - x5;
                    x7 = stack_80;
                    x6 += x7;
                    x8 = stack_60;
                    x27 = x8 + 0x550;
                    x27 += 0x2000;
                    x9 = *(void*)(x27)[0]; x10 = *(void*)(x27)[1];
                    x9 += 8;
                    if (x10 < x9 /* unsigned */) {
                        sub_330a60(x0, x1, x2, x3, x4, x5, x6);
                        x0 = stack_38;
                        x1 = stack_40;
                        x2 = stack_48;
                        x3 = stack_58;
                        x5 = stack_78;
                        x6 = stack_50;
                        x7 = stack_80;
                        x8 = stack_60;
                    }
                    x9 = *(void*)(x8 + 0x2550);
                    x10 = x9;
                    x10 += 8;
                    *(void*)(x8 + 0x2550) = x10;
                    x6 = *(void*)(x6);
                    *(void*)(x9) = x6;
                    continue;
                }
                break;
            }
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

