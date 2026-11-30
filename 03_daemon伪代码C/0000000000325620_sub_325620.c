// sub_325620 at 0x325620, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_325620()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32579c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_70 = x1;
    if (x2 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x0;
        x4 = *(void*)(x0 + 8);
        if (x4 == 0) {
            sub_3254a0(x0, x1, x2, x3);
            x1 = stack_68;
            x4 = *(void*)(x1 + 8);
            x0 = x1;
            x1 = stack_70;
            x2 = stack_78;
            x3 = stack_80;
        }
        x5 = xzr;
        while (true) {
            if (x2 == 0) {
                break;
            } else {
                stack_48 = x3;
                stack_40 = x2;
                stack_50 = x1;
                while (true) {
                    x6 = *(void*)(x4 + 16);
                    if (x6 == 0xfd) {
                        sub_325ed0(x4);
                        x1 = 1;
                        x2 = stack_68;
                        x0 = sub_325c40(x0, w1);
                        x1 = stack_68;
                        x4 = *(void*)(x1 + 16);
                        *(void*)(x1 + 8)[0] = x4; *(void*)(x1 + 8)[1] = x0;
                        x0 = x1;
                        x1 = stack_50;
                        x2 = stack_40;
                        x3 = stack_48;
                        x5 = 1;
                        continue;
                    } else {
                        break;
                    }
                    break;
                }
                if (/* Above */ flags) {
                    goto label_325790;
                } else {
                    x7 = x4 + 0x18;
                    x8 = 0xfd;
                    x9 = x8 - x6;
                    x10 = x6 - 0xfd;
                    x6 &= ((int64_t)x10 >> 63);
                    x6 = x7 + (x6 << 3);
                    __asm("csel x7, x2, x9, lt");
                    if (x1 != x6) {
                        stack_38 = x7;
                        __asm("lsl x2, x7, #0x3");
                        sub_36c0b0(x6, x1, x2, x3, x4, w5);
                        x0 = stack_68;
                        x1 = stack_50;
                        x2 = stack_40;
                        x3 = stack_48;
                        x4 = stack_30;
                        w5 = stack_2f;
                        x7 = stack_38;
                        x8 = 0xfd;
                    }
                    x6 = *(void*)(x4 + 16);
                    x6 += x7;
                    *(void*)(x4 + 16) = x6;
                    x6 = x7 - x3;
                    x6 = x7 & ((int64_t)x6 >> 63);
                    x3 -= x7;
                    x1 += (x6 << 3);
                    x2 -= x7;
                    continue;
                }
            }
        }
        if (((w5 >> 0) & 1) != 0) {
            w1 = *(uint64_t*)0x6e5600;
            if (w1 == 1) {
                x1 = 1;
                *(void*)(x0 + 0x851) = w1;
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_325790:
    sub_36bea0(0xfd);
    goto label_32579c;
}

